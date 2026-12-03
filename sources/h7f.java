// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class h7f {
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
