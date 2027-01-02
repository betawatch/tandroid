// default package

import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mq1 extends o11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ nb2 f;
    public final /* synthetic */ ku1 g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mq1(ku1 ku1Var, int i, Object obj, nb2 nb2Var, byte b) {
        this.d = b;
        this.g = ku1Var;
        this.e = i;
        this.h = obj;
        this.f = nb2Var;
    }

    @Override // o11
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

    @Override // o11
    public final void d() {
        byte b = this.d;
        nb2 nb2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        ku1 ku1Var = this.g;
        switch (b) {
            case 0:
                ku1Var.Gc = i;
                ku1Var.Hc = 1;
                ku1Var.Ic = (CharacterStyle) obj;
                nb2Var.invalidate();
                break;
            default:
                ku1Var.Gc = i;
                ku1Var.Hc = 3;
                ku1Var.Jc = (String) obj;
                nb2Var.invalidate();
                break;
        }
    }
}
