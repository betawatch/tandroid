// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class kn3 extends jf9 implements ti3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public vm3 O;
    public fl3 P;
    public Drawable S;
    public final hn3 T;
    public boolean U;
    public final zm3 V;
    public boolean W;
    public final TLRPC.RequestPeerType X;
    public boolean Y;
    public final long Z;
    public final Context c;
    public ArrayList d;
    public boolean d0;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList Q = new ArrayList();
    public ArrayList R = new ArrayList();
    public int a0 = 10;
    public final LongSparseIntArray b0 = new LongSparseIntArray();
    public final HashMap c0 = new HashMap();
    public int e0 = -1;

    static {
        boolean z = y21.a;
    }

    public kn3(zm3 zm3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = zm3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = zm3Var.d3;
        if (i2 == 0) {
            hn3 hn3Var = new hn3();
            hn3Var.a = new HashSet();
            hn3Var.b = new HashSet();
            hn3Var.c = new HashSet();
            hn3Var.d = new ArrayList();
            hn3Var.e = new sd(hn3Var, (byte) 28);
            this.T = hn3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                cke.x(view, drawable, aje.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        int i = aje.U6;
        hc3 hc3Var = new hc3((byte) 25);
        hc3 hc3Var2 = new hc3((byte) 24);
        int P = cke.P(i, -1, 0, 0.0f, null);
        hc3Var2.b(P, view);
        wje w = cke.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = hc3Var;
        w.o = hc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 1 || i == 5 || i == 3 || i == 8 || i == 7 || i == 10 || i == 11 || i == 13 || i == 15 || i == 16 || i == 18 || i == 19 || i == 20) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F() {
        boolean z;
        if (this.Z == 0) {
            if (this.V.Q3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.J;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || gj7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return gj7.w1(i2).Z1.get(i3) ? 2 : 3;
                }
                if (i3 != 1) {
                    return this.d != null ? 1 : 0;
                }
                return 2;
            }
        }
        z = false;
        int i4 = this.h;
        int i22 = this.J;
        int i32 = this.r;
        if (!z) {
        }
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((in3) this.Q.get(i)).c != null && ((in3) this.Q.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.I) {
            i--;
        }
        if (this.H) {
            i = du2.l(2, i, gj7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ni7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return gj7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        in3 in3Var = (in3) this.Q.get(i);
        String str = in3Var.l;
        rxb rxbVar = in3Var.e;
        if (str != null) {
            return str;
        }
        tub tubVar = in3Var.m;
        if (tubVar != null) {
            return tubVar;
        }
        qzc qzcVar = in3Var.n;
        if (qzcVar != null) {
            return qzcVar;
        }
        yxb yxbVar = in3Var.c;
        if (yxbVar != null) {
            return yxbVar;
        }
        if (rxbVar != null) {
            return gj7.w1(this.J).b2(Long.valueOf(rxbVar.user_id));
        }
        flc flcVar = in3Var.d;
        if (flcVar != null) {
            return flcVar;
        }
        return null;
    }

    public final void N(kf9 kf9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < kf9Var.getChildCount(); i++) {
            if (kf9Var.getChildAt(i) instanceof xi3) {
                ((xi3) kf9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < kf9Var.getCachedChildCount(); i2++) {
            if (kf9Var.S(i2) instanceof xi3) {
                ((xi3) kf9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < kf9Var.getHiddenChildCount(); i3++) {
            if (kf9Var.Z(i3) instanceof xi3) {
                ((xi3) kf9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < kf9Var.getAttachedScrapChildCount(); i4++) {
            if (kf9Var.R(i4) instanceof xi3) {
                ((xi3) kf9Var.R(i4)).e = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.J;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.M >= 2000) {
                this.M = SystemClock.elapsedRealtime();
                byte b = 1;
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new kw2(gj7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !gj7.w1(this.J).s.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x01c5, code lost:
    
        if (r11 != r16) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        long j;
        ArrayList v3;
        int i;
        boolean z;
        int i2;
        int i3;
        yxb yxbVar;
        boolean z2;
        int i4;
        w6d w6dVar;
        TLRPC.RequestPeerType requestPeerType;
        int i5;
        ArrayList arrayList;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z3;
        yxb yxbVar2;
        int i7;
        boolean z4;
        int i8;
        yxb yxbVar3;
        ArrayList arrayList4;
        String M0;
        ArrayList arrayList5;
        long j2 = this.Z;
        int i9 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ArrayList arrayList6 = this.Q;
        int i10 = this.J;
        if (i9 != 0) {
            arrayList6.clear();
            Q();
            fha v = gj7.w1(i10).v(j2);
            ArrayList arrayList7 = (ArrayList) v.b;
            int size = arrayList7.size();
            ArrayList arrayList8 = (ArrayList) v.c;
            int size2 = arrayList8.size() + size;
            ArrayList arrayList9 = (ArrayList) v.d;
            int size3 = arrayList9.size() + size2;
            ArrayList arrayList10 = (ArrayList) v.e;
            this.f = arrayList10.size() + size3;
            this.Y = false;
            int i11 = this.h == 3 ? 2 : 4;
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 == 0) {
                    M0 = ki6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = ki6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = ki6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = ki6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new in3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        mi7 mi7Var = (mi7) arrayList5.get(i13);
                        yxb yxbVar4 = mi7Var.d;
                        if (yxbVar4 != null) {
                            this.Q.add(new in3(this, 0, yxbVar4));
                        } else {
                            tub tubVar = mi7Var.b;
                            if (tubVar != null) {
                                this.Q.add(new in3(this, tubVar));
                            } else {
                                qzc qzcVar = mi7Var.c;
                                if (qzcVar != null) {
                                    this.Q.add(new in3(this, qzcVar));
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        arrayList6.clear();
        Q();
        gj7 w1 = gj7.w1(i10);
        int i14 = this.r;
        zm3 zm3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = zm3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && zm3Var.N3()) {
            du2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (w1.F0() > 10 || !hx2.r(i10).n || hx2.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(hx2.r(i10).i0);
            i = i9;
            long j3 = b6f.h(i10).n;
            int size5 = this.d.size();
            z = true;
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((rxb) arrayList4.get(i15)).user_id;
                if (j4 == j3 || w1.W.f(j4) != null) {
                    this.d.remove(i15);
                    i15--;
                    size5--;
                }
                i15++;
                i14 = i16;
            }
            i2 = i14;
            if (arrayList4.isEmpty()) {
                this.d = null;
            } else {
                P(false);
            }
        }
        ni7 I = I();
        if ((I == null || I.d()) && zm3Var.R0) {
            long j5 = zm3Var.U0;
            if (j5 == j) {
                j5 = zm3Var.T0;
            }
            du2.r(this, 20, this.Q);
            int i17 = 0;
            while (true) {
                if (i17 >= v3.size()) {
                    i3 = i10;
                    yxbVar = null;
                    break;
                }
                i3 = i10;
                if (((yxb) v3.get(i17)).id == j5) {
                    yxbVar = (yxb) v3.get(i17);
                    break;
                } else {
                    i17++;
                    i10 = i3;
                }
            }
            if (yxbVar == null) {
                yxbVar = new iyb();
                yxbVar.id = j5;
            }
            this.Q.add(new in3(this, 0, yxbVar));
            du2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                w1.F(I.a, false);
                ji7 ji7Var = (ji7) w1.i0.get(I.a);
                w6dVar = ji7Var == null ? null : ji7Var.c;
                if (w6dVar != null && w6dVar.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new in3(this, w6dVar));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                du2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof um3)) {
                        this.Q.add(new in3(this, 14, (yxb) v3.get(i5)));
                    } else {
                        this.Q.add(new in3(this, 0, (yxb) v3.get(i5)));
                    }
                }
                du2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && zm3Var.Q3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= v3.size()) {
                        break;
                    }
                    if (!(v3.get(i18) instanceof kyb)) {
                        z6 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z5) {
                this.Y = true;
                ArrayList arrayList11 = this.Q;
                if (requestPeerType != null) {
                    du2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new in3(this, F(), 0));
                }
                du2.r(this, 8, this.Q);
                du2.r(this, 7, this.Q);
                du2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            du2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new in3(this, F(), 0));
                        }
                        du2.r(this, 8, this.Q);
                        du2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new in3(this, 0, (yxb) v3.get(i19)));
                            i19++;
                        }
                        du2.r(this, 8, arrayList2);
                        du2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new in3(this, (rxb) this.d.get(i20)));
                        i20++;
                    }
                    du2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        du2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        du2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof um3)) {
                                this.Q.add(new in3(this, 14, (yxb) v3.get(i21)));
                            } else {
                                this.Q.add(new in3(this, 0, (yxb) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!gj7.w1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    du2.r(this, 1, this.Q);
                                }
                                du2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                du2.r(this, 11, this.Q);
                            }
                            du2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            du2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new in3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            in3 in3Var = (in3) this.Q.get(i23);
                            if (in3Var.a == 0 && (yxbVar2 = in3Var.c) != null && w1.C2(yxbVar2.id)) {
                                this.Q.remove(i23);
                                i23--;
                            }
                            i23++;
                        }
                        return;
                    }
                    return;
                }
                if (this.H) {
                    int size8 = gj7.w1(i3).s.size();
                    du2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new in3(this, (flc) gj7.w1(i3).s.get(i24)));
                        i24++;
                    }
                    du2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        du2.r(this, 7, this.Q);
                        du2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        du2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            du2.r(this, 12, this.Q);
            if (this.n) {
                du2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && zm3Var.V0 != j) {
            du2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    yxbVar3 = null;
                    break;
                } else {
                    if (((yxb) v3.get(i26)).id == zm3Var.V0) {
                        yxbVar3 = (yxb) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (yxbVar3 == null) {
                yxbVar3 = new iyb();
                yxbVar3.id = zm3Var.V0;
            }
            z2 = false;
            this.Q.add(new in3(this, 0, yxbVar3));
            du2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            w1.F(I.a, false);
            ji7 ji7Var2 = (ji7) w1.i0.get(I.a);
            if (ji7Var2 == null) {
            }
            if (w6dVar != null) {
                this.I = z;
                this.Q.add(new in3(this, w6dVar));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            du2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        w1.F(I.a, false);
        ji7 ji7Var22 = (ji7) w1.i0.get(I.a);
        if (ji7Var22 == null) {
        }
        if (w6dVar != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i5 < v3.size()) {
        }
        du2.r(this, 10, this.Q);
    }

    public final void S(bl3 bl3Var) {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        arrayList.addAll(this.Q);
        R();
        ArrayList arrayList2 = new ArrayList(this.Q);
        ArrayList arrayList3 = this.R;
        this.Q = arrayList3;
        s62 s62Var = new s62(this, arrayList2, (byte) 1);
        arrayList3.size();
        wo2 b = s2f.b(s62Var, true);
        this.d0 = false;
        if (bl3Var != null) {
            bl3Var.run();
        }
        this.Q = arrayList2;
        b.c(this);
    }

    @Override // of9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // of9
    public final long c(int i) {
        return ((in3) this.Q.get(i)).k;
    }

    @Override // of9
    public final int d(int i) {
        return ((in3) this.Q.get(i)).a;
    }

    @Override // of9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // ti3
    public final void k(xi3 xi3Var) {
        int i = this.J;
        gj7.w1(i);
        if (gj7.w1(i).S1().J(xi3Var.getDialogId())) {
            zm3 zm3Var = this.V;
            zm3Var.getOrCreateStoryViewer().getClass();
            zm3Var.getOrCreateStoryViewer().H(zm3Var.getParentActivity(), xi3Var.getDialogId(), leb.a((kf9) xi3Var.getParent()));
        }
    }

    @Override // ti3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // ti3
    public final void r() {
        deb S1 = gj7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, fj3.n(((nic) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fj3.n(((nic) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new leb(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        tub tubVar;
        String str;
        tub tubVar2;
        String str2;
        String H;
        tub O0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        int i5 = this.J;
        zm3 zm3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            yxb yxbVar = (yxb) J(i);
            Object J = J(i + 1);
            yxb yxbVar2 = J instanceof yxb ? (yxb) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                t39 t39Var = (t39) view;
                long dialogId = t39Var.getDialogId();
                if (yxbVar.id != 0) {
                    tubVar = gj7.w1(i5).O0(Long.valueOf(-yxbVar.id));
                    if (tubVar != null && tubVar.migrated_to != null && (O0 = gj7.w1(i5).O0(Long.valueOf(tubVar.migrated_to.channel_id))) != null) {
                        tubVar = O0;
                    }
                } else {
                    tubVar = null;
                }
                if (tubVar != null) {
                    String str4 = tubVar.title;
                    if (!pe2.T(tubVar) || tubVar.megagroup) {
                        int i7 = tubVar.participants_count;
                        H = i7 != 0 ? ki6.H(',', "Members", i7) : tubVar.has_geo ? ki6.M0(2131748281, null) : !pe2.t0(tubVar) ? ki6.M0(2131748280, null).toLowerCase() : ki6.M0(2131748277, null).toLowerCase();
                    } else {
                        int i8 = tubVar.participants_count;
                        H = i8 != 0 ? ki6.H(',', "Subscribers", i8) : !pe2.t0(tubVar) ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    tubVar2 = tubVar;
                } else {
                    qzc b2 = gj7.w1(i5).b2(Long.valueOf(yxbVar.id));
                    if (b2 != 0) {
                        String r = n6f.r(b2);
                        if (n6f.B(b2)) {
                            tubVar2 = b2;
                            str = "";
                        } else {
                            tubVar2 = b2;
                            str = b2.bot ? ki6.M0(2131753111, null) : ki6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        tubVar2 = null;
                        str2 = null;
                    }
                }
                t39Var.P = yxbVar2 != null;
                t39Var.w(tubVar2, null, str2, str, false, false);
                t39Var.v(arrayList.contains(Long.valueOf(t39Var.getDialogId())), dialogId == t39Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            xi3 xi3Var = (xi3) view;
            xi3Var.T0 = this.Z != 0 && pe2.d0(i5, yxbVar.id);
            xi3Var.w2 = false;
            xi3Var.x2 = false;
            if (this.h == 0 && nm.S1()) {
                xi3Var.setDialogSelected(yxbVar.id == this.s);
            }
            xi3Var.c0(arrayList.contains(Long.valueOf(yxbVar.id)), false);
            if (i == 1 && zm3Var.R0 && zm3Var.U0 != 0 && yxbVar.top_message == 0) {
                ni7 I = I();
                xi3Var.setCustomMessage((I == null || I.d()) ? ki6.M0(2131745823, null) : null);
            } else if (i == 1 && zm3Var.R0 && zm3Var.T0 != 0 && yxbVar.top_message == 0) {
                ni7 I2 = I();
                if (I2 == null || I2.d()) {
                    xi3Var.setCustomMessage(fj3.v(zm3Var.T0));
                } else {
                    xi3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && zm3Var.V0 != 0 && yxbVar.top_message == 0) {
                ni7 I3 = I();
                if (I3 == null || I3.d()) {
                    xi3Var.setCustomMessage(fj3.v(zm3Var.V0));
                } else {
                    xi3Var.setCustomMessage(null);
                }
            } else {
                xi3Var.setCustomMessage(null);
            }
            xi3Var.e0(yxbVar, this.h, this.r);
            if (xi3Var.getMeasuredHeight() > 0 && xi3Var.getMeasuredHeight() != xi3Var.C()) {
                xi3Var.requestLayout();
            }
            boolean z = xi3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                xi3Var.e = z2;
                xi3Var.requestLayout();
            }
            hn3 hn3Var = this.T;
            if (hn3Var != null && i < 10) {
                long j = yxbVar.id;
                ArrayList arrayList2 = hn3Var.d;
                if (!hn3Var.a.contains(Long.valueOf(j)) && !hn3Var.b.contains(Long.valueOf(j)) && !hn3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((dj3) view).setRecentMeUrl((flc) J(i));
        } else if (i4 == 5) {
            xn3 xn3Var = (xn3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            xhe xheVar = xn3Var.n;
            TextView textView = xn3Var.h;
            sa9 sa9Var = xn3Var.f;
            if (xn3Var.r != F) {
                xn3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = ki6.M0(2131747797, null);
                    textView.setText(ki6.M0(2131747799, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        sa9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(ki6.M0(2131750646, null));
                            str3 = ki6.M0(2131750645, null);
                        } else {
                            textView.setText(ki6.M0(2131750648, null));
                            str3 = ki6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        sa9Var.setAutoRepeat(true);
                        M0 = ki6.M0(2131750731, null);
                        textView.setText(ki6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        sa9Var.setAutoRepeat(false);
                        textView.setText(ki6.M0(2131750644, null));
                        str3 = ki6.M0(2131750643, null);
                    }
                    sa9Var.setVisibility(0);
                    if (xn3Var.r == 1) {
                        if (xn3Var.d) {
                            xn3Var.a = 1.0f;
                            String M02 = ki6.M0(2131747798, null);
                            if (nm.S1() && !nm.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            xheVar.a(M02, true, false);
                            xn3Var.requestLayout();
                        } else {
                            xn3Var.a(true);
                        }
                    }
                    if (xn3Var.s != i3) {
                        sa9Var.f(i3, 100, 100, null);
                        sa9Var.d();
                        xn3Var.s = i3;
                    }
                    if (nm.S1() && !nm.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    xheVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                sa9Var.setVisibility(0);
                if (xn3Var.r == 1) {
                }
                if (xn3Var.s != i3) {
                }
                if (nm.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                xheVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    xn3Var.setOnUtyanAnimationEndListener(new dn3(this, objArr == true ? 1 : 0));
                    xn3Var.setOnUtyanAnimationUpdateListener(new px(this, b));
                    if (!xn3Var.d && this.f == 0) {
                        zm3Var.b5(0.0f);
                        for (ym3 ym3Var : zm3Var.i0) {
                            ((tb6) ym3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                xn3Var.a(false);
                            }
                        } else if (xn3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = xn3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            xn3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(xn3Var.a, 0.0f).setDuration(250L);
                            xn3Var.e = duration;
                            duration.setInterpolator(sw3.d);
                            xn3Var.e.addUpdateListener(new vn3(xn3Var, (byte) 1));
                            xn3Var.e.addListener(new wn3(xn3Var, (byte) 0));
                            xn3Var.e.start();
                        }
                    } else if (!xn3Var.d) {
                        xn3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((y5f) view).e((qzc) J(i), null, null, false);
        } else if (i4 == 7) {
            zl5 zl5Var = (zl5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                zl5Var.setText(ki6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742172, null));
            } else if (i == 0) {
                zl5Var.setText(ki6.M0(2131748891, null));
            } else {
                zl5Var.setText(ki6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        zl5 zl5Var2 = (zl5) view;
                        zl5Var2.setTextSize(14.0f);
                        if (zl5Var2.getTextView() != null) {
                            cke.X(zl5Var2.getTextView(), aje.s6, null);
                        } else {
                            zl5Var2.setTextColor(aje.v0(null, aje.s6, false));
                        }
                        cke.h(aje.Y6, null, zl5Var2);
                        byte b3 = ((um3) J(i)).a;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    zl5Var2.setText(ki6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                zl5Var2.setText(ki6.M0(2131747938, null));
                                break;
                            }
                        } else {
                            zl5Var2.setText(ki6.M0(2131747939, null));
                            break;
                        }
                        break;
                    case 15:
                        ((fk9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((ho3) view).set(requestPeerType);
                        break;
                    case 17:
                        yn3 yn3Var = (yn3) view;
                        w6d w6dVar = ((in3) this.Q.get(i)).i;
                        if (w6dVar != null) {
                            int size = w6dVar.missing_peers.size();
                            yn3Var.b(nm.S2(ki6.G(size, "FolderUpdatesTitle", new Object[0]), aje.C6, 0, null, null), ki6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                id5 id5Var = (id5) view;
                                if (zm3Var.R0) {
                                    if (i == 0) {
                                        id5Var.setText(ki6.M0(zm3Var.U0 != 0 ? 2131745824 : 2131745822, null));
                                        break;
                                    } else {
                                        id5Var.setText(ki6.M0(2131745821, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        id5Var.setText(ki6.M0(2131750504, null));
                                        break;
                                    } else {
                                        id5Var.setText(ki6.M0(2131745821, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                xi3 xi3Var2 = (xi3) view;
                                si3 si3Var = new si3();
                                si3Var.a = ki6.M0(2131744224, null);
                                si3Var.b = ki6.M0(2131744225, null);
                                xi3Var2.w2 = false;
                                xi3Var2.x2 = false;
                                xi3Var2.setDialog(si3Var);
                                if (xi3Var2.getMeasuredHeight() > 0 && xi3Var2.getMeasuredHeight() != xi3Var2.C()) {
                                    xi3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((zl5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                xi3 xi3Var3 = (xi3) view;
                                if (J2 instanceof tub) {
                                    tub tubVar3 = (tub) J2;
                                    xi3Var3.T0 = pe2.e0(i5, tubVar3);
                                    xi3Var3.setCustomMessageWithoutRebuild(ki6.G(tubVar3.participants_count, "Members", new Object[0]));
                                    xi3Var3.d0(-tubVar3.id, null, 0, false, false);
                                    break;
                                } else {
                                    qzc qzcVar = (qzc) J2;
                                    xi3Var3.T0 = pe2.f0(i5, qzcVar);
                                    xi3Var3.setCustomMessageWithoutRebuild(ki6.M0(2131753111, null));
                                    xi3Var3.d0(qzcVar.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof tfe)) {
                    return;
                }
                tfe tfeVar = (tfe) view;
                int i13 = aje.k6;
                tfeVar.g(i13, i13);
                if (requestPeerType == null) {
                    tfeVar.o(R.drawable.msg_groups_create, ki6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    tfeVar.o(R.drawable.msg_channel_create, ki6.M0(2131751675, null), true);
                } else {
                    tfeVar.o(R.drawable.msg_groups_create, ki6.M0(2131751669, null), true);
                }
                tfeVar.H = true;
                tfeVar.setOffsetFromImage(75);
            }
        } else {
            jge jgeVar = (jge) view;
            jgeVar.setText(ki6.M0(2131743716, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            kd6 textView2 = jgeVar.getTextView();
            if (textView2 != null) {
                cke.x(textView2, this.S, aje.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(nm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, zm3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // ti3
    public final void u(xi3 xi3Var) {
        this.V.k5(xi3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [g82] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kp4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, xi3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, zl5] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        View view;
        ?? kp4Var;
        View view2;
        zm3 zm3Var = this.V;
        byte b = 13;
        long j = this.Z;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    wieVar = null;
                    view = new t39(context, null);
                } else {
                    wieVar = null;
                    ?? xi3Var = new xi3(zm3Var, this.c, false, this.J, null);
                    if (O()) {
                        en3 en3Var = new en3(this, b2);
                        xi3Var.M1 = true;
                        xi3Var.N1 = en3Var;
                    }
                    xi3Var.setArchivedPullAnimation(this.P);
                    xi3Var.setPreloader(this.T);
                    xi3Var.setDialogCellDelegate(this);
                    xi3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        xi3Var.J = new tma(xi3Var.getContext(), xi3Var, false, R.drawable.forward_to_stories, xi3Var.N4);
                        xi3Var.I = true;
                    }
                    if (j != 0) {
                        xi3Var.R0 = true;
                    }
                    view = xi3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    cke.h(aje.X5, wieVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                kp4Var = new kp4(context, null);
                kp4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                kp4Var.setViewType(r2);
                if (r2 == 18) {
                    kp4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    kp4Var.setItemsCount((int) ((nm.q.y * 0.5f) / nm.M(64.0f)));
                }
                view2 = kp4Var;
                break;
            case 2:
                ?? zl5Var = new zl5(context);
                zl5Var.setText(ki6.M0(2131745924, null));
                TextView textView = new TextView(context);
                du2.t(textView, 1, 15.0f);
                vs8.y(textView, aje.F6, null, null, 2131745923);
                byte b3 = 3;
                textView.setGravity((ki6.a0 ? 3 : 5) | 16);
                zl5Var.addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new th3(this, b3));
                view2 = zl5Var;
                break;
            case 3:
                ViewGroup a6Var = new a6(context, b);
                cke.h(aje.U6, null, a6Var);
                View view3 = new View(context);
                cke.Z(view3, context, R.drawable.greydivider, aje.V6);
                a6Var.addView(view3, nqh.c(-1.0f, -1));
                view2 = a6Var;
                break;
            case 4:
                dj3 dj3Var = new dj3(context);
                ImageReceiver imageReceiver = new ImageReceiver(dj3Var);
                dj3Var.f = imageReceiver;
                dj3Var.h = new sd0((wie) null);
                dj3Var.w = nm.M(40.0f);
                dj3Var.I = nm.M(10.0f);
                dj3Var.K = b6f.w0;
                aje.Q(context);
                imageReceiver.o0(nm.M(26.0f));
                view2 = dj3Var;
                break;
            case 5:
                view2 = new xn3(context);
                break;
            case 6:
                view2 = new y5f(context, 8, 0, false);
                break;
            case 7:
                View zl5Var2 = new zl5(context);
                view2 = zl5Var2;
                if (!zm3Var.R0) {
                    zl5Var2.setPadding(0, 0, 0, nm.M(12.0f));
                    view2 = zl5Var2;
                    break;
                }
                break;
            case 8:
                View ykaVar = new yka(context, (g59) null);
                Drawable Y0 = aje.Y0(context, R.drawable.greydivider, aje.V6);
                vo2 vo2Var = new vo2(new ColorDrawable(aje.v0(null, aje.U6, false)), Y0);
                vo2Var.x = true;
                ykaVar.setBackgroundDrawable(vo2Var);
                E(ykaVar, Y0);
                view2 = ykaVar;
                break;
            case 9:
            case 12:
            default:
                View tfeVar = new tfe(context);
                view2 = tfeVar;
                if (this.h == 15) {
                    cke.h(aje.X5, null, tfeVar);
                    view2 = tfeVar;
                    break;
                }
                break;
            case 10:
                view2 = new jn3(this, context);
                break;
            case 11:
                View gn3Var = new gn3(this, context);
                Drawable Y02 = aje.Y0(context, R.drawable.greydivider, aje.V6);
                vo2 vo2Var2 = new vo2(new ColorDrawable(aje.v0(null, aje.U6, false)), Y02);
                vo2Var2.x = true;
                gn3Var.setBackgroundDrawable(vo2Var2);
                E(gn3Var, Y02);
                view2 = gn3Var;
                break;
            case 14:
                zl5 zl5Var3 = new zl5(this.c, aje.Z6, 16, 0, false, null);
                zl5Var3.setHeight(32);
                zl5Var3.setClickable(false);
                view2 = zl5Var3;
                break;
            case 15:
                fk9 fk9Var = new fk9(context);
                fk9Var.b = new ArrayList();
                fk9Var.setOrientation(1);
                cke.h(aje.U6, null, fk9Var);
                view2 = fk9Var;
                break;
            case 16:
                view2 = new fn3(this, context);
                break;
            case 17:
                view2 = new yn3(context);
                break;
            case 18:
                kp4Var = new g82(context, r2);
                view2 = kp4Var;
                break;
            case 19:
                ViewGroup jn3Var = new jn3(this, context);
                jn3Var.addView(new kt(this.c, this.J, null, new dn3(this, (byte) 1), null), nqh.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = jn3Var;
                break;
            case 20:
                view2 = new id5(context, null);
                break;
            case 22:
                view2 = new zl5(context);
                break;
            case 23:
                xi3 xi3Var2 = new xi3(zm3Var, this.c, false, this.J, null);
                if (j != 0) {
                    xi3Var2.R0 = true;
                    xi3Var2.S0 = true;
                }
                view2 = xi3Var2;
                break;
        }
        view2.setLayoutParams(new wf9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new ue9(view2);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            xi3Var.Z(this.L, false);
            xi3Var.c0(this.y.contains(Long.valueOf(xi3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(qzc qzcVar) {
    }

    public void o(xi3 xi3Var) {
    }

    public void v(xi3 xi3Var) {
    }
}
