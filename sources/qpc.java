// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qpc extends kf3 {
    public final /* synthetic */ vpc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpc(vpc vpcVar, Context context) {
        super(context);
        this.d = vpcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // kf3
    public final ed3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        hv9 hv9Var = new hv9();
        hv9Var.f = this.d;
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
        hv9Var.c = at4Var;
        hv9Var.d = new float[1024];
        hv9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        hv9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new w37(new w30[]{new eub(hv9Var)});
        return k40Var.b();
    }
}
