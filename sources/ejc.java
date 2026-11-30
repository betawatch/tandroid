// default package

import android.content.Context;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ejc extends ad3 {
    public final /* synthetic */ jjc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejc(jjc jjcVar, Context context) {
        super(context);
        this.d = jjcVar;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [float[], java.io.Serializable] */
    @Override // ad3
    public final va3 b(Context context) {
        c30 c30Var = new c30(context, (byte) 2);
        bq9 bq9Var = new bq9();
        bq9Var.f = this.d;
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
        bq9Var.c = fq4Var;
        bq9Var.d = new float[1024];
        bq9Var.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(TLObject.FLAG_13);
        bq9Var.e = allocateDirect;
        allocateDirect.position(0);
        c30Var.d = new wz6(new p20[]{new xnb(bq9Var)});
        return c30Var.b();
    }
}
