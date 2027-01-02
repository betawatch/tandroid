// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jei {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            p4f.a(view, charSequence);
            return;
        }
        r4f r4fVar = r4f.w;
        if (r4fVar != null && r4fVar.a == view) {
            r4f.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new r4f(view, charSequence);
            return;
        }
        r4f r4fVar2 = r4f.x;
        if (r4fVar2 != null && r4fVar2.a == view) {
            r4fVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
