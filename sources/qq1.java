// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qq1 extends x01 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yc2 f;
    public final /* synthetic */ ov1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qq1(ov1 ov1Var, int i, Object obj, yc2 yc2Var, byte b) {
        this.d = b;
        this.g = ov1Var;
        this.e = i;
        this.h = obj;
        this.f = yc2Var;
    }

    @Override // x01
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 14), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    gl.e3(new yd((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // x01
    public final void d() {
        byte b = this.d;
        yc2 yc2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        ov1 ov1Var = this.g;
        switch (b) {
            case 0:
                ov1Var.pc = i;
                ov1Var.qc = 1;
                ov1Var.rc = (CharacterStyle) obj;
                yc2Var.invalidate();
                break;
            default:
                ov1Var.pc = i;
                ov1Var.qc = 3;
                ov1Var.sc = (String) obj;
                yc2Var.invalidate();
                break;
        }
    }
}
