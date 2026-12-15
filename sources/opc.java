// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class opc extends kf3 {
    public final /* synthetic */ tpc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opc(tpc tpcVar, Context context) {
        super(context);
        this.d = tpcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // kf3
    public final ed3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        gv9 gv9Var = new gv9();
        gv9Var.f = this.d;
        zs4 zs4Var = new zs4();
        zs4Var.d = new float[0];
        zs4Var.e = (byte) 3;
        zs4Var.c = new float[513];
        zs4Var.a = new float[1024];
        zs4Var.b = new float[1024];
        int[] iArr = new int[1024];
        zs4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = zs4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        zs4Var.g = new float[1024];
        zs4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            zs4Var.g[i4] = (float) Math.sin(d);
            zs4Var.h[i4] = (float) Math.cos(d);
        }
        gv9Var.c = zs4Var;
        gv9Var.d = new float[1024];
        gv9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        gv9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new v37(new w30[]{new bub(gv9Var)});
        return k40Var.b();
    }
}
