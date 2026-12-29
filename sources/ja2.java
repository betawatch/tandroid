// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ja2 extends k73 {
    public final /* synthetic */ ma2 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja2(ma2 ma2Var, Context context, ule uleVar, int i) {
        super(i, uleVar, context);
        this.m2 = ma2Var;
    }

    @Override // ox3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.m2.I.C0(0, nm.M(30.0f), null);
        }
    }

    @Override // ox3, android.widget.EditText, android.widget.TextView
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
