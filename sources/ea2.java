// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ea2 extends l73 {
    public final /* synthetic */ ha2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea2(ha2 ha2Var, Context context, rtb rtbVar, int i) {
        super(i, rtbVar, context);
        this.j2 = ha2Var;
    }

    @Override // zv3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, ol.M(30.0f), null);
        }
    }

    @Override // zv3, android.widget.EditText, android.widget.TextView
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
