// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ m09(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                mna mnaVar = (mna) frameLayout;
                if (mnaVar.e.h() && mnaVar.h.getCurrentPosition() != 0) {
                    mnaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        z05.a1(false, tk0.a(i).b());
                        break;
                    } else {
                        w15 w15Var = new w15(mnaVar.getContext(), i, mnaVar.c, null, null);
                        w15Var.V0(tk0.a(i).c(mnaVar.c));
                        w15Var.show();
                        break;
                    }
                }
                break;
            default:
                oqa oqaVar = (oqa) frameLayout;
                e eVar = oqaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    oqaVar.Y0(this.c, oqaVar.m1, eVar);
                    break;
                }
        }
    }
}
