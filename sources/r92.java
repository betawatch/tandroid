// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r92 extends s63 {
    public final /* synthetic */ u92 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(u92 u92Var, Context context, atb atbVar, int i) {
        super(i, atbVar, context);
        this.j2 = u92Var;
    }

    @Override // fv3
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, gl.M(30.0f), null);
        }
    }

    @Override // fv3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.j2.g0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
