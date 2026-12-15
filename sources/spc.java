// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class spc extends kf3 {
    public final /* synthetic */ xpc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spc(xpc xpcVar, Context context) {
        super(context);
        this.d = xpcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // kf3
    public final ed3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        kv9 kv9Var = new kv9();
        kv9Var.f = this.d;
        at4 at4Var = new at4();
        at4Var.d = new float[0];
        at4Var.e = (byte) 3;
        at4Var.c = new float[513];
        at4Var.a = new float[1024];
        at4Var.b = new float[1024];
        int[] iArr = new int[1024];
        at4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = at4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        at4Var.g = new float[1024];
        at4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            at4Var.g[i4] = (float) Math.sin(d);
            at4Var.h[i4] = (float) Math.cos(d);
        }
        kv9Var.c = at4Var;
        kv9Var.d = new float[1024];
        kv9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        kv9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new y37(new w30[]{new hub(kv9Var)});
        return k40Var.b();
    }
}
