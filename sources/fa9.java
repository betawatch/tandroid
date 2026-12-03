// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fa9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static fa9 b(String str) {
        if (str == null) {
            str = "";
        }
        fa9 fa9Var = new fa9();
        if (!str.startsWith("animated_")) {
            fa9Var.f = str;
            fa9Var.h = str.hashCode();
            return fa9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            fa9Var.g = parseLong;
            fa9Var.h = parseLong;
            return fa9Var;
        } catch (Exception unused) {
            fa9Var.f = str;
            fa9Var.h = str.hashCode();
            return fa9Var;
        }
    }

    public static fa9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        fa9 fa9Var = new fa9();
        fa9Var.f = tL_availableReaction.reaction;
        fa9Var.h = r3.hashCode();
        return fa9Var;
    }

    public static fa9 d(TLRPC.Reaction reaction) {
        fa9 fa9Var = new fa9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            fa9Var.a = true;
            return fa9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            fa9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            fa9Var.h = r3.hashCode();
            return fa9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            fa9Var.g = j;
            fa9Var.h = j;
        }
        return fa9Var;
    }

    public static fa9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        fa9 fa9Var = new fa9();
        fa9Var.b = true;
        long j = tL_availableEffect.id;
        fa9Var.c = j;
        fa9Var.e = tL_availableEffect.effect_animation_id == 0;
        fa9Var.g = tL_availableEffect.effect_sticker_id;
        fa9Var.h = j;
        fa9Var.d = tL_availableEffect.premium_required;
        fa9Var.f = tL_availableEffect.emoticon;
        return fa9Var;
    }

    public final fa9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = t87.V(dm.e(ygc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fa9.class == obj.getClass()) {
            fa9 fa9Var = (fa9) obj;
            if (this.g == fa9Var.g && Objects.equals(this.f, fa9Var.f)) {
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
        if (j != 0 && (e = dm.e(ygc.t0, j)) != null) {
            return t87.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return z00.k(sb, this.f, "}");
    }
}
