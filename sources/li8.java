// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class li8 implements rmf {
    public static final fdb a = wbi.a(new i60((byte) 6));

    @Override // rmf
    public final tmf a(Context context, nl2 nl2Var, boolean z, mg2 mg2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((rmf) invoke).a(context, nl2Var, z, mg2Var);
        } catch (Exception e) {
            throw new kmf(e);
        }
    }
}
