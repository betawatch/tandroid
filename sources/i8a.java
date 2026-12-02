// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class i8a extends x0a {
    public ko9 f;
    public final /* synthetic */ v8a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8a(v8a v8aVar, Context context, d73 d73Var) {
        super(context, 13.0f, d73Var);
        this.h = v8aVar;
    }

    @Override // x0a
    public final void a(String str) {
        ko9 ko9Var = this.f;
        if (ko9Var != null) {
            gl.r(ko9Var);
        }
        this.f = new ko9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        ko9 ko9Var2 = this.f;
        if (isEmpty) {
            ko9Var2.run();
        } else {
            gl.e3(ko9Var2, 300L);
        }
        if (this.f != null) {
            v8a v8aVar = this.h;
            if (v8aVar.R) {
                return;
            }
            v8aVar.R = true;
            v8aVar.x.E();
            v8aVar.y.g1(0, -v8aVar.r.getPaddingTop());
        }
    }
}
