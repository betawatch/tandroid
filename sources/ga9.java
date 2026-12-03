// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ga9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static ga9 b(String str) {
        if (str == null) {
            str = "";
        }
        ga9 ga9Var = new ga9();
        if (!str.startsWith("animated_")) {
            ga9Var.f = str;
            ga9Var.h = str.hashCode();
            return ga9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            ga9Var.g = parseLong;
            ga9Var.h = parseLong;
            return ga9Var;
        } catch (Exception unused) {
            ga9Var.f = str;
            ga9Var.h = str.hashCode();
            return ga9Var;
        }
    }

    public static ga9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        ga9 ga9Var = new ga9();
        ga9Var.f = tL_availableReaction.reaction;
        ga9Var.h = r3.hashCode();
        return ga9Var;
    }

    public static ga9 d(TLRPC.Reaction reaction) {
        ga9 ga9Var = new ga9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            ga9Var.a = true;
            return ga9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            ga9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            ga9Var.h = r3.hashCode();
            return ga9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            ga9Var.g = j;
            ga9Var.h = j;
        }
        return ga9Var;
    }

    public static ga9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        ga9 ga9Var = new ga9();
        ga9Var.b = true;
        long j = tL_availableEffect.id;
        ga9Var.c = j;
        ga9Var.e = tL_availableEffect.effect_animation_id == 0;
        ga9Var.g = tL_availableEffect.effect_sticker_id;
        ga9Var.h = j;
        ga9Var.d = tL_availableEffect.premium_required;
        ga9Var.f = tL_availableEffect.emoticon;
        return ga9Var;
    }

    public final ga9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = u87.V(em.e(ygc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ga9.class == obj.getClass()) {
            ga9 ga9Var = (ga9) obj;
            if (this.g == ga9Var.g && Objects.equals(this.f, ga9Var.f)) {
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
        if (j != 0 && (e = em.e(ygc.t0, j)) != null) {
            return u87.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return a10.k(sb, this.f, "}");
    }
}
