// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s8f implements ev2, kz3 {
    public /* synthetic */ s8f(Context context) {
    }

    @Override // kz3
    public final jf0 a(Context context, String str, jz3 jz3Var) {
        jf0 jf0Var = new jf0();
        int a = jz3Var.a(context, str, true);
        jf0Var.b = a;
        if (a != 0) {
            jf0Var.c = 1;
            return jf0Var;
        }
        int b = jz3Var.b(context, str);
        jf0Var.a = b;
        if (b != 0) {
            jf0Var.c = -1;
        }
        return jf0Var;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        return new lc4(jq2Var.c(du7.class));
    }
}
