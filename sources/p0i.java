// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class p0i {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            ose.a(view, charSequence);
            return;
        }
        qse qseVar = qse.w;
        if (qseVar != null && qseVar.a == view) {
            qse.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new qse(view, charSequence);
            return;
        }
        qse qseVar2 = qse.x;
        if (qseVar2 != null && qseVar2.a == view) {
            qseVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
