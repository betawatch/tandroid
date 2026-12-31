// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tq1 extends t11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ hc2 f;
    public final /* synthetic */ wu1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ tq1(wu1 wu1Var, int i, Object obj, hc2 hc2Var, byte b) {
        this.d = b;
        this.g = wu1Var;
        this.e = i;
        this.h = obj;
        this.f = hc2Var;
    }

    @Override // t11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pm.i3(new ze((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    pm.i3(new ze((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // t11
    public final void d() {
        byte b = this.d;
        hc2 hc2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        wu1 wu1Var = this.g;
        switch (b) {
            case 0:
                wu1Var.Gc = i;
                wu1Var.Hc = 1;
                wu1Var.Ic = (CharacterStyle) obj;
                hc2Var.invalidate();
                break;
            default:
                wu1Var.Gc = i;
                wu1Var.Hc = 3;
                wu1Var.Jc = (String) obj;
                hc2Var.invalidate();
                break;
        }
    }
}
