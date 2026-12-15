// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class czb {
    public final String a;
    public final String b;

    public czb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(czb czbVar, czb czbVar2) {
        if (czbVar == czbVar2) {
            return true;
        }
        if (czbVar == null || czbVar2 == null) {
            return false;
        }
        return czbVar.equals(czbVar2);
    }

    public static czb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new czb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new czb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static czb d(String str) {
        return new czb(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof czb)) {
            return false;
        }
        czb czbVar = (czb) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = czbVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, czbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
