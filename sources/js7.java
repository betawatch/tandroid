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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class js7 extends ks7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final lb8 g;
    public String h;
    public Boolean i;

    public js7() {
        lb8 lb8Var = new lb8();
        lb8Var.a = "";
        lb8Var.b = null;
        lb8Var.c = null;
        lb8Var.d = null;
        lb8Var.e = false;
        lb8Var.f = false;
        this.g = lb8Var;
    }

    @Override // ks7
    public final void a(Bundle bundle) {
        super.a(bundle);
        lb8 lb8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", lb8Var.a);
        bundle.putBundle("android.messagingStyleUser", lb8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", is7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", is7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // ks7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(c41 c41Var) {
        boolean booleanValue;
        is7 is7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        bs7 bs7Var = this.a;
        int i = 0;
        if (bs7Var == null || bs7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            lb8 lb8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? fs7.a(fo.G(lb8Var)) : ds7.b(lb8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                ds7.a(a, ((is7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    es7.a(a, ((is7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                ds7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                fs7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                is7Var = (is7) arrayList.get(size4);
                if (!TextUtils.isEmpty(is7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                is7Var = !arrayList.isEmpty() ? (is7) m00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (is7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(is7Var.c.a);
        }
        if (is7Var != null) {
            builder.setContentText(this.h != null ? d(is7Var) : is7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((is7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                is7 is7Var2 = (is7) arrayList.get(size);
                CharSequence d = z ? d(is7Var2) : is7Var2.a;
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

    @Override // ks7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(is7 is7Var) {
        String str = di0.b;
        di0 di0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? di0.e : di0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = is7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = di0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = is7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) di0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public js7(lb8 lb8Var) {
        if (!TextUtils.isEmpty(lb8Var.a)) {
            this.g = lb8Var;
        } else {
            te6.i("User's name must not be empty.");
            throw null;
        }
    }
}
