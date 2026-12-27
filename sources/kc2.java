// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kc2 extends fa3 {
    public final /* synthetic */ nc2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc2(nc2 nc2Var, Context context, krd krdVar, int i) {
        super(i, krdVar, context);
        this.m2 = nc2Var;
    }

    @Override // o04
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, an.M(30.0f), null);
        }
    }

    @Override // o04, android.widget.EditText, android.widget.TextView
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
