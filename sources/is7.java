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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class is7 extends js7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kb8 g;
    public String h;
    public Boolean i;

    public is7() {
        kb8 kb8Var = new kb8();
        kb8Var.a = "";
        kb8Var.b = null;
        kb8Var.c = null;
        kb8Var.d = null;
        kb8Var.e = false;
        kb8Var.f = false;
        this.g = kb8Var;
    }

    @Override // js7
    public final void a(Bundle bundle) {
        super.a(bundle);
        kb8 kb8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", kb8Var.a);
        bundle.putBundle("android.messagingStyleUser", kb8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", hs7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", hs7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // js7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(c41 c41Var) {
        boolean booleanValue;
        hs7 hs7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        as7 as7Var = this.a;
        int i = 0;
        if (as7Var == null || as7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            kb8 kb8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? es7.a(fo.G(kb8Var)) : cs7.b(kb8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                cs7.a(a, ((hs7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ds7.a(a, ((hs7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                cs7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                es7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                hs7Var = (hs7) arrayList.get(size4);
                if (!TextUtils.isEmpty(hs7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                hs7Var = !arrayList.isEmpty() ? (hs7) m00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (hs7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(hs7Var.c.a);
        }
        if (hs7Var != null) {
            builder.setContentText(this.h != null ? d(hs7Var) : hs7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((hs7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                hs7 hs7Var2 = (hs7) arrayList.get(size);
                CharSequence d = z ? d(hs7Var2) : hs7Var2.a;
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

    @Override // js7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(hs7 hs7Var) {
        String str = di0.b;
        di0 di0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? di0.e : di0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = hs7Var.c.a;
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
        CharSequence charSequence2 = hs7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) di0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public is7(kb8 kb8Var) {
        if (!TextUtils.isEmpty(kb8Var.a)) {
            this.g = kb8Var;
        } else {
            ue6.j("User's name must not be empty.");
            throw null;
        }
    }
}
