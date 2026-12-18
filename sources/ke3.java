// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ke3 {
    public final Context a;
    public final f63 b;
    public final kb3 c;
    public final LogSessionId d;
    public lu4 e;
    public gc4 f;

    public ke3(Context context, f63 f63Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = f63Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        i6g i6gVar = new i6g(context);
        i6gVar.c = bgf.a(Executors.newSingleThreadExecutor());
        i6gVar.d = options;
        i6gVar.a = TLObject.FLAG_12;
        this.c = new kb3(i6gVar);
    }
}
