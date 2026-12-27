// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k38 {
    public final CharSequence a;
    public final long b;
    public final sm8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public k38(CharSequence charSequence, long j, sm8 sm8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = sm8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k38 k38Var = (k38) arrayList.get(i);
            sm8 sm8Var = k38Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = k38Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", k38Var.b);
            bundle.putCharSequence("sender", sm8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", j38.a(fq.G(sm8Var)));
            } else {
                bundle.putBundle("person", sm8Var.b());
            }
            String str = k38Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = k38Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", k38Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        sm8 sm8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? j38.b(charSequence, j, fq.G(sm8Var)) : i38.a(charSequence, j, sm8Var.a);
        String str = this.e;
        if (str != null) {
            i38.b(b, str, this.f);
        }
        return b;
    }
}
