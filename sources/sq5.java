// default package

import android.os.AsyncTask;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sq5 extends AsyncTask {
    public final String a;
    public final File b;
    public final String c;
    public int d;
    public RandomAccessFile e = null;
    public boolean f = true;
    public long g;
    public final int h;
    public final /* synthetic */ br5 i;

    public sq5(br5 br5Var, String str, File file, String str2, int i) {
        this.i = br5Var;
        this.a = str;
        this.b = file;
        this.c = str2;
        this.h = i;
    }

    public final void a(long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j != j2) {
            long j3 = this.g;
            if (j3 != 0 && j3 >= elapsedRealtime - 100) {
                return;
            }
        }
        this.g = elapsedRealtime;
        Utilities.d.c(new rq5(this, j, j2, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0189 A[Catch: all -> 0x018f, TRY_LEAVE, TryCatch #10 {all -> 0x018f, blocks: (B:71:0x0185, B:73:0x0189), top: B:70:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        List<String> list;
        String str;
        RandomAccessFile randomAccessFile;
        URL url;
        String str2;
        int i;
        URLConnection openConnection;
        int responseCode;
        boolean z = false;
        try {
            url = new URL(this.a);
            str2 = null;
            httpURLConnection = null;
            i = 0;
        } catch (Throwable th) {
            th = th;
            inputStream = null;
            httpURLConnection = null;
        }
        while (br5.G(url)) {
            try {
                openConnection = url.openConnection();
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
            if (!(openConnection instanceof HttpURLConnection)) {
                this.f = false;
                return Boolean.FALSE;
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
            try {
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.addRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; CPU iPhone OS 10_0 like Mac OS X) AppleWebKit/602.1.38 (KHTML, like Gecko) Version/10.0 Mobile/14A5297c Safari/602.1");
                if (str2 != null) {
                    httpURLConnection2.setRequestProperty("Cookie", str2);
                }
                httpURLConnection2.setConnectTimeout(5000);
                httpURLConnection2.setReadTimeout(5000);
                responseCode = httpURLConnection2.getResponseCode();
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
            if (responseCode != 302 && responseCode != 301 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                InputStream inputStream2 = httpURLConnection2.getInputStream();
                try {
                    this.e = new RandomAccessFile(this.b, "rws");
                } catch (Throwable th4) {
                    inputStream = inputStream2;
                    th = th4;
                    httpURLConnection = httpURLConnection2;
                    if (th instanceof SocketTimeoutException) {
                        if (a.r()) {
                            this.f = false;
                        }
                    } else if (th instanceof UnknownHostException) {
                        this.f = false;
                    } else if (th instanceof SocketException) {
                        if (th.getMessage() != null && th.getMessage().contains("ECONNRESET")) {
                            this.f = false;
                        }
                    } else if (th instanceof FileNotFoundException) {
                        this.f = false;
                    }
                    ue4.g(th, true);
                    inputStream2 = inputStream;
                    httpURLConnection2 = httpURLConnection;
                    if (this.f) {
                    }
                    return Boolean.valueOf(z);
                }
                if (this.f) {
                    if (httpURLConnection2 != null) {
                        try {
                            int responseCode2 = httpURLConnection2.getResponseCode();
                            if (responseCode2 != 200 && responseCode2 != 202 && responseCode2 != 304) {
                                this.f = false;
                            }
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                    }
                    if (httpURLConnection2 != null) {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                            if (headerFields != null && (list = headerFields.get("content-Length")) != null && !list.isEmpty() && (str = list.get(0)) != null) {
                                this.d = Utilities.z(str).intValue();
                            }
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                        }
                    }
                    if (inputStream2 != null) {
                        try {
                            byte[] bArr = new byte[32768];
                            int i2 = 0;
                            while (!isCancelled()) {
                                try {
                                    int read = inputStream2.read(bArr);
                                    if (read > 0) {
                                        this.e.write(bArr, 0, read);
                                        i2 += read;
                                        int i3 = this.d;
                                        if (i3 > 0) {
                                            a(i2, i3);
                                        }
                                    } else if (read == -1) {
                                        try {
                                            int i4 = this.d;
                                            if (i4 != 0) {
                                                long j = i4;
                                                a(j, j);
                                            }
                                            z = true;
                                        } catch (Exception e3) {
                                            e = e3;
                                            z = true;
                                            ue4.g(e, true);
                                            randomAccessFile = this.e;
                                            if (randomAccessFile != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            return Boolean.valueOf(z);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            z = true;
                                            ue4.g(th, true);
                                            randomAccessFile = this.e;
                                            if (randomAccessFile != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    try {
                        randomAccessFile = this.e;
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                            this.e = null;
                        }
                    } catch (Throwable th7) {
                        ue4.g(th7, true);
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable th8) {
                            ue4.g(th8, true);
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
            i++;
            if (i > 5) {
                this.f = false;
                httpURLConnection2.disconnect();
                return Boolean.FALSE;
            }
            String headerField = httpURLConnection2.getHeaderField("Location");
            String headerField2 = httpURLConnection2.getHeaderField("Set-Cookie");
            httpURLConnection2.disconnect();
            if (TextUtils.isEmpty(headerField)) {
                this.f = false;
                return Boolean.FALSE;
            }
            URL url2 = new URL(url, headerField);
            if (!url.getHost().equalsIgnoreCase(url2.getHost())) {
                str2 = null;
            } else if (headerField2 != null) {
                str2 = headerField2;
            }
            httpURLConnection = httpURLConnection2;
            url = url2;
        }
        this.f = false;
        return Boolean.FALSE;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        ol.d3(new ke4((Object) this.i, (Object) this, 2, (byte) 4));
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        ol.d3(new ke4((Object) this.i, (Object) this, ((Boolean) obj).booleanValue() ? 2 : 1, (byte) 4));
    }
}
