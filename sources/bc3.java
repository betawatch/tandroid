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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bc3 extends sf0 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final wn4 e;
    public final wn4 f;
    public z73 h;
    public HttpURLConnection n;
    public InputStream r;
    public boolean s;
    public int w;
    public long x;
    public long y;

    public bc3(String str, int i, int i2, boolean z, wn4 wn4Var) {
        super(true);
        this.d = str;
        this.b = i;
        this.c = i2;
        this.a = z;
        this.e = wn4Var;
        this.f = new wn4();
    }

    public final void a() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                xjd.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t73
    public final void close() {
        try {
            InputStream inputStream = this.r;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = egc.a;
                    throw new ok5(e, 2000, 3);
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

    public final URL f(URL url, String str) {
        if (str == null) {
            throw new ok5("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new ok5(b00.i("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.a || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new ok5("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e) {
            throw new ok5(e, 2001, 1);
        }
    }

    @Override // sf0, t73
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.n;
        return httpURLConnection == null ? dd9.h : new ac3(httpURLConnection.getHeaderFields());
    }

    @Override // t73
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        z73 z73Var = this.h;
        if (z73Var != null) {
            return z73Var.a;
        }
        return null;
    }

    public final HttpURLConnection j(z73 z73Var) {
        HttpURLConnection k;
        URL url = new URL(z73Var.a.toString());
        byte b = z73Var.b;
        byte[] bArr = z73Var.c;
        long j = z73Var.e;
        long j2 = z73Var.f;
        byte b2 = 1;
        int i = 0;
        boolean z = (z73Var.h & 1) == 1;
        if (!this.a) {
            return k(url, b, bArr, j, j2, z, true, z73Var.d);
        }
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new ok5(new NoRouteToHostException(jl9.j(i2, "Too many redirects: ")), 2001, 1);
            }
            k = k(url, b, bArr, j, j2, z, false, z73Var.d);
            int responseCode = k.getResponseCode();
            String headerField = k.getHeaderField("Location");
            if ((b == b2 || b == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                k.disconnect();
                url = f(url, headerField);
            } else {
                if (b != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                k.disconnect();
                url = f(url, headerField);
                bArr = null;
                b = 1;
            }
            i = i2;
            b2 = 1;
        }
        return k;
    }

    public final HttpURLConnection k(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.b);
        httpURLConnection.setReadTimeout(this.c);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.e.W());
        hashMap.putAll(this.f.W());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = tk5.a;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder o = tn8.o(j, "bytes=", "-");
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
        int i2 = z73.i;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                llb.c();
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

    public final void l(long j) {
        if (j != 0) {
            byte[] bArr = new byte[TLObject.FLAG_12];
            while (j > 0) {
                int min = (int) Math.min(j, 4096L);
                InputStream inputStream = this.r;
                String str = egc.a;
                int read = inputStream.read(bArr, 0, min);
                if (Thread.currentThread().isInterrupted()) {
                    throw new ok5(new InterruptedIOException(), 2000, 1);
                }
                if (read == -1) {
                    throw new ok5();
                }
                j -= read;
                bytesTransferred(read);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x012e A[Catch: IOException -> 0x0155, TRY_LEAVE, TryCatch #0 {IOException -> 0x0155, blocks: (B:22:0x0126, B:24:0x012e), top: B:21:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    @Override // t73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(z73 z73Var) {
        boolean z;
        long j;
        HttpURLConnection httpURLConnection;
        long j2;
        this.h = z73Var;
        this.y = 0L;
        this.x = 0L;
        transferInitializing(z73Var);
        try {
            Thread currentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? currentThread.getId() : currentThread.threadId()));
            HttpURLConnection j3 = j(z73Var);
            long j4 = z73Var.f;
            long j5 = z73Var.e;
            this.n = j3;
            this.w = j3.getResponseCode();
            j3.getResponseMessage();
            int i = this.w;
            long j6 = -1;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = j3.getHeaderFields();
                if (this.w == 416) {
                    String headerField = j3.getHeaderField("Content-Range");
                    Pattern pattern = tk5.a;
                    if (TextUtils.isEmpty(headerField)) {
                        j = -1;
                        z = true;
                    } else {
                        Matcher matcher = tk5.b.matcher(headerField);
                        z = true;
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            group.getClass();
                            j = Long.parseLong(group);
                        } else {
                            j = -1;
                        }
                    }
                    if (j5 == j) {
                        this.s = z;
                        transferStarted(z73Var);
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = j3.getErrorStream();
                try {
                    if (errorStream != null) {
                        k51.b(errorStream);
                    } else {
                        String str = egc.a;
                    }
                } catch (IOException unused) {
                    String str2 = egc.a;
                }
                a();
                throw new qk5(this.w, this.w == 416 ? new w73(2008) : null, headerFields);
            }
            j3.getContentType();
            if (this.w != 200 || j5 == 0) {
                j5 = 0;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(j3.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                httpURLConnection = j3;
                this.x = j4;
            } else if (j4 != -1) {
                this.x = j4;
                httpURLConnection = j3;
            } else {
                String headerField2 = j3.getHeaderField("Content-Length");
                String headerField3 = j3.getHeaderField("Content-Range");
                Pattern pattern2 = tk5.a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j2 = -1;
                        j6 = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        xjd.c("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = tk5.a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(2);
                                group2.getClass();
                                long parseLong = Long.parseLong(group2);
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                httpURLConnection = j3;
                                long parseLong2 = (parseLong - Long.parseLong(group3)) + 1;
                                if (j6 < 0) {
                                    j6 = parseLong2;
                                } else if (j6 != parseLong2) {
                                    try {
                                        xjd.f("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                        j6 = Math.max(j6, parseLong2);
                                    } catch (NumberFormatException unused3) {
                                        xjd.c("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                        this.x = j6 == j2 ? j6 - j5 : j2;
                                        this.r = httpURLConnection.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        this.s = true;
                                        transferStarted(z73Var);
                                        l(j5);
                                        return this.x;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                httpURLConnection = j3;
                            }
                            this.x = j6 == j2 ? j6 - j5 : j2;
                        }
                    }
                    httpURLConnection = j3;
                    this.x = j6 == j2 ? j6 - j5 : j2;
                }
                j2 = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                }
                httpURLConnection = j3;
                this.x = j6 == j2 ? j6 - j5 : j2;
            }
            try {
                this.r = httpURLConnection.getInputStream();
                if (equalsIgnoreCase) {
                    this.r = new GZIPInputStream(this.r);
                }
                this.s = true;
                transferStarted(z73Var);
                try {
                    l(j5);
                    return this.x;
                } catch (IOException e) {
                    a();
                    if (e instanceof ok5) {
                        throw ((ok5) e);
                    }
                    throw new ok5(e, 2000, 1);
                }
            } catch (IOException e2) {
                a();
                throw new ok5(e2, 2000, 1);
            }
        } catch (IOException e3) {
            a();
            throw ok5.a(e3, 1);
        }
    }

    @Override // l73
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
            String str = egc.a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.y += read;
                bytesTransferred(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            String str2 = egc.a;
            throw ok5.a(e, 2);
        }
    }
}
