// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sm0 extends k4b {
    public final Context r;
    public final int s;

    public sm0(Context context) {
        super(new ze3[1], new qm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // k4b
    public final bf3 g() {
        return new qm0(this);
    }

    @Override // ue3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // k4b
    public final xe3 i(ze3 ze3Var, bf3 bf3Var, boolean z) {
        qm0 qm0Var = (qm0) bf3Var;
        ByteBuffer byteBuffer = ze3Var.c;
        byteBuffer.getClass();
        tjf.q(byteBuffer.hasArray());
        tjf.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = swc.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    gx4 gx4Var = ze3Var.a;
                    if (gx4Var != null) {
                        int i4 = gx4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = gx4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            qm0Var.a = m00.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            qm0Var.timeUs = ze3Var.e;
            return null;
        } catch (be8 e) {
            return new py5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new py5(e2);
        }
    }
}
