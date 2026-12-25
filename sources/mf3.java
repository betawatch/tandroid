// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mf3 {
    public final Context a;
    public final h73 b;
    public final mc3 c;
    public final LogSessionId d;
    public at4 e;
    public kd4 f;

    public mf3(Context context, h73 h73Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = h73Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        l7g l7gVar = new l7g(context);
        l7gVar.c = ghf.a(Executors.newSingleThreadExecutor());
        l7gVar.d = options;
        l7gVar.a = TLObject.FLAG_12;
        this.c = new mc3(l7gVar);
    }
}
