// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sl0 extends n3b {
    public final Context r;
    public final int s;

    public sl0(Context context) {
        super(new xd3[1], new ql0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // n3b
    public final zd3 g() {
        return new ql0(this);
    }

    @Override // sd3
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // n3b
    public final vd3 i(xd3 xd3Var, zd3 zd3Var, boolean z) {
        ql0 ql0Var = (ql0) zd3Var;
        ByteBuffer byteBuffer = xd3Var.c;
        byteBuffer.getClass();
        nif.q(byteBuffer.hasArray());
        nif.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ovc.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    ew4 ew4Var = xd3Var.a;
                    if (ew4Var != null) {
                        int i4 = ew4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ew4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            ql0Var.a = kz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            ql0Var.timeUs = xd3Var.e;
            return null;
        } catch (md8 e) {
            return new mx5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new mx5(e2);
        }
    }
}
