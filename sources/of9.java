// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class of9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new of9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        jd7 jd7Var = (jd7) view;
        jd7Var.a((TLObject) v6fVar.H, v6fVar.A, true);
        jd7Var.setOnClickListener(v6fVar.E);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.C == v6fVar2.C;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        jd7 jd7Var = new jd7(context);
        jd7Var.setBackground(yle.L0(false));
        return jd7Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.C == v6fVar2.C;
    }
}
