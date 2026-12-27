// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rw8 implements hke {
    public static final ozb a = q7h.a(new d70((byte) 6));

    @Override // hke
    public final jke a(Context context, lq2 lq2Var, boolean z, gl2 gl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((hke) invoke).a(context, lq2Var, z, gl2Var);
        } catch (Exception e) {
            throw new ake(e);
        }
    }
}
