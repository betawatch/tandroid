// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hlc extends ne3 {
    public final /* synthetic */ mlc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlc(mlc mlcVar, Context context) {
        super(context);
        this.d = mlcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ne3
    public final ic3 b(Context context) {
        z30 z30Var = new z30(context, (byte) 2);
        vr9 vr9Var = new vr9();
        vr9Var.f = this.d;
        vr4 vr4Var = new vr4();
        vr4Var.d = new float[0];
        vr4Var.e = (byte) 3;
        vr4Var.c = new float[513];
        vr4Var.a = new float[1024];
        vr4Var.b = new float[1024];
        int[] iArr = new int[1024];
        vr4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = vr4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        vr4Var.g = new float[1024];
        vr4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            vr4Var.g[i4] = (float) Math.sin(d);
            vr4Var.h[i4] = (float) Math.cos(d);
        }
        vr9Var.c = vr4Var;
        vr9Var.d = new float[1024];
        vr9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        vr9Var.e = allocateDirect;
        allocateDirect.position(0);
        z30Var.d = new o17(new m30[]{new xpb(vr9Var)});
        return z30Var.b();
    }
}
