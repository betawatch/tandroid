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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jq7 extends kq7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final k98 g;
    public String h;
    public Boolean i;

    public jq7() {
        k98 k98Var = new k98();
        k98Var.a = "";
        k98Var.b = null;
        k98Var.c = null;
        k98Var.d = null;
        k98Var.e = false;
        k98Var.f = false;
        this.g = k98Var;
    }

    @Override // kq7
    public final void a(Bundle bundle) {
        super.a(bundle);
        k98 k98Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", k98Var.a);
        bundle.putBundle("android.messagingStyleUser", k98Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", iq7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", iq7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // kq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(q41 q41Var) {
        boolean booleanValue;
        iq7 iq7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) q41Var.c;
        bq7 bq7Var = this.a;
        int i = 0;
        if (bq7Var == null || bq7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            k98 k98Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? fq7.a(gp.G(k98Var)) : dq7.b(k98Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                dq7.a(a, ((iq7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    eq7.a(a, ((iq7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                dq7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                fq7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                iq7Var = (iq7) arrayList.get(size4);
                if (!TextUtils.isEmpty(iq7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                iq7Var = !arrayList.isEmpty() ? (iq7) b10.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (iq7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(iq7Var.c.a);
        }
        if (iq7Var != null) {
            builder.setContentText(this.h != null ? d(iq7Var) : iq7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((iq7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                iq7 iq7Var2 = (iq7) arrayList.get(size);
                CharSequence d = z ? d(iq7Var2) : iq7Var2.a;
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

    @Override // kq7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(iq7 iq7Var) {
        String str = ti0.b;
        ti0 ti0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ti0.e : ti0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = iq7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = ti0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = iq7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ti0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public jq7(k98 k98Var) {
        if (!TextUtils.isEmpty(k98Var.a)) {
            this.g = k98Var;
        } else {
            no5.i("User's name must not be empty.");
            throw null;
        }
    }
}
