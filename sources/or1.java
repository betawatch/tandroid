// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class or1 extends u11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vd2 f;
    public final /* synthetic */ kw1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ or1(kw1 kw1Var, int i, Object obj, vd2 vd2Var, byte b) {
        this.d = b;
        this.g = kw1Var;
        this.e = i;
        this.h = obj;
        this.f = vd2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.g3(new be((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.g3(new be((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        vd2 vd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        kw1 kw1Var = this.g;
        switch (b) {
            case 0:
                kw1Var.uc = i;
                kw1Var.vc = 1;
                kw1Var.wc = (CharacterStyle) obj;
                vd2Var.invalidate();
                break;
            default:
                kw1Var.uc = i;
                kw1Var.vc = 3;
                kw1Var.xc = (String) obj;
                vd2Var.invalidate();
                break;
        }
    }
}
