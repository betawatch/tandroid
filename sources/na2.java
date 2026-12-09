// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class na2 extends v73 {
    public final /* synthetic */ qa2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(qa2 qa2Var, Context context, iwb iwbVar, int i) {
        super(i, iwbVar, context);
        this.j2 = qa2Var;
    }

    @Override // jw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, bm.M(30.0f), null);
        }
    }

    @Override // jw3, android.widget.EditText, android.widget.TextView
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
