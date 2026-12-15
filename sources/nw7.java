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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nw7 extends ow7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final sf8 g;
    public String h;
    public Boolean i;

    public nw7() {
        sf8 sf8Var = new sf8();
        sf8Var.a = "";
        sf8Var.b = null;
        sf8Var.c = null;
        sf8Var.d = null;
        sf8Var.e = false;
        sf8Var.f = false;
        this.g = sf8Var;
    }

    @Override // ow7
    public final void a(Bundle bundle) {
        super.a(bundle);
        sf8 sf8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", sf8Var.a);
        bundle.putBundle("android.messagingStyleUser", sf8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", mw7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", mw7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // ow7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z41 z41Var) {
        boolean booleanValue;
        mw7 mw7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        fw7 fw7Var = this.a;
        int i = 0;
        if (fw7Var == null || fw7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            sf8 sf8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? jw7.a(gp.G(sf8Var)) : hw7.b(sf8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                hw7.a(a, ((mw7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    iw7.a(a, ((mw7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                hw7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                jw7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                mw7Var = (mw7) arrayList.get(size4);
                if (!TextUtils.isEmpty(mw7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                mw7Var = !arrayList.isEmpty() ? (mw7) o40.h(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (mw7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(mw7Var.c.a);
        }
        if (mw7Var != null) {
            builder.setContentText(this.h != null ? d(mw7Var) : mw7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((mw7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                mw7 mw7Var2 = (mw7) arrayList.get(size);
                CharSequence d = z ? d(mw7Var2) : mw7Var2.a;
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

    @Override // ow7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(mw7 mw7Var) {
        String str = cj0.b;
        cj0 cj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? cj0.e : cj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = mw7Var.c.a;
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
        CharSequence charSequence2 = mw7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) cj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public nw7(sf8 sf8Var) {
        if (!TextUtils.isEmpty(sf8Var.a)) {
            this.g = sf8Var;
        } else {
            hi6.j("User's name must not be empty.");
            throw null;
        }
    }
}
