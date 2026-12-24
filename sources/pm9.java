// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pm9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static pm9 b(String str) {
        if (str == null) {
            str = "";
        }
        pm9 pm9Var = new pm9();
        if (!str.startsWith("animated_")) {
            pm9Var.f = str;
            pm9Var.h = str.hashCode();
            return pm9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            pm9Var.g = parseLong;
            pm9Var.h = parseLong;
            return pm9Var;
        } catch (Exception unused) {
            pm9Var.f = str;
            pm9Var.h = str.hashCode();
            return pm9Var;
        }
    }

    public static pm9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        pm9 pm9Var = new pm9();
        pm9Var.f = tL_availableReaction.reaction;
        pm9Var.h = r3.hashCode();
        return pm9Var;
    }

    public static pm9 d(TLRPC.Reaction reaction) {
        pm9 pm9Var = new pm9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            pm9Var.a = true;
            return pm9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            pm9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            pm9Var.h = r3.hashCode();
            return pm9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            pm9Var.g = j;
            pm9Var.h = j;
        }
        return pm9Var;
    }

    public static pm9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        pm9 pm9Var = new pm9();
        pm9Var.b = true;
        long j = tL_availableEffect.id;
        pm9Var.c = j;
        pm9Var.e = tL_availableEffect.effect_animation_id == 0;
        pm9Var.g = tL_availableEffect.effect_sticker_id;
        pm9Var.h = j;
        pm9Var.d = tL_availableEffect.premium_required;
        pm9Var.f = tL_availableEffect.emoticon;
        return pm9Var;
    }

    public final pm9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = fi7.W(rn.e(hwc.w0, j), null, null)) == null) ? this : b(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pm9.class == obj.getClass()) {
            pm9 pm9Var = (pm9) obj;
            if (this.g == pm9Var.g && Objects.equals(this.f, pm9Var.f)) {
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
        if (j != 0 && (e = rn.e(hwc.w0, j)) != null) {
            return fi7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return y50.k(sb, this.f, "}");
    }
}
