// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class bdi {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            l4f.a(view, charSequence);
            return;
        }
        n4f n4fVar = n4f.w;
        if (n4fVar != null && n4fVar.a == view) {
            n4f.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new n4f(view, charSequence);
            return;
        }
        n4f n4fVar2 = n4f.x;
        if (n4fVar2 != null && n4fVar2.a == view) {
            n4fVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
