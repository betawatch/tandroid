// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r92 extends s63 {
    public final /* synthetic */ u92 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(u92 u92Var, Context context, ysb ysbVar, int i) {
        super(i, ysbVar, context);
        this.j2 = u92Var;
    }

    @Override // gv3
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, gl.M(30.0f), null);
        }
    }

    @Override // gv3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.j2.f0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
