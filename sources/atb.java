// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class atb {
    public final String a;
    public final String b;

    public atb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(atb atbVar, atb atbVar2) {
        if (atbVar == atbVar2) {
            return true;
        }
        if (atbVar == null || atbVar2 == null) {
            return false;
        }
        return atbVar.equals(atbVar2);
    }

    public static atb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new atb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new atb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static atb d(String str) {
        return new atb(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof atb)) {
            return false;
        }
        atb atbVar = (atb) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = atbVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, atbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
