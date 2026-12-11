// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class onc extends we3 {
    public final /* synthetic */ tnc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public onc(tnc tncVar, Context context) {
        super(context);
        this.d = tncVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // we3
    public final qc3 b(Context context) {
        k40 k40Var = new k40(context, (byte) 2);
        yt9 yt9Var = new yt9();
        yt9Var.f = this.d;
        ks4 ks4Var = new ks4();
        ks4Var.d = new float[0];
        ks4Var.e = (byte) 3;
        ks4Var.c = new float[513];
        ks4Var.a = new float[1024];
        ks4Var.b = new float[1024];
        int[] iArr = new int[1024];
        ks4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = ks4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        ks4Var.g = new float[1024];
        ks4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ks4Var.g[i4] = (float) Math.sin(d);
            ks4Var.h[i4] = (float) Math.cos(d);
        }
        yt9Var.c = ks4Var;
        yt9Var.d = new float[1024];
        yt9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        yt9Var.e = allocateDirect;
        allocateDirect.position(0);
        k40Var.d = new x27(new w30[]{new isb(yt9Var)});
        return k40Var.b();
    }
}
