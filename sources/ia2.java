// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ia2 extends j73 {
    public final /* synthetic */ la2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia2(la2 la2Var, Context context, wie wieVar, int i) {
        super(i, wieVar, context);
        this.m2 = la2Var;
    }

    @Override // nx3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, nm.M(30.0f), null);
        }
    }

    @Override // nx3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.m2.o0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
