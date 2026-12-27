// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jc2 extends ea3 {
    public final /* synthetic */ mc2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc2(mc2 mc2Var, Context context, bqd bqdVar, int i) {
        super(i, bqdVar, context);
        this.m2 = mc2Var;
    }

    @Override // n04
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, an.M(30.0f), null);
        }
    }

    @Override // n04, android.widget.EditText, android.widget.TextView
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
