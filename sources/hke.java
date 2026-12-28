// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hke {
    public final String a;
    public final String b;

    public hke(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(hke hkeVar, hke hkeVar2) {
        if (hkeVar == hkeVar2) {
            return true;
        }
        if (hkeVar == null || hkeVar2 == null) {
            return false;
        }
        return hkeVar.equals(hkeVar2);
    }

    public static hke c(uwb uwbVar) {
        if (uwbVar instanceof vwb) {
            return new hke(((vwb) uwbVar).emoticon, null);
        }
        if (uwbVar instanceof wwb) {
            return new hke(null, ((wwb) uwbVar).gift.slug);
        }
        return null;
    }

    public static hke d(String str) {
        return new hke(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hke)) {
            return false;
        }
        hke hkeVar = (hke) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = hkeVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, hkeVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
