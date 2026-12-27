// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mle extends bi3 {
    public final /* synthetic */ rle d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mle(rle rleVar, Context context) {
        super(context);
        this.d = rleVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // bi3
    public final of3 d(Context context) {
        s50 s50Var = new s50(context, (byte) 2);
        q3a q3aVar = new q3a();
        q3aVar.f = this.d;
        ux4 ux4Var = new ux4();
        ux4Var.d = new float[0];
        ux4Var.e = (byte) 3;
        ux4Var.c = new float[513];
        ux4Var.a = new float[1024];
        ux4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ux4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ux4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ux4Var.g = new float[1024];
        ux4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ux4Var.g[i4] = (float) Math.sin(d);
            ux4Var.h[i4] = (float) Math.cos(d);
        }
        q3aVar.c = ux4Var;
        q3aVar.d = new float[1024];
        q3aVar.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        q3aVar.e = allocateDirect;
        allocateDirect.position(0);
        s50Var.d = new t63(new f50[]{new ll1(q3aVar)});
        return s50Var.b();
    }
}
