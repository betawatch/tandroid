// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class laf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            u5c.a(view, charSequence);
            return;
        }
        w5c w5cVar = w5c.w;
        if (w5cVar != null && w5cVar.a == view) {
            w5c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new w5c(view, charSequence);
            return;
        }
        w5c w5cVar2 = w5c.x;
        if (w5cVar2 != null && w5cVar2.a == view) {
            w5cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
