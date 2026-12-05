// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lu7 {
    public final CharSequence a;
    public final long b;
    public final jd8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public lu7(CharSequence charSequence, long j, jd8 jd8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = jd8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lu7 lu7Var = (lu7) arrayList.get(i);
            jd8 jd8Var = lu7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = lu7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", lu7Var.b);
            bundle.putCharSequence("sender", jd8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", ku7.a(to.G(jd8Var)));
            } else {
                bundle.putBundle("person", jd8Var.b());
            }
            String str = lu7Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = lu7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", lu7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        jd8 jd8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? ku7.b(charSequence, j, to.G(jd8Var)) : ju7.a(charSequence, j, jd8Var.a);
        String str = this.e;
        if (str != null) {
            ju7.b(b, str, this.f);
        }
        return b;
    }
}
