// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pl9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static pl9 b(String str) {
        if (str == null) {
            str = "";
        }
        pl9 pl9Var = new pl9();
        if (!str.startsWith("animated_")) {
            pl9Var.f = str;
            pl9Var.h = str.hashCode();
            return pl9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            pl9Var.g = parseLong;
            pl9Var.h = parseLong;
            return pl9Var;
        } catch (Exception unused) {
            pl9Var.f = str;
            pl9Var.h = str.hashCode();
            return pl9Var;
        }
    }

    public static pl9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        pl9 pl9Var = new pl9();
        pl9Var.f = tL_availableReaction.reaction;
        pl9Var.h = r3.hashCode();
        return pl9Var;
    }

    public static pl9 d(TLRPC.Reaction reaction) {
        pl9 pl9Var = new pl9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            pl9Var.a = true;
            return pl9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            pl9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            pl9Var.h = r3.hashCode();
            return pl9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            pl9Var.g = j;
            pl9Var.h = j;
        }
        return pl9Var;
    }

    public static pl9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        pl9 pl9Var = new pl9();
        pl9Var.b = true;
        long j = tL_availableEffect.id;
        pl9Var.c = j;
        pl9Var.e = tL_availableEffect.effect_animation_id == 0;
        pl9Var.g = tL_availableEffect.effect_sticker_id;
        pl9Var.h = j;
        pl9Var.d = tL_availableEffect.premium_required;
        pl9Var.f = tL_availableEffect.emoticon;
        return pl9Var;
    }

    public final pl9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = qh7.W(rn.e(yuc.w0, j), null, null)) == null) ? this : b(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pl9.class == obj.getClass()) {
            pl9 pl9Var = (pl9) obj;
            if (this.g == pl9Var.g && Objects.equals(this.f, pl9Var.f)) {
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
        if (j != 0 && (e = rn.e(yuc.w0, j)) != null) {
            return qh7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return y50.k(sb, this.f, "}");
    }
}
