// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class at1 extends j31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dg2 f;
    public final /* synthetic */ wx1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ at1(wx1 wx1Var, int i, Object obj, dg2 dg2Var, byte b) {
        this.d = b;
        this.g = wx1Var;
        this.e = i;
        this.h = obj;
        this.f = dg2Var;
    }

    @Override // j31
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

    @Override // j31
    public final void d() {
        byte b = this.d;
        dg2 dg2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        wx1 wx1Var = this.g;
        switch (b) {
            case 0:
                wx1Var.Fc = i;
                wx1Var.Gc = 1;
                wx1Var.Hc = (CharacterStyle) obj;
                dg2Var.invalidate();
                break;
            default:
                wx1Var.Fc = i;
                wx1Var.Gc = 3;
                wx1Var.Ic = (String) obj;
                dg2Var.invalidate();
                break;
        }
    }
}
