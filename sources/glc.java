// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class glc extends ne3 {
    public final /* synthetic */ llc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glc(llc llcVar, Context context) {
        super(context);
        this.d = llcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ne3
    public final ic3 b(Context context) {
        z30 z30Var = new z30(context, (byte) 2);
        ur9 ur9Var = new ur9();
        ur9Var.f = this.d;
        ur4 ur4Var = new ur4();
        ur4Var.d = new float[0];
        ur4Var.e = (byte) 3;
        ur4Var.c = new float[513];
        ur4Var.a = new float[1024];
        ur4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ur4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ur4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ur4Var.g = new float[1024];
        ur4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ur4Var.g[i4] = (float) Math.sin(d);
            ur4Var.h[i4] = (float) Math.cos(d);
        }
        ur9Var.c = ur4Var;
        ur9Var.d = new float[1024];
        ur9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        ur9Var.e = allocateDirect;
        allocateDirect.position(0);
        z30Var.d = new n17(new m30[]{new wpb(ur9Var)});
        return z30Var.b();
    }
}
