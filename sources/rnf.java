// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rnf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            fgc.a(view, charSequence);
            return;
        }
        hgc hgcVar = hgc.w;
        if (hgcVar != null && hgcVar.a == view) {
            hgc.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new hgc(view, charSequence);
            return;
        }
        hgc hgcVar2 = hgc.x;
        if (hgcVar2 != null && hgcVar2.a == view) {
            hgcVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
