// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c66 implements fd, ha9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ c66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        s66 s66Var = this.b;
        s66Var.n1.getOnItemClickListener().d(i, view);
        if (s66Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                s66Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                s66Var.dismiss();
                idVar.dismiss();
                break;
            default:
                idVar.dismiss();
                s66Var.a1();
                break;
        }
    }
}
