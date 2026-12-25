// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qc2 extends ma3 {
    public final /* synthetic */ tc2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc2(tc2 tc2Var, Context context, z6c z6cVar, int i) {
        super(i, z6cVar, context);
        this.m2 = tc2Var;
    }

    @Override // r04
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, cn.M(30.0f), null);
        }
    }

    @Override // r04, android.widget.EditText, android.widget.TextView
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
