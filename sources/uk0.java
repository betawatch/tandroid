// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class uk0 extends ora {
    public final Context r;
    public final int s;

    public uk0(Context context) {
        super(new rb3[1], new sk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // ora
    public final tb3 g() {
        return new sk0(this);
    }

    @Override // mb3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // ora
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        sk0 sk0Var = (sk0) tb3Var;
        ByteBuffer byteBuffer = rb3Var.c;
        byteBuffer.getClass();
        w2f.p(byteBuffer.hasArray());
        w2f.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = hic.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    dr4 dr4Var = rb3Var.a;
                    if (dr4Var != null) {
                        int i4 = dr4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = dr4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            sk0Var.a = uy.h(byteBuffer.remaining(), i, byteBuffer.array());
            sk0Var.timeUs = rb3Var.e;
            return null;
        } catch (g38 e) {
            return new zp5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new zp5(e2);
        }
    }
}
