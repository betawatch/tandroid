// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c92 extends u53 {
    public final /* synthetic */ f92 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c92(f92 f92Var, Context context, wue wueVar, int i) {
        super(i, wueVar, context);
        this.m2 = f92Var;
    }

    @Override // xv3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, pm.M(30.0f), null);
        }
    }

    @Override // xv3, android.widget.EditText, android.widget.TextView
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
