// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ba5 {
    public final int a;
    public final String b;
    public final c c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int j;
    public x9d k;
    public long l;
    public final y95 m;
    public final y95 n;
    public final y95 o;
    public int i = -1;
    public final ex3 p = new ex3(this, 12);

    /* JADX WARN: Type inference failed for: r0v1, types: [y95] */
    /* JADX WARN: Type inference failed for: r0v2, types: [y95] */
    /* JADX WARN: Type inference failed for: r0v3, types: [y95] */
    public ba5(int i, String str, c cVar) {
        final byte b = 0;
        this.m = new Runnable(this) { // from class: y95
            public final /* synthetic */ ba5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ba5 ba5Var = this.b;
                switch (b2) {
                    case 0:
                        ba5Var.e();
                        break;
                    case 1:
                        if (ba5Var.d) {
                            ba5Var.d("URL expired; renewing connection");
                            ba5Var.a();
                            ba5Var.e();
                            break;
                        }
                        break;
                    default:
                        ba5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.n = new Runnable(this) { // from class: y95
            public final /* synthetic */ ba5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ba5 ba5Var = this.b;
                switch (b22) {
                    case 0:
                        ba5Var.e();
                        break;
                    case 1:
                        if (ba5Var.d) {
                            ba5Var.d("URL expired; renewing connection");
                            ba5Var.a();
                            ba5Var.e();
                            break;
                        }
                        break;
                    default:
                        ba5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.o = new Runnable(this) { // from class: y95
            public final /* synthetic */ ba5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                ba5 ba5Var = this.b;
                switch (b22) {
                    case 0:
                        ba5Var.e();
                        break;
                    case 1:
                        if (ba5Var.d) {
                            ba5Var.d("URL expired; renewing connection");
                            ba5Var.a();
                            ba5Var.e();
                            break;
                        }
                        break;
                    default:
                        ba5Var.f("connection or subscription timed out");
                        break;
                }
            }
        };
        this.a = i;
        this.b = str;
        this.c = cVar;
    }

    public static String b(y9d y9dVar) {
        String str;
        bp5 bp5Var;
        switch (y9dVar.a) {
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
            case uv7.S /* 30 */:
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
        if (!(y9dVar instanceof i28) || (bp5Var = ((i28) y9dVar).b) == null) {
            return str;
        }
        StringBuilder m = o40.m(str, ", HTTP ");
        m.append(bp5Var.b);
        return m.toString();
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
        bm.r(this.m);
        bm.r(this.n);
        bm.r(this.o);
        bm.r(this.p);
        if (this.i >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        x9d x9dVar = this.k;
        this.k = null;
        if (x9dVar != null) {
            x9dVar.c();
        }
    }

    public final boolean c(x9d x9dVar, int i) {
        return this.d && this.k == x9dVar && this.h == i;
    }

    public final void d(String str) {
        cg4.b("[gram-wallet-streaming] account=" + this.a + " generation=" + this.h + " " + str);
    }

    public final void e() {
        if (this.d) {
            bm.r(this.m);
            final int i = this.h + 1;
            this.h = i;
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            d("requesting streaming URL; retry=" + this.j);
            bm.g3(this.o, 30000L);
            this.i = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_toncenter.getStreamingUrl(), new tc((byte) 0), new vmc() { // from class: z95
                /* JADX WARN: Multi-variable type inference failed */
                @Override // vmc
                public final void a(Object obj, Object obj2) {
                    ba5 ba5Var = ba5.this;
                    int i2 = i;
                    long j = elapsedRealtime;
                    TL_toncenter.streamingUrl streamingurl = (TL_toncenter.streamingUrl) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    if (!ba5Var.d || ba5Var.h != i2) {
                        ba5Var.d("ignoring stale URL response; attempt=" + i2);
                        return;
                    }
                    StringBuilder sb = new StringBuilder("URL response after ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    sb.append(" ms; errorCode=");
                    sb.append(tL_error == null ? "none" : Integer.valueOf(tL_error.code));
                    ba5Var.d(sb.toString());
                    ba5Var.i = -1;
                    bm.r(ba5Var.o);
                    if (streamingurl == null || TextUtils.isEmpty(streamingurl.url)) {
                        ba5Var.f("could not obtain streaming URL");
                        return;
                    }
                    long currentTime = (streamingurl.expires - ConnectionsManager.getInstance(ba5Var.a).getCurrentTime()) * 1000;
                    ba5Var.d("URL expires=" + streamingurl.expires + ", remaining=" + currentTime + " ms");
                    if (currentTime <= 0) {
                        ba5Var.f("received expired streaming URL");
                        return;
                    }
                    bm.g3(ba5Var.n, currentTime);
                    String str = streamingurl.url;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    ba5Var.d("opening websocket; attempt=" + i2);
                    try {
                        aad aadVar = new aad();
                        aadVar.b = (short) 10000;
                        x9d a = aadVar.a(str);
                        ba5Var.k = a;
                        aa5 aa5Var = new aa5(ba5Var, i2, elapsedRealtime2);
                        wl4 wl4Var = a.d;
                        synchronized (((ArrayList) wl4Var.c)) {
                            ((ArrayList) wl4Var.c).add(aa5Var);
                            wl4Var.a = true;
                        }
                        bm.g3(ba5Var.o, 30000L);
                        x9d x9dVar = ba5Var.k;
                        x9dVar.getClass();
                        int i3 = 0;
                        gv2 gv2Var = new gv2("ConnectThread", x9dVar, 3, 0 == true ? 1 : 0);
                        wl4 wl4Var2 = x9dVar.d;
                        if (wl4Var2 != null) {
                            ArrayList arrayList = (ArrayList) wl4Var2.u();
                            int size = arrayList.size();
                            while (i3 < size) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                aa5 aa5Var2 = (aa5) obj3;
                                try {
                                    try {
                                        aa5Var2.getClass();
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    aa5Var2.getClass();
                                }
                            }
                        }
                        gv2Var.start();
                    } catch (Exception e) {
                        ba5Var.f("could not open websocket: ".concat(e.getClass().getSimpleName()));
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
            bm.g3(this.m, min);
        }
    }

    public final void g(String str) {
        d("send -> " + str);
        x9d x9dVar = this.k;
        x9dVar.getClass();
        bad badVar = new bad();
        badVar.a = true;
        badVar.e = 1;
        if (str == null || str.length() == 0) {
            badVar.g = null;
        } else {
            badVar.c(an7.a(str));
        }
        x9dVar.g(badVar);
    }

    public final void h() {
        if (this.d) {
            d("stopping");
            this.d = false;
            a();
        }
    }
}
