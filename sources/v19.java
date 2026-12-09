// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v19 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ v19(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                goa goaVar = (goa) frameLayout;
                if (goaVar.e.h() && goaVar.h.getCurrentPosition() != 0) {
                    goaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        d25.a1(false, yk0.a(i).b());
                        break;
                    } else {
                        a35 a35Var = new a35(goaVar.getContext(), i, goaVar.c, null, null);
                        a35Var.V0(yk0.a(i).c(goaVar.c));
                        a35Var.show();
                        break;
                    }
                }
                break;
            default:
                kra kraVar = (kra) frameLayout;
                e eVar = kraVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    gkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    kraVar.Y0(this.c, kraVar.m1, eVar);
                    break;
                }
        }
    }
}
