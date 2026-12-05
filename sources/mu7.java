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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mu7 extends nu7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jd8 g;
    public String h;
    public Boolean i;

    public mu7() {
        jd8 jd8Var = new jd8();
        jd8Var.a = "";
        jd8Var.b = null;
        jd8Var.c = null;
        jd8Var.d = null;
        jd8Var.e = false;
        jd8Var.f = false;
        this.g = jd8Var;
    }

    @Override // nu7
    public final void a(Bundle bundle) {
        super.a(bundle);
        jd8 jd8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", jd8Var.a);
        bundle.putBundle("android.messagingStyleUser", jd8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", lu7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", lu7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(p41 p41Var) {
        boolean booleanValue;
        lu7 lu7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) p41Var.c;
        eu7 eu7Var = this.a;
        int i = 0;
        if (eu7Var == null || eu7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            jd8 jd8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? iu7.a(to.G(jd8Var)) : gu7.b(jd8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                gu7.a(a, ((lu7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    hu7.a(a, ((lu7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                gu7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                iu7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                lu7Var = (lu7) arrayList.get(size4);
                if (!TextUtils.isEmpty(lu7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                lu7Var = !arrayList.isEmpty() ? (lu7) a10.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (lu7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(lu7Var.c.a);
        }
        if (lu7Var != null) {
            builder.setContentText(this.h != null ? d(lu7Var) : lu7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((lu7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                lu7 lu7Var2 = (lu7) arrayList.get(size);
                CharSequence d = z ? d(lu7Var2) : lu7Var2.a;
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

    @Override // nu7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(lu7 lu7Var) {
        String str = ri0.b;
        ri0 ri0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ri0.e : ri0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = lu7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = ri0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = lu7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ri0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public mu7(jd8 jd8Var) {
        if (!TextUtils.isEmpty(jd8Var.a)) {
            this.g = jd8Var;
        } else {
            zf6.i("User's name must not be empty.");
            throw null;
        }
    }
}
