// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dr1 extends j11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ld2 f;
    public final /* synthetic */ bw1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ dr1(bw1 bw1Var, int i, Object obj, ld2 ld2Var, byte b) {
        this.d = b;
        this.g = bw1Var;
        this.e = i;
        this.h = obj;
        this.f = ld2Var;
    }

    @Override // j11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ol.e3(new ge((Object) this, this.e, (byte) 14), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    ol.e3(new ge((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // j11
    public final void d() {
        byte b = this.d;
        ld2 ld2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        bw1 bw1Var = this.g;
        switch (b) {
            case 0:
                bw1Var.pc = i;
                bw1Var.qc = 1;
                bw1Var.rc = (CharacterStyle) obj;
                ld2Var.invalidate();
                break;
            default:
                bw1Var.pc = i;
                bw1Var.qc = 3;
                bw1Var.sc = (String) obj;
                ld2Var.invalidate();
                break;
        }
    }
}
