// default package

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dr7 {
    public final CharSequence a;
    public final long b;
    public final t98 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public dr7(CharSequence charSequence, long j, t98 t98Var) {
        this.a = charSequence;
        this.b = j;
        this.c = t98Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dr7 dr7Var = (dr7) arrayList.get(i);
            t98 t98Var = dr7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = dr7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", dr7Var.b);
            bundle.putCharSequence("sender", t98Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", cr7.a(up.I(t98Var)));
            } else {
                bundle.putBundle("person", t98Var.b());
            }
            String str = dr7Var.e;
            if (str != null) {
                bundle.putString(TeXSymbolParser.TYPE_ATTR, str);
            }
            Uri uri = dr7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", dr7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        t98 t98Var = this.c;
        CharSequence charSequence = this.a;
        Notification.MessagingStyle.Message b = i >= 28 ? cr7.b(charSequence, j, up.I(t98Var)) : br7.a(charSequence, j, t98Var.a);
        String str = this.e;
        if (str != null) {
            br7.b(b, str, this.f);
        }
        return b;
    }
}
