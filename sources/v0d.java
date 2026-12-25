// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v0d extends ii3 {
    public final /* synthetic */ a1d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0d(a1d a1dVar, Context context) {
        super(context);
        this.d = a1dVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ii3
    public final uf3 d(Context context) {
        u50 u50Var = new u50(context, (byte) 2);
        w2a w2aVar = new w2a();
        w2aVar.f = this.d;
        yx4 yx4Var = new yx4();
        yx4Var.d = new float[0];
        yx4Var.e = (byte) 3;
        yx4Var.c = new float[513];
        yx4Var.a = new float[1024];
        yx4Var.b = new float[1024];
        int[] iArr = new int[1024];
        yx4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = yx4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        yx4Var.g = new float[1024];
        yx4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            yx4Var.g[i4] = (float) Math.sin(d);
            yx4Var.h[i4] = (float) Math.cos(d);
        }
        w2aVar.c = yx4Var;
        w2aVar.d = new float[1024];
        w2aVar.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        w2aVar.e = allocateDirect;
        allocateDirect.position(0);
        u50Var.d = new z63(new h50[]{new pl1(w2aVar)});
        return u50Var.b();
    }
}
