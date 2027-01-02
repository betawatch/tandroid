// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kwe {
    public final String a;
    public final String b;

    public kwe(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(kwe kweVar, kwe kweVar2) {
        if (kweVar == kweVar2) {
            return true;
        }
        if (kweVar == null || kweVar2 == null) {
            return false;
        }
        return kweVar.equals(kweVar2);
    }

    public static kwe c(job jobVar) {
        if (jobVar instanceof kob) {
            return new kwe(((kob) jobVar).emoticon, null);
        }
        if (jobVar instanceof lob) {
            return new kwe(null, ((lob) jobVar).gift.slug);
        }
        return null;
    }

    public static kwe d(String str) {
        return new kwe(str, null);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kwe)) {
            return false;
        }
        kwe kweVar = (kwe) obj;
        String str = this.a;
        String replace = str == null ? null : str.replace("️", "");
        String str2 = kweVar.a;
        return TextUtils.equals(replace, str2 != null ? str2.replace("️", "") : null) && TextUtils.equals(this.b, kweVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = str != null ? str.replace("️", "").hashCode() : 0;
        String str2 = this.b;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
