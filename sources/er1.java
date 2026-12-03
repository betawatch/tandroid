// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class er1 extends k11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ md2 f;
    public final /* synthetic */ cw1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ er1(cw1 cw1Var, int i, Object obj, md2 md2Var, byte b) {
        this.d = b;
        this.g = cw1Var;
        this.e = i;
        this.h = obj;
        this.f = md2Var;
    }

    @Override // k11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pl.f3(new he((Object) this, this.e, (byte) 14), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    pl.f3(new he((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k11
    public final void d() {
        byte b = this.d;
        md2 md2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        cw1 cw1Var = this.g;
        switch (b) {
            case 0:
                cw1Var.pc = i;
                cw1Var.qc = 1;
                cw1Var.rc = (CharacterStyle) obj;
                md2Var.invalidate();
                break;
            default:
                cw1Var.pc = i;
                cw1Var.qc = 3;
                cw1Var.sc = (String) obj;
                md2Var.invalidate();
                break;
        }
    }
}
