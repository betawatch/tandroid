// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class k3f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            c0c.a(view, charSequence);
            return;
        }
        e0c e0cVar = e0c.w;
        if (e0cVar != null && e0cVar.a == view) {
            e0c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new e0c(view, charSequence);
            return;
        }
        e0c e0cVar2 = e0c.x;
        if (e0cVar2 != null && e0cVar2.a == view) {
            e0cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
