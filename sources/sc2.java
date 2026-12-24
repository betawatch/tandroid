// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sc2 extends oa3 {
    public final /* synthetic */ vc2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc2(vc2 vc2Var, Context context, h8c h8cVar, int i) {
        super(i, h8cVar, context);
        this.m2 = vc2Var;
    }

    @Override // t04
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, cn.M(30.0f), null);
        }
    }

    @Override // t04, android.widget.EditText, android.widget.TextView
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
