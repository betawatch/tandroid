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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ag2 {
    public final vf2 a;
    public af0 b;
    public vmd c;
    public int d;
    public Drawable e;

    public ag2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        vf2 vf2Var = this.a;
        boolean V4 = vf2Var.W5.V4();
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = hh7Var.a4() ? fqd.I4 : fqd.J4;
            if (this.e == null) {
                this.e = vf2Var.getContext().getResources().getDrawable(vf2Var.W5.V4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = fqd.u0(vf2Var.W5.a4() ? fqd.Gb : fqd.od, vf2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (hh7Var.a4()) {
            drawable = fqd.I4;
            if (vf2Var.W5.V4()) {
                vf2Var.K2();
                drawable2 = vf2Var.g2("drawableMsgOutCallVideo");
            } else {
                drawable2 = vf2Var.g2(vf2Var.K2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = vf2Var.W5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? fqd.J4 : fqd.K4;
            drawable2 = vf2Var.K2() ? fqd.B4[V4 ? 1 : 0] : fqd.A4[V4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (vf2Var.W5.a4()) {
            fqd.I2.setColor(fqd.u0(fqd.Qc, vf2Var.pc));
            fqd.M2.setColor(fqd.u0(vf2Var.K2() ? fqd.Yb : fqd.dc, vf2Var.pc));
        } else {
            fqd.I2.setColor(fqd.u0(fqd.Pc, vf2Var.pc));
            fqd.M2.setColor(fqd.u0(vf2Var.K2() ? fqd.Zd : fqd.Yd, vf2Var.pc));
        }
        vf2Var.ba = true;
        int M = vf2Var.W5.a4() ? an.M(16.0f) + (vf2Var.l7 - vf2Var.j7) : vf2Var.o3() ? an.M(74.0f) : an.M(25.0f);
        vf2Var.Y3 = M;
        if (oo6.a0) {
            M = dd9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (vf2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, an.M(12.0f) + vf2Var.tb);
            vf2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (vf2Var.k3 != null) {
            canvas.save();
            canvas.translate(an.M(oo6.a0 ? -19.0f : 19.0f) + i, an.M(37.0f) + vf2Var.tb);
            vf2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(an.M(6.0f) + an.M(oo6.a0 ? -19.0f : 19.0f) + i + vf2Var.l3, an.M(36.0f) + vf2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + an.M(5.0f), an.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, fqd.M2.getColor(), canvas);
            canvas.restore();
        }
        ai0.o((i + ((!oo6.a0 || (staticLayout = vf2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - an.M(1.0f), an.M(37.0f) + vf2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = vf2Var.M2[0];
        if (drawable6 != null && vf2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = vf2Var.I;
        boolean z2 = vf2Var.H;
        if (z) {
            if (z2) {
                vf2Var.Z3 = an.M(18.0f);
            } else {
                vf2Var.Z3 = an.M(19.0f);
            }
        } else if (z2) {
            vf2Var.Z3 = an.M(17.0f);
        } else {
            vf2Var.Z3 = an.M(18.5f);
        }
        ai0.o(an.M(!V4 ? 1 : 0) + vf2Var.Y3 + (oo6.a0 ? 0 : vf2Var.j7 - an.M(70.0f)), vf2Var.Z3, drawable5);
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
    public final void b(hh7 hh7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        vmd vmdVar;
        float f3;
        vf2 vf2Var = this.a;
        int i2 = vf2Var.g6;
        ll9 ll9Var = vf2Var.R;
        vf2Var.B0(0);
        vf2Var.D9 = false;
        vf2Var.N9 = false;
        vf2Var.R1 = false;
        int i3 = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (vf2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - an.M(i3 + 50), an.M(270.0f));
            vf2Var.j7 = min;
        } else {
            int parentWidth = vf2Var.getParentWidth();
            if (vf2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - an.M(i3 + 50), an.M(270.0f));
            vf2Var.j7 = min;
        }
        vf2Var.d7 = min - an.M(31.0f);
        int maxNameWidth = vf2Var.getMaxNameWidth() - an.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = an.M(10.0f);
        }
        String format = oo6.D0().o0().format(hh7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = hh7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? hh7Var.a4() ? oo6.M0(2131751749, null) : z4 ? oo6.M0(2131751753, null) : oo6.M0(2131751754, null) : hh7Var.a4() ? z4 ? z2 ? oo6.M0(2131752551, null) : oo6.M0(2131752558, null) : z2 ? oo6.M0(2131752552, null) : oo6.M0(2131752559, null) : z4 ? z2 ? oo6.M0(2131752553, null) : oo6.M0(2131752560, null) : z3 ? z2 ? oo6.M0(2131752554, null) : oo6.M0(2131752561, null) : z2 ? oo6.M0(2131752556, null) : oo6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + oo6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, fqd.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = fqd.I2;
                int M = an.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                vf2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, fqd.M2, maxNameWidth - an.M(19.0f), truncateAt), fqd.M2, an.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                vf2Var.k3 = staticLayout;
                vf2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    vmdVar = null;
                } else {
                    if (this.b == null) {
                        af0 af0Var = new af0(vf2Var, false);
                        this.b = af0Var;
                        af0Var.s = an.M(14.0f);
                        this.b.h(an.M(18.0f));
                        this.b.p = an.M(f2);
                        this.b.o = an.M(16.0f);
                        if (vf2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(hh7.E0(vf2Var.W5.k)));
                    if (vf2Var.W5.a4()) {
                        hashSet.add(Long.valueOf(aee.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(cm3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, wp7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    vmd vmdVar2 = new vmd(oo6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = vmdVar2;
                    vmdVar = vmdVar2;
                }
                f3 = vf2Var.l3 + (vmdVar != null ? 0.0f : vmdVar.c);
                if (f3 > maxNameWidth - an.M(49.0f)) {
                    int M2 = vf2Var.j7 + ((int) (f3 - (maxNameWidth - an.M(49.0f))));
                    vf2Var.j7 = M2;
                    vf2Var.d7 = M2 - an.M(f);
                }
                vf2Var.setMessageObjectInternal(hh7Var);
                int M3 = an.M(65.0f);
                int i7 = vf2Var.tb;
                vf2Var.y0 = M3 + i7;
                if (vf2Var.L) {
                    vf2Var.tb = i7 - an.M(1.0f);
                }
                ll9Var.getClass();
                if (ll9Var.p) {
                    ll9Var.o(vf2Var.j7 - an.M(32.0f), 3);
                    ll9Var.n = ll9Var.m;
                    if ((vf2Var.j7 - an.M(32.0f)) - ll9Var.r < f3) {
                        ll9Var.n = an.M(12.0f) + ll9Var.n;
                        ll9Var.k += -an.M(12.0f);
                    }
                    vf2Var.y0 = an.M(6.0f) + ll9Var.n + vf2Var.y0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, fqd.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = fqd.I2;
        int M4 = an.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        vf2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, fqd.M2, maxNameWidth - an.M(19.0f), truncateAt2), fqd.M2, an.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        vf2Var.k3 = staticLayout2;
        vf2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        vmdVar = null;
        f3 = vf2Var.l3 + (vmdVar != null ? 0.0f : vmdVar.c);
        if (f3 > maxNameWidth - an.M(49.0f)) {
        }
        vf2Var.setMessageObjectInternal(hh7Var);
        int M32 = an.M(65.0f);
        int i72 = vf2Var.tb;
        vf2Var.y0 = M32 + i72;
        if (vf2Var.L) {
        }
        ll9Var.getClass();
        if (ll9Var.p) {
        }
    }
}
