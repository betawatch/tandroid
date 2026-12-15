// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ q29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                lpa lpaVar = (lpa) frameLayout;
                if (lpaVar.e.h() && lpaVar.h.getCurrentPosition() != 0) {
                    lpaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        t25.a1(false, zk0.a(i).b());
                        break;
                    } else {
                        p35 p35Var = new p35(lpaVar.getContext(), i, lpaVar.c, null, null);
                        p35Var.V0(zk0.a(i).c(lpaVar.c));
                        p35Var.show();
                        break;
                    }
                }
                break;
            default:
                qsa qsaVar = (qsa) frameLayout;
                e eVar = qsaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    ulb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    qsaVar.Y0(this.c, qsaVar.m1, eVar);
                    break;
                }
        }
    }
}
