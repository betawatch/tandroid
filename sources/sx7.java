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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sx7 extends tx7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ih8 g;
    public String h;
    public Boolean i;

    public sx7() {
        ih8 ih8Var = new ih8();
        ih8Var.a = "";
        ih8Var.b = null;
        ih8Var.c = null;
        ih8Var.d = null;
        ih8Var.e = false;
        ih8Var.f = false;
        this.g = ih8Var;
    }

    @Override // tx7
    public final void a(Bundle bundle) {
        super.a(bundle);
        ih8 ih8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", ih8Var.a);
        bundle.putBundle("android.messagingStyleUser", ih8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", rx7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", rx7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // tx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(w41 w41Var) {
        boolean booleanValue;
        rx7 rx7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        kx7 kx7Var = this.a;
        int i = 0;
        if (kx7Var == null || kx7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            ih8 ih8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? ox7.a(gp.G(ih8Var)) : mx7.b(ih8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                mx7.a(a, ((rx7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    nx7.a(a, ((rx7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                mx7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                ox7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                rx7Var = (rx7) arrayList.get(size4);
                if (!TextUtils.isEmpty(rx7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                rx7Var = !arrayList.isEmpty() ? (rx7) o40.h(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (rx7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(rx7Var.c.a);
        }
        if (rx7Var != null) {
            builder.setContentText(this.h != null ? d(rx7Var) : rx7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((rx7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                rx7 rx7Var2 = (rx7) arrayList.get(size);
                CharSequence d = z ? d(rx7Var2) : rx7Var2.a;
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

    @Override // tx7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(rx7 rx7Var) {
        String str = cj0.b;
        cj0 cj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? cj0.e : cj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = rx7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = cj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = rx7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) cj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public sx7(ih8 ih8Var) {
        if (!TextUtils.isEmpty(ih8Var.a)) {
            this.g = ih8Var;
        } else {
            vi6.i("User's name must not be empty.");
            throw null;
        }
    }
}
