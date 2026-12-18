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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q28 extends r28 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final km8 g;
    public String h;
    public Boolean i;

    public q28() {
        km8 km8Var = new km8();
        km8Var.a = "";
        km8Var.b = null;
        km8Var.c = null;
        km8Var.d = null;
        km8Var.e = false;
        km8Var.f = false;
        this.g = km8Var;
    }

    @Override // r28
    public final void a(Bundle bundle) {
        super.a(bundle);
        km8 km8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", km8Var.a);
        bundle.putBundle("android.messagingStyleUser", km8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", p28.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", p28.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(q51 q51Var) {
        boolean booleanValue;
        p28 p28Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) q51Var.c;
        i28 i28Var = this.a;
        int i = 0;
        if (i28Var == null || i28Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            km8 km8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? m28.a(hp.G(km8Var)) : k28.b(km8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                k28.a(a, ((p28) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    l28.a(a, ((p28) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                k28.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                m28.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                p28Var = (p28) arrayList.get(size4);
                if (!TextUtils.isEmpty(p28Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                p28Var = !arrayList.isEmpty() ? (p28) y40.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (p28Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(p28Var.c.a);
        }
        if (p28Var != null) {
            builder.setContentText(this.h != null ? d(p28Var) : p28Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((p28) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                p28 p28Var2 = (p28) arrayList.get(size);
                CharSequence d = z ? d(p28Var2) : p28Var2.a;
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

    @Override // r28
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(p28 p28Var) {
        String str = oj0.b;
        oj0 oj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? oj0.e : oj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = p28Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = oj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = p28Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) oj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public q28(km8 km8Var) {
        if (!TextUtils.isEmpty(km8Var.a)) {
            this.g = km8Var;
        } else {
            nn6.k("User's name must not be empty.");
            throw null;
        }
    }
}
