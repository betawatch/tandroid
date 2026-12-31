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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rt7 extends st7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kc8 g;
    public String h;
    public Boolean i;

    public rt7() {
        kc8 kc8Var = new kc8();
        kc8Var.a = "";
        kc8Var.b = null;
        kc8Var.c = null;
        kc8Var.d = null;
        kc8Var.e = false;
        kc8Var.f = false;
        this.g = kc8Var;
    }

    @Override // st7
    public final void a(Bundle bundle) {
        super.a(bundle);
        kc8 kc8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", kc8Var.a);
        bundle.putBundle("android.messagingStyleUser", kc8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", qt7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", qt7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // st7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(w41 w41Var) {
        boolean booleanValue;
        qt7 qt7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) w41Var.c;
        jt7 jt7Var = this.a;
        int i = 0;
        if (jt7Var == null || jt7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            kc8 kc8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? nt7.a(up.I(kc8Var)) : lt7.b(kc8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                lt7.a(a, ((qt7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    mt7.a(a, ((qt7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                lt7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                nt7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                qt7Var = (qt7) arrayList.get(size4);
                if (!TextUtils.isEmpty(qt7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                qt7Var = !arrayList.isEmpty() ? (qt7) c50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (qt7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(qt7Var.c.a);
        }
        if (qt7Var != null) {
            builder.setContentText(this.h != null ? d(qt7Var) : qt7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((qt7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                qt7 qt7Var2 = (qt7) arrayList.get(size);
                CharSequence d = z ? d(qt7Var2) : qt7Var2.a;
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

    @Override // st7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(qt7 qt7Var) {
        String str = mj0.b;
        mj0 mj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? mj0.e : mj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = qt7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = mj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = qt7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) mj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public rt7(kc8 kc8Var) {
        if (!TextUtils.isEmpty(kc8Var.a)) {
            this.g = kc8Var;
        } else {
            qf6.j("User's name must not be empty.");
            throw null;
        }
    }
}
