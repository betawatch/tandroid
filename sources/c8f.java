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
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c8f extends FrameLayout implements fq7, s84, xue {
    public final b8f H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final t7f N;
    public long O;
    public long P;
    public final wn0 Q;
    public zm0 R;
    public zm0 S;
    public float T;
    public float U;
    public mp1 V;
    public boolean W;
    public final wn0 a;
    public boolean a0;
    public final wn0 b;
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
    public final ave h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public qjf k0;
    public Runnable l0;
    public qjf m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final ku1 s;
    public final boolean w;
    public final FrameLayout x;
    public final r7f y;

    /* JADX WARN: Type inference failed for: r3v10, types: [q7f] */
    /* JADX WARN: Type inference failed for: r4v3, types: [q7f] */
    public c8f(Activity activity, ku1 ku1Var, int i, long j, boolean z, ave aveVar) {
        super(activity);
        ViewGroup viewGroup;
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 380L, true);
        this.b = new wn0(1, this, q33Var, 380L, false);
        this.Q = new wn0(0, new j7f(this), q33Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = ku1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = aveVar;
        long j2 = -j;
        this.n = lc2.p0(rd7.w1(i).O0(Long.valueOf(j2)));
        boolean x = hif.x(rd7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !tm6.z("topics_end_reached_", j2, yhf.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, f2i.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, f2i.d(64, -1.0f, jq7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        r7f r7fVar = new r7f(this, activity, i, new qjf(this) { // from class: q7f
            public final /* synthetic */ c8f b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                t5f t5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                c8f c8fVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jgf jgfVar = (jgf) obj2;
                        boolean z6 = c8fVar.r;
                        int i3 = c8fVar.e;
                        rd7 w1 = rd7.w1(i3);
                        long j8 = c8fVar.f;
                        long j9 = -j8;
                        jlb O0 = w1.O0(Long.valueOf(j9));
                        w8d b22 = rd7.w1(i3).b2(Long.valueOf(j8));
                        t5f t5fVar2 = rd7.w1(i3).m4;
                        ArrayList m = t5fVar2.m(j9);
                        boolean z7 = c8fVar.n;
                        int i4 = w7f.b;
                        zef M = zef.M(w7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(c8fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                xvb xvbVar = (xvb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (xvbVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (xvbVar.pinned) {
                                        if (!z3) {
                                            jgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zef) b50.g(1, arrayList)).z |= 8;
                                        }
                                        jgfVar.L();
                                        z3 = false;
                                    }
                                    zef M2 = zef.M(w7f.class);
                                    M2.y = j8;
                                    M2.d = xvbVar.id;
                                    M2.H = xvbVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = pth.n(xvbVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c8fVar.i0;
                                    if (z7) {
                                        t5fVar = t5fVar2;
                                        j4 = pth.n(xvbVar.from_id);
                                    } else {
                                        t5fVar = t5fVar2;
                                        j4 = xvbVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    t5fVar2 = t5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        t5f t5fVar3 = t5fVar2;
                        if (z3) {
                            jgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !t5fVar3.f(j9) && c8fVar.w) {
                            zef M3 = zef.M(w7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zef M4 = zef.M(w7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zef M5 = zef.M(w7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && lc2.w(15, O0)) || hif.x(b22)) {
                                zef M6 = zef.M(w7f.class);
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
                        long j11 = c8fVar.f;
                        t5f t5fVar4 = rd7.w1(c8fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tm6.i(((zef) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        t5fVar4.x(arrayList3, j12);
                        t5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jgf jgfVar2 = (jgf) obj2;
                        boolean z9 = c8fVar.n;
                        int i9 = c8fVar.e;
                        rd7 w12 = rd7.w1(i9);
                        long j13 = c8fVar.f;
                        long j14 = -j13;
                        jlb O02 = w12.O0(Long.valueOf(j14));
                        w8d b23 = rd7.w1(i9).b2(Long.valueOf(j13));
                        t5f t5fVar5 = rd7.w1(i9).m4;
                        ArrayList m2 = t5fVar5.m(j14);
                        boolean z10 = c8fVar.r;
                        if (!z10) {
                            int i10 = a8f.b;
                            zef M7 = zef.M(a8f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(c8fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                xvb xvbVar2 = (xvb) obj4;
                                w8d w8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (xvbVar2.id == 1) {
                                        b23 = w8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar2.id))) {
                                    b23 = w8dVar;
                                    size2 = i2;
                                } else {
                                    if (xvbVar2.pinned) {
                                        if (!z5) {
                                            jgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a8f.b;
                                    zef M8 = zef.M(a8f.class);
                                    M8.y = j13;
                                    M8.d = xvbVar2.id;
                                    M8.H = xvbVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = pth.n(xvbVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c8fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = pth.n(xvbVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = xvbVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = w8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        w8d w8dVar2 = b23;
                        if (z5) {
                            jgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !t5fVar5.f(j14) && c8fVar.w) {
                            int i13 = a8f.b;
                            zef M9 = zef.M(a8f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zef M10 = zef.M(a8f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zef M11 = zef.M(a8f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && lc2.w(15, O02)) || hif.x(w8dVar2)) {
                                int i14 = a8f.b;
                                zef M12 = zef.M(a8f.class);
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
        }, new j7f(this), new j7f(this), aveVar);
        this.y = r7fVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        r7fVar.N1(new qjf(this) { // from class: q7f
            public final /* synthetic */ c8f b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                t5f t5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                c8f c8fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jgf jgfVar = (jgf) obj2;
                        boolean z6 = c8fVar.r;
                        int i3 = c8fVar.e;
                        rd7 w1 = rd7.w1(i3);
                        long j8 = c8fVar.f;
                        long j9 = -j8;
                        jlb O0 = w1.O0(Long.valueOf(j9));
                        w8d b222 = rd7.w1(i3).b2(Long.valueOf(j8));
                        t5f t5fVar2 = rd7.w1(i3).m4;
                        ArrayList m = t5fVar2.m(j9);
                        boolean z7 = c8fVar.n;
                        int i4 = w7f.b;
                        zef M = zef.M(w7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(c8fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                xvb xvbVar = (xvb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (xvbVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (xvbVar.pinned) {
                                        if (!z3) {
                                            jgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zef) b50.g(1, arrayList)).z |= 8;
                                        }
                                        jgfVar.L();
                                        z3 = false;
                                    }
                                    zef M2 = zef.M(w7f.class);
                                    M2.y = j8;
                                    M2.d = xvbVar.id;
                                    M2.H = xvbVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = pth.n(xvbVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c8fVar.i0;
                                    if (z7) {
                                        t5fVar = t5fVar2;
                                        j4 = pth.n(xvbVar.from_id);
                                    } else {
                                        t5fVar = t5fVar2;
                                        j4 = xvbVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    t5fVar2 = t5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        t5f t5fVar3 = t5fVar2;
                        if (z3) {
                            jgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !t5fVar3.f(j9) && c8fVar.w) {
                            zef M3 = zef.M(w7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zef M4 = zef.M(w7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zef M5 = zef.M(w7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && lc2.w(15, O0)) || hif.x(b222)) {
                                zef M6 = zef.M(w7f.class);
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
                        long j11 = c8fVar.f;
                        t5f t5fVar4 = rd7.w1(c8fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tm6.i(((zef) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        t5fVar4.x(arrayList3, j12);
                        t5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jgf jgfVar2 = (jgf) obj2;
                        boolean z9 = c8fVar.n;
                        int i9 = c8fVar.e;
                        rd7 w12 = rd7.w1(i9);
                        long j13 = c8fVar.f;
                        long j14 = -j13;
                        jlb O02 = w12.O0(Long.valueOf(j14));
                        w8d b23 = rd7.w1(i9).b2(Long.valueOf(j13));
                        t5f t5fVar5 = rd7.w1(i9).m4;
                        ArrayList m2 = t5fVar5.m(j14);
                        boolean z10 = c8fVar.r;
                        if (!z10) {
                            int i10 = a8f.b;
                            zef M7 = zef.M(a8f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(c8fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                xvb xvbVar2 = (xvb) obj4;
                                w8d w8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (xvbVar2.id == 1) {
                                        b23 = w8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar2.id))) {
                                    b23 = w8dVar;
                                    size2 = i2;
                                } else {
                                    if (xvbVar2.pinned) {
                                        if (!z5) {
                                            jgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a8f.b;
                                    zef M8 = zef.M(a8f.class);
                                    M8.y = j13;
                                    M8.d = xvbVar2.id;
                                    M8.H = xvbVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = pth.n(xvbVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c8fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = pth.n(xvbVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = xvbVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = w8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        w8d w8dVar2 = b23;
                        if (z5) {
                            jgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !t5fVar5.f(j14) && c8fVar.w) {
                            int i13 = a8f.b;
                            zef M9 = zef.M(a8f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zef M10 = zef.M(a8f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zef M11 = zef.M(a8f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && lc2.w(15, O02)) || hif.x(w8dVar2)) {
                                int i14 = a8f.b;
                                zef M12 = zef.M(a8f.class);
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
        r7fVar.setWillNotDraw(false);
        r7fVar.j3.r = false;
        r7fVar.getContext();
        bf2 bf2Var = new bf2((ViewGroup) r7fVar, (byte) 8);
        r7fVar.i3 = bf2Var;
        r7fVar.setLayoutManager(bf2Var);
        frameLayout.addView(r7fVar, f2i.d(-1, -1.0f, jq7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        r7fVar.l(new s7f(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            b8f b8fVar = new b8f(i, aveVar, activity);
            this.H = b8fVar;
            b8fVar.c(true, false, this.i0 == 0);
            b8fVar.setOnClickListener(new View.OnClickListener(this) { // from class: n7f
                public final /* synthetic */ c8f b;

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
                    c8f c8fVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = c8fVar.a0;
                            if (!z4 && c8fVar.W && c8fVar.g0 == null && !c8fVar.c0) {
                                if (!c8fVar.d) {
                                    c8fVar.d = true;
                                    c8fVar.o(true);
                                    break;
                                }
                            } else if ((r2 = c8fVar.g0) != null) {
                                c8fVar.a(z3);
                                break;
                            } else {
                                c8fVar.a(z3);
                            }
                            break;
                        case 1:
                            t7f t7fVar = c8fVar.N;
                            t7fVar.I1(false);
                            r7f r7fVar2 = c8fVar.y;
                            r7fVar2.I1(false);
                            c8fVar.Q.a(false, true);
                            pm.a4(t7fVar);
                            pm.a4(r7fVar2);
                            break;
                        default:
                            c8fVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(b8fVar, f2i.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        t7f t7fVar = new t7f(activity, i, new qjf(this) { // from class: q7f
            public final /* synthetic */ c8f b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                t5f t5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                c8f c8fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jgf jgfVar = (jgf) obj2;
                        boolean z6 = c8fVar.r;
                        int i3 = c8fVar.e;
                        rd7 w1 = rd7.w1(i3);
                        long j8 = c8fVar.f;
                        long j9 = -j8;
                        jlb O0 = w1.O0(Long.valueOf(j9));
                        w8d b222 = rd7.w1(i3).b2(Long.valueOf(j8));
                        t5f t5fVar2 = rd7.w1(i3).m4;
                        ArrayList m = t5fVar2.m(j9);
                        boolean z7 = c8fVar.n;
                        int i4 = w7f.b;
                        zef M = zef.M(w7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(c8fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                xvb xvbVar = (xvb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (xvbVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (xvbVar.pinned) {
                                        if (!z3) {
                                            jgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zef) b50.g(1, arrayList)).z |= 8;
                                        }
                                        jgfVar.L();
                                        z3 = false;
                                    }
                                    zef M2 = zef.M(w7f.class);
                                    M2.y = j8;
                                    M2.d = xvbVar.id;
                                    M2.H = xvbVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = pth.n(xvbVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c8fVar.i0;
                                    if (z7) {
                                        t5fVar = t5fVar2;
                                        j4 = pth.n(xvbVar.from_id);
                                    } else {
                                        t5fVar = t5fVar2;
                                        j4 = xvbVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    t5fVar2 = t5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        t5f t5fVar3 = t5fVar2;
                        if (z3) {
                            jgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !t5fVar3.f(j9) && c8fVar.w) {
                            zef M3 = zef.M(w7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zef M4 = zef.M(w7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zef M5 = zef.M(w7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && lc2.w(15, O0)) || hif.x(b222)) {
                                zef M6 = zef.M(w7f.class);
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
                        long j11 = c8fVar.f;
                        t5f t5fVar4 = rd7.w1(c8fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tm6.i(((zef) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        t5fVar4.x(arrayList3, j12);
                        t5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jgf jgfVar2 = (jgf) obj2;
                        boolean z9 = c8fVar.n;
                        int i9 = c8fVar.e;
                        rd7 w12 = rd7.w1(i9);
                        long j13 = c8fVar.f;
                        long j14 = -j13;
                        jlb O02 = w12.O0(Long.valueOf(j14));
                        w8d b23 = rd7.w1(i9).b2(Long.valueOf(j13));
                        t5f t5fVar5 = rd7.w1(i9).m4;
                        ArrayList m2 = t5fVar5.m(j14);
                        boolean z10 = c8fVar.r;
                        if (!z10) {
                            int i10 = a8f.b;
                            zef M7 = zef.M(a8f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(c8fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                xvb xvbVar2 = (xvb) obj4;
                                w8d w8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (xvbVar2.id == 1) {
                                        b23 = w8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar2.id))) {
                                    b23 = w8dVar;
                                    size2 = i2;
                                } else {
                                    if (xvbVar2.pinned) {
                                        if (!z5) {
                                            jgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a8f.b;
                                    zef M8 = zef.M(a8f.class);
                                    M8.y = j13;
                                    M8.d = xvbVar2.id;
                                    M8.H = xvbVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = pth.n(xvbVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c8fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = pth.n(xvbVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = xvbVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = w8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        w8d w8dVar2 = b23;
                        if (z5) {
                            jgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !t5fVar5.f(j14) && c8fVar.w) {
                            int i13 = a8f.b;
                            zef M9 = zef.M(a8f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zef M10 = zef.M(a8f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zef M11 = zef.M(a8f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && lc2.w(15, O02)) || hif.x(w8dVar2)) {
                                int i14 = a8f.b;
                                zef M12 = zef.M(a8f.class);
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
        }, new j7f(this), new j7f(this), aveVar);
        this.N = t7fVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        t7fVar.N1(new qjf(this) { // from class: q7f
            public final /* synthetic */ c8f b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                t5f t5fVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                c8f c8fVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jgf jgfVar = (jgf) obj2;
                        boolean z6 = c8fVar.r;
                        int i3 = c8fVar.e;
                        rd7 w1 = rd7.w1(i3);
                        long j8 = c8fVar.f;
                        long j9 = -j8;
                        jlb O0 = w1.O0(Long.valueOf(j9));
                        w8d b222 = rd7.w1(i3).b2(Long.valueOf(j8));
                        t5f t5fVar2 = rd7.w1(i3).m4;
                        ArrayList m = t5fVar2.m(j9);
                        boolean z7 = c8fVar.n;
                        int i4 = w7f.b;
                        zef M = zef.M(w7f.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(c8fVar.i0 == 0);
                        arrayList.add(M);
                        if (m != null) {
                            int size = m.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = m.get(i5);
                                int i6 = i5 + 1;
                                int i7 = size;
                                xvb xvbVar = (xvb) obj3;
                                if (z6) {
                                    z4 = z6;
                                    if (xvbVar.id == 1) {
                                        size = i7;
                                        i5 = i6;
                                        z6 = z4;
                                    }
                                } else {
                                    z4 = z6;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (xvbVar.pinned) {
                                        if (!z3) {
                                            jgfVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zef) b50.g(1, arrayList)).z |= 8;
                                        }
                                        jgfVar.L();
                                        z3 = false;
                                    }
                                    zef M2 = zef.M(w7f.class);
                                    M2.y = j8;
                                    M2.d = xvbVar.id;
                                    M2.H = xvbVar;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = pth.n(xvbVar.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c8fVar.i0;
                                    if (z7) {
                                        t5fVar = t5fVar2;
                                        j4 = pth.n(xvbVar.from_id);
                                    } else {
                                        t5fVar = t5fVar2;
                                        j4 = xvbVar.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    t5fVar2 = t5fVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        t5f t5fVar3 = t5fVar2;
                        if (z3) {
                            jgfVar.L();
                        }
                        if (m != null && !m.isEmpty() && !t5fVar3.f(j9) && c8fVar.w) {
                            zef M3 = zef.M(w7f.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zef M4 = zef.M(w7f.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zef M5 = zef.M(w7f.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && lc2.w(15, O0)) || hif.x(b222)) {
                                zef M6 = zef.M(w7f.class);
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
                        long j11 = c8fVar.f;
                        t5f t5fVar4 = rd7.w1(c8fVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = tm6.i(((zef) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        t5fVar4.x(arrayList3, j12);
                        t5fVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jgf jgfVar2 = (jgf) obj2;
                        boolean z9 = c8fVar.n;
                        int i9 = c8fVar.e;
                        rd7 w12 = rd7.w1(i9);
                        long j13 = c8fVar.f;
                        long j14 = -j13;
                        jlb O02 = w12.O0(Long.valueOf(j14));
                        w8d b23 = rd7.w1(i9).b2(Long.valueOf(j13));
                        t5f t5fVar5 = rd7.w1(i9).m4;
                        ArrayList m2 = t5fVar5.m(j14);
                        boolean z10 = c8fVar.r;
                        if (!z10) {
                            int i10 = a8f.b;
                            zef M7 = zef.M(a8f.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(c8fVar.i0 == 0);
                            arrayList4.add(M7);
                        }
                        if (m2 != null) {
                            int size2 = m2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = m2.get(i11);
                                i11++;
                                xvb xvbVar2 = (xvb) obj4;
                                w8d w8dVar = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (xvbVar2.id == 1) {
                                        b23 = w8dVar;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (c8fVar.o0.contains(Integer.valueOf(xvbVar2.id))) {
                                    b23 = w8dVar;
                                    size2 = i2;
                                } else {
                                    if (xvbVar2.pinned) {
                                        if (!z5) {
                                            jgfVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jgfVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a8f.b;
                                    zef M8 = zef.M(a8f.class);
                                    M8.y = j13;
                                    M8.d = xvbVar2.id;
                                    M8.H = xvbVar2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = pth.n(xvbVar2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c8fVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = pth.n(xvbVar2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = xvbVar2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = w8dVar;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        w8d w8dVar2 = b23;
                        if (z5) {
                            jgfVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !t5fVar5.f(j14) && c8fVar.w) {
                            int i13 = a8f.b;
                            zef M9 = zef.M(a8f.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zef M10 = zef.M(a8f.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zef M11 = zef.M(a8f.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && lc2.w(15, O02)) || hif.x(w8dVar2)) {
                                int i14 = a8f.b;
                                zef M12 = zef.M(a8f.class);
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
        t7fVar.j3.r = false;
        t7fVar.setClipToPadding(false);
        t7fVar.setClipChildren(false);
        viewGroup2.addView(t7fVar, f2i.d(-1, -1.0f, jq7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        t7fVar.l(new s7f(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: n7f
            public final /* synthetic */ c8f b;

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
                c8f c8fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c8fVar.a0;
                        if (!z4 && c8fVar.W && c8fVar.g0 == null && !c8fVar.c0) {
                            if (!c8fVar.d) {
                                c8fVar.d = true;
                                c8fVar.o(true);
                                break;
                            }
                        } else if ((r2 = c8fVar.g0) != null) {
                            c8fVar.a(z3);
                            break;
                        } else {
                            c8fVar.a(z3);
                        }
                        break;
                    case 1:
                        t7f t7fVar2 = c8fVar.N;
                        t7fVar2.I1(false);
                        r7f r7fVar2 = c8fVar.y;
                        r7fVar2.I1(false);
                        c8fVar.Q.a(false, true);
                        pm.a4(t7fVar2);
                        pm.a4(r7fVar2);
                        break;
                    default:
                        c8fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: n7f
            public final /* synthetic */ c8f b;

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
                c8f c8fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c8fVar.a0;
                        if (!z4 && c8fVar.W && c8fVar.g0 == null && !c8fVar.c0) {
                            if (!c8fVar.d) {
                                c8fVar.d = true;
                                c8fVar.o(true);
                                break;
                            }
                        } else if ((r2 = c8fVar.g0) != null) {
                            c8fVar.a(z3);
                            break;
                        } else {
                            c8fVar.a(z3);
                        }
                        break;
                    case 1:
                        t7f t7fVar2 = c8fVar.N;
                        t7fVar2.I1(false);
                        r7f r7fVar2 = c8fVar.y;
                        r7fVar2.I1(false);
                        c8fVar.Q.a(false, true);
                        pm.a4(t7fVar2);
                        pm.a4(r7fVar2);
                        break;
                    default:
                        c8fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, f2i.e(44, 36, 51));
        viewGroup2.addView(g2, f2i.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: n7f
            public final /* synthetic */ c8f b;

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
                c8f c8fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c8fVar.a0;
                        if (!z4 && c8fVar.W && c8fVar.g0 == null && !c8fVar.c0) {
                            if (!c8fVar.d) {
                                c8fVar.d = true;
                                c8fVar.o(true);
                                break;
                            }
                        } else if ((r2 = c8fVar.g0) != null) {
                            c8fVar.a(z3);
                            break;
                        } else {
                            c8fVar.a(z3);
                        }
                        break;
                    case 1:
                        t7f t7fVar2 = c8fVar.N;
                        t7fVar2.I1(false);
                        r7f r7fVar2 = c8fVar.y;
                        r7fVar2.I1(false);
                        c8fVar.Q.a(false, true);
                        pm.a4(t7fVar2);
                        pm.a4(r7fVar2);
                        break;
                    default:
                        c8fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: n7f
            public final /* synthetic */ c8f b;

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
                c8f c8fVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c8fVar.a0;
                        if (!z4 && c8fVar.W && c8fVar.g0 == null && !c8fVar.c0) {
                            if (!c8fVar.d) {
                                c8fVar.d = true;
                                c8fVar.o(true);
                                break;
                            }
                        } else if ((r2 = c8fVar.g0) != null) {
                            c8fVar.a(z3);
                            break;
                        } else {
                            c8fVar.a(z3);
                        }
                        break;
                    case 1:
                        t7f t7fVar2 = c8fVar.N;
                        t7fVar2.I1(false);
                        r7f r7fVar2 = c8fVar.y;
                        r7fVar2.I1(false);
                        c8fVar.Q.a(false, true);
                        pm.a4(t7fVar2);
                        pm.a4(r7fVar2);
                        break;
                    default:
                        c8fVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, f2i.e(44, 36, 51));
        viewGroup2.addView(g4, f2i.e(64, 48, 51));
        rd7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = rd7.w1(i).d4;
        if (z && tm6.z("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && tm6.z("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        bai.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = jq7.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = rd7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            jq7.f(i2).n(this, i);
            jq7.f(i2).n(this, 2);
            return;
        }
        jq7.f(i2).b(this, i);
        jq7.f(i2).b(this, 2);
        t5f t5fVar = rd7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = t5fVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        t5fVar.z(j3, true);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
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
        ofFloat.addUpdateListener(new w5b(this, (byte) 16));
        this.h0.addListener(new qfa(this, z, (byte) 7));
        this.h0.setInterpolator(oa2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t6));
    }

    public final void b() {
        int i = eve.t6;
        ave aveVar = this.h;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.xi, aveVar);
        int f = im2.f(1.0f - this.b0, u0, u02);
        int f2 = im2.f(this.b0, u0, u02);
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
        ArrayList m = rd7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = rd7.A5;
            if ((intValue & 512) > 0) {
                rd7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + pm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + pm.M(50.0f)));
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
        wn0 wn0Var = this.Q;
        float f = wn0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView.setScaleY(pm.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(pm.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(pm.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - wn0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(pm.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(pm.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(pm.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float V1 = pm.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - pm.M(50.0f)) - this.T) + pm.Y1(h(y7f.c), pm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + pm.Y1(h(y7f.a), -pm.M(43.0f), 0));
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            rd7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public y7f getCurrentTabsPosition() {
        return this.a0 ? y7f.b : this.W ? y7f.c : y7f.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(y7f y7fVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (y7fVar == y7f.b) {
            return this.b0 * f;
        }
        if ((y7fVar != y7f.a || this.W) && !(y7fVar == y7f.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                r7f r7fVar = this.y;
                if (i >= r7fVar.getChildCount()) {
                    break;
                }
                zef G = r7fVar.j3.G(RecyclerView.U(r7fVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                t7f t7fVar = this.N;
                if (i2 >= t7fVar.getChildCount()) {
                    break;
                }
                zef G2 = t7fVar.j3.G(RecyclerView.U(t7fVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        t5f t5fVar = rd7.w1(this.e).m4;
        long j = this.f;
        if (t5fVar.f(-j)) {
            return;
        }
        t5fVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            qjf qjfVar = this.m0;
            if (qjfVar != null) {
                qjfVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        qjf qjfVar2 = this.k0;
        if (qjfVar2 != null) {
            qjfVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final xvb xvbVar, View view, boolean z) {
        int i;
        int i2;
        ku1 ku1Var;
        jlb jlbVar;
        final c8f c8fVar;
        c8f c8fVar2;
        xvb xvbVar2;
        ?? r15;
        String M0;
        int i3;
        final c8f c8fVar3;
        final uv5 uv5Var;
        String M02;
        int i4;
        int i5 = this.e;
        final rd7 w1 = rd7.w1(i5);
        long j = this.f;
        jlb O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        w8d b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        ku1 ku1Var2 = this.s;
        final uv5 L = uv5.L(ku1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (lc2.p0(O0)) {
            long n = pth.n(xvbVar.from_id);
            if (n == 0 || !lc2.A(i5, O0, 24)) {
                return false;
            }
            jlb jlbVar2 = O0;
            uv5Var = L;
            uv5Var.b(R.drawable.msg_clear, md6.M0(2131752012, null), new n29((Object) this, (Object) uv5Var, n, (Object) jlbVar2, (byte) 17), false);
            long j2 = jlbVar2.id;
            if (lc2.p0(jlbVar2) && lc2.A(i5, jlbVar2, 24)) {
                long j3 = jlbVar2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            jlb O02 = rd7.w1(i5).O0(Long.valueOf(j2));
            w8d b22 = rd7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && lc2.w(2, O02)) {
                uv5Var.b(R.drawable.msg_remove, md6.M0(2131753680, null), null, false);
                c8 B = uv5Var.B();
                B.setVisibility(8);
                rd7 w12 = rd7.w1(i5);
                cu5 cu5Var = new cu5(this, B, uv5Var, j2, b22, O02, (byte) 3);
                uv5Var = uv5Var;
                w12.M0(O02, b22, cu5Var);
            }
            c8fVar3 = this;
            r15 = 1;
        } else {
            jlb jlbVar3 = O0;
            if (lc2.y(15, jlbVar3) || hif.x(b2)) {
                if (xvbVar.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = md6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                ku1Var = ku1Var2;
                jlbVar = jlbVar3;
                c8fVar = this;
                L.b(i6, M03, new Runnable(c8fVar) { // from class: l7f
                    public final /* synthetic */ c8f b;

                    {
                        this.b = c8fVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        xvb xvbVar3 = xvbVar;
                        uv5 uv5Var2 = L;
                        c8f c8fVar4 = this.b;
                        switch (b5) {
                            case 0:
                                uv5Var2.v();
                                w1.m4.u(-c8fVar4.f, xvbVar3.id, !xvbVar3.pinned, c8fVar4.s);
                                break;
                            default:
                                uv5Var2.v();
                                long j4 = c8fVar4.f;
                                long j5 = xvbVar3.id;
                                rd7 rd7Var = w1;
                                rd7Var.z3(j4, j5);
                                long j6 = c8fVar4.f;
                                int i7 = xvbVar3.top_message;
                                a9c a9cVar = xvbVar3.topMessage;
                                rd7Var.u3(j6, i7, 0, a9cVar != null ? a9cVar.date : 0, false, xvbVar3.id, 0, true, 0);
                                hg7.c0(c8fVar4.e).l2(xvbVar3.top_message, 0, -j4, xvbVar3.id);
                                break;
                        }
                    }
                }, false);
                if (xvbVar.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, md6.M0(2131750628, null), new k7f(c8fVar, b), false);
                }
            } else {
                c8fVar = this;
                ku1Var = ku1Var2;
                jlbVar = jlbVar3;
            }
            if (lc2.y(15, jlbVar) || hif.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, md6.M0(2131751139, null), new Runnable(c8fVar) { // from class: m7f
                    public final /* synthetic */ c8f b;

                    {
                        this.b = c8fVar;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [ave, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5;
                        ?? r152;
                        byte b6 = b3;
                        c8f c8fVar4 = this.b;
                        xvb xvbVar3 = xvbVar;
                        uv5 uv5Var2 = L;
                        switch (b6) {
                            case 0:
                                uv5Var2.v();
                                c8fVar4.s.presentFragment(a5f.l0(-c8fVar4.f, xvbVar3.id));
                                break;
                            case 1:
                                uv5Var2.v();
                                rd7.w1(c8fVar4.e).m4.A(xvbVar3.id, -c8fVar4.f, !xvbVar3.closed);
                                break;
                            default:
                                uv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(xvbVar3.id));
                                ud udVar = new ud((byte) 10);
                                c8f c8fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c8fVar5.getContext());
                                String J0 = md6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = c8fVar5.i0;
                                if (hashSet.size() == 1) {
                                    b5 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.a0(null, null, 2131751421, rd7.w1(c8fVar5.e).m4.g(-c8fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b5 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(md6.M0(2131751521, r152), new cp1(c8fVar5, arrayList, j4, hashSet, udVar));
                                alertDialog$Builder.g(md6.M0(2131752532, r152), new o7f(b5));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (xvbVar.unread_count != 0) {
                String M04 = md6.M0(2131748287, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(c8fVar) { // from class: l7f
                    public final /* synthetic */ c8f b;

                    {
                        this.b = c8fVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        xvb xvbVar3 = xvbVar;
                        uv5 uv5Var2 = L;
                        c8f c8fVar4 = this.b;
                        switch (b52) {
                            case 0:
                                uv5Var2.v();
                                w1.m4.u(-c8fVar4.f, xvbVar3.id, !xvbVar3.pinned, c8fVar4.s);
                                break;
                            default:
                                uv5Var2.v();
                                long j4 = c8fVar4.f;
                                long j5 = xvbVar3.id;
                                rd7 rd7Var = w1;
                                rd7Var.z3(j4, j5);
                                long j6 = c8fVar4.f;
                                int i7 = xvbVar3.top_message;
                                a9c a9cVar = xvbVar3.topMessage;
                                rd7Var.u3(j6, i7, 0, a9cVar != null ? a9cVar.date : 0, false, xvbVar3.id, 0, true, 0);
                                hg7.c0(c8fVar4.e).l2(xvbVar3.top_message, 0, -j4, xvbVar3.id);
                                break;
                        }
                    }
                };
                c8fVar2 = c8fVar;
                xvbVar2 = xvbVar;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                c8fVar2 = c8fVar;
                xvbVar2 = xvbVar;
            }
            long j4 = xvbVar2.id;
            int currentAccount = ku1Var.getCurrentAccount();
            ave resourceProvider = ku1Var.getResourceProvider();
            long j5 = c8fVar2.f;
            xb2 xb2Var = new xb2(L, currentAccount, j5, j4, ku1Var, resourceProvider);
            uv5 M = L.M();
            M.b(R.drawable.msg_arrow_back, md6.M0(2131753710, null), new io1(L, b3), false);
            ku1 ku1Var3 = ku1Var;
            M.b(R.drawable.msg_tone_on, md6.M0(2131744766, null), new cb7(L, currentAccount, j5, j4, M, ku1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, md6.M0(2131747909, null), new er6((Object) L, (Object) resourceProvider, currentAccount, (Object) xb2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, md6.M0(2131747449, null), new qw4((Object) L, j5, j4, (Object) ku1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new yb2(L, currentAccount, j5, j4, ku1Var3, resourceProvider), false);
            new y80(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(c8fVar2.f, xvbVar2.id, null)) {
                M0 = md6.M0(2131743200, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = md6.M0(2131747915, null);
                i3 = R.drawable.msg_mute;
            }
            jlb jlbVar4 = jlbVar;
            int i7 = i3;
            c8fVar3 = this;
            uv5Var = L;
            uv5Var.b(i7, M0, new jua(c8fVar3, w1, xvbVar, L, M, (byte) 10), false);
            if (lc2.i(i5, jlbVar4, xvbVar) && !hif.w(b2)) {
                if (xvbVar.closed) {
                    M02 = md6.M0(2131745612, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = md6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                uv5Var.b(i4, M02, new Runnable(c8fVar3) { // from class: m7f
                    public final /* synthetic */ c8f b;

                    {
                        this.b = c8fVar3;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [ave, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52;
                        ?? r152;
                        byte b62 = b6;
                        c8f c8fVar4 = this.b;
                        xvb xvbVar3 = xvbVar;
                        uv5 uv5Var2 = uv5Var;
                        switch (b62) {
                            case 0:
                                uv5Var2.v();
                                c8fVar4.s.presentFragment(a5f.l0(-c8fVar4.f, xvbVar3.id));
                                break;
                            case 1:
                                uv5Var2.v();
                                rd7.w1(c8fVar4.e).m4.A(xvbVar3.id, -c8fVar4.f, !xvbVar3.closed);
                                break;
                            default:
                                uv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(xvbVar3.id));
                                ud udVar = new ud((byte) 10);
                                c8f c8fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c8fVar5.getContext());
                                String J0 = md6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = c8fVar5.i0;
                                if (hashSet.size() == 1) {
                                    b52 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.a0(null, null, 2131751421, rd7.w1(c8fVar5.e).m4.g(-c8fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b52 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(md6.M0(2131751521, r152), new cp1(c8fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(md6.M0(2131752532, r152), new o7f(b52));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (lc2.e(i5, jlbVar4, xvbVar)) {
                final byte b7 = 2;
                uv5Var.b(R.drawable.msg_delete, md6.J0(1, "DeleteTopics"), new Runnable(c8fVar3) { // from class: m7f
                    public final /* synthetic */ c8f b;

                    {
                        this.b = c8fVar3;
                    }

                    /* JADX WARN: Type inference failed for: r15v0 */
                    /* JADX WARN: Type inference failed for: r15v1, types: [ave, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r15v2 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52;
                        ?? r152;
                        byte b62 = b7;
                        c8f c8fVar4 = this.b;
                        xvb xvbVar3 = xvbVar;
                        uv5 uv5Var2 = uv5Var;
                        switch (b62) {
                            case 0:
                                uv5Var2.v();
                                c8fVar4.s.presentFragment(a5f.l0(-c8fVar4.f, xvbVar3.id));
                                break;
                            case 1:
                                uv5Var2.v();
                                rd7.w1(c8fVar4.e).m4.A(xvbVar3.id, -c8fVar4.f, !xvbVar3.closed);
                                break;
                            default:
                                uv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(xvbVar3.id));
                                ud udVar = new ud((byte) 10);
                                c8f c8fVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c8fVar5.getContext());
                                String J0 = md6.J0(hashSet.size(), "DeleteTopics");
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = c8fVar5.i0;
                                if (hashSet.size() == 1) {
                                    b52 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.a0(null, null, 2131751421, rd7.w1(c8fVar5.e).m4.g(-c8fVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    b52 = 0;
                                    r152 = 0;
                                    bfVar.X = md6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(md6.M0(2131751521, r152), new cp1(c8fVar5, arrayList, j42, hashSet, udVar));
                                alertDialog$Builder.g(md6.M0(2131752532, r152), new o7f(b52));
                                bfVar.show();
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    fwe.X(textView, eve.k7, r152);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof x7f;
        byte b8 = 3;
        ave aveVar = c8fVar3.h;
        if (z2) {
            uj3 uj3Var = new uj3(b8);
            Paint paint = new Paint((int) r15);
            uj3Var.b = paint;
            uj3Var.c = new RectF();
            paint.setColor(eve.u0(eve.A8, aveVar));
            uv5Var.Z(uj3Var);
            uv5Var.d0(pm.M(16.0f), 0.0f);
        } else if (z) {
            uv5Var.Z(eve.Z(pm.M(16.0f), eve.u0(eve.X5, aveVar)));
            uv5Var.Y(5);
        } else {
            int M2 = pm.M(5.0f);
            int M3 = pm.M(5.0f);
            int u0 = eve.u0(eve.X5, aveVar);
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
            uv5Var.Z(shapeDrawable);
        }
        uv5Var.c0();
        return r15;
    }

    public final void m() {
        mp1 mp1Var = this.V;
        if (mp1Var != null) {
            mp1Var.run();
        }
        f();
        float h = h(y7f.b);
        float Y1 = pm.Y1(h, -pm.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = eve.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        ave aveVar = this.h;
        fwe.s(imageView, i, aveVar, mode);
        fwe.s(this.J, i, aveVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        r7f r7fVar = this.y;
        boolean canScrollHorizontally = r7fVar.canScrollHorizontally(-1);
        r7fVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            r7fVar.B0(0);
        }
        t7f t7fVar = this.N;
        boolean canScrollVertically = t7fVar.canScrollVertically(-1);
        t7fVar.j3.O(true);
        if (!canScrollVertically) {
            t7fVar.B0(0);
        }
        pm.h3(new k7f(this, b));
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
        r7f r7fVar = this.y;
        r7fVar.j3.O(true);
        r7fVar.invalidate();
        this.N.j3.O(true);
        b8f b8fVar = this.H;
        if (b8fVar != null) {
            b8fVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(qjf qjfVar) {
        this.m0 = qjfVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(qjf qjfVar) {
        this.k0 = qjfVar;
    }

    public void setSideMenuBackgroundDrawable(zm0 zm0Var) {
        this.R = zm0Var;
        zm0Var.s(pm.M(16.0f));
        this.R.r(pm.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(zm0 zm0Var) {
        this.S = zm0Var;
        zm0Var.s(pm.M(18.0f));
        this.S.r(pm.M(7.0f));
    }

    @Override // xue
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
