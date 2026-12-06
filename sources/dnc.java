// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dnc extends te3 {
    public final /* synthetic */ inc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnc(inc incVar, Context context) {
        super(context);
        this.d = incVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // te3
    public final nc3 b(Context context) {
        f40 f40Var = new f40(context, (byte) 2);
        lt9 lt9Var = new lt9();
        lt9Var.f = this.d;
        gs4 gs4Var = new gs4();
        gs4Var.d = new float[0];
        gs4Var.e = (byte) 3;
        gs4Var.c = new float[513];
        gs4Var.a = new float[1024];
        gs4Var.b = new float[1024];
        int[] iArr = new int[1024];
        gs4Var.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = gs4Var.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        gs4Var.g = new float[1024];
        gs4Var.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            gs4Var.g[i4] = (float) Math.sin(d);
            gs4Var.h[i4] = (float) Math.cos(d);
        }
        lt9Var.c = gs4Var;
        lt9Var.d = new float[1024];
        lt9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        lt9Var.e = allocateDirect;
        allocateDirect.position(0);
        f40Var.d = new f27(new s30[]{new rrb(lt9Var)});
        return f40Var.b();
    }
}
