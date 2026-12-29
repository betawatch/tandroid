// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class g4i {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            pve.a(view, charSequence);
            return;
        }
        rve rveVar = rve.w;
        if (rveVar != null && rveVar.a == view) {
            rve.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new rve(view, charSequence);
            return;
        }
        rve rveVar2 = rve.x;
        if (rveVar2 != null && rveVar2.a == view) {
            rveVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
