// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class owb {
    public final String a;
    public final String b;

    public owb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(owb owbVar, owb owbVar2) {
        if (owbVar == owbVar2) {
            return true;
        }
        if (owbVar == null || owbVar2 == null) {
            return false;
        }
        return owbVar.equals(owbVar2);
    }

    public static owb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new owb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new owb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static owb d(String str) {
        return new owb(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof owb)) {
            return false;
        }
        owb owbVar = (owb) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = owbVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, owbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
