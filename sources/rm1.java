// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ rm1(ku1 ku1Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xcd xcdVar;
        int i;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        ku1 ku1Var = this.b;
        n57 n57Var = this.c;
        switch (b) {
            case 0:
                n57 n57Var2 = this.c;
                fec fecVar = n57Var2.k.media;
                if (fecVar != null && (xcdVar = fecVar.webpage) != null && xcdVar.cached_page != null) {
                    gz1 gz1Var = ku1Var.g4;
                    if (gz1Var != null) {
                        String str = xcdVar.url;
                        ib4 ib4Var = gz1Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ib4Var.a) || uptimeMillis - ib4Var.b >= 1000) {
                            ib4Var.a = str;
                            ib4Var.b = uptimeMillis;
                            gz1Var.a(n57Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(n57Var2) == null) {
                        ku1Var.createArticleViewer(false).L(n57Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                ku1 ku1Var2 = this.b;
                ku1Var2.getClass();
                ku1Var2.Eb(n57Var.j1(), 0, true, 0, true, 0, null, null, new sn1(ku1Var2, b2));
                if (ku1Var2.E6.isEmpty()) {
                    ku1Var2.Ec(false);
                    break;
                }
                break;
            case 2:
                ku1Var.getMessagesController().Q3(ku1Var.e, ku1Var.f, n57Var.j1(), true, false, false);
                ku1Var.T3 = null;
                break;
            case 3:
                if (!n57.Z4(n57Var.k)) {
                    MediaController.x().Q(n57Var);
                    break;
                } else {
                    ku1Var.Ha(null, n57Var);
                    break;
                }
            case 4:
                int S1 = n57Var.S1();
                a9c a9cVar = n57Var.k;
                int i2 = a9cVar.id;
                long E0 = n57.E0(a9cVar);
                ku1 ku1Var3 = this.b;
                ku1Var3.Eb(S1, i2, true, E0 == ku1Var3.i7 ? 1 : 0, false, 0, null, ((nbc) n57Var.k.action).answer.option, null);
                break;
            case 5:
                int S12 = n57Var.S1();
                a9c a9cVar2 = n57Var.k;
                int i3 = a9cVar2.id;
                long E02 = n57.E0(a9cVar2);
                ku1 ku1Var4 = this.b;
                ku1Var4.Eb(S12, i3, true, E02 == ku1Var4.i7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int S13 = n57Var.S1();
                a9c a9cVar3 = n57Var.k;
                int i4 = a9cVar3.id;
                long E03 = n57.E0(a9cVar3);
                ku1 ku1Var5 = this.b;
                ku1Var5.m(S13, i4, true, E03 == ku1Var5.i7 ? 1 : 0, false, 0);
                break;
            case 7:
                a9c a9cVar4 = n57Var.k;
                int i5 = a9cVar4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                a9cVar4.destroyTime = ku1Var.getConnectionsManager().getCurrentTime() + i;
                n57Var.k.destroyTimeMillis = ku1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (ku1Var.h == null) {
                    ku1Var.getMessagesController().B3(ku1Var.q6, n57Var.j1(), null, i, 0L, z);
                    break;
                } else {
                    ku1Var.getMessagesController().A3(ku1Var.q6, i, n57Var.k.random_id);
                    break;
                }
            default:
                d41.b0(ku1Var).c(md6.M0(2131754481, null)).j();
                ku1Var.lb(n57Var);
                ku1Var.nb(n57Var);
                break;
        }
    }
}
