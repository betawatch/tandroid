// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gf3 {
    public final Context a;
    public final om0 b;
    public final gc3 c;
    public final LogSessionId d;
    public us4 e;
    public fd4 f;

    public gf3(Context context, om0 om0Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = om0Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        bsh bshVar = new bsh(context);
        bshVar.c = v1h.a(Executors.newSingleThreadExecutor());
        bshVar.d = options;
        bshVar.a = TLObject.FLAG_12;
        this.c = new gc3(bshVar);
    }
}
