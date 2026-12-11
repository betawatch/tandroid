// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class la2 extends t73 {
    public final /* synthetic */ oa2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2(oa2 oa2Var, Context context, ewb ewbVar, int i) {
        super(i, ewbVar, context);
        this.j2 = oa2Var;
    }

    @Override // hw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, am.M(30.0f), null);
        }
    }

    @Override // hw3, android.widget.EditText, android.widget.TextView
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
