// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ucf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            y7c.a(view, charSequence);
            return;
        }
        a8c a8cVar = a8c.w;
        if (a8cVar != null && a8cVar.a == view) {
            a8c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new a8c(view, charSequence);
            return;
        }
        a8c a8cVar2 = a8c.x;
        if (a8cVar2 != null && a8cVar2.a == view) {
            a8cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
