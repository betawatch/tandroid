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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ig2 {
    public final dg2 a;
    public cf0 b;
    public t3c c;
    public int d;
    public Drawable e;

    public ig2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        dg2 dg2Var = this.a;
        boolean V4 = dg2Var.W5.V4();
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = qh7Var.a4() ? d7c.I4 : d7c.J4;
            if (this.e == null) {
                this.e = dg2Var.getContext().getResources().getDrawable(dg2Var.W5.V4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = d7c.u0(dg2Var.W5.a4() ? d7c.Gb : d7c.od, dg2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (qh7Var.a4()) {
            drawable = d7c.I4;
            if (dg2Var.W5.V4()) {
                dg2Var.J2();
                drawable2 = dg2Var.f2("drawableMsgOutCallVideo");
            } else {
                drawable2 = dg2Var.f2(dg2Var.J2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = dg2Var.W5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? d7c.J4 : d7c.K4;
            drawable2 = dg2Var.J2() ? d7c.B4[V4 ? 1 : 0] : d7c.A4[V4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (dg2Var.W5.a4()) {
            d7c.I2.setColor(d7c.u0(d7c.Qc, dg2Var.pc));
            d7c.M2.setColor(d7c.u0(dg2Var.J2() ? d7c.Yb : d7c.dc, dg2Var.pc));
        } else {
            d7c.I2.setColor(d7c.u0(d7c.Pc, dg2Var.pc));
            d7c.M2.setColor(d7c.u0(dg2Var.J2() ? d7c.Zd : d7c.Yd, dg2Var.pc));
        }
        dg2Var.ba = true;
        int M = dg2Var.W5.a4() ? cn.M(16.0f) + (dg2Var.l7 - dg2Var.j7) : dg2Var.n3() ? cn.M(74.0f) : cn.M(25.0f);
        dg2Var.Y3 = M;
        if (uo6.a0) {
            M = hd9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (dg2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, cn.M(12.0f) + dg2Var.tb);
            dg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (dg2Var.k3 != null) {
            canvas.save();
            canvas.translate(cn.M(uo6.a0 ? -19.0f : 19.0f) + i, cn.M(37.0f) + dg2Var.tb);
            dg2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(cn.M(6.0f) + cn.M(uo6.a0 ? -19.0f : 19.0f) + i + dg2Var.l3, cn.M(36.0f) + dg2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cn.M(5.0f), cn.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, d7c.M2.getColor(), canvas);
            canvas.restore();
        }
        di0.o((i + ((!uo6.a0 || (staticLayout = dg2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - cn.M(1.0f), cn.M(37.0f) + dg2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = dg2Var.M2[0];
        if (drawable6 != null && dg2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = dg2Var.I;
        boolean z2 = dg2Var.H;
        if (z) {
            if (z2) {
                dg2Var.Z3 = cn.M(18.0f);
            } else {
                dg2Var.Z3 = cn.M(19.0f);
            }
        } else if (z2) {
            dg2Var.Z3 = cn.M(17.0f);
        } else {
            dg2Var.Z3 = cn.M(18.5f);
        }
        di0.o(cn.M(!V4 ? 1 : 0) + dg2Var.Y3 + (uo6.a0 ? 0 : dg2Var.j7 - cn.M(70.0f)), dg2Var.Z3, drawable5);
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
    public final void b(qh7 qh7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        t3c t3cVar;
        float f3;
        dg2 dg2Var = this.a;
        int i2 = dg2Var.g6;
        ql9 ql9Var = dg2Var.R;
        dg2Var.B0(0);
        dg2Var.D9 = false;
        dg2Var.N9 = false;
        dg2Var.R1 = false;
        int i3 = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (dg2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - cn.M(i3 + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        } else {
            int parentWidth = dg2Var.getParentWidth();
            if (dg2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - cn.M(i3 + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        }
        dg2Var.d7 = min - cn.M(31.0f);
        int maxNameWidth = dg2Var.getMaxNameWidth() - cn.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = cn.M(10.0f);
        }
        String format = uo6.D0().o0().format(qh7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = qh7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? qh7Var.a4() ? uo6.M0(2131751749, null) : z4 ? uo6.M0(2131751753, null) : uo6.M0(2131751754, null) : qh7Var.a4() ? z4 ? z2 ? uo6.M0(2131752551, null) : uo6.M0(2131752558, null) : z2 ? uo6.M0(2131752552, null) : uo6.M0(2131752559, null) : z4 ? z2 ? uo6.M0(2131752553, null) : uo6.M0(2131752560, null) : z3 ? z2 ? uo6.M0(2131752554, null) : uo6.M0(2131752561, null) : z2 ? uo6.M0(2131752556, null) : uo6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + uo6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, d7c.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = d7c.I2;
                int M = cn.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                dg2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, d7c.M2, maxNameWidth - cn.M(19.0f), truncateAt), d7c.M2, cn.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                dg2Var.k3 = staticLayout;
                dg2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    t3cVar = null;
                } else {
                    if (this.b == null) {
                        cf0 cf0Var = new cf0(dg2Var, false);
                        this.b = cf0Var;
                        cf0Var.s = cn.M(14.0f);
                        this.b.h(cn.M(18.0f));
                        this.b.p = cn.M(f2);
                        this.b.o = cn.M(16.0f);
                        if (dg2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(qh7.E0(dg2Var.W5.k)));
                    if (dg2Var.W5.a4()) {
                        hashSet.add(Long.valueOf(yuc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(im3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, cq7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    t3c t3cVar2 = new t3c(uo6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = t3cVar2;
                    t3cVar = t3cVar2;
                }
                f3 = dg2Var.l3 + (t3cVar != null ? 0.0f : t3cVar.c);
                if (f3 > maxNameWidth - cn.M(49.0f)) {
                    int M2 = dg2Var.j7 + ((int) (f3 - (maxNameWidth - cn.M(49.0f))));
                    dg2Var.j7 = M2;
                    dg2Var.d7 = M2 - cn.M(f);
                }
                dg2Var.setMessageObjectInternal(qh7Var);
                int M3 = cn.M(65.0f);
                int i7 = dg2Var.tb;
                dg2Var.y0 = M3 + i7;
                if (dg2Var.L) {
                    dg2Var.tb = i7 - cn.M(1.0f);
                }
                ql9Var.getClass();
                if (ql9Var.p) {
                    ql9Var.o(dg2Var.j7 - cn.M(32.0f), 3);
                    ql9Var.n = ql9Var.m;
                    if ((dg2Var.j7 - cn.M(32.0f)) - ql9Var.r < f3) {
                        ql9Var.n = cn.M(12.0f) + ql9Var.n;
                        ql9Var.k += -cn.M(12.0f);
                    }
                    dg2Var.y0 = cn.M(6.0f) + ql9Var.n + dg2Var.y0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, d7c.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = d7c.I2;
        int M4 = cn.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        dg2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, d7c.M2, maxNameWidth - cn.M(19.0f), truncateAt2), d7c.M2, cn.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        dg2Var.k3 = staticLayout2;
        dg2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        t3cVar = null;
        f3 = dg2Var.l3 + (t3cVar != null ? 0.0f : t3cVar.c);
        if (f3 > maxNameWidth - cn.M(49.0f)) {
        }
        dg2Var.setMessageObjectInternal(qh7Var);
        int M32 = cn.M(65.0f);
        int i72 = dg2Var.tb;
        dg2Var.y0 = M32 + i72;
        if (dg2Var.L) {
        }
        ql9Var.getClass();
        if (ql9Var.p) {
        }
    }
}
