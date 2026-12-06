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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tu7 extends uu7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final qd8 g;
    public String h;
    public Boolean i;

    public tu7() {
        qd8 qd8Var = new qd8();
        qd8Var.a = "";
        qd8Var.b = null;
        qd8Var.c = null;
        qd8Var.d = null;
        qd8Var.e = false;
        qd8Var.f = false;
        this.g = qd8Var;
    }

    @Override // uu7
    public final void a(Bundle bundle) {
        super.a(bundle);
        qd8 qd8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", qd8Var.a);
        bundle.putBundle("android.messagingStyleUser", qd8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", su7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", su7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // uu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(u41 u41Var) {
        boolean booleanValue;
        su7 su7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) u41Var.c;
        lu7 lu7Var = this.a;
        int i = 0;
        if (lu7Var == null || lu7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            qd8 qd8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? pu7.a(yo.G(qd8Var)) : nu7.b(qd8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                nu7.a(a, ((su7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ou7.a(a, ((su7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                nu7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                pu7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                su7Var = (su7) arrayList.get(size4);
                if (!TextUtils.isEmpty(su7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                su7Var = !arrayList.isEmpty() ? (su7) f10.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (su7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(su7Var.c.a);
        }
        if (su7Var != null) {
            builder.setContentText(this.h != null ? d(su7Var) : su7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((su7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                su7 su7Var2 = (su7) arrayList.get(size);
                CharSequence d = z ? d(su7Var2) : su7Var2.a;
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

    @Override // uu7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(su7 su7Var) {
        String str = wi0.b;
        wi0 wi0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? wi0.e : wi0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = su7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = wi0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = su7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public tu7(qd8 qd8Var) {
        if (!TextUtils.isEmpty(qd8Var.a)) {
            this.g = qd8Var;
        } else {
            eg6.i("User's name must not be empty.");
            throw null;
        }
    }
}
