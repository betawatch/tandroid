// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ow7 {
    public final CharSequence a;
    public final long b;
    public final uf8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public ow7(CharSequence charSequence, long j, uf8 uf8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = uf8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ow7 ow7Var = (ow7) arrayList.get(i);
            uf8 uf8Var = ow7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = ow7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", ow7Var.b);
            bundle.putCharSequence("sender", uf8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", nw7.a(gp.G(uf8Var)));
            } else {
                bundle.putBundle("person", uf8Var.b());
            }
            String str = ow7Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = ow7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", ow7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        uf8 uf8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? nw7.b(charSequence, j, gp.G(uf8Var)) : mw7.a(charSequence, j, uf8Var.a);
        String str = this.e;
        if (str != null) {
            mw7.b(b, str, this.f);
        }
        return b;
    }
}
