// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fub {
    public final String a;
    public final String b;

    public fub(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(fub fubVar, fub fubVar2) {
        if (fubVar == fubVar2) {
            return true;
        }
        if (fubVar == null || fubVar2 == null) {
            return false;
        }
        return fubVar.equals(fubVar2);
    }

    public static fub c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new fub(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new fub(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static fub d(String str) {
        return new fub(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fub)) {
            return false;
        }
        fub fubVar = (fub) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = fubVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, fubVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
