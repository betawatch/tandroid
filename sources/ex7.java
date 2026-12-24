// default package

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ex7 implements m1d {
    public final /* synthetic */ byte a;
    public final c1d b;

    public ex7() {
        this.a = (byte) 1;
        this.b = new ww8();
    }

    @Override // m1d
    public final o1d a(Context context, tq2 tq2Var, n1d n1dVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                return new fx7(context, (yj3) c1dVar, tq2Var, n1dVar, executor, z);
            default:
                try {
                    return ((m1d) SingleInputVideoGraph$Factory.class.getConstructor(c1d.class).newInstance((ww8) c1dVar)).a(context, tq2Var, n1dVar, executor, j, z);
                } catch (Exception e) {
                    vga.q(e);
                    return null;
                }
        }
    }

    public ex7(yj3 yj3Var) {
        this.a = (byte) 0;
        this.b = yj3Var;
    }
}
