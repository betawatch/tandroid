// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rb2 extends k93 {
    public final /* synthetic */ ub2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(ub2 ub2Var, Context context, f6c f6cVar, int i) {
        super(i, f6cVar, context);
        this.m2 = ub2Var;
    }

    @Override // lz3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, cm.M(30.0f), null);
        }
    }

    @Override // lz3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.m2.n0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
