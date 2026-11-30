// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class f5f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            j1c.a(view, charSequence);
            return;
        }
        l1c l1cVar = l1c.w;
        if (l1cVar != null && l1cVar.a == view) {
            l1c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new l1c(view, charSequence);
            return;
        }
        l1c l1cVar2 = l1c.x;
        if (l1cVar2 != null && l1cVar2.a == view) {
            l1cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
