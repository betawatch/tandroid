// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class eqf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            lic.a(view, charSequence);
            return;
        }
        nic nicVar = nic.w;
        if (nicVar != null && nicVar.a == view) {
            nic.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new nic(view, charSequence);
            return;
        }
        nic nicVar2 = nic.x;
        if (nicVar2 != null && nicVar2.a == view) {
            nicVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
