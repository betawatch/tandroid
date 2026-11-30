// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class srb {
    public final String a;
    public final String b;

    public srb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(srb srbVar, srb srbVar2) {
        if (srbVar == srbVar2) {
            return true;
        }
        if (srbVar == null || srbVar2 == null) {
            return false;
        }
        return srbVar.equals(srbVar2);
    }

    public static srb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new srb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new srb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static srb d(String str) {
        return new srb(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof srb)) {
            return false;
        }
        srb srbVar = (srb) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = srbVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, srbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
