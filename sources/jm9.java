// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jm9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static jm9 b(String str) {
        if (str == null) {
            str = "";
        }
        jm9 jm9Var = new jm9();
        if (!str.startsWith("animated_")) {
            jm9Var.f = str;
            jm9Var.h = str.hashCode();
            return jm9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            jm9Var.g = parseLong;
            jm9Var.h = parseLong;
            return jm9Var;
        } catch (Exception unused) {
            jm9Var.f = str;
            jm9Var.h = str.hashCode();
            return jm9Var;
        }
    }

    public static jm9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        jm9 jm9Var = new jm9();
        jm9Var.f = tL_availableReaction.reaction;
        jm9Var.h = r3.hashCode();
        return jm9Var;
    }

    public static jm9 d(TLRPC.Reaction reaction) {
        jm9 jm9Var = new jm9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            jm9Var.a = true;
            return jm9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            jm9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            jm9Var.h = r3.hashCode();
            return jm9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            jm9Var.g = j;
            jm9Var.h = j;
        }
        return jm9Var;
    }

    public static jm9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        jm9 jm9Var = new jm9();
        jm9Var.b = true;
        long j = tL_availableEffect.id;
        jm9Var.c = j;
        jm9Var.e = tL_availableEffect.effect_animation_id == 0;
        jm9Var.g = tL_availableEffect.effect_sticker_id;
        jm9Var.h = j;
        jm9Var.d = tL_availableEffect.premium_required;
        jm9Var.f = tL_availableEffect.emoticon;
        return jm9Var;
    }

    public final jm9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = vh7.W(pn.e(mfe.w0, j), null, null)) == null) ? this : b(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jm9.class == obj.getClass()) {
            jm9 jm9Var = (jm9) obj;
            if (this.g == jm9Var.g && Objects.equals(this.f, jm9Var.f)) {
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
        if (j != 0 && (e = pn.e(mfe.w0, j)) != null) {
            return vh7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return w50.k(sb, this.f, "}");
    }
}
