// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k19 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ k19(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                aoa aoaVar = (aoa) frameLayout;
                if (aoaVar.e.h() && aoaVar.h.getCurrentPosition() != 0) {
                    aoaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        d25.a1(false, zk0.a(i).b());
                        break;
                    } else {
                        a35 a35Var = new a35(aoaVar.getContext(), i, aoaVar.c, null, null);
                        a35Var.V0(zk0.a(i).c(aoaVar.c));
                        a35Var.show();
                        break;
                    }
                }
                break;
            default:
                era eraVar = (era) frameLayout;
                e eVar = eraVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    bkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    eraVar.Y0(this.c, eraVar.m1, eVar);
                    break;
                }
        }
    }
}
