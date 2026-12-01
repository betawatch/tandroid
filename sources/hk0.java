// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hk0 extends yqa {
    public final Context r;
    public final int s;

    public hk0(Context context) {
        super(new ya3[1], new fk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // yqa
    public final ab3 g() {
        return new fk0(this);
    }

    @Override // ta3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // yqa
    public final wa3 i(ya3 ya3Var, ab3 ab3Var, boolean z) {
        fk0 fk0Var = (fk0) ab3Var;
        ByteBuffer byteBuffer = ya3Var.c;
        byteBuffer.getClass();
        y1f.p(byteBuffer.hasArray());
        y1f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = mhc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    jq4 jq4Var = ya3Var.a;
                    if (jq4Var != null) {
                        int i4 = jq4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = jq4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            fk0Var.a = hy.h(byteBuffer.remaining(), i, byteBuffer.array());
            fk0Var.timeUs = ya3Var.e;
            return null;
        } catch (q28 e) {
            return new ep5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ep5(e2);
        }
    }
}
