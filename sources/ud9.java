// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ud9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static ud9 b(String str) {
        if (str == null) {
            str = "";
        }
        ud9 ud9Var = new ud9();
        if (!str.startsWith("animated_")) {
            ud9Var.f = str;
            ud9Var.h = str.hashCode();
            return ud9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            ud9Var.g = parseLong;
            ud9Var.h = parseLong;
            return ud9Var;
        } catch (Exception unused) {
            ud9Var.f = str;
            ud9Var.h = str.hashCode();
            return ud9Var;
        }
    }

    public static ud9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        ud9 ud9Var = new ud9();
        ud9Var.f = tL_availableReaction.reaction;
        ud9Var.h = r3.hashCode();
        return ud9Var;
    }

    public static ud9 d(TLRPC.Reaction reaction) {
        ud9 ud9Var = new ud9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            ud9Var.a = true;
            return ud9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            ud9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            ud9Var.h = r3.hashCode();
            return ud9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            ud9Var.g = j;
            ud9Var.h = j;
        }
        return ud9Var;
    }

    public static ud9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        ud9 ud9Var = new ud9();
        ud9Var.b = true;
        long j = tL_availableEffect.id;
        ud9Var.c = j;
        ud9Var.e = tL_availableEffect.effect_animation_id == 0;
        ud9Var.g = tL_availableEffect.effect_sticker_id;
        ud9Var.h = j;
        ud9Var.d = tL_availableEffect.premium_required;
        ud9Var.f = tL_availableEffect.emoticon;
        return ud9Var;
    }

    public final ud9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = xa7.V(qm.e(wkc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ud9.class == obj.getClass()) {
            ud9 ud9Var = (ud9) obj;
            if (this.g == ud9Var.g && Objects.equals(this.f, ud9Var.f)) {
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
        if (j != 0 && (e = qm.e(wkc.t0, j)) != null) {
            return xa7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return o40.l(sb, this.f, "}");
    }
}
