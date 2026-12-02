// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ks1 extends jf2 {
    public final /* synthetic */ bw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(bw1 bw1Var, Context context) {
        super(context);
        this.f = bw1Var;
    }

    @Override // jf2
    public final void a(boolean z) {
        bw1 bw1Var = this.f;
        bw1Var.F5();
        bw1Var.D5();
        bw1Var.G5();
        bw1Var.H5();
        ht1 ht1Var = bw1Var.Qb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            bw1Var.N7();
        } else {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
    }
}
