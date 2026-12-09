// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gl0 extends kua {
    public final Context r;
    public final int s;

    public gl0(Context context) {
        super(new bc3[1], new el0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // kua
    public final dc3 g() {
        return new el0(this);
    }

    @Override // wb3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // kua
    public final zb3 i(bc3 bc3Var, dc3 dc3Var, boolean z) {
        el0 el0Var = (el0) dc3Var;
        ByteBuffer byteBuffer = bc3Var.c;
        byteBuffer.getClass();
        p5f.p(byteBuffer.hasArray());
        p5f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = wkc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    ur4 ur4Var = bc3Var.a;
                    if (ur4Var != null) {
                        int i4 = ur4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ur4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            el0Var.a = gz.h(byteBuffer.remaining(), i, byteBuffer.array());
            el0Var.timeUs = bc3Var.e;
            return null;
        } catch (c68 e) {
            return new sr5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new sr5(e2);
        }
    }
}
