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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kc2 {
    public final fc2 a;
    public ic0 b;
    public mob c;
    public int d;
    public Drawable e;

    public kc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        fc2 fc2Var = this.a;
        boolean I4 = fc2Var.Q5.I4();
        a77 a77Var = fc2Var.Q5;
        if (a77Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = a77Var.O3() ? xrb.O4 : xrb.P4;
            if (this.e == null) {
                this.e = fc2Var.getContext().getResources().getDrawable(fc2Var.Q5.I4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = xrb.v0(fc2Var.Q5.O3() ? xrb.Mb : xrb.ud, fc2Var.dc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (a77Var.O3()) {
            drawable = xrb.O4;
            if (fc2Var.Q5.I4()) {
                fc2Var.A2();
                drawable2 = fc2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = fc2Var.b2(fc2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = fc2Var.Q5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? xrb.P4 : xrb.Q4;
            drawable2 = fc2Var.A2() ? xrb.H4[I4 ? 1 : 0] : xrb.G4[I4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (fc2Var.Q5.O3()) {
            xrb.O2.setColor(xrb.v0(xrb.Wc, fc2Var.dc));
            xrb.S2.setColor(xrb.v0(fc2Var.A2() ? xrb.ec : xrb.jc, fc2Var.dc));
        } else {
            xrb.O2.setColor(xrb.v0(xrb.Vc, fc2Var.dc));
            xrb.S2.setColor(xrb.v0(fc2Var.A2() ? xrb.fe : xrb.ee, fc2Var.dc));
        }
        fc2Var.T9 = true;
        int M = fc2Var.Q5.O3() ? hl.M(16.0f) + (fc2Var.d7 - fc2Var.b7) : fc2Var.b3() ? hl.M(74.0f) : hl.M(25.0f);
        fc2Var.S3 = M;
        if (xd6.a0) {
            M = jl9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (fc2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, hl.M(12.0f) + fc2Var.hb);
            fc2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (fc2Var.e3 != null) {
            canvas.save();
            canvas.translate(hl.M(xd6.a0 ? -19.0f : 19.0f) + i, hl.M(37.0f) + fc2Var.hb);
            fc2Var.e3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(hl.M(6.0f) + hl.M(xd6.a0 ? -19.0f : 19.0f) + i + fc2Var.f3, hl.M(36.0f) + fc2Var.hb);
            this.b.g(canvas);
            canvas.translate(this.b.A + hl.M(5.0f), hl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, xrb.S2.getColor(), canvas);
            canvas.restore();
        }
        jf0.s((i + ((!xd6.a0 || (staticLayout = fc2Var.e3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - hl.M(1.0f), hl.M(37.0f) + fc2Var.hb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = fc2Var.J2[0];
        if (drawable6 != null && fc2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = fc2Var.G;
        boolean z2 = fc2Var.F;
        if (z) {
            if (z2) {
                fc2Var.T3 = hl.M(18.0f);
            } else {
                fc2Var.T3 = hl.M(19.0f);
            }
        } else if (z2) {
            fc2Var.T3 = hl.M(17.0f);
        } else {
            fc2Var.T3 = hl.M(18.5f);
        }
        jf0.s(hl.M(!I4 ? 1 : 0) + fc2Var.S3 + (xd6.a0 ? 0 : fc2Var.b7 - hl.M(70.0f)), fc2Var.T3, drawable5);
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
    public final void b(a77 a77Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        mob mobVar;
        float f3;
        fc2 fc2Var = this.a;
        int i2 = fc2Var.a6;
        l89 l89Var = fc2Var.O;
        fc2Var.B0(0);
        fc2Var.v9 = false;
        fc2Var.F9 = false;
        fc2Var.O1 = false;
        int i3 = 52;
        if (hl.P1()) {
            int Q0 = hl.Q0();
            if (fc2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - hl.M(i3 + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        } else {
            int parentWidth = fc2Var.getParentWidth();
            if (fc2Var.X6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - hl.M(i3 + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        }
        fc2Var.V6 = min - hl.M(31.0f);
        int maxNameWidth = fc2Var.getMaxNameWidth() - hl.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = hl.M(10.0f);
        }
        String format = xd6.D0().o0().format(a77Var.k.date * 1000);
        TLRPC.MessageAction messageAction = a77Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? a77Var.O3() ? xd6.M0(2131751783, null) : z4 ? xd6.M0(2131751787, null) : xd6.M0(2131751788, null) : a77Var.O3() ? z4 ? z2 ? xd6.M0(2131752581, null) : xd6.M0(2131752588, null) : z2 ? xd6.M0(2131752582, null) : xd6.M0(2131752589, null) : z4 ? z2 ? xd6.M0(2131752583, null) : xd6.M0(2131752590, null) : z3 ? z2 ? xd6.M0(2131752584, null) : xd6.M0(2131752591, null) : z2 ? xd6.M0(2131752586, null) : xd6.M0(2131752593, null);
                if (i > 0) {
                    format = format + ", " + xd6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, xrb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = xrb.O2;
                int M = hl.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                fc2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, xrb.S2, maxNameWidth - hl.M(19.0f), truncateAt), xrb.S2, hl.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                fc2Var.e3 = staticLayout;
                fc2Var.f3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    mobVar = null;
                } else {
                    if (this.b == null) {
                        ic0 ic0Var = new ic0(fc2Var, false);
                        this.b = ic0Var;
                        ic0Var.s = hl.M(14.0f);
                        this.b.h(hl.M(18.0f));
                        this.b.p = hl.M(f2);
                        this.b.o = hl.M(16.0f);
                        if (fc2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(a77.B0(fc2Var.Q5.k)));
                    if (fc2Var.Q5.O3()) {
                        hashSet.add(Long.valueOf(wec.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(ig3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ef7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    mob mobVar2 = new mob(xd6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = mobVar2;
                    mobVar = mobVar2;
                }
                f3 = fc2Var.f3 + (mobVar != null ? 0.0f : mobVar.c);
                if (f3 > maxNameWidth - hl.M(49.0f)) {
                    int M2 = fc2Var.b7 + ((int) (f3 - (maxNameWidth - hl.M(49.0f))));
                    fc2Var.b7 = M2;
                    fc2Var.V6 = M2 - hl.M(f);
                }
                fc2Var.setMessageObjectInternal(a77Var);
                int M3 = hl.M(65.0f);
                int i7 = fc2Var.hb;
                fc2Var.v0 = M3 + i7;
                if (fc2Var.J) {
                    fc2Var.hb = i7 - hl.M(1.0f);
                }
                l89Var.getClass();
                if (l89Var.p) {
                    l89Var.o(fc2Var.b7 - hl.M(32.0f), 3);
                    l89Var.n = l89Var.m;
                    if ((fc2Var.b7 - hl.M(32.0f)) - l89Var.r < f3) {
                        l89Var.n = hl.M(12.0f) + l89Var.n;
                        l89Var.k += -hl.M(12.0f);
                    }
                    fc2Var.v0 = hl.M(6.0f) + l89Var.n + fc2Var.v0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, xrb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = xrb.O2;
        int M4 = hl.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        fc2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, xrb.S2, maxNameWidth - hl.M(19.0f), truncateAt2), xrb.S2, hl.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        fc2Var.e3 = staticLayout2;
        fc2Var.f3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        mobVar = null;
        f3 = fc2Var.f3 + (mobVar != null ? 0.0f : mobVar.c);
        if (f3 > maxNameWidth - hl.M(49.0f)) {
        }
        fc2Var.setMessageObjectInternal(a77Var);
        int M32 = hl.M(65.0f);
        int i72 = fc2Var.hb;
        fc2Var.v0 = M32 + i72;
        if (fc2Var.J) {
        }
        l89Var.getClass();
        if (l89Var.p) {
        }
    }
}
