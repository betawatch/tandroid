// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class er1 extends r11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ yd2 f;
    public final /* synthetic */ zv1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ er1(zv1 zv1Var, int i, Object obj, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.h = obj;
        this.f = yd2Var;
    }

    @Override // r11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.h3(new be((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    bm.h3(new be((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // r11
    public final void d() {
        byte b = this.d;
        yd2 yd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.Ac = i;
                zv1Var.Bc = 1;
                zv1Var.Cc = (CharacterStyle) obj;
                yd2Var.invalidate();
                break;
            default:
                zv1Var.Ac = i;
                zv1Var.Bc = 3;
                zv1Var.Dc = (String) obj;
                yd2Var.invalidate();
                break;
        }
    }
}
