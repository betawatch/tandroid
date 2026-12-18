// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jv8 implements ryc {
    public static final sxb a = rlf.a(new f60((byte) 6));

    @Override // ryc
    public final tyc a(Context context, rp2 rp2Var, boolean z, mk2 mk2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((ryc) invoke).a(context, rp2Var, z, mk2Var);
        } catch (Exception e) {
            throw new kyc(e);
        }
    }
}
