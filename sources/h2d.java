// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h2d extends ki3 {
    public final /* synthetic */ m2d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2d(m2d m2dVar, Context context) {
        super(context);
        this.d = m2dVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ki3
    public final wf3 d(Context context) {
        u50 u50Var = new u50(context, (byte) 2);
        x3a x3aVar = new x3a();
        x3aVar.f = this.d;
        ay4 ay4Var = new ay4();
        ay4Var.d = new float[0];
        ay4Var.e = (byte) 3;
        ay4Var.c = new float[513];
        ay4Var.a = new float[1024];
        ay4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ay4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ay4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ay4Var.g = new float[1024];
        ay4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ay4Var.g[i4] = (float) Math.sin(d);
            ay4Var.h[i4] = (float) Math.cos(d);
        }
        x3aVar.c = ay4Var;
        x3aVar.d = new float[1024];
        x3aVar.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        x3aVar.e = allocateDirect;
        allocateDirect.position(0);
        u50Var.d = new b73(new h50[]{new rl1(x3aVar)});
        return u50Var.b();
    }
}
