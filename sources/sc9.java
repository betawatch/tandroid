// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sc9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static sc9 b(String str) {
        if (str == null) {
            str = "";
        }
        sc9 sc9Var = new sc9();
        if (!str.startsWith("animated_")) {
            sc9Var.f = str;
            sc9Var.h = str.hashCode();
            return sc9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            sc9Var.g = parseLong;
            sc9Var.h = parseLong;
            return sc9Var;
        } catch (Exception unused) {
            sc9Var.f = str;
            sc9Var.h = str.hashCode();
            return sc9Var;
        }
    }

    public static sc9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        sc9 sc9Var = new sc9();
        sc9Var.f = tL_availableReaction.reaction;
        sc9Var.h = r3.hashCode();
        return sc9Var;
    }

    public static sc9 d(TLRPC.Reaction reaction) {
        sc9 sc9Var = new sc9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            sc9Var.a = true;
            return sc9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            sc9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            sc9Var.h = r3.hashCode();
            return sc9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            sc9Var.g = j;
            sc9Var.h = j;
        }
        return sc9Var;
    }

    public static sc9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        sc9 sc9Var = new sc9();
        sc9Var.b = true;
        long j = tL_availableEffect.id;
        sc9Var.c = j;
        sc9Var.e = tL_availableEffect.effect_animation_id == 0;
        sc9Var.g = tL_availableEffect.effect_sticker_id;
        sc9Var.h = j;
        sc9Var.d = tL_availableEffect.premium_required;
        sc9Var.f = tL_availableEffect.emoticon;
        return sc9Var;
    }

    public final sc9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = ca7.V(pm.e(djc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sc9.class == obj.getClass()) {
            sc9 sc9Var = (sc9) obj;
            if (this.g == sc9Var.g && Objects.equals(this.f, sc9Var.f)) {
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
        if (j != 0 && (e = pm.e(djc.t0, j)) != null) {
            return ca7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return j10.k(sb, this.f, "}");
    }
}
