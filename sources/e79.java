// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e79 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static e79 b(String str) {
        if (str == null) {
            str = "";
        }
        e79 e79Var = new e79();
        if (!str.startsWith("animated_")) {
            e79Var.f = str;
            e79Var.h = str.hashCode();
            return e79Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            e79Var.g = parseLong;
            e79Var.h = parseLong;
            return e79Var;
        } catch (Exception unused) {
            e79Var.f = str;
            e79Var.h = str.hashCode();
            return e79Var;
        }
    }

    public static e79 c(TLRPC.TL_availableReaction tL_availableReaction) {
        e79 e79Var = new e79();
        e79Var.f = tL_availableReaction.reaction;
        e79Var.h = r3.hashCode();
        return e79Var;
    }

    public static e79 d(TLRPC.Reaction reaction) {
        e79 e79Var = new e79();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            e79Var.a = true;
            return e79Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            e79Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            e79Var.h = r3.hashCode();
            return e79Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            e79Var.g = j;
            e79Var.h = j;
        }
        return e79Var;
    }

    public static e79 e(TLRPC.TL_availableEffect tL_availableEffect) {
        e79 e79Var = new e79();
        e79Var.b = true;
        long j = tL_availableEffect.id;
        e79Var.c = j;
        e79Var.e = tL_availableEffect.effect_animation_id == 0;
        e79Var.g = tL_availableEffect.effect_sticker_id;
        e79Var.h = j;
        e79Var.d = tL_availableEffect.premium_required;
        e79Var.f = tL_availableEffect.emoticon;
        return e79Var;
    }

    public final e79 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = y57.V(vl.e(pdc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e79.class == obj.getClass()) {
            e79 e79Var = (e79) obj;
            if (this.g == e79Var.g && Objects.equals(this.f, e79Var.f)) {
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
        if (j != 0 && (e = vl.e(pdc.t0, j)) != null) {
            return y57.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return b00.k(sb, this.f, "}");
    }
}
