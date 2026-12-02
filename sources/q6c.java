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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q6c extends FrameLayout implements kr7, y94, xsb {
    public final p6c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final g6c K;
    public long L;
    public long M;
    public final qm0 N;
    public ul0 O;
    public ul0 P;
    public float Q;
    public float R;
    public np1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final qm0 a;
    public boolean a0;
    public final qm0 b;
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
    public final atb h;
    public ohc h0;
    public Runnable i0;
    public ohc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final ov1 s;
    public final boolean w;
    public final FrameLayout x;
    public final e6c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [d6c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [d6c] */
    public q6c(Activity activity, ov1 ov1Var, int i, long j, boolean z, atb atbVar) {
        super(activity);
        ViewGroup viewGroup;
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, true);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.N = new qm0(0, new y5c(this), q53Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = ov1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = atbVar;
        long j2 = -j;
        this.n = ae2.p0(fg7.s1(i).M0(Long.valueOf(j2)));
        boolean x = rgc.x(fg7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !rw6.w("topics_end_reached_", j2, dgc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, vxe.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, vxe.d(64, -1.0f, or7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        e6c e6cVar = new e6c(this, activity, i, new ohc(this) { // from class: d6c
            public final /* synthetic */ q6c b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                x3c x3cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                q6c q6cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        boolean z6 = q6cVar.r;
                        int i3 = q6cVar.e;
                        fg7 s1 = fg7.s1(i3);
                        long j8 = q6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j8));
                        x3c x3cVar2 = fg7.s1(i3).h4;
                        ArrayList l = x3cVar2.l(j9);
                        boolean z7 = q6cVar.n;
                        int i4 = k6c.b;
                        hdc L = hdc.L(k6c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            qecVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((hdc) m00.g(1, arrayList)).z |= 8;
                                        }
                                        qecVar.L();
                                        z3 = false;
                                    }
                                    hdc L2 = hdc.L(k6c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = bh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = q6cVar.f0;
                                    if (z7) {
                                        x3cVar = x3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        x3cVar = x3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    x3cVar2 = x3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        x3c x3cVar3 = x3cVar2;
                        if (z3) {
                            qecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !x3cVar3.e(j9) && q6cVar.w) {
                            hdc L3 = hdc.L(k6c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            hdc L4 = hdc.L(k6c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            hdc L5 = hdc.L(k6c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ae2.w(15, M0)) || rgc.x(X1)) {
                                hdc L6 = hdc.L(k6c.class);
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
                        long j11 = q6cVar.f;
                        x3c x3cVar4 = fg7.s1(q6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = nf4.g(((hdc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        x3cVar4.w(arrayList3, j12);
                        x3cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        qec qecVar2 = (qec) obj2;
                        boolean z9 = q6cVar.n;
                        int i9 = q6cVar.e;
                        fg7 s12 = fg7.s1(i9);
                        long j13 = q6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i9).X1(Long.valueOf(j13));
                        x3c x3cVar5 = fg7.s1(i9).h4;
                        ArrayList l2 = x3cVar5.l(j14);
                        boolean z10 = q6cVar.r;
                        if (!z10) {
                            int i10 = o6c.b;
                            hdc L7 = hdc.L(o6c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            qecVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        qecVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = o6c.b;
                                    hdc L8 = hdc.L(o6c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = bh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = q6cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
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
                            qecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !x3cVar5.e(j14) && q6cVar.w) {
                            int i13 = o6c.b;
                            hdc L9 = hdc.L(o6c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            hdc L10 = hdc.L(o6c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            hdc L11 = hdc.L(o6c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ae2.w(15, M02)) || rgc.x(user2)) {
                                int i14 = o6c.b;
                                hdc L12 = hdc.L(o6c.class);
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
        }, new y5c(this), new y5c(this), atbVar);
        this.y = e6cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        e6cVar.K1(new ohc(this) { // from class: d6c
            public final /* synthetic */ q6c b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                x3c x3cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                q6c q6cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        boolean z6 = q6cVar.r;
                        int i3 = q6cVar.e;
                        fg7 s1 = fg7.s1(i3);
                        long j8 = q6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j8));
                        x3c x3cVar2 = fg7.s1(i3).h4;
                        ArrayList l = x3cVar2.l(j9);
                        boolean z7 = q6cVar.n;
                        int i4 = k6c.b;
                        hdc L = hdc.L(k6c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            qecVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((hdc) m00.g(1, arrayList)).z |= 8;
                                        }
                                        qecVar.L();
                                        z3 = false;
                                    }
                                    hdc L2 = hdc.L(k6c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = bh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = q6cVar.f0;
                                    if (z7) {
                                        x3cVar = x3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        x3cVar = x3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    x3cVar2 = x3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        x3c x3cVar3 = x3cVar2;
                        if (z3) {
                            qecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !x3cVar3.e(j9) && q6cVar.w) {
                            hdc L3 = hdc.L(k6c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            hdc L4 = hdc.L(k6c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            hdc L5 = hdc.L(k6c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ae2.w(15, M0)) || rgc.x(X1)) {
                                hdc L6 = hdc.L(k6c.class);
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
                        long j11 = q6cVar.f;
                        x3c x3cVar4 = fg7.s1(q6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = nf4.g(((hdc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        x3cVar4.w(arrayList3, j12);
                        x3cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        qec qecVar2 = (qec) obj2;
                        boolean z9 = q6cVar.n;
                        int i9 = q6cVar.e;
                        fg7 s12 = fg7.s1(i9);
                        long j13 = q6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i9).X1(Long.valueOf(j13));
                        x3c x3cVar5 = fg7.s1(i9).h4;
                        ArrayList l2 = x3cVar5.l(j14);
                        boolean z10 = q6cVar.r;
                        if (!z10) {
                            int i10 = o6c.b;
                            hdc L7 = hdc.L(o6c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            qecVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        qecVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = o6c.b;
                                    hdc L8 = hdc.L(o6c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = bh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = q6cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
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
                            qecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !x3cVar5.e(j14) && q6cVar.w) {
                            int i13 = o6c.b;
                            hdc L9 = hdc.L(o6c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            hdc L10 = hdc.L(o6c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            hdc L11 = hdc.L(o6c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ae2.w(15, M02)) || rgc.x(user2)) {
                                int i14 = o6c.b;
                                hdc L12 = hdc.L(o6c.class);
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
        e6cVar.setWillNotDraw(false);
        e6cVar.g3.r = false;
        e6cVar.getContext();
        rg2 rg2Var = new rg2((ViewGroup) e6cVar, (byte) 8);
        e6cVar.f3 = rg2Var;
        e6cVar.setLayoutManager(rg2Var);
        frameLayout.addView(e6cVar, vxe.d(-1, -1.0f, or7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        e6cVar.j(new f6c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            p6c p6cVar = new p6c(i, atbVar, activity);
            this.E = p6cVar;
            p6cVar.c(true, false, this.f0 == 0);
            p6cVar.setOnClickListener(new View.OnClickListener(this) { // from class: b6c
                public final /* synthetic */ q6c b;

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
                    q6c q6cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = q6cVar.U;
                            if (!z4 && q6cVar.T && q6cVar.d0 == null && !q6cVar.W) {
                                if (!q6cVar.d) {
                                    q6cVar.d = true;
                                    q6cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = q6cVar.d0) != null) {
                                q6cVar.a(z3);
                                break;
                            } else {
                                q6cVar.a(z3);
                            }
                            break;
                        case 1:
                            g6c g6cVar = q6cVar.K;
                            g6cVar.F1(false);
                            e6c e6cVar2 = q6cVar.y;
                            e6cVar2.F1(false);
                            q6cVar.N.a(false, true);
                            gl.W3(g6cVar);
                            gl.W3(e6cVar2);
                            break;
                        default:
                            q6cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(p6cVar, vxe.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        g6c g6cVar = new g6c(activity, i, new ohc(this) { // from class: d6c
            public final /* synthetic */ q6c b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                x3c x3cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                q6c q6cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        boolean z6 = q6cVar.r;
                        int i3 = q6cVar.e;
                        fg7 s1 = fg7.s1(i3);
                        long j8 = q6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j8));
                        x3c x3cVar2 = fg7.s1(i3).h4;
                        ArrayList l = x3cVar2.l(j9);
                        boolean z7 = q6cVar.n;
                        int i4 = k6c.b;
                        hdc L = hdc.L(k6c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            qecVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((hdc) m00.g(1, arrayList)).z |= 8;
                                        }
                                        qecVar.L();
                                        z3 = false;
                                    }
                                    hdc L2 = hdc.L(k6c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = bh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = q6cVar.f0;
                                    if (z7) {
                                        x3cVar = x3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        x3cVar = x3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    x3cVar2 = x3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        x3c x3cVar3 = x3cVar2;
                        if (z3) {
                            qecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !x3cVar3.e(j9) && q6cVar.w) {
                            hdc L3 = hdc.L(k6c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            hdc L4 = hdc.L(k6c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            hdc L5 = hdc.L(k6c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ae2.w(15, M0)) || rgc.x(X1)) {
                                hdc L6 = hdc.L(k6c.class);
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
                        long j11 = q6cVar.f;
                        x3c x3cVar4 = fg7.s1(q6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = nf4.g(((hdc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        x3cVar4.w(arrayList3, j12);
                        x3cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        qec qecVar2 = (qec) obj2;
                        boolean z9 = q6cVar.n;
                        int i9 = q6cVar.e;
                        fg7 s12 = fg7.s1(i9);
                        long j13 = q6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i9).X1(Long.valueOf(j13));
                        x3c x3cVar5 = fg7.s1(i9).h4;
                        ArrayList l2 = x3cVar5.l(j14);
                        boolean z10 = q6cVar.r;
                        if (!z10) {
                            int i10 = o6c.b;
                            hdc L7 = hdc.L(o6c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            qecVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        qecVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = o6c.b;
                                    hdc L8 = hdc.L(o6c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = bh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = q6cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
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
                            qecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !x3cVar5.e(j14) && q6cVar.w) {
                            int i13 = o6c.b;
                            hdc L9 = hdc.L(o6c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            hdc L10 = hdc.L(o6c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            hdc L11 = hdc.L(o6c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ae2.w(15, M02)) || rgc.x(user2)) {
                                int i14 = o6c.b;
                                hdc L12 = hdc.L(o6c.class);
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
        }, new y5c(this), new y5c(this), atbVar);
        this.K = g6cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        g6cVar.K1(new ohc(this) { // from class: d6c
            public final /* synthetic */ q6c b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                x3c x3cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                q6c q6cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        boolean z6 = q6cVar.r;
                        int i3 = q6cVar.e;
                        fg7 s1 = fg7.s1(i3);
                        long j8 = q6cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j8));
                        x3c x3cVar2 = fg7.s1(i3).h4;
                        ArrayList l = x3cVar2.l(j9);
                        boolean z7 = q6cVar.n;
                        int i4 = k6c.b;
                        hdc L = hdc.L(k6c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            qecVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((hdc) m00.g(1, arrayList)).z |= 8;
                                        }
                                        qecVar.L();
                                        z3 = false;
                                    }
                                    hdc L2 = hdc.L(k6c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = bh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = q6cVar.f0;
                                    if (z7) {
                                        x3cVar = x3cVar2;
                                        j4 = bh3.n(tL_forumTopic.from_id);
                                    } else {
                                        x3cVar = x3cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    x3cVar2 = x3cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        x3c x3cVar3 = x3cVar2;
                        if (z3) {
                            qecVar.L();
                        }
                        if (l != null && !l.isEmpty() && !x3cVar3.e(j9) && q6cVar.w) {
                            hdc L3 = hdc.L(k6c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            hdc L4 = hdc.L(k6c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            hdc L5 = hdc.L(k6c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && ae2.w(15, M0)) || rgc.x(X1)) {
                                hdc L6 = hdc.L(k6c.class);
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
                        long j11 = q6cVar.f;
                        x3c x3cVar4 = fg7.s1(q6cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = nf4.g(((hdc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        x3cVar4.w(arrayList3, j12);
                        x3cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        qec qecVar2 = (qec) obj2;
                        boolean z9 = q6cVar.n;
                        int i9 = q6cVar.e;
                        fg7 s12 = fg7.s1(i9);
                        long j13 = q6cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = fg7.s1(i9).X1(Long.valueOf(j13));
                        x3c x3cVar5 = fg7.s1(i9).h4;
                        ArrayList l2 = x3cVar5.l(j14);
                        boolean z10 = q6cVar.r;
                        if (!z10) {
                            int i10 = o6c.b;
                            hdc L7 = hdc.L(o6c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(q6cVar.f0 == 0);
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
                                if (q6cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            qecVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        qecVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = o6c.b;
                                    hdc L8 = hdc.L(o6c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = bh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = q6cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = bh3.n(tL_forumTopic2.from_id);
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
                            qecVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !x3cVar5.e(j14) && q6cVar.w) {
                            int i13 = o6c.b;
                            hdc L9 = hdc.L(o6c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            hdc L10 = hdc.L(o6c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            hdc L11 = hdc.L(o6c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && ae2.w(15, M02)) || rgc.x(user2)) {
                                int i14 = o6c.b;
                                hdc L12 = hdc.L(o6c.class);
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
        g6cVar.g3.r = false;
        g6cVar.setClipToPadding(false);
        g6cVar.setClipChildren(false);
        viewGroup2.addView(g6cVar, vxe.d(-1, -1.0f, or7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        g6cVar.j(new f6c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: b6c
            public final /* synthetic */ q6c b;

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
                q6c q6cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = q6cVar.U;
                        if (!z4 && q6cVar.T && q6cVar.d0 == null && !q6cVar.W) {
                            if (!q6cVar.d) {
                                q6cVar.d = true;
                                q6cVar.o(true);
                                break;
                            }
                        } else if ((r2 = q6cVar.d0) != null) {
                            q6cVar.a(z3);
                            break;
                        } else {
                            q6cVar.a(z3);
                        }
                        break;
                    case 1:
                        g6c g6cVar2 = q6cVar.K;
                        g6cVar2.F1(false);
                        e6c e6cVar2 = q6cVar.y;
                        e6cVar2.F1(false);
                        q6cVar.N.a(false, true);
                        gl.W3(g6cVar2);
                        gl.W3(e6cVar2);
                        break;
                    default:
                        q6cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: b6c
            public final /* synthetic */ q6c b;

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
                q6c q6cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = q6cVar.U;
                        if (!z4 && q6cVar.T && q6cVar.d0 == null && !q6cVar.W) {
                            if (!q6cVar.d) {
                                q6cVar.d = true;
                                q6cVar.o(true);
                                break;
                            }
                        } else if ((r2 = q6cVar.d0) != null) {
                            q6cVar.a(z3);
                            break;
                        } else {
                            q6cVar.a(z3);
                        }
                        break;
                    case 1:
                        g6c g6cVar2 = q6cVar.K;
                        g6cVar2.F1(false);
                        e6c e6cVar2 = q6cVar.y;
                        e6cVar2.F1(false);
                        q6cVar.N.a(false, true);
                        gl.W3(g6cVar2);
                        gl.W3(e6cVar2);
                        break;
                    default:
                        q6cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, vxe.e(44, 36, 51));
        viewGroup2.addView(g2, vxe.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: b6c
            public final /* synthetic */ q6c b;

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
                q6c q6cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = q6cVar.U;
                        if (!z4 && q6cVar.T && q6cVar.d0 == null && !q6cVar.W) {
                            if (!q6cVar.d) {
                                q6cVar.d = true;
                                q6cVar.o(true);
                                break;
                            }
                        } else if ((r2 = q6cVar.d0) != null) {
                            q6cVar.a(z3);
                            break;
                        } else {
                            q6cVar.a(z3);
                        }
                        break;
                    case 1:
                        g6c g6cVar2 = q6cVar.K;
                        g6cVar2.F1(false);
                        e6c e6cVar2 = q6cVar.y;
                        e6cVar2.F1(false);
                        q6cVar.N.a(false, true);
                        gl.W3(g6cVar2);
                        gl.W3(e6cVar2);
                        break;
                    default:
                        q6cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: b6c
            public final /* synthetic */ q6c b;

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
                q6c q6cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = q6cVar.U;
                        if (!z4 && q6cVar.T && q6cVar.d0 == null && !q6cVar.W) {
                            if (!q6cVar.d) {
                                q6cVar.d = true;
                                q6cVar.o(true);
                                break;
                            }
                        } else if ((r2 = q6cVar.d0) != null) {
                            q6cVar.a(z3);
                            break;
                        } else {
                            q6cVar.a(z3);
                        }
                        break;
                    case 1:
                        g6c g6cVar2 = q6cVar.K;
                        g6cVar2.F1(false);
                        e6c e6cVar2 = q6cVar.y;
                        e6cVar2.F1(false);
                        q6cVar.N.a(false, true);
                        gl.W3(g6cVar2);
                        gl.W3(e6cVar2);
                        break;
                    default:
                        q6cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, vxe.e(44, 36, 51));
        viewGroup2.addView(g4, vxe.e(64, 48, 51));
        fg7.s1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = fg7.s1(i).Y3;
        if (z && rw6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && rw6.w("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        g4f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = or7.t5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = fg7.s1(i2).h4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            or7.f(i2).n(this, i);
            or7.f(i2).n(this, 2);
            return;
        }
        or7.f(i2).b(this, i);
        or7.f(i2).b(this, 2);
        x3c x3cVar = fg7.s1(i2).h4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = x3cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        x3cVar.y(j3, true);
    }

    @Override // y94
    public final void D(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            fg7.s1(this.e).Y3.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        ofFloat.addUpdateListener(new a2c(this, (byte) 5));
        this.e0.addListener(new d6a((byte) 9, this, z));
        this.e0.setInterpolator(cc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z6));
    }

    public final void b() {
        int i = etb.z6;
        atb atbVar = this.h;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.Fi, atbVar);
        int f = yn2.f(1.0f - this.V, v0, v02);
        int f2 = yn2.f(this.V, v0, v02);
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
        ArrayList l = fg7.s1(this.e).h4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = fg7.s5;
            if ((intValue & 512) > 0) {
                fg7.s1(this.e).h4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + gl.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + gl.M(50.0f)));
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
        qm0 qm0Var = this.N;
        float f = qm0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(gl.S1(0.4f, 1.0f, f));
        imageView.setScaleY(gl.S1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(gl.S1(0.4f, 1.0f, f));
        imageView2.setScaleY(gl.S1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - qm0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(gl.S1(0.4f, 1.0f, f2));
        imageView3.setScaleY(gl.S1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(gl.S1(0.4f, 1.0f, f2));
        imageView4.setScaleY(gl.S1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float S1 = gl.S1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(S1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - gl.M(50.0f)) - this.Q) + gl.V1(h(m6c.c), gl.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + gl.V1(h(m6c.a), -gl.M(43.0f), 0));
        }
    }

    public m6c getCurrentTabsPosition() {
        return this.U ? m6c.b : this.T ? m6c.c : m6c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(m6c m6cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (m6cVar == m6c.b) {
            return this.V * f;
        }
        if ((m6cVar != m6c.a || this.T) && !(m6cVar == m6c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                e6c e6cVar = this.y;
                if (i >= e6cVar.getChildCount()) {
                    break;
                }
                hdc G = e6cVar.g3.G(RecyclerView.S(e6cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                g6c g6cVar = this.K;
                if (i2 >= g6cVar.getChildCount()) {
                    break;
                }
                hdc G2 = g6cVar.g3.G(RecyclerView.S(g6cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        x3c x3cVar = fg7.s1(this.e).h4;
        long j = this.f;
        if (x3cVar.e(-j)) {
            return;
        }
        x3cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            ohc ohcVar = this.j0;
            if (ohcVar != null) {
                ohcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        ohc ohcVar2 = this.h0;
        if (ohcVar2 != null) {
            ohcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        fg7 fg7Var;
        final q6c q6cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final q6c q6cVar2;
        final hx5 hx5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        fg7 s1 = fg7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        ov1 ov1Var = this.s;
        final hx5 L = hx5.L(ov1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (ae2.p0(M03)) {
            long n = bh3.n(tL_forumTopic.from_id);
            if (n == 0 || !ae2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            hx5Var = L;
            hx5Var.b(R.drawable.msg_clear, ue6.M0(2131752046, null), new r59((Object) this, (Object) hx5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (ae2.p0(chat) && ae2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = fg7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = fg7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && ae2.w(2, M04)) {
                hx5Var.b(R.drawable.msg_remove, ue6.M0(2131753711, null), null, false);
                a8 B = hx5Var.B();
                B.setVisibility(8);
                fg7 s12 = fg7.s1(i6);
                lv5 lv5Var = new lv5(this, B, hx5Var, j2, X12, M04, (byte) 3);
                hx5Var = hx5Var;
                s12.K0(M04, X12, lv5Var);
            }
            q6cVar2 = this;
        } else {
            if (ae2.y(15, M03) || rgc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751409;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751410;
                }
                fg7Var = s1;
                q6cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, ue6.M0(i2, null), new hxa((Object) this, (Object) L, (Object) fg7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, ue6.M0(2131750662, null), new z5c(q6cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                fg7Var = s1;
                q6cVar = this;
            }
            if (ae2.y(i3, M03) || rgc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, ue6.M0(2131751173, null), new Runnable(q6cVar) { // from class: a6c
                    public final /* synthetic */ q6c b;

                    {
                        this.b = q6cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        q6c q6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        hx5 hx5Var2 = L;
                        switch (b4) {
                            case 0:
                                hx5Var2.v();
                                q6cVar3.s.presentFragment(d3c.f0(-q6cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                hx5Var2.v();
                                fg7.s1(q6cVar3.e).h4.z(tL_forumTopic3.id, -q6cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                hx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                q6c q6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = q6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(q6cVar4.e).h4.f(-q6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(q6cVar4, arrayList, j4, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new rmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = ov1Var.getCurrentAccount();
            atb resourceProvider = ov1Var.getResourceProvider();
            long j5 = q6cVar.f;
            jd2 jd2Var = new jd2(L, currentAccount, j5, j4, ov1Var, resourceProvider);
            hx5 M = L.M();
            M.b(R.drawable.msg_arrow_back, ue6.M0(2131753741, null), new jo1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, ue6.M0(2131744990, null), new rd7(L, currentAccount, j5, j4, M, ov1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, ue6.M0(2131748051, null), new ks6((Object) L, (Object) resourceProvider, currentAccount, (Object) jd2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, ue6.M0(2131747631, null), new vx4((Object) L, j5, j4, (Object) ov1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new kd2(L, currentAccount, j5, j4, ov1Var, resourceProvider), false);
            new ld2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = q6cVar.f;
            fg7 fg7Var2 = fg7Var;
            if (fg7Var2.p2(j7, j6, null)) {
                M0 = ue6.M0(2131743491, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = ue6.M0(2131748057, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            q6cVar2 = this;
            hx5Var = L;
            hx5Var.b(i7, M0, new t1b(q6cVar2, fg7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (!ae2.i(i6, chat2, tL_forumTopic) || rgc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = ue6.M0(2131745798, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = ue6.M0(2131751996, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                hx5Var.b(i5, M02, new Runnable(q6cVar2) { // from class: a6c
                    public final /* synthetic */ q6c b;

                    {
                        this.b = q6cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        q6c q6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        hx5 hx5Var2 = hx5Var;
                        switch (b4) {
                            case 0:
                                hx5Var2.v();
                                q6cVar3.s.presentFragment(d3c.f0(-q6cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                hx5Var2.v();
                                fg7.s1(q6cVar3.e).h4.z(tL_forumTopic3.id, -q6cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                hx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                q6c q6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = q6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(q6cVar4.e).h4.f(-q6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(q6cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new rmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (ae2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                hx5Var.b(R.drawable.msg_delete, ue6.J0(b, "DeleteTopics"), new Runnable(q6cVar2) { // from class: a6c
                    public final /* synthetic */ q6c b;

                    {
                        this.b = q6cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        q6c q6cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        hx5 hx5Var2 = hx5Var;
                        switch (b42) {
                            case 0:
                                hx5Var2.v();
                                q6cVar3.s.presentFragment(d3c.f0(-q6cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                hx5Var2.v();
                                fg7.s1(q6cVar3.e).h4.z(tL_forumTopic3.id, -q6cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                hx5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                q6c q6cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q6cVar4.getContext());
                                String J0 = ue6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = q6cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = ue6.a0(null, null, 2131751455, fg7.s1(q6cVar4.e).h4.f(-q6cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = ue6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new cp1(q6cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new rmb((byte) 15));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof l6c;
        atb atbVar = q6cVar2.h;
        if (z3) {
            h6c h6cVar = new h6c();
            Paint paint = new Paint(1);
            h6cVar.a = paint;
            h6cVar.b = new RectF();
            paint.setColor(etb.v0(etb.G8, atbVar));
            hx5Var.Z(h6cVar);
            hx5Var.d0(gl.M(16.0f), 0.0f);
        } else if (z) {
            hx5Var.Z(etb.b0(gl.M(16.0f), etb.v0(etb.d6, atbVar)));
            hx5Var.Y(5);
        } else {
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            int v0 = etb.v0(etb.d6, atbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            hx5Var.Z(shapeDrawable);
        }
        hx5Var.c0();
        return true;
    }

    public final void m() {
        np1 np1Var = this.S;
        if (np1Var != null) {
            np1Var.run();
        }
        f();
        float h = h(m6c.b);
        float V1 = gl.V1(h, -gl.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(V1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = etb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        atb atbVar = this.h;
        cub.s(imageView, i, atbVar, mode);
        cub.s(this.G, i, atbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        e6c e6cVar = this.y;
        boolean canScrollHorizontally = e6cVar.canScrollHorizontally(-1);
        e6cVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            e6cVar.z0(0);
        }
        g6c g6cVar = this.K;
        boolean canScrollVertically = g6cVar.canScrollVertically(-1);
        g6cVar.g3.O(true);
        if (!canScrollVertically) {
            g6cVar.z0(0);
        }
        gl.d3(new z5c(this, b));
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
        e6c e6cVar = this.y;
        e6cVar.g3.O(true);
        e6cVar.invalidate();
        this.K.g3.O(true);
        p6c p6cVar = this.E;
        if (p6cVar != null) {
            p6cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(ohc ohcVar) {
        this.j0 = ohcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(ohc ohcVar) {
        this.h0 = ohcVar;
    }

    public void setSideMenuBackgroundDrawable(ul0 ul0Var) {
        this.O = ul0Var;
        ul0Var.s(gl.M(16.0f));
        this.O.r(gl.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(ul0 ul0Var) {
        this.P = ul0Var;
        ul0Var.s(gl.M(18.0f));
        this.P.r(gl.M(7.0f));
    }

    @Override // xsb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        m();
    }
}
