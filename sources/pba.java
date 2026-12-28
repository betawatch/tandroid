// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pba extends g4a {
    public or9 f;
    public final /* synthetic */ cca h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pba(cca ccaVar, Context context, x73 x73Var) {
        super(context, 13.0f, x73Var);
        this.h = ccaVar;
    }

    @Override // g4a
    public final void a(String str) {
        or9 or9Var = this.f;
        if (or9Var != null) {
            nm.r(or9Var);
        }
        this.f = new or9(this, str, (byte) 29);
        boolean isEmpty = TextUtils.isEmpty(str);
        or9 or9Var2 = this.f;
        if (isEmpty) {
            or9Var2.run();
        } else {
            nm.i3(or9Var2, 300L);
        }
        if (this.f != null) {
            cca ccaVar = this.h;
            if (ccaVar.U) {
                return;
            }
            ccaVar.U = true;
            ccaVar.x.E();
            ccaVar.y.g1(0, -ccaVar.r.getPaddingTop());
        }
    }
}
