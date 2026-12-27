// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ff3 {
    public final Context a;
    public final om0 b;
    public final fc3 c;
    public final LogSessionId d;
    public ts4 e;
    public ed4 f;

    public ff3(Context context, om0 om0Var, LogSessionId logSessionId) {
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
        mqh mqhVar = new mqh(context);
        mqhVar.c = h0h.a(Executors.newSingleThreadExecutor());
        mqhVar.d = options;
        mqhVar.a = TLObject.FLAG_12;
        this.c = new fc3(mqhVar);
    }
}
