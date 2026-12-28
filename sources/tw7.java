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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tw7 extends uw7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final of8 g;
    public String h;
    public Boolean i;

    public tw7() {
        of8 of8Var = new of8();
        of8Var.a = "";
        of8Var.b = null;
        of8Var.c = null;
        of8Var.d = null;
        of8Var.e = false;
        of8Var.f = false;
        this.g = of8Var;
    }

    @Override // uw7
    public final void a(Bundle bundle) {
        super.a(bundle);
        of8 of8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", of8Var.a);
        bundle.putBundle("android.messagingStyleUser", of8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", sw7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", sw7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // uw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(h51 h51Var) {
        boolean booleanValue;
        sw7 sw7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) h51Var.c;
        lw7 lw7Var = this.a;
        int i = 0;
        if (lw7Var == null || lw7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            of8 of8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? pw7.a(sp.G(of8Var)) : nw7.b(of8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                nw7.a(a, ((sw7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ow7.a(a, ((sw7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                nw7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                pw7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                sw7Var = (sw7) arrayList.get(size4);
                if (!TextUtils.isEmpty(sw7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                sw7Var = !arrayList.isEmpty() ? (sw7) h50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (sw7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(sw7Var.c.a);
        }
        if (sw7Var != null) {
            builder.setContentText(this.h != null ? d(sw7Var) : sw7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((sw7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                sw7 sw7Var2 = (sw7) arrayList.get(size);
                CharSequence d = z ? d(sw7Var2) : sw7Var2.a;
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

    @Override // uw7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(sw7 sw7Var) {
        String str = sj0.b;
        sj0 sj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? sj0.e : sj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = sw7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = sj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = sw7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public tw7(of8 of8Var) {
        if (!TextUtils.isEmpty(of8Var.a)) {
            this.g = of8Var;
        } else {
            ji6.l("User's name must not be empty.");
            throw null;
        }
    }
}
