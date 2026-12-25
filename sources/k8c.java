// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k8c {
    public final String a;
    public final String b;

    public k8c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(k8c k8cVar, k8c k8cVar2) {
        if (k8cVar == k8cVar2) {
            return true;
        }
        if (k8cVar == null || k8cVar2 == null) {
            return false;
        }
        return k8cVar.equals(k8cVar2);
    }

    public static k8c c(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return new k8c(((TLRPC.TL_chatTheme) chatTheme).emoticon, null);
        }
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return new k8c(null, ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift.slug);
        }
        return null;
    }

    public static k8c d(String str) {
        return new k8c(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k8c)) {
            return false;
        }
        k8c k8cVar = (k8c) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = k8cVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, k8cVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
