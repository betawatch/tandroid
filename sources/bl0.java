// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bl0 extends nta {
    public final Context r;
    public final int s;

    public bl0(Context context) {
        super(new wb3[1], new zk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // nta
    public final yb3 g() {
        return new zk0(this);
    }

    @Override // rb3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // nta
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        zk0 zk0Var = (zk0) yb3Var;
        ByteBuffer byteBuffer = wb3Var.c;
        byteBuffer.getClass();
        u4f.p(byteBuffer.hasArray());
        u4f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = dkc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    or4 or4Var = wb3Var.a;
                    if (or4Var != null) {
                        int i4 = or4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = or4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            zk0Var.a = az.h(byteBuffer.remaining(), i, byteBuffer.array());
            zk0Var.timeUs = wb3Var.e;
            return null;
        } catch (u48 e) {
            return new oq5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new oq5(e2);
        }
    }
}
