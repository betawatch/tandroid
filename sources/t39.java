// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t39 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ t39(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                eqa eqaVar = (eqa) frameLayout;
                if (eqaVar.e.h() && eqaVar.h.getCurrentPosition() != 0) {
                    eqaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        a45.c1(false, ml0.a(i).b());
                        break;
                    } else {
                        x45 x45Var = new x45(eqaVar.getContext(), i, eqaVar.c, null, null);
                        x45Var.W0(ml0.a(i).c(eqaVar.c));
                        x45Var.show();
                        break;
                    }
                }
                break;
            default:
                nsa nsaVar = (nsa) frameLayout;
                e eVar = nsaVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    rlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    nsaVar.b1(this.c, nsaVar.c1, eVar);
                    break;
                }
        }
    }
}
