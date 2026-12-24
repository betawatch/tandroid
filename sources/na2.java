// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class na2 extends c83 {
    public final /* synthetic */ qa2 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(qa2 qa2Var, Context context, k0c k0cVar, int i) {
        super(i, k0cVar, context);
        this.j2 = qa2Var;
    }

    @Override // zw3
    public final void H(int i, int i2) {
        if (i2 > i) {
            this.j2.F.C0(0, bm.M(30.0f), null);
        }
    }

    @Override // zw3, android.widget.EditText, android.widget.TextView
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
