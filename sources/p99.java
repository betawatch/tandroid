// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p99 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static p99 b(blb blbVar) {
        p99 p99Var = new p99();
        p99Var.f = blbVar.reaction;
        p99Var.h = r3.hashCode();
        return p99Var;
    }

    public static p99 c(String str) {
        if (str == null) {
            str = "";
        }
        p99 p99Var = new p99();
        if (!str.startsWith("animated_")) {
            p99Var.f = str;
            p99Var.h = str.hashCode();
            return p99Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            p99Var.g = parseLong;
            p99Var.h = parseLong;
            return p99Var;
        } catch (Exception unused) {
            p99Var.f = str;
            p99Var.h = str.hashCode();
            return p99Var;
        }
    }

    public static p99 d(alb albVar) {
        p99 p99Var = new p99();
        p99Var.b = true;
        long j = albVar.id;
        p99Var.c = j;
        p99Var.e = albVar.effect_animation_id == 0;
        p99Var.g = albVar.effect_sticker_id;
        p99Var.h = j;
        p99Var.d = albVar.premium_required;
        p99Var.f = albVar.emoticon;
        return p99Var;
    }

    public static p99 e(qqc qqcVar) {
        p99 p99Var = new p99();
        if (qqcVar instanceof xqc) {
            p99Var.a = true;
            return p99Var;
        }
        if (qqcVar instanceof vqc) {
            p99Var.f = ((vqc) qqcVar).emoticon;
            p99Var.h = r3.hashCode();
            return p99Var;
        }
        if (qqcVar instanceof uqc) {
            long j = ((uqc) qqcVar).document_id;
            p99Var.g = j;
            p99Var.h = j;
        }
        return p99Var;
    }

    public final p99 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = z77.W(en.e(zhf.w0, j), null, null)) == null) ? this : c(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p99.class == obj.getClass()) {
            p99 p99Var = (p99) obj;
            if (this.g == p99Var.g && Objects.equals(this.f, p99Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(qqc qqcVar) {
        return qqcVar instanceof vqc ? TextUtils.equals(((vqc) qqcVar).emoticon, this.f) : (qqcVar instanceof uqc) && ((uqc) qqcVar).document_id == this.g;
    }

    public final qqc g() {
        if (this.a) {
            return new xqc();
        }
        if (this.f != null) {
            vqc vqcVar = new vqc();
            vqcVar.emoticon = this.f;
            return vqcVar;
        }
        uqc uqcVar = new uqc();
        uqcVar.document_id = this.g;
        return uqcVar;
    }

    public final int hashCode() {
        return Objects.hash(this.f, Long.valueOf(this.g));
    }

    public final String toString() {
        TLRPC.Document e;
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        long j = this.g;
        if (j != 0 && (e = en.e(zhf.w0, j)) != null) {
            return z77.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return c50.k(sb, this.f, "}");
    }
}
