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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ky5 extends AsyncTask {
    public final dy5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final /* synthetic */ py5 h;

    public ky5(py5 py5Var, dy5 dy5Var, String str) {
        this.h = py5Var;
        this.e = true;
        this.a = dy5Var;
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
        Utilities.d.b(new jy5(this, j, j2, (byte) 0));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|1|(7:99|100|(1:145)|104|(1:106)|107|(15:109|111|112|4|(6:34|35|(1:43)|45|(3:49|50|(1:58))|(4:63|64|65|(4:68|69|(3:71|(3:73|74|75)(1:77)|76)(3:78|79|(4:81|82|(1:84)|86))|66)))|6|7|(1:9)|11|12|(1:14)|(2:26|27)|(1:22)|23|24))|3|4|(0)|6|7|(0)|11|12|(0)|(0)|(3:18|20|22)|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x018b, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x018c, code lost:
    
        pj4.g(r2, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0193 A[Catch: all -> 0x0196, TRY_LEAVE, TryCatch #3 {all -> 0x0196, blocks: (B:12:0x018f, B:14:0x0193), top: B:11:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0185 A[Catch: all -> 0x018b, TRY_LEAVE, TryCatch #5 {all -> 0x018b, blocks: (B:7:0x0181, B:9:0x0185), top: B:6:0x0181 }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        boolean z;
        InputStream inputStream2;
        int i;
        vid vidVar;
        HttpURLConnection httpURLConnection;
        List<String> list;
        String str;
        int responseCode;
        File file;
        HttpURLConnection httpURLConnection2;
        RandomAccessFile randomAccessFile;
        boolean isCancelled = isCancelled();
        dy5 dy5Var = this.a;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        if (!isCancelled) {
            try {
                String str2 = dy5Var.i.g;
                if ((str2.startsWith("https://static-maps") || str2.startsWith("https://maps.googleapis")) && (((i = ep7.s1(dy5Var.o).k3) == 3 || i == 4) && (vidVar = (vid) this.h.A.get(str2)) != null)) {
                    TLRPC.TL_upload_getWebFile tL_upload_getWebFile = new TLRPC.TL_upload_getWebFile();
                    tL_upload_getWebFile.location = vidVar.b;
                    tL_upload_getWebFile.offset = 0;
                    tL_upload_getWebFile.limit = 0;
                    ConnectionsManager.getInstance(dy5Var.o).sendRequest(tL_upload_getWebFile, new hi2(z2 ? (byte) 1 : (byte) 0));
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
                    this.b = new RandomAccessFile(dy5Var.q, "rws");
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
                        pj4.g(th, z);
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
                    pj4.g(th, z);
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
                        pj4.g(e, false);
                    }
                    if (this.c == 0 && (httpURLConnection = this.g) != null) {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            if (headerFields != null && (list = headerFields.get("content-Length")) != null && !list.isEmpty() && (str = list.get(0)) != null) {
                                this.c = Utilities.z(str).intValue();
                            }
                        } catch (Exception e2) {
                            pj4.g(e2, true);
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
                                            pj4.g(e, true);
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
                                            pj4.g(th, true);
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
                        pj4.g(th5, true);
                    }
                }
                if (z2 && (file = dy5Var.q) != null && !file.renameTo(dy5Var.p)) {
                    dy5Var.p = dy5Var.q;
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
            dy5Var.p = dy5Var.q;
        }
        return Boolean.valueOf(z2);
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.h.s.c(new hy5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new hy5(this, (byte) 1));
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        byte b = 0;
        if (bool.booleanValue() || !this.e) {
            py5 py5Var = this.h;
            dy5 dy5Var = this.a;
            String str = dy5Var.e;
            File file = dy5Var.p;
            ThreadLocal threadLocal = py5.I;
            py5Var.s.b(new wy2(py5Var, str, 0, file, (byte) 1));
        } else {
            py5 py5Var2 = this.h;
            String str2 = this.a.e;
            ThreadLocal threadLocal2 = py5.I;
            py5Var2.s.b(new tx5(py5Var2, str2, b));
        }
        Utilities.d.b(new iy5(this, bool, b));
        this.h.s.c(new hy5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public ky5(py5 py5Var, dy5 dy5Var, long j) {
        this.h = py5Var;
        this.e = true;
        this.a = dy5Var;
        this.c = j;
    }
}
