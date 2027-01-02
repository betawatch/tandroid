// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l82 extends q43 {
    public final /* synthetic */ m82 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(m82 m82Var, Context context, ave aveVar, int i) {
        super(i, aveVar, context);
        this.m2 = m82Var;
    }

    @Override // ou3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, pm.M(30.0f), null);
        }
    }

    @Override // ou3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == R.id.menu_delete || i == 16908320) {
            return this.m2.m0();
        }
        if (i == 16908322 || i == 16908321) {
            return false;
        }
        return super.onTextContextMenuItem(i);
    }
}
