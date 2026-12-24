// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kec extends FrameLayout implements tw7, nb4, h0c {
    public final jec E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final aec K;
    public long L;
    public long M;
    public final mn0 N;
    public qm0 O;
    public qm0 P;
    public float Q;
    public float R;
    public eq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final mn0 a;
    public boolean a0;
    public final mn0 b;
    public int b0;
    public boolean c;
    public int c0;
    public boolean d;
    public Boolean d0;
    public final int e;
    public ValueAnimator e0;
    public final long f;
    public long f0;
    public boolean g0;
    public final k0c h;
    public vpc h0;
    public Runnable i0;
    public vpc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final zv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final ydc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [xdc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [xdc] */
    public kec(Activity activity, zv1 zv1Var, int i, long j, boolean z, k0c k0cVar) {
        super(activity);
        ViewGroup viewGroup;
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, true);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.N = new mn0(0, new rdc(this), a73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = zv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = k0cVar;
        long j2 = -j;
        this.n = bf2.p0(pk7.u1(i).M0(Long.valueOf(j2)));
        boolean x = moc.x(pk7.u1(i).Z1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !j47.v("topics_end_reached_", j2, znc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, n6f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, n6f.d(64, -1.0f, xw7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        ydc ydcVar = new ydc(this, activity, i, new vpc(this) { // from class: xdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                kec kecVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z6 = kecVar.r;
                        int i3 = kecVar.e;
                        pk7 u1 = pk7.u1(i3);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i3).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z7 = kecVar.n;
                        int i4 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kecVar.f0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jmcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((ykc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        jmcVar.L();
                                        z3 = false;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z7) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        sbc sbcVar3 = sbcVar2;
                        if (z3) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ho4.g(((ykc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z9 = kecVar.n;
                        int i9 = kecVar.e;
                        pk7 u12 = pk7.u1(i9);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i9).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i9).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z10 = kecVar.r;
                        if (!z10) {
                            int i10 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kecVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jmcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jmcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z5) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i13 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i14 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new rdc(this), new rdc(this), k0cVar);
        this.y = ydcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        ydcVar.M1(new vpc(this) { // from class: xdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                kec kecVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z6 = kecVar.r;
                        int i3 = kecVar.e;
                        pk7 u1 = pk7.u1(i3);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i3).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z7 = kecVar.n;
                        int i4 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kecVar.f0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jmcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((ykc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        jmcVar.L();
                                        z3 = false;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z7) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        sbc sbcVar3 = sbcVar2;
                        if (z3) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ho4.g(((ykc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z9 = kecVar.n;
                        int i9 = kecVar.e;
                        pk7 u12 = pk7.u1(i9);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i9).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i9).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z10 = kecVar.r;
                        if (!z10) {
                            int i10 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kecVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jmcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jmcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z5) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i13 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i14 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        ydcVar.setWillNotDraw(false);
        ydcVar.g3.r = false;
        ydcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) ydcVar, (byte) 8);
        ydcVar.f3 = wh2Var;
        ydcVar.setLayoutManager(wh2Var);
        frameLayout.addView(ydcVar, n6f.d(-1, -1.0f, xw7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        ydcVar.l(new zdc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            jec jecVar = new jec(i, k0cVar, activity);
            this.E = jecVar;
            jecVar.c(true, false, this.f0 == 0);
            jecVar.setOnClickListener(new View.OnClickListener(this) { // from class: vdc
                public final /* synthetic */ kec b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
                
                    r0 = false;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view) {
                    byte b4 = b3;
                    boolean z3 = true;
                    kec kecVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = kecVar.U;
                            if (!z4 && kecVar.T && kecVar.d0 == null && !kecVar.W) {
                                if (!kecVar.d) {
                                    kecVar.d = true;
                                    kecVar.o(true);
                                    break;
                                }
                            } else if ((r2 = kecVar.d0) != null) {
                                kecVar.a(z3);
                                break;
                            } else {
                                kecVar.a(z3);
                            }
                            break;
                        case 1:
                            aec aecVar = kecVar.K;
                            aecVar.H1(false);
                            ydc ydcVar2 = kecVar.y;
                            ydcVar2.H1(false);
                            kecVar.N.a(false, true);
                            bm.Z3(aecVar);
                            bm.Z3(ydcVar2);
                            break;
                        default:
                            kecVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(jecVar, n6f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        aec aecVar = new aec(activity, i, new vpc(this) { // from class: xdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                kec kecVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z6 = kecVar.r;
                        int i3 = kecVar.e;
                        pk7 u1 = pk7.u1(i3);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i3).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z7 = kecVar.n;
                        int i4 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kecVar.f0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jmcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((ykc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        jmcVar.L();
                                        z3 = false;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z7) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        sbc sbcVar3 = sbcVar2;
                        if (z3) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ho4.g(((ykc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z9 = kecVar.n;
                        int i9 = kecVar.e;
                        pk7 u12 = pk7.u1(i9);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i9).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i9).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z10 = kecVar.r;
                        if (!z10) {
                            int i10 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kecVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jmcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jmcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z5) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i13 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i14 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new rdc(this), new rdc(this), k0cVar);
        this.K = aecVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        aecVar.M1(new vpc(this) { // from class: xdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            @Override // vpc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                sbc sbcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                kec kecVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jmc jmcVar = (jmc) obj2;
                        boolean z6 = kecVar.r;
                        int i3 = kecVar.e;
                        pk7 u1 = pk7.u1(i3);
                        long j8 = kecVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(j9));
                        TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(j8));
                        sbc sbcVar2 = pk7.u1(i3).j4;
                        ArrayList m = sbcVar2.m(j9);
                        boolean z7 = kecVar.n;
                        int i4 = eec.b;
                        ykc M = ykc.M(eec.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kecVar.f0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (tL_forumTopic.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jmcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((ykc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        jmcVar.L();
                                        z3 = false;
                                    }
                                    ykc M2 = ykc.M(eec.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = qi3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kecVar.f0;
                                    if (z7) {
                                        sbcVar = sbcVar2;
                                        j4 = qi3.n(tL_forumTopic.from_id);
                                    } else {
                                        sbcVar = sbcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    sbcVar2 = sbcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        sbc sbcVar3 = sbcVar2;
                        if (z3) {
                            jmcVar.L();
                        }
                        if (m != null && !m.isEmpty() && !sbcVar3.f(j9) && kecVar.w) {
                            ykc M3 = ykc.M(eec.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            ykc M4 = ykc.M(eec.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            ykc M5 = ykc.M(eec.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || moc.x(Z1)) {
                                ykc M6 = ykc.M(eec.class);
                                M6.d = -2;
                                M6.C = -2L;
                                M6.H = null;
                                arrayList.add(M6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = kecVar.f;
                        sbc sbcVar4 = pk7.u1(kecVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ho4.g(((ykc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        sbcVar4.x(arrayList3, j12);
                        sbcVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jmc jmcVar2 = (jmc) obj2;
                        boolean z9 = kecVar.n;
                        int i9 = kecVar.e;
                        pk7 u12 = pk7.u1(i9);
                        long j13 = kecVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = u12.M0(Long.valueOf(j14));
                        TLRPC.User Z12 = pk7.u1(i9).Z1(Long.valueOf(j13));
                        sbc sbcVar5 = pk7.u1(i9).j4;
                        ArrayList m2 = sbcVar5.m(j14);
                        boolean z10 = kecVar.r;
                        if (!z10) {
                            int i10 = iec.b;
                            ykc M7 = ykc.M(iec.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kecVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = Z12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        Z12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (kecVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    Z12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jmcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jmcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = iec.b;
                                    ykc M8 = ykc.M(iec.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = qi3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kecVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = qi3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    Z12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = Z12;
                        if (z5) {
                            jmcVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !sbcVar5.f(j14) && kecVar.w) {
                            int i13 = iec.b;
                            ykc M9 = ykc.M(iec.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            ykc M10 = ykc.M(iec.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            ykc M11 = ykc.M(iec.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || moc.x(user2)) {
                                int i14 = iec.b;
                                ykc M12 = ykc.M(iec.class);
                                M12.d = -2;
                                M12.C = -2L;
                                M12.H = null;
                                M12.r = false;
                                arrayList4.add(M12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        aecVar.g3.r = false;
        aecVar.setClipToPadding(false);
        aecVar.setClipChildren(false);
        viewGroup2.addView(aecVar, n6f.d(-1, -1.0f, xw7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        aecVar.l(new zdc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b5;
                boolean z3 = true;
                kec kecVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kecVar.U;
                        if (!z4 && kecVar.T && kecVar.d0 == null && !kecVar.W) {
                            if (!kecVar.d) {
                                kecVar.d = true;
                                kecVar.o(true);
                                break;
                            }
                        } else if ((r2 = kecVar.d0) != null) {
                            kecVar.a(z3);
                            break;
                        } else {
                            kecVar.a(z3);
                        }
                        break;
                    case 1:
                        aec aecVar2 = kecVar.K;
                        aecVar2.H1(false);
                        ydc ydcVar2 = kecVar.y;
                        ydcVar2.H1(false);
                        kecVar.N.a(false, true);
                        bm.Z3(aecVar2);
                        bm.Z3(ydcVar2);
                        break;
                    default:
                        kecVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b5;
                boolean z3 = true;
                kec kecVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kecVar.U;
                        if (!z4 && kecVar.T && kecVar.d0 == null && !kecVar.W) {
                            if (!kecVar.d) {
                                kecVar.d = true;
                                kecVar.o(true);
                                break;
                            }
                        } else if ((r2 = kecVar.d0) != null) {
                            kecVar.a(z3);
                            break;
                        } else {
                            kecVar.a(z3);
                        }
                        break;
                    case 1:
                        aec aecVar2 = kecVar.K;
                        aecVar2.H1(false);
                        ydc ydcVar2 = kecVar.y;
                        ydcVar2.H1(false);
                        kecVar.N.a(false, true);
                        bm.Z3(aecVar2);
                        bm.Z3(ydcVar2);
                        break;
                    default:
                        kecVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, n6f.e(44, 36, 51));
        viewGroup2.addView(g2, n6f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b6;
                boolean z3 = true;
                kec kecVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kecVar.U;
                        if (!z4 && kecVar.T && kecVar.d0 == null && !kecVar.W) {
                            if (!kecVar.d) {
                                kecVar.d = true;
                                kecVar.o(true);
                                break;
                            }
                        } else if ((r2 = kecVar.d0) != null) {
                            kecVar.a(z3);
                            break;
                        } else {
                            kecVar.a(z3);
                        }
                        break;
                    case 1:
                        aec aecVar2 = kecVar.K;
                        aecVar2.H1(false);
                        ydc ydcVar2 = kecVar.y;
                        ydcVar2.H1(false);
                        kecVar.N.a(false, true);
                        bm.Z3(aecVar2);
                        bm.Z3(ydcVar2);
                        break;
                    default:
                        kecVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: vdc
            public final /* synthetic */ kec b;

            {
                this.b = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
            
                r0 = false;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                byte b42 = b7;
                boolean z3 = true;
                kec kecVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kecVar.U;
                        if (!z4 && kecVar.T && kecVar.d0 == null && !kecVar.W) {
                            if (!kecVar.d) {
                                kecVar.d = true;
                                kecVar.o(true);
                                break;
                            }
                        } else if ((r2 = kecVar.d0) != null) {
                            kecVar.a(z3);
                            break;
                        } else {
                            kecVar.a(z3);
                        }
                        break;
                    case 1:
                        aec aecVar2 = kecVar.K;
                        aecVar2.H1(false);
                        ydc ydcVar2 = kecVar.y;
                        ydcVar2.H1(false);
                        kecVar.N.a(false, true);
                        bm.Z3(aecVar2);
                        bm.Z3(ydcVar2);
                        break;
                    default:
                        kecVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, n6f.e(44, 36, 51));
        viewGroup2.addView(g4, n6f.e(64, 48, 51));
        pk7.u1(i).j4.o(3, j2, false);
        SharedPreferences sharedPreferences = pk7.u1(i).a4;
        if (z && j47.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && j47.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
        this.T = z2;
        g2.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
        o(false);
        g.setImageResource(!this.T ? R.drawable.menu_sidebar_left : R.drawable.menu_sidebar_top);
        d(false);
        e();
        m();
        n();
    }

    public static ImageView g(Activity activity, int i, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setOnClickListener(onClickListener);
        bdf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = xw7.y5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = pk7.u1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            xw7.f(i2).n(this, i);
            xw7.f(i2).n(this, 2);
            return;
        }
        xw7.f(i2).b(this, i);
        xw7.f(i2).b(this, 2);
        sbc sbcVar = pk7.u1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = sbcVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        sbcVar.z(j3, true);
    }

    public final void a(boolean z) {
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.W) {
                this.d0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new wlb(this, (byte) 13));
        this.e0.addListener(new uma((byte) 8, this, z));
        this.e0.setInterpolator(bd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    public final void b() {
        int i = p0c.t6;
        k0c k0cVar = this.h;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.xi, k0cVar);
        int f = fp2.f(1.0f - this.V, u0, u02);
        int f2 = fp2.f(this.V, u0, u02);
        boolean z = this.a0;
        this.a0 = true;
        ImageView imageView = this.H;
        if (imageView != null && (!z || f != this.b0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.b0 = f;
        ImageView imageView2 = this.I;
        if (imageView2 != null && (!z || f2 != this.c0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.c0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.J;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.Q + this.R);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        ArrayList m = pk7.u1(this.e).j4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.y5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pk7.w5;
            if ((intValue & 512) > 0) {
                pk7.u1(this.e).j4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + bm.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + bm.M(50.0f)));
            this.P.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.J) {
            canvas.clipPath(this.O.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.P.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        mn0 mn0Var = this.N;
        float f = mn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - mn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float V1 = bm.V1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.Y1(h(gec.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.Y1(h(gec.a), -bm.M(43.0f), 0));
        }
    }

    public gec getCurrentTabsPosition() {
        return this.U ? gec.b : this.T ? gec.c : gec.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(gec gecVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (gecVar == gec.b) {
            return this.V * f;
        }
        if ((gecVar != gec.a || this.T) && !(gecVar == gec.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                ydc ydcVar = this.y;
                if (i >= ydcVar.getChildCount()) {
                    break;
                }
                ykc G = ydcVar.g3.G(RecyclerView.U(ydcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                aec aecVar = this.K;
                if (i2 >= aecVar.getChildCount()) {
                    break;
                }
                ykc G2 = aecVar.g3.G(RecyclerView.U(aecVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        sbc sbcVar = pk7.u1(this.e).j4;
        long j = this.f;
        if (sbcVar.f(-j)) {
            return;
        }
        sbcVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            vpc vpcVar = this.j0;
            if (vpcVar != null) {
                vpcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        vpc vpcVar2 = this.h0;
        if (vpcVar2 != null) {
            vpcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        zv1 zv1Var;
        TLRPC.Chat chat;
        final kec kecVar;
        kec kecVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final kec kecVar3;
        final g16 g16Var;
        String M02;
        int i4;
        int i5 = this.e;
        final pk7 u1 = pk7.u1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? u1.M0(Long.valueOf(-j)) : null;
        TLRPC.User Z1 = j > 0 ? u1.Z1(Long.valueOf(j)) : null;
        zv1 zv1Var2 = this.s;
        final g16 L = g16.L(zv1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (bf2.p0(M03)) {
            long n = qi3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            g16Var = L;
            g16Var.b(R.drawable.msg_clear, wi6.M0(2131752045, null), new zb9((Object) this, (Object) g16Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (bf2.p0(chat2) && bf2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = pk7.u1(i5).M0(Long.valueOf(j2));
            TLRPC.User Z12 = pk7.u1(i5).Z1(Long.valueOf(n));
            if (Z12 != null && bf2.w(2, M04)) {
                g16Var.b(R.drawable.msg_remove, wi6.M0(2131753712, null), null, false);
                c8 B = g16Var.B();
                B.setVisibility(8);
                pk7 u12 = pk7.u1(i5);
                jz5 jz5Var = new jz5(this, B, g16Var, j2, Z12, M04, (byte) 3);
                g16Var = g16Var;
                u12.K0(M04, Z12, jz5Var);
            }
            kecVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (bf2.y(15, chat3) || moc.x(Z1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751408;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751409;
                }
                String M05 = wi6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                zv1Var = zv1Var2;
                chat = chat3;
                kecVar = this;
                L.b(i6, M05, new Runnable(kecVar) { // from class: tdc
                    public final /* synthetic */ kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        kec kecVar4 = this.b;
                        switch (b4) {
                            case 0:
                                g16Var2.v();
                                u1.j4.u(-kecVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kecVar4.s);
                                break;
                            default:
                                g16Var2.v();
                                long j4 = kecVar4.f;
                                long j5 = tL_forumTopic3.id;
                                pk7 pk7Var = u1;
                                pk7Var.y3(j4, j5);
                                long j6 = kecVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                pk7Var.t3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                en7.a0(kecVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, wi6.M0(2131750661, null), new sdc(kecVar, b), false);
                }
            } else {
                kecVar = this;
                zv1Var = zv1Var2;
                chat = chat3;
            }
            if (bf2.y(15, chat) || moc.x(Z1)) {
                L.b(R.drawable.outline_profile_edit_24, wi6.M0(2131751172, null), new Runnable(kecVar) { // from class: udc
                    public final /* synthetic */ kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        switch (b4) {
                            case 0:
                                g16Var2.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = wi6.M0(2131748350, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(kecVar) { // from class: tdc
                    public final /* synthetic */ kec b;

                    {
                        this.b = kecVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        kec kecVar4 = this.b;
                        switch (b42) {
                            case 0:
                                g16Var2.v();
                                u1.j4.u(-kecVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kecVar4.s);
                                break;
                            default:
                                g16Var2.v();
                                long j4 = kecVar4.f;
                                long j5 = tL_forumTopic3.id;
                                pk7 pk7Var = u1;
                                pk7Var.y3(j4, j5);
                                long j6 = kecVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                pk7Var.t3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                en7.a0(kecVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                kecVar2 = kecVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                kecVar2 = kecVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = zv1Var.getCurrentAccount();
            k0c resourceProvider = zv1Var.getResourceProvider();
            long j5 = kecVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, zv1Var, resourceProvider);
            g16 M = L.M();
            M.b(R.drawable.msg_arrow_back, wi6.M0(2131753742, null), new mo1(L, b2), false);
            zv1 zv1Var3 = zv1Var;
            M.b(R.drawable.msg_tone_on, wi6.M0(2131744830, null), new uh7(L, currentAccount, j5, j4, M, zv1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, wi6.M0(2131747970, null), new rw6((Object) L, (Object) resourceProvider, currentAccount, (Object) ke2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, wi6.M0(2131747510, null), new e05((Object) L, j5, j4, (Object) zv1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, zv1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (u1.r2(kecVar2.f, tL_forumTopic2.id, null)) {
                M0 = wi6.M0(2131743326, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = wi6.M0(2131747976, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            kecVar3 = this;
            g16Var = L;
            g16Var.b(i7, M0, new y7b(kecVar3, u1, tL_forumTopic, L, M, (byte) 10), false);
            if (bf2.i(i5, chat4, tL_forumTopic) && !moc.w(Z1)) {
                if (tL_forumTopic.closed) {
                    M02 = wi6.M0(2131745673, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = wi6.M0(2131751995, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                g16Var.b(i4, M02, new Runnable(kecVar3) { // from class: udc
                    public final /* synthetic */ kec b;

                    {
                        this.b = kecVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = g16Var;
                        switch (b42) {
                            case 0:
                                g16Var2.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (bf2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                g16Var.b(R.drawable.msg_delete, wi6.J0(1, "DeleteTopics"), new Runnable(kecVar3) { // from class: udc
                    public final /* synthetic */ kec b;

                    {
                        this.b = kecVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        kec kecVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = g16Var;
                        switch (b42) {
                            case 0:
                                g16Var2.v();
                                kecVar4.s.presentFragment(yac.f0(-kecVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                pk7.u1(kecVar4.e).j4.A(tL_forumTopic3.id, -kecVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kec kecVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kecVar5.getContext());
                                String J0 = wi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kecVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = wi6.a0(null, null, 2131751454, pk7.u1(kecVar5.e).j4.g(-kecVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = wi6.M0(2131751453, null);
                                }
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new up1(kecVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), new cub((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof fec;
        k0c k0cVar = kecVar3.h;
        if (z2) {
            bec becVar = new bec();
            Paint paint = new Paint((int) r15);
            becVar.a = paint;
            becVar.b = new RectF();
            paint.setColor(p0c.u0(p0c.A8, k0cVar));
            g16Var.Z(becVar);
            g16Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            g16Var.Z(p0c.Z(bm.M(16.0f), p0c.u0(p0c.X5, k0cVar)));
            g16Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = p0c.u0(p0c.X5, k0cVar);
            float f = M2;
            float f2 = M3;
            float[] fArr = new float[8];
            fArr[0] = 0.0f;
            fArr[r15] = 0.0f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(u0);
            g16Var.Z(shapeDrawable);
        }
        g16Var.c0();
        return r15;
    }

    public final void m() {
        eq1 eq1Var = this.S;
        if (eq1Var != null) {
            eq1Var.run();
        }
        f();
        float h = h(gec.b);
        float Y1 = bm.Y1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = p0c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        k0c k0cVar = this.h;
        r1c.s(imageView, i, k0cVar, mode);
        r1c.s(this.G, i, k0cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        ydc ydcVar = this.y;
        boolean canScrollHorizontally = ydcVar.canScrollHorizontally(-1);
        ydcVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            ydcVar.B0(0);
        }
        aec aecVar = this.K;
        boolean canScrollVertically = aecVar.canScrollVertically(-1);
        aecVar.g3.O(true);
        if (!canScrollVertically) {
            aecVar.B0(0);
        }
        bm.g3(new sdc(this, b));
    }

    public final void o(boolean z) {
        this.b.a(!this.c || this.d, z);
    }

    @Override // nb4
    public final void o0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            pk7.u1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.f0 = j;
        ydc ydcVar = this.y;
        ydcVar.g3.O(true);
        ydcVar.invalidate();
        this.K.g3.O(true);
        jec jecVar = this.E;
        if (jecVar != null) {
            jecVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(vpc vpcVar) {
        this.j0 = vpcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(vpc vpcVar) {
        this.h0 = vpcVar;
    }

    public void setSideMenuBackgroundDrawable(qm0 qm0Var) {
        this.O = qm0Var;
        qm0Var.s(bm.M(16.0f));
        this.O.r(bm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.Q = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.R = f;
        this.J.setTranslationY(f);
        f();
        c();
        invalidate();
    }

    public void setTabsEnabled(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (!z) {
            a(false);
        }
        o(true);
    }

    public void setTopMenuBackgroundDrawable(qm0 qm0Var) {
        this.P = qm0Var;
        qm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        m();
    }
}
