// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class br7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sca b;
    public final /* synthetic */ long c;

    public /* synthetic */ br7(sca scaVar, long j, byte b) {
        this.a = b;
        this.b = scaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sca scaVar = this.b;
        switch (b) {
            case 0:
                scaVar.getClass();
                scaVar.C(wu1.ra(j));
                break;
            case 1:
                scaVar.getClass();
                scaVar.C(ProfileActivity.m3(j));
                break;
            default:
                wue wueVar = (wue) scaVar.c;
                FrameLayout g = scaVar.g();
                e eVar = (e) scaVar.b;
                Context context = eVar.getContext();
                if (g != null) {
                    eVar = null;
                }
                c41 v = j41.v(context, eVar, g, 1, this.c, 1, ave.u0(ave.oj, wueVar), ave.u0(ave.qj, wueVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
