// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class id9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static id9 b(dqb dqbVar) {
        id9 id9Var = new id9();
        id9Var.f = dqbVar.reaction;
        id9Var.h = r3.hashCode();
        return id9Var;
    }

    public static id9 c(String str) {
        if (str == null) {
            str = "";
        }
        id9 id9Var = new id9();
        if (!str.startsWith("animated_")) {
            id9Var.f = str;
            id9Var.h = str.hashCode();
            return id9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            id9Var.g = parseLong;
            id9Var.h = parseLong;
            return id9Var;
        } catch (Exception unused) {
            id9Var.f = str;
            id9Var.h = str.hashCode();
            return id9Var;
        }
    }

    public static id9 d(cqb cqbVar) {
        id9 id9Var = new id9();
        id9Var.b = true;
        long j = cqbVar.id;
        id9Var.c = j;
        id9Var.e = cqbVar.effect_animation_id == 0;
        id9Var.g = cqbVar.effect_sticker_id;
        id9Var.h = j;
        id9Var.d = cqbVar.premium_required;
        id9Var.f = cqbVar.emoticon;
        return id9Var;
    }

    public static id9 e(TLRPC.Reaction reaction) {
        id9 id9Var = new id9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            id9Var.a = true;
            return id9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            id9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            id9Var.h = r3.hashCode();
            return id9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            id9Var.g = j;
            id9Var.h = j;
        }
        return id9Var;
    }

    public final id9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = xa7.W(cn.e(b6f.w0, j), null, null)) == null) ? this : c(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && id9.class == obj.getClass()) {
            id9 id9Var = (id9) obj;
            if (this.g == id9Var.g && Objects.equals(this.f, id9Var.f)) {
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
        if (j != 0 && (e = cn.e(b6f.w0, j)) != null) {
            return xa7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return h50.k(sb, this.f, "}");
    }
}
