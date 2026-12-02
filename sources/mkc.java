// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mkc extends ud3 {
    public final /* synthetic */ rkc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkc(rkc rkcVar, Context context) {
        super(context);
        this.d = rkcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ud3
    public final pb3 b(Context context) {
        m30 m30Var = new m30(context, (byte) 2);
        fr9 fr9Var = new fr9();
        fr9Var.f = this.d;
        br4 br4Var = new br4();
        br4Var.e = new float[0];
        br4Var.b = (byte) 3;
        br4Var.d = new float[513];
        br4Var.a = new float[1024];
        br4Var.c = new float[1024];
        int[] iArr = new int[1024];
        br4Var.h = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = (int[]) br4Var.h;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        br4Var.f = new float[1024];
        br4Var.g = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ((float[]) br4Var.f)[i4] = (float) Math.sin(d);
            ((float[]) br4Var.g)[i4] = (float) Math.cos(d);
        }
        fr9Var.c = br4Var;
        fr9Var.d = new float[1024];
        fr9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        fr9Var.e = allocateDirect;
        allocateDirect.position(0);
        m30Var.d = new u07(new z20[]{new epb(fr9Var)});
        return m30Var.b();
    }
}
