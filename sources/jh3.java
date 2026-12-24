// default package

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jh3 extends mi0 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final ct4 e;
    public final ct4 f;
    public sc3 h;
    public HttpURLConnection n;
    public InputStream r;
    public boolean s;
    public int w;
    public long x;
    public long y;

    public jh3(String str, int i, int i2, boolean z, ct4 ct4Var) {
        super(true);
        this.d = str;
        this.b = i;
        this.c = i2;
        this.a = z;
        this.e = ct4Var;
        this.f = new ct4((byte) 5);
    }

    public final void a() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                j3e.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final URL b(URL url, String str) {
        if (str == null) {
            throw new wu5("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new wu5(y50.i("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.a || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new wu5("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e) {
            throw new wu5(e, 2001, 1);
        }
    }

    public final HttpURLConnection c(sc3 sc3Var) {
        HttpURLConnection d;
        URL url = new URL(sc3Var.a.toString());
        byte b = sc3Var.b;
        byte[] bArr = sc3Var.c;
        long j = sc3Var.e;
        long j2 = sc3Var.f;
        byte b2 = 1;
        int i = 0;
        boolean z = (sc3Var.h & 1) == 1;
        if (!this.a) {
            return d(url, b, bArr, j, j2, z, true, sc3Var.d);
        }
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new wu5(new NoRouteToHostException(dg9.m(i2, "Too many redirects: ")), 2001, 1);
            }
            d = d(url, b, bArr, j, j2, z, false, sc3Var.d);
            int responseCode = d.getResponseCode();
            String headerField = d.getHeaderField("Location");
            if ((b == b2 || b == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                d.disconnect();
                url = b(url, headerField);
            } else {
                if (b != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                d.disconnect();
                url = b(url, headerField);
                bArr = null;
                b = 1;
            }
            i = i2;
            b2 = 1;
        }
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mc3
    public final void close() {
        try {
            InputStream inputStream = this.r;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = ayc.a;
                    throw new wu5(e, 2000, 3);
                }
            }
        } finally {
            this.r = null;
            a();
            if (this.s) {
                this.s = false;
                transferEnded();
            }
            this.n = null;
            this.h = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    public final HttpURLConnection d(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.b);
        httpURLConnection.setReadTimeout(this.c);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.e.d0());
        hashMap.putAll(this.f.d0());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = bv5.a;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder o = j19.o(j, "bytes=", "-");
            if (j2 != -1) {
                o.append((j + j2) - 1);
            }
            sb = o.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        String str2 = this.d;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = sc3.i;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                w5c.e();
                return null;
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void g(long j) {
        if (j != 0) {
            byte[] bArr = new byte[TLObject.FLAG_12];
            while (j > 0) {
                int min = (int) Math.min(j, 4096L);
                InputStream inputStream = this.r;
                String str = ayc.a;
                int read = inputStream.read(bArr, 0, min);
                if (Thread.currentThread().isInterrupted()) {
                    throw new wu5(new InterruptedIOException(), 2000, 1);
                }
                if (read == -1) {
                    throw new wu5();
                }
                j -= read;
                bytesTransferred(read);
            }
        }
    }

    @Override // mi0, mc3
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.n;
        return httpURLConnection == null ? er9.h : new ih3(httpURLConnection.getHeaderFields());
    }

    @Override // mc3
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        sc3 sc3Var = this.h;
        if (sc3Var != null) {
            return sc3Var.a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x012e A[Catch: IOException -> 0x0155, TRY_LEAVE, TryCatch #0 {IOException -> 0x0155, blocks: (B:22:0x0126, B:24:0x012e), top: B:21:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    @Override // mc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(sc3 sc3Var) {
        boolean z;
        long j;
        HttpURLConnection httpURLConnection;
        long j2;
        this.h = sc3Var;
        this.y = 0L;
        this.x = 0L;
        transferInitializing(sc3Var);
        try {
            Thread currentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? currentThread.getId() : currentThread.threadId()));
            HttpURLConnection c = c(sc3Var);
            long j3 = sc3Var.f;
            long j4 = sc3Var.e;
            this.n = c;
            this.w = c.getResponseCode();
            c.getResponseMessage();
            int i = this.w;
            long j5 = -1;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = c.getHeaderFields();
                if (this.w == 416) {
                    String headerField = c.getHeaderField("Content-Range");
                    Pattern pattern = bv5.a;
                    if (TextUtils.isEmpty(headerField)) {
                        j = -1;
                        z = true;
                    } else {
                        Matcher matcher = bv5.b.matcher(headerField);
                        z = true;
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            group.getClass();
                            j = Long.parseLong(group);
                        } else {
                            j = -1;
                        }
                    }
                    if (j4 == j) {
                        this.s = z;
                        transferStarted(sc3Var);
                        if (j3 != -1) {
                            return j3;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = c.getErrorStream();
                try {
                    if (errorStream != null) {
                        m81.b(errorStream);
                    } else {
                        String str = ayc.a;
                    }
                } catch (IOException unused) {
                    String str2 = ayc.a;
                }
                a();
                throw new yu5(this.w, this.w == 416 ? new pc3(2008) : null, headerFields);
            }
            c.getContentType();
            if (this.w != 200 || j4 == 0) {
                j4 = 0;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(c.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                httpURLConnection = c;
                this.x = j3;
            } else if (j3 != -1) {
                this.x = j3;
                httpURLConnection = c;
            } else {
                String headerField2 = c.getHeaderField("Content-Length");
                String headerField3 = c.getHeaderField("Content-Range");
                Pattern pattern2 = bv5.a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j2 = -1;
                        j5 = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        j3e.d("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = bv5.a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(2);
                                group2.getClass();
                                long parseLong = Long.parseLong(group2);
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                httpURLConnection = c;
                                long parseLong2 = (parseLong - Long.parseLong(group3)) + 1;
                                if (j5 < 0) {
                                    j5 = parseLong2;
                                } else if (j5 != parseLong2) {
                                    try {
                                        j3e.g("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                        j5 = Math.max(j5, parseLong2);
                                    } catch (NumberFormatException unused3) {
                                        j3e.d("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                        this.x = j5 == j2 ? j5 - j4 : j2;
                                        this.r = httpURLConnection.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        this.s = true;
                                        transferStarted(sc3Var);
                                        g(j4);
                                        return this.x;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                httpURLConnection = c;
                            }
                            this.x = j5 == j2 ? j5 - j4 : j2;
                        }
                    }
                    httpURLConnection = c;
                    this.x = j5 == j2 ? j5 - j4 : j2;
                }
                j2 = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                }
                httpURLConnection = c;
                this.x = j5 == j2 ? j5 - j4 : j2;
            }
            try {
                this.r = httpURLConnection.getInputStream();
                if (equalsIgnoreCase) {
                    this.r = new GZIPInputStream(this.r);
                }
                this.s = true;
                transferStarted(sc3Var);
                try {
                    g(j4);
                    return this.x;
                } catch (IOException e) {
                    a();
                    if (e instanceof wu5) {
                        throw ((wu5) e);
                    }
                    throw new wu5(e, 2000, 1);
                }
            } catch (IOException e2) {
                a();
                throw new wu5(e2, 2000, 1);
            }
        } catch (IOException e3) {
            a();
            throw wu5.a(e3, 1);
        }
    }

    @Override // ec3
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.x;
            if (j != -1) {
                long j2 = j - this.y;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.r;
            String str = ayc.a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.y += read;
                bytesTransferred(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            String str2 = ayc.a;
            throw wu5.a(e, 2);
        }
    }
}
