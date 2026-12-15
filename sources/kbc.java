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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kbc extends FrameLayout implements kv7, nb4, oxb {
    public final jbc E;
    public final ImageView F;
    public final ImageView G;
    public final ImageView H;
    public final ImageView I;
    public final FrameLayout J;
    public final abc K;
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
    public final rxb h;
    public jmc h0;
    public Runnable i0;
    public jmc j0;
    public boolean k0;
    public final HashSet l0;
    public final boolean n;
    public final boolean r;
    public final gw1 s;
    public final boolean w;
    public final FrameLayout x;
    public final yac y;

    /* JADX WARN: Type inference failed for: r3v10, types: [xac] */
    /* JADX WARN: Type inference failed for: r4v3, types: [xac] */
    public kbc(Activity activity, gw1 gw1Var, int i, long j, boolean z, rxb rxbVar) {
        super(activity);
        ViewGroup viewGroup;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.N = new on0(0, new rac(this), f73Var, 320L, false);
        this.V = 0.0f;
        this.l0 = new HashSet();
        this.s = gw1Var;
        this.c = z;
        this.e = i;
        this.f = j;
        this.h = rxbVar;
        long j2 = -j;
        this.n = bf2.p0(ij7.s1(i).M0(Long.valueOf(j2)));
        boolean x = klc.x(ij7.s1(i).X1(Long.valueOf(j)));
        this.r = x;
        final byte b = 0;
        this.w = !a37.v("topics_end_reached_", j2, wkc.h(i).j(), false);
        setClipChildren(true);
        setClipToPadding(true);
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.x = frameLayout;
        addView(frameLayout, x2f.d(-1, 36.0f, 55, 7.0f, 7.0f, 7.0f, 7.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.J = frameLayout2;
        addView(frameLayout2, x2f.d(64, -1.0f, ov7.z1, 7.0f, 7.0f, 7.0f, 7.0f));
        boolean z2 = true;
        yac yacVar = new yac(this, activity, i, new jmc(this) { // from class: xac
            public final /* synthetic */ kbc b;

            {
                this.b = this;
            }

            @Override // jmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                s8c s8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b2 = b;
                kbc kbcVar = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kjc kjcVar = (kjc) obj2;
                        boolean z6 = kbcVar.r;
                        int i3 = kbcVar.e;
                        ij7 s1 = ij7.s1(i3);
                        long j8 = kbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(j8));
                        s8c s8cVar2 = ij7.s1(i3).j4;
                        ArrayList l = s8cVar2.l(j9);
                        boolean z7 = kbcVar.n;
                        int i4 = ebc.b;
                        zhc M = zhc.M(ebc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zhc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        kjcVar.L();
                                        z3 = false;
                                    }
                                    zhc M2 = zhc.M(ebc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = ri3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kbcVar.f0;
                                    if (z7) {
                                        s8cVar = s8cVar2;
                                        j4 = ri3.n(tL_forumTopic.from_id);
                                    } else {
                                        s8cVar = s8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    s8cVar2 = s8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        s8c s8cVar3 = s8cVar2;
                        if (z3) {
                            kjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s8cVar3.e(j9) && kbcVar.w) {
                            zhc M3 = zhc.M(ebc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zhc M4 = zhc.M(ebc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zhc M5 = zhc.M(ebc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || klc.x(X1)) {
                                zhc M6 = zhc.M(ebc.class);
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
                        long j11 = kbcVar.f;
                        s8c s8cVar4 = ij7.s1(kbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = go4.g(((zhc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s8cVar4.w(arrayList3, j12);
                        s8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kjc kjcVar2 = (kjc) obj2;
                        boolean z9 = kbcVar.n;
                        int i9 = kbcVar.e;
                        ij7 s12 = ij7.s1(i9);
                        long j13 = kbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ij7.s1(i9).X1(Long.valueOf(j13));
                        s8c s8cVar5 = ij7.s1(i9).j4;
                        ArrayList l2 = s8cVar5.l(j14);
                        boolean z10 = kbcVar.r;
                        if (!z10) {
                            int i10 = ibc.b;
                            zhc M7 = zhc.M(ibc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ibc.b;
                                    zhc M8 = zhc.M(ibc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = ri3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ri3.n(tL_forumTopic2.from_id);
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
                            kjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s8cVar5.e(j14) && kbcVar.w) {
                            int i13 = ibc.b;
                            zhc M9 = zhc.M(ibc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zhc M10 = zhc.M(ibc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zhc M11 = zhc.M(ibc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || klc.x(user2)) {
                                int i14 = ibc.b;
                                zhc M12 = zhc.M(ibc.class);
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
        }, new rac(this), new rac(this), rxbVar);
        this.y = yacVar;
        final byte b2 = z2 ? (byte) 1 : (byte) 0;
        yacVar.L1(new jmc(this) { // from class: xac
            public final /* synthetic */ kbc b;

            {
                this.b = this;
            }

            @Override // jmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                s8c s8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b2;
                kbc kbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kjc kjcVar = (kjc) obj2;
                        boolean z6 = kbcVar.r;
                        int i3 = kbcVar.e;
                        ij7 s1 = ij7.s1(i3);
                        long j8 = kbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(j8));
                        s8c s8cVar2 = ij7.s1(i3).j4;
                        ArrayList l = s8cVar2.l(j9);
                        boolean z7 = kbcVar.n;
                        int i4 = ebc.b;
                        zhc M = zhc.M(ebc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zhc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        kjcVar.L();
                                        z3 = false;
                                    }
                                    zhc M2 = zhc.M(ebc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = ri3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kbcVar.f0;
                                    if (z7) {
                                        s8cVar = s8cVar2;
                                        j4 = ri3.n(tL_forumTopic.from_id);
                                    } else {
                                        s8cVar = s8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    s8cVar2 = s8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        s8c s8cVar3 = s8cVar2;
                        if (z3) {
                            kjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s8cVar3.e(j9) && kbcVar.w) {
                            zhc M3 = zhc.M(ebc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zhc M4 = zhc.M(ebc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zhc M5 = zhc.M(ebc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || klc.x(X1)) {
                                zhc M6 = zhc.M(ebc.class);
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
                        long j11 = kbcVar.f;
                        s8c s8cVar4 = ij7.s1(kbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = go4.g(((zhc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s8cVar4.w(arrayList3, j12);
                        s8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kjc kjcVar2 = (kjc) obj2;
                        boolean z9 = kbcVar.n;
                        int i9 = kbcVar.e;
                        ij7 s12 = ij7.s1(i9);
                        long j13 = kbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ij7.s1(i9).X1(Long.valueOf(j13));
                        s8c s8cVar5 = ij7.s1(i9).j4;
                        ArrayList l2 = s8cVar5.l(j14);
                        boolean z10 = kbcVar.r;
                        if (!z10) {
                            int i10 = ibc.b;
                            zhc M7 = zhc.M(ibc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ibc.b;
                                    zhc M8 = zhc.M(ibc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = ri3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ri3.n(tL_forumTopic2.from_id);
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
                            kjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s8cVar5.e(j14) && kbcVar.w) {
                            int i13 = ibc.b;
                            zhc M9 = zhc.M(ibc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zhc M10 = zhc.M(ibc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zhc M11 = zhc.M(ibc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || klc.x(user2)) {
                                int i14 = ibc.b;
                                zhc M12 = zhc.M(ibc.class);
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
        yacVar.setWillNotDraw(false);
        yacVar.h3.r = false;
        yacVar.getContext();
        wh2 wh2Var = new wh2((ViewGroup) yacVar, (byte) 8);
        yacVar.g3 = wh2Var;
        yacVar.setLayoutManager(wh2Var);
        frameLayout.addView(yacVar, x2f.d(-1, -1.0f, ov7.D1, 41.0f, 0.0f, 0.0f, 0.0f));
        yacVar.k(new zac(this, (byte) 0));
        final byte b3 = 2;
        if (x) {
            jbc jbcVar = new jbc(i, rxbVar, activity);
            this.E = jbcVar;
            jbcVar.c(true, false, this.f0 == 0);
            jbcVar.setOnClickListener(new View.OnClickListener(this) { // from class: vac
                public final /* synthetic */ kbc b;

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
                    kbc kbcVar = this.b;
                    switch (b4) {
                        case 0:
                            boolean z4 = kbcVar.U;
                            if (!z4 && kbcVar.T && kbcVar.d0 == null && !kbcVar.W) {
                                if (!kbcVar.d) {
                                    kbcVar.d = true;
                                    kbcVar.o(true);
                                    break;
                                }
                            } else if ((r2 = kbcVar.d0) != null) {
                                kbcVar.a(z3);
                                break;
                            } else {
                                kbcVar.a(z3);
                            }
                            break;
                        case 1:
                            abc abcVar = kbcVar.K;
                            abcVar.G1(false);
                            yac yacVar2 = kbcVar.y;
                            yacVar2.G1(false);
                            kbcVar.N.a(false, true);
                            bm.Y3(abcVar);
                            bm.Y3(yacVar2);
                            break;
                        default:
                            kbcVar.h0.a(0, Boolean.FALSE);
                            break;
                    }
                }
            });
            viewGroup = frameLayout2;
            viewGroup.addView(jbcVar, x2f.d(64, 42.0f, 51, 0.0f, 48.0f, 0.0f, 0.0f));
        } else {
            viewGroup = frameLayout2;
            this.E = null;
        }
        ViewGroup viewGroup2 = viewGroup;
        abc abcVar = new abc(activity, i, new jmc(this) { // from class: xac
            public final /* synthetic */ kbc b;

            {
                this.b = this;
            }

            @Override // jmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                s8c s8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b3;
                kbc kbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kjc kjcVar = (kjc) obj2;
                        boolean z6 = kbcVar.r;
                        int i3 = kbcVar.e;
                        ij7 s1 = ij7.s1(i3);
                        long j8 = kbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(j8));
                        s8c s8cVar2 = ij7.s1(i3).j4;
                        ArrayList l = s8cVar2.l(j9);
                        boolean z7 = kbcVar.n;
                        int i4 = ebc.b;
                        zhc M = zhc.M(ebc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zhc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        kjcVar.L();
                                        z3 = false;
                                    }
                                    zhc M2 = zhc.M(ebc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = ri3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kbcVar.f0;
                                    if (z7) {
                                        s8cVar = s8cVar2;
                                        j4 = ri3.n(tL_forumTopic.from_id);
                                    } else {
                                        s8cVar = s8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    s8cVar2 = s8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        s8c s8cVar3 = s8cVar2;
                        if (z3) {
                            kjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s8cVar3.e(j9) && kbcVar.w) {
                            zhc M3 = zhc.M(ebc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zhc M4 = zhc.M(ebc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zhc M5 = zhc.M(ebc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || klc.x(X1)) {
                                zhc M6 = zhc.M(ebc.class);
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
                        long j11 = kbcVar.f;
                        s8c s8cVar4 = ij7.s1(kbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = go4.g(((zhc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s8cVar4.w(arrayList3, j12);
                        s8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kjc kjcVar2 = (kjc) obj2;
                        boolean z9 = kbcVar.n;
                        int i9 = kbcVar.e;
                        ij7 s12 = ij7.s1(i9);
                        long j13 = kbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ij7.s1(i9).X1(Long.valueOf(j13));
                        s8c s8cVar5 = ij7.s1(i9).j4;
                        ArrayList l2 = s8cVar5.l(j14);
                        boolean z10 = kbcVar.r;
                        if (!z10) {
                            int i10 = ibc.b;
                            zhc M7 = zhc.M(ibc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ibc.b;
                                    zhc M8 = zhc.M(ibc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = ri3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ri3.n(tL_forumTopic2.from_id);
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
                            kjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s8cVar5.e(j14) && kbcVar.w) {
                            int i13 = ibc.b;
                            zhc M9 = zhc.M(ibc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zhc M10 = zhc.M(ibc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zhc M11 = zhc.M(ibc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || klc.x(user2)) {
                                int i14 = ibc.b;
                                zhc M12 = zhc.M(ibc.class);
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
        }, new rac(this), new rac(this), rxbVar);
        this.K = abcVar;
        final byte b4 = z2 ? (byte) 1 : (byte) 0;
        abcVar.L1(new jmc(this) { // from class: xac
            public final /* synthetic */ kbc b;

            {
                this.b = this;
            }

            @Override // jmc
            public final void a(Object obj, Object obj2) {
                boolean z3;
                boolean z4;
                long j3;
                s8c s8cVar;
                long j4;
                boolean z5;
                int i2;
                long j5;
                long j6;
                long j7;
                byte b22 = b4;
                kbc kbcVar = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kjc kjcVar = (kjc) obj2;
                        boolean z6 = kbcVar.r;
                        int i3 = kbcVar.e;
                        ij7 s1 = ij7.s1(i3);
                        long j8 = kbcVar.f;
                        long j9 = -j8;
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(j9));
                        TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(j8));
                        s8c s8cVar2 = ij7.s1(i3).j4;
                        ArrayList l = s8cVar2.l(j9);
                        boolean z7 = kbcVar.n;
                        int i4 = ebc.b;
                        zhc M = zhc.M(ebc.class);
                        M.d = 0;
                        M.C = 0L;
                        M.H = null;
                        M.r = z7;
                        M.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic.id))) {
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                } else {
                                    if (tL_forumTopic.pinned) {
                                        if (!z3) {
                                            kjcVar.M();
                                            z3 = true;
                                        }
                                    } else if (z3) {
                                        if (!arrayList.isEmpty()) {
                                            ((zhc) o40.h(1, arrayList)).z |= 8;
                                        }
                                        kjcVar.L();
                                        z3 = false;
                                    }
                                    zhc M2 = zhc.M(ebc.class);
                                    M2.y = j8;
                                    M2.d = tL_forumTopic.id;
                                    M2.H = tL_forumTopic;
                                    if (z7) {
                                        j3 = j8;
                                        M2.C = ri3.n(tL_forumTopic.from_id);
                                        M2.J = false;
                                    } else {
                                        j3 = j8;
                                    }
                                    long j10 = kbcVar.f0;
                                    if (z7) {
                                        s8cVar = s8cVar2;
                                        j4 = ri3.n(tL_forumTopic.from_id);
                                    } else {
                                        s8cVar = s8cVar2;
                                        j4 = tL_forumTopic.id;
                                    }
                                    M2.N(j10 == j4);
                                    arrayList.add(M2);
                                    size = i7;
                                    i5 = i6;
                                    z6 = z4;
                                    s8cVar2 = s8cVar;
                                    j8 = j3;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z6;
                        s8c s8cVar3 = s8cVar2;
                        if (z3) {
                            kjcVar.L();
                        }
                        if (l != null && !l.isEmpty() && !s8cVar3.e(j9) && kbcVar.w) {
                            zhc M3 = zhc.M(ebc.class);
                            M3.d = -2;
                            M3.s = true;
                            arrayList.add(M3);
                            zhc M4 = zhc.M(ebc.class);
                            M4.d = -3;
                            M4.s = true;
                            arrayList.add(M4);
                            zhc M5 = zhc.M(ebc.class);
                            M5.d = -4;
                            M5.s = true;
                            arrayList.add(M5);
                        }
                        if (!z8 && !z7) {
                            if ((M0 != null && bf2.w(15, M0)) || klc.x(X1)) {
                                zhc M6 = zhc.M(ebc.class);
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
                        long j11 = kbcVar.f;
                        s8c s8cVar4 = ij7.s1(kbcVar.e).j4;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i8 = 0; i8 < arrayList2.size(); i8 = go4.g(((zhc) arrayList2.get(i8)).d, i8, 1, arrayList3)) {
                        }
                        long j12 = -j11;
                        s8cVar4.w(arrayList3, j12);
                        s8cVar4.y(j12, false);
                        break;
                    default:
                        ArrayList arrayList4 = (ArrayList) obj;
                        kjc kjcVar2 = (kjc) obj2;
                        boolean z9 = kbcVar.n;
                        int i9 = kbcVar.e;
                        ij7 s12 = ij7.s1(i9);
                        long j13 = kbcVar.f;
                        long j14 = -j13;
                        TLRPC.Chat M02 = s12.M0(Long.valueOf(j14));
                        TLRPC.User X12 = ij7.s1(i9).X1(Long.valueOf(j13));
                        s8c s8cVar5 = ij7.s1(i9).j4;
                        ArrayList l2 = s8cVar5.l(j14);
                        boolean z10 = kbcVar.r;
                        if (!z10) {
                            int i10 = ibc.b;
                            zhc M7 = zhc.M(ibc.class);
                            M7.d = 0;
                            M7.C = 0L;
                            M7.H = null;
                            M7.r = z9;
                            M7.z = z10 ? 1 : 0;
                            M7.N(kbcVar.f0 == 0);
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
                                if (kbcVar.l0.contains(Integer.valueOf(tL_forumTopic2.id))) {
                                    X12 = user;
                                    size2 = i2;
                                } else {
                                    if (tL_forumTopic2.pinned) {
                                        if (!z5) {
                                            kjcVar2.M();
                                            z5 = true;
                                        }
                                    } else if (z5) {
                                        kjcVar2.L();
                                        z5 = false;
                                    }
                                    int i12 = ibc.b;
                                    zhc M8 = zhc.M(ibc.class);
                                    M8.y = j13;
                                    M8.d = tL_forumTopic2.id;
                                    M8.H = tL_forumTopic2;
                                    if (z9) {
                                        j5 = j13;
                                        M8.C = ri3.n(tL_forumTopic2.from_id);
                                        M8.J = false;
                                    } else {
                                        j5 = j13;
                                    }
                                    long j15 = kbcVar.f0;
                                    if (z9) {
                                        j6 = j15;
                                        j7 = ri3.n(tL_forumTopic2.from_id);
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
                            kjcVar2.L();
                        }
                        if (l2 != null && !l2.isEmpty() && !s8cVar5.e(j14) && kbcVar.w) {
                            int i13 = ibc.b;
                            zhc M9 = zhc.M(ibc.class);
                            M9.d = -2;
                            M9.s = true;
                            M9.e = false;
                            arrayList4.add(M9);
                            zhc M10 = zhc.M(ibc.class);
                            M10.d = -3;
                            M10.s = true;
                            M10.e = false;
                            arrayList4.add(M10);
                            zhc M11 = zhc.M(ibc.class);
                            M11.d = -4;
                            M11.s = true;
                            M11.e = false;
                            arrayList4.add(M11);
                        }
                        if (!z10 && !z9) {
                            if ((M02 != null && bf2.w(15, M02)) || klc.x(user2)) {
                                int i14 = ibc.b;
                                zhc M12 = zhc.M(ibc.class);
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
        abcVar.h3.r = false;
        abcVar.setClipToPadding(false);
        abcVar.setClipChildren(false);
        viewGroup2.addView(abcVar, x2f.d(-1, -1.0f, ov7.D1, 0.0f, x ? 90.0f : 48.0f, 0.0f, 0.0f));
        abcVar.k(new zac(this, z2 ? (byte) 1 : (byte) 0));
        final byte b5 = 0;
        ImageView g = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: vac
            public final /* synthetic */ kbc b;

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
                kbc kbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kbcVar.U;
                        if (!z4 && kbcVar.T && kbcVar.d0 == null && !kbcVar.W) {
                            if (!kbcVar.d) {
                                kbcVar.d = true;
                                kbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = kbcVar.d0) != null) {
                            kbcVar.a(z3);
                            break;
                        } else {
                            kbcVar.a(z3);
                        }
                        break;
                    case 1:
                        abc abcVar2 = kbcVar.K;
                        abcVar2.G1(false);
                        yac yacVar2 = kbcVar.y;
                        yacVar2.G1(false);
                        kbcVar.N.a(false, true);
                        bm.Y3(abcVar2);
                        bm.Y3(yacVar2);
                        break;
                    default:
                        kbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.H = g;
        ImageView g2 = g(activity, R.drawable.menu_sidebar_left, new View.OnClickListener(this) { // from class: vac
            public final /* synthetic */ kbc b;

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
                kbc kbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kbcVar.U;
                        if (!z4 && kbcVar.T && kbcVar.d0 == null && !kbcVar.W) {
                            if (!kbcVar.d) {
                                kbcVar.d = true;
                                kbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = kbcVar.d0) != null) {
                            kbcVar.a(z3);
                            break;
                        } else {
                            kbcVar.a(z3);
                        }
                        break;
                    case 1:
                        abc abcVar2 = kbcVar.K;
                        abcVar2.G1(false);
                        yac yacVar2 = kbcVar.y;
                        yacVar2.G1(false);
                        kbcVar.N.a(false, true);
                        bm.Y3(abcVar2);
                        bm.Y3(yacVar2);
                        break;
                    default:
                        kbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.I = g2;
        frameLayout.addView(g, x2f.e(44, 36, 51));
        viewGroup2.addView(g2, x2f.e(64, 48, 51));
        final byte b6 = z2 ? (byte) 1 : (byte) 0;
        ImageView g3 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: vac
            public final /* synthetic */ kbc b;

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
                kbc kbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kbcVar.U;
                        if (!z4 && kbcVar.T && kbcVar.d0 == null && !kbcVar.W) {
                            if (!kbcVar.d) {
                                kbcVar.d = true;
                                kbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = kbcVar.d0) != null) {
                            kbcVar.a(z3);
                            break;
                        } else {
                            kbcVar.a(z3);
                        }
                        break;
                    case 1:
                        abc abcVar2 = kbcVar.K;
                        abcVar2.G1(false);
                        yac yacVar2 = kbcVar.y;
                        yacVar2.G1(false);
                        kbcVar.N.a(false, true);
                        bm.Y3(abcVar2);
                        bm.Y3(yacVar2);
                        break;
                    default:
                        kbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.F = g3;
        final byte b7 = z2 ? (byte) 1 : (byte) 0;
        ImageView g4 = g(activity, R.drawable.msg_select, new View.OnClickListener(this) { // from class: vac
            public final /* synthetic */ kbc b;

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
                kbc kbcVar = this.b;
                switch (b42) {
                    case 0:
                        boolean z4 = kbcVar.U;
                        if (!z4 && kbcVar.T && kbcVar.d0 == null && !kbcVar.W) {
                            if (!kbcVar.d) {
                                kbcVar.d = true;
                                kbcVar.o(true);
                                break;
                            }
                        } else if ((r2 = kbcVar.d0) != null) {
                            kbcVar.a(z3);
                            break;
                        } else {
                            kbcVar.a(z3);
                        }
                        break;
                    case 1:
                        abc abcVar2 = kbcVar.K;
                        abcVar2.G1(false);
                        yac yacVar2 = kbcVar.y;
                        yacVar2.G1(false);
                        kbcVar.N.a(false, true);
                        bm.Y3(abcVar2);
                        bm.Y3(yacVar2);
                        break;
                    default:
                        kbcVar.h0.a(0, Boolean.FALSE);
                        break;
                }
            }
        });
        this.G = g4;
        frameLayout.addView(g3, x2f.e(44, 36, 51));
        viewGroup2.addView(g4, x2f.e(64, 48, 51));
        ij7.s1(i).j4.n(3, j2, false);
        SharedPreferences sharedPreferences = ij7.s1(i).a4;
        if (z && a37.v("topicssidetabs", j, sharedPreferences, false)) {
            this.V = 1.0f;
            this.U = true;
        }
        z2 = (z && a37.v("topicssidetabsb", j, sharedPreferences, false)) ? z2 : false;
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
        h9f.a(imageView);
        return imageView;
    }

    private void setAttached(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        int i = ov7.v5;
        long j = this.f;
        int i2 = this.e;
        if (!z) {
            long j2 = -j;
            LongSparseIntArray longSparseIntArray = ij7.s1(i2).j4.r;
            int i3 = longSparseIntArray.get(j2, 0) - 1;
            longSparseIntArray.put(j2, i3 >= 0 ? i3 : 0);
            ov7.f(i2).n(this, i);
            ov7.f(i2).n(this, 2);
            return;
        }
        ov7.f(i2).b(this, i);
        ov7.f(i2).b(this, 2);
        s8c s8cVar = ij7.s1(i2).j4;
        long j3 = -j;
        LongSparseIntArray longSparseIntArray2 = s8cVar.r;
        longSparseIntArray2.put(j3, longSparseIntArray2.get(j3, 0) + 1);
        s8cVar.y(j3, true);
    }

    @Override // nb4
    public final void F(float f, int i) {
        if (i == 1 && f == 1.0f && this.d) {
            this.d = false;
            this.T = false;
            this.H.setImageResource(R.drawable.menu_sidebar_left);
            this.I.setImageResource(R.drawable.menu_sidebar_bottom);
            ij7.s1(this.e).a4.edit().putBoolean("topicssidetabsb" + this.f, false).apply();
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
        ofFloat.addUpdateListener(new mjb(this, (byte) 13));
        this.e0.addListener(new eaa((byte) 9, this, z));
        this.e0.setInterpolator(cd2.V);
        this.e0.setDuration(250L);
        this.e0.start();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.t6));
    }

    public final void b() {
        int i = vxb.t6;
        rxb rxbVar = this.h;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.xi, rxbVar);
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
        ArrayList l = ij7.s1(this.e).j4.l(-this.f);
        this.a.a((l == null || l.isEmpty() || this.k0) ? false : true, z);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.v5;
        long j = this.f;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == (-j)) {
                n();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ij7.w5;
            if ((intValue & 512) > 0) {
                ij7.s1(this.e).j4.y(-j, false);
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
            frameLayout.setTranslationY(((getMeasuredHeight() - bm.M(50.0f)) - this.Q) + bm.X1(h(gbc.c), bm.M(43.0f), 0));
        } else {
            frameLayout.setTranslationY(this.R + bm.X1(h(gbc.a), -bm.M(43.0f), 0));
        }
    }

    public gbc getCurrentTabsPosition() {
        return this.U ? gbc.b : this.T ? gbc.c : gbc.a;
    }

    public float getSideMenuT() {
        return this.V * this.a.e;
    }

    public final float h(gbc gbcVar) {
        float f = (1.0f - this.b.e) * this.a.e;
        if (gbcVar == gbc.b) {
            return this.V * f;
        }
        if ((gbcVar != gbc.a || this.T) && !(gbcVar == gbc.c && this.T)) {
            return 0.0f;
        }
        return (1.0f - this.V) * f;
    }

    public final boolean i() {
        if (this.V <= 0.5f) {
            int i = 0;
            while (true) {
                yac yacVar = this.y;
                if (i >= yacVar.getChildCount()) {
                    break;
                }
                zhc G = yacVar.h3.G(RecyclerView.T(yacVar.getChildAt(i)));
                if (G != null && G.s) {
                    return true;
                }
                i++;
            }
        } else {
            int i2 = 0;
            while (true) {
                abc abcVar = this.K;
                if (i2 >= abcVar.getChildCount()) {
                    break;
                }
                zhc G2 = abcVar.h3.G(RecyclerView.T(abcVar.getChildAt(i2)));
                if (G2 != null && G2.s) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public final void j() {
        s8c s8cVar = ij7.s1(this.e).j4;
        long j = this.f;
        if (s8cVar.e(-j)) {
            return;
        }
        s8cVar.o(-j);
    }

    public final void k(long j, boolean z) {
        if (this.n) {
            jmc jmcVar = this.j0;
            if (jmcVar != null) {
                jmcVar.a(Long.valueOf(j), Boolean.valueOf(z));
                return;
            }
            return;
        }
        jmc jmcVar2 = this.h0;
        if (jmcVar2 != null) {
            jmcVar2.a(Integer.valueOf((int) j), Boolean.valueOf(z));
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
        final kbc kbcVar;
        kbc kbcVar2;
        TLRPC.TL_forumTopic tL_forumTopic2;
        ?? r15;
        String M0;
        int i3;
        final kbc kbcVar3;
        final q06 q06Var;
        String M02;
        int i4;
        int i5 = this.e;
        final ij7 s1 = ij7.s1(i5);
        long j = this.f;
        TLRPC.Chat M03 = j < 0 ? s1.M0(Long.valueOf(-j)) : null;
        TLRPC.User X1 = j > 0 ? s1.X1(Long.valueOf(j)) : null;
        gw1 gw1Var2 = this.s;
        final q06 L = q06.L(gw1Var2, view);
        byte b = 1;
        final byte b2 = 0;
        if (bf2.p0(M03)) {
            long n = ri3.n(tL_forumTopic.from_id);
            if (n == 0 || !bf2.A(i5, M03, 24)) {
                return false;
            }
            TLRPC.Chat chat2 = M03;
            q06Var = L;
            q06Var.b(R.drawable.msg_clear, fi6.M0(2131752048, null), new y99((Object) this, (Object) q06Var, n, (Object) chat2, (byte) 16), false);
            long j2 = chat2.id;
            if (bf2.p0(chat2) && bf2.A(i5, chat2, 24)) {
                long j3 = chat2.linked_monoforum_id;
                if (j3 != 0) {
                    j2 = j3;
                }
            }
            TLRPC.Chat M04 = ij7.s1(i5).M0(Long.valueOf(j2));
            TLRPC.User X12 = ij7.s1(i5).X1(Long.valueOf(n));
            if (X12 != null && bf2.w(2, M04)) {
                q06Var.b(R.drawable.msg_remove, fi6.M0(2131753712, null), null, false);
                c8 B = q06Var.B();
                B.setVisibility(8);
                ij7 s12 = ij7.s1(i5);
                ty5 ty5Var = new ty5(this, B, q06Var, j2, X12, M04, (byte) 3);
                q06Var = q06Var;
                s12.K0(M04, X12, ty5Var);
            }
            kbcVar3 = this;
            r15 = 1;
        } else {
            TLRPC.Chat chat3 = M03;
            if (bf2.y(15, chat3) || klc.x(X1)) {
                if (tL_forumTopic.pinned) {
                    i = R.drawable.msg_unpin;
                    i2 = 2131751411;
                } else {
                    i = R.drawable.msg_pin;
                    i2 = 2131751412;
                }
                String M05 = fi6.M0(i2, null);
                final byte b3 = 0;
                int i6 = i;
                gw1Var = gw1Var2;
                chat = chat3;
                kbcVar = this;
                L.b(i6, M05, new Runnable(kbcVar) { // from class: tac
                    public final /* synthetic */ kbc b;

                    {
                        this.b = kbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        q06 q06Var2 = L;
                        kbc kbcVar4 = this.b;
                        switch (b4) {
                            case 0:
                                q06Var2.v();
                                s1.j4.t(-kbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kbcVar4.s);
                                break;
                            default:
                                q06Var2.v();
                                long j4 = kbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                ij7 ij7Var = s1;
                                ij7Var.w3(j4, j5);
                                long j6 = kbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                ij7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                wl7.a0(kbcVar4.e).i2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                }, false);
                if (tL_forumTopic.pinned && !z) {
                    L.b(R.drawable.tabs_reorder, fi6.M0(2131750664, null), new sac(kbcVar, b), false);
                }
            } else {
                kbcVar = this;
                gw1Var = gw1Var2;
                chat = chat3;
            }
            if (bf2.y(15, chat) || klc.x(X1)) {
                L.b(R.drawable.outline_profile_edit_24, fi6.M0(2131751175, null), new Runnable(kbcVar) { // from class: uac
                    public final /* synthetic */ kbc b;

                    {
                        this.b = kbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        kbc kbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        q06 q06Var2 = L;
                        switch (b4) {
                            case 0:
                                q06Var2.v();
                                kbcVar4.s.presentFragment(y7c.g0(-kbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                q06Var2.v();
                                ij7.s1(kbcVar4.e).j4.z(tL_forumTopic3.id, -kbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                q06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kbc kbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kbcVar5.getContext());
                                String J0 = fi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j4 = kbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = fi6.a0(null, null, 2131751457, ij7.s1(kbcVar5.e).j4.f(-kbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = fi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(fi6.M0(2131751557, null), new xp1(kbcVar5, arrayList, j4, hashSet, vcVar));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new irb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (tL_forumTopic.unread_count != 0) {
                String M06 = fi6.M0(2131748399, null);
                final byte b4 = 1;
                Runnable runnable = new Runnable(kbcVar) { // from class: tac
                    public final /* synthetic */ kbc b;

                    {
                        this.b = kbcVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        q06 q06Var2 = L;
                        kbc kbcVar4 = this.b;
                        switch (b42) {
                            case 0:
                                q06Var2.v();
                                s1.j4.t(-kbcVar4.f, tL_forumTopic3.id, !tL_forumTopic3.pinned, kbcVar4.s);
                                break;
                            default:
                                q06Var2.v();
                                long j4 = kbcVar4.f;
                                long j5 = tL_forumTopic3.id;
                                ij7 ij7Var = s1;
                                ij7Var.w3(j4, j5);
                                long j6 = kbcVar4.f;
                                int i7 = tL_forumTopic3.top_message;
                                TLRPC.Message message = tL_forumTopic3.topMessage;
                                ij7Var.r3(j6, i7, 0, message != null ? message.date : 0, false, tL_forumTopic3.id, 0, true, 0);
                                wl7.a0(kbcVar4.e).i2(tL_forumTopic3.top_message, 0, -j4, tL_forumTopic3.id);
                                break;
                        }
                    }
                };
                kbcVar2 = kbcVar;
                tL_forumTopic2 = tL_forumTopic;
                L.b(R.drawable.msg_markread, M06, runnable, false);
            } else {
                kbcVar2 = kbcVar;
                tL_forumTopic2 = tL_forumTopic;
            }
            long j4 = tL_forumTopic2.id;
            int currentAccount = gw1Var.getCurrentAccount();
            rxb resourceProvider = gw1Var.getResourceProvider();
            long j5 = kbcVar2.f;
            ke2 ke2Var = new ke2(L, currentAccount, j5, j4, gw1Var, resourceProvider);
            q06 M = L.M();
            M.b(R.drawable.msg_arrow_back, fi6.M0(2131753742, null), new uo1(L, b2), false);
            gw1 gw1Var3 = gw1Var;
            M.b(R.drawable.msg_tone_on, fi6.M0(2131744909, null), new rg7(L, currentAccount, j5, j4, M, gw1Var3, resourceProvider), false);
            c8 B2 = M.B();
            M.b(R.drawable.msg_mute_period, fi6.M0(2131748019, null), new jv6((Object) L, (Object) resourceProvider, currentAccount, (Object) ke2Var, (byte) 16), false);
            M.b(R.drawable.msg_customize, fi6.M0(2131747559, null), new vz4((Object) L, j5, j4, (Object) gw1Var3, (Object) resourceProvider, (byte) 3), false);
            M.b(0, "", new le2(L, currentAccount, j5, j4, gw1Var3, resourceProvider), false);
            new me2(currentAccount, j5, j4, M.B(), B2).run();
            r15 = 1;
            r15 = 1;
            if (s1.p2(kbcVar2.f, tL_forumTopic2.id, null)) {
                M0 = fi6.M0(2131743407, null);
                i3 = R.drawable.msg_unmute;
            } else {
                M0 = fi6.M0(2131748025, null);
                i3 = R.drawable.msg_mute;
            }
            TLRPC.Chat chat4 = chat;
            int i7 = i3;
            kbcVar3 = this;
            q06Var = L;
            q06Var.b(i7, M0, new k6b((Object) kbcVar3, (Object) s1, (Object) tL_forumTopic, (Object) L, (Object) M, (byte) 8), false);
            if (bf2.i(i5, chat4, tL_forumTopic) && !klc.w(X1)) {
                if (tL_forumTopic.closed) {
                    M02 = fi6.M0(2131745723, null);
                    i4 = R.drawable.msg_topic_restart;
                } else {
                    M02 = fi6.M0(2131751998, null);
                    i4 = R.drawable.msg_topic_close;
                }
                final byte b5 = r15 == true ? (byte) 1 : (byte) 0;
                q06Var.b(i4, M02, new Runnable(kbcVar3) { // from class: uac
                    public final /* synthetic */ kbc b;

                    {
                        this.b = kbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        kbc kbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        q06 q06Var2 = q06Var;
                        switch (b42) {
                            case 0:
                                q06Var2.v();
                                kbcVar4.s.presentFragment(y7c.g0(-kbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                q06Var2.v();
                                ij7.s1(kbcVar4.e).j4.z(tL_forumTopic3.id, -kbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                q06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kbc kbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kbcVar5.getContext());
                                String J0 = fi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = fi6.a0(null, null, 2131751457, ij7.s1(kbcVar5.e).j4.f(-kbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = fi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(fi6.M0(2131751557, null), new xp1(kbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new irb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
            if (bf2.e(i5, chat4, tL_forumTopic)) {
                final byte b6 = 2;
                q06Var.b(R.drawable.msg_delete, fi6.J0(1, "DeleteTopics"), new Runnable(kbcVar3) { // from class: uac
                    public final /* synthetic */ kbc b;

                    {
                        this.b = kbcVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        kbc kbcVar4 = this.b;
                        TLRPC.TL_forumTopic tL_forumTopic3 = tL_forumTopic;
                        q06 q06Var2 = q06Var;
                        switch (b42) {
                            case 0:
                                q06Var2.v();
                                kbcVar4.s.presentFragment(y7c.g0(-kbcVar4.f, tL_forumTopic3.id));
                                break;
                            case 1:
                                q06Var2.v();
                                ij7.s1(kbcVar4.e).j4.z(tL_forumTopic3.id, -kbcVar4.f, !tL_forumTopic3.closed);
                                break;
                            default:
                                q06Var2.v();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(tL_forumTopic3.id));
                                vc vcVar = new vc((byte) 10);
                                kbc kbcVar5 = this.b;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kbcVar5.getContext());
                                String J0 = fi6.J0(hashSet.size(), "DeleteTopics");
                                de deVar = alertDialog$Builder.a;
                                deVar.S = J0;
                                ArrayList arrayList = new ArrayList(hashSet);
                                long j42 = kbcVar5.f0;
                                if (hashSet.size() == 1) {
                                    deVar.U = fi6.a0(null, null, 2131751457, ij7.s1(kbcVar5.e).j4.f(-kbcVar5.f, ((Integer) arrayList.get(0)).intValue()).title);
                                } else {
                                    deVar.U = fi6.M0(2131751456, null);
                                }
                                alertDialog$Builder.j(fi6.M0(2131751557, null), new xp1(kbcVar5, arrayList, j42, hashSet, vcVar));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new irb((byte) 24));
                                deVar.show();
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    xyb.X(textView, vxb.k7, null);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
            }
        }
        boolean z2 = view instanceof fbc;
        rxb rxbVar = kbcVar3.h;
        if (z2) {
            bbc bbcVar = new bbc();
            Paint paint = new Paint((int) r15);
            bbcVar.a = paint;
            bbcVar.b = new RectF();
            paint.setColor(vxb.u0(vxb.A8, rxbVar));
            q06Var.Z(bbcVar);
            q06Var.d0(bm.M(16.0f), 0.0f);
        } else if (z) {
            q06Var.Z(vxb.Y(bm.M(16.0f), vxb.u0(vxb.X5, rxbVar)));
            q06Var.Y(5);
        } else {
            int M2 = bm.M(5.0f);
            int M3 = bm.M(5.0f);
            int u0 = vxb.u0(vxb.X5, rxbVar);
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
            q06Var.Z(shapeDrawable);
        }
        q06Var.c0();
        return r15;
    }

    public final void m() {
        iq1 iq1Var = this.S;
        if (iq1Var != null) {
            iq1Var.run();
        }
        f();
        float h = h(gbc.b);
        float X1 = bm.X1(h, -bm.M(78.0f), 0);
        FrameLayout frameLayout = this.J;
        frameLayout.setTranslationX(X1);
        frameLayout.setVisibility(h <= 0.0f ? 8 : 0);
        b();
        int i = vxb.xi;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ImageView imageView = this.F;
        rxb rxbVar = this.h;
        xyb.s(imageView, i, rxbVar, mode);
        xyb.s(this.G, i, rxbVar, mode);
        invalidate();
    }

    public final void n() {
        d(true);
        yac yacVar = this.y;
        boolean canScrollHorizontally = yacVar.canScrollHorizontally(-1);
        yacVar.h3.O(true);
        byte b = 0;
        if (!canScrollHorizontally) {
            yacVar.A0(0);
        }
        abc abcVar = this.K;
        boolean canScrollVertically = abcVar.canScrollVertically(-1);
        abcVar.h3.O(true);
        if (!canScrollVertically) {
            abcVar.A0(0);
        }
        bm.f3(new sac(this, b));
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
        yac yacVar = this.y;
        yacVar.h3.O(true);
        yacVar.invalidate();
        this.K.h3.O(true);
        jbc jbcVar = this.E;
        if (jbcVar != null) {
            jbcVar.c(true, false, j == 0);
        }
    }

    public void setOnDialogSelected(jmc jmcVar) {
        this.j0 = jmcVar;
    }

    public void setOnNewTopicSelected(Runnable runnable) {
        this.i0 = runnable;
    }

    public void setOnTopicSelected(jmc jmcVar) {
        this.h0 = jmcVar;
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

    @Override // oxb
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        m();
    }
}
