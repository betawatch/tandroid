// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t92 extends t63 {
    public final /* synthetic */ w92 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(w92 w92Var, Context context, wqb wqbVar, int i) {
        super(i, wqbVar, context);
        this.j2 = w92Var;
    }

    @Override // gv3
    public final void G(int i, int i2) {
        if (i2 > i) {
            this.j2.F.y0(0, hm.L(30.0f), null);
        }
    }

    @Override // gv3, android.widget.EditText, android.widget.TextView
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
