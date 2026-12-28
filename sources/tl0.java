// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tl0 extends bua {
    public final Context r;
    public final int s;

    public tl0(Context context) {
        super(new wb3[1], new rl0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // bua
    public final yb3 g() {
        return new rl0(this);
    }

    @Override // rb3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // bua
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        rl0 rl0Var = (rl0) yb3Var;
        ByteBuffer byteBuffer = wb3Var.c;
        byteBuffer.getClass();
        evh.q(byteBuffer.hasArray());
        evh.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = t7f.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    dt4 dt4Var = wb3Var.a;
                    if (dt4Var != null) {
                        int i4 = dt4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = dt4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            rl0Var.a = vz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            rl0Var.timeUs = wb3Var.e;
            return null;
        } catch (c78 e) {
            return new vs5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new vs5(e2);
        }
    }
}
