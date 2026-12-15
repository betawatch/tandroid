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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class de2 {
    public final yd2 a;
    public rd0 b;
    public mub c;
    public int d;
    public Drawable e;

    public de2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        yd2 yd2Var = this.a;
        boolean L4 = yd2Var.T5.L4();
        xa7 xa7Var = yd2Var.T5;
        if (xa7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = xa7Var.Q3() ? vxb.I4 : vxb.J4;
            if (this.e == null) {
                this.e = yd2Var.getContext().getResources().getDrawable(yd2Var.T5.L4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = vxb.u0(yd2Var.T5.Q3() ? vxb.Gb : vxb.od, yd2Var.ic);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (xa7Var.Q3()) {
            drawable = vxb.I4;
            if (yd2Var.T5.L4()) {
                yd2Var.z2();
                drawable2 = yd2Var.b2("drawableMsgOutCallVideo");
            } else {
                drawable2 = yd2Var.b2(yd2Var.z2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = yd2Var.T5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? vxb.J4 : vxb.K4;
            drawable2 = yd2Var.z2() ? vxb.B4[L4 ? 1 : 0] : vxb.A4[L4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (yd2Var.T5.Q3()) {
            vxb.I2.setColor(vxb.u0(vxb.Qc, yd2Var.ic));
            vxb.M2.setColor(vxb.u0(yd2Var.z2() ? vxb.Yb : vxb.dc, yd2Var.ic));
        } else {
            vxb.I2.setColor(vxb.u0(vxb.Pc, yd2Var.ic));
            vxb.M2.setColor(vxb.u0(yd2Var.z2() ? vxb.Zd : vxb.Yd, yd2Var.ic));
        }
        yd2Var.Y9 = true;
        int M = yd2Var.T5.Q3() ? bm.M(16.0f) + (yd2Var.i7 - yd2Var.g7) : yd2Var.c3() ? bm.M(74.0f) : bm.M(25.0f);
        yd2Var.V3 = M;
        if (fi6.a0) {
            M = ms9.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (yd2Var.o2 != null) {
            canvas.save();
            canvas.translate(i, bm.M(12.0f) + yd2Var.mb);
            yd2Var.o2.draw(canvas);
            canvas.restore();
        }
        if (yd2Var.h3 != null) {
            canvas.save();
            canvas.translate(bm.M(fi6.a0 ? -19.0f : 19.0f) + i, bm.M(37.0f) + yd2Var.mb);
            yd2Var.h3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(bm.M(6.0f) + bm.M(fi6.a0 ? -19.0f : 19.0f) + i + yd2Var.i3, bm.M(36.0f) + yd2Var.mb);
            this.b.g(canvas);
            canvas.translate(this.b.A + bm.M(5.0f), bm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, vxb.M2.getColor(), canvas);
            canvas.restore();
        }
        rg0.r((i + ((!fi6.a0 || (staticLayout = yd2Var.h3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - bm.M(1.0f), bm.M(37.0f) + yd2Var.mb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = yd2Var.J2[0];
        if (drawable6 != null && yd2Var.L2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = yd2Var.F;
        boolean z2 = yd2Var.E;
        if (z) {
            if (z2) {
                yd2Var.W3 = bm.M(18.0f);
            } else {
                yd2Var.W3 = bm.M(19.0f);
            }
        } else if (z2) {
            yd2Var.W3 = bm.M(17.0f);
        } else {
            yd2Var.W3 = bm.M(18.5f);
        }
        rg0.r(bm.M(!L4 ? 1 : 0) + yd2Var.V3 + (fi6.a0 ? 0 : yd2Var.g7 - bm.M(70.0f)), yd2Var.W3, drawable5);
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
    public final void b(xa7 xa7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        mub mubVar;
        float f3;
        yd2 yd2Var = this.a;
        int i2 = yd2Var.d6;
        vd9 vd9Var = yd2Var.O;
        yd2Var.A0(0);
        yd2Var.A9 = false;
        yd2Var.K9 = false;
        yd2Var.O1 = false;
        int i3 = 52;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (yd2Var.c7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(R0 - bm.M(i3 + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - bm.M(i3 + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        }
        yd2Var.a7 = min - bm.M(31.0f);
        int maxNameWidth = yd2Var.getMaxNameWidth() - bm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = bm.M(10.0f);
        }
        String format = fi6.D0().o0().format(xa7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = xa7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? xa7Var.Q3() ? fi6.M0(2131751785, null) : z4 ? fi6.M0(2131751789, null) : fi6.M0(2131751790, null) : xa7Var.Q3() ? z4 ? z2 ? fi6.M0(2131752583, null) : fi6.M0(2131752590, null) : z2 ? fi6.M0(2131752584, null) : fi6.M0(2131752591, null) : z4 ? z2 ? fi6.M0(2131752585, null) : fi6.M0(2131752592, null) : z3 ? z2 ? fi6.M0(2131752586, null) : fi6.M0(2131752593, null) : z2 ? fi6.M0(2131752588, null) : fi6.M0(2131752595, null);
                if (i > 0) {
                    format = format + ", " + fi6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, vxb.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = vxb.I2;
                int M = bm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                yd2Var.o2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, vxb.M2, maxNameWidth - bm.M(19.0f), truncateAt), vxb.M2, bm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                yd2Var.h3 = staticLayout;
                yd2Var.i3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    mubVar = null;
                } else {
                    if (this.b == null) {
                        rd0 rd0Var = new rd0(yd2Var, false);
                        this.b = rd0Var;
                        rd0Var.s = bm.M(14.0f);
                        this.b.h(bm.M(18.0f));
                        this.b.p = bm.M(f2);
                        this.b.o = bm.M(16.0f);
                        if (yd2Var.O0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(xa7.B0(yd2Var.T5.k)));
                    if (yd2Var.T5.Q3()) {
                        hashSet.add(Long.valueOf(wkc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(ri3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, ij7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    mub mubVar2 = new mub(fi6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = mubVar2;
                    mubVar = mubVar2;
                }
                f3 = yd2Var.i3 + (mubVar != null ? 0.0f : mubVar.c);
                if (f3 > maxNameWidth - bm.M(49.0f)) {
                    int M2 = yd2Var.g7 + ((int) (f3 - (maxNameWidth - bm.M(49.0f))));
                    yd2Var.g7 = M2;
                    yd2Var.a7 = M2 - bm.M(f);
                }
                yd2Var.setMessageObjectInternal(xa7Var);
                int M3 = bm.M(65.0f);
                int i7 = yd2Var.mb;
                yd2Var.v0 = M3 + i7;
                if (yd2Var.I) {
                    yd2Var.mb = i7 - bm.M(1.0f);
                }
                vd9Var.getClass();
                if (vd9Var.p) {
                    vd9Var.o(yd2Var.g7 - bm.M(32.0f), 3);
                    vd9Var.n = vd9Var.m;
                    if ((yd2Var.g7 - bm.M(32.0f)) - vd9Var.r < f3) {
                        vd9Var.n = bm.M(12.0f) + vd9Var.n;
                        vd9Var.k += -bm.M(12.0f);
                    }
                    yd2Var.v0 = bm.M(6.0f) + vd9Var.n + yd2Var.v0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, vxb.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = vxb.I2;
        int M4 = bm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        yd2Var.o2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, vxb.M2, maxNameWidth - bm.M(19.0f), truncateAt2), vxb.M2, bm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        yd2Var.h3 = staticLayout2;
        yd2Var.i3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        mubVar = null;
        f3 = yd2Var.i3 + (mubVar != null ? 0.0f : mubVar.c);
        if (f3 > maxNameWidth - bm.M(49.0f)) {
        }
        yd2Var.setMessageObjectInternal(xa7Var);
        int M32 = bm.M(65.0f);
        int i72 = yd2Var.mb;
        yd2Var.v0 = M32 + i72;
        if (yd2Var.I) {
        }
        vd9Var.getClass();
        if (vd9Var.p) {
        }
    }
}
