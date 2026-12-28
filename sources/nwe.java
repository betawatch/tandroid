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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nwe extends FrameLayout implements uv7, kc4, tie {
    public final mwe H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final cwe N;
    public long O;
    public long P;
    public final fo0 Q;
    public in0 R;
    public in0 S;
    public float T;
    public float U;
    public kq1 V;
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
    public final wie h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public w7f k0;
    public Runnable l0;
    public w7f m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final yv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final awe y;

    /* JADX WARN: Type inference failed for: r3v10, types: [zve] */
    /* JADX WARN: Type inference failed for: r4v3, types: [zve] */
    public nwe(Activity activity, yv1 yv1Var, int i, long j, boolean z, wie wieVar) {
        super(activity);
        ViewGroup viewGroup;
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, true);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.Q = new fo0(0, new tve(this), h63Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = yv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = wieVar;
        long j2 = -j;
        this.n = pe2.p0(gj7.w1(i).O0(Long.valueOf(j2)));
        boolean x = n6f.x(gj7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !ss6.y("topics_end_reached_", j2, b6f.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, nqh.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, nqh.d(64, -1.0f, yv7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        awe aweVar = new awe(this, activity, i, new w7f(this) { // from class: zve
            public final /* synthetic */ nwe b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                tte tteVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                nwe nweVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z6 = nweVar.r;
                        int i3 = nweVar.e;
                        gj7 w1 = gj7.w1(i3);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b22 = gj7.w1(i3).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i3).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z7 = nweVar.n;
                        int i4 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(nweVar.i0 == 0);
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            o4fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((d3f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        o4fVar.L();
                                        z3 = false;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z7) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        tte tteVar3 = tteVar2;
                        if (z3) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b22)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ss6.g(((d3f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z9 = nweVar.n;
                        int i9 = nweVar.e;
                        gj7 w12 = gj7.w1(i9);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b23 = gj7.w1(i9).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i9).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z10 = nweVar.r;
                        if (!z10) {
                            int i10 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(nweVar.i0 == 0);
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
                                qzc qzcVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = qzcVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = qzcVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            o4fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        o4fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = qzcVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        qzc qzcVar2 = b23;
                        if (z5) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i13 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i14 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        }, new tve(this), new tve(this), wieVar);
        this.y = aweVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        aweVar.N1(new w7f(this) { // from class: zve
            public final /* synthetic */ nwe b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                tte tteVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                nwe nweVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z6 = nweVar.r;
                        int i3 = nweVar.e;
                        gj7 w1 = gj7.w1(i3);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b222 = gj7.w1(i3).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i3).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z7 = nweVar.n;
                        int i4 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(nweVar.i0 == 0);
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            o4fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((d3f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        o4fVar.L();
                                        z3 = false;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z7) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        tte tteVar3 = tteVar2;
                        if (z3) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b222)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ss6.g(((d3f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z9 = nweVar.n;
                        int i9 = nweVar.e;
                        gj7 w12 = gj7.w1(i9);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b23 = gj7.w1(i9).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i9).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z10 = nweVar.r;
                        if (!z10) {
                            int i10 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(nweVar.i0 == 0);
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
                                qzc qzcVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = qzcVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = qzcVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            o4fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        o4fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = qzcVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        qzc qzcVar2 = b23;
                        if (z5) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i13 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i14 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        aweVar.setWillNotDraw(false);
        aweVar.j3.r = false;
        aweVar.getContext();
        ih2 ih2Var = new ih2((ViewGroup) aweVar, (byte) 8);
        aweVar.i3 = ih2Var;
        aweVar.setLayoutManager(ih2Var);
        frameLayout.addView(aweVar, nqh.d(-1, -1.0f, yv7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        aweVar.l(new bwe(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            mwe mweVar = new mwe(i, wieVar, activity);
            this.H = mweVar;
            mweVar.c(true, false, this.i0 == 0);
            mweVar.setOnClickListener(new View.OnClickListener(this) { // from class: xve
                public final /* synthetic */ nwe b;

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
                    nwe nweVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = nweVar.a0;
                            if (!z4 && nweVar.W && nweVar.g0 == null && !nweVar.c0) {
                                if (!nweVar.d) {
                                    nweVar.d = true;
                                    nweVar.o(true);
                                    break;
                                }
                            } else if ((r2 = nweVar.g0) != null) {
                                nweVar.a(z3);
                                break;
                            } else {
                                nweVar.a(z3);
                            }
                            break;
                        case 1:
                            cwe cweVar = nweVar.N;
                            cweVar.I1(false);
                            awe aweVar2 = nweVar.y;
                            aweVar2.I1(false);
                            nweVar.Q.a(false, true);
                            nm.a4(cweVar);
                            nm.a4(aweVar2);
                            break;
                        default:
                            nweVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(mweVar, nqh.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        cwe cweVar = new cwe(activity, i, new w7f(this) { // from class: zve
            public final /* synthetic */ nwe b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                tte tteVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                nwe nweVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z6 = nweVar.r;
                        int i3 = nweVar.e;
                        gj7 w1 = gj7.w1(i3);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b222 = gj7.w1(i3).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i3).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z7 = nweVar.n;
                        int i4 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(nweVar.i0 == 0);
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            o4fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((d3f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        o4fVar.L();
                                        z3 = false;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z7) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        tte tteVar3 = tteVar2;
                        if (z3) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b222)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ss6.g(((d3f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z9 = nweVar.n;
                        int i9 = nweVar.e;
                        gj7 w12 = gj7.w1(i9);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b23 = gj7.w1(i9).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i9).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z10 = nweVar.r;
                        if (!z10) {
                            int i10 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(nweVar.i0 == 0);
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
                                qzc qzcVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = qzcVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = qzcVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            o4fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        o4fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = qzcVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        qzc qzcVar2 = b23;
                        if (z5) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i13 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i14 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        }, new tve(this), new tve(this), wieVar);
        this.N = cweVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        cweVar.N1(new w7f(this) { // from class: zve
            public final /* synthetic */ nwe b;

            {
                this.b = this;
            }

            @Override // w7f
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                tte tteVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                nwe nweVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        boolean z6 = nweVar.r;
                        int i3 = nweVar.e;
                        gj7 w1 = gj7.w1(i3);
                        long j8 = nweVar.f;
                        long j9 = -j8;
                        tub O0 = w1.O0(Long.valueOf(j9));
                        qzc b222 = gj7.w1(i3).b2(Long.valueOf(j8));
                        tte tteVar2 = gj7.w1(i3).m4;
                        ArrayList m = tteVar2.m(j9);
                        boolean z7 = nweVar.n;
                        int i4 = hwe.b;
                        d3f M = d3f.M(hwe.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(nweVar.i0 == 0);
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
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            o4fVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((d3f) h50.g(1, arrayList)).z |= 8;
                                        }
                                        o4fVar.L();
                                        z3 = false;
                                    }
                                    d3f M2 = d3f.M(hwe.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = fj3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = nweVar.i0;
                                    if (z7) {
                                        tteVar = tteVar2;
                                        j4 = fj3.n(tL_forumTopic.from_id);
                                    } else {
                                        tteVar = tteVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    tteVar2 = tteVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        tte tteVar3 = tteVar2;
                        if (z3) {
                            o4fVar.L();
                        }
                        if (m != null && !m.isEmpty() && !tteVar3.f(j9) && nweVar.w) {
                            d3f M3 = d3f.M(hwe.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            d3f M4 = d3f.M(hwe.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            d3f M5 = d3f.M(hwe.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && pe2.w(15, O0)) || n6f.x(b222)) {
                                d3f M6 = d3f.M(hwe.class);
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
                        long j11 = nweVar.f;
                        tte tteVar4 = gj7.w1(nweVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ss6.g(((d3f) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        tteVar4.x(arrayList3, j12);
                        tteVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        o4f o4fVar2 = (o4f) obj2;
                        boolean z9 = nweVar.n;
                        int i9 = nweVar.e;
                        gj7 w12 = gj7.w1(i9);
                        long j13 = nweVar.f;
                        long j14 = -j13;
                        tub O02 = w12.O0(Long.valueOf(j14));
                        qzc b23 = gj7.w1(i9).b2(Long.valueOf(j13));
                        tte tteVar5 = gj7.w1(i9).m4;
                        ArrayList m2 = tteVar5.m(j14);
                        boolean z10 = nweVar.r;
                        if (!z10) {
                            int i10 = lwe.b;
                            d3f M7 = d3f.M(lwe.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(nweVar.i0 == 0);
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
                                qzc qzcVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = qzcVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (nweVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = qzcVar;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            o4fVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        o4fVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = lwe.b;
                                    d3f M8 = d3f.M(lwe.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = fj3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = nweVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fj3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = qzcVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        qzc qzcVar2 = b23;
                        if (z5) {
                            o4fVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !tteVar5.f(j14) && nweVar.w) {
                            int i13 = lwe.b;
                            d3f M9 = d3f.M(lwe.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            d3f M10 = d3f.M(lwe.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            d3f M11 = d3f.M(lwe.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && pe2.w(15, O02)) || n6f.x(qzcVar2)) {
                                int i14 = lwe.b;
                                d3f M12 = d3f.M(lwe.class);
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
        cweVar.j3.r = false;
        cweVar.setClipToPadding(false);
        cweVar.setClipChildren(false);
        viewGroup2.addView(cweVar, nqh.d(-1, -1.0f, yv7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        cweVar.l(new bwe(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: xve
            public final /* synthetic */ nwe b;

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
                nwe nweVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = nweVar.a0;
                        if (!z4 && nweVar.W && nweVar.g0 == null && !nweVar.c0) {
                            if (!nweVar.d) {
                                nweVar.d = true;
                                nweVar.o(true);
                                break;
                            }
                        } else if ((r2 = nweVar.g0) != null) {
                            nweVar.a(z3);
                            break;
                        } else {
                            nweVar.a(z3);
                        }
                        break;
                    case 1:
                        cwe cweVar2 = nweVar.N;
                        cweVar2.I1(false);
                        awe aweVar2 = nweVar.y;
                        aweVar2.I1(false);
                        nweVar.Q.a(false, true);
                        nm.a4(cweVar2);
                        nm.a4(aweVar2);
                        break;
                    default:
                        nweVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: xve
            public final /* synthetic */ nwe b;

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
                nwe nweVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = nweVar.a0;
                        if (!z4 && nweVar.W && nweVar.g0 == null && !nweVar.c0) {
                            if (!nweVar.d) {
                                nweVar.d = true;
                                nweVar.o(true);
                                break;
                            }
                        } else if ((r2 = nweVar.g0) != null) {
                            nweVar.a(z3);
                            break;
                        } else {
                            nweVar.a(z3);
                        }
                        break;
                    case 1:
                        cwe cweVar2 = nweVar.N;
                        cweVar2.I1(false);
                        awe aweVar2 = nweVar.y;
                        aweVar2.I1(false);
                        nweVar.Q.a(false, true);
                        nm.a4(cweVar2);
                        nm.a4(aweVar2);
                        break;
                    default:
                        nweVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, nqh.e(44, 36, 51));
        viewGroup2.addView(g2, nqh.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: xve
            public final /* synthetic */ nwe b;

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
                nwe nweVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = nweVar.a0;
                        if (!z4 && nweVar.W && nweVar.g0 == null && !nweVar.c0) {
                            if (!nweVar.d) {
                                nweVar.d = true;
                                nweVar.o(true);
                                break;
                            }
                        } else if ((r2 = nweVar.g0) != null) {
                            nweVar.a(z3);
                            break;
                        } else {
                            nweVar.a(z3);
                        }
                        break;
                    case 1:
                        cwe cweVar2 = nweVar.N;
                        cweVar2.I1(false);
                        awe aweVar2 = nweVar.y;
                        aweVar2.I1(false);
                        nweVar.Q.a(false, true);
                        nm.a4(cweVar2);
                        nm.a4(aweVar2);
                        break;
                    default:
                        nweVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: xve
            public final /* synthetic */ nwe b;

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
                nwe nweVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = nweVar.a0;
                        if (!z4 && nweVar.W && nweVar.g0 == null && !nweVar.c0) {
                            if (!nweVar.d) {
                                nweVar.d = true;
                                nweVar.o(true);
                                break;
                            }
                        } else if ((r2 = nweVar.g0) != null) {
                            nweVar.a(z3);
                            break;
                        } else {
                            nweVar.a(z3);
                        }
                        break;
                    case 1:
                        cwe cweVar2 = nweVar.N;
                        cweVar2.I1(false);
                        awe aweVar2 = nweVar.y;
                        aweVar2.I1(false);
                        nweVar.Q.a(false, true);
                        nm.a4(cweVar2);
                        nm.a4(aweVar2);
                        break;
                    default:
                        nweVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, nqh.e(44, 36, 51));
        viewGroup2.addView(g4, nqh.e(64, 48, 51));
        gj7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = gj7.w1(i).d4;
        if (z && ss6.y("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && ss6.y("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        cxh.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = yv7.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = gj7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            yv7.f(i2).n(this, i);
            yv7.f(i2).n(this, 2);
            return;
        }
        yv7.f(i2).b(this, i);
        yv7.f(i2).b(this, 2);
        tte tteVar = gj7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = tteVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        tteVar.z(j3, true);
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        m();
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
        ofFloat.addUpdateListener(new ogb(this, (byte) 16));
        this.h0.addListener(new bpa(this, z, (byte) 7));
        this.h0.setInterpolator(qc2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // kc4
    public final void a0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            gj7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t6));
    }

    public final void b() {
        int i = aje.t6;
        wie wieVar = this.h;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.xi, wieVar);
        int f = ro2.f(1.0f - this.b0, u0, u02);
        int f2 = ro2.f(this.b0, u0, u02);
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
        ArrayList m = gj7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gj7.A5;
            if ((intValue & 512) > 0) {
                gj7.w1(this.e).m4.z(-j, false);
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
            frameLayout.setTranslationY(((getMeasuredHeight() - nm.M(50.0f)) - this.T) + nm.Y1(h(jwe.c), nm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + nm.Y1(h(jwe.a), -nm.M(43.0f), 0));
        }
    }

    public jwe getCurrentTabsPosition() {
        return this.a0 ? jwe.b : this.W ? jwe.c : jwe.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(jwe jweVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (jweVar == jwe.b) {
            return this.b0 * f;
        }
        if ((jweVar != jwe.a || this.W) && !(jweVar == jwe.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                awe aweVar = this.y;
                if (i >= aweVar.getChildCount()) {
                    break;
                }
                d3f G = aweVar.j3.G(RecyclerView.U(aweVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                cwe cweVar = this.N;
                if (i2 >= cweVar.getChildCount()) {
                    break;
                }
                d3f G2 = cweVar.j3.G(RecyclerView.U(cweVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        tte tteVar = gj7.w1(this.e).m4;
        long j = this.f;
        if (tteVar.f(-j)) {
            return;
        }
        tteVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            w7f w7fVar = this.m0;
            if (w7fVar != null) {
                w7fVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        w7f w7fVar2 = this.k0;
        if (w7fVar2 != null) {
            w7fVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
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
        tub tubVar;
        final nwe nweVar;
        nwe nweVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final nwe nweVar3;
        final g16 g16Var;
        String M02;
        int i4;
        int i5 = this.e;
        final gj7 w1 = gj7.w1(i5);
        long j = this.f;
        tub O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        qzc b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        yv1 yv1Var2 = this.s;
        final g16 L = g16.L(yv1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (pe2.p0(O0)) {
            long n = fj3.n(tL_forumTopic.from_id);
            if (n == 0 || !pe2.A(i5, O0, 24)) {
                return false;
            }
            tub tubVar2 = O0;
            g16Var = L;
            g16Var.b(R.drawable.msg_clear, ki6.M0(2131752012, null), new o99((Object) this, (Object) g16Var, n, (Object) tubVar2, (byte) 17), false);
            long j2 = tubVar2.id;
            if (pe2.p0(tubVar2) && pe2.A(i5, tubVar2, 24)) {
                long j3 = tubVar2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            tub O02 = gj7.w1(i5).O0(Long.valueOf(j2));
            qzc b22 = gj7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && pe2.w(2, O02)) {
                g16Var.b(R.drawable.msg_remove, ki6.M0(2131753680, null), null, false);
                a8 B = g16Var.B();
                B.setVisibility(8);
                gj7 w12 = gj7.w1(i5);
                nz5 nz5Var = new nz5(this, B, g16Var, j2, b22, O02, (byte) 3);
                g16Var = g16Var;
                w12.M0(O02, b22, nz5Var);
            }
            nweVar3 = this;
            r15 = 1;
        } else {
            tub tubVar3 = O0;
            if (pe2.y(15, tubVar3) || n6f.x(b2)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = ki6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                yv1Var = yv1Var2;
                tubVar = tubVar3;
                nweVar = this;
                L.b(i6, M03, new Runnable(nweVar) { // from class: vve
                    public final /* synthetic */ nwe b;

                    {
                        this.b = nweVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        nwe nweVar4 = this.b;
                        switch (b5) {
                            case 0:
                                g16Var2.v();
                                w1.m4.u(-nweVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, nweVar4.s);
                                break;
                            default:
                                g16Var2.v();
                                long j4 = nweVar4.f;
                                long j5 = tL_forumTopic3.id;
                                gj7 gj7Var = w1;
                                gj7Var.B3(j4, j5);
                                long j6 = nweVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                gj7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                xl7.b0(nweVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, ki6.M0(2131750628, null), new uve(nweVar, b), false);
                }
            } else {
                nweVar = this;
                yv1Var = yv1Var2;
                tubVar = tubVar3;
            }
            if (pe2.y(15, tubVar) || n6f.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, ki6.M0(2131751139, null), new Runnable(nweVar) { // from class: wve
                    public final /* synthetic */ nwe b;

                    {
                        this.b = nweVar;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String, wie] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b5 = b3;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        switch (b5) {
                            case 0:
                                g16Var2.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j4, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = ki6.M0(2131748320, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(nweVar) { // from class: vve
                    public final /* synthetic */ nwe b;

                    {
                        this.b = nweVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = L;
                        nwe nweVar4 = this.b;
                        switch (b52) {
                            case 0:
                                g16Var2.v();
                                w1.m4.u(-nweVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, nweVar4.s);
                                break;
                            default:
                                g16Var2.v();
                                long j4 = nweVar4.f;
                                long j5 = tL_forumTopic3.id;
                                gj7 gj7Var = w1;
                                gj7Var.B3(j4, j5);
                                long j6 = nweVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                gj7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                xl7.b0(nweVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                nweVar2 = nweVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                nweVar2 = nweVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = yv1Var.getCurrentAccount();
            wie resourceProvider = yv1Var.getResourceProvider();
            long j5 = nweVar2.f;
            ae2 ae2Var = new ae2(L, currentAccount, j5, j4, yv1Var, resourceProvider);
            g16 M = L.M();
            M.b(R.drawable.msg_arrow_back, ki6.M0(2131753710, null), new dp1(L, b3), false);
            yv1 yv1Var3 = yv1Var;
            M.b(R.drawable.msg_tone_on, ki6.M0(2131744802, null), new og7(L, currentAccount, j5, j4, M, yv1Var3, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, ki6.M0(2131747942, null), new qv6((Object) L, (Object) resourceProvider, currentAccount, (Object) ae2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, ki6.M0(2131747482, null), new z05((Object) L, j5, j4, (Object) yv1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new be2(L, currentAccount, j5, j4, yv1Var3, resourceProvider), false);
            new ce2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(nweVar2.f, tL_forumTopic2.id, null)) {
                M0 = ki6.M0(2131743298, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = ki6.M0(2131747948, null);
                i3 = R.drawable.msg_mute;
            }
            tub tubVar4 = tubVar;
            int i7 = i3;
            nweVar3 = this;
            g16Var = L;
            g16Var.b(i7, M0, new n4b(nweVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (pe2.i(i5, tubVar4, tL_forumTopic) && !n6f.w(b2)) {
                if (tL_forumTopic.closed) {
                    M02 = ki6.M0(2131745645, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = ki6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                g16Var.b(i4, M02, new Runnable(nweVar3) { // from class: wve
                    public final /* synthetic */ nwe b;

                    {
                        this.b = nweVar3;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String, wie] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b52 = b6;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = g16Var;
                        switch (b52) {
                            case 0:
                                g16Var2.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (pe2.e(i5, tubVar4, tL_forumTopic)) {
                final byte b7 = 2;
                g16Var.b(R.drawable.msg_delete, ki6.J0(1, "DeleteTopics"), new Runnable(nweVar3) { // from class: wve
                    public final /* synthetic */ nwe b;

                    {
                        this.b = nweVar3;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String, wie] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b52 = b7;
                        nwe nweVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        g16 g16Var2 = g16Var;
                        switch (b52) {
                            case 0:
                                g16Var2.v();
                                nweVar4.s.presentFragment(zse.n0(-nweVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                g16Var2.v();
                                gj7.w1(nweVar4.e).m4.A(tL_forumTopic3.id, -nweVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                g16Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sd sdVar = new sd((byte) 10);
                                nwe nweVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nweVar5.getContext());
                                String J0 = ki6.J0(hashSet.size(), "DeleteTopics");
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = nweVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    zeVar.X = ki6.a0(null, null, 2131751421, gj7.w1(nweVar5.e).m4.g(-nweVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    zeVar.X = ki6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(ki6.M0(2131751521, r4), new aq1(nweVar5, arrayList, j42, hashSet, sdVar));
                                alertDialog$Builder.g(ki6.M0(2131752532, r4), new wte((byte) 1));
                                zeVar.show();
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof iwe;
        wie wieVar = nweVar3.h;
        if (z2) {
            ewe eweVar = new ewe();
            Paint paint = new Paint((int) r15);
            eweVar.a = paint;
            eweVar.b = new RectF();
            paint.setColor(aje.u0(aje.A8, wieVar));
            g16Var.Z(eweVar);
            g16Var.d0(nm.M(16.0f), 0.0f);
        } else if (z) {
            g16Var.Z(aje.Z(nm.M(16.0f), aje.u0(aje.X5, wieVar)));
            g16Var.Y(5);
        } else {
            int M2 = nm.M(5.0f);
            int M3 = nm.M(5.0f);
            int u0 = aje.u0(aje.X5, wieVar);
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
        kq1 kq1Var = this.V;
        if (kq1Var != null) {
            kq1Var.run();
        }
        f();
        float h = h(jwe.b);
        float Y1 = nm.Y1(h, -nm.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = aje.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        wie wieVar = this.h;
        cke.s(imageView, i, wieVar, mode);
        cke.s(this.J, i, wieVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        awe aweVar = this.y;
        boolean canScrollHorizontally = aweVar.canScrollHorizontally(-1);
        aweVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            aweVar.B0(0);
        }
        cwe cweVar = this.N;
        boolean canScrollVertically = cweVar.canScrollVertically(-1);
        cweVar.j3.O(true);
        if (!canScrollVertically) {
            cweVar.B0(0);
        }
        nm.h3(new uve(this, b));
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
        awe aweVar = this.y;
        aweVar.j3.O(true);
        aweVar.invalidate();
        this.N.j3.O(true);
        mwe mweVar = this.H;
        if (mweVar != null) {
            mweVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(w7f w7fVar) {
        this.m0 = w7fVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(w7f w7fVar) {
        this.k0 = w7fVar;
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

    @Override // tie
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
