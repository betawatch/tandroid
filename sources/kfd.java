// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class kfd {
    public static final vv5 a;
    public static final no b;

    static {
        lo loVar = new lo();
        vv5 vv5Var = new vv5((byte) 2);
        a = vv5Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new no("SignIn.API", vv5Var, loVar);
    }
}
