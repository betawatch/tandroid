// default package

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mo7 {
    public final gj2 a;
    public final OutputStream b;
    public final BufferedInputStream c;
    public int d;
    public int e;
    public String f;
    public int g;
    public HashMap h;
    public final HashMap i;
    public lo7 j;
    public final String k;
    public String l;
    public final /* synthetic */ qo7 m;

    public mo7(qo7 qo7Var, gj2 gj2Var, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.m = qo7Var;
        this.a = gj2Var;
        this.c = new BufferedInputStream(inputStream, TLObject.FLAG_13);
        this.b = outputStream;
        this.k = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.i = new HashMap();
    }

    public static void b(String str, HashMap hashMap) {
        String trim;
        String str2;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(61);
            if (indexOf >= 0) {
                trim = qo7.a(nextToken.substring(0, indexOf)).trim();
                str2 = qo7.a(nextToken.substring(indexOf + 1));
            } else {
                trim = qo7.a(nextToken).trim();
                str2 = "";
            }
            List list = (List) hashMap.get(trim);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(trim, list);
            }
            list.add(str2);
        }
    }

    public static int d(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public final void a(BufferedReader bufferedReader, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        String a;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(readLine);
            if (!stringTokenizer.hasMoreTokens()) {
                throw new po7("BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            hashMap.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new po7("BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(63);
            if (indexOf >= 0) {
                b(nextToken.substring(indexOf + 1), hashMap2);
                a = qo7.a(nextToken.substring(0, indexOf));
            } else {
                a = qo7.a(nextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.l = stringTokenizer.nextToken();
            } else {
                this.l = "HTTP/1.1";
                qo7.d.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String readLine2 = bufferedReader.readLine();
            while (readLine2 != null && !readLine2.trim().isEmpty()) {
                int indexOf2 = readLine2.indexOf(58);
                if (indexOf2 >= 0) {
                    hashMap3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                }
                readLine2 = bufferedReader.readLine();
            }
            hashMap.put("uri", a);
        } catch (IOException e) {
            throw new po7("SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0092 A[Catch: po7 -> 0x0141, IOException -> 0x0153, SSLException -> 0x0174, SocketTimeoutException -> 0x019b, SocketException -> 0x019d, all -> 0x019f, TryCatch #8 {po7 -> 0x0141, blocks: (B:3:0x0015, B:5:0x001f, B:9:0x0028, B:11:0x0035, B:13:0x003e, B:15:0x0044, B:16:0x004d, B:19:0x0076, B:20:0x0080, B:50:0x0088, B:23:0x008e, B:25:0x0092, B:28:0x00b8, B:31:0x00c3, B:34:0x00e0, B:37:0x00e9, B:39:0x00f2, B:44:0x00ff, B:45:0x0104, B:47:0x0105, B:48:0x0126, B:54:0x0127, B:55:0x0132, B:59:0x0133, B:60:0x013e, B:58:0x0140), top: B:2:0x0015, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0105 A[Catch: po7 -> 0x0141, IOException -> 0x0153, SSLException -> 0x0174, SocketTimeoutException -> 0x019b, SocketException -> 0x019d, all -> 0x019f, TryCatch #8 {po7 -> 0x0141, blocks: (B:3:0x0015, B:5:0x001f, B:9:0x0028, B:11:0x0035, B:13:0x003e, B:15:0x0044, B:16:0x004d, B:19:0x0076, B:20:0x0080, B:50:0x0088, B:23:0x008e, B:25:0x0092, B:28:0x00b8, B:31:0x00c3, B:34:0x00e0, B:37:0x00e9, B:39:0x00f2, B:44:0x00ff, B:45:0x0104, B:47:0x0105, B:48:0x0126, B:54:0x0127, B:55:0x0132, B:59:0x0133, B:60:0x013e, B:58:0x0140), top: B:2:0x0015, outer: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int D;
        HashMap hashMap = this.i;
        qo7 qo7Var = this.m;
        gj2 gj2Var = this.a;
        BufferedInputStream bufferedInputStream = this.c;
        OutputStream outputStream = this.b;
        try {
            try {
                try {
                    try {
                        byte[] bArr = new byte[TLObject.FLAG_13];
                        boolean z = false;
                        this.d = 0;
                        this.e = 0;
                        bufferedInputStream.mark(TLObject.FLAG_13);
                        try {
                            int read = bufferedInputStream.read(bArr, 0, TLObject.FLAG_13);
                            if (read == -1) {
                                qo7.c(bufferedInputStream);
                                qo7.c(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            while (read > 0) {
                                int i = this.e + read;
                                this.e = i;
                                int d = d(i, bArr);
                                this.d = d;
                                if (d > 0) {
                                    break;
                                }
                                int i2 = this.e;
                                read = bufferedInputStream.read(bArr, i2, 8192 - i2);
                            }
                            if (this.d < this.e) {
                                bufferedInputStream.reset();
                                bufferedInputStream.skip(this.d);
                            }
                            this.h = new HashMap();
                            hashMap.clear();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                            HashMap hashMap2 = new HashMap();
                            a(bufferedReader, hashMap2, this.h, hashMap);
                            String str = this.k;
                            if (str != null) {
                                hashMap.put("remote-addr", str);
                                hashMap.put("http-client-ip", str);
                            }
                            String str2 = (String) hashMap2.get("method");
                            if (str2 != null) {
                                try {
                                    D = x07.D(str2);
                                } catch (IllegalArgumentException unused) {
                                }
                                this.g = D;
                                if (D != 0) {
                                    throw new po7("BAD REQUEST: Syntax error. HTTP verb " + ((String) hashMap2.get("method")) + " unhandled.");
                                }
                                this.f = (String) hashMap2.get("uri");
                                this.j = new lo7(hashMap);
                                String str3 = (String) hashMap.get("connection");
                                boolean z2 = "HTTP/1.1".equals(this.l) && (str3 == null || !str3.matches("(?i).*close.*"));
                                oo7 d2 = qo7Var.d(this);
                                String str4 = (String) hashMap.get("accept-encoding");
                                this.j.h();
                                d2.h = this.g;
                                if (qo7.f(d2) && str4 != null && str4.contains("gzip")) {
                                    z = true;
                                }
                                d2.r = z;
                                d2.s = z2;
                                d2.d(outputStream);
                                if (!z2 || d2.b()) {
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                qo7.c(d2);
                                gj2Var.clear();
                                return;
                            }
                            D = 0;
                            this.g = D;
                            if (D != 0) {
                            }
                        } catch (SSLException e) {
                            throw e;
                        } catch (IOException unused2) {
                            qo7.c(bufferedInputStream);
                            qo7.c(outputStream);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                    } catch (po7 e2) {
                        qo7.b(e2.a, "text/plain", e2.getMessage()).d(outputStream);
                        qo7.c(outputStream);
                    }
                } catch (SSLException e3) {
                    qo7.b(29, "text/plain", "SSL PROTOCOL FAILURE: " + e3.getMessage()).d(outputStream);
                    qo7.c(outputStream);
                } catch (IOException e4) {
                    qo7.b(29, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e4.getMessage()).d(outputStream);
                    qo7.c(outputStream);
                }
            } catch (SocketException e5) {
                throw e5;
            } catch (SocketTimeoutException e6) {
                throw e6;
            }
        } finally {
            qo7.c(null);
            gj2Var.clear();
        }
    }
}
