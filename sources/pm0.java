// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pm0 extends c5b {
    public final Context r;
    public final int s;

    public pm0(Context context) {
        super(new te3[1], new nm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // c5b
    public final ve3 g() {
        return new nm0(this);
    }

    @Override // oe3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // c5b
    public final re3 i(te3 te3Var, ve3 ve3Var, boolean z) {
        nm0 nm0Var = (nm0) ve3Var;
        ByteBuffer byteBuffer = te3Var.c;
        byteBuffer.getClass();
        i4h.q(byteBuffer.hasArray());
        i4h.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ghe.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    cx4 cx4Var = te3Var.a;
                    if (cx4Var != null) {
                        int i4 = cx4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = cx4Var.W;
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
            nm0Var.timeUs = te3Var.e;
            return null;
        } catch (we8 e) {
            return new ky5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ky5(e2);
        }
    }
}
