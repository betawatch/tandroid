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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jc2 {
    public final ec2 a;
    public ic0 b;
    public enb c;
    public int d;
    public Drawable e;

    public jc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        ec2 ec2Var = this.a;
        boolean I4 = ec2Var.Q5.I4();
        y57 y57Var = ec2Var.Q5;
        if (y57Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = y57Var.O3() ? pqb.O4 : pqb.P4;
            if (this.e == null) {
                this.e = ec2Var.getContext().getResources().getDrawable(ec2Var.Q5.I4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = pqb.v0(ec2Var.Q5.O3() ? pqb.Mb : pqb.ud, ec2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (y57Var.O3()) {
            drawable = pqb.O4;
            if (ec2Var.Q5.I4()) {
                ec2Var.A2();
                drawable2 = ec2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = ec2Var.b2(ec2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = ec2Var.Q5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? pqb.P4 : pqb.Q4;
            drawable2 = ec2Var.A2() ? pqb.H4[I4 ? 1 : 0] : pqb.G4[I4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (ec2Var.Q5.O3()) {
            pqb.O2.setColor(pqb.v0(pqb.Wc, ec2Var.dc));
            pqb.S2.setColor(pqb.v0(ec2Var.A2() ? pqb.ec : pqb.jc, ec2Var.dc));
        } else {
            pqb.O2.setColor(pqb.v0(pqb.Vc, ec2Var.dc));
            pqb.S2.setColor(pqb.v0(ec2Var.A2() ? pqb.fe : pqb.ee, ec2Var.dc));
        }
        ec2Var.T9 = true;
        int M = ec2Var.Q5.O3() ? gl.M(16.0f) + (ec2Var.d7 - ec2Var.b7) : ec2Var.b3() ? gl.M(74.0f) : gl.M(25.0f);
        ec2Var.S3 = M;
        if (sc6.a0) {
            M = ck9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (ec2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, gl.M(12.0f) + ec2Var.hb);
            ec2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (ec2Var.e3 != null) {
            canvas.save();
            canvas.translate(gl.M(sc6.a0 ? -19.0f : 19.0f) + i, gl.M(37.0f) + ec2Var.hb);
            ec2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(gl.M(6.0f) + gl.M(sc6.a0 ? -19.0f : 19.0f) + i + ec2Var.f3, gl.M(36.0f) + ec2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + gl.M(5.0f), gl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, pqb.S2.getColor(), canvas);
            canvas.restore();
        }
        jf0.u((i + ((!sc6.a0 || (staticLayout = ec2Var.e3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - gl.M(1.0f), gl.M(37.0f) + ec2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = ec2Var.J2[0];
        if (drawable6 != null && ec2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = ec2Var.G;
        boolean z2 = ec2Var.F;
        if (z) {
            if (z2) {
                ec2Var.T3 = gl.M(18.0f);
            } else {
                ec2Var.T3 = gl.M(19.0f);
            }
        } else if (z2) {
            ec2Var.T3 = gl.M(17.0f);
        } else {
            ec2Var.T3 = gl.M(18.5f);
        }
        jf0.u(gl.M(!I4 ? 1 : 0) + ec2Var.S3 + (sc6.a0 ? 0 : ec2Var.b7 - gl.M(70.0f)), ec2Var.T3, drawable5);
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
    public final void b(y57 y57Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        enb enbVar;
        float f3;
        ec2 ec2Var = this.a;
        int i2 = ec2Var.a6;
        f79 f79Var = ec2Var.O;
        ec2Var.B0(0);
        ec2Var.v9 = false;
        ec2Var.F9 = false;
        ec2Var.O1 = false;
        int i3 = 52;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (ec2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - gl.M(i3 + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        } else {
            int parentWidth = ec2Var.getParentWidth();
            if (ec2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - gl.M(i3 + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        }
        ec2Var.V6 = min - gl.M(31.0f);
        int maxNameWidth = ec2Var.getMaxNameWidth() - gl.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = gl.M(10.0f);
        }
        String format = sc6.D0().o0().format(y57Var.k.date * 1000);
        TLRPC.MessageAction messageAction = y57Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? y57Var.O3() ? sc6.M0(2131751783, null) : z4 ? sc6.M0(2131751787, null) : sc6.M0(2131751788, null) : y57Var.O3() ? z4 ? z2 ? sc6.M0(2131752581, null) : sc6.M0(2131752588, null) : z2 ? sc6.M0(2131752582, null) : sc6.M0(2131752589, null) : z4 ? z2 ? sc6.M0(2131752583, null) : sc6.M0(2131752590, null) : z3 ? z2 ? sc6.M0(2131752584, null) : sc6.M0(2131752591, null) : z2 ? sc6.M0(2131752586, null) : sc6.M0(2131752593, null);
                if (i > 0) {
                    format = format + ", " + sc6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, pqb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = pqb.O2;
                int M = gl.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ec2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, pqb.S2, maxNameWidth - gl.M(19.0f), truncateAt), pqb.S2, gl.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                ec2Var.e3 = staticLayout;
                ec2Var.f3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    enbVar = null;
                } else {
                    if (this.b == null) {
                        ic0 ic0Var = new ic0(ec2Var, false);
                        this.b = ic0Var;
                        ic0Var.s = gl.M(14.0f);
                        this.b.h(gl.M(18.0f));
                        this.b.p = gl.M(f2);
                        this.b.o = gl.M(16.0f);
                        if (ec2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(y57.B0(ec2Var.Q5.k)));
                    if (ec2Var.Q5.O3()) {
                        hashSet.add(Long.valueOf(pdc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(fg3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ce7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    enb enbVar2 = new enb(sc6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = enbVar2;
                    enbVar = enbVar2;
                }
                f3 = ec2Var.f3 + (enbVar != null ? 0.0f : enbVar.c);
                if (f3 > maxNameWidth - gl.M(49.0f)) {
                    int M2 = ec2Var.b7 + ((int) (f3 - (maxNameWidth - gl.M(49.0f))));
                    ec2Var.b7 = M2;
                    ec2Var.V6 = M2 - gl.M(f);
                }
                ec2Var.setMessageObjectInternal(y57Var);
                int M3 = gl.M(65.0f);
                int i7 = ec2Var.hb;
                ec2Var.v0 = M3 + i7;
                if (ec2Var.J) {
                    ec2Var.hb = i7 - gl.M(1.0f);
                }
                f79Var.getClass();
                if (f79Var.p) {
                    f79Var.o(ec2Var.b7 - gl.M(32.0f), 3);
                    f79Var.n = f79Var.m;
                    if ((ec2Var.b7 - gl.M(32.0f)) - f79Var.r < f3) {
                        f79Var.n = gl.M(12.0f) + f79Var.n;
                        f79Var.k += -gl.M(12.0f);
                    }
                    ec2Var.v0 = gl.M(6.0f) + f79Var.n + ec2Var.v0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, pqb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = pqb.O2;
        int M4 = gl.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        ec2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, pqb.S2, maxNameWidth - gl.M(19.0f), truncateAt2), pqb.S2, gl.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        ec2Var.e3 = staticLayout2;
        ec2Var.f3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        enbVar = null;
        f3 = ec2Var.f3 + (enbVar != null ? 0.0f : enbVar.c);
        if (f3 > maxNameWidth - gl.M(49.0f)) {
        }
        ec2Var.setMessageObjectInternal(y57Var);
        int M32 = gl.M(65.0f);
        int i72 = ec2Var.hb;
        ec2Var.v0 = M32 + i72;
        if (ec2Var.J) {
        }
        f79Var.getClass();
        if (f79Var.p) {
        }
    }
}
