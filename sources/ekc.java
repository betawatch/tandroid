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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ekc extends FrameLayout implements r18, df4, c6c {
    public final dkc H;
    public final ImageView I;
    public final ImageView J;
    public final ImageView K;
    public final ImageView L;
    public final FrameLayout M;
    public final ujc N;
    public long O;
    public long P;
    public final fo0 Q;
    public hn0 R;
    public hn0 S;
    public float T;
    public float U;
    public er1 V;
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
    public final f6c h;
    public ValueAnimator h0;
    public long i0;
    public boolean j0;
    public rvc k0;
    public Runnable l0;
    public rvc m0;
    public final boolean n;
    public boolean n0;
    public final HashSet o0;
    public final boolean r;
    public final zw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final sjc y;

    /* JADX WARN: Type inference failed for: r3v10, types: [rjc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [rjc] */
    public ekc(Activity activity, zw1 zw1Var, int i, long j, boolean z, f6c f6cVar) {
        super(activity);
        ViewGroup viewGroup;
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, true);
        this.b = new fo0(1, this, i83Var, 380L, false);
        this.Q = new fo0(0, new ljc(this), i83Var, 320L, false);
        this.b0 = 0.0f;
        this.o0 = new HashSet();
        this.s = zw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = f6cVar;
        long j2 = -j;
        this.n = dg2.p0(ep7.s1(i).M0(Long.valueOf(j2)));
        boolean x = muc.x(ep7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !ny6.w("topics_end_reached_", j2, ztc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, zdf.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.M = frameLayout2;
        addView(frameLayout2, zdf.d(64, -1.0f, v18.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        sjc sjcVar = new sjc(this, activity, i, new rvc(this) { // from class: rjc
            public final /* synthetic */ ekc b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                khc khcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                ekc ekcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z6 = ekcVar.r;
                        int i3 = ekcVar.e;
                        ep7 s1 = ep7.s1(i3);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i3).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z7 = ekcVar.n;
                        int i4 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kscVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zqc) y40.g(1, arrayList)).z |= 8;
                                        }
                                        kscVar.L();
                                        z3 = false;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z7) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        khc khcVar3 = khcVar2;
                        if (z3) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ny6.e(((zqc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z9 = ekcVar.n;
                        int i9 = ekcVar.e;
                        ep7 s12 = ep7.s1(i9);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i9).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i9).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z10 = ekcVar.r;
                        if (!z10) {
                            int i10 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kscVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kscVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i13 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i14 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        }, new ljc(this), new ljc(this), f6cVar);
        this.y = sjcVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        sjcVar.L1(new rvc(this) { // from class: rjc
            public final /* synthetic */ ekc b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                khc khcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                ekc ekcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z6 = ekcVar.r;
                        int i3 = ekcVar.e;
                        ep7 s1 = ep7.s1(i3);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i3).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z7 = ekcVar.n;
                        int i4 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kscVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zqc) y40.g(1, arrayList)).z |= 8;
                                        }
                                        kscVar.L();
                                        z3 = false;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z7) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        khc khcVar3 = khcVar2;
                        if (z3) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ny6.e(((zqc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z9 = ekcVar.n;
                        int i9 = ekcVar.e;
                        ep7 s12 = ep7.s1(i9);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i9).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i9).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z10 = ekcVar.r;
                        if (!z10) {
                            int i10 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kscVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kscVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i13 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i14 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        sjcVar.setWillNotDraw(false);
        sjcVar.k3.r = false;
        sjcVar.getContext();
        zi2 zi2Var = new zi2((ViewGroup) sjcVar, (byte) 8);
        sjcVar.j3 = zi2Var;
        sjcVar.setLayoutManager(zi2Var);
        frameLayout.addView(sjcVar, zdf.d(-1, -1.0f, v18.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        sjcVar.l(new tjc(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            dkc dkcVar = new dkc(i, f6cVar, activity);
            this.H = dkcVar;
            dkcVar.c(true, false, this.i0 == 0);
            dkcVar.setOnClickListener(new View.OnClickListener(this) { // from class: pjc
                public final /* synthetic */ ekc b;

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
                    ekc ekcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = ekcVar.a0;
                            if (!z4 && ekcVar.W && ekcVar.g0 == null && !ekcVar.c0) {
                                if (!ekcVar.d) {
                                    ekcVar.d = true;
                                    ekcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = ekcVar.g0) != null) {
                                ekcVar.a(z3);
                                break;
                            } else {
                                ekcVar.a(z3);
                            }
                            break;
                        case 1:
                            ujc ujcVar = ekcVar.N;
                            ujcVar.G1(false);
                            sjc sjcVar2 = ekcVar.y;
                            sjcVar2.G1(false);
                            ekcVar.Q.a(false, true);
                            cm.Y3(ujcVar);
                            cm.Y3(sjcVar2);
                            break;
                        default:
                            ekcVar.k0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(dkcVar, zdf.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.H = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        ujc ujcVar = new ujc(activity, i, new rvc(this) { // from class: rjc
            public final /* synthetic */ ekc b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                khc khcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                ekc ekcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z6 = ekcVar.r;
                        int i3 = ekcVar.e;
                        ep7 s1 = ep7.s1(i3);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i3).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z7 = ekcVar.n;
                        int i4 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kscVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zqc) y40.g(1, arrayList)).z |= 8;
                                        }
                                        kscVar.L();
                                        z3 = false;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z7) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        khc khcVar3 = khcVar2;
                        if (z3) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ny6.e(((zqc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z9 = ekcVar.n;
                        int i9 = ekcVar.e;
                        ep7 s12 = ep7.s1(i9);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i9).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i9).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z10 = ekcVar.r;
                        if (!z10) {
                            int i10 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kscVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kscVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i13 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i14 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        }, new ljc(this), new ljc(this), f6cVar);
        this.N = ujcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        ujcVar.L1(new rvc(this) { // from class: rjc
            public final /* synthetic */ ekc b;

            {
                this.b = this;
            }

            @Override // rvc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                khc khcVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                ekc ekcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        boolean z6 = ekcVar.r;
                        int i3 = ekcVar.e;
                        ep7 s1 = ep7.s1(i3);
                        long j8 = ekcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j8));
                        khc khcVar2 = ep7.s1(i3).m4;
                        ArrayList l = khcVar2.l(j9);
                        boolean z7 = ekcVar.n;
                        int i4 = yjc.b;
                        zqc M = zqc.M(yjc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kscVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zqc) y40.g(1, arrayList)).z |= 8;
                                        }
                                        kscVar.L();
                                        z3 = false;
                                    }
                                    zqc M2 = zqc.M(yjc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = gl3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = ekcVar.i0;
                                    if (z7) {
                                        khcVar = khcVar2;
                                        j4 = gl3.n(tL_forumTopic.from_id);
                                    } else {
                                        khcVar = khcVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    khcVar2 = khcVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        khc khcVar3 = khcVar2;
                        if (z3) {
                            kscVar.L();
                        }
                        if (l != null && !l.isEmpty() && !khcVar3.e(j9) && ekcVar.w) {
                            zqc M3 = zqc.M(yjc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zqc M4 = zqc.M(yjc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zqc M5 = zqc.M(yjc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && dg2.w(15, M0)) || muc.x(X1)) {
                                zqc M6 = zqc.M(yjc.class);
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
                        long j11 = ekcVar.f;
                        khc khcVar4 = ep7.s1(ekcVar.e).m4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = ny6.e(((zqc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        khcVar4.w(arrayList3, j12);
                        khcVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        ksc kscVar2 = (ksc) obj2;
                        boolean z9 = ekcVar.n;
                        int i9 = ekcVar.e;
                        ep7 s12 = ep7.s1(i9);
                        long j13 = ekcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ep7.s1(i9).X1(Long.valueOf(j13));
                        khc khcVar5 = ep7.s1(i9).m4;
                        ArrayList l2 = khcVar5.l(j14);
                        boolean z10 = ekcVar.r;
                        if (!z10) {
                            int i10 = ckc.b;
                            zqc M7 = zqc.M(ckc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(ekcVar.i0 == 0);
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
                                if (ekcVar.o0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kscVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kscVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ckc.b;
                                    zqc M8 = zqc.M(ckc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = gl3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = ekcVar.i0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = gl3.n(tL_forumTopic2.from_id);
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
                            kscVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !khcVar5.e(j14) && ekcVar.w) {
                            int i13 = ckc.b;
                            zqc M9 = zqc.M(ckc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zqc M10 = zqc.M(ckc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zqc M11 = zqc.M(ckc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && dg2.w(15, M02)) || muc.x(user2)) {
                                int i14 = ckc.b;
                                zqc M12 = zqc.M(ckc.class);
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
        ujcVar.k3.r = false;
        ujcVar.setClipToPadding(false);
        ujcVar.setClipChildren(false);
        viewGroup2.addView(ujcVar, zdf.d(-1, -1.0f, v18.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        ujcVar.l(new tjc(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: pjc
            public final /* synthetic */ ekc b;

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
                ekc ekcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ekcVar.a0;
                        if (!z4 && ekcVar.W && ekcVar.g0 == null && !ekcVar.c0) {
                            if (!ekcVar.d) {
                                ekcVar.d = true;
                                ekcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ekcVar.g0) != null) {
                            ekcVar.a(z3);
                            break;
                        } else {
                            ekcVar.a(z3);
                        }
                        break;
                    case 1:
                        ujc ujcVar2 = ekcVar.N;
                        ujcVar2.G1(false);
                        sjc sjcVar2 = ekcVar.y;
                        sjcVar2.G1(false);
                        ekcVar.Q.a(false, true);
                        cm.Y3(ujcVar2);
                        cm.Y3(sjcVar2);
                        break;
                    default:
                        ekcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.K = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: pjc
            public final /* synthetic */ ekc b;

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
                ekc ekcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ekcVar.a0;
                        if (!z4 && ekcVar.W && ekcVar.g0 == null && !ekcVar.c0) {
                            if (!ekcVar.d) {
                                ekcVar.d = true;
                                ekcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ekcVar.g0) != null) {
                            ekcVar.a(z3);
                            break;
                        } else {
                            ekcVar.a(z3);
                        }
                        break;
                    case 1:
                        ujc ujcVar2 = ekcVar.N;
                        ujcVar2.G1(false);
                        sjc sjcVar2 = ekcVar.y;
                        sjcVar2.G1(false);
                        ekcVar.Q.a(false, true);
                        cm.Y3(ujcVar2);
                        cm.Y3(sjcVar2);
                        break;
                    default:
                        ekcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.L = g2;
        frameLayout.addView(g, zdf.e(44, 36, 51));
        viewGroup2.addView(g2, zdf.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: pjc
            public final /* synthetic */ ekc b;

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
                ekc ekcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ekcVar.a0;
                        if (!z4 && ekcVar.W && ekcVar.g0 == null && !ekcVar.c0) {
                            if (!ekcVar.d) {
                                ekcVar.d = true;
                                ekcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ekcVar.g0) != null) {
                            ekcVar.a(z3);
                            break;
                        } else {
                            ekcVar.a(z3);
                        }
                        break;
                    case 1:
                        ujc ujcVar2 = ekcVar.N;
                        ujcVar2.G1(false);
                        sjc sjcVar2 = ekcVar.y;
                        sjcVar2.G1(false);
                        ekcVar.Q.a(false, true);
                        cm.Y3(ujcVar2);
                        cm.Y3(sjcVar2);
                        break;
                    default:
                        ekcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: pjc
            public final /* synthetic */ ekc b;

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
                ekc ekcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = ekcVar.a0;
                        if (!z4 && ekcVar.W && ekcVar.g0 == null && !ekcVar.c0) {
                            if (!ekcVar.d) {
                                ekcVar.d = true;
                                ekcVar.o(true);
                                break;
                            }
                        } else if ((r2 = ekcVar.g0) != null) {
                            ekcVar.a(z3);
                            break;
                        } else {
                            ekcVar.a(z3);
                        }
                        break;
                    case 1:
                        ujc ujcVar2 = ekcVar.N;
                        ujcVar2.G1(false);
                        sjc sjcVar2 = ekcVar.y;
                        sjcVar2.G1(false);
                        ekcVar.Q.a(false, true);
                        cm.Y3(ujcVar2);
                        cm.Y3(sjcVar2);
                        break;
                    default:
                        ekcVar.k0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.J = g4;
        frameLayout.addView(g3, zdf.e(44, 36, 51));
        viewGroup2.addView(g4, zdf.e(64, 48, 51));
        ep7.s1(i).m4.n(3, j2, false);
        SharedPreferences sharedPreferences = ep7.s1(i).d4;
        if (z && ny6.w("topicssidetabs", j, sharedPreferences, false)) {
            this.b0 = 1.0f;
            this.a0 = true;
        }
        z2 = (z && ny6.w("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        nkf.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        int i = v18.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = ep7.s1(i2).m4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            v18.f(i2).n(this, i);
            v18.f(i2).n(this, 2);
            return;
        }
        v18.f(i2).b(this, i);
        v18.f(i2).b(this, 2);
        khc khcVar = ep7.s1(i2).m4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = khcVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        khcVar.y(j3, true);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        ofFloat.addUpdateListener(new grb(this, (byte) 14));
        this.h0.addListener(new tsa((byte) 8, this, z));
        this.h0.setInterpolator(fe2.V);
        this.h0.setDuration(250L);
        this.h0.start();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    public final void b() {
        int i = j6c.t6;
        f6c f6cVar = this.h;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.xi, f6cVar);
        int f = lq2.f(1.0f - this.b0, u0, u02);
        int f2 = lq2.f(this.b0, u0, u02);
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
        ArrayList l = ep7.s1(this.e).m4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.n0) ? false : true, z);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ep7.z5;
            if ((intValue & 512) > 0) {
                ep7.s1(this.e).m4.y(-j, false);
                n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        FrameLayout frameLayout = this.M;
        if (frameLayout.getVisibility() == 0) {
            this.R.setBounds((int) frameLayout.getTranslationX(), (int) this.U, (int) (frameLayout.getTranslationX() + cm.M(78.0f)), (int) (getMeasuredHeight() - this.T));
            this.R.draw(canvas);
        }
        FrameLayout frameLayout2 = this.x;
        if (frameLayout2.getVisibility() == 0) {
            this.S.setAlpha((int) (frameLayout2.getAlpha() * 255.0f));
            this.S.setBounds(0, (int) frameLayout2.getTranslationY(), getMeasuredWidth(), (int) (frameLayout2.getTranslationY() + cm.M(50.0f)));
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
        imageView.setScaleX(cm.U1(0.4f, 1.0f, f));
        imageView.setScaleY(cm.U1(0.4f, 1.0f, f));
        imageView.setVisibility(f > 0.0f ? 0 : 8);
        ImageView imageView2 = this.J;
        imageView2.setAlpha(f);
        imageView2.setScaleX(cm.U1(0.4f, 1.0f, f));
        imageView2.setScaleY(cm.U1(0.4f, 1.0f, f));
        imageView2.setVisibility(f > 0.0f ? 0 : 8);
        float f2 = 1.0f - fo0Var.e;
        ImageView imageView3 = this.K;
        imageView3.setAlpha(f2);
        imageView3.setScaleX(cm.U1(0.4f, 1.0f, f2));
        imageView3.setScaleY(cm.U1(0.4f, 1.0f, f2));
        imageView3.setVisibility(f2 > 0.0f ? 0 : 8);
        ImageView imageView4 = this.L;
        imageView4.setAlpha(f2);
        imageView4.setScaleX(cm.U1(0.4f, 1.0f, f2));
        imageView4.setScaleY(cm.U1(0.4f, 1.0f, f2));
        imageView4.setVisibility(f2 > 0.0f ? 0 : 8);
    }

    public final void f() {
        float U1 = cm.U1(1.0f, 0.0f, this.b0);
        FrameLayout frameLayout = this.x;
        frameLayout.setAlpha(U1);
        frameLayout.setVisibility((1.0f - this.b.e) * ((1.0f - this.b0) * this.a.e) > 0.0f ? 0 : 8);
        if (this.W) {
            frameLayout.setTranslationY(((getMeasuredHeight() - cm.M(50.0f)) - this.T) + cm.X1(h(akc.c), cm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.U + cm.X1(h(akc.a), -cm.M(43.0f), 0));
        }
    }

    public akc getCurrentTabsPosition() {
        return this.a0 ? akc.b : this.W ? akc.c : akc.a;
    }

    public float getSideMenuT() {
        return this.b0 * this.a.e;
    }

    public final float h(akc akcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (akcVar == akc.b) {
            return this.b0 * f;
        }
        if ((akcVar != akc.a || this.W) && !(akcVar == akc.c && this.W)) {
            return 0.0f;
        }
        return (1.0f - this.b0) * f;
    }

    public final boolean i() {
        if (this.b0 <= 0.5f) {
            int i = 0;
            while (true) {
                sjc sjcVar = this.y;
                if (i >= sjcVar.getChildCount()) {
                    break;
                }
                zqc G = sjcVar.k3.G(RecyclerView.U(sjcVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                ujc ujcVar = this.N;
                if (i2 >= ujcVar.getChildCount()) {
                    break;
                }
                zqc G2 = ujcVar.k3.G(RecyclerView.U(ujcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        khc khcVar = ep7.s1(this.e).m4;
        long j = this.f;
        if (khcVar.e(-j)) {
            return;
        }
        khcVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            rvc rvcVar = this.m0;
            if (rvcVar != null) {
                rvcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        rvc rvcVar2 = this.k0;
        if (rvcVar2 != null) {
            rvcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final boolean l(final TLRPC.TL_forumTopic tL_forumTopic, View view, boolean z) {
        int i;
        int i2;
        zw1 zw1Var;
        TLRPC.Chat chat;
        final ekc ekcVar;
        ekc ekcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final ekc ekcVar3;
        final y56 y56Var;
        String M02;
        int i4;
        int i5 = this.e;
        final ep7 s1 = ep7.s1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        zw1 zw1Var2 = this.s;
        final y56 L = y56.L(zw1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (dg2.p0(M03)) {
            long n = gl3.n(tL_forumTopic.from_id);
            if (n == 0 || !dg2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            y56Var = L;
            y56Var.b(R.drawable.msg_clear, on6.M0(2131752048, null), new zg9((Object) this, (Object) y56Var, n, (Object) chat2, (byte) 17), false);
            long j2 = chat2.id;
            if (dg2.p0(chat2) && dg2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = ep7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X12 = ep7.s1(i5).X1(Long.valueOf(n));
            if (X12 != null && dg2.w(2, M04)) {
                y56Var.b(R.drawable.msg_remove, on6.M0(2131753712, null), null, false);
                c8 B = y56Var.B();
                B.setVisibility(8);
                ep7 s12 = ep7.s1(i5);
                b46 b46Var = new b46(this, B, y56Var, j2, X12, M04, (byte) 3);
                y56Var = y56Var;
                s12.K0(M04, X12, b46Var);
            }
            ekcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (dg2.y(15, chat3) || muc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751411;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751412;
                }
                String M05 = on6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                zw1Var = zw1Var2;
                chat = chat3;
                ekcVar = this;
                L.b(i6, M05, new Runnable(ekcVar) { // from class: njc
                    public final /* synthetic */ ekc b;

                    {
                        this.b = ekcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var2 = L;
                        ekc ekcVar4 = this.b;
                        switch (b4) {
                            case 0:
                                y56Var2.v();
                                s1.m4.t(-ekcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ekcVar4.s);
                                break;
                            default:
                                y56Var2.v();
                                long j4 = ekcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                ep7 ep7Var = s1;
                                ep7Var.w3(j4, j5);
                                long j6 = ekcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                ep7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                sr7.a0(ekcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, on6.M0(2131750664, null), new mjc(ekcVar, b), false);
                }
            } else {
                ekcVar = this;
                zw1Var = zw1Var2;
                chat = chat3;
            }
            if (dg2.y(15, chat) || muc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, on6.M0(2131751175, null), new Runnable(ekcVar) { // from class: ojc
                    public final /* synthetic */ ekc b;

                    {
                        this.b = ekcVar;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [f6c, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b4 = b2;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var2 = L;
                        switch (b4) {
                            case 0:
                                y56Var2.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y56Var2.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y56Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = on6.M0(2131748363, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(ekcVar) { // from class: njc
                    public final /* synthetic */ ekc b;

                    {
                        this.b = ekcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var2 = L;
                        ekc ekcVar4 = this.b;
                        switch (b42) {
                            case 0:
                                y56Var2.v();
                                s1.m4.t(-ekcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, ekcVar4.s);
                                break;
                            default:
                                y56Var2.v();
                                long j4 = ekcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                ep7 ep7Var = s1;
                                ep7Var.w3(j4, j5);
                                long j6 = ekcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                ep7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                sr7.a0(ekcVar4.e).j2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                ekcVar2 = ekcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                ekcVar2 = ekcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = zw1Var.getCurrentAccount();
            f6c resourceProvider = zw1Var.getResourceProvider();
            long j5 = ekcVar2.f;
            nf2 nf2Var = new nf2(L, currentAccount, j5, j4, zw1Var, resourceProvider);
            y56 M = L.M();
            M.b(R.drawable.msg_arrow_back, on6.M0(2131753742, null), new aq1(L, b2), false);
            zw1 zw1Var3 = zw1Var;
            M.b(R.drawable.msg_tone_on, on6.M0(2131744873, null), new mm7(L, currentAccount, j5, j4, M, zw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, on6.M0(2131747983, null), new i17((Object) L, (Object) resourceProvider, currentAccount, (Object) nf2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, on6.M0(2131747523, null), new b45((Object) L, j5, j4, (Object) zw1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new of2(L, currentAccount, j5, j4, zw1Var3, resourceProvider), false);
            new pf2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(ekcVar2.f, tL_forumTopic2.id, null)) {
                M0 = on6.M0(2131743371, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = on6.M0(2131747989, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            ekcVar3 = this;
            y56Var = L;
            y56Var.b(i7, M0, new keb((Object) ekcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (dg2.i(i5, chat4, tL_forumTopic) && !muc.w(X1)) {
                if (tL_forumTopic.closed) {
                    M02 = on6.M0(2131745687, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = on6.M0(2131751998, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                y56Var.b(i4, M02, new Runnable(ekcVar3) { // from class: ojc
                    public final /* synthetic */ ekc b;

                    {
                        this.b = ekcVar3;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [f6c, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b42 = b5;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var2 = y56Var;
                        switch (b42) {
                            case 0:
                                y56Var2.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y56Var2.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y56Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (dg2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                y56Var.b(R.drawable.msg_delete, on6.J0(1, "DeleteTopics"), new Runnable(ekcVar3) { // from class: ojc
                    public final /* synthetic */ ekc b;

                    {
                        this.b = ekcVar3;
                    }

                    /* JADX WARN: Type inference failed for: r4v2 */
                    /* JADX WARN: Type inference failed for: r4v3, types: [f6c, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r4v5 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ?? r4;
                        byte b42 = b6;
                        ekc ekcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        y56 y56Var2 = y56Var;
                        switch (b42) {
                            case 0:
                                y56Var2.v();
                                ekcVar4.s.presentFragment(qgc.m0(-ekcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                y56Var2.v();
                                ep7.s1(ekcVar4.e).m4.z(tL_forumTopic3.id, -ekcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                y56Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                ekc ekcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ekcVar5.getContext());
                                String J0 = on6.J0(hashSet.size(), "DeleteTopics");
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = ekcVar5.i0;
                                if (hashSet.size() == 1) {
                                    r4 = 0;
                                    eeVar.X = on6.a0(null, null, 2131751457, ep7.s1(ekcVar5.e).m4.f(-ekcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    r4 = 0;
                                    eeVar.X = on6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(on6.M0(2131751557, r4), new tq1(ekcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(on6.M0(2131752564, r4), new nhc((byte) 1));
                                eeVar.show();
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, r4);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof zjc;
        f6c f6cVar = ekcVar3.h;
        if (z2) {
            vjc vjcVar = new vjc();
            Paint paint = new Paint((int) r15);
            vjcVar.a = paint;
            vjcVar.b = new RectF();
            paint.setColor(j6c.u0(j6c.A8, f6cVar));
            y56Var.Z(vjcVar);
            y56Var.d0(cm.M(16.0f), 0.0f);
        } else if (z) {
            y56Var.Z(j6c.Y(cm.M(16.0f), j6c.u0(j6c.X5, f6cVar)));
            y56Var.Y(5);
        } else {
            int M2 = cm.M(5.0f);
            int M3 = cm.M(5.0f);
            int u0 = j6c.u0(j6c.X5, f6cVar);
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
            y56Var.Z(shapeDrawable);
        }
        y56Var.c0();
        return r15;
    }

    public final void m() {
        er1 er1Var = this.V;
        if (er1Var != null) {
            er1Var.run();
        }
        f();
        float h = h(akc.b);
        float X1 = cm.X1(h, -cm.M(78.0f), 0);
        FrameLayout frameLayout = this.M;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = j6c.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.I;
        f6c f6cVar = this.h;
        m7c.s(imageView, i, f6cVar, mode);
        m7c.s(this.J, i, f6cVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        sjc sjcVar = this.y;
        boolean canScrollHorizontally = sjcVar.canScrollHorizontally(-1);
        sjcVar.k3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            sjcVar.B0(0);
        }
        ujc ujcVar = this.N;
        boolean canScrollVertically = ujcVar.canScrollVertically(-1);
        ujcVar.k3.O(true);
        if (!canScrollVertically) {
            ujcVar.B0(0);
        }
        cm.f3(new mjc(this, b));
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
        sjc sjcVar = this.y;
        sjcVar.k3.O(true);
        sjcVar.invalidate();
        this.N.k3.O(true);
        dkc dkcVar = this.H;
        if (dkcVar != null) {
            dkcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(rvc rvcVar) {
        this.m0 = rvcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.l0 = runnable;
    }

    public void setOnTopicSelected(rvc rvcVar) {
        this.k0 = rvcVar;
    }

    public void setSideMenuBackgroundDrawable(hn0 hn0Var) {
        this.R = hn0Var;
        hn0Var.s(cm.M(16.0f));
        this.R.r(cm.M(7.0f));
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

    public void setTopMenuBackgroundDrawable(hn0 hn0Var) {
        this.S = hn0Var;
        hn0Var.s(cm.M(18.0f));
        this.S.r(cm.M(7.0f));
    }

    @Override // c6c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.W = false;
            this.K.setImageResource(R.drawable.menu_sidebar_left);
            this.L.setImageResource(R.drawable.menu_sidebar_bottom);
            ep7.s1(this.e).d4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
            o(true);
        }
    }
}
