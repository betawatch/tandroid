// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dt1 extends m01 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public dt1(gt1 gt1Var, fl1 fl1Var) {
        this.f = gt1Var;
        this.e = fl1Var;
    }

    @Override // m01
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    gl.e3(new lj1(this, (fl1) view, (byte) 21), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    gl.e3(new vi7((s76) view, (byte) 9), 240L);
                    break;
                }
                break;
        }
    }

    @Override // m01
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                lt1 lt1Var = ((gt1) obj).a;
                fl1 fl1Var = (fl1) view;
                lt1Var.R.mc = fl1Var.getMessageObject().e1();
                cv1 cv1Var = lt1Var.R;
                cv1Var.nc = 4;
                cv1Var.oc = null;
                fl1Var.getMessageObject().r = true;
                fl1Var.invalidate();
                break;
            default:
                ((s76) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public dt1(s76 s76Var, CharacterStyle characterStyle) {
        this.e = s76Var;
        this.f = characterStyle;
    }
}
