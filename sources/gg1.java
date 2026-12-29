// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gg1 extends jg1 {
    public final /* synthetic */ byte O = 0;
    public final /* synthetic */ bh9 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg1(vc vcVar, Activity activity, ule uleVar) {
        super(activity, uleVar);
        this.P = vcVar;
        this.a = true;
    }

    @Override // jg1
    public final String getUsernameEditable() {
        byte b = this.O;
        bh9 bh9Var = this.P;
        switch (b) {
            case 0:
                return ((ng1) ((vc) bh9Var).d).r;
            default:
                l7 l7Var = ((nb2) ((vc) bh9Var).d).l3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg1(vc vcVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = vcVar;
    }
}
