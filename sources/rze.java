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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rze extends FrameLayout implements ax7, lc4, rle {
    public final qze H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final hze N;
    public long O;
    public long P;
    public final fo0 Q;
    public in0 R;
    public in0 S;
    public float T;
    public float U;
    public mq1 V;
    public boolean W;
    public final fo0 a;
    public boolean a0;
    public final fo0 b;
    public float b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public final int e;
    public int e0;
    public final long f;
    public int f0;
    public Boolean g0;
    public final ule h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public nbf k0;
    public Runnable l0;
    public nbf m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final yv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final fze y;

    /* JADX WARN: Type inference failed for: r3v10, types: [eze] */
    /* JADX WARN: Type inference failed for: r4v3, types: [eze] */
    public rze(Activity activity, yv1 yv1Var, int i, long j, boolean z, ule uleVar) {
        super(activity);
        ViewGroup viewGroup;
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 380L, true);
        this.b = new fo0(1, this, i63Var, 380L, false);
        this.Q = new fo0(0, new xye(this), i63Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = yv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = uleVar;
        long j2 = -j;
        this.n = qe2.p0(mk7.w1(i).O0(Long.valueOf(j2)));
        boolean x = faf.x(mk7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !zt6.y("topics_end_reached_", j2, t9f.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, euh.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, euh.d(64, -1.0f, ex7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        fze fzeVar = new fze(this, activity, i, new nbf(this) { // from class: eze
            public final /* synthetic */ rze b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                wwe wweVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                rze rzeVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z6 = rzeVar.r;
                        int i3 = rzeVar.e;
                        mk7 w1 = mk7.w1(i3);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b22 = mk7.w1(i3).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i3).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z7 = rzeVar.n;
                        int i4 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rzeVar.i0 == 0);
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            f8fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((v6f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        f8fVar.L();
                                        z3 = false;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z7) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        wwe wweVar3 = wweVar2;
                        if (z3) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b22)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zt6.g(((v6f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z9 = rzeVar.n;
                        int i9 = rzeVar.e;
                        mk7 w12 = mk7.w1(i9);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b23 = mk7.w1(i9).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i9).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z10 = rzeVar.r;
                        if (!z10) {
                            int i10 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rzeVar.i0 == 0);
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
                                k2d k2dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = k2dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = k2dVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            f8fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        f8fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = k2dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        k2d k2dVar2 = b23;
                        if (z5) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i13 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i14 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        }, new xye(this), new xye(this), uleVar);
        this.y = fzeVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        fzeVar.N1(new nbf(this) { // from class: eze
            public final /* synthetic */ rze b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                wwe wweVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                rze rzeVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z6 = rzeVar.r;
                        int i3 = rzeVar.e;
                        mk7 w1 = mk7.w1(i3);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b222 = mk7.w1(i3).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i3).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z7 = rzeVar.n;
                        int i4 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rzeVar.i0 == 0);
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            f8fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((v6f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        f8fVar.L();
                                        z3 = false;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z7) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        wwe wweVar3 = wweVar2;
                        if (z3) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b222)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zt6.g(((v6f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z9 = rzeVar.n;
                        int i9 = rzeVar.e;
                        mk7 w12 = mk7.w1(i9);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b23 = mk7.w1(i9).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i9).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z10 = rzeVar.r;
                        if (!z10) {
                            int i10 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rzeVar.i0 == 0);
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
                                k2d k2dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = k2dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = k2dVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            f8fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        f8fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = k2dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        k2d k2dVar2 = b23;
                        if (z5) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i13 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i14 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        fzeVar.setWillNotDraw(false);
        fzeVar.j3.r = false;
        fzeVar.getContext();
        jh2 jh2Var = new jh2((ViewGroup) fzeVar, (byte) 8);
        fzeVar.i3 = jh2Var;
        fzeVar.setLayoutManager(jh2Var);
        frameLayout.addView(fzeVar, euh.d(-1, -1.0f, ex7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        fzeVar.l(new gze(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            qze qzeVar = new qze(i, uleVar, activity);
            this.H = qzeVar;
            qzeVar.c(true, false, this.i0 == 0);
            qzeVar.setOnClickListener(new View.OnClickListener(this) { // from class: bze
                public final /* synthetic */ rze b;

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
                    rze rzeVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = rzeVar.a0;
                            if (!z4 && rzeVar.W && rzeVar.g0 == null && !rzeVar.c0) {
                                if (!rzeVar.d) {
                                    rzeVar.d = true;
                                    rzeVar.o(true);
                                    break;
                                }
                            } else if ((r2 = rzeVar.g0) != null) {
                                rzeVar.a(z3);
                                break;
                            } else {
                                rzeVar.a(z3);
                            }
                            break;
                        case 1:
                            hze hzeVar = rzeVar.N;
                            hzeVar.I1(false);
                            fze fzeVar2 = rzeVar.y;
                            fzeVar2.I1(false);
                            rzeVar.Q.a(false, true);
                            nm.a4(hzeVar);
                            nm.a4(fzeVar2);
                            break;
                        default:
                            rzeVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(qzeVar, euh.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        hze hzeVar = new hze(activity, i, new nbf(this) { // from class: eze
            public final /* synthetic */ rze b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                wwe wweVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                rze rzeVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z6 = rzeVar.r;
                        int i3 = rzeVar.e;
                        mk7 w1 = mk7.w1(i3);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b222 = mk7.w1(i3).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i3).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z7 = rzeVar.n;
                        int i4 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rzeVar.i0 == 0);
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            f8fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((v6f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        f8fVar.L();
                                        z3 = false;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z7) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        wwe wweVar3 = wweVar2;
                        if (z3) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b222)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zt6.g(((v6f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z9 = rzeVar.n;
                        int i9 = rzeVar.e;
                        mk7 w12 = mk7.w1(i9);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b23 = mk7.w1(i9).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i9).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z10 = rzeVar.r;
                        if (!z10) {
                            int i10 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rzeVar.i0 == 0);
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
                                k2d k2dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = k2dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = k2dVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            f8fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        f8fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = k2dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        k2d k2dVar2 = b23;
                        if (z5) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i13 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i14 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        }, new xye(this), new xye(this), uleVar);
        this.N = hzeVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        hzeVar.N1(new nbf(this) { // from class: eze
            public final /* synthetic */ rze b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                wwe wweVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                rze rzeVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        boolean z6 = rzeVar.r;
                        int i3 = rzeVar.e;
                        mk7 w1 = mk7.w1(i3);
                        long j8 = rzeVar.f;
                        long j9 = -j8;
                        bxb O0 = w1.O0(Long.valueOf(j9));
                        k2d b222 = mk7.w1(i3).b2(Long.valueOf(j8));
                        wwe wweVar2 = mk7.w1(i3).m4;
                        ArrayList m = wweVar2.m(j9);
                        boolean z7 = rzeVar.n;
                        int i4 = lze.b;
                        v6f M = v6f.M(lze.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rzeVar.i0 == 0);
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
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            f8fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((v6f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        f8fVar.L();
                                        z3 = false;
                                    }
                                    v6f M2 = v6f.M(lze.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rzeVar.i0;
                                    if (z7) {
                                        wweVar = wweVar2;
                                        j4 = gj3.n(tL_forumTopic.from_id);
                                    } else {
                                        wweVar = wweVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    wweVar2 = wweVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        wwe wweVar3 = wweVar2;
                        if (z3) {
                            f8fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !wweVar3.f(j9) && rzeVar.w) {
                            v6f M3 = v6f.M(lze.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            v6f M4 = v6f.M(lze.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            v6f M5 = v6f.M(lze.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && qe2.w(15, O0)) || faf.x(b222)) {
                                v6f M6 = v6f.M(lze.class);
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
                        long j11 = rzeVar.f;
                        wwe wweVar4 = mk7.w1(rzeVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = zt6.g(((v6f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        wweVar4.x(arrayList3, j12);
                        wweVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        f8f f8fVar2 = (f8f) obj2;
                        boolean z9 = rzeVar.n;
                        int i9 = rzeVar.e;
                        mk7 w12 = mk7.w1(i9);
                        long j13 = rzeVar.f;
                        long j14 = -j13;
                        bxb O02 = w12.O0(Long.valueOf(j14));
                        k2d b23 = mk7.w1(i9).b2(Long.valueOf(j13));
                        wwe wweVar5 = mk7.w1(i9).m4;
                        ArrayList m2 = wweVar5.m(j14);
                        boolean z10 = rzeVar.r;
                        if (!z10) {
                            int i10 = pze.b;
                            v6f M7 = v6f.M(pze.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rzeVar.i0 == 0);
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
                                k2d k2dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = k2dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rzeVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = k2dVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            f8fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        f8fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pze.b;
                                    v6f M8 = v6f.M(pze.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rzeVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = k2dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        k2d k2dVar2 = b23;
                        if (z5) {
                            f8fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !wweVar5.f(j14) && rzeVar.w) {
                            int i13 = pze.b;
                            v6f M9 = v6f.M(pze.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            v6f M10 = v6f.M(pze.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            v6f M11 = v6f.M(pze.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && qe2.w(15, O02)) || faf.x(k2dVar2)) {
                                int i14 = pze.b;
                                v6f M12 = v6f.M(pze.class);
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
        hzeVar.j3.r = false;
        hzeVar.setClipToPadding(false);
        hzeVar.setClipChildren(false);
        viewGroup2.addView(hzeVar, euh.d(-1, -1.0f, ex7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        hzeVar.l(new gze(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: bze
            public final /* synthetic */ rze b;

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
                rze rzeVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rzeVar.a0;
                        if (!z4 && rzeVar.W && rzeVar.g0 == null && !rzeVar.c0) {
                            if (!rzeVar.d) {
                                rzeVar.d = true;
                                rzeVar.o(true);
                                break;
                            }
                        } else if ((r2 = rzeVar.g0) != null) {
                            rzeVar.a(z3);
                            break;
                        } else {
                            rzeVar.a(z3);
                        }
                        break;
                    case 1:
                        hze hzeVar2 = rzeVar.N;
                        hzeVar2.I1(false);
                        fze fzeVar2 = rzeVar.y;
                        fzeVar2.I1(false);
                        rzeVar.Q.a(false, true);
                        nm.a4(hzeVar2);
                        nm.a4(fzeVar2);
                        break;
                    default:
                        rzeVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: bze
            public final /* synthetic */ rze b;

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
                rze rzeVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rzeVar.a0;
                        if (!z4 && rzeVar.W && rzeVar.g0 == null && !rzeVar.c0) {
                            if (!rzeVar.d) {
                                rzeVar.d = true;
                                rzeVar.o(true);
                                break;
                            }
                        } else if ((r2 = rzeVar.g0) != null) {
                            rzeVar.a(z3);
                            break;
                        } else {
                            rzeVar.a(z3);
                        }
                        break;
                    case 1:
                        hze hzeVar2 = rzeVar.N;
                        hzeVar2.I1(false);
                        fze fzeVar2 = rzeVar.y;
                        fzeVar2.I1(false);
                        rzeVar.Q.a(false, true);
                        nm.a4(hzeVar2);
                        nm.a4(fzeVar2);
                        break;
                    default:
                        rzeVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, euh.e(44, 36, 51));
        viewGroup2.addView(g2, euh.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: bze
            public final /* synthetic */ rze b;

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
                rze rzeVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rzeVar.a0;
                        if (!z4 && rzeVar.W && rzeVar.g0 == null && !rzeVar.c0) {
                            if (!rzeVar.d) {
                                rzeVar.d = true;
                                rzeVar.o(true);
                                break;
                            }
                        } else if ((r2 = rzeVar.g0) != null) {
                            rzeVar.a(z3);
                            break;
                        } else {
                            rzeVar.a(z3);
                        }
                        break;
                    case 1:
                        hze hzeVar2 = rzeVar.N;
                        hzeVar2.I1(false);
                        fze fzeVar2 = rzeVar.y;
                        fzeVar2.I1(false);
                        rzeVar.Q.a(false, true);
                        nm.a4(hzeVar2);
                        nm.a4(fzeVar2);
                        break;
                    default:
                        rzeVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: bze
            public final /* synthetic */ rze b;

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
                rze rzeVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rzeVar.a0;
                        if (!z4 && rzeVar.W && rzeVar.g0 == null && !rzeVar.c0) {
                            if (!rzeVar.d) {
                                rzeVar.d = true;
                                rzeVar.o(true);
                                break;
                            }
                        } else if ((r2 = rzeVar.g0) != null) {
                            rzeVar.a(z3);
                            break;
                        } else {
                            rzeVar.a(z3);
                        }
                        break;
                    case 1:
                        hze hzeVar2 = rzeVar.N;
                        hzeVar2.I1(false);
                        fze fzeVar2 = rzeVar.y;
                        fzeVar2.I1(false);
                        rzeVar.Q.a(false, true);
                        nm.a4(hzeVar2);
                        nm.a4(fzeVar2);
                        break;
                    default:
                        rzeVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, euh.e(44, 36, 51));
        viewGroup2.addView(g4, euh.e(64, 48, 51));
        mk7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        if (z && zt6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && zt6.y("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
        this.W = z2;
        g2.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
        o(false);
        g.setImageResource(!this.W ? R.drawable.menu_sidebar_left : R.drawable.menu_sidebar_top);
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
        u0i.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = ex7.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = mk7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            ex7.f(i2).n(this, i);
            ex7.f(i2).n(this, 2);
            return;
        }
        ex7.f(i2).b(this, i);
        ex7.f(i2).b(this, 2);
        wwe wweVar = mk7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = wweVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        wweVar.z(j3, true);
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        m();
    }

    @Override // lc4
    public final void V(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            mk7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void a(boolean z) {
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            if (this.c0) {
                this.g0 = Boolean.valueOf(z);
                return;
            }
        }
        if (!z) {
            this.W = !this.W;
        }
        this.a0 = z;
        this.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new jib(this, (byte) 16));
        this.h0.addListener(new uqa(this, z, (byte) 7));
        this.h0.setInterpolator(rc2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t6));
    }

    public final void b() {
        int i = yle.t6;
        ule uleVar = this.h;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.xi, uleVar);
        int f = so2.f(1.0f - this.b0, u0, u02);
        int f2 = so2.f(this.b0, u0, u02);
        boolean z = this.d0;
        this.d0 = true;
        ImageView imageView = this.K;
        if (imageView != null && (!z || f != this.e0)) {
            imageView.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        }
        this.e0 = f;
        ImageView imageView2 = this.L;
        if (imageView2 != null && (!z || f2 != this.f0)) {
            imageView2.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        this.f0 = f2;
    }

    public final void c() {
        FrameLayout frameLayout = this.M;
        int paddingBottom = frameLayout.getPaddingBottom();
        int round = Math.round(this.T + this.U);
        if (paddingBottom == round) {
            return;
        }
        frameLayout.setPadding(0, 0, 0, round);
    }

    public final void d(boolean z) {
        ArrayList m = mk7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = mk7.A5;
            if ((intValue & 512) > 0) {
                mk7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + nm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + nm.M(50.0f)));
            this.S.draw(canvas);
        }
        canvas.save();
        canvas.clipRect(0, 0, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        if (view == this.M) {
            canvas.clipPath(this.R.m());
        }
        if (view == this.x) {
            canvas.clipPath(this.S.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        fo0 fo0Var = this.Q;
        float f = fo0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(nm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(nm.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(nm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(nm.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - fo0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(nm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(nm.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(nm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(nm.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float V1 = nm.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - nm.M(50.0f)) - this.T) + nm.Y1(h(nze.c), nm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + nm.Y1(h(nze.a), -nm.M(43.0f), 0));
        }
    }

    public nze getCurrentTabsPosition() {
        return this.a0 ? nze.b : this.W ? nze.c : nze.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(nze nzeVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (nzeVar == nze.b) {
            return this.b0 * f;
        }
        if ((nzeVar != nze.a || this.W) && !(nzeVar == nze.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                fze fzeVar = this.y;
                if (i >= fzeVar.getChildCount()) {
                    break;
                }
                v6f G = fzeVar.j3.G(RecyclerView.U(fzeVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                hze hzeVar = this.N;
                if (i2 >= hzeVar.getChildCount()) {
                    break;
                }
                v6f G2 = hzeVar.j3.G(RecyclerView.U(hzeVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        wwe wweVar = mk7.w1(this.e).m4;
        long j = this.f;
        if (wweVar.f(-j)) {
            return;
        }
        wweVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            nbf nbfVar = this.m0;
            if (nbfVar != null) {
                nbfVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        nbf nbfVar2 = this.k0;
        if (nbfVar2 != null) {
            nbfVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        yv1 yv1Var;
        bxb bxbVar;
        final rze rzeVar;
        rze rzeVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final rze rzeVar3;
        final h16 h16Var;
        String M02;
        int i4;
        int i5 = this.e;
        final mk7 w1 = mk7.w1(i5);
        long j = this.f;
        bxb O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        k2d b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        yv1 yv1Var2 = this.s;
        final h16 L = h16.L(yv1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (qe2.p0(O0)) {
            long n = gj3.n(tL_forumTopic.from_id);
            if (n == 0 || !qe2.A(i5, O0, 24)) {
                return false;
            }
            bxb bxbVar2 = O0;
            h16Var = L;
            h16Var.b(R.drawable.msg_clear, fj6.M0(2131752012, null), new hb9((Object) this, (Object) h16Var, n, (Object) bxbVar2, (byte) 17), false);
            long j2 = bxbVar2.id;
            if (qe2.p0(bxbVar2) && qe2.A(i5, bxbVar2, 24)) {
                long j3 = bxbVar2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            bxb O02 = mk7.w1(i5).O0(Long.valueOf(j2));
            k2d b22 = mk7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && qe2.w(2, O02)) {
                h16Var.b(R.drawable.msg_remove, fj6.M0(2131753680, null), null, false);
                a8 B = h16Var.B();
                B.setVisibility(8);
                mk7 w12 = mk7.w1(i5);
                pz5 pz5Var = new pz5(this, B, h16Var, j2, b22, O02, (byte) 3);
                h16Var = h16Var;
                w12.M0(O02, b22, pz5Var);
            }
            rzeVar3 = this;
            r15 = 1;
        } else {
            bxb bxbVar3 = O0;
            if (qe2.y(15, bxbVar3) || faf.x(b2)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = fj6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                yv1Var = yv1Var2;
                bxbVar = bxbVar3;
                rzeVar = this;
                L.b(i6, M03, new Runnable(rzeVar) { // from class: zye
                    public final /* synthetic */ rze b;

                    {
                        this.b = rzeVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var2 = L;
                        rze rzeVar4 = this.b;
                        switch (b5) {
                            case 0:
                                h16Var2.v();
                                w1.m4.u(-rzeVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rzeVar4.s);
                                break;
                            default:
                                h16Var2.v();
                                long j4 = rzeVar4.f;
                                long j5 = tL_forumTopic3.id;
                                mk7 mk7Var = w1;
                                mk7Var.z3(j4, j5);
                                long j6 = rzeVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                mk7Var.u3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                cn7.c0(rzeVar4.e).l2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, fj6.M0(2131750628, null), new yye(rzeVar, b), false);
                }
            } else {
                rzeVar = this;
                yv1Var = yv1Var2;
                bxbVar = bxbVar3;
            }
            if (qe2.y(15, bxbVar) || faf.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, fj6.M0(2131751139, null), new Runnable(rzeVar) { // from class: aze
                    public final /* synthetic */ rze b;

                    {
                        this.b = rzeVar;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String, ule] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5;
                        ?? r152;
                        byte b6 = b3;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var2 = L;
                        switch (b6) {
                            case 0:
                                h16Var2.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                h16Var2.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                h16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b5 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b5 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j4, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b5));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = fj6.M0(2131748287, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(rzeVar) { // from class: zye
                    public final /* synthetic */ rze b;

                    {
                        this.b = rzeVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var2 = L;
                        rze rzeVar4 = this.b;
                        switch (b52) {
                            case 0:
                                h16Var2.v();
                                w1.m4.u(-rzeVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rzeVar4.s);
                                break;
                            default:
                                h16Var2.v();
                                long j4 = rzeVar4.f;
                                long j5 = tL_forumTopic3.id;
                                mk7 mk7Var = w1;
                                mk7Var.z3(j4, j5);
                                long j6 = rzeVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                mk7Var.u3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                cn7.c0(rzeVar4.e).l2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                rzeVar2 = rzeVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                rzeVar2 = rzeVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = yv1Var.getCurrentAccount();
            ule resourceProvider = yv1Var.getResourceProvider();
            long j5 = rzeVar2.f;
            be2 be2Var = new be2(L, currentAccount, j5, j4, yv1Var, resourceProvider);
            h16 M = L.M();
            M.b(R.drawable.msg_arrow_back, fj6.M0(2131753710, null), new hp1(L, b3), false);
            yv1 yv1Var3 = yv1Var;
            M.b(R.drawable.msg_tone_on, fj6.M0(2131744769, null), new uh7(L, currentAccount, j5, j4, M, yv1Var3, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, fj6.M0(2131747909, null), new ww6((Object) L, (Object) resourceProvider, currentAccount, (Object) be2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, fj6.M0(2131747449, null), new a15((Object) L, j5, j4, (Object) yv1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new ce2(L, currentAccount, j5, j4, yv1Var3, resourceProvider), false);
            new de2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(rzeVar2.f, tL_forumTopic2.id, null)) {
                M0 = fj6.M0(2131743264, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = fj6.M0(2131747915, null);
                i3 = R.drawable.msg_mute;
            }
            bxb bxbVar4 = bxbVar;
            int i7 = i3;
            rzeVar3 = this;
            h16Var = L;
            h16Var.b(i7, M0, new g6b(rzeVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (qe2.i(i5, bxbVar4, tL_forumTopic) && !faf.w(b2)) {
                if (tL_forumTopic.closed) {
                    M02 = fj6.M0(2131745612, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = fj6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                h16Var.b(i4, M02, new Runnable(rzeVar3) { // from class: aze
                    public final /* synthetic */ rze b;

                    {
                        this.b = rzeVar3;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String, ule] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52;
                        ?? r152;
                        byte b62 = b6;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var2 = h16Var;
                        switch (b62) {
                            case 0:
                                h16Var2.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                h16Var2.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                h16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b52 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b52 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b52));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (qe2.e(i5, bxbVar4, tL_forumTopic)) {
                final byte b7 = 2;
                h16Var.b(R.drawable.msg_delete, fj6.J0(1, "DeleteTopics"), new Runnable(rzeVar3) { // from class: aze
                    public final /* synthetic */ rze b;

                    {
                        this.b = rzeVar3;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String, ule] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52;
                        ?? r152;
                        byte b62 = b7;
                        rze rzeVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        h16 h16Var2 = h16Var;
                        switch (b62) {
                            case 0:
                                h16Var2.v();
                                rzeVar4.s.presentFragment(cwe.n0(-rzeVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                h16Var2.v();
                                mk7.w1(rzeVar4.e).m4.A(tL_forumTopic3.id, -rzeVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                h16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                rze rzeVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rzeVar5.getContext());
                                String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rzeVar5.i0;
                                if (hashSet.size() == 1) {
                                    b52 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.a0(null, null, 2131751421, mk7.w1(rzeVar5.e).m4.g(-rzeVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b52 = 0;
                                    r152 = 0;
                                    zeVar.X = fj6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(fj6.M0(2131751521, r152), new cq1(rzeVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(fj6.M0(2131752532, r152), new cze(b52));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof mze;
        ule uleVar = rzeVar3.h;
        if (z2) {
            ize izeVar = new ize();
            Paint paint = new Paint((int) r15);
            izeVar.a = paint;
            izeVar.b = new RectF();
            paint.setColor(yle.u0(yle.A8, uleVar));
            h16Var.Z(izeVar);
            h16Var.d0(nm.M(16.0f), 0.0f);
        } else if (z) {
            h16Var.Z(yle.Z(nm.M(16.0f), yle.u0(yle.X5, uleVar)));
            h16Var.Y(5);
        } else {
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            int u0 = yle.u0(yle.X5, uleVar);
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
            h16Var.Z(shapeDrawable);
        }
        h16Var.c0();
        return r15;
    }

    public final void m() {
        mq1 mq1Var = this.V;
        if (mq1Var != null) {
            mq1Var.run();
        }
        f();
        float h = h(nze.b);
        float Y1 = nm.Y1(h, -nm.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = yle.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        ule uleVar = this.h;
        ane.s(imageView, i, uleVar, mode);
        ane.s(this.J, i, uleVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        fze fzeVar = this.y;
        boolean canScrollHorizontally = fzeVar.canScrollHorizontally(-1);
        fzeVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            fzeVar.B0(0);
        }
        hze hzeVar = this.N;
        boolean canScrollVertically = hzeVar.canScrollVertically(-1);
        hzeVar.j3.O(true);
        if (!canScrollVertically) {
            hzeVar.B0(0);
        }
        nm.h3(new yye(this, b));
    }

    public final void o(boolean z) {
        this.b.a(!this.c || this.d, z);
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
        if (this.n0 != z) {
            this.n0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.i0 = j;
        fze fzeVar = this.y;
        fzeVar.j3.O(true);
        fzeVar.invalidate();
        this.N.j3.O(true);
        qze qzeVar = this.H;
        if (qzeVar != null) {
            qzeVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(nbf nbfVar) {
        this.m0 = nbfVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(nbf nbfVar) {
        this.k0 = nbfVar;
    }

    public void setSideMenuBackgroundDrawable(in0 in0Var) {
        this.R = in0Var;
        in0Var.s(nm.M(16.0f));
        this.R.r(nm.M(7.0f));
    }

    public void setSideMenuBackgroundMarginBottom(float f) {
        this.T = f;
        f();
        c();
        invalidate();
    }

    public void setSideMenuBackgroundMarginTop(float f) {
        this.U = f;
        this.M.setTranslationY(f);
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

    public void setTopMenuBackgroundDrawable(in0 in0Var) {
        this.S = in0Var;
        in0Var.s(nm.M(18.0f));
        this.S.r(nm.M(7.0f));
    }

    @Override // rle
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
