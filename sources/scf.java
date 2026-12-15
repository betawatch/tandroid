// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class scf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            w7c.a(view, charSequence);
            return;
        }
        y7c y7cVar = y7c.w;
        if (y7cVar != null && y7cVar.a == view) {
            y7c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new y7c(view, charSequence);
            return;
        }
        y7c y7cVar2 = y7c.x;
        if (y7cVar2 != null && y7cVar2.a == view) {
            y7cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
