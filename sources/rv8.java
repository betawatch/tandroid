// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rv8 implements sie {
    public static final hyb a = e6h.a(new d70((byte) 6));

    @Override // sie
    public final uie a(Context context, kq2 kq2Var, boolean z, fl2 fl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((sie) invoke).a(context, kq2Var, z, fl2Var);
        } catch (Exception e) {
            throw new lie(e);
        }
    }
}
