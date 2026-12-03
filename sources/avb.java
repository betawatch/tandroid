// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class avb {
    public final String a;
    public final String b;

    public avb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(avb avbVar, avb avbVar2) {
        if (avbVar == avbVar2) {
            return true;
        }
        if (avbVar == null || avbVar2 == null) {
            return false;
        }
        return avbVar.equals(avbVar2);
    }

    public static avb c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new avb(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new avb(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static avb d(String str) {
        return new avb(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof avb)) {
            return false;
        }
        avb avbVar = (avb) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = avbVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, avbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
