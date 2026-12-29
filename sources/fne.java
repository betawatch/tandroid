// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fne {
    public final String a;
    public final String b;

    public fne(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(fne fneVar, fne fneVar2) {
        if (fneVar == fneVar2) {
            return true;
        }
        if (fneVar == null || fneVar2 == null) {
            return false;
        }
        return fneVar.equals(fneVar2);
    }

    public static fne c(czb czbVar) {
        if (czbVar instanceof dzb) {
            return new fne(((dzb) czbVar).emoticon, null);
        }
        if (czbVar instanceof ezb) {
            return new fne(null, ((ezb) czbVar).gift.slug);
        }
        return null;
    }

    public static fne d(String str) {
        return new fne(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fne)) {
            return false;
        }
        fne fneVar = (fne) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = fneVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, fneVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
