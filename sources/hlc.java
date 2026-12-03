// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hlc extends oe3 {
    public final /* synthetic */ mlc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlc(mlc mlcVar, Context context) {
        super(context);
        this.d = mlcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // oe3
    public final jc3 b(Context context) {
        a40 a40Var = new a40(context, (byte) 2);
        vr9 vr9Var = new vr9();
        vr9Var.f = this.d;
        wr4 wr4Var = new wr4();
        wr4Var.d = new float[0];
        wr4Var.e = (byte) 3;
        wr4Var.c = new float[513];
        wr4Var.a = new float[1024];
        wr4Var.b = new float[1024];
        int[] iArr = new int[1024];
        wr4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = wr4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        wr4Var.g = new float[1024];
        wr4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            wr4Var.g[i4] = (float) Math.sin(d);
            wr4Var.h[i4] = (float) Math.cos(d);
        }
        vr9Var.c = wr4Var;
        vr9Var.d = new float[1024];
        vr9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        vr9Var.e = allocateDirect;
        allocateDirect.position(0);
        a40Var.d = new p17(new n30[]{new xpb(vr9Var)});
        return a40Var.b();
    }
}
