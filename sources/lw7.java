// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lw7 {
    public final CharSequence a;
    public final long b;
    public final rf8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public lw7(CharSequence charSequence, long j, rf8 rf8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = rf8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lw7 lw7Var = (lw7) arrayList.get(i);
            rf8 rf8Var = lw7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = lw7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", lw7Var.b);
            bundle.putCharSequence("sender", rf8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", kw7.a(gp.G(rf8Var)));
            } else {
                bundle.putBundle("person", rf8Var.b());
            }
            String str = lw7Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = lw7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", lw7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        rf8 rf8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? kw7.b(charSequence, j, gp.G(rf8Var)) : jw7.a(charSequence, j, rf8Var.a);
        String str = this.e;
        if (str != null) {
            jw7.b(b, str, this.f);
        }
        return b;
    }
}
