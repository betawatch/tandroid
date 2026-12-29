// default package

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class br7 implements yef {
    public final /* synthetic */ byte a;
    public final oef b;

    public br7() {
        this.a = (byte) 1;
        this.b = new zp8();
    }

    @Override // yef
    public final aff a(Context context, xn2 xn2Var, zef zefVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        oef oefVar = this.b;
        switch (b) {
            case 0:
                return new cr7(context, (vg3) oefVar, xn2Var, zefVar, executor, z);
            default:
                try {
                    return ((yef) SingleInputVideoGraph$Factory.class.getConstructor(oef.class).newInstance((zp8) oefVar)).a(context, xn2Var, zefVar, executor, j, z);
                } catch (Exception e) {
                    xha.p(e);
                    return null;
                }
        }
    }

    public br7(vg3 vg3Var) {
        this.a = (byte) 0;
        this.b = vg3Var;
    }
}
