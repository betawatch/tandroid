// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pe1 extends te1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ qa9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(qe1 qe1Var, Activity activity, trb trbVar) {
        super(activity, trbVar);
        this.L = qe1Var;
        this.a = true;
    }

    @Override // te1
    public final String getUsernameEditable() {
        byte b = this.K;
        qa9 qa9Var = this.L;
        switch (b) {
            case 0:
                return ((qe1) qa9Var).c.r;
            default:
                l7 l7Var = ((aa2) qa9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(aa2 aa2Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.L = aa2Var;
    }
}
