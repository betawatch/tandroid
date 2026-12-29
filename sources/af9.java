// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class af9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static af9 b(lsb lsbVar) {
        af9 af9Var = new af9();
        af9Var.f = lsbVar.reaction;
        af9Var.h = r3.hashCode();
        return af9Var;
    }

    public static af9 c(String str) {
        if (str == null) {
            str = "";
        }
        af9 af9Var = new af9();
        if (!str.startsWith("animated_")) {
            af9Var.f = str;
            af9Var.h = str.hashCode();
            return af9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            af9Var.g = parseLong;
            af9Var.h = parseLong;
            return af9Var;
        } catch (Exception unused) {
            af9Var.f = str;
            af9Var.h = str.hashCode();
            return af9Var;
        }
    }

    public static af9 d(ksb ksbVar) {
        af9 af9Var = new af9();
        af9Var.b = true;
        long j = ksbVar.id;
        af9Var.c = j;
        af9Var.e = ksbVar.effect_animation_id == 0;
        af9Var.g = ksbVar.effect_sticker_id;
        af9Var.h = j;
        af9Var.d = ksbVar.premium_required;
        af9Var.f = ksbVar.emoticon;
        return af9Var;
    }

    public static af9 e(TLRPC.Reaction reaction) {
        af9 af9Var = new af9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            af9Var.a = true;
            return af9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            af9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            af9Var.h = r3.hashCode();
            return af9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            af9Var.g = j;
            af9Var.h = j;
        }
        return af9Var;
    }

    public final af9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = dc7.W(cn.e(t9f.w0, j), null, null)) == null) ? this : c(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && af9.class == obj.getClass()) {
            af9 af9Var = (af9) obj;
            if (this.g == af9Var.g && Objects.equals(this.f, af9Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(TLRPC.Reaction reaction) {
        return reaction instanceof TLRPC.TL_reactionEmoji ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, this.f) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == this.g;
    }

    public final TLRPC.Reaction g() {
        if (this.a) {
            return new TLRPC.TL_reactionPaid();
        }
        if (this.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = this.f;
            return tL_reactionEmoji;
        }
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
        tL_reactionCustomEmoji.document_id = this.g;
        return tL_reactionCustomEmoji;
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
        if (j != 0 && (e = cn.e(t9f.w0, j)) != null) {
            return dc7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return h50.k(sb, this.f, "}");
    }
}
