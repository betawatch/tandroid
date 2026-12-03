// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
