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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c4c extends FrameLayout implements ap7, b94, hqb {
    public final b4c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final s3c K;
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
    public final kqb h;
    public zec h0;
    public Runnable i0;
    public zec j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final cv1 s;
    public final boolean w;
    public final FrameLayout x;
    public final q3c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [p3c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [p3c] */
    public c4c(Activity activity, cv1 cv1Var, int i, long j, boolean z, kqb kqbVar) {
        super(activity);
        ViewGroup viewGroup;
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 380L, true);
        this.b = new fm0(1, this, t43Var, 380L, false);
        this.N = new fm0(0, new k3c(this), t43Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = cv1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = kqbVar;
        long j2 = -j;
        this.n = fd2.p0(ce7.s1(i).M0(Long.valueOf(j2)));
        boolean x = cec.x(ce7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !uv6.v("topics_end_reached_", j2, pdc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, que.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, que.d(64, -1.0f, ep7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        q3c q3cVar = new q3c(this, activity, i, new zec(this) { // from class: p3c
            public final /* synthetic */ c4c b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1c h1cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                c4c c4cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ccc cccVar = (ccc) obj2;
                        boolean z6 = c4cVar.r;
                        int i3 = c4cVar.e;
                        ce7 s1 = ce7.s1(i3);
                        long j8 = c4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(j8));
                        h1c h1cVar2 = ce7.s1(i3).h4;
                        ArrayList l = h1cVar2.l(j9);
                        boolean z7 = c4cVar.n;
                        int i4 = w3c.b;
                        tac K = tac.K(w3c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            cccVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((tac) b00.g(1, arrayList)).z |= 8;
                                        }
                                        cccVar.L();
                                        z3 = false;
                                    }
                                    tac K2 = tac.K(w3c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = fg3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c4cVar.f0;
                                    if (z7) {
                                        h1cVar = h1cVar2;
                                        j4 = fg3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1cVar = h1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1cVar2 = h1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1c h1cVar3 = h1cVar2;
                        if (z3) {
                            cccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !h1cVar3.e(j9) && c4cVar.w) {
                            tac K3 = tac.K(w3c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            tac K4 = tac.K(w3c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            tac K5 = tac.K(w3c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && fd2.w(15, M0)) || cec.x(X1)) {
                                tac K6 = tac.K(w3c.class);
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
                        long j11 = c4cVar.f;
                        h1c h1cVar4 = ce7.s1(c4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = me4.g(((tac) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1cVar4.w(arrayList3, j12);
                        h1cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ccc cccVar2 = (ccc) obj2;
                        boolean z9 = c4cVar.n;
                        int i9 = c4cVar.e;
                        ce7 s12 = ce7.s1(i9);
                        long j13 = c4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ce7.s1(i9).X1(Long.valueOf(j13));
                        h1c h1cVar5 = ce7.s1(i9).h4;
                        ArrayList l2 = h1cVar5.l(j14);
                        boolean z10 = c4cVar.r;
                        if (!z10) {
                            int i10 = a4c.b;
                            tac K7 = tac.K(a4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            cccVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        cccVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a4c.b;
                                    tac K8 = tac.K(a4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = fg3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c4cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fg3.n(tL_forumTopic2.from_id);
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
                            cccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !h1cVar5.e(j14) && c4cVar.w) {
                            int i13 = a4c.b;
                            tac K9 = tac.K(a4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            tac K10 = tac.K(a4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            tac K11 = tac.K(a4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && fd2.w(15, M02)) || cec.x(user2)) {
                                int i14 = a4c.b;
                                tac K12 = tac.K(a4c.class);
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
        }, new k3c(this), new k3c(this), kqbVar);
        this.y = q3cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        q3cVar.H1(new zec(this) { // from class: p3c
            public final /* synthetic */ c4c b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1c h1cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                c4c c4cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ccc cccVar = (ccc) obj2;
                        boolean z6 = c4cVar.r;
                        int i3 = c4cVar.e;
                        ce7 s1 = ce7.s1(i3);
                        long j8 = c4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(j8));
                        h1c h1cVar2 = ce7.s1(i3).h4;
                        ArrayList l = h1cVar2.l(j9);
                        boolean z7 = c4cVar.n;
                        int i4 = w3c.b;
                        tac K = tac.K(w3c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            cccVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((tac) b00.g(1, arrayList)).z |= 8;
                                        }
                                        cccVar.L();
                                        z3 = false;
                                    }
                                    tac K2 = tac.K(w3c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = fg3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c4cVar.f0;
                                    if (z7) {
                                        h1cVar = h1cVar2;
                                        j4 = fg3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1cVar = h1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1cVar2 = h1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1c h1cVar3 = h1cVar2;
                        if (z3) {
                            cccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !h1cVar3.e(j9) && c4cVar.w) {
                            tac K3 = tac.K(w3c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            tac K4 = tac.K(w3c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            tac K5 = tac.K(w3c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && fd2.w(15, M0)) || cec.x(X1)) {
                                tac K6 = tac.K(w3c.class);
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
                        long j11 = c4cVar.f;
                        h1c h1cVar4 = ce7.s1(c4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = me4.g(((tac) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1cVar4.w(arrayList3, j12);
                        h1cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ccc cccVar2 = (ccc) obj2;
                        boolean z9 = c4cVar.n;
                        int i9 = c4cVar.e;
                        ce7 s12 = ce7.s1(i9);
                        long j13 = c4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ce7.s1(i9).X1(Long.valueOf(j13));
                        h1c h1cVar5 = ce7.s1(i9).h4;
                        ArrayList l2 = h1cVar5.l(j14);
                        boolean z10 = c4cVar.r;
                        if (!z10) {
                            int i10 = a4c.b;
                            tac K7 = tac.K(a4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            cccVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        cccVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a4c.b;
                                    tac K8 = tac.K(a4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = fg3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c4cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fg3.n(tL_forumTopic2.from_id);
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
                            cccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !h1cVar5.e(j14) && c4cVar.w) {
                            int i13 = a4c.b;
                            tac K9 = tac.K(a4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            tac K10 = tac.K(a4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            tac K11 = tac.K(a4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && fd2.w(15, M02)) || cec.x(user2)) {
                                int i14 = a4c.b;
                                tac K12 = tac.K(a4c.class);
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
        q3cVar.setWillNotDraw(false);
        q3cVar.g3.r = false;
        q3cVar.getContext();
        xf2 xf2Var = new xf2((ViewGroup) q3cVar, (byte) 8);
        q3cVar.f3 = xf2Var;
        q3cVar.setLayoutManager(xf2Var);
        frameLayout.addView(q3cVar, que.d(-1, -1.0f, ep7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        q3cVar.j(new r3c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            b4c b4cVar = new b4c(i, kqbVar, activity);
            this.E = b4cVar;
            b4cVar.c(true, false, this.f0 == 0);
            b4cVar.setOnClickListener(new View.OnClickListener(this) { // from class: n3c
                public final /* synthetic */ c4c b;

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
                    c4c c4cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = c4cVar.U;
                            if (!z4 && c4cVar.T && c4cVar.d0 == null && !c4cVar.W) {
                                if (!c4cVar.d) {
                                    c4cVar.d = true;
                                    c4cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = c4cVar.d0) != null) {
                                c4cVar.a(z3);
                                break;
                            } else {
                                c4cVar.a(z3);
                            }
                            break;
                        case 1:
                            s3c s3cVar = c4cVar.K;
                            s3cVar.C1(false);
                            q3c q3cVar2 = c4cVar.y;
                            q3cVar2.C1(false);
                            c4cVar.N.a(false, true);
                            gl.W3(s3cVar);
                            gl.W3(q3cVar2);
                            break;
                        default:
                            c4cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(b4cVar, que.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        s3c s3cVar = new s3c(activity, i, new zec(this) { // from class: p3c
            public final /* synthetic */ c4c b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1c h1cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                c4c c4cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ccc cccVar = (ccc) obj2;
                        boolean z6 = c4cVar.r;
                        int i3 = c4cVar.e;
                        ce7 s1 = ce7.s1(i3);
                        long j8 = c4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(j8));
                        h1c h1cVar2 = ce7.s1(i3).h4;
                        ArrayList l = h1cVar2.l(j9);
                        boolean z7 = c4cVar.n;
                        int i4 = w3c.b;
                        tac K = tac.K(w3c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            cccVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((tac) b00.g(1, arrayList)).z |= 8;
                                        }
                                        cccVar.L();
                                        z3 = false;
                                    }
                                    tac K2 = tac.K(w3c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = fg3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c4cVar.f0;
                                    if (z7) {
                                        h1cVar = h1cVar2;
                                        j4 = fg3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1cVar = h1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1cVar2 = h1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1c h1cVar3 = h1cVar2;
                        if (z3) {
                            cccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !h1cVar3.e(j9) && c4cVar.w) {
                            tac K3 = tac.K(w3c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            tac K4 = tac.K(w3c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            tac K5 = tac.K(w3c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && fd2.w(15, M0)) || cec.x(X1)) {
                                tac K6 = tac.K(w3c.class);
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
                        long j11 = c4cVar.f;
                        h1c h1cVar4 = ce7.s1(c4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = me4.g(((tac) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1cVar4.w(arrayList3, j12);
                        h1cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ccc cccVar2 = (ccc) obj2;
                        boolean z9 = c4cVar.n;
                        int i9 = c4cVar.e;
                        ce7 s12 = ce7.s1(i9);
                        long j13 = c4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ce7.s1(i9).X1(Long.valueOf(j13));
                        h1c h1cVar5 = ce7.s1(i9).h4;
                        ArrayList l2 = h1cVar5.l(j14);
                        boolean z10 = c4cVar.r;
                        if (!z10) {
                            int i10 = a4c.b;
                            tac K7 = tac.K(a4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            cccVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        cccVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a4c.b;
                                    tac K8 = tac.K(a4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = fg3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c4cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fg3.n(tL_forumTopic2.from_id);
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
                            cccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !h1cVar5.e(j14) && c4cVar.w) {
                            int i13 = a4c.b;
                            tac K9 = tac.K(a4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            tac K10 = tac.K(a4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            tac K11 = tac.K(a4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && fd2.w(15, M02)) || cec.x(user2)) {
                                int i14 = a4c.b;
                                tac K12 = tac.K(a4c.class);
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
        }, new k3c(this), new k3c(this), kqbVar);
        this.K = s3cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        s3cVar.H1(new zec(this) { // from class: p3c
            public final /* synthetic */ c4c b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                h1c h1cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                c4c c4cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ccc cccVar = (ccc) obj2;
                        boolean z6 = c4cVar.r;
                        int i3 = c4cVar.e;
                        ce7 s1 = ce7.s1(i3);
                        long j8 = c4cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(j8));
                        h1c h1cVar2 = ce7.s1(i3).h4;
                        ArrayList l = h1cVar2.l(j9);
                        boolean z7 = c4cVar.n;
                        int i4 = w3c.b;
                        tac K = tac.K(w3c.class);
                        K.d = 0;
                        K.C = 0L;
                        K.H = null;
                        K.r = z7;
                        K.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            cccVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((tac) b00.g(1, arrayList)).z |= 8;
                                        }
                                        cccVar.L();
                                        z3 = false;
                                    }
                                    tac K2 = tac.K(w3c.class);
                                    K2.y = j8;
                                    K2.d = tL_forumTopic.id;
                                    K2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        K2.C = fg3.n(tL_forumTopic.from_id);
                                        K2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = c4cVar.f0;
                                    if (z7) {
                                        h1cVar = h1cVar2;
                                        j4 = fg3.n(tL_forumTopic.from_id);
                                    } else {
                                        h1cVar = h1cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    K2.L(j10 == j4);
                                    arrayList.add(K2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    h1cVar2 = h1cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        h1c h1cVar3 = h1cVar2;
                        if (z3) {
                            cccVar.L();
                        }
                        if (l != null && !l.isEmpty() && !h1cVar3.e(j9) && c4cVar.w) {
                            tac K3 = tac.K(w3c.class);
                            K3.d = -2;
                            K3.s = true;
                            arrayList.add(K3);
                            tac K4 = tac.K(w3c.class);
                            K4.d = -3;
                            K4.s = true;
                            arrayList.add(K4);
                            tac K5 = tac.K(w3c.class);
                            K5.d = -4;
                            K5.s = true;
                            arrayList.add(K5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && fd2.w(15, M0)) || cec.x(X1)) {
                                tac K6 = tac.K(w3c.class);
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
                        long j11 = c4cVar.f;
                        h1c h1cVar4 = ce7.s1(c4cVar.e).h4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = me4.g(((tac) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        h1cVar4.w(arrayList3, j12);
                        h1cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ccc cccVar2 = (ccc) obj2;
                        boolean z9 = c4cVar.n;
                        int i9 = c4cVar.e;
                        ce7 s12 = ce7.s1(i9);
                        long j13 = c4cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ce7.s1(i9).X1(Long.valueOf(j13));
                        h1c h1cVar5 = ce7.s1(i9).h4;
                        ArrayList l2 = h1cVar5.l(j14);
                        boolean z10 = c4cVar.r;
                        if (!z10) {
                            int i10 = a4c.b;
                            tac K7 = tac.K(a4c.class);
                            K7.d = 0;
                            K7.C = 0L;
                            K7.H = null;
                            K7.r = z9;
                            K7.z = z10 ? 1 : 0;
                            K7.L(c4cVar.f0 == 0);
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
                                if (c4cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            cccVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        cccVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = a4c.b;
                                    tac K8 = tac.K(a4c.class);
                                    K8.y = j13;
                                    K8.d = tL_forumTopic2.id;
                                    K8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        K8.C = fg3.n(tL_forumTopic2.from_id);
                                        K8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = c4cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = fg3.n(tL_forumTopic2.from_id);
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
                            cccVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !h1cVar5.e(j14) && c4cVar.w) {
                            int i13 = a4c.b;
                            tac K9 = tac.K(a4c.class);
                            K9.d = -2;
                            K9.s = true;
                            K9.e = false;
                            arrayList4.add(K9);
                            tac K10 = tac.K(a4c.class);
                            K10.d = -3;
                            K10.s = true;
                            K10.e = false;
                            arrayList4.add(K10);
                            tac K11 = tac.K(a4c.class);
                            K11.d = -4;
                            K11.s = true;
                            K11.e = false;
                            arrayList4.add(K11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && fd2.w(15, M02)) || cec.x(user2)) {
                                int i14 = a4c.b;
                                tac K12 = tac.K(a4c.class);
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
        s3cVar.g3.r = false;
        s3cVar.setClipToPadding(false);
        s3cVar.setClipChildren(false);
        viewGroup2.addView(s3cVar, que.d(-1, -1.0f, ep7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        s3cVar.j(new r3c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: n3c
            public final /* synthetic */ c4c b;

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
                c4c c4cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c4cVar.U;
                        if (!z4 && c4cVar.T && c4cVar.d0 == null && !c4cVar.W) {
                            if (!c4cVar.d) {
                                c4cVar.d = true;
                                c4cVar.o(true);
                                break;
                            }
                        } else if ((r2 = c4cVar.d0) != null) {
                            c4cVar.a(z3);
                            break;
                        } else {
                            c4cVar.a(z3);
                        }
                        break;
                    case 1:
                        s3c s3cVar2 = c4cVar.K;
                        s3cVar2.C1(false);
                        q3c q3cVar2 = c4cVar.y;
                        q3cVar2.C1(false);
                        c4cVar.N.a(false, true);
                        gl.W3(s3cVar2);
                        gl.W3(q3cVar2);
                        break;
                    default:
                        c4cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: n3c
            public final /* synthetic */ c4c b;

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
                c4c c4cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c4cVar.U;
                        if (!z4 && c4cVar.T && c4cVar.d0 == null && !c4cVar.W) {
                            if (!c4cVar.d) {
                                c4cVar.d = true;
                                c4cVar.o(true);
                                break;
                            }
                        } else if ((r2 = c4cVar.d0) != null) {
                            c4cVar.a(z3);
                            break;
                        } else {
                            c4cVar.a(z3);
                        }
                        break;
                    case 1:
                        s3c s3cVar2 = c4cVar.K;
                        s3cVar2.C1(false);
                        q3c q3cVar2 = c4cVar.y;
                        q3cVar2.C1(false);
                        c4cVar.N.a(false, true);
                        gl.W3(s3cVar2);
                        gl.W3(q3cVar2);
                        break;
                    default:
                        c4cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, que.e(44, 36, 51));
        viewGroup2.addView(g2, que.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: n3c
            public final /* synthetic */ c4c b;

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
                c4c c4cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c4cVar.U;
                        if (!z4 && c4cVar.T && c4cVar.d0 == null && !c4cVar.W) {
                            if (!c4cVar.d) {
                                c4cVar.d = true;
                                c4cVar.o(true);
                                break;
                            }
                        } else if ((r2 = c4cVar.d0) != null) {
                            c4cVar.a(z3);
                            break;
                        } else {
                            c4cVar.a(z3);
                        }
                        break;
                    case 1:
                        s3c s3cVar2 = c4cVar.K;
                        s3cVar2.C1(false);
                        q3c q3cVar2 = c4cVar.y;
                        q3cVar2.C1(false);
                        c4cVar.N.a(false, true);
                        gl.W3(s3cVar2);
                        gl.W3(q3cVar2);
                        break;
                    default:
                        c4cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: n3c
            public final /* synthetic */ c4c b;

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
                c4c c4cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = c4cVar.U;
                        if (!z4 && c4cVar.T && c4cVar.d0 == null && !c4cVar.W) {
                            if (!c4cVar.d) {
                                c4cVar.d = true;
                                c4cVar.o(true);
                                break;
                            }
                        } else if ((r2 = c4cVar.d0) != null) {
                            c4cVar.a(z3);
                            break;
                        } else {
                            c4cVar.a(z3);
                        }
                        break;
                    case 1:
                        s3c s3cVar2 = c4cVar.K;
                        s3cVar2.C1(false);
                        q3c q3cVar2 = c4cVar.y;
                        q3cVar2.C1(false);
                        c4cVar.N.a(false, true);
                        gl.W3(s3cVar2);
                        gl.W3(q3cVar2);
                        break;
                    default:
                        c4cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, que.e(44, 36, 51));
        viewGroup2.addView(g4, que.e(64, 48, 51));
        ce7.s1(i).h4.n(3, j2, false);
        SharedPreferences sharedPreferences = ce7.s1(i).Y3;
        if (z && uv6.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && uv6.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        g1f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = ep7.t5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = ce7.s1(i2).h4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            ep7.f(i2).n(this, i);
            ep7.f(i2).n(this, 2);
            return;
        }
        ep7.f(i2).b(this, i);
        ep7.f(i2).b(this, 2);
        h1c h1cVar = ce7.s1(i2).h4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = h1cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        h1cVar.y(j3, true);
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
        ofFloat.addUpdateListener(new h2c(this, b));
        this.e0.addListener(new t3a((byte) 9, this, z));
        this.e0.setInterpolator(ib2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z6));
    }

    public final void b() {
        int i = pqb.z6;
        kqb kqbVar = this.h;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.Fi, kqbVar);
        int f = en2.f(1.0f - this.V, v0, v02);
        int f2 = en2.f(this.V, v0, v02);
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
        ArrayList l = ce7.s1(this.e).h4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ce7.s5;
            if ((intValue & 512) > 0) {
                ce7.s1(this.e).h4.y(-j, false);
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
        fm0 fm0Var = this.N;
        float f = fm0Var.e;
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
        float f2 = 1.0f - fm0Var.e;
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
            frameLayout.setTranslationY(((getMeasuredHeight() - gl.M(50.0f)) - this.Q) + gl.V1(h(y3c.c), gl.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + gl.V1(h(y3c.a), -gl.M(43.0f), 0));
        }
    }

    public y3c getCurrentTabsPosition() {
        return this.U ? y3c.b : this.T ? y3c.c : y3c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(y3c y3cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (y3cVar == y3c.b) {
            return this.V * f;
        }
        if ((y3cVar != y3c.a || this.T) && !(y3cVar == y3c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                q3c q3cVar = this.y;
                if (i >= q3cVar.getChildCount()) {
                    break;
                }
                tac G = q3cVar.g3.G(RecyclerView.S(q3cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                s3c s3cVar = this.K;
                if (i2 >= s3cVar.getChildCount()) {
                    break;
                }
                tac G2 = s3cVar.g3.G(RecyclerView.S(s3cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        h1c h1cVar = ce7.s1(this.e).h4;
        long j = this.f;
        if (h1cVar.e(-j)) {
            return;
        }
        h1cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            zec zecVar = this.j0;
            if (zecVar != null) {
                zecVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        zec zecVar2 = this.h0;
        if (zecVar2 != null) {
            zecVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        ce7 ce7Var;
        final c4c c4cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final c4c c4cVar2;
        final gv5 gv5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        ce7 s1 = ce7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        cv1 cv1Var = this.s;
        final gv5 L = gv5.L(cv1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (fd2.p0(M03)) {
            long n = fg3.n(tL_forumTopic.from_id);
            if (n == 0 || !fd2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            gv5Var = L;
            gv5Var.b(R.drawable.msg_clear, sc6.M0(2131752046, null), new h39((Object) this, (Object) gv5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (fd2.p0(chat) && fd2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = ce7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = ce7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && fd2.w(2, M04)) {
                gv5Var.b(R.drawable.msg_remove, sc6.M0(2131753711, null), null, false);
                a8 B = gv5Var.B();
                B.setVisibility(8);
                ce7 s12 = ce7.s1(i6);
                kt5 kt5Var = new kt5(this, B, gv5Var, j2, X12, M04, (byte) 3);
                gv5Var = gv5Var;
                s12.K0(M04, X12, kt5Var);
            }
            c4cVar2 = this;
        } else {
            if (fd2.y(15, M03) || cec.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751409;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751410;
                }
                ce7Var = s1;
                c4cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, sc6.M0(i2, null), new uua((Object) this, (Object) L, (Object) ce7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, sc6.M0(2131750662, null), new l3c(c4cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                ce7Var = s1;
                c4cVar = this;
            }
            if (fd2.y(i3, M03) || cec.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, sc6.M0(2131751173, null), new Runnable(c4cVar) { // from class: m3c
                    public final /* synthetic */ c4c b;

                    {
                        this.b = c4cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        c4c c4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        gv5 gv5Var2 = L;
                        switch (b4) {
                            case 0:
                                gv5Var2.v();
                                c4cVar3.s.presentFragment(n0c.d0(-c4cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                gv5Var2.v();
                                ce7.s1(c4cVar3.e).h4.z(tL_forumTopic3.id, -c4cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                gv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                c4c c4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c4cVar4.getContext());
                                String J0 = sc6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = c4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = sc6.a0(null, null, 2131751455, ce7.s1(c4cVar4.e).h4.f(-c4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = sc6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new qo1(c4cVar4, arrayList, j4, hashSet, jcVar));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 4));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = cv1Var.getCurrentAccount();
            kqb resourceProvider = cv1Var.getResourceProvider();
            long j5 = c4cVar.f;
            pc2 pc2Var = new pc2(L, currentAccount, j5, j4, cv1Var, resourceProvider);
            gv5 M = L.M();
            M.b(R.drawable.msg_arrow_back, sc6.M0(2131753741, null), new xn1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, sc6.M0(2131744995, null), new ob7(L, currentAccount, j5, j4, M, cv1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, sc6.M0(2131748054, null), new kq6((Object) L, (Object) resourceProvider, currentAccount, (Object) pc2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, sc6.M0(2131747636, null), new ew4((Object) L, j5, j4, (Object) cv1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new qc2(L, currentAccount, j5, j4, cv1Var, resourceProvider), false);
            new rc2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = c4cVar.f;
            ce7 ce7Var2 = ce7Var;
            if (ce7Var2.p2(j7, j6, null)) {
                M0 = sc6.M0(2131743496, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = sc6.M0(2131748060, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            c4cVar2 = this;
            gv5Var = L;
            gv5Var.b(i7, M0, new hza(c4cVar2, ce7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (!fd2.i(i6, chat2, tL_forumTopic) || cec.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = sc6.M0(2131745803, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = sc6.M0(2131751996, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                gv5Var.b(i5, M02, new Runnable(c4cVar2) { // from class: m3c
                    public final /* synthetic */ c4c b;

                    {
                        this.b = c4cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        c4c c4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        gv5 gv5Var2 = gv5Var;
                        switch (b4) {
                            case 0:
                                gv5Var2.v();
                                c4cVar3.s.presentFragment(n0c.d0(-c4cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                gv5Var2.v();
                                ce7.s1(c4cVar3.e).h4.z(tL_forumTopic3.id, -c4cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                gv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                c4c c4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c4cVar4.getContext());
                                String J0 = sc6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = c4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = sc6.a0(null, null, 2131751455, ce7.s1(c4cVar4.e).h4.f(-c4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = sc6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new qo1(c4cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 4));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (fd2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                gv5Var.b(R.drawable.msg_delete, sc6.J0(b, "DeleteTopics"), new Runnable(c4cVar2) { // from class: m3c
                    public final /* synthetic */ c4c b;

                    {
                        this.b = c4cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        c4c c4cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        gv5 gv5Var2 = gv5Var;
                        switch (b42) {
                            case 0:
                                gv5Var2.v();
                                c4cVar3.s.presentFragment(n0c.d0(-c4cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                gv5Var2.v();
                                ce7.s1(c4cVar3.e).h4.z(tL_forumTopic3.id, -c4cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                gv5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                jc jcVar = new jc((byte) 10);
                                c4c c4cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(c4cVar4.getContext());
                                String J0 = sc6.J0(hashSet.size(), "DeleteTopics");
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = c4cVar4.f0;
                                if (hashSet.size() == 1) {
                                    hdVar.U = sc6.a0(null, null, 2131751455, ce7.s1(c4cVar4.e).h4.f(-c4cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    hdVar.U = sc6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new qo1(c4cVar4, arrayList, j42, hashSet, jcVar));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), new wtb((byte) 4));
                                hdVar.show();
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof x3c;
        kqb kqbVar = c4cVar2.h;
        if (z3) {
            t3c t3cVar = new t3c();
            Paint paint = new Paint(1);
            t3cVar.a = paint;
            t3cVar.b = new RectF();
            paint.setColor(pqb.v0(pqb.G8, kqbVar));
            gv5Var.Z(t3cVar);
            gv5Var.d0(gl.M(16.0f), 0.0f);
        } else if (z) {
            gv5Var.Z(pqb.b0(gl.M(16.0f), pqb.v0(pqb.d6, kqbVar)));
            gv5Var.Y(5);
        } else {
            int M2 = gl.M(5.0f);
            int M3 = gl.M(5.0f);
            int v0 = pqb.v0(pqb.d6, kqbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            gv5Var.Z(shapeDrawable);
        }
        gv5Var.c0();
        return true;
    }

    public final void m() {
        bp1 bp1Var = this.S;
        if (bp1Var != null) {
            bp1Var.run();
        }
        f();
        float h = h(y3c.b);
        float V1 = gl.V1(h, -gl.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(V1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = pqb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        kqb kqbVar = this.h;
        nrb.s(imageView, i, kqbVar, mode);
        nrb.s(this.G, i, kqbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        q3c q3cVar = this.y;
        boolean canScrollHorizontally = q3cVar.canScrollHorizontally(-1);
        q3cVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            q3cVar.y0(0);
        }
        s3c s3cVar = this.K;
        boolean canScrollVertically = s3cVar.canScrollVertically(-1);
        s3cVar.g3.O(true);
        if (!canScrollVertically) {
            s3cVar.y0(0);
        }
        gl.d3(new l3c(this, b));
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
        q3c q3cVar = this.y;
        q3cVar.g3.O(true);
        q3cVar.invalidate();
        this.K.g3.O(true);
        b4c b4cVar = this.E;
        if (b4cVar != null) {
            b4cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(zec zecVar) {
        this.j0 = zecVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(zec zecVar) {
        this.h0 = zecVar;
    }

    public void setSideMenuBackgroundDrawable(jl0 jl0Var) {
        this.O = jl0Var;
        jl0Var.s(gl.M(16.0f));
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

    public void setTopMenuBackgroundDrawable(jl0 jl0Var) {
        this.P = jl0Var;
        jl0Var.s(gl.M(18.0f));
        this.P.r(gl.M(7.0f));
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        m();
    }

    @Override // hqb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            ce7.s1(this.e).Y3.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }
}
