// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k89 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static k89 b(String str) {
        if (str == null) {
            str = "";
        }
        k89 k89Var = new k89();
        if (!str.startsWith("animated_")) {
            k89Var.f = str;
            k89Var.h = str.hashCode();
            return k89Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            k89Var.g = parseLong;
            k89Var.h = parseLong;
            return k89Var;
        } catch (Exception unused) {
            k89Var.f = str;
            k89Var.h = str.hashCode();
            return k89Var;
        }
    }

    public static k89 c(TLRPC.TL_availableReaction tL_availableReaction) {
        k89 k89Var = new k89();
        k89Var.f = tL_availableReaction.reaction;
        k89Var.h = r3.hashCode();
        return k89Var;
    }

    public static k89 d(TLRPC.Reaction reaction) {
        k89 k89Var = new k89();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            k89Var.a = true;
            return k89Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            k89Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            k89Var.h = r3.hashCode();
            return k89Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            k89Var.g = j;
            k89Var.h = j;
        }
        return k89Var;
    }

    public static k89 e(TLRPC.TL_availableEffect tL_availableEffect) {
        k89 k89Var = new k89();
        k89Var.b = true;
        long j = tL_availableEffect.id;
        k89Var.c = j;
        k89Var.e = tL_availableEffect.effect_animation_id == 0;
        k89Var.g = tL_availableEffect.effect_sticker_id;
        k89Var.h = j;
        k89Var.d = tL_availableEffect.premium_required;
        k89Var.f = tL_availableEffect.emoticon;
        return k89Var;
    }

    public final k89 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = a77.V(wl.e(wec.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k89.class == obj.getClass()) {
            k89 k89Var = (k89) obj;
            if (this.g == k89Var.g && Objects.equals(this.f, k89Var.f)) {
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
        if (j != 0 && (e = wl.e(wec.t0, j)) != null) {
            return a77.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return b00.k(sb, this.f, "}");
    }
}
