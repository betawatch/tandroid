// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ dy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                cla claVar = (cla) frameLayout;
                if (claVar.e.h() && claVar.h.getCurrentPosition() != 0) {
                    claVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        pz4.a1(false, ak0.a(i).b());
                        break;
                    } else {
                        m05 m05Var = new m05(claVar.getContext(), i, claVar.c, null, null);
                        m05Var.V0(ak0.a(i).c(claVar.c));
                        m05Var.show();
                        break;
                    }
                }
                break;
            default:
                foa foaVar = (foa) frameLayout;
                e eVar = foaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    vgb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    foaVar.U0(this.c, foaVar.m1, eVar);
                    break;
                }
        }
    }
}
