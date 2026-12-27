// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class f8h {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            c0e.a(view, charSequence);
            return;
        }
        e0e e0eVar = e0e.w;
        if (e0eVar != null && e0eVar.a == view) {
            e0e.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new e0e(view, charSequence);
            return;
        }
        e0e e0eVar2 = e0e.x;
        if (e0eVar2 != null && e0eVar2.a == view) {
            e0eVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
