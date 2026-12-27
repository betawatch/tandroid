// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pm0 extends d4b {
    public final Context r;
    public final int s;

    public pm0(Context context) {
        super(new se3[1], new nm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // d4b
    public final ue3 g() {
        return new nm0(this);
    }

    @Override // ne3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // d4b
    public final qe3 i(se3 se3Var, ue3 ue3Var, boolean z) {
        nm0 nm0Var = (nm0) ue3Var;
        ByteBuffer byteBuffer = se3Var.c;
        byteBuffer.getClass();
        v2h.q(byteBuffer.hasArray());
        v2h.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ufe.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    bx4 bx4Var = se3Var.a;
                    if (bx4Var != null) {
                        int i4 = bx4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = bx4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            nm0Var.a = k00.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            nm0Var.timeUs = se3Var.e;
            return null;
        } catch (wd8 e) {
            return new iy5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new iy5(e2);
        }
    }
}
