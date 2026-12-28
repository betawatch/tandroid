// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ho8 implements saf {
    public static final qnb a = czh.a(new o60((byte) 6));

    @Override // saf
    public final uaf a(Context context, wn2 wn2Var, boolean z, ti2 ti2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((saf) invoke).a(context, wn2Var, z, ti2Var);
        } catch (Exception e) {
            throw new laf(e);
        }
    }
}
