// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nca extends c5a {
    public wy9 f;
    public final /* synthetic */ ada h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nca(ada adaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = adaVar;
    }

    @Override // c5a
    public final void a(String str) {
        wy9 wy9Var = this.f;
        if (wy9Var != null) {
            bm.r(wy9Var);
        }
        this.f = new wy9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        wy9 wy9Var2 = this.f;
        if (isEmpty) {
            wy9Var2.run();
        } else {
            bm.g3(wy9Var2, 300L);
        }
        if (this.f != null) {
            ada adaVar = this.h;
            if (adaVar.R) {
                return;
            }
            adaVar.R = true;
            adaVar.x.E();
            adaVar.y.g1(0, -adaVar.r.getPaddingTop());
        }
    }
}
