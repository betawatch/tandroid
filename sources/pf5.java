// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pf5 {
    public final int a;
    public final String b;
    public final c c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int j;
    public k4f k;
    public long l;
    public final lf5 m;
    public final lf5 n;
    public final lf5 o;
    public int i = -1;
    public final t04 p = new t04(this, 12);

    /* JADX WARN: Type inference failed for: r0v1, types: [lf5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [lf5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [lf5] */
    public pf5(int i, String str, c cVar) {
        final byte b = 0;
        this.m = new Runnable(this) { // from class: lf5
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                pf5 pf5Var = this.b;
                switch (b2) {
                    case 0:
                        pf5Var.e();
                        break;
                    case 1:
                        if (pf5Var.d) {
                            pf5Var.d("URL expired; renewing connection");
                            pf5Var.a();
                            pf5Var.e();
                            break;
                        }
                        break;
                    default:
                        pf5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.n = new Runnable(this) { // from class: lf5
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                pf5 pf5Var = this.b;
                switch (b22) {
                    case 0:
                        pf5Var.e();
                        break;
                    case 1:
                        if (pf5Var.d) {
                            pf5Var.d("URL expired; renewing connection");
                            pf5Var.a();
                            pf5Var.e();
                            break;
                        }
                        break;
                    default:
                        pf5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.o = new Runnable(this) { // from class: lf5
            public final /* synthetic */ pf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                pf5 pf5Var = this.b;
                switch (b22) {
                    case 0:
                        pf5Var.e();
                        break;
                    case 1:
                        if (pf5Var.d) {
                            pf5Var.d("URL expired; renewing connection");
                            pf5Var.a();
                            pf5Var.e();
                            break;
                        }
                        break;
                    default:
                        pf5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        this.a = i;
        this.b = str;
        this.c = cVar;
    }

    public static String b(l4f l4fVar) {
        String str;
        pu5 pu5Var;
        switch (l4fVar.a) {
            case 1:
                str = "NOT_IN_CREATED_STATE";
                break;
            case 2:
                str = "SOCKET_INPUT_STREAM_FAILURE";
                break;
            case 3:
                str = "SOCKET_OUTPUT_STREAM_FAILURE";
                break;
            case 4:
                str = "OPENING_HAHDSHAKE_REQUEST_FAILURE";
                break;
            case 5:
                str = "OPENING_HANDSHAKE_RESPONSE_FAILURE";
                break;
            case 6:
                str = "STATUS_LINE_EMPTY";
                break;
            case 7:
                str = "STATUS_LINE_BAD_FORMAT";
                break;
            case 8:
                str = "NOT_SWITCHING_PROTOCOLS";
                break;
            case 9:
                str = "HTTP_HEADER_FAILURE";
                break;
            case 10:
                str = "NO_UPGRADE_HEADER";
                break;
            case 11:
                str = "NO_WEBSOCKET_IN_UPGRADE_HEADER";
                break;
            case 12:
                str = "NO_CONNECTION_HEADER";
                break;
            case 13:
                str = "NO_UPGRADE_IN_CONNECTION_HEADER";
                break;
            case 14:
                str = "NO_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 15:
                str = "UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 16:
                str = "EXTENSION_PARSE_ERROR";
                break;
            case 17:
                str = "UNSUPPORTED_EXTENSION";
                break;
            case 18:
                str = "EXTENSIONS_CONFLICT";
                break;
            case 19:
                str = "UNSUPPORTED_PROTOCOL";
                break;
            case 20:
                str = "INSUFFICENT_DATA";
                break;
            case 21:
                str = "INVALID_PAYLOAD_LENGTH";
                break;
            case 22:
                str = "TOO_LONG_PAYLOAD";
                break;
            case 23:
                str = "INSUFFICIENT_MEMORY_FOR_PAYLOAD";
                break;
            case 24:
                str = "INTERRUPTED_IN_READING";
                break;
            case 25:
                str = "IO_ERROR_IN_READING";
                break;
            case 26:
                str = "IO_ERROR_IN_WRITING";
                break;
            case 27:
                str = "FLUSH_ERROR";
                break;
            case 28:
                str = "NON_ZERO_RESERVED_BITS";
                break;
            case 29:
                str = "UNEXPECTED_RESERVED_BIT";
                break;
            case q28.S /* 30 */:
                str = "FRAME_MASKED";
                break;
            case 31:
                str = "UNKNOWN_OPCODE";
                break;
            case 32:
                str = "FRAGMENTED_CONTROL_FRAME";
                break;
            case 33:
                str = "UNEXPECTED_CONTINUATION_FRAME";
                break;
            case 34:
                str = "CONTINUATION_NOT_CLOSED";
                break;
            case 35:
                str = "TOO_LONG_CONTROL_FRAME_PAYLOAD";
                break;
            case 36:
                str = "MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 37:
                str = "TEXT_MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 38:
                str = "UNEXPECTED_ERROR_IN_READING_THREAD";
                break;
            case 39:
                str = "UNEXPECTED_ERROR_IN_WRITING_THREAD";
                break;
            case 40:
                str = "PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER";
                break;
            case 41:
                str = "PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS";
                break;
            case 42:
                str = "COMPRESSION_ERROR";
                break;
            case 43:
                str = "DECOMPRESSION_ERROR";
                break;
            case 44:
                str = "SOCKET_CONNECT_ERROR";
                break;
            case 45:
                str = "PROXY_HANDSHAKE_ERROR";
                break;
            case 46:
                str = "SOCKET_OVERLAY_ERROR";
                break;
            case 47:
                str = "SSL_HANDSHAKE_ERROR";
                break;
            case 48:
                str = "NO_MORE_FRAME";
                break;
            case 49:
                str = "HOSTNAME_UNVERIFIED";
                break;
            default:
                str = "null";
                break;
        }
        if (!(l4fVar instanceof g98) || (pu5Var = ((g98) l4fVar).b) == null) {
            return str;
        }
        StringBuilder l = w50.l(str, ", HTTP ");
        l.append(pu5Var.b);
        return l.toString();
    }

    public final void a() {
        StringBuilder sb = new StringBuilder("disconnecting; socket=");
        sb.append(this.k != null);
        sb.append(", subscribed=");
        sb.append(this.e);
        sb.append(", URL request=");
        sb.append(this.i);
        d(sb.toString());
        this.h++;
        this.e = false;
        an.r(this.m);
        an.r(this.n);
        an.r(this.o);
        an.r(this.p);
        if (this.i >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        k4f k4fVar = this.k;
        this.k = null;
        if (k4fVar != null) {
            k4fVar.c();
        }
    }

    public final boolean c(k4f k4fVar, int i) {
        return this.d && this.k == k4fVar && this.h == i;
    }

    public final void d(String str) {
        lk4.b("[gram-wallet-streaming] account=" + this.a + " generation=" + this.h + " " + str);
    }

    public final void e() {
        if (this.d) {
            an.r(this.m);
            final int i = this.h + 1;
            this.h = i;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            d("requesting streaming URL; retry=" + this.j);
            an.i3(this.o, 30000L);
            this.i = ConnectionsManager.getInstance(this.a).sendRequestTyped(new sqc((byte) 27), new oc((byte) 0), new xfe() { // from class: mf5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    pf5 pf5Var = pf5.this;
                    int i2 = i;
                    long j = elapsedRealtime;
                    voc vocVar = (voc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (!pf5Var.d || pf5Var.h != i2) {
                        pf5Var.d("ignoring stale URL response; attempt=" + i2);
                        return;
                    }
                    StringBuilder sb = new StringBuilder("URL response after ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    sb.append(" ms; errorCode=");
                    sb.append(tL_error == null ? "none" : Integer.valueOf(tL_error.code));
                    pf5Var.d(sb.toString());
                    pf5Var.i = -1;
                    an.r(pf5Var.o);
                    if (vocVar == null || TextUtils.isEmpty(vocVar.url)) {
                        pf5Var.f("could not obtain streaming URL");
                        return;
                    }
                    long currentTime = (vocVar.expires - ConnectionsManager.getInstance(pf5Var.a).getCurrentTime()) * 1000;
                    pf5Var.d("URL expires=" + vocVar.expires + ", remaining=" + currentTime + " ms");
                    if (currentTime <= 0) {
                        pf5Var.f("received expired streaming URL");
                        return;
                    }
                    an.i3(pf5Var.n, currentTime);
                    String str = vocVar.url;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    pf5Var.d("opening websocket; attempt=" + i2);
                    try {
                        n4f n4fVar = new n4f();
                        n4fVar.b = (short) 10000;
                        k4f a = n4fVar.a(str);
                        pf5Var.k = a;
                        of5 of5Var = new of5(pf5Var, i2, elapsedRealtime2);
                        lq4 lq4Var = a.d;
                        synchronized (((ArrayList) lq4Var.c)) {
                            ((ArrayList) lq4Var.c).add(of5Var);
                            lq4Var.a = true;
                        }
                        an.i3(pf5Var.o, 30000L);
                        k4f k4fVar = pf5Var.k;
                        k4fVar.getClass();
                        int i3 = 0;
                        gx2 gx2Var = new gx2("ConnectThread", k4fVar, 3, 0 == true ? 1 : 0);
                        lq4 lq4Var2 = k4fVar.d;
                        if (lq4Var2 != null) {
                            ArrayList arrayList = (ArrayList) lq4Var2.q();
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                of5 of5Var2 = (of5) obj3;
                                try {
                                    try {
                                        of5Var2.getClass();
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    of5Var2.getClass();
                                }
                            }
                        }
                        gx2Var.start();
                    } catch (Exception e) {
                        pf5Var.f("could not open websocket: ".concat(e.getClass().getSimpleName()));
                    }
                }
            });
        }
    }

    public final void f(String str) {
        if (this.d) {
            a();
            int i = this.j;
            this.j = i + 1;
            long min = Math.min(30000L, 1000 << Math.min(i, 5)) + ((long) (Math.random() * 500.0d));
            d(str + "; retrying in " + min + " ms");
            an.i3(this.m, min);
        }
    }

    public final void g(String str) {
        d("send -> " + str);
        k4f k4fVar = this.k;
        k4fVar.getClass();
        o4f o4fVar = new o4f();
        o4fVar.a = true;
        o4fVar.e = 1;
        if (str == null || str.length() == 0) {
            o4fVar.g = null;
        } else {
            o4fVar.c(lt7.a(str));
        }
        k4fVar.g(o4fVar);
    }

    public final void h() {
        if (this.d) {
            d("stopping");
            this.d = false;
            a();
        }
    }
}
