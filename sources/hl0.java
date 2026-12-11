// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hl0 extends eua {
    public final Context r;
    public final int s;

    public hl0(Context context) {
        super(new zb3[1], new fl0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // eua
    public final bc3 g() {
        return new fl0(this);
    }

    @Override // ub3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // eua
    public final xb3 i(zb3 zb3Var, bc3 bc3Var, boolean z) {
        fl0 fl0Var = (fl0) bc3Var;
        ByteBuffer byteBuffer = zb3Var.c;
        byteBuffer.getClass();
        g5f.p(byteBuffer.hasArray());
        g5f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = nkc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    sr4 sr4Var = zb3Var.a;
                    if (sr4Var != null) {
                        int i4 = sr4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = sr4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            fl0Var.a = ez.h(byteBuffer.remaining(), i, byteBuffer.array());
            fl0Var.timeUs = zb3Var.e;
            return null;
        } catch (r58 e) {
            return new rr5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new rr5(e2);
        }
    }
}
