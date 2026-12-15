// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oa2 extends h83 {
    public final /* synthetic */ ra2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa2(ra2 ra2Var, Context context, yxb yxbVar, int i) {
        super(i, yxbVar, context);
        this.j2 = ra2Var;
    }

    @Override // xw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.B0(0, bm.M(30.0f), null);
        }
    }

    @Override // xw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.j2.h0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
