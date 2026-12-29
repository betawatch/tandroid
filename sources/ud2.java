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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ud2 {
    public final pd2 a;
    public he0 b;
    public mie c;
    public int d;
    public Drawable e;

    public ud2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        pd2 pd2Var = this.a;
        boolean X4 = pd2Var.W5.X4();
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var.k.action instanceof yec) {
            drawable = dc7Var.c4() ? yle.I4 : yle.J4;
            if (this.e == null) {
                this.e = pd2Var.getContext().getResources().getDrawable(pd2Var.W5.X4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int u0 = yle.u0(pd2Var.W5.c4() ? yle.Gb : yle.od, pd2Var.Dc);
            if (this.d != u0) {
                Drawable drawable3 = this.e;
                this.d = u0;
                drawable3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (dc7Var.c4()) {
            drawable = yle.I4;
            if (pd2Var.W5.X4()) {
                pd2Var.M2();
                drawable2 = pd2Var.i2("drawableMsgOutCallVideo");
            } else {
                drawable2 = pd2Var.i2(pd2Var.M2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            plc plcVar = pd2Var.W5.k.action.reason;
            drawable = ((plcVar instanceof tlc) || (plcVar instanceof qlc)) ? yle.J4 : yle.K4;
            drawable2 = pd2Var.M2() ? yle.B4[X4 ? 1 : 0] : yle.A4[X4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (pd2Var.W5.c4()) {
            yle.I2.setColor(yle.u0(yle.Qc, pd2Var.Dc));
            yle.M2.setColor(yle.u0(pd2Var.M2() ? yle.Yb : yle.dc, pd2Var.Dc));
        } else {
            yle.I2.setColor(yle.u0(yle.Pc, pd2Var.Dc));
            yle.M2.setColor(yle.u0(pd2Var.M2() ? yle.Zd : yle.Yd, pd2Var.Dc));
        }
        pd2Var.oa = true;
        int M = pd2Var.W5.c4() ? nm.M(16.0f) + (pd2Var.l7 - pd2Var.j7) : pd2Var.q3() ? nm.M(74.0f) : nm.M(25.0f);
        pd2Var.Y3 = M;
        if (fj6.a0) {
            M = y69.v(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (pd2Var.r2 != null) {
            canvas.save();
            canvas.translate(i, nm.M(12.0f) + pd2Var.Gb);
            pd2Var.r2.draw(canvas);
            canvas.restore();
        }
        if (pd2Var.k3 != null) {
            canvas.save();
            canvas.translate(nm.M(fj6.a0 ? -19.0f : 19.0f) + i, nm.M(37.0f) + pd2Var.Gb);
            pd2Var.k3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(nm.M(6.0f) + nm.M(fj6.a0 ? -19.0f : 19.0f) + i + pd2Var.l3, nm.M(36.0f) + pd2Var.Gb);
            this.b.g(canvas);
            canvas.translate(this.b.A + nm.M(5.0f), nm.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, yle.M2.getColor(), canvas);
            canvas.restore();
        }
        hh0.r((i + ((!fj6.a0 || (staticLayout = pd2Var.k3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - nm.M(1.0f), nm.M(37.0f) + pd2Var.Gb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = pd2Var.M2[0];
        if (drawable6 != null && pd2Var.O2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = pd2Var.I;
        boolean z2 = pd2Var.H;
        if (z) {
            if (z2) {
                pd2Var.Z3 = nm.M(18.0f);
            } else {
                pd2Var.Z3 = nm.M(19.0f);
            }
        } else if (z2) {
            pd2Var.Z3 = nm.M(17.0f);
        } else {
            pd2Var.Z3 = nm.M(18.5f);
        }
        hh0.r(nm.M(!X4 ? 1 : 0) + pd2Var.Y3 + (fj6.a0 ? 0 : pd2Var.j7 - nm.M(70.0f)), pd2Var.Z3, drawable5);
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
    public final void b(dc7 dc7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<ukc> arrayList;
        mie mieVar;
        float f3;
        pd2 pd2Var = this.a;
        int i2 = pd2Var.g6;
        bf9 bf9Var = pd2Var.R;
        pd2Var.C0(0);
        pd2Var.Q9 = false;
        pd2Var.aa = false;
        pd2Var.R1 = false;
        int i3 = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (pd2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(S0 - nm.M(i3 + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        } else {
            int parentWidth = pd2Var.getParentWidth();
            if (pd2Var.f7) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - nm.M(i3 + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        }
        pd2Var.d7 = min - nm.M(31.0f);
        int maxNameWidth = pd2Var.getMaxNameWidth() - nm.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = nm.M(10.0f);
        }
        String format = fj6.D0().o0().format(dc7Var.k.date * 1000);
        aec aecVar = dc7Var.k.action;
        if (aecVar instanceof ggc) {
            ggc ggcVar = (ggc) aecVar;
            plc plcVar = ggcVar.reason;
            z4 = plcVar instanceof tlc;
            z3 = plcVar instanceof qlc;
            f = 31.0f;
            z2 = ggcVar.video;
            i = ggcVar.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (aecVar instanceof yec) {
                yec yecVar = (yec) aecVar;
                z4 = yecVar.missed;
                z3 = !yecVar.active;
                boolean z5 = yecVar.video;
                f2 = 50.0f;
                int i4 = yecVar.duration;
                arrayList = yecVar.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(aecVar instanceof yec) ? dc7Var.c4() ? fj6.M0(2131751749, null) : z4 ? fj6.M0(2131751753, null) : fj6.M0(2131751754, null) : dc7Var.c4() ? z4 ? z2 ? fj6.M0(2131752551, null) : fj6.M0(2131752558, null) : z2 ? fj6.M0(2131752552, null) : fj6.M0(2131752559, null) : z4 ? z2 ? fj6.M0(2131752553, null) : fj6.M0(2131752560, null) : z3 ? z2 ? fj6.M0(2131752554, null) : fj6.M0(2131752561, null) : z2 ? fj6.M0(2131752556, null) : fj6.M0(2131752563, null);
                if (i > 0) {
                    format = format + ", " + fj6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, yle.I2, maxNameWidth, truncateAt);
                TextPaint textPaint = yle.I2;
                int M = nm.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                pd2Var.r2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, yle.M2, maxNameWidth - nm.M(19.0f), truncateAt), yle.M2, nm.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                pd2Var.k3 = staticLayout;
                pd2Var.l3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    mieVar = null;
                } else {
                    if (this.b == null) {
                        he0 he0Var = new he0(pd2Var, false);
                        this.b = he0Var;
                        he0Var.s = nm.M(14.0f);
                        this.b.h(nm.M(18.0f));
                        this.b.p = nm.M(f2);
                        this.b.o = nm.M(16.0f);
                        if (pd2Var.R0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(dc7.E0(pd2Var.W5.k)));
                    if (pd2Var.W5.c4()) {
                        hashSet.add(Long.valueOf(t9f.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(gj3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, mk7.w1(i2).f2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    mie mieVar2 = new mie(fj6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = mieVar2;
                    mieVar = mieVar2;
                }
                f3 = pd2Var.l3 + (mieVar != null ? 0.0f : mieVar.c);
                if (f3 > maxNameWidth - nm.M(49.0f)) {
                    int M2 = pd2Var.j7 + ((int) (f3 - (maxNameWidth - nm.M(49.0f))));
                    pd2Var.j7 = M2;
                    pd2Var.d7 = M2 - nm.M(f);
                }
                pd2Var.setMessageObjectInternal(dc7Var);
                int M3 = nm.M(65.0f);
                int i7 = pd2Var.Gb;
                pd2Var.y0 = M3 + i7;
                if (pd2Var.L) {
                    pd2Var.Gb = i7 - nm.M(1.0f);
                }
                bf9Var.getClass();
                if (bf9Var.p) {
                    bf9Var.o(pd2Var.j7 - nm.M(32.0f), 3);
                    bf9Var.n = bf9Var.m;
                    if ((pd2Var.j7 - nm.M(32.0f)) - bf9Var.r < f3) {
                        bf9Var.n = nm.M(12.0f) + bf9Var.n;
                        bf9Var.k += -nm.M(12.0f);
                    }
                    pd2Var.y0 = nm.M(6.0f) + bf9Var.n + pd2Var.y0;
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
        if (!(aecVar instanceof yec)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, yle.I2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = yle.I2;
        int M4 = nm.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        pd2Var.r2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, yle.M2, maxNameWidth - nm.M(19.0f), truncateAt2), yle.M2, nm.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        pd2Var.k3 = staticLayout2;
        pd2Var.l3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        mieVar = null;
        f3 = pd2Var.l3 + (mieVar != null ? 0.0f : mieVar.c);
        if (f3 > maxNameWidth - nm.M(49.0f)) {
        }
        pd2Var.setMessageObjectInternal(dc7Var);
        int M32 = nm.M(65.0f);
        int i72 = pd2Var.Gb;
        pd2Var.y0 = M32 + i72;
        if (pd2Var.L) {
        }
        bf9Var.getClass();
        if (bf9Var.p) {
        }
    }
}
