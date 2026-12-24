// default package

import android.app.Notification;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e48 extends f48 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final wn8 g;
    public String h;
    public Boolean i;

    public e48() {
        wn8 wn8Var = new wn8();
        wn8Var.a = "";
        wn8Var.b = null;
        wn8Var.c = null;
        wn8Var.d = null;
        wn8Var.e = false;
        wn8Var.f = false;
        this.g = wn8Var;
    }

    @Override // f48
    public final void a(Bundle bundle) {
        super.a(bundle);
        wn8 wn8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", wn8Var.a);
        bundle.putBundle("android.messagingStyleUser", wn8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", d48.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", d48.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // f48
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(q61 q61Var) {
        boolean booleanValue;
        d48 d48Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) q61Var.c;
        w38 w38Var = this.a;
        int i = 0;
        if (w38Var == null || w38Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
            Boolean bool = this.i;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            }
            booleanValue = false;
        } else {
            if (this.h != null) {
                booleanValue = true;
            }
            booleanValue = false;
        }
        this.i = Boolean.valueOf(booleanValue);
        int i2 = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.e;
        if (i2 >= 24) {
            wn8 wn8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? a48.a(hq.G(wn8Var)) : y38.b(wn8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                y38.a(a, ((d48) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    z38.a(a, ((d48) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                y38.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                a48.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                d48Var = (d48) arrayList.get(size4);
                if (!TextUtils.isEmpty(d48Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                d48Var = !arrayList.isEmpty() ? (d48) y50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (d48Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(d48Var.c.a);
        }
        if (d48Var != null) {
            builder.setContentText(this.h != null ? d(d48Var) : d48Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((d48) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                d48 d48Var2 = (d48) arrayList.get(size);
                CharSequence d = z ? d(d48Var2) : d48Var2.a;
                if (size != arrayList.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, d);
            }
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
        }
        z = true;
        while (size >= 0) {
        }
        new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
    }

    @Override // f48
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(d48 d48Var) {
        String str = ok0.b;
        ok0 ok0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ok0.e : ok0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = d48Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = ok0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = d48Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ok0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public e48(wn8 wn8Var) {
        if (!TextUtils.isEmpty(wn8Var.a)) {
            this.g = wn8Var;
        } else {
            wo6.j("User's name must not be empty.");
            throw null;
        }
    }
}
