// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ja2 extends p73 {
    public final /* synthetic */ ma2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja2(ma2 ma2Var, Context context, nvb nvbVar, int i) {
        super(i, nvbVar, context);
        this.j2 = ma2Var;
    }

    @Override // fw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.A0(0, ul.M(30.0f), null);
        }
    }

    @Override // fw3, android.widget.EditText, android.widget.TextView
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
