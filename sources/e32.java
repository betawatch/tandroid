// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e32 extends u6f {
    static {
        u6f.h(new e32());
    }

    public static v6f i(CharSequence charSequence, String str) {
        v6f M = v6f.M(e32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new f32(context, uleVar);
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
