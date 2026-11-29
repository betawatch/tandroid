// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hic extends wd3 {
    public final /* synthetic */ mic d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hic(mic micVar, Context context) {
        super(context);
        this.d = micVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // wd3
    public final rb3 b(Context context) {
        c40 c40Var = new c40(context, (byte) 2);
        dp9 dp9Var = new dp9();
        dp9Var.f = this.d;
        fq4 fq4Var = new fq4();
        fq4Var.e = new float[0];
        fq4Var.b = (byte) 3;
        fq4Var.d = new float[513];
        fq4Var.a = new float[1024];
        fq4Var.c = new float[1024];
        int[] iArr = new int[1024];
        fq4Var.h = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = (int[]) fq4Var.h;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        fq4Var.f = new float[1024];
        fq4Var.g = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            ((float[]) fq4Var.f)[i4] = (float) Math.sin(d);
            ((float[]) fq4Var.g)[i4] = (float) Math.cos(d);
        }
        dp9Var.c = fq4Var;
        dp9Var.d = new float[1024];
        dp9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        dp9Var.e = allocateDirect;
        allocateDirect.position(0);
        c40Var.d = new oz6(new p30[]{new bnb(dp9Var)});
        return c40Var.b();
    }
}
