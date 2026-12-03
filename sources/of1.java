// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class of1 extends sf1 {
    public final /* synthetic */ byte K = 1;
    public final /* synthetic */ lc9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(pf1 pf1Var, Activity activity, stb stbVar) {
        super(activity, stbVar);
        this.L = pf1Var;
        this.a = true;
    }

    @Override // sf1
    public final String getUsernameEditable() {
        byte b = this.K;
        lc9 lc9Var = this.L;
        switch (b) {
            case 0:
                return ((pf1) lc9Var).c.r;
            default:
                l7 l7Var = ((hb2) lc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(hb2 hb2Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = hb2Var;
    }
}
