// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mr1 extends u11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ td2 f;
    public final /* synthetic */ hw1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mr1(hw1 hw1Var, int i, Object obj, td2 td2Var, byte b) {
        this.d = b;
        this.g = hw1Var;
        this.e = i;
        this.h = obj;
        this.f = td2Var;
    }

    @Override // u11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    am.g3(new ae((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    am.g3(new ae((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        td2 td2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        hw1 hw1Var = this.g;
        switch (b) {
            case 0:
                hw1Var.yc = i;
                hw1Var.zc = 1;
                hw1Var.Ac = (CharacterStyle) obj;
                td2Var.invalidate();
                break;
            default:
                hw1Var.yc = i;
                hw1Var.zc = 3;
                hw1Var.Bc = (String) obj;
                td2Var.invalidate();
                break;
        }
    }
}
