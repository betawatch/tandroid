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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tbc extends FrameLayout implements ov7, qb4, xxb {
    public final sbc E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final jbc K;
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
    public final ayb h;
    public smc h0;
    public Runnable i0;
    public smc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final hbc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [gbc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [gbc] */
    public tbc(Activity activity, gw1 gw1Var, int i, long j, boolean z, ayb aybVar) {
        super(activity);
        ViewGroup viewGroup;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.N = new on0(0, new abc(this), f73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = aybVar;
        long j2 = -j;
        this.n = bf2.p0(mj7.s1(i).M0(Long.valueOf(j2)));
        boolean x = tlc.x(mj7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !e37.v("topics_end_reached_", j2, glc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, j3f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, j3f.d(64, -1.0f, sv7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        hbc hbcVar = new hbc(this, activity, i, new smc(this) { // from class: gbc
            public final /* synthetic */ tbc b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                b9c b9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                tbc tbcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        boolean z6 = tbcVar.r;
                        int i3 = tbcVar.e;
                        mj7 s1 = mj7.s1(i3);
                        long j8 = tbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(j8));
                        b9c b9cVar2 = mj7.s1(i3).j4;
                        ArrayList l = b9cVar2.l(j9);
                        boolean z7 = tbcVar.n;
                        int i4 = nbc.b;
                        iic M = iic.M(nbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            tjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((iic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        tjcVar.L();
                                        z3 = false;
                                    }
                                    iic M2 = iic.M(nbc.class);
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
                                    long j10 = tbcVar.f0;
                                    if (z7) {
                                        b9cVar = b9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        b9cVar = b9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    b9cVar2 = b9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        b9c b9cVar3 = b9cVar2;
                        if (z3) {
                            tjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !b9cVar3.e(j9) && tbcVar.w) {
                            iic M3 = iic.M(nbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            iic M4 = iic.M(nbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            iic M5 = iic.M(nbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || tlc.x(X1)) {
                                iic M6 = iic.M(nbc.class);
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
                        long j11 = tbcVar.f;
                        b9c b9cVar4 = mj7.s1(tbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((iic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        b9cVar4.w(arrayList3, j12);
                        b9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        tjc tjcVar2 = (tjc) obj2;
                        boolean z9 = tbcVar.n;
                        int i9 = tbcVar.e;
                        mj7 s12 = mj7.s1(i9);
                        long j13 = tbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = mj7.s1(i9).X1(Long.valueOf(j13));
                        b9c b9cVar5 = mj7.s1(i9).j4;
                        ArrayList l2 = b9cVar5.l(j14);
                        boolean z10 = tbcVar.r;
                        if (!z10) {
                            int i10 = rbc.b;
                            iic M7 = iic.M(rbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            tjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        tjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = rbc.b;
                                    iic M8 = iic.M(rbc.class);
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
                                    long j15 = tbcVar.f0;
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
                            tjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !b9cVar5.e(j14) && tbcVar.w) {
                            int i13 = rbc.b;
                            iic M9 = iic.M(rbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            iic M10 = iic.M(rbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            iic M11 = iic.M(rbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || tlc.x(user2)) {
                                int i14 = rbc.b;
                                iic M12 = iic.M(rbc.class);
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
        }, new abc(this), new abc(this), aybVar);
        this.y = hbcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        hbcVar.L1(new smc(this) { // from class: gbc
            public final /* synthetic */ tbc b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                b9c b9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                tbc tbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        boolean z6 = tbcVar.r;
                        int i3 = tbcVar.e;
                        mj7 s1 = mj7.s1(i3);
                        long j8 = tbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(j8));
                        b9c b9cVar2 = mj7.s1(i3).j4;
                        ArrayList l = b9cVar2.l(j9);
                        boolean z7 = tbcVar.n;
                        int i4 = nbc.b;
                        iic M = iic.M(nbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            tjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((iic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        tjcVar.L();
                                        z3 = false;
                                    }
                                    iic M2 = iic.M(nbc.class);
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
                                    long j10 = tbcVar.f0;
                                    if (z7) {
                                        b9cVar = b9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        b9cVar = b9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    b9cVar2 = b9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        b9c b9cVar3 = b9cVar2;
                        if (z3) {
                            tjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !b9cVar3.e(j9) && tbcVar.w) {
                            iic M3 = iic.M(nbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            iic M4 = iic.M(nbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            iic M5 = iic.M(nbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || tlc.x(X1)) {
                                iic M6 = iic.M(nbc.class);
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
                        long j11 = tbcVar.f;
                        b9c b9cVar4 = mj7.s1(tbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((iic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        b9cVar4.w(arrayList3, j12);
                        b9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        tjc tjcVar2 = (tjc) obj2;
                        boolean z9 = tbcVar.n;
                        int i9 = tbcVar.e;
                        mj7 s12 = mj7.s1(i9);
                        long j13 = tbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = mj7.s1(i9).X1(Long.valueOf(j13));
                        b9c b9cVar5 = mj7.s1(i9).j4;
                        ArrayList l2 = b9cVar5.l(j14);
                        boolean z10 = tbcVar.r;
                        if (!z10) {
                            int i10 = rbc.b;
                            iic M7 = iic.M(rbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            tjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        tjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = rbc.b;
                                    iic M8 = iic.M(rbc.class);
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
                                    long j15 = tbcVar.f0;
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
                            tjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !b9cVar5.e(j14) && tbcVar.w) {
                            int i13 = rbc.b;
                            iic M9 = iic.M(rbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            iic M10 = iic.M(rbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            iic M11 = iic.M(rbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || tlc.x(user2)) {
                                int i14 = rbc.b;
                                iic M12 = iic.M(rbc.class);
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
        hbcVar.setWillNotDraw(false);
        hbcVar.h3.r = false;
        hbcVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) hbcVar, (byte) 8);
        hbcVar.g3 = wh2Var;
        hbcVar.setLayoutManager(wh2Var);
        frameLayout.addView(hbcVar, j3f.d(-1, -1.0f, sv7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        hbcVar.k(new ibc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            sbc sbcVar = new sbc(i, aybVar, activity);
            this.E = sbcVar;
            sbcVar.c(true, false, this.f0 == 0);
            sbcVar.setOnClickListener(new View.OnClickListener(this) { // from class: ebc
                public final /* synthetic */ tbc b;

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
                    tbc tbcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = tbcVar.U;
                            if (!z4 && tbcVar.T && tbcVar.d0 == null && !tbcVar.W) {
                                if (!tbcVar.d) {
                                    tbcVar.d = true;
                                    tbcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = tbcVar.d0) != null) {
                                tbcVar.a(z3);
                                break;
                            } else {
                                tbcVar.a(z3);
                            }
                            break;
                        case 1:
                            jbc jbcVar = tbcVar.K;
                            jbcVar.G1(false);
                            hbc hbcVar2 = tbcVar.y;
                            hbcVar2.G1(false);
                            tbcVar.N.a(false, true);
                            bm.Y3(jbcVar);
                            bm.Y3(hbcVar2);
                            break;
                        default:
                            tbcVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(sbcVar, j3f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        jbc jbcVar = new jbc(activity, i, new smc(this) { // from class: gbc
            public final /* synthetic */ tbc b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                b9c b9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                tbc tbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        boolean z6 = tbcVar.r;
                        int i3 = tbcVar.e;
                        mj7 s1 = mj7.s1(i3);
                        long j8 = tbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(j8));
                        b9c b9cVar2 = mj7.s1(i3).j4;
                        ArrayList l = b9cVar2.l(j9);
                        boolean z7 = tbcVar.n;
                        int i4 = nbc.b;
                        iic M = iic.M(nbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            tjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((iic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        tjcVar.L();
                                        z3 = false;
                                    }
                                    iic M2 = iic.M(nbc.class);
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
                                    long j10 = tbcVar.f0;
                                    if (z7) {
                                        b9cVar = b9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        b9cVar = b9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    b9cVar2 = b9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        b9c b9cVar3 = b9cVar2;
                        if (z3) {
                            tjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !b9cVar3.e(j9) && tbcVar.w) {
                            iic M3 = iic.M(nbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            iic M4 = iic.M(nbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            iic M5 = iic.M(nbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || tlc.x(X1)) {
                                iic M6 = iic.M(nbc.class);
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
                        long j11 = tbcVar.f;
                        b9c b9cVar4 = mj7.s1(tbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((iic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        b9cVar4.w(arrayList3, j12);
                        b9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        tjc tjcVar2 = (tjc) obj2;
                        boolean z9 = tbcVar.n;
                        int i9 = tbcVar.e;
                        mj7 s12 = mj7.s1(i9);
                        long j13 = tbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = mj7.s1(i9).X1(Long.valueOf(j13));
                        b9c b9cVar5 = mj7.s1(i9).j4;
                        ArrayList l2 = b9cVar5.l(j14);
                        boolean z10 = tbcVar.r;
                        if (!z10) {
                            int i10 = rbc.b;
                            iic M7 = iic.M(rbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            tjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        tjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = rbc.b;
                                    iic M8 = iic.M(rbc.class);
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
                                    long j15 = tbcVar.f0;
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
                            tjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !b9cVar5.e(j14) && tbcVar.w) {
                            int i13 = rbc.b;
                            iic M9 = iic.M(rbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            iic M10 = iic.M(rbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            iic M11 = iic.M(rbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || tlc.x(user2)) {
                                int i14 = rbc.b;
                                iic M12 = iic.M(rbc.class);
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
        }, new abc(this), new abc(this), aybVar);
        this.K = jbcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        jbcVar.L1(new smc(this) { // from class: gbc
            public final /* synthetic */ tbc b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                b9c b9cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                tbc tbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        boolean z6 = tbcVar.r;
                        int i3 = tbcVar.e;
                        mj7 s1 = mj7.s1(i3);
                        long j8 = tbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(j8));
                        b9c b9cVar2 = mj7.s1(i3).j4;
                        ArrayList l = b9cVar2.l(j9);
                        boolean z7 = tbcVar.n;
                        int i4 = nbc.b;
                        iic M = iic.M(nbc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            tjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((iic) o40.h(1, arrayList)).z |= 8;
                                        }
                                        tjcVar.L();
                                        z3 = false;
                                    }
                                    iic M2 = iic.M(nbc.class);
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
                                    long j10 = tbcVar.f0;
                                    if (z7) {
                                        b9cVar = b9cVar2;
                                        j4 = si3.n(tL_forumTopic.from_id);
                                    } else {
                                        b9cVar = b9cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    b9cVar2 = b9cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        b9c b9cVar3 = b9cVar2;
                        if (z3) {
                            tjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !b9cVar3.e(j9) && tbcVar.w) {
                            iic M3 = iic.M(nbc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            iic M4 = iic.M(nbc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            iic M5 = iic.M(nbc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || tlc.x(X1)) {
                                iic M6 = iic.M(nbc.class);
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
                        long j11 = tbcVar.f;
                        b9c b9cVar4 = mj7.s1(tbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = jo4.g(((iic) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        b9cVar4.w(arrayList3, j12);
                        b9cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        tjc tjcVar2 = (tjc) obj2;
                        boolean z9 = tbcVar.n;
                        int i9 = tbcVar.e;
                        mj7 s12 = mj7.s1(i9);
                        long j13 = tbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = mj7.s1(i9).X1(Long.valueOf(j13));
                        b9c b9cVar5 = mj7.s1(i9).j4;
                        ArrayList l2 = b9cVar5.l(j14);
                        boolean z10 = tbcVar.r;
                        if (!z10) {
                            int i10 = rbc.b;
                            iic M7 = iic.M(rbc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(tbcVar.f0 == 0);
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
                                if (tbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            tjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        tjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = rbc.b;
                                    iic M8 = iic.M(rbc.class);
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
                                    long j15 = tbcVar.f0;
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
                            tjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !b9cVar5.e(j14) && tbcVar.w) {
                            int i13 = rbc.b;
                            iic M9 = iic.M(rbc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            iic M10 = iic.M(rbc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            iic M11 = iic.M(rbc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || tlc.x(user2)) {
                                int i14 = rbc.b;
                                iic M12 = iic.M(rbc.class);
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
        jbcVar.h3.r = false;
        jbcVar.setClipToPadding(false);
        jbcVar.setClipChildren(false);
        viewGroup2.addView(jbcVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        jbcVar.k(new ibc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: ebc
            public final /* synthetic */ tbc b;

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
                tbc tbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = tbcVar.U;
                        if (!z4 && tbcVar.T && tbcVar.d0 == null && !tbcVar.W) {
                            if (!tbcVar.d) {
                                tbcVar.d = true;
                                tbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = tbcVar.d0) != null) {
                            tbcVar.a(z3);
                            break;
                        } else {
                            tbcVar.a(z3);
                        }
                        break;
                    case 1:
                        jbc jbcVar2 = tbcVar.K;
                        jbcVar2.G1(false);
                        hbc hbcVar2 = tbcVar.y;
                        hbcVar2.G1(false);
                        tbcVar.N.a(false, true);
                        bm.Y3(jbcVar2);
                        bm.Y3(hbcVar2);
                        break;
                    default:
                        tbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: ebc
            public final /* synthetic */ tbc b;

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
                tbc tbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = tbcVar.U;
                        if (!z4 && tbcVar.T && tbcVar.d0 == null && !tbcVar.W) {
                            if (!tbcVar.d) {
                                tbcVar.d = true;
                                tbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = tbcVar.d0) != null) {
                            tbcVar.a(z3);
                            break;
                        } else {
                            tbcVar.a(z3);
                        }
                        break;
                    case 1:
                        jbc jbcVar2 = tbcVar.K;
                        jbcVar2.G1(false);
                        hbc hbcVar2 = tbcVar.y;
                        hbcVar2.G1(false);
                        tbcVar.N.a(false, true);
                        bm.Y3(jbcVar2);
                        bm.Y3(hbcVar2);
                        break;
                    default:
                        tbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, j3f.e(44, 36, 51));
        viewGroup2.addView(g2, j3f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: ebc
            public final /* synthetic */ tbc b;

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
                tbc tbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = tbcVar.U;
                        if (!z4 && tbcVar.T && tbcVar.d0 == null && !tbcVar.W) {
                            if (!tbcVar.d) {
                                tbcVar.d = true;
                                tbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = tbcVar.d0) != null) {
                            tbcVar.a(z3);
                            break;
                        } else {
                            tbcVar.a(z3);
                        }
                        break;
                    case 1:
                        jbc jbcVar2 = tbcVar.K;
                        jbcVar2.G1(false);
                        hbc hbcVar2 = tbcVar.y;
                        hbcVar2.G1(false);
                        tbcVar.N.a(false, true);
                        bm.Y3(jbcVar2);
                        bm.Y3(hbcVar2);
                        break;
                    default:
                        tbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: ebc
            public final /* synthetic */ tbc b;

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
                tbc tbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = tbcVar.U;
                        if (!z4 && tbcVar.T && tbcVar.d0 == null && !tbcVar.W) {
                            if (!tbcVar.d) {
                                tbcVar.d = true;
                                tbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = tbcVar.d0) != null) {
                            tbcVar.a(z3);
                            break;
                        } else {
                            tbcVar.a(z3);
                        }
                        break;
                    case 1:
                        jbc jbcVar2 = tbcVar.K;
                        jbcVar2.G1(false);
                        hbc hbcVar2 = tbcVar.y;
                        hbcVar2.G1(false);
                        tbcVar.N.a(false, true);
                        bm.Y3(jbcVar2);
                        bm.Y3(hbcVar2);
                        break;
                    default:
                        tbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, j3f.e(44, 36, 51));
        viewGroup2.addView(g4, j3f.e(64, 48, 51));
        mj7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = mj7.s1(i).a4;
        if (z && e37.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && e37.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        t9f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = sv7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = mj7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            sv7.f(i2).n(this, i);
            sv7.f(i2).n(this, 2);
            return;
        }
        sv7.f(i2).b(this, i);
        sv7.f(i2).b(this, 2);
        b9c b9cVar = mj7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = b9cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        b9cVar.y(j3, true);
    }

    @Override // qb4
    public final void E(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            mj7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        ofFloat.addUpdateListener(new wjb(this, (byte) 13));
        this.e0.addListener(new iaa((byte) 9, this, z));
        this.e0.setInterpolator(cd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t6));
    }

    public final void b() {
        int i = eyb.t6;
        ayb aybVar = this.h;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.xi, aybVar);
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
        ArrayList l = mj7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = mj7.w5;
            if ((intValue & 512) > 0) {
                mj7.s1(this.e).j4.y(-j, false);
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
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(pbc.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.X1(h(pbc.a), -bm.M(43.0f), 0));
        }
    }

    public pbc getCurrentTabsPosition() {
        return this.U ? pbc.b : this.T ? pbc.c : pbc.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(pbc pbcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (pbcVar == pbc.b) {
            return this.V * f;
        }
        if ((pbcVar != pbc.a || this.T) && !(pbcVar == pbc.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                hbc hbcVar = this.y;
                if (i >= hbcVar.getChildCount()) {
                    break;
                }
                iic G = hbcVar.h3.G(RecyclerView.T(hbcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                jbc jbcVar = this.K;
                if (i2 >= jbcVar.getChildCount()) {
                    break;
                }
                iic G2 = jbcVar.h3.G(RecyclerView.T(jbcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        b9c b9cVar = mj7.s1(this.e).j4;
        long j = this.f;
        if (b9cVar.e(-j)) {
            return;
        }
        b9cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            smc smcVar = this.j0;
            if (smcVar != null) {
                smcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        smc smcVar2 = this.h0;
        if (smcVar2 != null) {
            smcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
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
        final tbc tbcVar;
        tbc tbcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final tbc tbcVar3;
        final t06 t06Var;
        String M02;
        int i4;
        int i5 = this.e;
        final mj7 s1 = mj7.s1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        gw1 gw1Var2 = this.s;
        final t06 L = t06.L(gw1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (bf2.p0(M03)) {
            long n = si3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            t06Var = L;
            t06Var.b(R.drawable.msg_clear, ii6.M0(2131752048, null), new ca9((Object) this, (Object) t06Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (bf2.p0(chat2) && bf2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = mj7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X12 = mj7.s1(i5).X1(Long.valueOf(n));
            if (X12 != null && bf2.w(2, M04)) {
                t06Var.b(R.drawable.msg_remove, ii6.M0(2131753712, null), null, false);
                c8 B = t06Var.B();
                B.setVisibility(8);
                mj7 s12 = mj7.s1(i5);
                wy5 wy5Var = new wy5(this, B, t06Var, j2, X12, M04, (byte) 3);
                t06Var = t06Var;
                s12.K0(M04, X12, wy5Var);
            }
            tbcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (bf2.y(15, chat3) || tlc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751411;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751412;
                }
                String M05 = ii6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                gw1Var = gw1Var2;
                chat = chat3;
                tbcVar = this;
                L.b(i6, M05, new Runnable(tbcVar) { // from class: cbc
                    public final /* synthetic */ tbc b;

                    {
                        this.b = tbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        t06 t06Var2 = L;
                        tbc tbcVar4 = this.b;
                        switch (b4) {
                            case 0:
                                t06Var2.v();
                                s1.j4.t(-tbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, tbcVar4.s);
                                break;
                            default:
                                t06Var2.v();
                                long j4 = tbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                mj7 mj7Var = s1;
                                mj7Var.w3(j4, j5);
                                long j6 = tbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                mj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                am7.a0(tbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, ii6.M0(2131750664, null), new bbc(tbcVar, b), false);
                }
            } else {
                tbcVar = this;
                gw1Var = gw1Var2;
                chat = chat3;
            }
            if (bf2.y(15, chat) || tlc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, ii6.M0(2131751175, null), new Runnable(tbcVar) { // from class: dbc
                    public final /* synthetic */ tbc b;

                    {
                        this.b = tbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        tbc tbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        t06 t06Var2 = L;
                        switch (b4) {
                            case 0:
                                t06Var2.v();
                                tbcVar4.s.presentFragment(h8c.g0(-tbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                t06Var2.v();
                                mj7.s1(tbcVar4.e).j4.z(tL_forumTopic3.id, -tbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                t06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                tbc tbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tbcVar5.getContext());
                                String J0 = ii6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = tbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ii6.a0(null, null, 2131751457, mj7.s1(tbcVar5.e).j4.f(-tbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ii6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ii6.M0(2131751557, null), new xp1(tbcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), new trb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = ii6.M0(2131748399, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(tbcVar) { // from class: cbc
                    public final /* synthetic */ tbc b;

                    {
                        this.b = tbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        t06 t06Var2 = L;
                        tbc tbcVar4 = this.b;
                        switch (b42) {
                            case 0:
                                t06Var2.v();
                                s1.j4.t(-tbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, tbcVar4.s);
                                break;
                            default:
                                t06Var2.v();
                                long j4 = tbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                mj7 mj7Var = s1;
                                mj7Var.w3(j4, j5);
                                long j6 = tbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                mj7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                am7.a0(tbcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                tbcVar2 = tbcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                tbcVar2 = tbcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            ayb resourceProvider = gw1Var.getResourceProvider();
            long j5 = tbcVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            t06 M = L.M();
            M.b(R.drawable.msg_arrow_back, ii6.M0(2131753742, null), new uo1(L, b2), false);
            gw1 gw1Var3 = gw1Var;
            M.b(R.drawable.msg_tone_on, ii6.M0(2131744909, null), new vg7(L, currentAccount, j5, j4, M, gw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, ii6.M0(2131748019, null), new nv6((Object) L, (Object) resourceProvider, currentAccount, (Object) ke2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, ii6.M0(2131747559, null), new yz4((Object) L, j5, j4, (Object) gw1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, gw1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(tbcVar2.f, tL_forumTopic2.id, null)) {
                M0 = ii6.M0(2131743407, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = ii6.M0(2131748025, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            tbcVar3 = this;
            t06Var = L;
            t06Var.b(i7, M0, new o6b((Object) tbcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (bf2.i(i5, chat4, tL_forumTopic) && !tlc.w(X1)) {
                if (tL_forumTopic.closed) {
                    M02 = ii6.M0(2131745723, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = ii6.M0(2131751998, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                t06Var.b(i4, M02, new Runnable(tbcVar3) { // from class: dbc
                    public final /* synthetic */ tbc b;

                    {
                        this.b = tbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        tbc tbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        t06 t06Var2 = t06Var;
                        switch (b42) {
                            case 0:
                                t06Var2.v();
                                tbcVar4.s.presentFragment(h8c.g0(-tbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                t06Var2.v();
                                mj7.s1(tbcVar4.e).j4.z(tL_forumTopic3.id, -tbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                t06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                tbc tbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tbcVar5.getContext());
                                String J0 = ii6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = tbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ii6.a0(null, null, 2131751457, mj7.s1(tbcVar5.e).j4.f(-tbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ii6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ii6.M0(2131751557, null), new xp1(tbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), new trb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (bf2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                t06Var.b(R.drawable.msg_delete, ii6.J0(1, "DeleteTopics"), new Runnable(tbcVar3) { // from class: dbc
                    public final /* synthetic */ tbc b;

                    {
                        this.b = tbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        tbc tbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        t06 t06Var2 = t06Var;
                        switch (b42) {
                            case 0:
                                t06Var2.v();
                                tbcVar4.s.presentFragment(h8c.g0(-tbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                t06Var2.v();
                                mj7.s1(tbcVar4.e).j4.z(tL_forumTopic3.id, -tbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                t06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                tbc tbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tbcVar5.getContext());
                                String J0 = ii6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = tbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = ii6.a0(null, null, 2131751457, mj7.s1(tbcVar5.e).j4.f(-tbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = ii6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(ii6.M0(2131751557, null), new xp1(tbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), new trb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof obc;
        ayb aybVar = tbcVar3.h;
        if (z2) {
            kbc kbcVar = new kbc();
            Paint paint = new Paint((int) r15);
            kbcVar.a = paint;
            kbcVar.b = new RectF();
            paint.setColor(eyb.u0(eyb.A8, aybVar));
            t06Var.Z(kbcVar);
            t06Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            t06Var.Z(eyb.Y(bm.M(16.0f), eyb.u0(eyb.X5, aybVar)));
            t06Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = eyb.u0(eyb.X5, aybVar);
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
            t06Var.Z(shapeDrawable);
        }
        t06Var.c0();
        return r15;
    }

    public final void m() {
        iq1 iq1Var = this.S;
        if (iq1Var != null) {
            iq1Var.run();
        }
        f();
        float h = h(pbc.b);
        float X1 = bm.X1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = eyb.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        ayb aybVar = this.h;
        gzb.s(imageView, i, aybVar, mode);
        gzb.s(this.G, i, aybVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        hbc hbcVar = this.y;
        boolean canScrollHorizontally = hbcVar.canScrollHorizontally(-1);
        hbcVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            hbcVar.A0(0);
        }
        jbc jbcVar = this.K;
        boolean canScrollVertically = jbcVar.canScrollVertically(-1);
        jbcVar.h3.O(true);
        if (!canScrollVertically) {
            jbcVar.A0(0);
        }
        bm.f3(new bbc(this, b));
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
        hbc hbcVar = this.y;
        hbcVar.h3.O(true);
        hbcVar.invalidate();
        this.K.h3.O(true);
        sbc sbcVar = this.E;
        if (sbcVar != null) {
            sbcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(smc smcVar) {
        this.j0 = smcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(smc smcVar) {
        this.h0 = smcVar;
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

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        m();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
