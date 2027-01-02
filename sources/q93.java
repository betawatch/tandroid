// default package

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q93 {
    public final Context a;
    public final m13 b;
    public final r63 c;
    public final LogSessionId d;
    public nf3 e;
    public y54 f;

    public q93(Context context, m13 m13Var, LogSessionId logSessionId) {
        BitmapFactory.Options options;
        this.a = context.getApplicationContext();
        this.b = m13Var;
        this.d = logSessionId;
        if (Build.VERSION.SDK_INT >= 26) {
            options = new BitmapFactory.Options();
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else {
            options = null;
        }
        gti gtiVar = new gti(context);
        gtiVar.c = p4i.a(Executors.newSingleThreadExecutor());
        gtiVar.d = options;
        gtiVar.a = TLObject.FLAG_12;
        this.c = new r63(gtiVar);
    }
}
