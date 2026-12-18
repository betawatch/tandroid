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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gf2 {
    public final bf2 a;
    public ce0 b;
    public y2c c;
    public int d;
    public Drawable e;

    public gf2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        bf2 bf2Var = this.a;
        boolean O4 = bf2Var.W5.O4();
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = ug7Var.T3() ? j6c.I4 : j6c.J4;
            if (this.e == null) {
                this.e = bf2Var.getContext().getResources().getDrawable(bf2Var.W5.O4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = j6c.u0(bf2Var.W5.T3() ? j6c.Gb : j6c.od, bf2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (ug7Var.T3()) {
            drawable = j6c.I4;
            if (bf2Var.W5.O4()) {
                bf2Var.B2();
                drawable2 = bf2Var.c2("drawableMsgOutCallVideo");
            } else {
                drawable2 = bf2Var.c2(bf2Var.B2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = bf2Var.W5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? j6c.J4 : j6c.K4;
            drawable2 = bf2Var.B2() ? j6c.B4[O4 ? 1 : 0] : j6c.A4[O4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (bf2Var.W5.T3()) {
            j6c.I2.setColor(j6c.u0(j6c.Qc, bf2Var.pc));
            j6c.M2.setColor(j6c.u0(bf2Var.B2() ? j6c.Yb : j6c.dc, bf2Var.pc));
        } else {
            j6c.I2.setColor(j6c.u0(j6c.Pc, bf2Var.pc));
            j6c.M2.setColor(j6c.u0(bf2Var.B2() ? j6c.Zd : j6c.Yd, bf2Var.pc));
        }
        bf2Var.ba = true;
        int M = bf2Var.W5.T3() ? cm.M(16.0f) + (bf2Var.l7 - bf2Var.j7) : bf2Var.f3() ? cm.M(74.0f) : cm.M(25.0f);
        bf2Var.Y3 = M;
        if (on6.a0) {
            M = le9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (bf2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, cm.M(12.0f) + bf2Var.tb);
            bf2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (bf2Var.k3 != null) {
            canvas.save();
            canvas.translate(cm.M(on6.a0 ? -19.0f : 19.0f) + i, cm.M(37.0f) + bf2Var.tb);
            bf2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(cm.M(6.0f) + cm.M(on6.a0 ? -19.0f : 19.0f) + i + bf2Var.l3, cm.M(36.0f) + bf2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + cm.M(5.0f), cm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, j6c.M2.getColor(), canvas);
            canvas.restore();
        }
        ch0.r((i + ((!on6.a0 || (staticLayout = bf2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - cm.M(1.0f), cm.M(37.0f) + bf2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = bf2Var.M2[0];
        if (drawable6 != null && bf2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = bf2Var.I;
        boolean z2 = bf2Var.H;
        if (z) {
            if (z2) {
                bf2Var.Z3 = cm.M(18.0f);
            } else {
                bf2Var.Z3 = cm.M(19.0f);
            }
        } else if (z2) {
            bf2Var.Z3 = cm.M(17.0f);
        } else {
            bf2Var.Z3 = cm.M(18.5f);
        }
        ch0.r(cm.M(!O4 ? 1 : 0) + bf2Var.Y3 + (on6.a0 ? 0 : bf2Var.j7 - cm.M(70.0f)), bf2Var.Z3, drawable5);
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
    public final void b(ug7 ug7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        y2c y2cVar;
        float f3;
        bf2 bf2Var = this.a;
        int i2 = bf2Var.g6;
        wk9 wk9Var = bf2Var.R;
        bf2Var.A0(0);
        bf2Var.D9 = false;
        bf2Var.N9 = false;
        bf2Var.R1 = false;
        int i3 = 52;
        if (cm.R1()) {
            int R0 = cm.R0();
            if (bf2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(R0 - cm.M(i3 + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        } else {
            int parentWidth = bf2Var.getParentWidth();
            if (bf2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - cm.M(i3 + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        }
        bf2Var.d7 = min - cm.M(31.0f);
        int maxNameWidth = bf2Var.getMaxNameWidth() - cm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = cm.M(10.0f);
        }
        String format = on6.D0().o0().format(ug7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = ug7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? ug7Var.T3() ? on6.M0(2131751785, null) : z4 ? on6.M0(2131751789, null) : on6.M0(2131751790, null) : ug7Var.T3() ? z4 ? z2 ? on6.M0(2131752583, null) : on6.M0(2131752590, null) : z2 ? on6.M0(2131752584, null) : on6.M0(2131752591, null) : z4 ? z2 ? on6.M0(2131752585, null) : on6.M0(2131752592, null) : z3 ? z2 ? on6.M0(2131752586, null) : on6.M0(2131752593, null) : z2 ? on6.M0(2131752588, null) : on6.M0(2131752595, null);
                if (i > 0) {
                    format = format + ", " + on6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, j6c.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = j6c.I2;
                int M = cm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                bf2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, j6c.M2, maxNameWidth - cm.M(19.0f), truncateAt), j6c.M2, cm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                bf2Var.k3 = staticLayout;
                bf2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    y2cVar = null;
                } else {
                    if (this.b == null) {
                        ce0 ce0Var = new ce0(bf2Var, false);
                        this.b = ce0Var;
                        ce0Var.s = cm.M(14.0f);
                        this.b.h(cm.M(18.0f));
                        this.b.p = cm.M(f2);
                        this.b.o = cm.M(16.0f);
                        if (bf2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(ug7.B0(bf2Var.W5.k)));
                    if (bf2Var.W5.T3()) {
                        hashSet.add(Long.valueOf(ztc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(gl3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ep7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    y2c y2cVar2 = new y2c(on6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = y2cVar2;
                    y2cVar = y2cVar2;
                }
                f3 = bf2Var.l3 + (y2cVar != null ? 0.0f : y2cVar.c);
                if (f3 > maxNameWidth - cm.M(49.0f)) {
                    int M2 = bf2Var.j7 + ((int) (f3 - (maxNameWidth - cm.M(49.0f))));
                    bf2Var.j7 = M2;
                    bf2Var.d7 = M2 - cm.M(f);
                }
                bf2Var.setMessageObjectInternal(ug7Var);
                int M3 = cm.M(65.0f);
                int i7 = bf2Var.tb;
                bf2Var.y0 = M3 + i7;
                if (bf2Var.L) {
                    bf2Var.tb = i7 - cm.M(1.0f);
                }
                wk9Var.getClass();
                if (wk9Var.p) {
                    wk9Var.o(bf2Var.j7 - cm.M(32.0f), 3);
                    wk9Var.n = wk9Var.m;
                    if ((bf2Var.j7 - cm.M(32.0f)) - wk9Var.r < f3) {
                        wk9Var.n = cm.M(12.0f) + wk9Var.n;
                        wk9Var.k += -cm.M(12.0f);
                    }
                    bf2Var.y0 = cm.M(6.0f) + wk9Var.n + bf2Var.y0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, j6c.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = j6c.I2;
        int M4 = cm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        bf2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, j6c.M2, maxNameWidth - cm.M(19.0f), truncateAt2), j6c.M2, cm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        bf2Var.k3 = staticLayout2;
        bf2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        y2cVar = null;
        f3 = bf2Var.l3 + (y2cVar != null ? 0.0f : y2cVar.c);
        if (f3 > maxNameWidth - cm.M(49.0f)) {
        }
        bf2Var.setMessageObjectInternal(ug7Var);
        int M32 = cm.M(65.0f);
        int i72 = bf2Var.tb;
        bf2Var.y0 = M32 + i72;
        if (bf2Var.L) {
        }
        wk9Var.getClass();
        if (wk9Var.p) {
        }
    }
}
