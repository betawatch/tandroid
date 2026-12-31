// default package

import android.util.Log;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class b5g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b5g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.l != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        t9g t9gVar = (t9g) this.b;
        synchronized (t9gVar.H.a) {
            if (!t9gVar.n && t9gVar.e <= 0) {
                if (t9gVar.H.s() <= 1) {
                    x xVar = t9gVar.H;
                    if (xVar.k) {
                    }
                }
                t9gVar.H.p(t9gVar);
                t9gVar.H.w();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        n9g n9gVar;
        qce qceVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((WallpapersListActivity) this.b).M0(false);
                break;
            case 1:
                r9f r9fVar = (r9f) ((i9b) this.b).b;
                long j = r9fVar.e;
                LinkedHashMap linkedHashMap = y93.a;
                synchronized (y93.class) {
                }
                Locale locale = Locale.US;
                b94 b94Var = new b94("Muxer error", new IllegalStateException(qp8.n(j, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                dc3 dc3Var = r9fVar.o;
                if (dc3Var != null) {
                    v9f v9fVar = dc3Var.q;
                    v9fVar.getClass();
                    v9fVar.c(b94Var);
                    break;
                } else {
                    r9fVar.m.f(new c94().a(), b94Var);
                    break;
                }
            case 2:
                ((i6g) this.b).invalidateSelf();
                break;
            case 3:
                n6g n6gVar = (n6g) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file.exists()) {
                    length += n6g.l0(file, Boolean.FALSE);
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file2.exists()) {
                    length += n6g.l0(file2, null);
                }
                long j2 = length;
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                pm.h3(new s40(n6gVar, j2, file3.exists() ? n6g.l0(file3, Boolean.TRUE) : 0L, (byte) 5));
                break;
            case 4:
                ((n7g) ((nv5) ((jb) this.b).b).b).w.c();
                break;
            case 5:
                ((j7g) this.b).d(false, true);
                break;
            case 6:
                p7g p7gVar = (p7g) this.b;
                pm.i3(new o7g(p7gVar.a, p7gVar.b, b), 500L);
                break;
            case 7:
                q9g.s((n9g) this.b);
                break;
            case 8:
                p9g p9gVar = (p9g) this.b;
                int i = p9gVar.a;
                long j3 = p9gVar.c;
                for (n9g n9gVar2 : q9g.a.values()) {
                    if (n9gVar2.b == i && !n9gVar2.k && n9gVar2.z != 0) {
                        if (j3 != 0) {
                            n9gVar = (n9gVar2.o && n9gVar2.n == j3) ? n9gVar2 : null;
                        } else if (n9gVar2.l == p9gVar.b && n9gVar2.d > 0) {
                        }
                        if (n9gVar != null) {
                            q9g.E();
                            break;
                        } else {
                            int i2 = n9gVar.b;
                            if (j3 != 0) {
                                m1e m1eVar = new m1e();
                                m1eVar.bot = gg7.w1(i2).s1(j3);
                                m1eVar.hash = p9gVar.d;
                                qceVar = m1eVar;
                            } else {
                                qce qceVar2 = new qce();
                                qceVar2.peer = gg7.w1(i2).n1(n9gVar.c);
                                qceVar2.msg_id = n9gVar.d;
                                qceVar2.hash = p9gVar.d;
                                qceVar = qceVar2;
                            }
                            p9gVar.f = ConnectionsManager.getInstance(i).sendRequest(qceVar, new oka(p9gVar, (byte) 27));
                            break;
                        }
                    }
                }
                if (n9gVar != null) {
                }
                break;
            case 9:
                a();
                break;
            case 10:
                gcg gcgVar = (gcg) this.b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + gcgVar.a.getAction() + " finishing.");
                gcgVar.b.trySetResult(null);
                break;
            default:
                sca scaVar = (sca) this.b;
                ((cw9) scaVar.e).i(new gpf(scaVar, (byte) 16));
                break;
        }
    }
}
