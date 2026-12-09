// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kba extends a4a {
    public wx9 f;
    public final /* synthetic */ xba h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kba(xba xbaVar, Context context, g83 g83Var) {
        super(context, 13.0f, g83Var);
        this.h = xbaVar;
    }

    @Override // a4a
    public final void a(String str) {
        wx9 wx9Var = this.f;
        if (wx9Var != null) {
            bm.r(wx9Var);
        }
        this.f = new wx9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        wx9 wx9Var2 = this.f;
        if (isEmpty) {
            wx9Var2.run();
        } else {
            bm.g3(wx9Var2, 300L);
        }
        if (this.f != null) {
            xba xbaVar = this.h;
            if (xbaVar.R) {
                return;
            }
            xbaVar.R = true;
            xbaVar.x.E();
            xbaVar.y.g1(0, -xbaVar.r.getPaddingTop());
        }
    }
}
