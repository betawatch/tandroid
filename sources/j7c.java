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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j7c extends FrameLayout implements as7, ta4, ptb {
    public final i7c E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final z6c K;
    public long L;
    public long M;
    public final dn0 N;
    public hm0 O;
    public hm0 P;
    public float Q;
    public float R;
    public bq1 S;
    public boolean T;
    public boolean U;
    public float V;
    public boolean W;
    public final dn0 a;
    public boolean a0;
    public final dn0 b;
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
    public final stb h;
    public jic h0;
    public Runnable i0;
    public jic j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final cw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final x6c y;

    /* JADX WARN: Type inference failed for: r3v10, types: [w6c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [w6c] */
    public j7c(Activity activity, cw1 cw1Var, int i, long j, boolean z, stb stbVar) {
        super(activity);
        ViewGroup viewGroup;
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, true);
        this.b = new dn0(1, this, k63Var, 380L, false);
        this.N = new dn0(0, new r6c(this), k63Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = cw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = stbVar;
        long j2 = -j;
        this.n = oe2.p0(ah7.s1(i).M0(Long.valueOf(j2)));
        boolean x = mhc.x(ah7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !x07.v("topics_end_reached_", j2, ygc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, sye.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, sye.d(64, -1.0f, es7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        x6c x6cVar = new x6c(this, activity, i, new jic(this) { // from class: w6c
            public final /* synthetic */ j7c b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                q4c q4cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                j7c j7cVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z6 = j7cVar.r;
                        int i3 = j7cVar.e;
                        ah7 s1 = ah7.s1(i3);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ah7.s1(i3).X1(Long.valueOf(j8));
                        q4c q4cVar2 = ah7.s1(i3).j4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z7 = j7cVar.n;
                        int i4 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            lfcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((cec) a10.g(1, arrayList)).z |= 8;
                                        }
                                        lfcVar.L();
                                        z3 = false;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = vh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z7) {
                                        q4cVar = q4cVar2;
                                        j4 = vh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        q4c q4cVar3 = q4cVar2;
                        if (z3) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && oe2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = ah7.s1(j7cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = en4.g(((cec) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z9 = j7cVar.n;
                        int i9 = j7cVar.e;
                        ah7 s12 = ah7.s1(i9);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ah7.s1(i9).X1(Long.valueOf(j13));
                        q4c q4cVar5 = ah7.s1(i9).j4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z10 = j7cVar.r;
                        if (!z10) {
                            int i10 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            lfcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        lfcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = vh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = vh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i13 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && oe2.w(15, M02)) || mhc.x(user2)) {
                                int i14 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        }, new r6c(this), new r6c(this), stbVar);
        this.y = x6cVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        x6cVar.L1(new jic(this) { // from class: w6c
            public final /* synthetic */ j7c b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                q4c q4cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                j7c j7cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z6 = j7cVar.r;
                        int i3 = j7cVar.e;
                        ah7 s1 = ah7.s1(i3);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ah7.s1(i3).X1(Long.valueOf(j8));
                        q4c q4cVar2 = ah7.s1(i3).j4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z7 = j7cVar.n;
                        int i4 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            lfcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((cec) a10.g(1, arrayList)).z |= 8;
                                        }
                                        lfcVar.L();
                                        z3 = false;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = vh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z7) {
                                        q4cVar = q4cVar2;
                                        j4 = vh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        q4c q4cVar3 = q4cVar2;
                        if (z3) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && oe2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = ah7.s1(j7cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = en4.g(((cec) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z9 = j7cVar.n;
                        int i9 = j7cVar.e;
                        ah7 s12 = ah7.s1(i9);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ah7.s1(i9).X1(Long.valueOf(j13));
                        q4c q4cVar5 = ah7.s1(i9).j4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z10 = j7cVar.r;
                        if (!z10) {
                            int i10 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            lfcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        lfcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = vh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = vh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i13 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && oe2.w(15, M02)) || mhc.x(user2)) {
                                int i14 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        x6cVar.setWillNotDraw(false);
        x6cVar.g3.r = false;
        x6cVar.getContext();
        fh2 fh2Var = new fh2((ViewGroup) x6cVar, (byte) 8);
        x6cVar.f3 = fh2Var;
        x6cVar.setLayoutManager(fh2Var);
        frameLayout.addView(x6cVar, sye.d(-1, -1.0f, es7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        x6cVar.j(new y6c(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            i7c i7cVar = new i7c(i, stbVar, activity);
            this.E = i7cVar;
            i7cVar.c(true, false, this.f0 == 0);
            i7cVar.setOnClickListener(new View.OnClickListener(this) { // from class: u6c
                public final /* synthetic */ j7c b;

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
                    j7c j7cVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = j7cVar.U;
                            if (!z4 && j7cVar.T && j7cVar.d0 == null && !j7cVar.W) {
                                if (!j7cVar.d) {
                                    j7cVar.d = true;
                                    j7cVar.o(true);
                                    break;
                                }
                            } else if ((r2 = j7cVar.d0) != null) {
                                j7cVar.a(z3);
                                break;
                            } else {
                                j7cVar.a(z3);
                            }
                            break;
                        case 1:
                            z6c z6cVar = j7cVar.K;
                            z6cVar.G1(false);
                            x6c x6cVar2 = j7cVar.y;
                            x6cVar2.G1(false);
                            j7cVar.N.a(false, true);
                            pl.X3(z6cVar);
                            pl.X3(x6cVar2);
                            break;
                        default:
                            j7cVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(i7cVar, sye.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        z6c z6cVar = new z6c(activity, i, new jic(this) { // from class: w6c
            public final /* synthetic */ j7c b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                q4c q4cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                j7c j7cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z6 = j7cVar.r;
                        int i3 = j7cVar.e;
                        ah7 s1 = ah7.s1(i3);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ah7.s1(i3).X1(Long.valueOf(j8));
                        q4c q4cVar2 = ah7.s1(i3).j4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z7 = j7cVar.n;
                        int i4 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            lfcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((cec) a10.g(1, arrayList)).z |= 8;
                                        }
                                        lfcVar.L();
                                        z3 = false;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = vh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z7) {
                                        q4cVar = q4cVar2;
                                        j4 = vh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        q4c q4cVar3 = q4cVar2;
                        if (z3) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && oe2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = ah7.s1(j7cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = en4.g(((cec) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z9 = j7cVar.n;
                        int i9 = j7cVar.e;
                        ah7 s12 = ah7.s1(i9);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ah7.s1(i9).X1(Long.valueOf(j13));
                        q4c q4cVar5 = ah7.s1(i9).j4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z10 = j7cVar.r;
                        if (!z10) {
                            int i10 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            lfcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        lfcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = vh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = vh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i13 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && oe2.w(15, M02)) || mhc.x(user2)) {
                                int i14 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        }, new r6c(this), new r6c(this), stbVar);
        this.K = z6cVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        z6cVar.L1(new jic(this) { // from class: w6c
            public final /* synthetic */ j7c b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                q4c q4cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                j7c j7cVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        lfc lfcVar = (lfc) obj2;
                        boolean z6 = j7cVar.r;
                        int i3 = j7cVar.e;
                        ah7 s1 = ah7.s1(i3);
                        long j8 = j7cVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ah7.s1(i3).X1(Long.valueOf(j8));
                        q4c q4cVar2 = ah7.s1(i3).j4;
                        ArrayList l = q4cVar2.l(j9);
                        boolean z7 = j7cVar.n;
                        int i4 = d7c.b;
                        cec L = cec.L(d7c.class);
                        L.d = 0;
                        L.C = 0L;
                        L.H = null;
                        L.r = z7;
                        L.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            lfcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((cec) a10.g(1, arrayList)).z |= 8;
                                        }
                                        lfcVar.L();
                                        z3 = false;
                                    }
                                    cec L2 = cec.L(d7c.class);
                                    L2.y = j8;
                                    L2.d = tL_forumTopic.id;
                                    L2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        L2.C = vh3.n(tL_forumTopic.from_id);
                                        L2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = j7cVar.f0;
                                    if (z7) {
                                        q4cVar = q4cVar2;
                                        j4 = vh3.n(tL_forumTopic.from_id);
                                    } else {
                                        q4cVar = q4cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    L2.M(j10 == j4);
                                    arrayList.add(L2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    q4cVar2 = q4cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        q4c q4cVar3 = q4cVar2;
                        if (z3) {
                            lfcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !q4cVar3.e(j9) && j7cVar.w) {
                            cec L3 = cec.L(d7c.class);
                            L3.d = -2;
                            L3.s = true;
                            arrayList.add(L3);
                            cec L4 = cec.L(d7c.class);
                            L4.d = -3;
                            L4.s = true;
                            arrayList.add(L4);
                            cec L5 = cec.L(d7c.class);
                            L5.d = -4;
                            L5.s = true;
                            arrayList.add(L5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && oe2.w(15, M0)) || mhc.x(X1)) {
                                cec L6 = cec.L(d7c.class);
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
                        long j11 = j7cVar.f;
                        q4c q4cVar4 = ah7.s1(j7cVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = en4.g(((cec) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        q4cVar4.w(arrayList3, j12);
                        q4cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        lfc lfcVar2 = (lfc) obj2;
                        boolean z9 = j7cVar.n;
                        int i9 = j7cVar.e;
                        ah7 s12 = ah7.s1(i9);
                        long j13 = j7cVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ah7.s1(i9).X1(Long.valueOf(j13));
                        q4c q4cVar5 = ah7.s1(i9).j4;
                        ArrayList l2 = q4cVar5.l(j14);
                        boolean z10 = j7cVar.r;
                        if (!z10) {
                            int i10 = h7c.b;
                            cec L7 = cec.L(h7c.class);
                            L7.d = 0;
                            L7.C = 0L;
                            L7.H = null;
                            L7.r = z9;
                            L7.z = z10 ? 1 : 0;
                            L7.M(j7cVar.f0 == 0);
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
                                if (j7cVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            lfcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        lfcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = h7c.b;
                                    cec L8 = cec.L(h7c.class);
                                    L8.y = j13;
                                    L8.d = tL_forumTopic2.id;
                                    L8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        L8.C = vh3.n(tL_forumTopic2.from_id);
                                        L8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = j7cVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = vh3.n(tL_forumTopic2.from_id);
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
                            lfcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !q4cVar5.e(j14) && j7cVar.w) {
                            int i13 = h7c.b;
                            cec L9 = cec.L(h7c.class);
                            L9.d = -2;
                            L9.s = true;
                            L9.e = false;
                            arrayList4.add(L9);
                            cec L10 = cec.L(h7c.class);
                            L10.d = -3;
                            L10.s = true;
                            L10.e = false;
                            arrayList4.add(L10);
                            cec L11 = cec.L(h7c.class);
                            L11.d = -4;
                            L11.s = true;
                            L11.e = false;
                            arrayList4.add(L11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && oe2.w(15, M02)) || mhc.x(user2)) {
                                int i14 = h7c.b;
                                cec L12 = cec.L(h7c.class);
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
        z6cVar.g3.r = false;
        z6cVar.setClipToPadding(false);
        z6cVar.setClipChildren(false);
        viewGroup2.addView(z6cVar, sye.d(-1, -1.0f, es7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        z6cVar.j(new y6c(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: u6c
            public final /* synthetic */ j7c b;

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
                j7c j7cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j7cVar.U;
                        if (!z4 && j7cVar.T && j7cVar.d0 == null && !j7cVar.W) {
                            if (!j7cVar.d) {
                                j7cVar.d = true;
                                j7cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j7cVar.d0) != null) {
                            j7cVar.a(z3);
                            break;
                        } else {
                            j7cVar.a(z3);
                        }
                        break;
                    case 1:
                        z6c z6cVar2 = j7cVar.K;
                        z6cVar2.G1(false);
                        x6c x6cVar2 = j7cVar.y;
                        x6cVar2.G1(false);
                        j7cVar.N.a(false, true);
                        pl.X3(z6cVar2);
                        pl.X3(x6cVar2);
                        break;
                    default:
                        j7cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: u6c
            public final /* synthetic */ j7c b;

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
                j7c j7cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j7cVar.U;
                        if (!z4 && j7cVar.T && j7cVar.d0 == null && !j7cVar.W) {
                            if (!j7cVar.d) {
                                j7cVar.d = true;
                                j7cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j7cVar.d0) != null) {
                            j7cVar.a(z3);
                            break;
                        } else {
                            j7cVar.a(z3);
                        }
                        break;
                    case 1:
                        z6c z6cVar2 = j7cVar.K;
                        z6cVar2.G1(false);
                        x6c x6cVar2 = j7cVar.y;
                        x6cVar2.G1(false);
                        j7cVar.N.a(false, true);
                        pl.X3(z6cVar2);
                        pl.X3(x6cVar2);
                        break;
                    default:
                        j7cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, sye.e(44, 36, 51));
        viewGroup2.addView(g2, sye.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: u6c
            public final /* synthetic */ j7c b;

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
                j7c j7cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j7cVar.U;
                        if (!z4 && j7cVar.T && j7cVar.d0 == null && !j7cVar.W) {
                            if (!j7cVar.d) {
                                j7cVar.d = true;
                                j7cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j7cVar.d0) != null) {
                            j7cVar.a(z3);
                            break;
                        } else {
                            j7cVar.a(z3);
                        }
                        break;
                    case 1:
                        z6c z6cVar2 = j7cVar.K;
                        z6cVar2.G1(false);
                        x6c x6cVar2 = j7cVar.y;
                        x6cVar2.G1(false);
                        j7cVar.N.a(false, true);
                        pl.X3(z6cVar2);
                        pl.X3(x6cVar2);
                        break;
                    default:
                        j7cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: u6c
            public final /* synthetic */ j7c b;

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
                j7c j7cVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = j7cVar.U;
                        if (!z4 && j7cVar.T && j7cVar.d0 == null && !j7cVar.W) {
                            if (!j7cVar.d) {
                                j7cVar.d = true;
                                j7cVar.o(true);
                                break;
                            }
                        } else if ((r2 = j7cVar.d0) != null) {
                            j7cVar.a(z3);
                            break;
                        } else {
                            j7cVar.a(z3);
                        }
                        break;
                    case 1:
                        z6c z6cVar2 = j7cVar.K;
                        z6cVar2.G1(false);
                        x6c x6cVar2 = j7cVar.y;
                        x6cVar2.G1(false);
                        j7cVar.N.a(false, true);
                        pl.X3(z6cVar2);
                        pl.X3(x6cVar2);
                        break;
                    default:
                        j7cVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, sye.e(44, 36, 51));
        viewGroup2.addView(g4, sye.e(64, 48, 51));
        ah7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = ah7.s1(i).a4;
        if (z && x07.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && x07.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        d5f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = es7.t5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = ah7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            es7.f(i2).n(this, i);
            es7.f(i2).n(this, 2);
            return;
        }
        es7.f(i2).b(this, i);
        es7.f(i2).b(this, 2);
        q4c q4cVar = ah7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = q4cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        q4cVar.y(j3, true);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        m();
    }

    @Override // ta4
    public final void G(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            ah7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        ofFloat.addUpdateListener(new t2c(this, (byte) 5));
        this.e0.addListener(new t6a((byte) 9, this, z));
        this.e0.setInterpolator(qc2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
    }

    public final void b() {
        int i = wtb.z6;
        stb stbVar = this.h;
        int v0 = wtb.v0(i, stbVar);
        int v02 = wtb.v0(wtb.Fi, stbVar);
        int f = mo2.f(1.0f - this.V, v0, v02);
        int f2 = mo2.f(this.V, v0, v02);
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
        ArrayList l = ah7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.t5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ah7.u5;
            if ((intValue & 512) > 0) {
                ah7.s1(this.e).j4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.J;
        if (frameLayout.getVisibility() == 0) {
            this.O.setBounds((int) frameLayout.getTranslationX(), (int) this.R, (int) (frameLayout.getTranslationX() + pl.M(78.0f)), (int) (getMeasuredHeight() - this.Q));
            this.O.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.P.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.P.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + pl.M(50.0f)));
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
        dn0 dn0Var = this.N;
        float f = dn0Var.e;
        ImageView imageView = this.F;
        imageView.setAlpha(f);
        imageView.setScaleX(pl.T1(0.4f, 1.0f, f));
        imageView.setScaleY(pl.T1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.G;
        imageView2.setAlpha(f);
        imageView2.setScaleX(pl.T1(0.4f, 1.0f, f));
        imageView2.setScaleY(pl.T1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - dn0Var.e;
        ImageView imageView3 = this.H;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(pl.T1(0.4f, 1.0f, f2));
        imageView3.setScaleY(pl.T1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.I;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(pl.T1(0.4f, 1.0f, f2));
        imageView4.setScaleY(pl.T1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float T1 = pl.T1(1.0f, 0.0f, this.V);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(T1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.V) * this.a.e) > 0.0f ? 0 : 8);
        if (this.T) {
            frameLayout.setTranslationY(((getMeasuredHeight() - pl.M(50.0f)) - this.Q) + pl.W1(h(f7c.c), pl.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + pl.W1(h(f7c.a), -pl.M(43.0f), 0));
        }
    }

    public f7c getCurrentTabsPosition() {
        return this.U ? f7c.b : this.T ? f7c.c : f7c.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(f7c f7cVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (f7cVar == f7c.b) {
            return this.V * f;
        }
        if ((f7cVar != f7c.a || this.T) && !(f7cVar == f7c.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                x6c x6cVar = this.y;
                if (i >= x6cVar.getChildCount()) {
                    break;
                }
                cec G = x6cVar.g3.G(RecyclerView.S(x6cVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                z6c z6cVar = this.K;
                if (i2 >= z6cVar.getChildCount()) {
                    break;
                }
                cec G2 = z6cVar.g3.G(RecyclerView.S(z6cVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        q4c q4cVar = ah7.s1(this.e).j4;
        long j = this.f;
        if (q4cVar.e(-j)) {
            return;
        }
        q4cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            jic jicVar = this.j0;
            if (jicVar != null) {
                jicVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        jic jicVar2 = this.h0;
        if (jicVar2 != null) {
            jicVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        ah7 ah7Var;
        final j7c j7cVar;
        final TLRPC.TL_forumTopic tL_forumTopic2;
        int i3;
        String M0;
        int i4;
        final j7c j7cVar2;
        final dy5 dy5Var;
        boolean z2;
        final byte b;
        String M02;
        int i5;
        int i6 = this.e;
        ah7 s1 = ah7.s1(i6);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        cw1 cw1Var = this.s;
        final dy5 L = dy5.L(cw1Var, view);
        byte b2 = 1;
        final byte b3 = 0;
        if (oe2.p0(M03)) {
            long n = vh3.n(tL_forumTopic.from_id);
            if (n == 0 || !oe2.A(i6, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat = M03;
            dy5Var = L;
            dy5Var.b(R.drawable.msg_clear, qf6.M0(2131752046, null), new j69((Object) this, (Object) dy5Var, n, (Object) chat, (byte) 16), false);
            long j2 = chat.id;
            if (oe2.p0(chat) && oe2.A(i6, chat, 24)) {
                long j3 = chat.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = ah7.s1(i6).M0(Long.valueOf(j2));
            TLRPC.User X12 = ah7.s1(i6).X1(Long.valueOf(n));
            if (X12 != null && oe2.w(2, M04)) {
                dy5Var.b(R.drawable.msg_remove, qf6.M0(2131753711, null), null, false);
                a8 B = dy5Var.B();
                B.setVisibility(8);
                ah7 s12 = ah7.s1(i6);
                hw5 hw5Var = new hw5(this, B, dy5Var, j2, X12, M04, (byte) 3);
                dy5Var = dy5Var;
                s12.K0(M04, X12, hw5Var);
            }
            j7cVar2 = this;
        } else {
            if (oe2.y(15, M03) || mhc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751409;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751410;
                }
                ah7Var = s1;
                j7cVar = this;
                tL_forumTopic2 = tL_forumTopic;
                L.b(i, qf6.M0(i2, null), new aya((Object) this, (Object) L, (Object) ah7Var, (Object) tL_forumTopic, (byte) 15), false);
                if (tL_forumTopic2.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, qf6.M0(2131750662, null), new s6c(j7cVar, b2), false);
                }
                i3 = 15;
            } else {
                i3 = 15;
                tL_forumTopic2 = tL_forumTopic;
                ah7Var = s1;
                j7cVar = this;
            }
            if (oe2.y(i3, M03) || mhc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, qf6.M0(2131751173, null), new Runnable(j7cVar) { // from class: t6c
                    public final /* synthetic */ j7c b;

                    {
                        this.b = j7cVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic2;
                        dy5 dy5Var2 = L;
                        switch (b4) {
                            case 0:
                                dy5Var2.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                dy5Var2.v();
                                ah7.s1(j7cVar3.e).j4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                dy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = qf6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = qf6.a0(null, null, 2131751455, ah7.s1(j7cVar4.e).j4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = qf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(qf6.M0(2131751555, null), new rp1(j7cVar4, arrayList, j4, hashSet, scVar));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new knb((byte) 14));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = cw1Var.getCurrentAccount();
            stb resourceProvider = cw1Var.getResourceProvider();
            long j5 = j7cVar.f;
            xd2 xd2Var = new xd2(L, currentAccount, j5, j4, cw1Var, resourceProvider);
            dy5 M = L.M();
            M.b(R.drawable.msg_arrow_back, qf6.M0(2131753741, null), new jo1(L, (byte) 0), false);
            M.b(R.drawable.msg_tone_on, qf6.M0(2131744988, null), new ge7(L, currentAccount, j5, j4, M, cw1Var, resourceProvider), false);
            a8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, qf6.M0(2131748051, null), new ft6((Object) L, (Object) resourceProvider, currentAccount, (Object) xd2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, qf6.M0(2131747631, null), new ry4((Object) L, j5, j4, (Object) cw1Var, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new yd2(L, currentAccount, j5, j4, cw1Var, resourceProvider), false);
            new zd2(currentAccount, j5, j4, M.B(), B2).run();
            long j6 = tL_forumTopic2.id;
            long j7 = j7cVar.f;
            ah7 ah7Var2 = ah7Var;
            if (ah7Var2.p2(j7, j6, null)) {
                M0 = qf6.M0(2131743488, null);
                i4 = R.drawable.msg_unmute;
            } else {
                M0 = qf6.M0(2131748057, null);
                i4 = R.drawable.msg_mute;
            }
            int i7 = i4;
            TLRPC.Chat chat2 = M03;
            j7cVar2 = this;
            dy5Var = L;
            dy5Var.b(i7, M0, new m2b(j7cVar2, ah7Var2, tL_forumTopic, L, M, (byte) 7), false);
            if (!oe2.i(i6, chat2, tL_forumTopic) || mhc.w(X1)) {
                z2 = false;
                b = 1;
            } else {
                if (tL_forumTopic.closed) {
                    M02 = qf6.M0(2131745796, null);
                    i5 = R.drawable.msg_topic_restart;
                } else {
                    M02 = qf6.M0(2131751996, null);
                    i5 = R.drawable.msg_topic_close;
                }
                b = 1;
                z2 = false;
                dy5Var.b(i5, M02, new Runnable(j7cVar2) { // from class: t6c
                    public final /* synthetic */ j7c b;

                    {
                        this.b = j7cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        dy5 dy5Var2 = dy5Var;
                        switch (b4) {
                            case 0:
                                dy5Var2.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                dy5Var2.v();
                                ah7.s1(j7cVar3.e).j4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                dy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = qf6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = qf6.a0(null, null, 2131751455, ah7.s1(j7cVar4.e).j4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = qf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(qf6.M0(2131751555, null), new rp1(j7cVar4, arrayList, j42, hashSet, scVar));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new knb((byte) 14));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (oe2.e(i6, chat2, tL_forumTopic)) {
                final byte b4 = 2;
                dy5Var.b(R.drawable.msg_delete, qf6.J0(b, "DeleteTopics"), new Runnable(j7cVar2) { // from class: t6c
                    public final /* synthetic */ j7c b;

                    {
                        this.b = j7cVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        j7c j7cVar3 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        dy5 dy5Var2 = dy5Var;
                        switch (b42) {
                            case 0:
                                dy5Var2.v();
                                j7cVar3.s.presentFragment(w3c.f0(-j7cVar3.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                dy5Var2.v();
                                ah7.s1(j7cVar3.e).j4.z(tL_forumTopic3.id, -j7cVar3.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                dy5Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                sc scVar = new sc((byte) 10);
                                j7c j7cVar4 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j7cVar4.getContext());
                                String J0 = qf6.J0(hashSet.size(), "DeleteTopics");
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = j7cVar4.f0;
                                if (hashSet.size() == 1) {
                                    qdVar.U = qf6.a0(null, null, 2131751455, ah7.s1(j7cVar4.e).j4.f(-j7cVar4.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    qdVar.U = qf6.M0(2131751454, null);
                                }
                                alertDialog$Builder.j(qf6.M0(2131751555, null), new rp1(j7cVar4, arrayList, j42, hashSet, scVar));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), new knb((byte) 14));
                                qdVar.show();
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, z2);
            }
        }
        boolean z3 = view instanceof e7c;
        stb stbVar = j7cVar2.h;
        if (z3) {
            a7c a7cVar = new a7c();
            Paint paint = new Paint(1);
            a7cVar.a = paint;
            a7cVar.b = new RectF();
            paint.setColor(wtb.v0(wtb.G8, stbVar));
            dy5Var.Z(a7cVar);
            dy5Var.d0(pl.M(16.0f), 0.0f);
        } else if (z) {
            dy5Var.Z(wtb.b0(pl.M(16.0f), wtb.v0(wtb.d6, stbVar)));
            dy5Var.Y(5);
        } else {
            int M2 = pl.M(5.0f);
            int M3 = pl.M(5.0f);
            int v0 = wtb.v0(wtb.d6, stbVar);
            float f = M2;
            float f2 = M3;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, f, f, f2, f2, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(v0);
            dy5Var.Z(shapeDrawable);
        }
        dy5Var.c0();
        return true;
    }

    public final void m() {
        bq1 bq1Var = this.S;
        if (bq1Var != null) {
            bq1Var.run();
        }
        f();
        float h = h(f7c.b);
        float W1 = pl.W1(h, -pl.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(W1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = wtb.Fi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        stb stbVar = this.h;
        uub.s(imageView, i, stbVar, mode);
        uub.s(this.G, i, stbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        x6c x6cVar = this.y;
        boolean canScrollHorizontally = x6cVar.canScrollHorizontally(-1);
        x6cVar.g3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            x6cVar.z0(0);
        }
        z6c z6cVar = this.K;
        boolean canScrollVertically = z6cVar.canScrollVertically(-1);
        z6cVar.g3.O(true);
        if (!canScrollVertically) {
            z6cVar.z0(0);
        }
        pl.e3(new s6c(this, b));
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
        x6c x6cVar = this.y;
        x6cVar.g3.O(true);
        x6cVar.invalidate();
        this.K.g3.O(true);
        i7c i7cVar = this.E;
        if (i7cVar != null) {
            i7cVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(jic jicVar) {
        this.j0 = jicVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(jic jicVar) {
        this.h0 = jicVar;
    }

    public void setSideMenuBackgroundDrawable(hm0 hm0Var) {
        this.O = hm0Var;
        hm0Var.s(pl.M(16.0f));
        this.O.r(pl.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(hm0 hm0Var) {
        this.P = hm0Var;
        hm0Var.s(pl.M(18.0f));
        this.P.r(pl.M(7.0f));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
