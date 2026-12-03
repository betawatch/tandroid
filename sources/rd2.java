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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rd2 {
    public final md2 a;
    public gd0 b;
    public nqb c;
    public int d;
    public Drawable e;

    public rd2(md2 md2Var) {
        this.a = md2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        md2 md2Var = this.a;
        boolean J4 = md2Var.T5.J4();
        u87 u87Var = md2Var.T5;
        if (u87Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = u87Var.P3() ? wtb.O4 : wtb.P4;
            if (this.e == null) {
                this.e = md2Var.getContext().getResources().getDrawable(md2Var.T5.J4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int v0 = wtb.v0(md2Var.T5.P3() ? wtb.Mb : wtb.ud, md2Var.gc);
            if (this.d != v0) {
                Drawable drawable3 = this.e;
                this.d = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (u87Var.P3()) {
            drawable = wtb.O4;
            if (md2Var.T5.J4()) {
                md2Var.A2();
                drawable2 = md2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = md2Var.b2(md2Var.A2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = md2Var.T5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? wtb.P4 : wtb.Q4;
            drawable2 = md2Var.A2() ? wtb.H4[J4 ? 1 : 0] : wtb.G4[J4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (md2Var.T5.P3()) {
            wtb.O2.setColor(wtb.v0(wtb.Wc, md2Var.gc));
            wtb.S2.setColor(wtb.v0(md2Var.A2() ? wtb.ec : wtb.jc, md2Var.gc));
        } else {
            wtb.O2.setColor(wtb.v0(wtb.Vc, md2Var.gc));
            wtb.S2.setColor(wtb.v0(md2Var.A2() ? wtb.fe : wtb.ee, md2Var.gc));
        }
        md2Var.W9 = true;
        int M = md2Var.T5.P3() ? pl.M(16.0f) + (md2Var.g7 - md2Var.e7) : md2Var.b3() ? pl.M(74.0f) : pl.M(25.0f);
        md2Var.V3 = M;
        if (qf6.a0) {
            M = ep9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (md2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, pl.M(12.0f) + md2Var.kb);
            md2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (md2Var.h3 != null) {
            canvas.save();
            canvas.translate(pl.M(qf6.a0 ? -19.0f : 19.0f) + i, pl.M(37.0f) + md2Var.kb);
            md2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(pl.M(6.0f) + pl.M(qf6.a0 ? -19.0f : 19.0f) + i + md2Var.i3, pl.M(36.0f) + md2Var.kb);
            this.b.g(canvas);
            canvas.translate(this.b.A + pl.M(5.0f), pl.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, wtb.S2.getColor(), canvas);
            canvas.restore();
        }
        hg0.s((i + ((!qf6.a0 || (staticLayout = md2Var.h3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - pl.M(1.0f), pl.M(37.0f) + md2Var.kb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = md2Var.J2[0];
        if (drawable6 != null && md2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = md2Var.G;
        boolean z2 = md2Var.F;
        if (z) {
            if (z2) {
                md2Var.W3 = pl.M(18.0f);
            } else {
                md2Var.W3 = pl.M(19.0f);
            }
        } else if (z2) {
            md2Var.W3 = pl.M(17.0f);
        } else {
            md2Var.W3 = pl.M(18.5f);
        }
        hg0.s(pl.M(!J4 ? 1 : 0) + md2Var.V3 + (qf6.a0 ? 0 : md2Var.e7 - pl.M(70.0f)), md2Var.W3, drawable5);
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
    public final void b(u87 u87Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        nqb nqbVar;
        float f3;
        md2 md2Var = this.a;
        int i2 = md2Var.d6;
        ha9 ha9Var = md2Var.O;
        md2Var.B0(0);
        md2Var.y9 = false;
        md2Var.I9 = false;
        md2Var.O1 = false;
        int i3 = 52;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (md2Var.a7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - pl.M(i3 + 50), pl.M(270.0f));
            md2Var.e7 = min;
        } else {
            int parentWidth = md2Var.getParentWidth();
            if (md2Var.a7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - pl.M(i3 + 50), pl.M(270.0f));
            md2Var.e7 = min;
        }
        md2Var.Y6 = min - pl.M(31.0f);
        int maxNameWidth = md2Var.getMaxNameWidth() - pl.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = pl.M(10.0f);
        }
        String format = qf6.D0().o0().format(u87Var.k.date * 1000);
        TLRPC.MessageAction messageAction = u87Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? u87Var.P3() ? qf6.M0(2131751783, null) : z4 ? qf6.M0(2131751787, null) : qf6.M0(2131751788, null) : u87Var.P3() ? z4 ? z2 ? qf6.M0(2131752581, null) : qf6.M0(2131752588, null) : z2 ? qf6.M0(2131752582, null) : qf6.M0(2131752589, null) : z4 ? z2 ? qf6.M0(2131752583, null) : qf6.M0(2131752590, null) : z3 ? z2 ? qf6.M0(2131752584, null) : qf6.M0(2131752591, null) : z2 ? qf6.M0(2131752586, null) : qf6.M0(2131752593, null);
                if (i > 0) {
                    format = format + ", " + qf6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, wtb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = wtb.O2;
                int M = pl.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                md2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, wtb.S2, maxNameWidth - pl.M(19.0f), truncateAt), wtb.S2, pl.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                md2Var.h3 = staticLayout;
                md2Var.i3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    nqbVar = null;
                } else {
                    if (this.b == null) {
                        gd0 gd0Var = new gd0(md2Var, false);
                        this.b = gd0Var;
                        gd0Var.s = pl.M(14.0f);
                        this.b.h(pl.M(18.0f));
                        this.b.p = pl.M(f2);
                        this.b.o = pl.M(16.0f);
                        if (md2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(u87.B0(md2Var.T5.k)));
                    if (md2Var.T5.P3()) {
                        hashSet.add(Long.valueOf(ygc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(vh3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ah7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    nqb nqbVar2 = new nqb(qf6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = nqbVar2;
                    nqbVar = nqbVar2;
                }
                f3 = md2Var.i3 + (nqbVar != null ? 0.0f : nqbVar.c);
                if (f3 > maxNameWidth - pl.M(49.0f)) {
                    int M2 = md2Var.e7 + ((int) (f3 - (maxNameWidth - pl.M(49.0f))));
                    md2Var.e7 = M2;
                    md2Var.Y6 = M2 - pl.M(f);
                }
                md2Var.setMessageObjectInternal(u87Var);
                int M3 = pl.M(65.0f);
                int i7 = md2Var.kb;
                md2Var.v0 = M3 + i7;
                if (md2Var.J) {
                    md2Var.kb = i7 - pl.M(1.0f);
                }
                ha9Var.getClass();
                if (ha9Var.p) {
                    ha9Var.o(md2Var.e7 - pl.M(32.0f), 3);
                    ha9Var.n = ha9Var.m;
                    if ((md2Var.e7 - pl.M(32.0f)) - ha9Var.r < f3) {
                        ha9Var.n = pl.M(12.0f) + ha9Var.n;
                        ha9Var.k += -pl.M(12.0f);
                    }
                    md2Var.v0 = pl.M(6.0f) + ha9Var.n + md2Var.v0;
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
        int M4 = pl.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        md2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, wtb.S2, maxNameWidth - pl.M(19.0f), truncateAt2), wtb.S2, pl.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        md2Var.h3 = staticLayout2;
        md2Var.i3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        nqbVar = null;
        f3 = md2Var.i3 + (nqbVar != null ? 0.0f : nqbVar.c);
        if (f3 > maxNameWidth - pl.M(49.0f)) {
        }
        md2Var.setMessageObjectInternal(u87Var);
        int M32 = pl.M(65.0f);
        int i72 = md2Var.kb;
        md2Var.v0 = M32 + i72;
        if (md2Var.J) {
        }
        ha9Var.getClass();
        if (ha9Var.p) {
        }
    }
}
