// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l79 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static l79 b(String str) {
        if (str == null) {
            str = "";
        }
        l79 l79Var = new l79();
        if (!str.startsWith("animated_")) {
            l79Var.f = str;
            l79Var.h = str.hashCode();
            return l79Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            l79Var.g = parseLong;
            l79Var.h = parseLong;
            return l79Var;
        } catch (Exception unused) {
            l79Var.f = str;
            l79Var.h = str.hashCode();
            return l79Var;
        }
    }

    public static l79 c(TLRPC.TL_availableReaction tL_availableReaction) {
        l79 l79Var = new l79();
        l79Var.f = tL_availableReaction.reaction;
        l79Var.h = r3.hashCode();
        return l79Var;
    }

    public static l79 d(TLRPC.Reaction reaction) {
        l79 l79Var = new l79();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            l79Var.a = true;
            return l79Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            l79Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            l79Var.h = r3.hashCode();
            return l79Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            l79Var.g = j;
            l79Var.h = j;
        }
        return l79Var;
    }

    public static l79 e(TLRPC.TL_availableEffect tL_availableEffect) {
        l79 l79Var = new l79();
        l79Var.b = true;
        long j = tL_availableEffect.id;
        l79Var.c = j;
        l79Var.e = tL_availableEffect.effect_animation_id == 0;
        l79Var.g = tL_availableEffect.effect_sticker_id;
        l79Var.h = j;
        l79Var.d = tL_availableEffect.premium_required;
        l79Var.f = tL_availableEffect.emoticon;
        return l79Var;
    }

    public final l79 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = s67.V(wm.e(aec.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l79.class == obj.getClass()) {
            l79 l79Var = (l79) obj;
            if (this.g == l79Var.g && Objects.equals(this.f, l79Var.f)) {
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
        if (j != 0 && (e = wm.e(aec.t0, j)) != null) {
            return s67.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return b10.k(sb, this.f, "}");
    }
}
