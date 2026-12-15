// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ n29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                ipa ipaVar = (ipa) frameLayout;
                if (ipaVar.e.h() && ipaVar.h.getCurrentPosition() != 0) {
                    ipaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        r25.a1(false, zk0.a(i).b());
                        break;
                    } else {
                        n35 n35Var = new n35(ipaVar.getContext(), i, ipaVar.c, null, null);
                        n35Var.V0(zk0.a(i).c(ipaVar.c));
                        n35Var.show();
                        break;
                    }
                }
                break;
            default:
                nsa nsaVar = (nsa) frameLayout;
                e eVar = nsaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    nlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    nsaVar.Y0(this.c, nsaVar.m1, eVar);
                    break;
                }
        }
    }
}
