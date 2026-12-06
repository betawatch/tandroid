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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d9c extends FrameLayout implements ut7, wa4, kvb {
    public final c9c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final t8c K;
    public long L;
    public long M;
    public final in0 N;
    public lm0 O;
    public lm0 P;
    public float Q;
    public float R;
    public hq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final in0 a;
    public boolean a0;
    public final in0 b;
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
    public final nvb h;
    public fkc h0;
    public Runnable i0;
    public fkc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final r8c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [q8c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [q8c] */
    public d9c(Activity activity, gw1 gw1Var, int i, long j, boolean z, nvb nvbVar) {
        super(activity);
        ViewGroup viewGroup;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, true);
        this.b = new in0(1, this, n63Var, 380L, false);
        this.N = new in0(0, new l8c(this), n63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = nvbVar;
        long j2 = -j;
        this.n = se2.p0(qh7.s1(i).M0(Long.valueOf(j2)));
        boolean x = ijc.x(qh7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !ez6.v("topics_end_reached_", j2, uic.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, n0f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, n0f.d(64, -1.0f, yt7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        r8c r8cVar = new r8c(this, activity, i, new fkc(this) { // from class: q8c
            public final /* synthetic */ d9c b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                l6c l6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                d9c d9cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z6 = d9cVar.r;
                        int i3 = d9cVar.e;
                        qh7 s1 = qh7.s1(i3);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i3).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z7 = d9cVar.n;
                        int i4 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(d9cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            hhcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yfc) f10.g(1, arrayList)).z |= 8;
                                        }
                                        hhcVar.L();
                                        z3 = false;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z7) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        l6c l6cVar3 = l6cVar2;
                        if (z3) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = xg4.g(((yfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z9 = d9cVar.n;
                        int i9 = d9cVar.e;
                        qh7 s12 = qh7.s1(i9);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i9).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i9).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z10 = d9cVar.r;
                        if (!z10) {
                            int i10 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(d9cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            hhcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        hhcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i13 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i14 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new l8c(this), new l8c(this), nvbVar);
        this.y = r8cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        r8cVar.L1(new fkc(this) { // from class: q8c
            public final /* synthetic */ d9c b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                l6c l6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                d9c d9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z6 = d9cVar.r;
                        int i3 = d9cVar.e;
                        qh7 s1 = qh7.s1(i3);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i3).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z7 = d9cVar.n;
                        int i4 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(d9cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            hhcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yfc) f10.g(1, arrayList)).z |= 8;
                                        }
                                        hhcVar.L();
                                        z3 = false;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z7) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        l6c l6cVar3 = l6cVar2;
                        if (z3) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = xg4.g(((yfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z9 = d9cVar.n;
                        int i9 = d9cVar.e;
                        qh7 s12 = qh7.s1(i9);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i9).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i9).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z10 = d9cVar.r;
                        if (!z10) {
                            int i10 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(d9cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            hhcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        hhcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i13 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i14 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        r8cVar.setWillNotDraw(false);
        r8cVar.h3.r = false;
        r8cVar.getContext();
        jh2 jh2Var = new jh2((ViewGroup) r8cVar, (byte) 8);
        r8cVar.g3 = jh2Var;
        r8cVar.setLayoutManager(jh2Var);
        frameLayout.addView(r8cVar, n0f.d(-1, -1.0f, yt7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        r8cVar.j(new s8c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            c9c c9cVar = new c9c(i, nvbVar, activity);
            this.E = c9cVar;
            c9cVar.c(true, false, this.f0 == 0);
            c9cVar.setOnClickListener(new View.OnClickListener(this) { // from class: o8c
                public final /* synthetic */ d9c b;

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
                    d9c d9cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = d9cVar.U;
                            if (!z4 && d9cVar.T && d9cVar.d0 == null && !d9cVar.W) {
                                if (!d9cVar.d) {
                                    d9cVar.d = true;
                                    d9cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = d9cVar.d0) != null) {
                                d9cVar.a(z3);
                                break;
                            } else {
                                d9cVar.a(z3);
                            }
                            break;
                        case 1:
                            t8c t8cVar = d9cVar.K;
                            t8cVar.G1(false);
                            r8c r8cVar2 = d9cVar.y;
                            r8cVar2.G1(false);
                            d9cVar.N.a(false, true);
                            ul.X3(t8cVar);
                            ul.X3(r8cVar2);
                            break;
                        default:
                            d9cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(c9cVar, n0f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        t8c t8cVar = new t8c(activity, i, new fkc(this) { // from class: q8c
            public final /* synthetic */ d9c b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                l6c l6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                d9c d9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z6 = d9cVar.r;
                        int i3 = d9cVar.e;
                        qh7 s1 = qh7.s1(i3);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i3).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z7 = d9cVar.n;
                        int i4 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(d9cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            hhcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yfc) f10.g(1, arrayList)).z |= 8;
                                        }
                                        hhcVar.L();
                                        z3 = false;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z7) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        l6c l6cVar3 = l6cVar2;
                        if (z3) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = xg4.g(((yfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z9 = d9cVar.n;
                        int i9 = d9cVar.e;
                        qh7 s12 = qh7.s1(i9);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i9).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i9).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z10 = d9cVar.r;
                        if (!z10) {
                            int i10 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(d9cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            hhcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        hhcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i13 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i14 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new l8c(this), new l8c(this), nvbVar);
        this.K = t8cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        t8cVar.L1(new fkc(this) { // from class: q8c
            public final /* synthetic */ d9c b;

            {
                this.b = this;
            }

            @Override // fkc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                l6c l6cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                d9c d9cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        hhc hhcVar = (hhc) obj2;
                        boolean z6 = d9cVar.r;
                        int i3 = d9cVar.e;
                        qh7 s1 = qh7.s1(i3);
                        long j8 = d9cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j8));
                        l6c l6cVar2 = qh7.s1(i3).j4;
                        ArrayList l = l6cVar2.l(j9);
                        boolean z7 = d9cVar.n;
                        int i4 = x8c.b;
                        yfc L = yfc.L(x8c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(d9cVar.f0 == 0);
                        arrayList.add(L);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            hhcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((yfc) f10.g(1, arrayList)).z |= 8;
                                        }
                                        hhcVar.L();
                                        z3 = false;
                                    }
                                    yfc L2 = yfc.L(x8c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = ai3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = d9cVar.f0;
                                    if (z7) {
                                        l6cVar = l6cVar2;
                                        j4 = ai3.n(tL_forumTopic.from_id);
                                    } else {
                                        l6cVar = l6cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    l6cVar2 = l6cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        l6c l6cVar3 = l6cVar2;
                        if (z3) {
                            hhcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !l6cVar3.e(j9) && d9cVar.w) {
                            yfc L3 = yfc.L(x8c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            yfc L4 = yfc.L(x8c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            yfc L5 = yfc.L(x8c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && se2.w(15, M0)) || ijc.x(X1)) {
                                yfc L6 = yfc.L(x8c.class);
                                L6.d = -2;
                                L6.C = -2L;
                                L6.H = null;
                                arrayList.add(L6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = d9cVar.f;
                        l6c l6cVar4 = qh7.s1(d9cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = xg4.g(((yfc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        l6cVar4.w(arrayList3, j12);
                        l6cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        hhc hhcVar2 = (hhc) obj2;
                        boolean z9 = d9cVar.n;
                        int i9 = d9cVar.e;
                        qh7 s12 = qh7.s1(i9);
                        long j13 = d9cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = qh7.s1(i9).X1(Long.valueOf(j13));
                        l6c l6cVar5 = qh7.s1(i9).j4;
                        ArrayList l2 = l6cVar5.l(j14);
                        boolean z10 = d9cVar.r;
                        if (!z10) {
                            int i10 = b9c.b;
                            yfc L7 = yfc.L(b9c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(d9cVar.f0 == 0);
                            arrayList4.add(L7);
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
                                if (d9cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            hhcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        hhcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = b9c.b;
                                    yfc L8 = yfc.L(b9c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = ai3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = d9cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ai3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    L8.M(j6 == j7);
                                    arrayList4.add(L8);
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
                            hhcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !l6cVar5.e(j14) && d9cVar.w) {
                            int i13 = b9c.b;
                            yfc L9 = yfc.L(b9c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            yfc L10 = yfc.L(b9c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            yfc L11 = yfc.L(b9c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && se2.w(15, M02)) || ijc.x(user2)) {
                                int i14 = b9c.b;
                                yfc L12 = yfc.L(b9c.class);
                                L12.d = -2;
                                L12.C = -2L;
                                L12.H = null;
                                L12.r = false;
                                arrayList4.add(L12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        t8cVar.h3.r = false;
        t8cVar.setClipToPadding(false);
        t8cVar.setClipChildren(false);
        viewGroup2.addView(t8cVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        t8cVar.j(new s8c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ d9c b;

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
                d9c d9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = d9cVar.U;
                        if (!z4 && d9cVar.T && d9cVar.d0 == null && !d9cVar.W) {
                            if (!d9cVar.d) {
                                d9cVar.d = true;
                                d9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = d9cVar.d0) != null) {
                            d9cVar.a(z3);
                            break;
                        } else {
                            d9cVar.a(z3);
                        }
                        break;
                    case 1:
                        t8c t8cVar2 = d9cVar.K;
                        t8cVar2.G1(false);
                        r8c r8cVar2 = d9cVar.y;
                        r8cVar2.G1(false);
                        d9cVar.N.a(false, true);
                        ul.X3(t8cVar2);
                        ul.X3(r8cVar2);
                        break;
                    default:
                        d9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ d9c b;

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
                d9c d9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = d9cVar.U;
                        if (!z4 && d9cVar.T && d9cVar.d0 == null && !d9cVar.W) {
                            if (!d9cVar.d) {
                                d9cVar.d = true;
                                d9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = d9cVar.d0) != null) {
                            d9cVar.a(z3);
                            break;
                        } else {
                            d9cVar.a(z3);
                        }
                        break;
                    case 1:
                        t8c t8cVar2 = d9cVar.K;
                        t8cVar2.G1(false);
                        r8c r8cVar2 = d9cVar.y;
                        r8cVar2.G1(false);
                        d9cVar.N.a(false, true);
                        ul.X3(t8cVar2);
                        ul.X3(r8cVar2);
                        break;
                    default:
                        d9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, n0f.e(44, 36, 51));
        viewGroup2.addView(g2, n0f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ d9c b;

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
                d9c d9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = d9cVar.U;
                        if (!z4 && d9cVar.T && d9cVar.d0 == null && !d9cVar.W) {
                            if (!d9cVar.d) {
                                d9cVar.d = true;
                                d9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = d9cVar.d0) != null) {
                            d9cVar.a(z3);
                            break;
                        } else {
                            d9cVar.a(z3);
                        }
                        break;
                    case 1:
                        t8c t8cVar2 = d9cVar.K;
                        t8cVar2.G1(false);
                        r8c r8cVar2 = d9cVar.y;
                        r8cVar2.G1(false);
                        d9cVar.N.a(false, true);
                        ul.X3(t8cVar2);
                        ul.X3(r8cVar2);
                        break;
                    default:
                        d9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: o8c
            public final /* synthetic */ d9c b;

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
                d9c d9cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = d9cVar.U;
                        if (!z4 && d9cVar.T && d9cVar.d0 == null && !d9cVar.W) {
                            if (!d9cVar.d) {
                                d9cVar.d = true;
                                d9cVar.o(true);
                                break;
                            }
                        } else if ((r2 = d9cVar.d0) != null) {
                            d9cVar.a(z3);
                            break;
                        } else {
                            d9cVar.a(z3);
                        }
                        break;
                    case 1:
                        t8c t8cVar2 = d9cVar.K;
                        t8cVar2.G1(false);
                        r8c r8cVar2 = d9cVar.y;
                        r8cVar2.G1(false);
                        d9cVar.N.a(false, true);
                        ul.X3(t8cVar2);
                        ul.X3(r8cVar2);
                        break;
                    default:
                        d9cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, n0f.e(44, 36, 51));
        viewGroup2.addView(g4, n0f.e(64, 48, 51));
        qh7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = qh7.s1(i).a4;
        if (z && ez6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && ez6.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        b7f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = yt7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = qh7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            yt7.f(i2).n(this, i);
            yt7.f(i2).n(this, 2);
            return;
        }
        yt7.f(i2).b(this, i);
        yt7.f(i2).b(this, 2);
        l6c l6cVar = qh7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = l6cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        l6cVar.y(j3, true);
    }

    @Override // wa4
    public final void J(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            qh7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        byte b = 9;
        ofFloat.addUpdateListener(new dxb(this, b));
        this.e0.addListener(new m8a(b, this, z));
        this.e0.setInterpolator(uc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
    }

    public final void b() {
        int i = svb.z6;
        nvb nvbVar = this.h;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.Di, nvbVar);
        int f = qo2.f(1.0f - this.V, w0, w02);
        int f2 = qo2.f(this.V, w0, w02);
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
        ArrayList l = qh7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = qh7.w5;
            if ((intValue & 512) > 0) {
                qh7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + ul.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + ul.M(50.0f)));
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
        in0 in0Var = this.N;
        float f = in0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(ul.T1(0.4f, 1.0f, f));
        imageView.setScaleY(ul.T1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(ul.T1(0.4f, 1.0f, f));
        imageView2.setScaleY(ul.T1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - in0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(ul.T1(0.4f, 1.0f, f2));
        imageView3.setScaleY(ul.T1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(ul.T1(0.4f, 1.0f, f2));
        imageView4.setScaleY(ul.T1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float T1 = ul.T1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(T1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - ul.M(50.0f)) - this.Q) + ul.W1(h(z8c.c), ul.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + ul.W1(h(z8c.a), -ul.M(43.0f), 0));
        }
    }

    public z8c getCurrentTabsPosition() {
        return this.U ? z8c.b : this.T ? z8c.c : z8c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(z8c z8cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (z8cVar == z8c.b) {
            return this.V * f;
        }
        if ((z8cVar != z8c.a || this.T) && !(z8cVar == z8c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                r8c r8cVar = this.y;
                if (i >= r8cVar.getChildCount()) {
                    break;
                }
                yfc G = r8cVar.h3.G(RecyclerView.S(r8cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                t8c t8cVar = this.K;
                if (i2 >= t8cVar.getChildCount()) {
                    break;
                }
                yfc G2 = t8cVar.h3.G(RecyclerView.S(t8cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        l6c l6cVar = qh7.s1(this.e).j4;
        long j = this.f;
        if (l6cVar.e(-j)) {
            return;
        }
        l6cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            fkc fkcVar = this.j0;
            if (fkcVar != null) {
                fkcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        fkc fkcVar2 = this.h0;
        if (fkcVar2 != null) {
            fkcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        qh7 qh7Var;
        final d9c d9cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final d9c d9cVar2;
        final sy5 sy5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        qh7 s1 = qh7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        gw1 gw1Var = this.s;
        final sy5 L = sy5.L(gw1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (se2.p0(M03)) {
            long n = ai3.n(tL_forumTopic.from_id);
            if (n == 0 || !se2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            sy5Var = L;
            sy5Var.b(R.drawable.msg_clear, fg6.M0(2131752047, null), new b89((Object) this, (Object) sy5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (se2.p0(chat) && se2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = qh7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = qh7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && se2.w(2, M04)) {
                sy5Var.b(R.drawable.msg_remove, fg6.M0(2131753711, null), null, false);
                c8 B = sy5Var.B();
                B.setVisibility(8);
                qh7 s12 = qh7.s1(i6);
                uw5 uw5Var = new uw5(this, B, sy5Var, j2, X12, M04, (byte) 3);
                sy5Var = sy5Var;
                s12.K0(M04, X12, uw5Var);
            }
            d9cVar2 = this;
        } else {
            if (se2.y(15, M03) || ijc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751410;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751411;
                }
                qh7Var = s1;
                d9cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, fg6.M0(i2, null), new zza((Object) this, (Object) L, (Object) qh7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, fg6.M0(2131750663, null), new m8c(d9cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                qh7Var = s1;
                d9cVar = this;
            }
            if (se2.y(i3, M03) || ijc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, fg6.M0(2131751174, null), new Runnable(d9cVar) { // from class: n8c
                    public final /* synthetic */ d9c b;

                    {
                        this.b = d9cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        sy5 sy5Var2 = L;
                        switch (b4) {
                            case 0:
                                sy5Var2.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                sy5Var2.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                sy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j4, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            nvb resourceProvider = gw1Var.getResourceProvider();
            long j5 = d9cVar.f;
            be2 be2Var = new be2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            sy5 M = L.M();
            M.b(R.drawable.msg_arrow_back, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, fg6.M0(2131744948, null), new bf7(L, currentAccount, j5, j4, M, gw1Var, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, fg6.M0(2131748052, null), new vt6((Object) L, (Object) resourceProvider, currentAccount, (Object) be2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, fg6.M0(2131747592, null), new fz4((Object) L, j5, j4, (Object) gw1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new ce2(L, currentAccount, j5, j4, gw1Var, resourceProvider), false);
            new de2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = d9cVar.f;
            qh7 qh7Var2 = qh7Var;
            if (qh7Var2.p2(j7, j6, null)) {
                M0 = fg6.M0(2131743446, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = fg6.M0(2131748058, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            d9cVar2 = this;
            sy5Var = L;
            sy5Var.b(i7, M0, new h4b((Object) d9cVar2, (Object) qh7Var2, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (!se2.i(i6, chat2, tL_forumTopic) || ijc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = fg6.M0(2131745756, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = fg6.M0(2131751997, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                sy5Var.b(i5, M02, new Runnable(d9cVar2) { // from class: n8c
                    public final /* synthetic */ d9c b;

                    {
                        this.b = d9cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        sy5 sy5Var2 = sy5Var;
                        switch (b4) {
                            case 0:
                                sy5Var2.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                sy5Var2.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                sy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (se2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                sy5Var.b(R.drawable.msg_delete, fg6.J0(b, "DeleteTopics"), new Runnable(d9cVar2) { // from class: n8c
                    public final /* synthetic */ d9c b;

                    {
                        this.b = d9cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        d9c d9cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        sy5 sy5Var2 = sy5Var;
                        switch (b42) {
                            case 0:
                                sy5Var2.v();
                                d9cVar3.s.presentFragment(r5c.f0(-d9cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                sy5Var2.v();
                                qh7.s1(d9cVar3.e).j4.z(tL_forumTopic3.id, -d9cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                sy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                uc ucVar = new uc((byte) 10);
                                d9c d9cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(d9cVar4.getContext());
                                String J0 = fg6.J0(hashSet.size(), "DeleteTopics");
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = d9cVar4.f0;
                                if (hashSet.size() == 1) {
                                    wdVar.U = fg6.a0(null, null, 2131751456, qh7.s1(d9cVar4.e).j4.f(-d9cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    wdVar.U = fg6.M0(2131751455, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new wp1(d9cVar4, arrayList, j42, hashSet, ucVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new fpb((byte) 20));
                                wdVar.show();
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof y8c;
        nvb nvbVar = d9cVar2.h;
        if (z3) {
            u8c u8cVar = new u8c();
            Paint paint = new Paint(1);
            u8cVar.a = paint;
            u8cVar.b = new RectF();
            paint.setColor(svb.w0(svb.G8, nvbVar));
            sy5Var.Z(u8cVar);
            sy5Var.d0(ul.M(16.0f), 0.0f);
        } else if (z) {
            sy5Var.Z(svb.b0(ul.M(16.0f), svb.w0(svb.d6, nvbVar)));
            sy5Var.Y(5);
        } else {
            int M2 = ul.M(5.0f);
            int M3 = ul.M(5.0f);
            int w0 = svb.w0(svb.d6, nvbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(w0);
            sy5Var.Z(shapeDrawable);
        }
        sy5Var.c0();
        return true;
    }

    public final void m() {
        hq1 hq1Var = this.S;
        if (hq1Var != null) {
            hq1Var.run();
        }
        f();
        float h = h(z8c.b);
        float W1 = ul.W1(h, -ul.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(W1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = svb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        nvb nvbVar = this.h;
        qwb.s(imageView, i, nvbVar, mode);
        qwb.s(this.G, i, nvbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        r8c r8cVar = this.y;
        boolean canScrollHorizontally = r8cVar.canScrollHorizontally(-1);
        r8cVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            r8cVar.z0(0);
        }
        t8c t8cVar = this.K;
        boolean canScrollVertically = t8cVar.canScrollVertically(-1);
        t8cVar.h3.O(true);
        if (!canScrollVertically) {
            t8cVar.z0(0);
        }
        ul.e3(new m8c(this, b));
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

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        m();
    }

    public void setAllTopicsHidden(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            d(true);
        }
    }

    public void setCurrentTopic(long j) {
        this.f0 = j;
        r8c r8cVar = this.y;
        r8cVar.h3.O(true);
        r8cVar.invalidate();
        this.K.h3.O(true);
        c9c c9cVar = this.E;
        if (c9cVar != null) {
            c9cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(fkc fkcVar) {
        this.j0 = fkcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(fkc fkcVar) {
        this.h0 = fkcVar;
    }

    public void setSideMenuBackgroundDrawable(lm0 lm0Var) {
        this.O = lm0Var;
        lm0Var.s(ul.M(16.0f));
        this.O.r(ul.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(lm0 lm0Var) {
        this.P = lm0Var;
        lm0Var.s(ul.M(18.0f));
        this.P.r(ul.M(7.0f));
    }

    @Override // kvb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
