// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class jea extends y6a {
    public ay9 f;
    public final /* synthetic */ wea h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jea(wea weaVar, Context context, n83 n83Var) {
        super(context, 13.0f, n83Var);
        this.h = weaVar;
    }

    @Override // y6a
    public final void a(String str) {
        ay9 ay9Var = this.f;
        if (ay9Var != null) {
            bm.r(ay9Var);
        }
        this.f = new ay9(this, str, (byte) 22);
        boolean isEmpty = TextUtils.isEmpty(str);
        ay9 ay9Var2 = this.f;
        if (isEmpty) {
            ay9Var2.run();
        } else {
            bm.h3(ay9Var2, 300L);
        }
        if (this.f != null) {
            wea weaVar = this.h;
            if (weaVar.R) {
                return;
            }
            weaVar.R = true;
            weaVar.x.E();
            weaVar.y.g1(0, -weaVar.r.getPaddingTop());
        }
    }
}
