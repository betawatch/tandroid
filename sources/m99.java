// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m99 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static m99 b(String str) {
        if (str == null) {
            str = "";
        }
        m99 m99Var = new m99();
        if (!str.startsWith("animated_")) {
            m99Var.f = str;
            m99Var.h = str.hashCode();
            return m99Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            m99Var.g = parseLong;
            m99Var.h = parseLong;
            return m99Var;
        } catch (Exception unused) {
            m99Var.f = str;
            m99Var.h = str.hashCode();
            return m99Var;
        }
    }

    public static m99 c(TLRPC.TL_availableReaction tL_availableReaction) {
        m99 m99Var = new m99();
        m99Var.f = tL_availableReaction.reaction;
        m99Var.h = r3.hashCode();
        return m99Var;
    }

    public static m99 d(TLRPC.Reaction reaction) {
        m99 m99Var = new m99();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            m99Var.a = true;
            return m99Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            m99Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            m99Var.h = r3.hashCode();
            return m99Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            m99Var.g = j;
            m99Var.h = j;
        }
        return m99Var;
    }

    public static m99 e(TLRPC.TL_availableEffect tL_availableEffect) {
        m99 m99Var = new m99();
        m99Var.b = true;
        long j = tL_availableEffect.id;
        m99Var.c = j;
        m99Var.e = tL_availableEffect.effect_animation_id == 0;
        m99Var.g = tL_availableEffect.effect_sticker_id;
        m99Var.h = j;
        m99Var.d = tL_availableEffect.premium_required;
        m99Var.f = tL_availableEffect.emoticon;
        return m99Var;
    }

    public final m99 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = a87.V(vl.e(bgc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m99.class == obj.getClass()) {
            m99 m99Var = (m99) obj;
            if (this.g == m99Var.g && Objects.equals(this.f, m99Var.f)) {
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
        if (j != 0 && (e = vl.e(bgc.t0, j)) != null) {
            return a87.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return m00.k(sb, this.f, "}");
    }
}
