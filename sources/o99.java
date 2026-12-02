// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o99 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static o99 b(String str) {
        if (str == null) {
            str = "";
        }
        o99 o99Var = new o99();
        if (!str.startsWith("animated_")) {
            o99Var.f = str;
            o99Var.h = str.hashCode();
            return o99Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            o99Var.g = parseLong;
            o99Var.h = parseLong;
            return o99Var;
        } catch (Exception unused) {
            o99Var.f = str;
            o99Var.h = str.hashCode();
            return o99Var;
        }
    }

    public static o99 c(TLRPC.TL_availableReaction tL_availableReaction) {
        o99 o99Var = new o99();
        o99Var.f = tL_availableReaction.reaction;
        o99Var.h = r3.hashCode();
        return o99Var;
    }

    public static o99 d(TLRPC.Reaction reaction) {
        o99 o99Var = new o99();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            o99Var.a = true;
            return o99Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            o99Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            o99Var.h = r3.hashCode();
            return o99Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            o99Var.g = j;
            o99Var.h = j;
        }
        return o99Var;
    }

    public static o99 e(TLRPC.TL_availableEffect tL_availableEffect) {
        o99 o99Var = new o99();
        o99Var.b = true;
        long j = tL_availableEffect.id;
        o99Var.c = j;
        o99Var.e = tL_availableEffect.effect_animation_id == 0;
        o99Var.g = tL_availableEffect.effect_sticker_id;
        o99Var.h = j;
        o99Var.d = tL_availableEffect.premium_required;
        o99Var.f = tL_availableEffect.emoticon;
        return o99Var;
    }

    public final o99 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = z77.V(vl.e(dgc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o99.class == obj.getClass()) {
            o99 o99Var = (o99) obj;
            if (this.g == o99Var.g && Objects.equals(this.f, o99Var.f)) {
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
        if (j != 0 && (e = vl.e(dgc.t0, j)) != null) {
            return z77.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return m00.k(sb, this.f, "}");
    }
}
