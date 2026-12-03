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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qd2 {
    public final ld2 a;
    public fd0 b;
    public mqb c;
    public int d;
    public Drawable e;

    public qd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        ld2 ld2Var = this.a;
        boolean I4 = ld2Var.T5.I4();
        s87 s87Var = ld2Var.T5;
        if (s87Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = s87Var.O3() ? wtb.O4 : wtb.P4;
            if (this.e == null) {
                this.e = ld2Var.getContext().getResources().getDrawable(ld2Var.T5.I4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = wtb.v0(ld2Var.T5.O3() ? wtb.Mb : wtb.ud, ld2Var.gc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (s87Var.O3()) {
            drawable = wtb.O4;
            if (ld2Var.T5.I4()) {
                ld2Var.A2();
                drawable2 = ld2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = ld2Var.b2(ld2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = ld2Var.T5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? wtb.P4 : wtb.Q4;
            drawable2 = ld2Var.A2() ? wtb.H4[I4 ? 1 : 0] : wtb.G4[I4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (ld2Var.T5.O3()) {
            wtb.O2.setColor(wtb.v0(wtb.Wc, ld2Var.gc));
            wtb.S2.setColor(wtb.v0(ld2Var.A2() ? wtb.ec : wtb.jc, ld2Var.gc));
        } else {
            wtb.O2.setColor(wtb.v0(wtb.Vc, ld2Var.gc));
            wtb.S2.setColor(wtb.v0(ld2Var.A2() ? wtb.fe : wtb.ee, ld2Var.gc));
        }
        ld2Var.W9 = true;
        int M = ld2Var.T5.O3() ? ol.M(16.0f) + (ld2Var.g7 - ld2Var.e7) : ld2Var.b3() ? ol.M(74.0f) : ol.M(25.0f);
        ld2Var.V3 = M;
        if (of6.a0) {
            M = cn9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (ld2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, ol.M(12.0f) + ld2Var.kb);
            ld2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (ld2Var.h3 != null) {
            canvas.save();
            canvas.translate(ol.M(of6.a0 ? -19.0f : 19.0f) + i, ol.M(37.0f) + ld2Var.kb);
            ld2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(ol.M(6.0f) + ol.M(of6.a0 ? -19.0f : 19.0f) + i + ld2Var.i3, ol.M(36.0f) + ld2Var.kb);
            this.b.g(canvas);
            canvas.translate(this.b.A + ol.M(5.0f), ol.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, wtb.S2.getColor(), canvas);
            canvas.restore();
        }
        gg0.s((i + ((!of6.a0 || (staticLayout = ld2Var.h3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - ol.M(1.0f), ol.M(37.0f) + ld2Var.kb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = ld2Var.J2[0];
        if (drawable6 != null && ld2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = ld2Var.G;
        boolean z2 = ld2Var.F;
        if (z) {
            if (z2) {
                ld2Var.W3 = ol.M(18.0f);
            } else {
                ld2Var.W3 = ol.M(19.0f);
            }
        } else if (z2) {
            ld2Var.W3 = ol.M(17.0f);
        } else {
            ld2Var.W3 = ol.M(18.5f);
        }
        gg0.s(ol.M(!I4 ? 1 : 0) + ld2Var.V3 + (of6.a0 ? 0 : ld2Var.e7 - ol.M(70.0f)), ld2Var.W3, drawable5);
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
    public final void b(s87 s87Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        mqb mqbVar;
        float f3;
        ld2 ld2Var = this.a;
        int i2 = ld2Var.d6;
        fa9 fa9Var = ld2Var.O;
        ld2Var.B0(0);
        ld2Var.y9 = false;
        ld2Var.I9 = false;
        ld2Var.O1 = false;
        int i3 = 52;
        if (ol.P1()) {
            int Q0 = ol.Q0();
            if (ld2Var.a7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - ol.M(i3 + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - ol.M(i3 + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        }
        ld2Var.Y6 = min - ol.M(31.0f);
        int maxNameWidth = ld2Var.getMaxNameWidth() - ol.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = ol.M(10.0f);
        }
        String format = of6.D0().o0().format(s87Var.k.date * 1000);
        TLRPC.MessageAction messageAction = s87Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? s87Var.O3() ? of6.M0(2131751783, null) : z4 ? of6.M0(2131751787, null) : of6.M0(2131751788, null) : s87Var.O3() ? z4 ? z2 ? of6.M0(2131752581, null) : of6.M0(2131752588, null) : z2 ? of6.M0(2131752582, null) : of6.M0(2131752589, null) : z4 ? z2 ? of6.M0(2131752583, null) : of6.M0(2131752590, null) : z3 ? z2 ? of6.M0(2131752584, null) : of6.M0(2131752591, null) : z2 ? of6.M0(2131752586, null) : of6.M0(2131752593, null);
                if (i > 0) {
                    format = format + ", " + of6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, wtb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = wtb.O2;
                int M = ol.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ld2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, wtb.S2, maxNameWidth - ol.M(19.0f), truncateAt), wtb.S2, ol.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                ld2Var.h3 = staticLayout;
                ld2Var.i3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    mqbVar = null;
                } else {
                    if (this.b == null) {
                        fd0 fd0Var = new fd0(ld2Var, false);
                        this.b = fd0Var;
                        fd0Var.s = ol.M(14.0f);
                        this.b.h(ol.M(18.0f));
                        this.b.p = ol.M(f2);
                        this.b.o = ol.M(16.0f);
                        if (ld2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(s87.B0(ld2Var.T5.k)));
                    if (ld2Var.T5.O3()) {
                        hashSet.add(Long.valueOf(xgc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(uh3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, yg7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    mqb mqbVar2 = new mqb(of6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = mqbVar2;
                    mqbVar = mqbVar2;
                }
                f3 = ld2Var.i3 + (mqbVar != null ? 0.0f : mqbVar.c);
                if (f3 > maxNameWidth - ol.M(49.0f)) {
                    int M2 = ld2Var.e7 + ((int) (f3 - (maxNameWidth - ol.M(49.0f))));
                    ld2Var.e7 = M2;
                    ld2Var.Y6 = M2 - ol.M(f);
                }
                ld2Var.setMessageObjectInternal(s87Var);
                int M3 = ol.M(65.0f);
                int i7 = ld2Var.kb;
                ld2Var.v0 = M3 + i7;
                if (ld2Var.J) {
                    ld2Var.kb = i7 - ol.M(1.0f);
                }
                fa9Var.getClass();
                if (fa9Var.p) {
                    fa9Var.o(ld2Var.e7 - ol.M(32.0f), 3);
                    fa9Var.n = fa9Var.m;
                    if ((ld2Var.e7 - ol.M(32.0f)) - fa9Var.r < f3) {
                        fa9Var.n = ol.M(12.0f) + fa9Var.n;
                        fa9Var.k += -ol.M(12.0f);
                    }
                    ld2Var.v0 = ol.M(6.0f) + fa9Var.n + ld2Var.v0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, wtb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = wtb.O2;
        int M4 = ol.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        ld2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, wtb.S2, maxNameWidth - ol.M(19.0f), truncateAt2), wtb.S2, ol.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        ld2Var.h3 = staticLayout2;
        ld2Var.i3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        mqbVar = null;
        f3 = ld2Var.i3 + (mqbVar != null ? 0.0f : mqbVar.c);
        if (f3 > maxNameWidth - ol.M(49.0f)) {
        }
        ld2Var.setMessageObjectInternal(s87Var);
        int M32 = ol.M(65.0f);
        int i72 = ld2Var.kb;
        ld2Var.v0 = M32 + i72;
        if (ld2Var.J) {
        }
        fa9Var.getClass();
        if (fa9Var.p) {
        }
    }
}
