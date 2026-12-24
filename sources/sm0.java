// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sm0 extends j5b {
    public final Context r;
    public final int s;

    public sm0(Context context) {
        super(new bf3[1], new qm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // j5b
    public final df3 g() {
        return new qm0(this);
    }

    @Override // we3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // j5b
    public final ze3 i(bf3 bf3Var, df3 df3Var, boolean z) {
        qm0 qm0Var = (qm0) df3Var;
        ByteBuffer byteBuffer = bf3Var.c;
        byteBuffer.getClass();
        alf.q(byteBuffer.hasArray());
        alf.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ayc.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    ix4 ix4Var = bf3Var.a;
                    if (ix4Var != null) {
                        int i4 = ix4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ix4Var.W;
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
            qm0Var.timeUs = bf3Var.e;
            return null;
        } catch (bf8 e) {
            return new ty5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ty5(e2);
        }
    }
}
