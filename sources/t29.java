// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ t29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                opa opaVar = (opa) frameLayout;
                if (opaVar.e.h() && opaVar.h.getCurrentPosition() != 0) {
                    opaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        w25.a1(false, zk0.a(i).b());
                        break;
                    } else {
                        s35 s35Var = new s35(opaVar.getContext(), i, opaVar.c, null, null);
                        s35Var.V0(zk0.a(i).c(opaVar.c));
                        s35Var.show();
                        break;
                    }
                }
                break;
            default:
                tsa tsaVar = (tsa) frameLayout;
                e eVar = tsaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    zlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    tsaVar.Y0(this.c, tsaVar.m1, eVar);
                    break;
                }
        }
    }
}
