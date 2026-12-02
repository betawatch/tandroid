// default package

import android.text.style.CharacterStyle;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pt1 extends x01 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ View e;
    public final /* synthetic */ Object f;

    public pt1(st1 st1Var, rl1 rl1Var) {
        this.f = st1Var;
        this.e = rl1Var;
    }

    @Override // x01
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    gl.e3(new xj1(this, (rl1) view, (byte) 21), 250L);
                    break;
                }
                break;
            default:
                if (!z) {
                    gl.e3(new ja7((t96) view, (byte) 14), 240L);
                    break;
                }
                break;
        }
    }

    @Override // x01
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                xt1 xt1Var = ((st1) obj).a;
                rl1 rl1Var = (rl1) view;
                xt1Var.R.pc = rl1Var.getMessageObject().e1();
                ov1 ov1Var = xt1Var.R;
                ov1Var.qc = 4;
                ov1Var.rc = null;
                rl1Var.getMessageObject().r = true;
                rl1Var.invalidate();
                break;
            default:
                ((t96) view).setLoading((CharacterStyle) obj);
                break;
        }
    }

    public pt1(t96 t96Var, CharacterStyle characterStyle) {
        this.e = t96Var;
        this.f = characterStyle;
    }
}
