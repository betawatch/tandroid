// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ea9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static ea9 b(String str) {
        if (str == null) {
            str = "";
        }
        ea9 ea9Var = new ea9();
        if (!str.startsWith("animated_")) {
            ea9Var.f = str;
            ea9Var.h = str.hashCode();
            return ea9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            ea9Var.g = parseLong;
            ea9Var.h = parseLong;
            return ea9Var;
        } catch (Exception unused) {
            ea9Var.f = str;
            ea9Var.h = str.hashCode();
            return ea9Var;
        }
    }

    public static ea9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        ea9 ea9Var = new ea9();
        ea9Var.f = tL_availableReaction.reaction;
        ea9Var.h = r3.hashCode();
        return ea9Var;
    }

    public static ea9 d(TLRPC.Reaction reaction) {
        ea9 ea9Var = new ea9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            ea9Var.a = true;
            return ea9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            ea9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            ea9Var.h = r3.hashCode();
            return ea9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            ea9Var.g = j;
            ea9Var.h = j;
        }
        return ea9Var;
    }

    public static ea9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        ea9 ea9Var = new ea9();
        ea9Var.b = true;
        long j = tL_availableEffect.id;
        ea9Var.c = j;
        ea9Var.e = tL_availableEffect.effect_animation_id == 0;
        ea9Var.g = tL_availableEffect.effect_sticker_id;
        ea9Var.h = j;
        ea9Var.d = tL_availableEffect.premium_required;
        ea9Var.f = tL_availableEffect.emoticon;
        return ea9Var;
    }

    public final ea9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = s87.V(dm.e(xgc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ea9.class == obj.getClass()) {
            ea9 ea9Var = (ea9) obj;
            if (this.g == ea9Var.g && Objects.equals(this.f, ea9Var.f)) {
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
        if (j != 0 && (e = dm.e(xgc.t0, j)) != null) {
            return s87.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return z00.k(sb, this.f, "}");
    }
}
