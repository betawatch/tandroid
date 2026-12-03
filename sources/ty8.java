// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ ty8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                qla qlaVar = (qla) frameLayout;
                if (qlaVar.e.h() && qlaVar.h.getCurrentPosition() != 0) {
                    qlaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        j05.a1(false, nk0.a(i).b());
                        break;
                    } else {
                        g15 g15Var = new g15(qlaVar.getContext(), i, qlaVar.c, null, null);
                        g15Var.V0(nk0.a(i).c(qlaVar.c));
                        g15Var.show();
                        break;
                    }
                }
                break;
            default:
                toa toaVar = (toa) frameLayout;
                e eVar = toaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    nhb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    toaVar.U0(this.c, toaVar.m1, eVar);
                    break;
                }
        }
    }
}
