// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hub {
    public final String a;
    public final String b;

    public hub(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(hub hubVar, hub hubVar2) {
        if (hubVar == hubVar2) {
            return true;
        }
        if (hubVar == null || hubVar2 == null) {
            return false;
        }
        return hubVar.equals(hubVar2);
    }

    public static hub c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new hub(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new hub(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static hub d(String str) {
        return new hub(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hub)) {
            return false;
        }
        hub hubVar = (hub) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = hubVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, hubVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
