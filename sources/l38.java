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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l38 extends m38 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final sm8 g;
    public String h;
    public Boolean i;

    public l38() {
        sm8 sm8Var = new sm8();
        sm8Var.a = "";
        sm8Var.b = null;
        sm8Var.c = null;
        sm8Var.d = null;
        sm8Var.e = false;
        sm8Var.f = false;
        this.g = sm8Var;
    }

    @Override // m38
    public final void a(Bundle bundle) {
        super.a(bundle);
        sm8 sm8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", sm8Var.a);
        bundle.putBundle("android.messagingStyleUser", sm8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", k38.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", k38.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // m38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(j61 j61Var) {
        boolean booleanValue;
        k38 k38Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) j61Var.c;
        d38 d38Var = this.a;
        int i = 0;
        if (d38Var == null || d38Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            sm8 sm8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? h38.a(fq.G(sm8Var)) : f38.b(sm8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                f38.a(a, ((k38) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    g38.a(a, ((k38) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                f38.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                h38.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                k38Var = (k38) arrayList.get(size4);
                if (!TextUtils.isEmpty(k38Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                k38Var = !arrayList.isEmpty() ? (k38) w50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (k38Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(k38Var.c.a);
        }
        if (k38Var != null) {
            builder.setContentText(this.h != null ? d(k38Var) : k38Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((k38) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                k38 k38Var2 = (k38) arrayList.get(size);
                CharSequence d = z ? d(k38Var2) : k38Var2.a;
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

    @Override // m38
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(k38 k38Var) {
        String str = lk0.b;
        lk0 lk0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? lk0.e : lk0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = k38Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = lk0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = k38Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) lk0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public l38(sm8 sm8Var) {
        if (!TextUtils.isEmpty(sm8Var.a)) {
            this.g = sm8Var;
        } else {
            no6.j("User's name must not be empty.");
            throw null;
        }
    }
}
