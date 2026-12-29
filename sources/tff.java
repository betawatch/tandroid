// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tff extends if3 {
    public final /* synthetic */ yff d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tff(yff yffVar, Context context) {
        super(context);
        this.d = yffVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // if3
    public final sc3 d(Context context) {
        d50 d50Var = new d50(context, (byte) 2);
        cw9 cw9Var = new cw9();
        cw9Var.f = this.d;
        wt4 wt4Var = new wt4();
        wt4Var.d = new float[0];
        wt4Var.e = (byte) 3;
        wt4Var.c = new float[513];
        wt4Var.a = new float[1024];
        wt4Var.b = new float[1024];
        int[] iArr = new int[1024];
        wt4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = wt4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        wt4Var.g = new float[1024];
        wt4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            wt4Var.g[i4] = (float) Math.sin(d);
            wt4Var.h[i4] = (float) Math.cos(d);
        }
        cw9Var.c = wt4Var;
        cw9Var.d = new float[1024];
        cw9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        cw9Var.e = allocateDirect;
        allocateDirect.position(0);
        d50Var.d = new cl2(new q40[]{new bk1(cw9Var)});
        return d50Var.b();
    }
}
