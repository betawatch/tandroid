// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p38 {
    public final CharSequence a;
    public final long b;
    public final wm8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public p38(CharSequence charSequence, long j, wm8 wm8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = wm8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p38 p38Var = (p38) arrayList.get(i);
            wm8 wm8Var = p38Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = p38Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", p38Var.b);
            bundle.putCharSequence("sender", wm8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", o38.a(hq.G(wm8Var)));
            } else {
                bundle.putBundle("person", wm8Var.b());
            }
            String str = p38Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = p38Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", p38Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        wm8 wm8Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? o38.b(charSequence, j, hq.G(wm8Var)) : n38.a(charSequence, j, wm8Var.a);
        String str = this.e;
        if (str != null) {
            n38.b(b, str, this.f);
        }
        return b;
    }
}
