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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dd2 {
    public final yc2 a;
    public sc0 b;
    public spb c;
    public int d;
    public Drawable e;

    public dd2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        yc2 yc2Var = this.a;
        boolean I4 = yc2Var.Q5.I4();
        a87 a87Var = yc2Var.Q5;
        if (a87Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = a87Var.O3() ? ctb.O4 : ctb.P4;
            if (this.e == null) {
                this.e = yc2Var.getContext().getResources().getDrawable(yc2Var.Q5.I4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = ctb.v0(yc2Var.Q5.O3() ? ctb.Mb : ctb.ud, yc2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (a87Var.O3()) {
            drawable = ctb.O4;
            if (yc2Var.Q5.I4()) {
                yc2Var.A2();
                drawable2 = yc2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = yc2Var.b2(yc2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = yc2Var.Q5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? ctb.P4 : ctb.Q4;
            drawable2 = yc2Var.A2() ? ctb.H4[I4 ? 1 : 0] : ctb.G4[I4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (yc2Var.Q5.O3()) {
            ctb.O2.setColor(ctb.v0(ctb.Wc, yc2Var.dc));
            ctb.S2.setColor(ctb.v0(yc2Var.A2() ? ctb.ec : ctb.jc, yc2Var.dc));
        } else {
            ctb.O2.setColor(ctb.v0(ctb.Vc, yc2Var.dc));
            ctb.S2.setColor(ctb.v0(yc2Var.A2() ? ctb.fe : ctb.ee, yc2Var.dc));
        }
        yc2Var.T9 = true;
        int M = yc2Var.Q5.O3() ? gl.M(16.0f) + (yc2Var.d7 - yc2Var.b7) : yc2Var.b3() ? gl.M(74.0f) : gl.M(25.0f);
        yc2Var.S3 = M;
        if (ve6.a0) {
            M = mm9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (yc2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, gl.M(12.0f) + yc2Var.hb);
            yc2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (yc2Var.e3 != null) {
            canvas.save();
            canvas.translate(gl.M(ve6.a0 ? -19.0f : 19.0f) + i, gl.M(37.0f) + yc2Var.hb);
            yc2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(gl.M(6.0f) + gl.M(ve6.a0 ? -19.0f : 19.0f) + i + yc2Var.f3, gl.M(36.0f) + yc2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + gl.M(5.0f), gl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, ctb.S2.getColor(), canvas);
            canvas.restore();
        }
        tf0.s((i + ((!ve6.a0 || (staticLayout = yc2Var.e3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - gl.M(1.0f), gl.M(37.0f) + yc2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = yc2Var.J2[0];
        if (drawable6 != null && yc2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = yc2Var.G;
        boolean z2 = yc2Var.F;
        if (z) {
            if (z2) {
                yc2Var.T3 = gl.M(18.0f);
            } else {
                yc2Var.T3 = gl.M(19.0f);
            }
        } else if (z2) {
            yc2Var.T3 = gl.M(17.0f);
        } else {
            yc2Var.T3 = gl.M(18.5f);
        }
        tf0.s(gl.M(!I4 ? 1 : 0) + yc2Var.S3 + (ve6.a0 ? 0 : yc2Var.b7 - gl.M(70.0f)), yc2Var.T3, drawable5);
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
    public final void b(a87 a87Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        spb spbVar;
        float f3;
        yc2 yc2Var = this.a;
        int i2 = yc2Var.a6;
        n99 n99Var = yc2Var.O;
        yc2Var.A0(0);
        yc2Var.v9 = false;
        yc2Var.F9 = false;
        yc2Var.O1 = false;
        int i3 = 52;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (yc2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - gl.M(i3 + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        } else {
            int parentWidth = yc2Var.getParentWidth();
            if (yc2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - gl.M(i3 + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        }
        yc2Var.V6 = min - gl.M(31.0f);
        int maxNameWidth = yc2Var.getMaxNameWidth() - gl.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = gl.M(10.0f);
        }
        String format = ve6.D0().o0().format(a87Var.k.date * 1000);
        TLRPC.MessageAction messageAction = a87Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? a87Var.O3() ? ve6.M0(2131751783, null) : z4 ? ve6.M0(2131751787, null) : ve6.M0(2131751788, null) : a87Var.O3() ? z4 ? z2 ? ve6.M0(2131752581, null) : ve6.M0(2131752588, null) : z2 ? ve6.M0(2131752582, null) : ve6.M0(2131752589, null) : z4 ? z2 ? ve6.M0(2131752583, null) : ve6.M0(2131752590, null) : z3 ? z2 ? ve6.M0(2131752584, null) : ve6.M0(2131752591, null) : z2 ? ve6.M0(2131752586, null) : ve6.M0(2131752593, null);
                if (i > 0) {
                    format = format + ", " + ve6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, ctb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = ctb.O2;
                int M = gl.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                yc2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, ctb.S2, maxNameWidth - gl.M(19.0f), truncateAt), ctb.S2, gl.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                yc2Var.e3 = staticLayout;
                yc2Var.f3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    spbVar = null;
                } else {
                    if (this.b == null) {
                        sc0 sc0Var = new sc0(yc2Var, false);
                        this.b = sc0Var;
                        sc0Var.s = gl.M(14.0f);
                        this.b.h(gl.M(18.0f));
                        this.b.p = gl.M(f2);
                        this.b.o = gl.M(16.0f);
                        if (yc2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(a87.B0(yc2Var.Q5.k)));
                    if (yc2Var.Q5.O3()) {
                        hashSet.add(Long.valueOf(bgc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(bh3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, fg7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    spb spbVar2 = new spb(ve6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = spbVar2;
                    spbVar = spbVar2;
                }
                f3 = yc2Var.f3 + (spbVar != null ? 0.0f : spbVar.c);
                if (f3 > maxNameWidth - gl.M(49.0f)) {
                    int M2 = yc2Var.b7 + ((int) (f3 - (maxNameWidth - gl.M(49.0f))));
                    yc2Var.b7 = M2;
                    yc2Var.V6 = M2 - gl.M(f);
                }
                yc2Var.setMessageObjectInternal(a87Var);
                int M3 = gl.M(65.0f);
                int i7 = yc2Var.hb;
                yc2Var.v0 = M3 + i7;
                if (yc2Var.J) {
                    yc2Var.hb = i7 - gl.M(1.0f);
                }
                n99Var.getClass();
                if (n99Var.p) {
                    n99Var.o(yc2Var.b7 - gl.M(32.0f), 3);
                    n99Var.n = n99Var.m;
                    if ((yc2Var.b7 - gl.M(32.0f)) - n99Var.r < f3) {
                        n99Var.n = gl.M(12.0f) + n99Var.n;
                        n99Var.k += -gl.M(12.0f);
                    }
                    yc2Var.v0 = gl.M(6.0f) + n99Var.n + yc2Var.v0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, ctb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = ctb.O2;
        int M4 = gl.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        yc2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, ctb.S2, maxNameWidth - gl.M(19.0f), truncateAt2), ctb.S2, gl.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        yc2Var.e3 = staticLayout2;
        yc2Var.f3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        spbVar = null;
        f3 = yc2Var.f3 + (spbVar != null ? 0.0f : spbVar.c);
        if (f3 > maxNameWidth - gl.M(49.0f)) {
        }
        yc2Var.setMessageObjectInternal(a87Var);
        int M32 = gl.M(65.0f);
        int i72 = yc2Var.hb;
        yc2Var.v0 = M32 + i72;
        if (yc2Var.J) {
        }
        n99Var.getClass();
        if (n99Var.p) {
        }
    }
}
