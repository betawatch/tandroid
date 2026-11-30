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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gr7 extends hr7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ga8 g;
    public String h;
    public Boolean i;

    public gr7() {
        ga8 ga8Var = new ga8();
        ga8Var.a = "";
        ga8Var.b = null;
        ga8Var.c = null;
        ga8Var.d = null;
        ga8Var.e = false;
        ga8Var.f = false;
        this.g = ga8Var;
    }

    @Override // hr7
    public final void a(Bundle bundle) {
        super.a(bundle);
        ga8 ga8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", ga8Var.a);
        bundle.putBundle("android.messagingStyleUser", ga8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", fr7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", fr7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // hr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(r31 r31Var) {
        boolean booleanValue;
        fr7 fr7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        yq7 yq7Var = this.a;
        int i = 0;
        if (yq7Var == null || yq7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            ga8 ga8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? cr7.a(go.G(ga8Var)) : ar7.b(ga8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                ar7.a(a, ((fr7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    br7.a(a, ((fr7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                ar7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                cr7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                fr7Var = (fr7) arrayList.get(size4);
                if (!TextUtils.isEmpty(fr7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                fr7Var = !arrayList.isEmpty() ? (fr7) b00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (fr7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(fr7Var.c.a);
        }
        if (fr7Var != null) {
            builder.setContentText(this.h != null ? d(fr7Var) : fr7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((fr7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                fr7 fr7Var2 = (fr7) arrayList.get(size);
                CharSequence d = z ? d(fr7Var2) : fr7Var2.a;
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

    @Override // hr7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(fr7 fr7Var) {
        String str = th0.b;
        th0 th0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? th0.e : th0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = fr7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = th0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = fr7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) th0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public gr7(ga8 ga8Var) {
        if (!TextUtils.isEmpty(ga8Var.a)) {
            this.g = ga8Var;
        } else {
            wd6.i("User's name must not be empty.");
            throw null;
        }
    }
}
