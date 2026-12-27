// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class r9h {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            o1e.a(view, charSequence);
            return;
        }
        q1e q1eVar = q1e.w;
        if (q1eVar != null && q1eVar.a == view) {
            q1e.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new q1e(view, charSequence);
            return;
        }
        q1e q1eVar2 = q1e.x;
        if (q1eVar2 != null && q1eVar2.a == view) {
            q1eVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
