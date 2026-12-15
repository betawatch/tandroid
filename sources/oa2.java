// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oa2 extends h83 {
    public final /* synthetic */ ra2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa2(ra2 ra2Var, Context context, cyb cybVar, int i) {
        super(i, cybVar, context);
        this.j2 = ra2Var;
    }

    @Override // yw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.B0(0, bm.M(30.0f), null);
        }
    }

    @Override // yw3, android.widget.EditText, android.widget.TextView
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
