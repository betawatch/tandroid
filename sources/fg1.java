// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fg1 extends ig1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ jf9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg1(vc vcVar, Activity activity, wie wieVar) {
        super(activity, wieVar);
        this.P = vcVar;
        this.a = true;
    }

    @Override // ig1
    public final String getUsernameEditable() {
        byte b = this.O;
        jf9 jf9Var = this.P;
        switch (b) {
            case 0:
                return ((mg1) ((vc) jf9Var).d).r;
            default:
                l7 l7Var = ((mb2) ((vc) jf9Var).d).l3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg1(vc vcVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.P = vcVar;
    }
}
