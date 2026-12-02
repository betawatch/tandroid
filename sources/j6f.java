// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class j6f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            s2c.a(view, charSequence);
            return;
        }
        u2c u2cVar = u2c.w;
        if (u2cVar != null && u2cVar.a == view) {
            u2c.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new u2c(view, charSequence);
            return;
        }
        u2c u2cVar2 = u2c.x;
        if (u2cVar2 != null && u2cVar2.a == view) {
            u2cVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
