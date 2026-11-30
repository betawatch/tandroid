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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j5c extends FrameLayout implements hq7, d94, qrb {
    public final i5c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final z4c K;
    public long L;
    public long M;
    public final fm0 N;
    public jl0 O;
    public jl0 P;
    public float Q;
    public float R;
    public bp1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final fm0 a;
    public boolean a0;
    public final fm0 b;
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
    public final trb h;
    public ggc h0;
    public Runnable i0;
    public ggc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final cv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final x4c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [w4c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [w4c] */
    public j5c(Activity activity, cv1 cv1Var, int i, long j, boolean z, trb trbVar) {
        super(activity);
        ViewGroup viewGroup;
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, true);
        this.b = new fm0(1, this, v43Var, 380L, false);
        this.N = new fm0(0, new r4c(this), v43Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = cv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = trbVar;
        long j2 = -j;
        this.n = gd2.p0(ef7.s1(i).M0(Long.valueOf(j2)));
        boolean x = jfc.x(ef7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !uv6.w("topics_end_reached_", j2, wec.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, rwe.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, rwe.d(64, -1.0f, lq7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        x4c x4cVar = new x4c(this, activity, i, new ggc(this) { // from class: w4c
            public final /* synthetic */ j5c b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                p2c p2cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                j5c j5cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        boolean z6 = j5cVar.r;
                        int i3 = j5cVar.e;
                        ef7 s1 = ef7.s1(i3);
                        long j8 = j5cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(j8));
                        p2c p2cVar2 = ef7.s1(i3).h4;
                        ArrayList l = p2cVar2.l(j9);
                        boolean z7 = j5cVar.n;
                        int i4 = d5c.b;
                        acc K = acc.K(d5c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(j5cVar.f0 == 0);
                        arrayList.add(K);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jdcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((acc) b00.g(1, arrayList)).z |= 8;
                                        }
                                        jdcVar.L();
                                        z3 = false;
                                    }
                                    acc K2 = acc.K(d5c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = ig3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j5cVar.f0;
                                    if (z7) {
                                        p2cVar = p2cVar2;
                                        j4 = ig3.n(tL_forumTopic.from_id);
                                    } else {
                                        p2cVar = p2cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    p2cVar2 = p2cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        p2c p2cVar3 = p2cVar2;
                        if (z3) {
                            jdcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !p2cVar3.e(j9) && j5cVar.w) {
                            acc K3 = acc.K(d5c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            acc K4 = acc.K(d5c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            acc K5 = acc.K(d5c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && gd2.w(15, M0)) || jfc.x(X1)) {
                                acc K6 = acc.K(d5c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = j5cVar.f;
                        p2c p2cVar4 = ef7.s1(j5cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = se4.g(((acc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        p2cVar4.w(arrayList3, j12);
                        p2cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jdc jdcVar2 = (jdc) obj2;
                        boolean z9 = j5cVar.n;
                        int i9 = j5cVar.e;
                        ef7 s12 = ef7.s1(i9);
                        long j13 = j5cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ef7.s1(i9).X1(Long.valueOf(j13));
                        p2c p2cVar5 = ef7.s1(i9).h4;
                        ArrayList l2 = p2cVar5.l(j14);
                        boolean z10 = j5cVar.r;
                        if (!z10) {
                            int i10 = h5c.b;
                            acc K7 = acc.K(h5c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(j5cVar.f0 == 0);
                            arrayList4.add(K7);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jdcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jdcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h5c.b;
                                    acc K8 = acc.K(h5c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = ig3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j5cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ig3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    K8.L(j6 == j7);
                                    arrayList4.add(K8);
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
                            jdcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !p2cVar5.e(j14) && j5cVar.w) {
                            int i13 = h5c.b;
                            acc K9 = acc.K(h5c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            acc K10 = acc.K(h5c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            acc K11 = acc.K(h5c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && gd2.w(15, M02)) || jfc.x(user2)) {
                                int i14 = h5c.b;
                                acc K12 = acc.K(h5c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new r4c(this), new r4c(this), trbVar);
        this.y = x4cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        x4cVar.H1(new ggc(this) { // from class: w4c
            public final /* synthetic */ j5c b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                p2c p2cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                j5c j5cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        boolean z6 = j5cVar.r;
                        int i3 = j5cVar.e;
                        ef7 s1 = ef7.s1(i3);
                        long j8 = j5cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(j8));
                        p2c p2cVar2 = ef7.s1(i3).h4;
                        ArrayList l = p2cVar2.l(j9);
                        boolean z7 = j5cVar.n;
                        int i4 = d5c.b;
                        acc K = acc.K(d5c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(j5cVar.f0 == 0);
                        arrayList.add(K);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jdcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((acc) b00.g(1, arrayList)).z |= 8;
                                        }
                                        jdcVar.L();
                                        z3 = false;
                                    }
                                    acc K2 = acc.K(d5c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = ig3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j5cVar.f0;
                                    if (z7) {
                                        p2cVar = p2cVar2;
                                        j4 = ig3.n(tL_forumTopic.from_id);
                                    } else {
                                        p2cVar = p2cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    p2cVar2 = p2cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        p2c p2cVar3 = p2cVar2;
                        if (z3) {
                            jdcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !p2cVar3.e(j9) && j5cVar.w) {
                            acc K3 = acc.K(d5c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            acc K4 = acc.K(d5c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            acc K5 = acc.K(d5c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && gd2.w(15, M0)) || jfc.x(X1)) {
                                acc K6 = acc.K(d5c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = j5cVar.f;
                        p2c p2cVar4 = ef7.s1(j5cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = se4.g(((acc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        p2cVar4.w(arrayList3, j12);
                        p2cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jdc jdcVar2 = (jdc) obj2;
                        boolean z9 = j5cVar.n;
                        int i9 = j5cVar.e;
                        ef7 s12 = ef7.s1(i9);
                        long j13 = j5cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ef7.s1(i9).X1(Long.valueOf(j13));
                        p2c p2cVar5 = ef7.s1(i9).h4;
                        ArrayList l2 = p2cVar5.l(j14);
                        boolean z10 = j5cVar.r;
                        if (!z10) {
                            int i10 = h5c.b;
                            acc K7 = acc.K(h5c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(j5cVar.f0 == 0);
                            arrayList4.add(K7);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jdcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jdcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h5c.b;
                                    acc K8 = acc.K(h5c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = ig3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j5cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ig3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    K8.L(j6 == j7);
                                    arrayList4.add(K8);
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
                            jdcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !p2cVar5.e(j14) && j5cVar.w) {
                            int i13 = h5c.b;
                            acc K9 = acc.K(h5c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            acc K10 = acc.K(h5c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            acc K11 = acc.K(h5c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && gd2.w(15, M02)) || jfc.x(user2)) {
                                int i14 = h5c.b;
                                acc K12 = acc.K(h5c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        x4cVar.setWillNotDraw(false);
        x4cVar.g3.r = false;
        x4cVar.getContext();
        yf2 yf2Var = new yf2((ViewGroup) x4cVar, (byte) 8);
        x4cVar.f3 = yf2Var;
        x4cVar.setLayoutManager(yf2Var);
        frameLayout.addView(x4cVar, rwe.d(-1, -1.0f, lq7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        x4cVar.j(new y4c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            i5c i5cVar = new i5c(i, trbVar, activity);
            this.E = i5cVar;
            i5cVar.c(true, false, this.f0 == 0);
            i5cVar.setOnClickListener(new View.OnClickListener(this) { // from class: u4c
                public final /* synthetic */ j5c b;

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
                    j5c j5cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = j5cVar.U;
                            if (!z4 && j5cVar.T && j5cVar.d0 == null && !j5cVar.W) {
                                if (!j5cVar.d) {
                                    j5cVar.d = true;
                                    j5cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = j5cVar.d0) != null) {
                                j5cVar.a(z3);
                                break;
                            } else {
                                j5cVar.a(z3);
                            }
                            break;
                        case 1:
                            z4c z4cVar = j5cVar.K;
                            z4cVar.C1(false);
                            x4c x4cVar2 = j5cVar.y;
                            x4cVar2.C1(false);
                            j5cVar.N.a(false, true);
                            hl.W3(z4cVar);
                            hl.W3(x4cVar2);
                            break;
                        default:
                            j5cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(i5cVar, rwe.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        z4c z4cVar = new z4c(activity, i, new ggc(this) { // from class: w4c
            public final /* synthetic */ j5c b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                p2c p2cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                j5c j5cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        boolean z6 = j5cVar.r;
                        int i3 = j5cVar.e;
                        ef7 s1 = ef7.s1(i3);
                        long j8 = j5cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(j8));
                        p2c p2cVar2 = ef7.s1(i3).h4;
                        ArrayList l = p2cVar2.l(j9);
                        boolean z7 = j5cVar.n;
                        int i4 = d5c.b;
                        acc K = acc.K(d5c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(j5cVar.f0 == 0);
                        arrayList.add(K);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jdcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((acc) b00.g(1, arrayList)).z |= 8;
                                        }
                                        jdcVar.L();
                                        z3 = false;
                                    }
                                    acc K2 = acc.K(d5c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = ig3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j5cVar.f0;
                                    if (z7) {
                                        p2cVar = p2cVar2;
                                        j4 = ig3.n(tL_forumTopic.from_id);
                                    } else {
                                        p2cVar = p2cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    p2cVar2 = p2cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        p2c p2cVar3 = p2cVar2;
                        if (z3) {
                            jdcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !p2cVar3.e(j9) && j5cVar.w) {
                            acc K3 = acc.K(d5c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            acc K4 = acc.K(d5c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            acc K5 = acc.K(d5c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && gd2.w(15, M0)) || jfc.x(X1)) {
                                acc K6 = acc.K(d5c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = j5cVar.f;
                        p2c p2cVar4 = ef7.s1(j5cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = se4.g(((acc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        p2cVar4.w(arrayList3, j12);
                        p2cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jdc jdcVar2 = (jdc) obj2;
                        boolean z9 = j5cVar.n;
                        int i9 = j5cVar.e;
                        ef7 s12 = ef7.s1(i9);
                        long j13 = j5cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ef7.s1(i9).X1(Long.valueOf(j13));
                        p2c p2cVar5 = ef7.s1(i9).h4;
                        ArrayList l2 = p2cVar5.l(j14);
                        boolean z10 = j5cVar.r;
                        if (!z10) {
                            int i10 = h5c.b;
                            acc K7 = acc.K(h5c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(j5cVar.f0 == 0);
                            arrayList4.add(K7);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jdcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jdcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h5c.b;
                                    acc K8 = acc.K(h5c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = ig3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j5cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ig3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    K8.L(j6 == j7);
                                    arrayList4.add(K8);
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
                            jdcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !p2cVar5.e(j14) && j5cVar.w) {
                            int i13 = h5c.b;
                            acc K9 = acc.K(h5c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            acc K10 = acc.K(h5c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            acc K11 = acc.K(h5c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && gd2.w(15, M02)) || jfc.x(user2)) {
                                int i14 = h5c.b;
                                acc K12 = acc.K(h5c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, new r4c(this), new r4c(this), trbVar);
        this.K = z4cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        z4cVar.H1(new ggc(this) { // from class: w4c
            public final /* synthetic */ j5c b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                p2c p2cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                j5c j5cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        jdc jdcVar = (jdc) obj2;
                        boolean z6 = j5cVar.r;
                        int i3 = j5cVar.e;
                        ef7 s1 = ef7.s1(i3);
                        long j8 = j5cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(j8));
                        p2c p2cVar2 = ef7.s1(i3).h4;
                        ArrayList l = p2cVar2.l(j9);
                        boolean z7 = j5cVar.n;
                        int i4 = d5c.b;
                        acc K = acc.K(d5c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(j5cVar.f0 == 0);
                        arrayList.add(K);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            jdcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((acc) b00.g(1, arrayList)).z |= 8;
                                        }
                                        jdcVar.L();
                                        z3 = false;
                                    }
                                    acc K2 = acc.K(d5c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = ig3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j5cVar.f0;
                                    if (z7) {
                                        p2cVar = p2cVar2;
                                        j4 = ig3.n(tL_forumTopic.from_id);
                                    } else {
                                        p2cVar = p2cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    p2cVar2 = p2cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        p2c p2cVar3 = p2cVar2;
                        if (z3) {
                            jdcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !p2cVar3.e(j9) && j5cVar.w) {
                            acc K3 = acc.K(d5c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            acc K4 = acc.K(d5c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            acc K5 = acc.K(d5c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && gd2.w(15, M0)) || jfc.x(X1)) {
                                acc K6 = acc.K(d5c.class);
                                K6.d = -2;
                                K6.C = -2L;
                                K6.H = null;
                                arrayList.add(K6);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        long j11 = j5cVar.f;
                        p2c p2cVar4 = ef7.s1(j5cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = se4.g(((acc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        p2cVar4.w(arrayList3, j12);
                        p2cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        jdc jdcVar2 = (jdc) obj2;
                        boolean z9 = j5cVar.n;
                        int i9 = j5cVar.e;
                        ef7 s12 = ef7.s1(i9);
                        long j13 = j5cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ef7.s1(i9).X1(Long.valueOf(j13));
                        p2c p2cVar5 = ef7.s1(i9).h4;
                        ArrayList l2 = p2cVar5.l(j14);
                        boolean z10 = j5cVar.r;
                        if (!z10) {
                            int i10 = h5c.b;
                            acc K7 = acc.K(h5c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(j5cVar.f0 == 0);
                            arrayList4.add(K7);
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
                                if (j5cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            jdcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        jdcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h5c.b;
                                    acc K8 = acc.K(h5c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = ig3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j5cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ig3.n(tL_forumTopic2.from_id);
                                    } else {
                                        j6 = j15;
                                        j7 = tL_forumTopic2.id;
                                    }
                                    K8.L(j6 == j7);
                                    arrayList4.add(K8);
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
                            jdcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !p2cVar5.e(j14) && j5cVar.w) {
                            int i13 = h5c.b;
                            acc K9 = acc.K(h5c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            acc K10 = acc.K(h5c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            acc K11 = acc.K(h5c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && gd2.w(15, M02)) || jfc.x(user2)) {
                                int i14 = h5c.b;
                                acc K12 = acc.K(h5c.class);
                                K12.d = -2;
                                K12.C = -2L;
                                K12.H = null;
                                K12.r = false;
                                arrayList4.add(K12);
                                break;
                            }
                        }
                        break;
                }
            }
        }, false);
        z4cVar.g3.r = false;
        z4cVar.setClipToPadding(false);
        z4cVar.setClipChildren(false);
        viewGroup2.addView(z4cVar, rwe.d(-1, -1.0f, lq7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        z4cVar.j(new y4c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: u4c
            public final /* synthetic */ j5c b;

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
                j5c j5cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j5cVar.U;
                        if (!z4 && j5cVar.T && j5cVar.d0 == null && !j5cVar.W) {
                            if (!j5cVar.d) {
                                j5cVar.d = true;
                                j5cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j5cVar.d0) != null) {
                            j5cVar.a(z3);
                            break;
                        } else {
                            j5cVar.a(z3);
                        }
                        break;
                    case 1:
                        z4c z4cVar2 = j5cVar.K;
                        z4cVar2.C1(false);
                        x4c x4cVar2 = j5cVar.y;
                        x4cVar2.C1(false);
                        j5cVar.N.a(false, true);
                        hl.W3(z4cVar2);
                        hl.W3(x4cVar2);
                        break;
                    default:
                        j5cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: u4c
            public final /* synthetic */ j5c b;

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
                j5c j5cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j5cVar.U;
                        if (!z4 && j5cVar.T && j5cVar.d0 == null && !j5cVar.W) {
                            if (!j5cVar.d) {
                                j5cVar.d = true;
                                j5cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j5cVar.d0) != null) {
                            j5cVar.a(z3);
                            break;
                        } else {
                            j5cVar.a(z3);
                        }
                        break;
                    case 1:
                        z4c z4cVar2 = j5cVar.K;
                        z4cVar2.C1(false);
                        x4c x4cVar2 = j5cVar.y;
                        x4cVar2.C1(false);
                        j5cVar.N.a(false, true);
                        hl.W3(z4cVar2);
                        hl.W3(x4cVar2);
                        break;
                    default:
                        j5cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, rwe.e(44, 36, 51));
        viewGroup2.addView(g2, rwe.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: u4c
            public final /* synthetic */ j5c b;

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
                j5c j5cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j5cVar.U;
                        if (!z4 && j5cVar.T && j5cVar.d0 == null && !j5cVar.W) {
                            if (!j5cVar.d) {
                                j5cVar.d = true;
                                j5cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j5cVar.d0) != null) {
                            j5cVar.a(z3);
                            break;
                        } else {
                            j5cVar.a(z3);
                        }
                        break;
                    case 1:
                        z4c z4cVar2 = j5cVar.K;
                        z4cVar2.C1(false);
                        x4c x4cVar2 = j5cVar.y;
                        x4cVar2.C1(false);
                        j5cVar.N.a(false, true);
                        hl.W3(z4cVar2);
                        hl.W3(x4cVar2);
                        break;
                    default:
                        j5cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: u4c
            public final /* synthetic */ j5c b;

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
                j5c j5cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j5cVar.U;
                        if (!z4 && j5cVar.T && j5cVar.d0 == null && !j5cVar.W) {
                            if (!j5cVar.d) {
                                j5cVar.d = true;
                                j5cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j5cVar.d0) != null) {
                            j5cVar.a(z3);
                            break;
                        } else {
                            j5cVar.a(z3);
                        }
                        break;
                    case 1:
                        z4c z4cVar2 = j5cVar.K;
                        z4cVar2.C1(false);
                        x4c x4cVar2 = j5cVar.y;
                        x4cVar2.C1(false);
                        j5cVar.N.a(false, true);
                        hl.W3(z4cVar2);
                        hl.W3(x4cVar2);
                        break;
                    default:
                        j5cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, rwe.e(44, 36, 51));
        viewGroup2.addView(g4, rwe.e(64, 48, 51));
        ef7.s1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = ef7.s1(i).Y3;
        if (z && uv6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && uv6.w("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        c3f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = lq7.t5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = ef7.s1(i2).h4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            lq7.f(i2).n(this, i);
            lq7.f(i2).n(this, 2);
            return;
        }
        lq7.f(i2).b(this, i);
        lq7.f(i2).b(this, 2);
        p2c p2cVar = ef7.s1(i2).h4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = p2cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        p2cVar.y(j3, true);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        m();
    }

    @Override // d94
    public final void X(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            ef7.s1(this.e).Y3.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        byte b = 1;
        if (!z) {
            this.T = !this.T;
        }
        this.U = z;
        this.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new o3c(this, b));
        this.e0.addListener(new a5a((byte) 9, this, z));
        this.e0.setInterpolator(jb2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z6));
    }

    public final void b() {
        int i = xrb.z6;
        trb trbVar = this.h;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(xrb.Fi, trbVar);
        int f = fn2.f(1.0f - this.V, v0, v02);
        int f2 = fn2.f(this.V, v0, v02);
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
        ArrayList l = ef7.s1(this.e).h4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ef7.s5;
            if ((intValue & 512) > 0) {
                ef7.s1(this.e).h4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + hl.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + hl.M(50.0f)));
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
        fm0 fm0Var = this.N;
        float f = fm0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(hl.S1(0.4f, 1.0f, f));
        imageView.setScaleY(hl.S1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(hl.S1(0.4f, 1.0f, f));
        imageView2.setScaleY(hl.S1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - fm0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(hl.S1(0.4f, 1.0f, f2));
        imageView3.setScaleY(hl.S1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(hl.S1(0.4f, 1.0f, f2));
        imageView4.setScaleY(hl.S1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float S1 = hl.S1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(S1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - hl.M(50.0f)) - this.Q) + hl.V1(h(f5c.c), hl.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + hl.V1(h(f5c.a), -hl.M(43.0f), 0));
        }
    }

    public f5c getCurrentTabsPosition() {
        return this.U ? f5c.b : this.T ? f5c.c : f5c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(f5c f5cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (f5cVar == f5c.b) {
            return this.V * f;
        }
        if ((f5cVar != f5c.a || this.T) && !(f5cVar == f5c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                x4c x4cVar = this.y;
                if (i >= x4cVar.getChildCount()) {
                    break;
                }
                acc G = x4cVar.g3.G(RecyclerView.S(x4cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                z4c z4cVar = this.K;
                if (i2 >= z4cVar.getChildCount()) {
                    break;
                }
                acc G2 = z4cVar.g3.G(RecyclerView.S(z4cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        p2c p2cVar = ef7.s1(this.e).h4;
        long j = this.f;
        if (p2cVar.e(-j)) {
            return;
        }
        p2cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            ggc ggcVar = this.j0;
            if (ggcVar != null) {
                ggcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        ggc ggcVar2 = this.h0;
        if (ggcVar2 != null) {
            ggcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        ef7 ef7Var;
        final j5c j5cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final j5c j5cVar2;
        final jw5 jw5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        ef7 s1 = ef7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        cv1 cv1Var = this.s;
        final jw5 L = jw5.L(cv1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (gd2.p0(M03)) {
            long n = ig3.n(tL_forumTopic.from_id);
            if (n == 0 || !gd2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            jw5Var = L;
            jw5Var.b(R.drawable.msg_clear, xd6.M0(2131752046, null), new n49((Object) this, (Object) jw5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (gd2.p0(chat) && gd2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = ef7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = ef7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && gd2.w(2, M04)) {
                jw5Var.b(R.drawable.msg_remove, xd6.M0(2131753711, null), null, false);
                a8 B = jw5Var.B();
                B.setVisibility(8);
                ef7 s12 = ef7.s1(i6);
                nu5 nu5Var = new nu5(this, B, jw5Var, j2, X12, M04, (byte) 3);
                jw5Var = jw5Var;
                s12.K0(M04, X12, nu5Var);
            }
            j5cVar2 = this;
        } else {
            if (gd2.y(15, M03) || jfc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751409;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751410;
                }
                ef7Var = s1;
                j5cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, xd6.M0(i2, null), new cwa((Object) this, (Object) L, (Object) ef7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, xd6.M0(2131750662, null), new s4c(j5cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                ef7Var = s1;
                j5cVar = this;
            }
            if (gd2.y(i3, M03) || jfc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, xd6.M0(2131751173, null), new Runnable(j5cVar) { // from class: t4c
                    public final /* synthetic */ j5c b;

                    {
                        this.b = j5cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        j5c j5cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        jw5 jw5Var2 = L;
                        switch (b4) {
                            case 0:
                                jw5Var2.v();
                                j5cVar3.s.presentFragment(u1c.e0(-j5cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                jw5Var2.v();
                                ef7.s1(j5cVar3.e).h4.z(tL_forumTopic3.id, -j5cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                jw5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kc kcVar = new kc((byte) 10);
                                j5c j5cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j5cVar4.getContext());
                                String J0 = xd6.J0(hashSet.size(), "DeleteTopics");
                                id idVar = alertDialog$Builder.a;
                                idVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = j5cVar4.f0;
                                if (hashSet.size() == 1) {
                                    idVar.U = xd6.a0(null, null, 2131751455, ef7.s1(j5cVar4.e).h4.f(-j5cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    idVar.U = xd6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(xd6.M0(2131751555, null), new qo1(j5cVar4, arrayList, j4, hashSet, kcVar));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), new llb((byte) 15));
                                idVar.show();
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = cv1Var.getCurrentAccount();
            trb resourceProvider = cv1Var.getResourceProvider();
            long j5 = j5cVar.f;
            qc2 qc2Var = new qc2(L, currentAccount, j5, j4, cv1Var, resourceProvider);
            jw5 M = L.M();
            M.b(R.drawable.msg_arrow_back, xd6.M0(2131753741, null), new xn1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, xd6.M0(2131744995, null), new qc7(L, currentAccount, j5, j4, M, cv1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, xd6.M0(2131748054, null), new nr6((Object) L, (Object) resourceProvider, currentAccount, (Object) qc2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, xd6.M0(2131747636, null), new zw4((Object) L, j5, j4, (Object) cv1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new rc2(L, currentAccount, j5, j4, cv1Var, resourceProvider), false);
            new sc2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = j5cVar.f;
            ef7 ef7Var2 = ef7Var;
            if (ef7Var2.p2(j7, j6, null)) {
                M0 = xd6.M0(2131743496, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = xd6.M0(2131748060, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            j5cVar2 = this;
            jw5Var = L;
            jw5Var.b(i7, M0, new o0b(j5cVar2, ef7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (!gd2.i(i6, chat2, tL_forumTopic) || jfc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = xd6.M0(2131745803, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = xd6.M0(2131751996, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                jw5Var.b(i5, M02, new Runnable(j5cVar2) { // from class: t4c
                    public final /* synthetic */ j5c b;

                    {
                        this.b = j5cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        j5c j5cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        jw5 jw5Var2 = jw5Var;
                        switch (b4) {
                            case 0:
                                jw5Var2.v();
                                j5cVar3.s.presentFragment(u1c.e0(-j5cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                jw5Var2.v();
                                ef7.s1(j5cVar3.e).h4.z(tL_forumTopic3.id, -j5cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                jw5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kc kcVar = new kc((byte) 10);
                                j5c j5cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j5cVar4.getContext());
                                String J0 = xd6.J0(hashSet.size(), "DeleteTopics");
                                id idVar = alertDialog$Builder.a;
                                idVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j5cVar4.f0;
                                if (hashSet.size() == 1) {
                                    idVar.U = xd6.a0(null, null, 2131751455, ef7.s1(j5cVar4.e).h4.f(-j5cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    idVar.U = xd6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(xd6.M0(2131751555, null), new qo1(j5cVar4, arrayList, j42, hashSet, kcVar));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), new llb((byte) 15));
                                idVar.show();
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (gd2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                jw5Var.b(R.drawable.msg_delete, xd6.J0(b, "DeleteTopics"), new Runnable(j5cVar2) { // from class: t4c
                    public final /* synthetic */ j5c b;

                    {
                        this.b = j5cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        j5c j5cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        jw5 jw5Var2 = jw5Var;
                        switch (b42) {
                            case 0:
                                jw5Var2.v();
                                j5cVar3.s.presentFragment(u1c.e0(-j5cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                jw5Var2.v();
                                ef7.s1(j5cVar3.e).h4.z(tL_forumTopic3.id, -j5cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                jw5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                kc kcVar = new kc((byte) 10);
                                j5c j5cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j5cVar4.getContext());
                                String J0 = xd6.J0(hashSet.size(), "DeleteTopics");
                                id idVar = alertDialog$Builder.a;
                                idVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j5cVar4.f0;
                                if (hashSet.size() == 1) {
                                    idVar.U = xd6.a0(null, null, 2131751455, ef7.s1(j5cVar4.e).h4.f(-j5cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    idVar.U = xd6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(xd6.M0(2131751555, null), new qo1(j5cVar4, arrayList, j42, hashSet, kcVar));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), new llb((byte) 15));
                                idVar.show();
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof e5c;
        trb trbVar = j5cVar2.h;
        if (z3) {
            a5c a5cVar = new a5c();
            Paint paint = new Paint(1);
            a5cVar.a = paint;
            a5cVar.b = new RectF();
            paint.setColor(xrb.v0(xrb.G8, trbVar));
            jw5Var.Z(a5cVar);
            jw5Var.d0(hl.M(16.0f), 0.0f);
        } else if (z) {
            jw5Var.Z(xrb.b0(hl.M(16.0f), xrb.v0(xrb.d6, trbVar)));
            jw5Var.Y(5);
        } else {
            int M2 = hl.M(5.0f);
            int M3 = hl.M(5.0f);
            int v0 = xrb.v0(xrb.d6, trbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            jw5Var.Z(shapeDrawable);
        }
        jw5Var.c0();
        return true;
    }

    public final void m() {
        bp1 bp1Var = this.S;
        if (bp1Var != null) {
            bp1Var.run();
        }
        f();
        float h = h(f5c.b);
        float V1 = hl.V1(h, -hl.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(V1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = xrb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        trb trbVar = this.h;
        vsb.s(imageView, i, trbVar, mode);
        vsb.s(this.G, i, trbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        x4c x4cVar = this.y;
        boolean canScrollHorizontally = x4cVar.canScrollHorizontally(-1);
        x4cVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            x4cVar.y0(0);
        }
        z4c z4cVar = this.K;
        boolean canScrollVertically = z4cVar.canScrollVertically(-1);
        z4cVar.g3.O(true);
        if (!canScrollVertically) {
            z4cVar.y0(0);
        }
        hl.d3(new s4c(this, b));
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
        x4c x4cVar = this.y;
        x4cVar.g3.O(true);
        x4cVar.invalidate();
        this.K.g3.O(true);
        i5c i5cVar = this.E;
        if (i5cVar != null) {
            i5cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(ggc ggcVar) {
        this.j0 = ggcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(ggc ggcVar) {
        this.h0 = ggcVar;
    }

    public void setSideMenuBackgroundDrawable(jl0 jl0Var) {
        this.O = jl0Var;
        jl0Var.s(hl.M(16.0f));
        this.O.r(hl.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(jl0 jl0Var) {
        this.P = jl0Var;
        jl0Var.s(hl.M(18.0f));
        this.P.r(hl.M(7.0f));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
