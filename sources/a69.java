// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a69 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static a69 b(tfb tfbVar) {
        a69 a69Var = new a69();
        a69Var.f = tfbVar.reaction;
        a69Var.h = r3.hashCode();
        return a69Var;
    }

    public static a69 c(String str) {
        if (str == null) {
            str = "";
        }
        a69 a69Var = new a69();
        if (!str.startsWith("animated_")) {
            a69Var.f = str;
            a69Var.h = str.hashCode();
            return a69Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            a69Var.g = parseLong;
            a69Var.h = parseLong;
            return a69Var;
        } catch (Exception unused) {
            a69Var.f = str;
            a69Var.h = str.hashCode();
            return a69Var;
        }
    }

    public static a69 d(sfb sfbVar) {
        a69 a69Var = new a69();
        a69Var.b = true;
        long j = sfbVar.id;
        a69Var.c = j;
        a69Var.e = sfbVar.effect_animation_id == 0;
        a69Var.g = sfbVar.effect_sticker_id;
        a69Var.h = j;
        a69Var.d = sfbVar.premium_required;
        a69Var.f = sfbVar.emoticon;
        return a69Var;
    }

    public static a69 e(zpc zpcVar) {
        a69 a69Var = new a69();
        if (zpcVar instanceof gqc) {
            a69Var.a = true;
            return a69Var;
        }
        if (zpcVar instanceof eqc) {
            a69Var.f = ((eqc) zpcVar).emoticon;
            a69Var.h = r3.hashCode();
            return a69Var;
        }
        if (zpcVar instanceof dqc) {
            long j = ((dqc) zpcVar).document_id;
            a69Var.g = j;
            a69Var.h = j;
        }
        return a69Var;
    }

    public final a69 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = n57.W(en.e(yhf.w0, j), null, null)) == null) ? this : c(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a69.class == obj.getClass()) {
            a69 a69Var = (a69) obj;
            if (this.g == a69Var.g && Objects.equals(this.f, a69Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(zpc zpcVar) {
        return zpcVar instanceof eqc ? TextUtils.equals(((eqc) zpcVar).emoticon, this.f) : (zpcVar instanceof dqc) && ((dqc) zpcVar).document_id == this.g;
    }

    public final zpc g() {
        if (this.a) {
            return new gqc();
        }
        if (this.f != null) {
            eqc eqcVar = new eqc();
            eqcVar.emoticon = this.f;
            return eqcVar;
        }
        dqc dqcVar = new dqc();
        dqcVar.document_id = this.g;
        return dqcVar;
    }

    public final int hashCode() {
        return Objects.hash(this.f, Long.valueOf(this.g));
    }

    public final String toString() {
        dsb e;
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        long j = this.g;
        if (j != 0 && (e = en.e(yhf.w0, j)) != null) {
            return n57.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return b50.k(sb, this.f, "}");
    }
}
