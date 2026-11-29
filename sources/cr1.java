// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cr1 extends l11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bd2 f;
    public final /* synthetic */ zv1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ cr1(zv1 zv1Var, int i, Object obj, bd2 bd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.h = obj;
        this.f = bd2Var;
    }

    @Override // l11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hm.d3(new ze((Object) this, this.e, (byte) 14), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    hm.d3(new ze((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // l11
    public final void d() {
        byte b = this.d;
        bd2 bd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.oc = i;
                zv1Var.pc = 1;
                zv1Var.qc = (CharacterStyle) obj;
                bd2Var.invalidate();
                break;
            default:
                zv1Var.oc = i;
                zv1Var.pc = 3;
                zv1Var.rc = (String) obj;
                bd2Var.invalidate();
                break;
        }
    }
}
