// default package

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ut5 extends AsyncTask {
    public final nt5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final /* synthetic */ zt5 h;

    public ut5(zt5 zt5Var, nt5 nt5Var, String str) {
        this.h = zt5Var;
        this.e = true;
        this.a = nt5Var;
        this.c = 0L;
        this.f = str;
    }

    public final void a(long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j != j2) {
            long j3 = this.d;
            if (j3 != 0 && j3 >= elapsedRealtime - 100) {
                return;
            }
        }
        this.d = elapsedRealtime;
        Utilities.d.b(new tt5(this, j, j2, (byte) 0));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(7:99|100|(1:145)|104|(1:106)|107|(15:109|111|112|4|(6:34|35|(1:43)|45|(3:49|50|(1:58))|(4:63|64|65|(4:68|69|(3:71|(3:73|74|75)(1:77)|76)(3:78|79|(4:81|82|(1:84)|86))|66)))|6|7|(1:9)|11|12|(1:14)|(2:26|27)|(1:22)|23|24))|3|4|(0)|6|7|(0)|11|12|(0)|(0)|(3:18|20|22)|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x018c, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x018d, code lost:
    
        ug4.g(r2, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0194 A[Catch: all -> 0x0197, TRY_LEAVE, TryCatch #3 {all -> 0x0197, blocks: (B:12:0x0190, B:14:0x0194), top: B:11:0x0190 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0186 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #6 {all -> 0x018c, blocks: (B:7:0x0182, B:9:0x0186), top: B:6:0x0182 }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        boolean z;
        InputStream inputStream2;
        int i;
        wyf wyfVar;
        HttpURLConnection httpURLConnection;
        List<String> list;
        String str;
        int responseCode;
        File file;
        HttpURLConnection httpURLConnection2;
        RandomAccessFile randomAccessFile;
        boolean isCancelled = isCancelled();
        nt5 nt5Var = this.a;
        boolean z2 = false;
        if (!isCancelled) {
            try {
                String str2 = nt5Var.i.g;
                if ((str2.startsWith("https://static-maps") || str2.startsWith("https://maps.googleapis")) && (((i = mk7.w1(nt5Var.o).k3) == 3 || i == 4) && (wyfVar = (wyf) this.h.A.get(str2)) != null)) {
                    gee geeVar = new gee();
                    geeVar.location = wyfVar.b;
                    geeVar.offset = 0;
                    geeVar.limit = 0;
                    ConnectionsManager.getInstance(nt5Var.o).sendRequest(geeVar, new bg1((byte) 2));
                }
                String str3 = this.f;
                if (str3 != null) {
                    str2 = str3;
                }
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(str2).openConnection();
                this.g = httpURLConnection3;
                httpURLConnection3.addRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; CPU iPhone OS 10_0 like Mac OS X) AppleWebKit/602.1.38 (KHTML, like Gecko) Version/10.0 Mobile/14A5297c Safari/602.1");
                this.g.setConnectTimeout(5000);
                this.g.setReadTimeout(5000);
                this.g.setInstanceFollowRedirects(true);
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
            if (!isCancelled()) {
                this.g.connect();
                inputStream2 = this.g.getInputStream();
                try {
                    this.b = new RandomAccessFile(nt5Var.q, "rws");
                } catch (Throwable th2) {
                    inputStream = inputStream2;
                    th = th2;
                    if (th instanceof SocketTimeoutException) {
                        if (a.r()) {
                            this.e = false;
                        }
                    } else if (th instanceof UnknownHostException) {
                        this.e = false;
                    } else if (th instanceof SocketException) {
                        if (th.getMessage() != null && th.getMessage().contains("ECONNRESET")) {
                            this.e = false;
                        }
                    } else if (th instanceof FileNotFoundException) {
                        this.e = false;
                    } else if (!(th instanceof InterruptedIOException)) {
                        z = true;
                        ug4.g(th, z);
                        inputStream2 = inputStream;
                        if (!isCancelled()) {
                        }
                        randomAccessFile = this.b;
                        if (randomAccessFile != null) {
                        }
                        httpURLConnection2 = this.g;
                        if (httpURLConnection2 != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        if (z2) {
                        }
                        return Boolean.valueOf(z2);
                    }
                    z = false;
                    ug4.g(th, z);
                    inputStream2 = inputStream;
                    if (!isCancelled()) {
                    }
                    randomAccessFile = this.b;
                    if (randomAccessFile != null) {
                    }
                    httpURLConnection2 = this.g;
                    if (httpURLConnection2 != null) {
                    }
                    if (inputStream2 != null) {
                    }
                    if (z2) {
                    }
                    return Boolean.valueOf(z2);
                }
                if (!isCancelled()) {
                    try {
                        HttpURLConnection httpURLConnection4 = this.g;
                        if (httpURLConnection4 != null && (responseCode = httpURLConnection4.getResponseCode()) != 200 && responseCode != 202 && responseCode != 304) {
                            this.e = false;
                        }
                    } catch (Exception e) {
                        ug4.g(e, false);
                    }
                    if (this.c == 0 && (httpURLConnection = this.g) != null) {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            if (headerFields != null && (list = headerFields.get("content-Length")) != null && !list.isEmpty() && (str = list.get(0)) != null) {
                                this.c = Utilities.A(str).intValue();
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                    }
                    if (inputStream2 != null) {
                        try {
                            byte[] bArr = new byte[TLObject.FLAG_13];
                            int i2 = 0;
                            while (!isCancelled()) {
                                try {
                                    int read = inputStream2.read(bArr);
                                    if (read > 0) {
                                        i2 += read;
                                        this.b.write(bArr, 0, read);
                                        long j = this.c;
                                        if (j != 0) {
                                            a(i2, j);
                                        }
                                    } else if (read == -1) {
                                        try {
                                            long j2 = this.c;
                                            if (j2 != 0) {
                                                a(j2, j2);
                                            }
                                            z2 = true;
                                        } catch (Exception e3) {
                                            e = e3;
                                            z2 = true;
                                            ug4.g(e, true);
                                            randomAccessFile = this.b;
                                            if (randomAccessFile != null) {
                                            }
                                            httpURLConnection2 = this.g;
                                            if (httpURLConnection2 != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            if (z2) {
                                            }
                                            return Boolean.valueOf(z2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z2 = true;
                                            ug4.g(th, true);
                                            randomAccessFile = this.b;
                                            if (randomAccessFile != null) {
                                            }
                                            httpURLConnection2 = this.g;
                                            if (httpURLConnection2 != null) {
                                            }
                                            if (inputStream2 != null) {
                                            }
                                            if (z2) {
                                            }
                                            return Boolean.valueOf(z2);
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                }
                randomAccessFile = this.b;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                    this.b = null;
                }
                httpURLConnection2 = this.g;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (Throwable th5) {
                        ug4.g(th5, true);
                    }
                }
                if (z2 && (file = nt5Var.q) != null && !file.renameTo(nt5Var.p)) {
                    nt5Var.p = nt5Var.q;
                }
                return Boolean.valueOf(z2);
            }
        }
        inputStream2 = null;
        if (!isCancelled()) {
        }
        randomAccessFile = this.b;
        if (randomAccessFile != null) {
        }
        httpURLConnection2 = this.g;
        if (httpURLConnection2 != null) {
        }
        if (inputStream2 != null) {
        }
        if (z2) {
            nt5Var.p = nt5Var.q;
        }
        return Boolean.valueOf(z2);
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.h.s.c(new rt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new rt5(this, (byte) 1));
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        byte b = 0;
        if (bool.booleanValue() || !this.e) {
            zt5 zt5Var = this.h;
            nt5 nt5Var = this.a;
            String str = nt5Var.e;
            File file = nt5Var.p;
            ThreadLocal threadLocal = zt5.I;
            zt5Var.s.b(new yw2(zt5Var, str, 0, file, (byte) 1));
        } else {
            zt5 zt5Var2 = this.h;
            String str2 = this.a.e;
            ThreadLocal threadLocal2 = zt5.I;
            zt5Var2.s.b(new et5(zt5Var2, str2, b));
        }
        Utilities.d.b(new st5(this, bool, b));
        this.h.s.c(new rt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public ut5(zt5 zt5Var, nt5 nt5Var, long j) {
        this.h = zt5Var;
        this.e = true;
        this.a = nt5Var;
        this.c = j;
    }
}
