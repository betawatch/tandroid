// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gd2 {
    public final bd2 a;
    public id0 b;
    public qnb c;
    public int d;
    public Drawable e;

    public gd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        bd2 bd2Var = this.a;
        boolean I4 = bd2Var.Q5.I4();
        s67 s67Var = bd2Var.Q5;
        if (s67Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = s67Var.O3() ? brb.O4 : brb.P4;
            if (this.e == null) {
                this.e = bd2Var.getContext().getResources().getDrawable(bd2Var.Q5.I4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = brb.v0(bd2Var.Q5.O3() ? brb.Mb : brb.ud, bd2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (s67Var.O3()) {
            drawable = brb.O4;
            if (bd2Var.Q5.I4()) {
                bd2Var.A2();
                drawable2 = bd2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = bd2Var.b2(bd2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = bd2Var.Q5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? brb.P4 : brb.Q4;
            drawable2 = bd2Var.A2() ? brb.H4[I4 ? 1 : 0] : brb.G4[I4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (bd2Var.Q5.O3()) {
            brb.O2.setColor(brb.v0(brb.Wc, bd2Var.dc));
            brb.S2.setColor(brb.v0(bd2Var.A2() ? brb.ec : brb.jc, bd2Var.dc));
        } else {
            brb.O2.setColor(brb.v0(brb.Vc, bd2Var.dc));
            brb.S2.setColor(brb.v0(bd2Var.A2() ? brb.fe : brb.ee, bd2Var.dc));
        }
        bd2Var.T9 = true;
        int L = bd2Var.Q5.O3() ? hm.L(16.0f) + (bd2Var.d7 - bd2Var.b7) : bd2Var.b3() ? hm.L(74.0f) : hm.L(25.0f);
        bd2Var.S3 = L;
        if (nd6.a0) {
            L = mk9.w(12.0f, drawable5.getIntrinsicWidth(), L);
        }
        int i = L;
        if (bd2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, hm.L(12.0f) + bd2Var.hb);
            bd2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (bd2Var.e3 != null) {
            canvas.save();
            canvas.translate(hm.L(nd6.a0 ? -19.0f : 19.0f) + i, hm.L(37.0f) + bd2Var.hb);
            bd2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(hm.L(6.0f) + hm.L(nd6.a0 ? -19.0f : 19.0f) + i + bd2Var.f3, hm.L(36.0f) + bd2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + hm.L(5.0f), hm.L(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, brb.S2.getColor(), canvas);
            canvas.restore();
        }
        jg0.s((i + ((!nd6.a0 || (staticLayout = bd2Var.e3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - hm.L(1.0f), hm.L(37.0f) + bd2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = bd2Var.J2[0];
        if (drawable6 != null && bd2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = bd2Var.G;
        boolean z2 = bd2Var.F;
        if (z) {
            if (z2) {
                bd2Var.T3 = hm.L(18.0f);
            } else {
                bd2Var.T3 = hm.L(19.0f);
            }
        } else if (z2) {
            bd2Var.T3 = hm.L(17.0f);
        } else {
            bd2Var.T3 = hm.L(18.5f);
        }
        jg0.s(hm.L(!I4 ? 1 : 0) + bd2Var.S3 + (nd6.a0 ? 0 : bd2Var.b7 - hm.L(70.0f)), bd2Var.T3, drawable5);
        drawable5.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(s67 s67Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        qnb qnbVar;
        float f3;
        bd2 bd2Var = this.a;
        int i2 = bd2Var.a6;
        m79 m79Var = bd2Var.O;
        bd2Var.B0(0);
        bd2Var.v9 = false;
        bd2Var.F9 = false;
        bd2Var.O1 = false;
        int i3 = 52;
        if (hm.O1()) {
            int P0 = hm.P0();
            if (bd2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(P0 - hm.L(i3 + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        } else {
            int parentWidth = bd2Var.getParentWidth();
            if (bd2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - hm.L(i3 + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        }
        bd2Var.V6 = min - hm.L(31.0f);
        int maxNameWidth = bd2Var.getMaxNameWidth() - hm.L(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = hm.L(10.0f);
        }
        String format = nd6.D0().o0().format(s67Var.k.date * 1000);
        TLRPC.MessageAction messageAction = s67Var.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
            TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall = (TLRPC.TL_messageActionPhoneCall) messageAction;
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
            z4 = phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed;
            z3 = phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy;
            f = 31.0f;
            z2 = tL_messageActionPhoneCall.video;
            i = tL_messageActionPhoneCall.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                z4 = tL_messageActionConferenceCall.missed;
                z3 = !tL_messageActionConferenceCall.active;
                boolean z5 = tL_messageActionConferenceCall.video;
                f2 = 50.0f;
                int i4 = tL_messageActionConferenceCall.duration;
                arrayList = tL_messageActionConferenceCall.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? s67Var.O3() ? nd6.M0(2131751759, null) : z4 ? nd6.M0(2131751763, null) : nd6.M0(2131751764, null) : s67Var.O3() ? z4 ? z2 ? nd6.M0(2131752557, null) : nd6.M0(2131752564, null) : z2 ? nd6.M0(2131752558, null) : nd6.M0(2131752565, null) : z4 ? z2 ? nd6.M0(2131752559, null) : nd6.M0(2131752566, null) : z3 ? z2 ? nd6.M0(2131752560, null) : nd6.M0(2131752567, null) : z2 ? nd6.M0(2131752562, null) : nd6.M0(2131752569, null);
                if (i > 0) {
                    format = format + ", " + nd6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, brb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = brb.O2;
                int L = hm.L(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                bd2Var.o2 = new StaticLayout(ellipsize, textPaint, L, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, brb.S2, maxNameWidth - hm.L(19.0f), truncateAt), brb.S2, hm.L(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                bd2Var.e3 = staticLayout;
                bd2Var.f3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    qnbVar = null;
                } else {
                    if (this.b == null) {
                        id0 id0Var = new id0(bd2Var, false);
                        this.b = id0Var;
                        id0Var.s = hm.L(14.0f);
                        this.b.h(hm.L(18.0f));
                        this.b.p = hm.L(f2);
                        this.b.o = hm.L(16.0f);
                        if (bd2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(s67.B0(bd2Var.Q5.k)));
                    if (bd2Var.Q5.O3()) {
                        hashSet.add(Long.valueOf(aec.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(fh3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ye7.t1(i2).c2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    qnb qnbVar2 = new qnb(nd6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = qnbVar2;
                    qnbVar = qnbVar2;
                }
                f3 = bd2Var.f3 + (qnbVar != null ? 0.0f : qnbVar.c);
                if (f3 > maxNameWidth - hm.L(49.0f)) {
                    int L2 = bd2Var.b7 + ((int) (f3 - (maxNameWidth - hm.L(49.0f))));
                    bd2Var.b7 = L2;
                    bd2Var.V6 = L2 - hm.L(f);
                }
                bd2Var.setMessageObjectInternal(s67Var);
                int L3 = hm.L(65.0f);
                int i7 = bd2Var.hb;
                bd2Var.v0 = L3 + i7;
                if (bd2Var.J) {
                    bd2Var.hb = i7 - hm.L(1.0f);
                }
                m79Var.getClass();
                if (m79Var.p) {
                    m79Var.o(bd2Var.b7 - hm.L(32.0f), 3);
                    m79Var.n = m79Var.m;
                    if ((bd2Var.b7 - hm.L(32.0f)) - m79Var.r < f3) {
                        m79Var.n = hm.L(12.0f) + m79Var.n;
                        m79Var.k += -hm.L(12.0f);
                    }
                    bd2Var.v0 = hm.L(6.0f) + m79Var.n + bd2Var.v0;
                    return;
                }
                return;
            }
            f2 = 50.0f;
            z2 = false;
            i = 0;
            z3 = false;
            z4 = false;
        }
        arrayList = null;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, brb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = brb.O2;
        int L4 = hm.L(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        bd2Var.o2 = new StaticLayout(ellipsize2, textPaint2, L4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, brb.S2, maxNameWidth - hm.L(19.0f), truncateAt2), brb.S2, hm.L(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        bd2Var.e3 = staticLayout2;
        bd2Var.f3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        qnbVar = null;
        f3 = bd2Var.f3 + (qnbVar != null ? 0.0f : qnbVar.c);
        if (f3 > maxNameWidth - hm.L(49.0f)) {
        }
        bd2Var.setMessageObjectInternal(s67Var);
        int L32 = hm.L(65.0f);
        int i72 = bd2Var.hb;
        bd2Var.v0 = L32 + i72;
        if (bd2Var.J) {
        }
        m79Var.getClass();
        if (m79Var.p) {
        }
    }
}
