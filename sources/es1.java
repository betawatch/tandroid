// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class es1 extends k21 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bf2 f;
    public final /* synthetic */ zw1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ es1(zw1 zw1Var, int i, Object obj, bf2 bf2Var, byte b) {
        this.d = b;
        this.g = zw1Var;
        this.e = i;
        this.h = obj;
        this.f = bf2Var;
    }

    @Override // k21
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cm.g3(new ce((Object) this, this.e, (byte) 15), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    cm.g3(new ce((Object) this, this.e, (byte) 17), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k21
    public final void d() {
        byte b = this.d;
        bf2 bf2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        zw1 zw1Var = this.g;
        switch (b) {
            case 0:
                zw1Var.Bc = i;
                zw1Var.Cc = 1;
                zw1Var.Dc = (CharacterStyle) obj;
                bf2Var.invalidate();
                break;
            default:
                zw1Var.Bc = i;
                zw1Var.Cc = 3;
                zw1Var.Ec = (String) obj;
                bf2Var.invalidate();
                break;
        }
    }
}
