// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class qcf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            u7c.a(view, charSequence);
            return;
        }
        w7c w7cVar = w7c.w;
        if (w7cVar != null && w7cVar.a == view) {
            w7c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new w7c(view, charSequence);
            return;
        }
        w7c w7cVar2 = w7c.x;
        if (w7cVar2 != null && w7cVar2.a == view) {
            w7cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
