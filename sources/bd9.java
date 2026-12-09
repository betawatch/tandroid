// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bd9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static bd9 b(String str) {
        if (str == null) {
            str = "";
        }
        bd9 bd9Var = new bd9();
        if (!str.startsWith("animated_")) {
            bd9Var.f = str;
            bd9Var.h = str.hashCode();
            return bd9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            bd9Var.g = parseLong;
            bd9Var.h = parseLong;
            return bd9Var;
        } catch (Exception unused) {
            bd9Var.f = str;
            bd9Var.h = str.hashCode();
            return bd9Var;
        }
    }

    public static bd9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        bd9 bd9Var = new bd9();
        bd9Var.f = tL_availableReaction.reaction;
        bd9Var.h = r3.hashCode();
        return bd9Var;
    }

    public static bd9 d(TLRPC.Reaction reaction) {
        bd9 bd9Var = new bd9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            bd9Var.a = true;
            return bd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            bd9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            bd9Var.h = r3.hashCode();
            return bd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            bd9Var.g = j;
            bd9Var.h = j;
        }
        return bd9Var;
    }

    public static bd9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        bd9 bd9Var = new bd9();
        bd9Var.b = true;
        long j = tL_availableEffect.id;
        bd9Var.c = j;
        bd9Var.e = tL_availableEffect.effect_animation_id == 0;
        bd9Var.g = tL_availableEffect.effect_sticker_id;
        bd9Var.h = j;
        bd9Var.d = tL_availableEffect.premium_required;
        bd9Var.f = tL_availableEffect.emoticon;
        return bd9Var;
    }

    public final bd9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = pa7.V(qm.e(njc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bd9.class == obj.getClass()) {
            bd9 bd9Var = (bd9) obj;
            if (this.g == bd9Var.g && Objects.equals(this.f, bd9Var.f)) {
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
        if (j != 0 && (e = qm.e(njc.t0, j)) != null) {
            return pa7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return k10.k(sb, this.f, "}");
    }
}
