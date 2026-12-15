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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rbc extends FrameLayout implements nv7, pb4, vxb {
    public final qbc E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final hbc K;
    public long L;
    public long M;
    public final on0 N;
    public rm0 O;
    public rm0 P;
    public float Q;
    public float R;
    public iq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final on0 a;
    public boolean a0;
    public final on0 b;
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
    public final yxb h;
    public qmc h0;
    public Runnable i0;
    public qmc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final fbc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [ebc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ebc] */
    public rbc(Activity activity, gw1 gw1Var, int i, long j, boolean z, yxb yxbVar) {
        super(activity);
        ViewGroup viewGroup;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.N = new on0(0, new yac(this), f73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = yxbVar;
        long j2 = -j;
        this.n = bf2.p0(lj7.s1(i).M0(Long.valueOf(j2)));
        boolean x = rlc.x(lj7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !d37.v("topics_end_reached_", j2, dlc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, h3f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, h3f.d(64, -1.0f, rv7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        fbc fbcVar = new fbc(this, activity, i, new qmc(this) { // from class: ebc
            public final /* synthetic */ rbc b;

            {
                this.b = this;
            }

            @Override // qmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                rbc rbcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z6 = rbcVar.r;
                        int i3 = rbcVar.e;
                        lj7 s1 = lj7.s1(i3);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i3).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z7 = rbcVar.n;
                        int i4 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            rjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((gic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        rjcVar.L();
                                        z3 = false;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z7) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        z8c z8cVar3 = z8cVar2;
                        if (z3) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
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
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = io4.g(((gic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z9 = rbcVar.n;
                        int i9 = rbcVar.e;
                        lj7 s12 = lj7.s1(i9);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i9).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i9).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z10 = rbcVar.r;
                        if (!z10) {
                            int i10 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            rjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        rjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i13 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i14 = pbc.b;
                                gic M12 = gic.M(pbc.class);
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
        }, new yac(this), new yac(this), yxbVar);
        this.y = fbcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        fbcVar.L1(new qmc(this) { // from class: ebc
            public final /* synthetic */ rbc b;

            {
                this.b = this;
            }

            @Override // qmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                rbc rbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z6 = rbcVar.r;
                        int i3 = rbcVar.e;
                        lj7 s1 = lj7.s1(i3);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i3).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z7 = rbcVar.n;
                        int i4 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            rjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((gic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        rjcVar.L();
                                        z3 = false;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z7) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        z8c z8cVar3 = z8cVar2;
                        if (z3) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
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
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = io4.g(((gic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z9 = rbcVar.n;
                        int i9 = rbcVar.e;
                        lj7 s12 = lj7.s1(i9);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i9).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i9).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z10 = rbcVar.r;
                        if (!z10) {
                            int i10 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            rjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        rjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i13 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i14 = pbc.b;
                                gic M12 = gic.M(pbc.class);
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
        fbcVar.setWillNotDraw(false);
        fbcVar.h3.r = false;
        fbcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) fbcVar, (byte) 8);
        fbcVar.g3 = wh2Var;
        fbcVar.setLayoutManager(wh2Var);
        frameLayout.addView(fbcVar, h3f.d(-1, -1.0f, rv7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        fbcVar.k(new gbc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            qbc qbcVar = new qbc(i, yxbVar, activity);
            this.E = qbcVar;
            qbcVar.c(true, false, this.f0 == 0);
            qbcVar.setOnClickListener(new View.OnClickListener(this) { // from class: cbc
                public final /* synthetic */ rbc b;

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
                    rbc rbcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = rbcVar.U;
                            if (!z4 && rbcVar.T && rbcVar.d0 == null && !rbcVar.W) {
                                if (!rbcVar.d) {
                                    rbcVar.d = true;
                                    rbcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = rbcVar.d0) != null) {
                                rbcVar.a(z3);
                                break;
                            } else {
                                rbcVar.a(z3);
                            }
                            break;
                        case 1:
                            hbc hbcVar = rbcVar.K;
                            hbcVar.G1(false);
                            fbc fbcVar2 = rbcVar.y;
                            fbcVar2.G1(false);
                            rbcVar.N.a(false, true);
                            bm.Y3(hbcVar);
                            bm.Y3(fbcVar2);
                            break;
                        default:
                            rbcVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(qbcVar, h3f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        hbc hbcVar = new hbc(activity, i, new qmc(this) { // from class: ebc
            public final /* synthetic */ rbc b;

            {
                this.b = this;
            }

            @Override // qmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                rbc rbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z6 = rbcVar.r;
                        int i3 = rbcVar.e;
                        lj7 s1 = lj7.s1(i3);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i3).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z7 = rbcVar.n;
                        int i4 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            rjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((gic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        rjcVar.L();
                                        z3 = false;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z7) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        z8c z8cVar3 = z8cVar2;
                        if (z3) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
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
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = io4.g(((gic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z9 = rbcVar.n;
                        int i9 = rbcVar.e;
                        lj7 s12 = lj7.s1(i9);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i9).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i9).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z10 = rbcVar.r;
                        if (!z10) {
                            int i10 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            rjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        rjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i13 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i14 = pbc.b;
                                gic M12 = gic.M(pbc.class);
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
        }, new yac(this), new yac(this), yxbVar);
        this.K = hbcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        hbcVar.L1(new qmc(this) { // from class: ebc
            public final /* synthetic */ rbc b;

            {
                this.b = this;
            }

            @Override // qmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                z8c z8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                rbc rbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        rjc rjcVar = (rjc) obj2;
                        boolean z6 = rbcVar.r;
                        int i3 = rbcVar.e;
                        lj7 s1 = lj7.s1(i3);
                        long j8 = rbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(j8));
                        z8c z8cVar2 = lj7.s1(i3).j4;
                        ArrayList l = z8cVar2.l(j9);
                        boolean z7 = rbcVar.n;
                        int i4 = lbc.b;
                        gic M = gic.M(lbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(rbcVar.f0 == 0);
                        arrayList.add(M);
                        if (l != null) {
                            int size = l.size();
                            int i5 = 0;
                            z3 = false;
                            while (i5 < size) {
                                Object obj3 = l.get(i5);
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
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            rjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((gic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        rjcVar.L();
                                        z3 = false;
                                    }
                                    gic M2 = gic.M(lbc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = si3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = rbcVar.f0;
                                    if (z7) {
                                        z8cVar = z8cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        z8cVar = z8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    z8cVar2 = z8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        z8c z8cVar3 = z8cVar2;
                        if (z3) {
                            rjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !z8cVar3.e(j9) && rbcVar.w) {
                            gic M3 = gic.M(lbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            gic M4 = gic.M(lbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            gic M5 = gic.M(lbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || rlc.x(X1)) {
                                gic M6 = gic.M(lbc.class);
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
                        long j11 = rbcVar.f;
                        z8c z8cVar4 = lj7.s1(rbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = io4.g(((gic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        z8cVar4.w(arrayList3, j12);
                        z8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        rjc rjcVar2 = (rjc) obj2;
                        boolean z9 = rbcVar.n;
                        int i9 = rbcVar.e;
                        lj7 s12 = lj7.s1(i9);
                        long j13 = rbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = lj7.s1(i9).X1(Long.valueOf(j13));
                        z8c z8cVar5 = lj7.s1(i9).j4;
                        ArrayList l2 = z8cVar5.l(j14);
                        boolean z10 = rbcVar.r;
                        if (!z10) {
                            int i10 = pbc.b;
                            gic M7 = gic.M(pbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(rbcVar.f0 == 0);
                            arrayList4.add(M7);
                        }
                        if (l2 != null) {
                            int size2 = l2.size();
                            z5 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = l2.get(i11);
                                i11++;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj4;
                                TLRPC.User user = X12;
                                if (z10) {
                                    i2 = size2;
                                    if (tL_forumTopic2.id == 1) {
                                        X12 = user;
                                        size2 = i2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (rbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            rjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        rjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = pbc.b;
                                    gic M8 = gic.M(pbc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = si3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = rbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = si3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    M8.N(j6 == j7);
                                    arrayList4.add(M8);
                                    X12 = user;
                                    size2 = i2;
                                    j13 = j5;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        TLRPC.User user2 = X12;
                        if (z5) {
                            rjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !z8cVar5.e(j14) && rbcVar.w) {
                            int i13 = pbc.b;
                            gic M9 = gic.M(pbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            gic M10 = gic.M(pbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            gic M11 = gic.M(pbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || rlc.x(user2)) {
                                int i14 = pbc.b;
                                gic M12 = gic.M(pbc.class);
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
        hbcVar.h3.r = false;
        hbcVar.setClipToPadding(false);
        hbcVar.setClipChildren(false);
        viewGroup2.addView(hbcVar, h3f.d(-1, -1.0f, rv7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        hbcVar.k(new gbc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: cbc
            public final /* synthetic */ rbc b;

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
                rbc rbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rbcVar.U;
                        if (!z4 && rbcVar.T && rbcVar.d0 == null && !rbcVar.W) {
                            if (!rbcVar.d) {
                                rbcVar.d = true;
                                rbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = rbcVar.d0) != null) {
                            rbcVar.a(z3);
                            break;
                        } else {
                            rbcVar.a(z3);
                        }
                        break;
                    case 1:
                        hbc hbcVar2 = rbcVar.K;
                        hbcVar2.G1(false);
                        fbc fbcVar2 = rbcVar.y;
                        fbcVar2.G1(false);
                        rbcVar.N.a(false, true);
                        bm.Y3(hbcVar2);
                        bm.Y3(fbcVar2);
                        break;
                    default:
                        rbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: cbc
            public final /* synthetic */ rbc b;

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
                rbc rbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rbcVar.U;
                        if (!z4 && rbcVar.T && rbcVar.d0 == null && !rbcVar.W) {
                            if (!rbcVar.d) {
                                rbcVar.d = true;
                                rbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = rbcVar.d0) != null) {
                            rbcVar.a(z3);
                            break;
                        } else {
                            rbcVar.a(z3);
                        }
                        break;
                    case 1:
                        hbc hbcVar2 = rbcVar.K;
                        hbcVar2.G1(false);
                        fbc fbcVar2 = rbcVar.y;
                        fbcVar2.G1(false);
                        rbcVar.N.a(false, true);
                        bm.Y3(hbcVar2);
                        bm.Y3(fbcVar2);
                        break;
                    default:
                        rbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, h3f.e(44, 36, 51));
        viewGroup2.addView(g2, h3f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: cbc
            public final /* synthetic */ rbc b;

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
                rbc rbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rbcVar.U;
                        if (!z4 && rbcVar.T && rbcVar.d0 == null && !rbcVar.W) {
                            if (!rbcVar.d) {
                                rbcVar.d = true;
                                rbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = rbcVar.d0) != null) {
                            rbcVar.a(z3);
                            break;
                        } else {
                            rbcVar.a(z3);
                        }
                        break;
                    case 1:
                        hbc hbcVar2 = rbcVar.K;
                        hbcVar2.G1(false);
                        fbc fbcVar2 = rbcVar.y;
                        fbcVar2.G1(false);
                        rbcVar.N.a(false, true);
                        bm.Y3(hbcVar2);
                        bm.Y3(fbcVar2);
                        break;
                    default:
                        rbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: cbc
            public final /* synthetic */ rbc b;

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
                rbc rbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = rbcVar.U;
                        if (!z4 && rbcVar.T && rbcVar.d0 == null && !rbcVar.W) {
                            if (!rbcVar.d) {
                                rbcVar.d = true;
                                rbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = rbcVar.d0) != null) {
                            rbcVar.a(z3);
                            break;
                        } else {
                            rbcVar.a(z3);
                        }
                        break;
                    case 1:
                        hbc hbcVar2 = rbcVar.K;
                        hbcVar2.G1(false);
                        fbc fbcVar2 = rbcVar.y;
                        fbcVar2.G1(false);
                        rbcVar.N.a(false, true);
                        bm.Y3(hbcVar2);
                        bm.Y3(fbcVar2);
                        break;
                    default:
                        rbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, h3f.e(44, 36, 51));
        viewGroup2.addView(g4, h3f.e(64, 48, 51));
        lj7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = lj7.s1(i).a4;
        if (z && d37.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && d37.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        r9f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = rv7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = lj7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            rv7.f(i2).n(this, i);
            rv7.f(i2).n(this, 2);
            return;
        }
        rv7.f(i2).b(this, i);
        rv7.f(i2).b(this, 2);
        z8c z8cVar = lj7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = z8cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        z8cVar.y(j3, true);
    }

    @Override // pb4
    public final void E(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            lj7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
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
        ofFloat.addUpdateListener(new tjb(this, (byte) 13));
        this.e0.addListener(new haa((byte) 9, this, z));
        this.e0.setInterpolator(cd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.t6));
    }

    public final void b() {
        int i = cyb.t6;
        yxb yxbVar = this.h;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.xi, yxbVar);
        int f = hp2.f(1.0f - this.V, u0, u02);
        int f2 = hp2.f(this.V, u0, u02);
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
        ArrayList l = lj7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = lj7.w5;
            if ((intValue & 512) > 0) {
                lj7.s1(this.e).j4.y(-j, false);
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
        on0 on0Var = this.N;
        float f = on0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(bm.U1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(bm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(bm.U1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - on0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(bm.U1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(bm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(bm.U1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float U1 = bm.U1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(nbc.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.X1(h(nbc.a), -bm.M(43.0f), 0));
        }
    }

    public nbc getCurrentTabsPosition() {
        return this.U ? nbc.b : this.T ? nbc.c : nbc.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(nbc nbcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (nbcVar == nbc.b) {
            return this.V * f;
        }
        if ((nbcVar != nbc.a || this.T) && !(nbcVar == nbc.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                fbc fbcVar = this.y;
                if (i >= fbcVar.getChildCount()) {
                    break;
                }
                gic G = fbcVar.h3.G(RecyclerView.T(fbcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                hbc hbcVar = this.K;
                if (i2 >= hbcVar.getChildCount()) {
                    break;
                }
                gic G2 = hbcVar.h3.G(RecyclerView.T(hbcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        z8c z8cVar = lj7.s1(this.e).j4;
        long j = this.f;
        if (z8cVar.e(-j)) {
            return;
        }
        z8cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            qmc qmcVar = this.j0;
            if (qmcVar != null) {
                qmcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        qmc qmcVar2 = this.h0;
        if (qmcVar2 != null) {
            qmcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        gw1 gw1Var;
        TLRPC.Chat chat;
        final rbc rbcVar;
        rbc rbcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final rbc rbcVar3;
        final s06 s06Var;
        String M02;
        int i4;
        int i5 = this.e;
        final lj7 s1 = lj7.s1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        gw1 gw1Var2 = this.s;
        final s06 L = s06.L(gw1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (bf2.p0(M03)) {
            long n = si3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            s06Var = L;
            s06Var.b(R.drawable.msg_clear, hi6.M0(2131752048, null), new ba9((Object) this, (Object) s06Var, n, (Object) chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (bf2.p0(chat2) && bf2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = lj7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X12 = lj7.s1(i5).X1(Long.valueOf(n));
            if (X12 != null && bf2.w(2, M04)) {
                s06Var.b(R.drawable.msg_remove, hi6.M0(2131753712, null), null, false);
                c8 B = s06Var.B();
                B.setVisibility(8);
                lj7 s12 = lj7.s1(i5);
                vy5 vy5Var = new vy5(this, B, s06Var, j2, X12, M04, (byte) 3);
                s06Var = s06Var;
                s12.K0(M04, X12, vy5Var);
            }
            rbcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (bf2.y(15, chat3) || rlc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751411;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751412;
                }
                String M05 = hi6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                gw1Var = gw1Var2;
                chat = chat3;
                rbcVar = this;
                L.b(i6, M05, new Runnable(rbcVar) { // from class: abc
                    public final /* synthetic */ rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var2 = L;
                        rbc rbcVar4 = this.b;
                        switch (b4) {
                            case 0:
                                s06Var2.v();
                                s1.j4.t(-rbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rbcVar4.s);
                                break;
                            default:
                                s06Var2.v();
                                long j4 = rbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                lj7 lj7Var = s1;
                                lj7Var.w3(j4, j5);
                                long j6 = rbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                lj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                zl7.a0(rbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, hi6.M0(2131750664, null), new zac(rbcVar, b), false);
                }
            } else {
                rbcVar = this;
                gw1Var = gw1Var2;
                chat = chat3;
            }
            if (bf2.y(15, chat) || rlc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, hi6.M0(2131751175, null), new Runnable(rbcVar) { // from class: bbc
                    public final /* synthetic */ rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var2 = L;
                        switch (b4) {
                            case 0:
                                s06Var2.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                s06Var2.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                s06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = hi6.M0(2131748399, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(rbcVar) { // from class: abc
                    public final /* synthetic */ rbc b;

                    {
                        this.b = rbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var2 = L;
                        rbc rbcVar4 = this.b;
                        switch (b42) {
                            case 0:
                                s06Var2.v();
                                s1.j4.t(-rbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, rbcVar4.s);
                                break;
                            default:
                                s06Var2.v();
                                long j4 = rbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                lj7 lj7Var = s1;
                                lj7Var.w3(j4, j5);
                                long j6 = rbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                lj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                zl7.a0(rbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                rbcVar2 = rbcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                rbcVar2 = rbcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            yxb resourceProvider = gw1Var.getResourceProvider();
            long j5 = rbcVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            s06 M = L.M();
            M.b(R.drawable.msg_arrow_back, hi6.M0(2131753742, null), new uo1(L, b2), false);
            gw1 gw1Var3 = gw1Var;
            M.b(R.drawable.msg_tone_on, hi6.M0(2131744909, null), new ug7(L, currentAccount, j5, j4, M, gw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, hi6.M0(2131748019, null), new mv6((Object) L, (Object) resourceProvider, currentAccount, (Object) ke2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, hi6.M0(2131747559, null), new xz4((Object) L, j5, j4, (Object) gw1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, gw1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(rbcVar2.f, tL_forumTopic2.id, null)) {
                M0 = hi6.M0(2131743407, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = hi6.M0(2131748025, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            rbcVar3 = this;
            s06Var = L;
            s06Var.b(i7, M0, new n6b((Object) rbcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (bf2.i(i5, chat4, tL_forumTopic) && !rlc.w(X1)) {
                if (tL_forumTopic.closed) {
                    M02 = hi6.M0(2131745723, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = hi6.M0(2131751998, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                s06Var.b(i4, M02, new Runnable(rbcVar3) { // from class: bbc
                    public final /* synthetic */ rbc b;

                    {
                        this.b = rbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var2 = s06Var;
                        switch (b42) {
                            case 0:
                                s06Var2.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                s06Var2.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                s06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (bf2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                s06Var.b(R.drawable.msg_delete, hi6.J0(1, "DeleteTopics"), new Runnable(rbcVar3) { // from class: bbc
                    public final /* synthetic */ rbc b;

                    {
                        this.b = rbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        rbc rbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        s06 s06Var2 = s06Var;
                        switch (b42) {
                            case 0:
                                s06Var2.v();
                                rbcVar4.s.presentFragment(f8c.g0(-rbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                s06Var2.v();
                                lj7.s1(rbcVar4.e).j4.z(tL_forumTopic3.id, -rbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                s06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                rbc rbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rbcVar5.getContext());
                                String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = rbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = hi6.a0(null, null, 2131751457, lj7.s1(rbcVar5.e).j4.f(-rbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = hi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new xp1(rbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof mbc;
        yxb yxbVar = rbcVar3.h;
        if (z2) {
            ibc ibcVar = new ibc();
            Paint paint = new Paint((int) r15);
            ibcVar.a = paint;
            ibcVar.b = new RectF();
            paint.setColor(cyb.u0(cyb.A8, yxbVar));
            s06Var.Z(ibcVar);
            s06Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            s06Var.Z(cyb.Y(bm.M(16.0f), cyb.u0(cyb.X5, yxbVar)));
            s06Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = cyb.u0(cyb.X5, yxbVar);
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
            s06Var.Z(shapeDrawable);
        }
        s06Var.c0();
        return r15;
    }

    public final void m() {
        iq1 iq1Var = this.S;
        if (iq1Var != null) {
            iq1Var.run();
        }
        f();
        float h = h(nbc.b);
        float X1 = bm.X1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = cyb.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        yxb yxbVar = this.h;
        ezb.s(imageView, i, yxbVar, mode);
        ezb.s(this.G, i, yxbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        fbc fbcVar = this.y;
        boolean canScrollHorizontally = fbcVar.canScrollHorizontally(-1);
        fbcVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            fbcVar.A0(0);
        }
        hbc hbcVar = this.K;
        boolean canScrollVertically = hbcVar.canScrollVertically(-1);
        hbcVar.h3.O(true);
        if (!canScrollVertically) {
            hbcVar.A0(0);
        }
        bm.f3(new zac(this, b));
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
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.f0 = j;
        fbc fbcVar = this.y;
        fbcVar.h3.O(true);
        fbcVar.invalidate();
        this.K.h3.O(true);
        qbc qbcVar = this.E;
        if (qbcVar != null) {
            qbcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(qmc qmcVar) {
        this.j0 = qmcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(qmc qmcVar) {
        this.h0 = qmcVar;
    }

    public void setSideMenuBackgroundDrawable(rm0 rm0Var) {
        this.O = rm0Var;
        rm0Var.s(bm.M(16.0f));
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

    public void setTopMenuBackgroundDrawable(rm0 rm0Var) {
        this.P = rm0Var;
        rm0Var.s(bm.M(18.0f));
        this.P.r(bm.M(7.0f));
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        m();
    }

    @Override // vxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
