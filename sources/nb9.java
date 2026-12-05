// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nb9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static nb9 b(String str) {
        if (str == null) {
            str = "";
        }
        nb9 nb9Var = new nb9();
        if (!str.startsWith("animated_")) {
            nb9Var.f = str;
            nb9Var.h = str.hashCode();
            return nb9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            nb9Var.g = parseLong;
            nb9Var.h = parseLong;
            return nb9Var;
        } catch (Exception unused) {
            nb9Var.f = str;
            nb9Var.h = str.hashCode();
            return nb9Var;
        }
    }

    public static nb9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        nb9 nb9Var = new nb9();
        nb9Var.f = tL_availableReaction.reaction;
        nb9Var.h = r3.hashCode();
        return nb9Var;
    }

    public static nb9 d(TLRPC.Reaction reaction) {
        nb9 nb9Var = new nb9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            nb9Var.a = true;
            return nb9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            nb9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            nb9Var.h = r3.hashCode();
            return nb9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            nb9Var.g = j;
            nb9Var.h = j;
        }
        return nb9Var;
    }

    public static nb9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        nb9 nb9Var = new nb9();
        nb9Var.b = true;
        long j = tL_availableEffect.id;
        nb9Var.c = j;
        nb9Var.e = tL_availableEffect.effect_animation_id == 0;
        nb9Var.g = tL_availableEffect.effect_sticker_id;
        nb9Var.h = j;
        nb9Var.d = tL_availableEffect.premium_required;
        nb9Var.f = tL_availableEffect.emoticon;
        return nb9Var;
    }

    public final nb9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = e97.V(em.e(nic.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nb9.class == obj.getClass()) {
            nb9 nb9Var = (nb9) obj;
            if (this.g == nb9Var.g && Objects.equals(this.f, nb9Var.f)) {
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
        if (j != 0 && (e = em.e(nic.t0, j)) != null) {
            return e97.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return a10.k(sb, this.f, "}");
    }
}
