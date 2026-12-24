// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rx7 {
    public final CharSequence a;
    public final long b;
    public final ih8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public rx7(CharSequence charSequence, long j, ih8 ih8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = ih8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rx7 rx7Var = (rx7) arrayList.get(i);
            ih8 ih8Var = rx7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = rx7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", rx7Var.b);
            bundle.putCharSequence("sender", ih8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", qx7.a(gp.G(ih8Var)));
            } else {
                bundle.putBundle("person", ih8Var.b());
            }
            String str = rx7Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = rx7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", rx7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        ih8 ih8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? qx7.b(charSequence, j, gp.G(ih8Var)) : px7.a(charSequence, j, ih8Var.a);
        String str = this.e;
        if (str != null) {
            px7.b(b, str, this.f);
        }
        return b;
    }
}
