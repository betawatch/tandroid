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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class td2 {
    public final od2 a;
    public he0 b;
    public qfe c;
    public int d;
    public Drawable e;

    public td2(od2 od2Var) {
        this.a = od2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        od2 od2Var = this.a;
        boolean W4 = od2Var.W5.W4();
        xa7 xa7Var = od2Var.W5;
        if (xa7Var.k.action instanceof gcc) {
            drawable = xa7Var.b4() ? aje.I4 : aje.J4;
            if (this.e == null) {
                this.e = od2Var.getContext().getResources().getDrawable(od2Var.W5.W4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = aje.u0(od2Var.W5.b4() ? aje.Gb : aje.od, od2Var.pc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (xa7Var.b4()) {
            drawable = aje.I4;
            if (od2Var.W5.W4()) {
                od2Var.K2();
                drawable2 = od2Var.g2("drawableMsgOutCallVideo");
            } else {
                drawable2 = od2Var.g2(od2Var.K2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            xic xicVar = od2Var.W5.k.action.reason;
            drawable = ((xicVar instanceof bjc) || (xicVar instanceof yic)) ? aje.J4 : aje.K4;
            drawable2 = od2Var.K2() ? aje.B4[W4 ? 1 : 0] : aje.A4[W4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (od2Var.W5.b4()) {
            aje.I2.setColor(aje.u0(aje.Qc, od2Var.pc));
            aje.M2.setColor(aje.u0(od2Var.K2() ? aje.Yb : aje.dc, od2Var.pc));
        } else {
            aje.I2.setColor(aje.u0(aje.Pc, od2Var.pc));
            aje.M2.setColor(aje.u0(od2Var.K2() ? aje.Zd : aje.Yd, od2Var.pc));
        }
        od2Var.ba = true;
        int M = od2Var.W5.b4() ? nm.M(16.0f) + (od2Var.l7 - od2Var.j7) : od2Var.o3() ? nm.M(74.0f) : nm.M(25.0f);
        od2Var.Y3 = M;
        if (ki6.a0) {
            M = g59.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (od2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, nm.M(12.0f) + od2Var.tb);
            od2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (od2Var.k3 != null) {
            canvas.save();
            canvas.translate(nm.M(ki6.a0 ? -19.0f : 19.0f) + i, nm.M(37.0f) + od2Var.tb);
            od2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(nm.M(6.0f) + nm.M(ki6.a0 ? -19.0f : 19.0f) + i + od2Var.l3, nm.M(36.0f) + od2Var.tb);
            this.b.g(canvas);
            canvas.translate(this.b.A + nm.M(5.0f), nm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, aje.M2.getColor(), canvas);
            canvas.restore();
        }
        hh0.r((i + ((!ki6.a0 || (staticLayout = od2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - nm.M(1.0f), nm.M(37.0f) + od2Var.tb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = od2Var.M2[0];
        if (drawable6 != null && od2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = od2Var.I;
        boolean z2 = od2Var.H;
        if (z) {
            if (z2) {
                od2Var.Z3 = nm.M(18.0f);
            } else {
                od2Var.Z3 = nm.M(19.0f);
            }
        } else if (z2) {
            od2Var.Z3 = nm.M(17.0f);
        } else {
            od2Var.Z3 = nm.M(18.5f);
        }
        hh0.r(nm.M(!W4 ? 1 : 0) + od2Var.Y3 + (ki6.a0 ? 0 : od2Var.j7 - nm.M(70.0f)), od2Var.Z3, drawable5);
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
        ArrayList<cic> arrayList;
        qfe qfeVar;
        float f3;
        od2 od2Var = this.a;
        int i2 = od2Var.g6;
        jd9 jd9Var = od2Var.R;
        od2Var.C0(0);
        od2Var.D9 = false;
        od2Var.N9 = false;
        od2Var.R1 = false;
        int i3 = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (od2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - nm.M(i3 + 50), nm.M(270.0f));
            od2Var.j7 = min;
        } else {
            int parentWidth = od2Var.getParentWidth();
            if (od2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - nm.M(i3 + 50), nm.M(270.0f));
            od2Var.j7 = min;
        }
        od2Var.d7 = min - nm.M(31.0f);
        int maxNameWidth = od2Var.getMaxNameWidth() - nm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = nm.M(10.0f);
        }
        String format = ki6.D0().o0().format(xa7Var.k.date * 1000);
        ibc ibcVar = xa7Var.k.action;
        if (ibcVar instanceof odc) {
            odc odcVar = (odc) ibcVar;
            xic xicVar = odcVar.reason;
            z4 = xicVar instanceof bjc;
            z3 = xicVar instanceof yic;
            f = 31.0f;
            z2 = odcVar.video;
            i = odcVar.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (ibcVar instanceof gcc) {
                gcc gccVar = (gcc) ibcVar;
                z4 = gccVar.missed;
                z3 = !gccVar.active;
                boolean z5 = gccVar.video;
                f2 = 50.0f;
                int i4 = gccVar.duration;
                arrayList = gccVar.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(ibcVar instanceof gcc) ? xa7Var.b4() ? ki6.M0(2131751749, null) : z4 ? ki6.M0(2131751753, null) : ki6.M0(2131751754, null) : xa7Var.b4() ? z4 ? z2 ? ki6.M0(2131752551, null) : ki6.M0(2131752558, null) : z2 ? ki6.M0(2131752552, null) : ki6.M0(2131752559, null) : z4 ? z2 ? ki6.M0(2131752553, null) : ki6.M0(2131752560, null) : z3 ? z2 ? ki6.M0(2131752554, null) : ki6.M0(2131752561, null) : z2 ? ki6.M0(2131752556, null) : ki6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + ki6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, aje.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = aje.I2;
                int M = nm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                od2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, aje.M2, maxNameWidth - nm.M(19.0f), truncateAt), aje.M2, nm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                od2Var.k3 = staticLayout;
                od2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    qfeVar = null;
                } else {
                    if (this.b == null) {
                        he0 he0Var = new he0(od2Var, false);
                        this.b = he0Var;
                        he0Var.s = nm.M(14.0f);
                        this.b.h(nm.M(18.0f));
                        this.b.p = nm.M(f2);
                        this.b.o = nm.M(16.0f);
                        if (od2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(xa7.E0(od2Var.W5.k)));
                    if (od2Var.W5.b4()) {
                        hashSet.add(Long.valueOf(b6f.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(fj3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, gj7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    qfe qfeVar2 = new qfe(ki6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = qfeVar2;
                    qfeVar = qfeVar2;
                }
                f3 = od2Var.l3 + (qfeVar != null ? 0.0f : qfeVar.c);
                if (f3 > maxNameWidth - nm.M(49.0f)) {
                    int M2 = od2Var.j7 + ((int) (f3 - (maxNameWidth - nm.M(49.0f))));
                    od2Var.j7 = M2;
                    od2Var.d7 = M2 - nm.M(f);
                }
                od2Var.setMessageObjectInternal(xa7Var);
                int M3 = nm.M(65.0f);
                int i7 = od2Var.tb;
                od2Var.y0 = M3 + i7;
                if (od2Var.L) {
                    od2Var.tb = i7 - nm.M(1.0f);
                }
                jd9Var.getClass();
                if (jd9Var.p) {
                    jd9Var.o(od2Var.j7 - nm.M(32.0f), 3);
                    jd9Var.n = jd9Var.m;
                    if ((od2Var.j7 - nm.M(32.0f)) - jd9Var.r < f3) {
                        jd9Var.n = nm.M(12.0f) + jd9Var.n;
                        jd9Var.k += -nm.M(12.0f);
                    }
                    od2Var.y0 = nm.M(6.0f) + jd9Var.n + od2Var.y0;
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
        if (!(ibcVar instanceof gcc)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, aje.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = aje.I2;
        int M4 = nm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        od2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, aje.M2, maxNameWidth - nm.M(19.0f), truncateAt2), aje.M2, nm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        od2Var.k3 = staticLayout2;
        od2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        qfeVar = null;
        f3 = od2Var.l3 + (qfeVar != null ? 0.0f : qfeVar.c);
        if (f3 > maxNameWidth - nm.M(49.0f)) {
        }
        od2Var.setMessageObjectInternal(xa7Var);
        int M32 = nm.M(65.0f);
        int i72 = od2Var.tb;
        od2Var.y0 = M32 + i72;
        if (od2Var.L) {
        }
        jd9Var.getClass();
        if (jd9Var.p) {
        }
    }
}
