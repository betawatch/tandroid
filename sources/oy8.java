// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ oy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                sja sjaVar = (sja) frameLayout;
                if (sjaVar.e.h() && sjaVar.h.getCurrentPosition() != 0) {
                    sjaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        i15.c1(false, gl0.a(i).b());
                        break;
                    } else {
                        d25 d25Var = new d25(sjaVar.getContext(), i, sjaVar.c, null, null);
                        d25Var.W0(gl0.a(i).c(sjaVar.c));
                        d25Var.show();
                        break;
                    }
                }
                break;
            default:
                tla tlaVar = (tla) frameLayout;
                e eVar = tlaVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    neb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    tlaVar.b1(this.c, tlaVar.c1, eVar);
                    break;
                }
        }
    }
}
