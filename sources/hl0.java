// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hl0 extends qva {
    public final Context r;
    public final int s;

    public hl0(Context context) {
        super(new nc3[1], new fl0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // qva
    public final pc3 g() {
        return new fl0(this);
    }

    @Override // ic3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // qva
    public final lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z) {
        fl0 fl0Var = (fl0) pc3Var;
        ByteBuffer byteBuffer = nc3Var.c;
        byteBuffer.getClass();
        m7f.p(byteBuffer.hasArray());
        m7f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = pmc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    is4 is4Var = nc3Var.a;
                    if (is4Var != null) {
                        int i4 = is4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = is4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            fl0Var.a = fz.h(byteBuffer.remaining(), i, byteBuffer.array());
            fl0Var.timeUs = nc3Var.e;
            return null;
        } catch (w68 e) {
            return new ps5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ps5(e2);
        }
    }
}
