// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class did {
    public static final ay5 a;
    public static final ap b;

    static {
        yo yoVar = new yo();
        ay5 ay5Var = new ay5((byte) 2);
        a = ay5Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new ap("SignIn.API", ay5Var, yoVar);
    }
}
