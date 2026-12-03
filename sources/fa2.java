// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fa2 extends m73 {
    public final /* synthetic */ ia2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa2(ia2 ia2Var, Context context, stb stbVar, int i) {
        super(i, stbVar, context);
        this.j2 = ia2Var;
    }

    @Override // aw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, pl.M(30.0f), null);
        }
    }

    @Override // aw3, android.widget.EditText, android.widget.TextView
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
