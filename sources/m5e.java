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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m5e extends FrameLayout implements a38, ag4, hrd {
    public final l5e H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final c5e N;
    public long O;
    public long P;
    public final bp0 Q;
    public eo0 R;
    public eo0 S;
    public float T;
    public float U;
    public vr1 V;
    public boolean W;
    public final bp0 a;
    public boolean a0;
    public final bp0 b;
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
    public final krd h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public jhe k0;
    public Runnable l0;
    public jhe m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final rx1 s;
    public final boolean w;
    public final FrameLayout x;
    public final a5e y;

    /* JADX WARN: Type inference failed for: r3v10, types: [z4e] */
    /* JADX WARN: Type inference failed for: r4v3, types: [z4e] */
    public m5e(Activity activity, rx1 rx1Var, int i, long j, boolean z, krd krdVar) {
        super(activity);
        ViewGroup viewGroup;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, true);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.Q = new bp0(0, new t4e(this), d93Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = rx1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = krdVar;
        long j2 = -j;
        this.n = yg2.p0(kq7.w1(i).O0(Long.valueOf(j2)));
        boolean x = zfe.x(kq7.w1(i).b2(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !qz6.x("topics_end_reached_", j2, mfe.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, tzg.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, tzg.d(64, -1.0f, e38.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        a5e a5eVar = new a5e(this, activity, i, new jhe(this) { // from class: z4e
            public final /* synthetic */ m5e b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                u2e u2eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                m5e m5eVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z6 = m5eVar.r;
                        int i3 = m5eVar.e;
                        kq7 w1 = kq7.w1(i3);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b22 = kq7.w1(i3).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i3).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z7 = m5eVar.n;
                        int i4 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(m5eVar.i0 == 0);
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            wdeVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((lce) w50.g(1, arrayList)).z |= 8;
                                        }
                                        wdeVar.L();
                                        z3 = false;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z7) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        u2e u2eVar3 = u2eVar2;
                        if (z3) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b22)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = qz6.f(((lce) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z9 = m5eVar.n;
                        int i9 = m5eVar.e;
                        kq7 w12 = kq7.w1(i9);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = kq7.w1(i9).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i9).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z10 = m5eVar.r;
                        if (!z10) {
                            int i10 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(m5eVar.i0 == 0);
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
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            wdeVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        wdeVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i13 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i14 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        }, new t4e(this), new t4e(this), krdVar);
        this.y = a5eVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        a5eVar.N1(new jhe(this) { // from class: z4e
            public final /* synthetic */ m5e b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                u2e u2eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                m5e m5eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z6 = m5eVar.r;
                        int i3 = m5eVar.e;
                        kq7 w1 = kq7.w1(i3);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = kq7.w1(i3).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i3).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z7 = m5eVar.n;
                        int i4 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(m5eVar.i0 == 0);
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            wdeVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((lce) w50.g(1, arrayList)).z |= 8;
                                        }
                                        wdeVar.L();
                                        z3 = false;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z7) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        u2e u2eVar3 = u2eVar2;
                        if (z3) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b222)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = qz6.f(((lce) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z9 = m5eVar.n;
                        int i9 = m5eVar.e;
                        kq7 w12 = kq7.w1(i9);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = kq7.w1(i9).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i9).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z10 = m5eVar.r;
                        if (!z10) {
                            int i10 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(m5eVar.i0 == 0);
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
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            wdeVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        wdeVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i13 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i14 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        a5eVar.setWillNotDraw(false);
        a5eVar.j3.r = false;
        a5eVar.getContext();
        uj2 uj2Var = new uj2((ViewGroup) a5eVar, (byte) 8);
        a5eVar.i3 = uj2Var;
        a5eVar.setLayoutManager(uj2Var);
        frameLayout.addView(a5eVar, tzg.d(-1, -1.0f, e38.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        a5eVar.l(new b5e(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            l5e l5eVar = new l5e(i, krdVar, activity);
            this.H = l5eVar;
            l5eVar.c(true, false, this.i0 == 0);
            l5eVar.setOnClickListener(new View.OnClickListener(this) { // from class: x4e
                public final /* synthetic */ m5e b;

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
                    m5e m5eVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = m5eVar.a0;
                            if (!z4 && m5eVar.W && m5eVar.g0 == null && !m5eVar.c0) {
                                if (!m5eVar.d) {
                                    m5eVar.d = true;
                                    m5eVar.o(true);
                                    break;
                                }
                            } else if ((r2 = m5eVar.g0) != null) {
                                m5eVar.a(z3);
                                break;
                            } else {
                                m5eVar.a(z3);
                            }
                            break;
                        case 1:
                            c5e c5eVar = m5eVar.N;
                            c5eVar.I1(false);
                            a5e a5eVar2 = m5eVar.y;
                            a5eVar2.I1(false);
                            m5eVar.Q.a(false, true);
                            an.a4(c5eVar);
                            an.a4(a5eVar2);
                            break;
                        default:
                            m5eVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(l5eVar, tzg.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        c5e c5eVar = new c5e(activity, i, new jhe(this) { // from class: z4e
            public final /* synthetic */ m5e b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                u2e u2eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                m5e m5eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z6 = m5eVar.r;
                        int i3 = m5eVar.e;
                        kq7 w1 = kq7.w1(i3);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = kq7.w1(i3).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i3).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z7 = m5eVar.n;
                        int i4 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(m5eVar.i0 == 0);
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            wdeVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((lce) w50.g(1, arrayList)).z |= 8;
                                        }
                                        wdeVar.L();
                                        z3 = false;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z7) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        u2e u2eVar3 = u2eVar2;
                        if (z3) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b222)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = qz6.f(((lce) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z9 = m5eVar.n;
                        int i9 = m5eVar.e;
                        kq7 w12 = kq7.w1(i9);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = kq7.w1(i9).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i9).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z10 = m5eVar.r;
                        if (!z10) {
                            int i10 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(m5eVar.i0 == 0);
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
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            wdeVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        wdeVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i13 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i14 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        }, new t4e(this), new t4e(this), krdVar);
        this.N = c5eVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        c5eVar.N1(new jhe(this) { // from class: z4e
            public final /* synthetic */ m5e b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                u2e u2eVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                m5e m5eVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        boolean z6 = m5eVar.r;
                        int i3 = m5eVar.e;
                        kq7 w1 = kq7.w1(i3);
                        long j8 = m5eVar.f;
                        long j9 = -j8;
                        TLRPC.Chat O0 = w1.O0(Long.valueOf(j9));
                        TLRPC.User b222 = kq7.w1(i3).b2(Long.valueOf(j8));
                        u2e u2eVar2 = kq7.w1(i3).m4;
                        ArrayList m = u2eVar2.m(j9);
                        boolean z7 = m5eVar.n;
                        int i4 = g5e.b;
                        lce M = lce.M(g5e.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(m5eVar.i0 == 0);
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
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            wdeVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((lce) w50.g(1, arrayList)).z |= 8;
                                        }
                                        wdeVar.L();
                                        z3 = false;
                                    }
                                    lce M2 = lce.M(g5e.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = dm3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = m5eVar.i0;
                                    if (z7) {
                                        u2eVar = u2eVar2;
                                        j4 = dm3.n(tL_forumTopic.from_id);
                                    } else {
                                        u2eVar = u2eVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    u2eVar2 = u2eVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        u2e u2eVar3 = u2eVar2;
                        if (z3) {
                            wdeVar.L();
                        }
                        if (m != null && !m.isEmpty() && !u2eVar3.f(j9) && m5eVar.w) {
                            lce M3 = lce.M(g5e.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            lce M4 = lce.M(g5e.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            lce M5 = lce.M(g5e.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((O0 != null && yg2.w(15, O0)) || zfe.x(b222)) {
                                lce M6 = lce.M(g5e.class);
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
                        long j11 = m5eVar.f;
                        u2e u2eVar4 = kq7.w1(m5eVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = qz6.f(((lce) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        u2eVar4.x(arrayList3, j12);
                        u2eVar4.z(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        wde wdeVar2 = (wde) obj2;
                        boolean z9 = m5eVar.n;
                        int i9 = m5eVar.e;
                        kq7 w12 = kq7.w1(i9);
                        long j13 = m5eVar.f;
                        long j14 = -j13;
                        TLRPC.Chat O02 = w12.O0(Long.valueOf(j14));
                        TLRPC.User b23 = kq7.w1(i9).b2(Long.valueOf(j13));
                        u2e u2eVar5 = kq7.w1(i9).m4;
                        ArrayList m2 = u2eVar5.m(j14);
                        boolean z10 = m5eVar.r;
                        if (!z10) {
                            int i10 = k5e.b;
                            lce M7 = lce.M(k5e.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(m5eVar.i0 == 0);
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
                                TLRPC.User user = b23;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        b23 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (m5eVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    b23 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            wdeVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        wdeVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = k5e.b;
                                    lce M8 = lce.M(k5e.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = dm3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = m5eVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = dm3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    b23 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = b23;
                        if (z5) {
                            wdeVar2.L();
                        }
                        if (m2 != null && !m2.isEmpty() && !u2eVar5.f(j14) && m5eVar.w) {
                            int i13 = k5e.b;
                            lce M9 = lce.M(k5e.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            lce M10 = lce.M(k5e.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            lce M11 = lce.M(k5e.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((O02 != null && yg2.w(15, O02)) || zfe.x(user2)) {
                                int i14 = k5e.b;
                                lce M12 = lce.M(k5e.class);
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
        c5eVar.j3.r = false;
        c5eVar.setClipToPadding(false);
        c5eVar.setClipChildren(false);
        viewGroup2.addView(c5eVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        c5eVar.l(new b5e(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: x4e
            public final /* synthetic */ m5e b;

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
                m5e m5eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = m5eVar.a0;
                        if (!z4 && m5eVar.W && m5eVar.g0 == null && !m5eVar.c0) {
                            if (!m5eVar.d) {
                                m5eVar.d = true;
                                m5eVar.o(true);
                                break;
                            }
                        } else if ((r2 = m5eVar.g0) != null) {
                            m5eVar.a(z3);
                            break;
                        } else {
                            m5eVar.a(z3);
                        }
                        break;
                    case 1:
                        c5e c5eVar2 = m5eVar.N;
                        c5eVar2.I1(false);
                        a5e a5eVar2 = m5eVar.y;
                        a5eVar2.I1(false);
                        m5eVar.Q.a(false, true);
                        an.a4(c5eVar2);
                        an.a4(a5eVar2);
                        break;
                    default:
                        m5eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: x4e
            public final /* synthetic */ m5e b;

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
                m5e m5eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = m5eVar.a0;
                        if (!z4 && m5eVar.W && m5eVar.g0 == null && !m5eVar.c0) {
                            if (!m5eVar.d) {
                                m5eVar.d = true;
                                m5eVar.o(true);
                                break;
                            }
                        } else if ((r2 = m5eVar.g0) != null) {
                            m5eVar.a(z3);
                            break;
                        } else {
                            m5eVar.a(z3);
                        }
                        break;
                    case 1:
                        c5e c5eVar2 = m5eVar.N;
                        c5eVar2.I1(false);
                        a5e a5eVar2 = m5eVar.y;
                        a5eVar2.I1(false);
                        m5eVar.Q.a(false, true);
                        an.a4(c5eVar2);
                        an.a4(a5eVar2);
                        break;
                    default:
                        m5eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, tzg.e(44, 36, 51));
        viewGroup2.addView(g2, tzg.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: x4e
            public final /* synthetic */ m5e b;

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
                m5e m5eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = m5eVar.a0;
                        if (!z4 && m5eVar.W && m5eVar.g0 == null && !m5eVar.c0) {
                            if (!m5eVar.d) {
                                m5eVar.d = true;
                                m5eVar.o(true);
                                break;
                            }
                        } else if ((r2 = m5eVar.g0) != null) {
                            m5eVar.a(z3);
                            break;
                        } else {
                            m5eVar.a(z3);
                        }
                        break;
                    case 1:
                        c5e c5eVar2 = m5eVar.N;
                        c5eVar2.I1(false);
                        a5e a5eVar2 = m5eVar.y;
                        a5eVar2.I1(false);
                        m5eVar.Q.a(false, true);
                        an.a4(c5eVar2);
                        an.a4(a5eVar2);
                        break;
                    default:
                        m5eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: x4e
            public final /* synthetic */ m5e b;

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
                m5e m5eVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = m5eVar.a0;
                        if (!z4 && m5eVar.W && m5eVar.g0 == null && !m5eVar.c0) {
                            if (!m5eVar.d) {
                                m5eVar.d = true;
                                m5eVar.o(true);
                                break;
                            }
                        } else if ((r2 = m5eVar.g0) != null) {
                            m5eVar.a(z3);
                            break;
                        } else {
                            m5eVar.a(z3);
                        }
                        break;
                    case 1:
                        c5e c5eVar2 = m5eVar.N;
                        c5eVar2.I1(false);
                        a5e a5eVar2 = m5eVar.y;
                        a5eVar2.I1(false);
                        m5eVar.Q.a(false, true);
                        an.a4(c5eVar2);
                        an.a4(a5eVar2);
                        break;
                    default:
                        m5eVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, tzg.e(44, 36, 51));
        viewGroup2.addView(g4, tzg.e(64, 48, 51));
        kq7.w1(i).m4.o(3, j2, false);
        SharedPreferences sharedPreferences = kq7.w1(i).d4;
        if (z && qz6.x("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && qz6.x("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        m6h.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = e38.z5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = kq7.w1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            e38.f(i2).n(this, i);
            e38.f(i2).n(this, 2);
            return;
        }
        e38.f(i2).b(this, i);
        e38.f(i2).b(this, 2);
        u2e u2eVar = kq7.w1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = u2eVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        u2eVar.z(j3, true);
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
        ofFloat.addUpdateListener(new yrb(this, (byte) 16));
        this.h0.addListener(new sza((byte) 7, this, z));
        this.h0.setInterpolator(ye2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
    }

    public final void b() {
        int i = ord.t6;
        krd krdVar = this.h;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.xi, krdVar);
        int f = gr2.f(1.0f - this.b0, u0, u02);
        int f2 = gr2.f(this.b0, u0, u02);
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
        ArrayList m = kq7.w1(this.e).m4.m(-this.f);
        this.a.a((m == null || m.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kq7.A5;
            if ((intValue & 512) > 0) {
                kq7.w1(this.e).m4.z(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + an.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + an.M(50.0f)));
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
        bp0 bp0Var = this.Q;
        float f = bp0Var.e;
        ImageView imageView = this.I;
        imageView.setAlpha(f);
        imageView.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView.setScaleY(an.V1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(an.V1(0.4f, 1.0f, f));
        imageView2.setScaleY(an.V1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - bp0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView3.setScaleY(an.V1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(an.V1(0.4f, 1.0f, f2));
        imageView4.setScaleY(an.V1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    @Override // ag4
    public final void e0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            kq7.w1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }

    public final void f() {
        float V1 = an.V1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(V1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - an.M(50.0f)) - this.T) + an.Y1(h(i5e.c), an.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + an.Y1(h(i5e.a), -an.M(43.0f), 0));
        }
    }

    public i5e getCurrentTabsPosition() {
        return this.a0 ? i5e.b : this.W ? i5e.c : i5e.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(i5e i5eVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (i5eVar == i5e.b) {
            return this.b0 * f;
        }
        if ((i5eVar != i5e.a || this.W) && !(i5eVar == i5e.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                a5e a5eVar = this.y;
                if (i >= a5eVar.getChildCount()) {
                    break;
                }
                lce G = a5eVar.j3.G(RecyclerView.U(a5eVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                c5e c5eVar = this.N;
                if (i2 >= c5eVar.getChildCount()) {
                    break;
                }
                lce G2 = c5eVar.j3.G(RecyclerView.U(c5eVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        u2e u2eVar = kq7.w1(this.e).m4;
        long j = this.f;
        if (u2eVar.f(-j)) {
            return;
        }
        u2eVar.p(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            jhe jheVar = this.m0;
            if (jheVar != null) {
                jheVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        jhe jheVar2 = this.k0;
        if (jheVar2 != null) {
            jheVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        rx1 rx1Var;
        TLRPC.Chat chat;
        final m5e m5eVar;
        m5e m5eVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final m5e m5eVar3;
        final y66 y66Var;
        String M02;
        int i4;
        int i5 = this.e;
        final kq7 w1 = kq7.w1(i5);
        long j = this.f;
        TLRPC.Chat O0 = j < 0 ? w1.O0(Long.valueOf(-j)) : null;
        TLRPC.User b2 = j > 0 ? w1.b2(Long.valueOf(j)) : null;
        rx1 rx1Var2 = this.s;
        final y66 L = y66.L(rx1Var2, view);
        byte b = 1;
        final byte b3 = 0;
        if (yg2.p0(O0)) {
            long n = dm3.n(tL_forumTopic.from_id);
            if (n == 0 || !yg2.A(i5, O0, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = O0;
            y66Var = L;
            y66Var.b(R.drawable.msg_clear, qo6.M0(2131752012, null), new ni9((Object) this, (Object) y66Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (yg2.p0(chat2) && yg2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat O02 = kq7.w1(i5).O0(Long.valueOf(j2));
            TLRPC.User b22 = kq7.w1(i5).b2(Long.valueOf(n));
            if (b22 != null && yg2.w(2, O02)) {
                y66Var.b(R.drawable.msg_remove, qo6.M0(2131753680, null), null, false);
                c8 B = y66Var.B();
                B.setVisibility(8);
                kq7 w12 = kq7.w1(i5);
                b56 b56Var = new b56(this, B, y66Var, j2, b22, O02, (byte) 3);
                y66Var = y66Var;
                w12.M0(O02, b22, b56Var);
            }
            m5eVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = O0;
            if (yg2.y(15, chat3) || zfe.x(b2)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751375;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751376;
                }
                String M03 = qo6.M0(i2, null);
                final byte b4 = 0;
                int i6 = i;
                rx1Var = rx1Var2;
                chat = chat3;
                m5eVar = this;
                L.b(i6, M03, new Runnable(m5eVar) { // from class: v4e
                    public final /* synthetic */ m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var2 = L;
                        m5e m5eVar4 = this.b;
                        switch (b5) {
                            case 0:
                                y66Var2.v();
                                w1.m4.u(-m5eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, m5eVar4.s);
                                break;
                            default:
                                y66Var2.v();
                                long j4 = m5eVar4.f;
                                long j5 = tL_forumTopic3.id;
                                kq7 kq7Var = w1;
                                kq7Var.B3(j4, j5);
                                long j6 = m5eVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                kq7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                at7.b0(m5eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, qo6.M0(2131750628, null), new u4e(m5eVar, b), false);
                }
            } else {
                m5eVar = this;
                rx1Var = rx1Var2;
                chat = chat3;
            }
            if (yg2.y(15, chat) || zfe.x(b2)) {
                L.b(R.drawable.outline_profile_edit_24, qo6.M0(2131751139, null), new Runnable(m5eVar) { // from class: w4e
                    public final /* synthetic */ m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var2 = L;
                        switch (b5) {
                            case 0:
                                y66Var2.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y66Var2.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j4, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M04 = qo6.M0(2131748320, null);
                final byte b5 = 1;
                Runnable runnable = new Runnable(m5eVar) { // from class: v4e
                    public final /* synthetic */ m5e b;

                    {
                        this.b = m5eVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var2 = L;
                        m5e m5eVar4 = this.b;
                        switch (b52) {
                            case 0:
                                y66Var2.v();
                                w1.m4.u(-m5eVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, m5eVar4.s);
                                break;
                            default:
                                y66Var2.v();
                                long j4 = m5eVar4.f;
                                long j5 = tL_forumTopic3.id;
                                kq7 kq7Var = w1;
                                kq7Var.B3(j4, j5);
                                long j6 = m5eVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                kq7Var.w3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                at7.b0(m5eVar4.e).k2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                m5eVar2 = m5eVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M04, runnable, false);
            } else {
                m5eVar2 = m5eVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = rx1Var.getCurrentAccount();
            krd resourceProvider = rx1Var.getResourceProvider();
            long j5 = m5eVar2.f;
            ig2 ig2Var = new ig2(L, currentAccount, j5, j4, rx1Var, resourceProvider);
            y66 M = L.M();
            M.b(R.drawable.msg_arrow_back, qo6.M0(2131753710, null), new sq1(L, b3), false);
            rx1 rx1Var3 = rx1Var;
            M.b(R.drawable.msg_tone_on, qo6.M0(2131744802, null), new hn7(L, currentAccount, j5, j4, M, rx1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, qo6.M0(2131747942, null), new n27((Object) L, (Object) resourceProvider, currentAccount, (Object) ig2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, qo6.M0(2131747482, null), new a55((Object) L, j5, j4, (Object) rx1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new jg2(L, currentAccount, j5, j4, rx1Var3, resourceProvider), false);
            new kg2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (w1.t2(m5eVar2.f, tL_forumTopic2.id, null)) {
                M0 = qo6.M0(2131743298, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = qo6.M0(2131747948, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            m5eVar3 = this;
            y66Var = L;
            y66Var.b(i7, M0, new pfb(m5eVar3, w1, tL_forumTopic, L, M, (byte) 10), false);
            if (yg2.i(i5, chat4, tL_forumTopic) && !zfe.w(b2)) {
                if (tL_forumTopic.closed) {
                    M02 = qo6.M0(2131745645, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = qo6.M0(2131751962, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b6 = r15 == true ? (byte) 1 : (byte) 0;
                y66Var.b(i4, M02, new Runnable(m5eVar3) { // from class: w4e
                    public final /* synthetic */ m5e b;

                    {
                        this.b = m5eVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b6;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var2 = y66Var;
                        switch (b52) {
                            case 0:
                                y66Var2.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y66Var2.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (yg2.e(i5, chat4, tL_forumTopic)) {
                final byte b7 = 2;
                y66Var.b(R.drawable.msg_delete, qo6.J0(1, "DeleteTopics"), new Runnable(m5eVar3) { // from class: w4e
                    public final /* synthetic */ m5e b;

                    {
                        this.b = m5eVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b7;
                        m5e m5eVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y66 y66Var2 = y66Var;
                        switch (b52) {
                            case 0:
                                y66Var2.v();
                                m5eVar4.s.presentFragment(a2e.n0(-m5eVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y66Var2.v();
                                kq7.w1(m5eVar4.e).m4.A(tL_forumTopic3.id, -m5eVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y66Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                wd wdVar = new wd((byte) 10);
                                m5e m5eVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m5eVar5.getContext());
                                String J0 = qo6.J0(hashSet.size(), "DeleteTopics");
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = m5eVar5.i0;
                                if (hashSet.size() == 1) {
                                    dfVar.X = qo6.a0(null, null, 2131751421, kq7.w1(m5eVar5.e).m4.g(-m5eVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    dfVar.X = qo6.M0(2131751420, null);
                                }
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new lr1(m5eVar5, arrayList, j42, hashSet, wdVar));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), new zwd((byte) 2));
                                dfVar.show();
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof h5e;
        krd krdVar = m5eVar3.h;
        if (z2) {
            d5e d5eVar = new d5e();
            Paint paint = new Paint((int) r15);
            d5eVar.a = paint;
            d5eVar.b = new RectF();
            paint.setColor(ord.u0(ord.A8, krdVar));
            y66Var.Z(d5eVar);
            y66Var.d0(an.M(16.0f), 0.0f);
        } else if (z) {
            y66Var.Z(ord.Z(an.M(16.0f), ord.u0(ord.X5, krdVar)));
            y66Var.Y(5);
        } else {
            int M2 = an.M(5.0f);
            int M3 = an.M(5.0f);
            int u0 = ord.u0(ord.X5, krdVar);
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
            y66Var.Z(shapeDrawable);
        }
        y66Var.c0();
        return r15;
    }

    public final void m() {
        vr1 vr1Var = this.V;
        if (vr1Var != null) {
            vr1Var.run();
        }
        f();
        float h = h(i5e.b);
        float Y1 = an.Y1(h, -an.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(Y1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = ord.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        krd krdVar = this.h;
        qsd.s(imageView, i, krdVar, mode);
        qsd.s(this.J, i, krdVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        a5e a5eVar = this.y;
        boolean canScrollHorizontally = a5eVar.canScrollHorizontally(-1);
        a5eVar.j3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            a5eVar.B0(0);
        }
        c5e c5eVar = this.N;
        boolean canScrollVertically = c5eVar.canScrollVertically(-1);
        c5eVar.j3.O(true);
        if (!canScrollVertically) {
            c5eVar.B0(0);
        }
        an.h3(new u4e(this, b));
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
        a5e a5eVar = this.y;
        a5eVar.j3.O(true);
        a5eVar.invalidate();
        this.N.j3.O(true);
        l5e l5eVar = this.H;
        if (l5eVar != null) {
            l5eVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(jhe jheVar) {
        this.m0 = jheVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(jhe jheVar) {
        this.k0 = jheVar;
    }

    public void setSideMenuBackgroundDrawable(eo0 eo0Var) {
        this.R = eo0Var;
        eo0Var.s(an.M(16.0f));
        this.R.r(an.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(eo0 eo0Var) {
        this.S = eo0Var;
        eo0Var.s(an.M(18.0f));
        this.S.r(an.M(7.0f));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
