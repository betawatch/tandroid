// default package

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kl0 extends hka {
    public final Context r;
    public final int s;

    public kl0(Context context) {
        super(new d93[1], new il0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // hka
    public final f93 g() {
        return new il0(this);
    }

    @Override // y83
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // hka
    public final b93 i(d93 d93Var, f93 f93Var, boolean z) {
        il0 il0Var = (il0) f93Var;
        ByteBuffer byteBuffer = d93Var.c;
        byteBuffer.getClass();
        d7i.q(byteBuffer.hasArray());
        d7i.f(byteBuffer.arrayOffset() == 0);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ojf.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    wo4 wo4Var = d93Var.a;
                    if (wo4Var != null) {
                        int i4 = wo4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = wo4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = TLObject.FLAG_12;
                }
            }
            il0Var.a = qz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            il0Var.timeUs = d93Var.e;
            return null;
        } catch (u18 e) {
            return new sn5("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new sn5(e2);
        }
    }
}
