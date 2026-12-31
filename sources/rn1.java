// default package

import android.text.style.URLSpan;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ rn1(wu1 wu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z77Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        z77 z77Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                b1d c = ((ha7) obj).c();
                if (z77Var != null && z77Var.k != null) {
                    wu1Var.getMessagesController().e(z77Var, c);
                    break;
                }
                break;
            default:
                wu1Var.t6((URLSpan) obj, true, z77Var, null);
                break;
        }
    }
}
