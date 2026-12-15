// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class gcf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n7c.a(view, charSequence);
            return;
        }
        p7c p7cVar = p7c.w;
        if (p7cVar != null && p7cVar.a == view) {
            p7c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new p7c(view, charSequence);
            return;
        }
        p7c p7cVar2 = p7c.x;
        if (p7cVar2 != null && p7cVar2.a == view) {
            p7cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
