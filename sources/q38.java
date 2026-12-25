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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q38 extends r38 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final wm8 g;
    public String h;
    public Boolean i;

    public q38() {
        wm8 wm8Var = new wm8();
        wm8Var.a = "";
        wm8Var.b = null;
        wm8Var.c = null;
        wm8Var.d = null;
        wm8Var.e = false;
        wm8Var.f = false;
        this.g = wm8Var;
    }

    @Override // r38
    public final void a(Bundle bundle) {
        super.a(bundle);
        wm8 wm8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", wm8Var.a);
        bundle.putBundle("android.messagingStyleUser", wm8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", p38.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", p38.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // r38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o61 o61Var) {
        boolean booleanValue;
        p38 p38Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) o61Var.c;
        i38 i38Var = this.a;
        int i = 0;
        if (i38Var == null || i38Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            wm8 wm8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? m38.a(hq.G(wm8Var)) : k38.b(wm8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                k38.a(a, ((p38) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    l38.a(a, ((p38) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                k38.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                m38.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                p38Var = (p38) arrayList.get(size4);
                if (!TextUtils.isEmpty(p38Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                p38Var = !arrayList.isEmpty() ? (p38) y50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (p38Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(p38Var.c.a);
        }
        if (p38Var != null) {
            builder.setContentText(this.h != null ? d(p38Var) : p38Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((p38) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                p38 p38Var2 = (p38) arrayList.get(size);
                CharSequence d = z ? d(p38Var2) : p38Var2.a;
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

    @Override // r38
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(p38 p38Var) {
        String str = ok0.b;
        ok0 ok0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ok0.e : ok0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = p38Var.c.a;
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
        CharSequence charSequence2 = p38Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ok0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public q38(wm8 wm8Var) {
        if (!TextUtils.isEmpty(wm8Var.a)) {
            this.g = wm8Var;
        } else {
            to6.k("User's name must not be empty.");
            throw null;
        }
    }
}
