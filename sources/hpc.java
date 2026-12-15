// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hpc extends kf3 {
    public final /* synthetic */ mpc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpc(mpc mpcVar, Context context) {
        super(context);
        this.d = mpcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // kf3
    public final ed3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        dv9 dv9Var = new dv9();
        dv9Var.f = this.d;
        xs4 xs4Var = new xs4();
        xs4Var.d = new float[0];
        xs4Var.e = (byte) 3;
        xs4Var.c = new float[513];
        xs4Var.a = new float[1024];
        xs4Var.b = new float[1024];
        int[] iArr = new int[1024];
        xs4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = xs4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        xs4Var.g = new float[1024];
        xs4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            xs4Var.g[i4] = (float) Math.sin(d);
            xs4Var.h[i4] = (float) Math.cos(d);
        }
        dv9Var.c = xs4Var;
        dv9Var.d = new float[1024];
        dv9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        dv9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new s37(new w30[]{new utb(dv9Var)});
        return k40Var.b();
    }
}
