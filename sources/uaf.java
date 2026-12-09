// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class uaf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a6c.a(view, charSequence);
            return;
        }
        c6c c6cVar = c6c.w;
        if (c6cVar != null && c6cVar.a == view) {
            c6c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new c6c(view, charSequence);
            return;
        }
        c6c c6cVar2 = c6c.x;
        if (c6cVar2 != null && c6cVar2.a == view) {
            c6cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
