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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mw7 extends nw7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final rf8 g;
    public String h;
    public Boolean i;

    public mw7() {
        rf8 rf8Var = new rf8();
        rf8Var.a = "";
        rf8Var.b = null;
        rf8Var.c = null;
        rf8Var.d = null;
        rf8Var.e = false;
        rf8Var.f = false;
        this.g = rf8Var;
    }

    @Override // nw7
    public final void a(Bundle bundle) {
        super.a(bundle);
        rf8 rf8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", rf8Var.a);
        bundle.putBundle("android.messagingStyleUser", rf8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", lw7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", lw7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // nw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z41 z41Var) {
        boolean booleanValue;
        lw7 lw7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        ew7 ew7Var = this.a;
        int i = 0;
        if (ew7Var == null || ew7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            rf8 rf8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? iw7.a(gp.G(rf8Var)) : gw7.b(rf8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                gw7.a(a, ((lw7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    hw7.a(a, ((lw7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                gw7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                iw7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                lw7Var = (lw7) arrayList.get(size4);
                if (!TextUtils.isEmpty(lw7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                lw7Var = !arrayList.isEmpty() ? (lw7) o40.h(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (lw7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(lw7Var.c.a);
        }
        if (lw7Var != null) {
            builder.setContentText(this.h != null ? d(lw7Var) : lw7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((lw7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                lw7 lw7Var2 = (lw7) arrayList.get(size);
                CharSequence d = z ? d(lw7Var2) : lw7Var2.a;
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

    @Override // nw7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(lw7 lw7Var) {
        String str = cj0.b;
        cj0 cj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? cj0.e : cj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = lw7Var.c.a;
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
        CharSequence charSequence2 = lw7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) cj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public mw7(rf8 rf8Var) {
        if (!TextUtils.isEmpty(rf8Var.a)) {
            this.g = rf8Var;
        } else {
            gi6.j("User's name must not be empty.");
            throw null;
        }
    }
}
