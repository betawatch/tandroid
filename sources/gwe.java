// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gwe {
    public final String a;
    public final String b;

    public gwe(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(gwe gweVar, gwe gweVar2) {
        if (gweVar == gweVar2) {
            return true;
        }
        if (gweVar == null || gweVar2 == null) {
            return false;
        }
        return gweVar.equals(gweVar2);
    }

    public static gwe c(dtb dtbVar) {
        if (dtbVar instanceof etb) {
            return new gwe(((etb) dtbVar).emoticon, null);
        }
        if (dtbVar instanceof ftb) {
            return new gwe(null, ((ftb) dtbVar).gift.slug);
        }
        return null;
    }

    public static gwe d(String str) {
        return new gwe(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gwe)) {
            return false;
        }
        gwe gweVar = (gwe) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = gweVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, gweVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
