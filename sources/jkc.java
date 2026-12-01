// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jkc extends ud3 {
    public final /* synthetic */ okc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkc(okc okcVar, Context context) {
        super(context);
        this.d = okcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ud3
    public final pb3 b(Context context) {
        m30 m30Var = new m30(context, (byte) 2);
        er9 er9Var = new er9();
        er9Var.f = this.d;
        cr4 cr4Var = new cr4();
        cr4Var.e = new float[0];
        cr4Var.b = (byte) 3;
        cr4Var.d = new float[513];
        cr4Var.a = new float[1024];
        cr4Var.c = new float[1024];
        int[] iArr = new int[1024];
        cr4Var.h = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = (int[]) cr4Var.h;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        cr4Var.f = new float[1024];
        cr4Var.g = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ((float[]) cr4Var.f)[i4] = (float) Math.sin(d);
            ((float[]) cr4Var.g)[i4] = (float) Math.cos(d);
        }
        er9Var.c = cr4Var;
        er9Var.d = new float[1024];
        er9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        er9Var.e = allocateDirect;
        allocateDirect.position(0);
        m30Var.d = new v07(new z20[]{new dpb(er9Var)});
        return m30Var.b();
    }
}
