// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ cy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                bla blaVar = (bla) frameLayout;
                if (blaVar.e.h() && blaVar.h.getCurrentPosition() != 0) {
                    blaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        qz4.a1(false, ak0.a(i).b());
                        break;
                    } else {
                        n05 n05Var = new n05(blaVar.getContext(), i, blaVar.c, null, null);
                        n05Var.V0(ak0.a(i).c(blaVar.c));
                        n05Var.show();
                        break;
                    }
                }
                break;
            default:
                eoa eoaVar = (eoa) frameLayout;
                e eVar = eoaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    ugb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    eoaVar.U0(this.c, eoaVar.m1, eVar);
                    break;
                }
        }
    }
}
