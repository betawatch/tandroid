// default package

import android.util.Log;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e5g(Object obj, byte b) {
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
        o9g o9gVar = (o9g) this.b;
        synchronized (o9gVar.H.a) {
            if (!o9gVar.n && o9gVar.e <= 0) {
                if (o9gVar.H.s() <= 1) {
                    x xVar = o9gVar.H;
                    if (xVar.k) {
                    }
                }
                o9gVar.H.p(o9gVar);
                o9gVar.H.w();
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
        i9g i9gVar;
        wce wceVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                s9f s9fVar = (s9f) ((d4b) this.b).b;
                long j = s9fVar.e;
                LinkedHashMap linkedHashMap = t83.a;
                synchronized (t83.class) {
                }
                Locale locale = Locale.US;
                j74 j74Var = new j74("Muxer error", new IllegalStateException(qm8.n(j, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                za3 za3Var = s9fVar.o;
                if (za3Var != null) {
                    x9f x9fVar = za3Var.q;
                    x9fVar.getClass();
                    x9fVar.c(j74Var);
                    break;
                } else {
                    s9fVar.m.e(new k74().a(), j74Var);
                    break;
                }
            case 1:
                ((e6g) this.b).invalidateSelf();
                break;
            case 2:
                j6g j6gVar = (j6g) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file.exists()) {
                    length += j6g.k0(file, Boolean.FALSE);
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file2.exists()) {
                    length += j6g.k0(file2, null);
                }
                long j2 = length;
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                pm.h3(new r40(j6gVar, j2, file3.exists() ? j6g.k0(file3, Boolean.TRUE) : 0L, (byte) 5));
                break;
            case 3:
                ((i7g) ((ot5) ((jb) this.b).b).b).w.c();
                break;
            case 4:
                ((e7g) this.b).d(false, true);
                break;
            case 5:
                k7g k7gVar = (k7g) this.b;
                pm.i3(new j7g(k7gVar.a, k7gVar.b, b), 500L);
                break;
            case 6:
                l9g.s((i9g) this.b);
                break;
            case 7:
                k9g k9gVar = (k9g) this.b;
                int i = k9gVar.a;
                long j3 = k9gVar.c;
                for (i9g i9gVar2 : l9g.a.values()) {
                    if (i9gVar2.b == i && !i9gVar2.k && i9gVar2.z != 0) {
                        if (j3 != 0) {
                            i9gVar = (i9gVar2.o && i9gVar2.n == j3) ? i9gVar2 : null;
                        } else if (i9gVar2.l == k9gVar.b && i9gVar2.d > 0) {
                        }
                        if (i9gVar != null) {
                            l9g.E();
                            break;
                        } else {
                            int i2 = i9gVar.b;
                            if (j3 != 0) {
                                r1e r1eVar = new r1e();
                                r1eVar.bot = rd7.w1(i2).s1(j3);
                                r1eVar.hash = k9gVar.d;
                                wceVar = r1eVar;
                            } else {
                                wce wceVar2 = new wce();
                                wceVar2.peer = rd7.w1(i2).n1(i9gVar.c);
                                wceVar2.msg_id = i9gVar.d;
                                wceVar2.hash = k9gVar.d;
                                wceVar = wceVar2;
                            }
                            k9gVar.f = ConnectionsManager.getInstance(i).sendRequest(wceVar, new xfa(k9gVar, (byte) 27));
                            break;
                        }
                    }
                }
                if (i9gVar != null) {
                }
                break;
            case 8:
                a();
                break;
            case 9:
                dcg dcgVar = (dcg) this.b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + dcgVar.a.getAction() + " finishing.");
                dcgVar.b.trySetResult(null);
                break;
            default:
                m7g m7gVar = (m7g) this.b;
                ((ur9) m7gVar.e).i(new epf(m7gVar, (byte) 16));
                break;
        }
    }
}
