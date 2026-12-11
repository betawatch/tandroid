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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mv7 extends nv7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final me8 g;
    public String h;
    public Boolean i;

    public mv7() {
        me8 me8Var = new me8();
        me8Var.a = "";
        me8Var.b = null;
        me8Var.c = null;
        me8Var.d = null;
        me8Var.e = false;
        me8Var.f = false;
        this.g = me8Var;
    }

    @Override // nv7
    public final void a(Bundle bundle) {
        super.a(bundle);
        me8 me8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", me8Var.a);
        bundle.putBundle("android.messagingStyleUser", me8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", lv7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", lv7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // nv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z41 z41Var) {
        boolean booleanValue;
        lv7 lv7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        ev7 ev7Var = this.a;
        int i = 0;
        if (ev7Var == null || ev7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            me8 me8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? iv7.a(fp.G(me8Var)) : gv7.b(me8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                gv7.a(a, ((lv7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    hv7.a(a, ((lv7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                gv7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                iv7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                lv7Var = (lv7) arrayList.get(size4);
                if (!TextUtils.isEmpty(lv7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                lv7Var = !arrayList.isEmpty() ? (lv7) j10.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (lv7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(lv7Var.c.a);
        }
        if (lv7Var != null) {
            builder.setContentText(this.h != null ? d(lv7Var) : lv7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((lv7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                lv7 lv7Var2 = (lv7) arrayList.get(size);
                CharSequence d = z ? d(lv7Var2) : lv7Var2.a;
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

    @Override // nv7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(lv7 lv7Var) {
        String str = cj0.b;
        cj0 cj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? cj0.e : cj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = lv7Var.c.a;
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
        CharSequence charSequence2 = lv7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) cj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public mv7(me8 me8Var) {
        if (!TextUtils.isEmpty(me8Var.a)) {
            this.g = me8Var;
        } else {
            ih6.i("User's name must not be empty.");
            throw null;
        }
    }
}
