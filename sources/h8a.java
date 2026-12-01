// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class h8a extends v0a {
    public iq9 f;
    public final /* synthetic */ u8a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8a(u8a u8aVar, Context context, d73 d73Var) {
        super(context, 13.0f, d73Var);
        this.h = u8aVar;
    }

    @Override // v0a
    public final void a(String str) {
        iq9 iq9Var = this.f;
        if (iq9Var != null) {
            gl.r(iq9Var);
        }
        this.f = new iq9(this, str, (byte) 27);
        boolean isEmpty = TextUtils.isEmpty(str);
        iq9 iq9Var2 = this.f;
        if (isEmpty) {
            iq9Var2.run();
        } else {
            gl.e3(iq9Var2, 300L);
        }
        if (this.f != null) {
            u8a u8aVar = this.h;
            if (u8aVar.R) {
                return;
            }
            u8aVar.R = true;
            u8aVar.x.E();
            u8aVar.y.g1(0, -u8aVar.r.getPaddingTop());
        }
    }
}
