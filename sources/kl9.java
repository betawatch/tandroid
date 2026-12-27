// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kl9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static kl9 b(String str) {
        if (str == null) {
            str = "";
        }
        kl9 kl9Var = new kl9();
        if (!str.startsWith("animated_")) {
            kl9Var.f = str;
            kl9Var.h = str.hashCode();
            return kl9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            kl9Var.g = parseLong;
            kl9Var.h = parseLong;
            return kl9Var;
        } catch (Exception unused) {
            kl9Var.f = str;
            kl9Var.h = str.hashCode();
            return kl9Var;
        }
    }

    public static kl9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        kl9 kl9Var = new kl9();
        kl9Var.f = tL_availableReaction.reaction;
        kl9Var.h = r3.hashCode();
        return kl9Var;
    }

    public static kl9 d(TLRPC.Reaction reaction) {
        kl9 kl9Var = new kl9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            kl9Var.a = true;
            return kl9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            kl9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            kl9Var.h = r3.hashCode();
            return kl9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            kl9Var.g = j;
            kl9Var.h = j;
        }
        return kl9Var;
    }

    public static kl9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        kl9 kl9Var = new kl9();
        kl9Var.b = true;
        long j = tL_availableEffect.id;
        kl9Var.c = j;
        kl9Var.e = tL_availableEffect.effect_animation_id == 0;
        kl9Var.g = tL_availableEffect.effect_sticker_id;
        kl9Var.h = j;
        kl9Var.d = tL_availableEffect.premium_required;
        kl9Var.f = tL_availableEffect.emoticon;
        return kl9Var;
    }

    public final kl9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = hh7.W(pn.e(aee.w0, j), null, null)) == null) ? this : b(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kl9.class == obj.getClass()) {
            kl9 kl9Var = (kl9) obj;
            if (this.g == kl9Var.g && Objects.equals(this.f, kl9Var.f)) {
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
        if (j != 0 && (e = pn.e(aee.w0, j)) != null) {
            return hh7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return w50.k(sb, this.f, "}");
    }
}
