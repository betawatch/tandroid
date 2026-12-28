// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ c29(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                loa loaVar = (loa) frameLayout;
                if (loaVar.e.h() && loaVar.h.getCurrentPosition() != 0) {
                    loaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        z35.c1(false, ml0.a(i).b());
                        break;
                    } else {
                        w45 w45Var = new w45(loaVar.getContext(), i, loaVar.c, null, null);
                        w45Var.W0(ml0.a(i).c(loaVar.c));
                        w45Var.show();
                        break;
                    }
                }
                break;
            default:
                uqa uqaVar = (uqa) frameLayout;
                e eVar = uqaVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    xjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    uqaVar.b1(this.c, uqaVar.c1, eVar);
                    break;
                }
        }
    }
}
