// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ct1 extends l31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ eg2 f;
    public final /* synthetic */ yx1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ct1(yx1 yx1Var, int i, Object obj, eg2 eg2Var, byte b) {
        this.d = b;
        this.g = yx1Var;
        this.e = i;
        this.h = obj;
        this.f = eg2Var;
    }

    @Override // l31
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cn.h3(new cf((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    cn.h3(new cf((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // l31
    public final void d() {
        byte b = this.d;
        eg2 eg2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        yx1 yx1Var = this.g;
        switch (b) {
            case 0:
                yx1Var.Fc = i;
                yx1Var.Gc = 1;
                yx1Var.Hc = (CharacterStyle) obj;
                eg2Var.invalidate();
                break;
            default:
                yx1Var.Fc = i;
                yx1Var.Gc = 3;
                yx1Var.Ic = (String) obj;
                eg2Var.invalidate();
                break;
        }
    }
}
