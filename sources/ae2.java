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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ae2 {
    public final vd2 a;
    public qd0 b;
    public dtb c;
    public int d;
    public Drawable e;

    public ae2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        vd2 vd2Var = this.a;
        boolean J4 = vd2Var.S5.J4();
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = pa7Var.P3() ? nwb.O4 : nwb.P4;
            if (this.e == null) {
                this.e = vd2Var.getContext().getResources().getDrawable(vd2Var.S5.J4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int w0 = nwb.w0(vd2Var.S5.P3() ? nwb.Mb : nwb.ud, vd2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (pa7Var.P3()) {
            drawable = nwb.O4;
            if (vd2Var.S5.J4()) {
                vd2Var.y2();
                drawable2 = vd2Var.a2("drawableMsgOutCallVideo");
            } else {
                drawable2 = vd2Var.a2(vd2Var.y2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = vd2Var.S5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? nwb.P4 : nwb.Q4;
            drawable2 = vd2Var.y2() ? nwb.H4[J4 ? 1 : 0] : nwb.G4[J4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (vd2Var.S5.P3()) {
            nwb.O2.setColor(nwb.w0(nwb.Wc, vd2Var.fc));
            nwb.S2.setColor(nwb.w0(vd2Var.y2() ? nwb.ec : nwb.jc, vd2Var.fc));
        } else {
            nwb.O2.setColor(nwb.w0(nwb.Vc, vd2Var.fc));
            nwb.S2.setColor(nwb.w0(vd2Var.y2() ? nwb.fe : nwb.ee, vd2Var.fc));
        }
        vd2Var.V9 = true;
        int M = vd2Var.S5.P3() ? bm.M(16.0f) + (vd2Var.f7 - vd2Var.d7) : vd2Var.Z2() ? bm.M(74.0f) : bm.M(25.0f);
        vd2Var.U3 = M;
        if (kh6.a0) {
            M = op9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (vd2Var.n2 != null) {
            canvas.save();
            canvas.translate(i, bm.M(12.0f) + vd2Var.jb);
            vd2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (vd2Var.g3 != null) {
            canvas.save();
            canvas.translate(bm.M(kh6.a0 ? -19.0f : 19.0f) + i, bm.M(37.0f) + vd2Var.jb);
            vd2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(bm.M(6.0f) + bm.M(kh6.a0 ? -19.0f : 19.0f) + i + vd2Var.h3, bm.M(36.0f) + vd2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + bm.M(5.0f), bm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, nwb.S2.getColor(), canvas);
            canvas.restore();
        }
        rg0.r((i + ((!kh6.a0 || (staticLayout = vd2Var.g3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - bm.M(1.0f), bm.M(37.0f) + vd2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = vd2Var.I2[0];
        if (drawable6 != null && vd2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = vd2Var.F;
        boolean z2 = vd2Var.E;
        if (z) {
            if (z2) {
                vd2Var.V3 = bm.M(18.0f);
            } else {
                vd2Var.V3 = bm.M(19.0f);
            }
        } else if (z2) {
            vd2Var.V3 = bm.M(17.0f);
        } else {
            vd2Var.V3 = bm.M(18.5f);
        }
        rg0.r(bm.M(!J4 ? 1 : 0) + vd2Var.U3 + (kh6.a0 ? 0 : vd2Var.d7 - bm.M(70.0f)), vd2Var.V3, drawable5);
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
    public final void b(pa7 pa7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        dtb dtbVar;
        float f3;
        vd2 vd2Var = this.a;
        int i2 = vd2Var.c6;
        cd9 cd9Var = vd2Var.N;
        vd2Var.A0(0);
        vd2Var.x9 = false;
        vd2Var.H9 = false;
        vd2Var.N1 = false;
        int i3 = 52;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (vd2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(R0 - bm.M(i3 + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        } else {
            int parentWidth = vd2Var.getParentWidth();
            if (vd2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - bm.M(i3 + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        }
        vd2Var.X6 = min - bm.M(31.0f);
        int maxNameWidth = vd2Var.getMaxNameWidth() - bm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = bm.M(10.0f);
        }
        String format = kh6.D0().o0().format(pa7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = pa7Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? pa7Var.P3() ? kh6.M0(2131751784, null) : z4 ? kh6.M0(2131751788, null) : kh6.M0(2131751789, null) : pa7Var.P3() ? z4 ? z2 ? kh6.M0(2131752582, null) : kh6.M0(2131752589, null) : z2 ? kh6.M0(2131752583, null) : kh6.M0(2131752590, null) : z4 ? z2 ? kh6.M0(2131752584, null) : kh6.M0(2131752591, null) : z3 ? z2 ? kh6.M0(2131752585, null) : kh6.M0(2131752592, null) : z2 ? kh6.M0(2131752587, null) : kh6.M0(2131752594, null);
                if (i > 0) {
                    format = format + ", " + kh6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, nwb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = nwb.O2;
                int M = bm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                vd2Var.n2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, nwb.S2, maxNameWidth - bm.M(19.0f), truncateAt), nwb.S2, bm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                vd2Var.g3 = staticLayout;
                vd2Var.h3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    dtbVar = null;
                } else {
                    if (this.b == null) {
                        qd0 qd0Var = new qd0(vd2Var, false);
                        this.b = qd0Var;
                        qd0Var.s = bm.M(14.0f);
                        this.b.h(bm.M(18.0f));
                        this.b.p = bm.M(f2);
                        this.b.o = bm.M(16.0f);
                        if (vd2Var.N0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(pa7.B0(vd2Var.S5.k)));
                    if (vd2Var.S5.P3()) {
                        hashSet.add(Long.valueOf(njc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(gi3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, xi7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    dtb dtbVar2 = new dtb(kh6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = dtbVar2;
                    dtbVar = dtbVar2;
                }
                f3 = vd2Var.h3 + (dtbVar != null ? 0.0f : dtbVar.c);
                if (f3 > maxNameWidth - bm.M(49.0f)) {
                    int M2 = vd2Var.d7 + ((int) (f3 - (maxNameWidth - bm.M(49.0f))));
                    vd2Var.d7 = M2;
                    vd2Var.X6 = M2 - bm.M(f);
                }
                vd2Var.setMessageObjectInternal(pa7Var);
                int M3 = bm.M(65.0f);
                int i7 = vd2Var.jb;
                vd2Var.u0 = M3 + i7;
                if (vd2Var.I) {
                    vd2Var.jb = i7 - bm.M(1.0f);
                }
                cd9Var.getClass();
                if (cd9Var.p) {
                    cd9Var.o(vd2Var.d7 - bm.M(32.0f), 3);
                    cd9Var.n = cd9Var.m;
                    if ((vd2Var.d7 - bm.M(32.0f)) - cd9Var.r < f3) {
                        cd9Var.n = bm.M(12.0f) + cd9Var.n;
                        cd9Var.k += -bm.M(12.0f);
                    }
                    vd2Var.u0 = bm.M(6.0f) + cd9Var.n + vd2Var.u0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, nwb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = nwb.O2;
        int M4 = bm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        vd2Var.n2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, nwb.S2, maxNameWidth - bm.M(19.0f), truncateAt2), nwb.S2, bm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        vd2Var.g3 = staticLayout2;
        vd2Var.h3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        dtbVar = null;
        f3 = vd2Var.h3 + (dtbVar != null ? 0.0f : dtbVar.c);
        if (f3 > maxNameWidth - bm.M(49.0f)) {
        }
        vd2Var.setMessageObjectInternal(pa7Var);
        int M32 = bm.M(65.0f);
        int i72 = vd2Var.jb;
        vd2Var.u0 = M32 + i72;
        if (vd2Var.I) {
        }
        cd9Var.getClass();
        if (cd9Var.p) {
        }
    }
}
