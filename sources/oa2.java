// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oa2 extends h83 {
    public final /* synthetic */ ra2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa2(ra2 ra2Var, Context context, rxb rxbVar, int i) {
        super(i, rxbVar, context);
        this.j2 = ra2Var;
    }

    @Override // vw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.B0(0, bm.M(30.0f), null);
        }
    }

    @Override // vw3, android.widget.EditText, android.widget.TextView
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
