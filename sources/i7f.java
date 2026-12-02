// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class i7f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            l3c.a(view, charSequence);
            return;
        }
        n3c n3cVar = n3c.w;
        if (n3cVar != null && n3cVar.a == view) {
            n3c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new n3c(view, charSequence);
            return;
        }
        n3c n3cVar2 = n3c.x;
        if (n3cVar2 != null && n3cVar2.a == view) {
            n3cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
