// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7g b;
    public final /* synthetic */ long c;

    public /* synthetic */ oo7(m7g m7gVar, long j, byte b) {
        this.a = b;
        this.b = m7gVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        m7g m7gVar = this.b;
        switch (b) {
            case 0:
                m7gVar.getClass();
                m7gVar.V(ku1.ra(j));
                break;
            case 1:
                m7gVar.getClass();
                m7gVar.V(ProfileActivity.m3(j));
                break;
            default:
                ave aveVar = (ave) m7gVar.c;
                FrameLayout o = m7gVar.o();
                e eVar = (e) m7gVar.b;
                Context context = eVar.getContext();
                if (o != null) {
                    eVar = null;
                }
                w31 v = d41.v(context, eVar, o, 1, this.c, 1, eve.u0(eve.oj, aveVar), eve.u0(eve.qj, aveVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
