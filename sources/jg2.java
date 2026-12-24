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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jg2 {
    public final eg2 a;
    public cf0 b;
    public z4c c;
    public int d;
    public Drawable e;

    public jg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        eg2 eg2Var = this.a;
        boolean V4 = eg2Var.W5.V4();
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = fi7Var.a4() ? l8c.I4 : l8c.J4;
            if (this.e == null) {
                this.e = eg2Var.getContext().getResources().getDrawable(eg2Var.W5.V4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = l8c.u0(eg2Var.W5.a4() ? l8c.Gb : l8c.od, eg2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (fi7Var.a4()) {
            drawable = l8c.I4;
            if (eg2Var.W5.V4()) {
                eg2Var.J2();
                drawable2 = eg2Var.f2("drawableMsgOutCallVideo");
            } else {
                drawable2 = eg2Var.f2(eg2Var.J2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = eg2Var.W5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? l8c.J4 : l8c.K4;
            drawable2 = eg2Var.J2() ? l8c.B4[V4 ? 1 : 0] : l8c.A4[V4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (eg2Var.W5.a4()) {
            l8c.I2.setColor(l8c.u0(l8c.Qc, eg2Var.pc));
            l8c.M2.setColor(l8c.u0(eg2Var.J2() ? l8c.Yb : l8c.dc, eg2Var.pc));
        } else {
            l8c.I2.setColor(l8c.u0(l8c.Pc, eg2Var.pc));
            l8c.M2.setColor(l8c.u0(eg2Var.J2() ? l8c.Zd : l8c.Yd, eg2Var.pc));
        }
        eg2Var.ba = true;
        int M = eg2Var.W5.a4() ? cn.M(16.0f) + (eg2Var.l7 - eg2Var.j7) : eg2Var.n3() ? cn.M(74.0f) : cn.M(25.0f);
        eg2Var.Y3 = M;
        if (xo6.a0) {
            M = dg9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (eg2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, cn.M(12.0f) + eg2Var.tb);
            eg2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (eg2Var.k3 != null) {
            canvas.save();
            canvas.translate(cn.M(xo6.a0 ? -19.0f : 19.0f) + i, cn.M(37.0f) + eg2Var.tb);
            eg2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(cn.M(6.0f) + cn.M(xo6.a0 ? -19.0f : 19.0f) + i + eg2Var.l3, cn.M(36.0f) + eg2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cn.M(5.0f), cn.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, l8c.M2.getColor(), canvas);
            canvas.restore();
        }
        di0.o((i + ((!xo6.a0 || (staticLayout = eg2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - cn.M(1.0f), cn.M(37.0f) + eg2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = eg2Var.M2[0];
        if (drawable6 != null && eg2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = eg2Var.I;
        boolean z2 = eg2Var.H;
        if (z) {
            if (z2) {
                eg2Var.Z3 = cn.M(18.0f);
            } else {
                eg2Var.Z3 = cn.M(19.0f);
            }
        } else if (z2) {
            eg2Var.Z3 = cn.M(17.0f);
        } else {
            eg2Var.Z3 = cn.M(18.5f);
        }
        di0.o(cn.M(!V4 ? 1 : 0) + eg2Var.Y3 + (xo6.a0 ? 0 : eg2Var.j7 - cn.M(70.0f)), eg2Var.Z3, drawable5);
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
    public final void b(fi7 fi7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        z4c z4cVar;
        float f3;
        eg2 eg2Var = this.a;
        int i2 = eg2Var.g6;
        qm9 qm9Var = eg2Var.R;
        eg2Var.B0(0);
        eg2Var.D9 = false;
        eg2Var.N9 = false;
        eg2Var.R1 = false;
        int i3 = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (eg2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - cn.M(i3 + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        } else {
            int parentWidth = eg2Var.getParentWidth();
            if (eg2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - cn.M(i3 + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        }
        eg2Var.d7 = min - cn.M(31.0f);
        int maxNameWidth = eg2Var.getMaxNameWidth() - cn.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = cn.M(10.0f);
        }
        String format = xo6.D0().o0().format(fi7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = fi7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? fi7Var.a4() ? xo6.M0(2131751749, null) : z4 ? xo6.M0(2131751753, null) : xo6.M0(2131751754, null) : fi7Var.a4() ? z4 ? z2 ? xo6.M0(2131752551, null) : xo6.M0(2131752558, null) : z2 ? xo6.M0(2131752552, null) : xo6.M0(2131752559, null) : z4 ? z2 ? xo6.M0(2131752553, null) : xo6.M0(2131752560, null) : z3 ? z2 ? xo6.M0(2131752554, null) : xo6.M0(2131752561, null) : z2 ? xo6.M0(2131752556, null) : xo6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + xo6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, l8c.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = l8c.I2;
                int M = cn.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                eg2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, l8c.M2, maxNameWidth - cn.M(19.0f), truncateAt), l8c.M2, cn.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                eg2Var.k3 = staticLayout;
                eg2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    z4cVar = null;
                } else {
                    if (this.b == null) {
                        cf0 cf0Var = new cf0(eg2Var, false);
                        this.b = cf0Var;
                        cf0Var.s = cn.M(14.0f);
                        this.b.h(cn.M(18.0f));
                        this.b.p = cn.M(f2);
                        this.b.o = cn.M(16.0f);
                        if (eg2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(fi7.E0(eg2Var.W5.k)));
                    if (eg2Var.W5.a4()) {
                        hashSet.add(Long.valueOf(hwc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(km3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, pq7.v1(i2).e2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    z4c z4cVar2 = new z4c(xo6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = z4cVar2;
                    z4cVar = z4cVar2;
                }
                f3 = eg2Var.l3 + (z4cVar != null ? 0.0f : z4cVar.c);
                if (f3 > maxNameWidth - cn.M(49.0f)) {
                    int M2 = eg2Var.j7 + ((int) (f3 - (maxNameWidth - cn.M(49.0f))));
                    eg2Var.j7 = M2;
                    eg2Var.d7 = M2 - cn.M(f);
                }
                eg2Var.setMessageObjectInternal(fi7Var);
                int M3 = cn.M(65.0f);
                int i7 = eg2Var.tb;
                eg2Var.y0 = M3 + i7;
                if (eg2Var.L) {
                    eg2Var.tb = i7 - cn.M(1.0f);
                }
                qm9Var.getClass();
                if (qm9Var.p) {
                    qm9Var.o(eg2Var.j7 - cn.M(32.0f), 3);
                    qm9Var.n = qm9Var.m;
                    if ((eg2Var.j7 - cn.M(32.0f)) - qm9Var.r < f3) {
                        qm9Var.n = cn.M(12.0f) + qm9Var.n;
                        qm9Var.k += -cn.M(12.0f);
                    }
                    eg2Var.y0 = cn.M(6.0f) + qm9Var.n + eg2Var.y0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, l8c.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = l8c.I2;
        int M4 = cn.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        eg2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, l8c.M2, maxNameWidth - cn.M(19.0f), truncateAt2), l8c.M2, cn.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        eg2Var.k3 = staticLayout2;
        eg2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        z4cVar = null;
        f3 = eg2Var.l3 + (z4cVar != null ? 0.0f : z4cVar.c);
        if (f3 > maxNameWidth - cn.M(49.0f)) {
        }
        eg2Var.setMessageObjectInternal(fi7Var);
        int M32 = cn.M(65.0f);
        int i72 = eg2Var.tb;
        eg2Var.y0 = M32 + i72;
        if (eg2Var.L) {
        }
        qm9Var.getClass();
        if (qm9Var.p) {
        }
    }
}
