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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class jq3 extends on9 implements ql3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public up3 O;
    public co3 P;
    public Drawable S;
    public final gq3 T;
    public boolean U;
    public final yp3 V;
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
        boolean z = z31.a;
    }

    public jq3(yp3 yp3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = yp3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = yp3Var.d3;
        if (i2 == 0) {
            gq3 gq3Var = new gq3();
            gq3Var.a = new HashSet();
            gq3Var.b = new HashSet();
            gq3Var.c = new HashSet();
            gq3Var.d = new ArrayList();
            gq3Var.e = new wd(gq3Var, (byte) 28);
            this.T = gq3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                hrd.x(view, drawable, fqd.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        int i = fqd.U6;
        df3 df3Var = new df3((byte) 24);
        df3 df3Var2 = new df3((byte) 25);
        int P = hrd.P(i, -1, 0, 0.0f, null);
        df3Var2.d(P, view);
        brd w = hrd.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = df3Var;
        w.o = df3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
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
                    return (i == 0 || wp7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return wp7.w1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((hq3) this.Q.get(i)).c != null && ((hq3) this.Q.get(i)).c.id == j) {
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
            i = rw2.l(2, i, wp7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final cp7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return wp7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        hq3 hq3Var = (hq3) this.Q.get(i);
        String str = hq3Var.l;
        TLRPC.TL_contact tL_contact = hq3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = hq3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = hq3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = hq3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return wp7.w1(this.J).b2(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = hq3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(pn9 pn9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < pn9Var.getChildCount(); i++) {
            if (pn9Var.getChildAt(i) instanceof ul3) {
                ((ul3) pn9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < pn9Var.getCachedChildCount(); i2++) {
            if (pn9Var.S(i2) instanceof ul3) {
                ((ul3) pn9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < pn9Var.getHiddenChildCount(); i3++) {
            if (pn9Var.Z(i3) instanceof ul3) {
                ((ul3) pn9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < pn9Var.getAttachedScrapChildCount(); i4++) {
            if (pn9Var.R(i4) instanceof ul3) {
                ((ul3) pn9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new cz2(wp7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !wp7.w1(this.J).s.isEmpty();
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
        TLRPC.Dialog dialog;
        boolean z2;
        int i4;
        nhc nhcVar;
        TLRPC.RequestPeerType requestPeerType;
        int i5;
        ArrayList arrayList;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z3;
        TLRPC.Dialog dialog2;
        int i7;
        boolean z4;
        int i8;
        TLRPC.Dialog dialog3;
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
            e4f v = wp7.w1(i10).v(j2);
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
                    M0 = oo6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = oo6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = oo6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = oo6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new hq3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        bp7 bp7Var = (bp7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = bp7Var.d;
                        if (dialog4 != null) {
                            this.Q.add(new hq3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = bp7Var.b;
                            if (chat != null) {
                                this.Q.add(new hq3(this, chat));
                            } else {
                                TLRPC.User user = bp7Var.c;
                                if (user != null) {
                                    this.Q.add(new hq3(this, user));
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
        wp7 w1 = wp7.w1(i10);
        int i14 = this.r;
        yp3 yp3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = yp3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && yp3Var.N3()) {
            rw2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (w1.F0() > 10 || !a03.r(i10).n || a03.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(a03.r(i10).i0);
            i = i9;
            long j3 = aee.h(i10).n;
            int size5 = this.d.size();
            z = true;
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((TLRPC.TL_contact) arrayList4.get(i15)).user_id;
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
        cp7 I = I();
        if ((I == null || I.d()) && yp3Var.R0) {
            long j5 = yp3Var.U0;
            if (j5 == j) {
                j5 = yp3Var.T0;
            }
            rw2.r(this, 20, this.Q);
            int i17 = 0;
            while (true) {
                if (i17 >= v3.size()) {
                    i3 = i10;
                    dialog = null;
                    break;
                }
                i3 = i10;
                if (((TLRPC.Dialog) v3.get(i17)).id == j5) {
                    dialog = (TLRPC.Dialog) v3.get(i17);
                    break;
                } else {
                    i17++;
                    i10 = i3;
                }
            }
            if (dialog == null) {
                dialog = new TLRPC.TL_dialog();
                dialog.id = j5;
            }
            this.Q.add(new hq3(this, 0, dialog));
            rw2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                w1.F(I.a, false);
                yo7 yo7Var = (yo7) w1.i0.get(I.a);
                nhcVar = yo7Var == null ? null : yo7Var.c;
                if (nhcVar != null && nhcVar.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new hq3(this, nhcVar));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                rw2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof tp3)) {
                        this.Q.add(new hq3(this, 14, (TLRPC.Dialog) v3.get(i5)));
                    } else {
                        this.Q.add(new hq3(this, 0, (TLRPC.Dialog) v3.get(i5)));
                    }
                }
                rw2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && yp3Var.Q3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= v3.size()) {
                        break;
                    }
                    if (!(v3.get(i18) instanceof TLRPC.TL_dialogFolder)) {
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
                    rw2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new hq3(this, F(), 0));
                }
                rw2.r(this, 8, this.Q);
                rw2.r(this, 7, this.Q);
                rw2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            rw2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new hq3(this, F(), 0));
                        }
                        rw2.r(this, 8, this.Q);
                        rw2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new hq3(this, 0, (TLRPC.Dialog) v3.get(i19)));
                            i19++;
                        }
                        rw2.r(this, 8, arrayList2);
                        rw2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new hq3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    rw2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        rw2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        rw2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof tp3)) {
                                this.Q.add(new hq3(this, 14, (TLRPC.Dialog) v3.get(i21)));
                            } else {
                                this.Q.add(new hq3(this, 0, (TLRPC.Dialog) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!wp7.w1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    rw2.r(this, 1, this.Q);
                                }
                                rw2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                rw2.r(this, 11, this.Q);
                            }
                            rw2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            rw2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new hq3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            hq3 hq3Var = (hq3) this.Q.get(i23);
                            if (hq3Var.a == 0 && (dialog2 = hq3Var.c) != null && w1.C2(dialog2.id)) {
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
                    int size8 = wp7.w1(i3).s.size();
                    rw2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new hq3(this, (TLRPC.RecentMeUrl) wp7.w1(i3).s.get(i24)));
                        i24++;
                    }
                    rw2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        rw2.r(this, 7, this.Q);
                        rw2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        rw2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            rw2.r(this, 12, this.Q);
            if (this.n) {
                rw2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && yp3Var.V0 != j) {
            rw2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) v3.get(i26)).id == yp3Var.V0) {
                        dialog3 = (TLRPC.Dialog) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = yp3Var.V0;
            }
            z2 = false;
            this.Q.add(new hq3(this, 0, dialog3));
            rw2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            w1.F(I.a, false);
            yo7 yo7Var2 = (yo7) w1.i0.get(I.a);
            if (yo7Var2 == null) {
            }
            if (nhcVar != null) {
                this.I = z;
                this.Q.add(new hq3(this, nhcVar));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            rw2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        w1.F(I.a, false);
        yo7 yo7Var22 = (yo7) w1.i0.get(I.a);
        if (yo7Var22 == null) {
        }
        if (nhcVar != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i5 < v3.size()) {
        }
        rw2.r(this, 10, this.Q);
    }

    public final void S(yn3 yn3Var) {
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
        r82 r82Var = new r82(this, arrayList2, (byte) 1);
        arrayList3.size();
        kr2 b = oae.b(r82Var, true);
        this.d0 = false;
        if (yn3Var != null) {
            yn3Var.run();
        }
        this.Q = arrayList2;
        b.c(this);
    }

    @Override // un9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // un9
    public final long c(int i) {
        return ((hq3) this.Q.get(i)).k;
    }

    @Override // un9
    public final int d(int i) {
        return ((hq3) this.Q.get(i)).a;
    }

    @Override // un9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // ql3
    public final void k(ul3 ul3Var) {
        int i = this.J;
        wp7.w1(i);
        if (wp7.w1(i).S1().J(ul3Var.getDialogId())) {
            yp3 yp3Var = this.V;
            yp3Var.getOrCreateStoryViewer().getClass();
            yp3Var.getOrCreateStoryViewer().H(yp3Var.getParentActivity(), ul3Var.getDialogId(), vob.a((pn9) ul3Var.getParent()));
        }
    }

    @Override // ql3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // ql3
    public final void r() {
        nob S1 = wp7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, cm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = cm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new vob(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Chat chat;
        String str;
        TLRPC.Chat chat2;
        String str2;
        String H;
        TLRPC.Chat O0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        int i5 = this.J;
        yp3 yp3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                qb9 qb9Var = (qb9) view;
                long dialogId = qb9Var.getDialogId();
                if (dialog.id != 0) {
                    chat = wp7.w1(i5).O0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (O0 = wp7.w1(i5).O0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = O0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!xg2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? oo6.H(',', "Members", i7) : chat.has_geo ? oo6.M0(2131748281, null) : !xg2.t0(chat) ? oo6.M0(2131748280, null).toLowerCase() : oo6.M0(2131748277, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? oo6.H(',', "Subscribers", i8) : !xg2.t0(chat) ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(dialog.id));
                    if (b2 != 0) {
                        String r = nee.r(b2);
                        if (nee.B(b2)) {
                            chat2 = b2;
                            str = "";
                        } else {
                            chat2 = b2;
                            str = b2.bot ? oo6.M0(2131753111, null) : oo6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                qb9Var.P = dialog2 != null;
                qb9Var.t(chat2, null, str2, str, false, false);
                qb9Var.s(arrayList.contains(Long.valueOf(qb9Var.getDialogId())), dialogId == qb9Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            ul3 ul3Var = (ul3) view;
            ul3Var.T0 = this.Z != 0 && xg2.d0(i5, dialog.id);
            ul3Var.w2 = false;
            ul3Var.x2 = false;
            if (this.h == 0 && an.S1()) {
                ul3Var.setDialogSelected(dialog.id == this.s);
            }
            ul3Var.a0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && yp3Var.R0 && yp3Var.U0 != 0 && dialog.top_message == 0) {
                cp7 I = I();
                ul3Var.setCustomMessage((I == null || I.d()) ? oo6.M0(2131745823, null) : null);
            } else if (i == 1 && yp3Var.R0 && yp3Var.T0 != 0 && dialog.top_message == 0) {
                cp7 I2 = I();
                if (I2 == null || I2.d()) {
                    ul3Var.setCustomMessage(cm3.v(yp3Var.T0));
                } else {
                    ul3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && yp3Var.V0 != 0 && dialog.top_message == 0) {
                cp7 I3 = I();
                if (I3 == null || I3.d()) {
                    ul3Var.setCustomMessage(cm3.v(yp3Var.V0));
                } else {
                    ul3Var.setCustomMessage(null);
                }
            } else {
                ul3Var.setCustomMessage(null);
            }
            ul3Var.c0(dialog, this.h, this.r);
            if (ul3Var.getMeasuredHeight() > 0 && ul3Var.getMeasuredHeight() != ul3Var.A()) {
                ul3Var.requestLayout();
            }
            boolean z = ul3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                ul3Var.e = z2;
                ul3Var.requestLayout();
            }
            gq3 gq3Var = this.T;
            if (gq3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = gq3Var.d;
                if (!gq3Var.a.contains(Long.valueOf(j)) && !gq3Var.b.contains(Long.valueOf(j)) && !gq3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((am3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            wq3 wq3Var = (wq3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            cpd cpdVar = wq3Var.n;
            TextView textView = wq3Var.h;
            ti9 ti9Var = wq3Var.f;
            if (wq3Var.r != F) {
                wq3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = oo6.M0(2131747797, null);
                    textView.setText(oo6.M0(2131747799, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        ti9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(oo6.M0(2131750646, null));
                            str3 = oo6.M0(2131750645, null);
                        } else {
                            textView.setText(oo6.M0(2131750648, null));
                            str3 = oo6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        ti9Var.setAutoRepeat(true);
                        M0 = oo6.M0(2131750731, null);
                        textView.setText(oo6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        ti9Var.setAutoRepeat(false);
                        textView.setText(oo6.M0(2131750644, null));
                        str3 = oo6.M0(2131750643, null);
                    }
                    ti9Var.setVisibility(0);
                    if (wq3Var.r == 1) {
                        if (wq3Var.d) {
                            wq3Var.a = 1.0f;
                            String M02 = oo6.M0(2131747798, null);
                            if (an.S1() && !an.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            cpdVar.a(M02, true, false);
                            wq3Var.requestLayout();
                        } else {
                            wq3Var.a(true);
                        }
                    }
                    if (wq3Var.s != i3) {
                        ti9Var.f(i3, 100, 100, null);
                        ti9Var.d();
                        wq3Var.s = i3;
                    }
                    if (an.S1() && !an.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    cpdVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                ti9Var.setVisibility(0);
                if (wq3Var.r == 1) {
                }
                if (wq3Var.s != i3) {
                }
                if (an.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                cpdVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    wq3Var.setOnUtyanAnimationEndListener(new cq3(this, objArr == true ? 1 : 0));
                    wq3Var.setOnUtyanAnimationUpdateListener(new ey(this, b));
                    if (!wq3Var.d && this.f == 0) {
                        yp3Var.b5(0.0f);
                        for (xp3 xp3Var : yp3Var.i0) {
                            ((vh6) xp3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                wq3Var.a(false);
                            }
                        } else if (wq3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = wq3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            wq3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(wq3Var.a, 0.0f).setDuration(250L);
                            wq3Var.e = duration;
                            duration.setInterpolator(sz3.d);
                            wq3Var.e.addUpdateListener(new uq3(wq3Var, (byte) 1));
                            wq3Var.e.addListener(new vq3(wq3Var, (byte) 0));
                            wq3Var.e.start();
                        }
                    } else if (!wq3Var.d) {
                        wq3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((xde) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            mr5 mr5Var = (mr5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                mr5Var.setText(oo6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742172, null));
            } else if (i == 0) {
                mr5Var.setText(oo6.M0(2131748891, null));
            } else {
                mr5Var.setText(oo6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        mr5 mr5Var2 = (mr5) view;
                        mr5Var2.setTextSize(14.0f);
                        if (mr5Var2.getTextView() != null) {
                            hrd.X(mr5Var2.getTextView(), fqd.s6, null);
                        } else {
                            mr5Var2.setTextColor(fqd.v0(null, fqd.s6, false));
                        }
                        hrd.h(fqd.Y6, null, mr5Var2);
                        byte b3 = ((tp3) J(i)).a;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    mr5Var2.setText(oo6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                mr5Var2.setText(oo6.M0(2131747938, null));
                                break;
                            }
                        } else {
                            mr5Var2.setText(oo6.M0(2131747939, null));
                            break;
                        }
                        break;
                    case 15:
                        ((ks9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((gr3) view).set(requestPeerType);
                        break;
                    case 17:
                        xq3 xq3Var = (xq3) view;
                        nhc nhcVar = ((hq3) this.Q.get(i)).i;
                        if (nhcVar != null) {
                            int size = nhcVar.missing_peers.size();
                            xq3Var.b(an.S2(oo6.G(size, "FolderUpdatesTitle", new Object[0]), fqd.C6, 0, null, null), oo6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                kh5 kh5Var = (kh5) view;
                                if (yp3Var.R0) {
                                    if (i == 0) {
                                        kh5Var.setText(oo6.M0(yp3Var.U0 != 0 ? 2131745824 : 2131745822, null));
                                        break;
                                    } else {
                                        kh5Var.setText(oo6.M0(2131745821, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        kh5Var.setText(oo6.M0(2131750504, null));
                                        break;
                                    } else {
                                        kh5Var.setText(oo6.M0(2131745821, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                ul3 ul3Var2 = (ul3) view;
                                pl3 pl3Var = new pl3();
                                pl3Var.a = oo6.M0(2131744224, null);
                                pl3Var.b = oo6.M0(2131744225, null);
                                ul3Var2.w2 = false;
                                ul3Var2.x2 = false;
                                ul3Var2.setDialog(pl3Var);
                                if (ul3Var2.getMeasuredHeight() > 0 && ul3Var2.getMeasuredHeight() != ul3Var2.A()) {
                                    ul3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((mr5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                ul3 ul3Var3 = (ul3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    ul3Var3.T0 = xg2.e0(i5, chat3);
                                    ul3Var3.setCustomMessageWithoutRebuild(oo6.G(chat3.participants_count, "Members", new Object[0]));
                                    ul3Var3.b0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    ul3Var3.T0 = xg2.f0(i5, user);
                                    ul3Var3.setCustomMessageWithoutRebuild(oo6.M0(2131753111, null));
                                    ul3Var3.b0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof ymd)) {
                    return;
                }
                ymd ymdVar = (ymd) view;
                int i13 = fqd.k6;
                ymdVar.g(i13, i13);
                if (requestPeerType == null) {
                    ymdVar.o(R.drawable.msg_groups_create, oo6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    ymdVar.o(R.drawable.msg_channel_create, oo6.M0(2131751675, null), true);
                } else {
                    ymdVar.o(R.drawable.msg_groups_create, oo6.M0(2131751669, null), true);
                }
                ymdVar.H = true;
                ymdVar.setOffsetFromImage(75);
            }
        } else {
            ond ondVar = (ond) view;
            ondVar.setText(oo6.M0(2131743716, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            nj6 textView2 = ondVar.getTextView();
            if (textView2 != null) {
                hrd.x(textView2, this.S, fqd.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(an.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, yp3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // ql3
    public final void u(ul3 ul3Var) {
        this.V.k5(ul3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [fa2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ht4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, ul3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, mr5] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        View view;
        ?? ht4Var;
        View view2;
        yp3 yp3Var = this.V;
        long j = this.Z;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    bqdVar = null;
                    view = new qb9(context, null);
                } else {
                    bqdVar = null;
                    ?? ul3Var = new ul3(yp3Var, this.c, false, this.J, null);
                    if (O()) {
                        dq3 dq3Var = new dq3(this, b);
                        ul3Var.M1 = true;
                        ul3Var.N1 = dq3Var;
                    }
                    ul3Var.setArchivedPullAnimation(this.P);
                    ul3Var.setPreloader(this.T);
                    ul3Var.setDialogCellDelegate(this);
                    ul3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        ul3Var.J = new dwa(ul3Var.getContext(), ul3Var, false, R.drawable.forward_to_stories, ul3Var.N4);
                        ul3Var.I = true;
                    }
                    if (j != 0) {
                        ul3Var.R0 = true;
                    }
                    view = ul3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    hrd.h(fqd.X5, bqdVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                ht4Var = new ht4(context, null);
                ht4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                ht4Var.setViewType(r2);
                if (r2 == 18) {
                    ht4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    ht4Var.setItemsCount((int) ((an.q.y * 0.5f) / an.M(64.0f)));
                }
                view2 = ht4Var;
                break;
            case 2:
                ?? mr5Var = new mr5(context);
                mr5Var.setText(oo6.M0(2131745924, null));
                TextView textView = new TextView(context);
                rw2.t(textView, 1, 15.0f);
                g09.y(textView, fqd.F6, null, null, 2131745923);
                byte b3 = 3;
                textView.setGravity((oo6.a0 ? 3 : 5) | 16);
                mr5Var.addView(textView, hyg.d(-1, -1.0f, (oo6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new ok3(this, b3));
                view2 = mr5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 12);
                hrd.h(fqd.U6, null, b6Var);
                View view3 = new View(context);
                hrd.Z(view3, context, R.drawable.greydivider, fqd.V6);
                b6Var.addView(view3, hyg.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                am3 am3Var = new am3(context);
                ImageReceiver imageReceiver = new ImageReceiver(am3Var);
                am3Var.f = imageReceiver;
                am3Var.h = new je0((bqd) null);
                am3Var.w = an.M(40.0f);
                am3Var.I = an.M(10.0f);
                am3Var.K = aee.w0;
                fqd.Q(context);
                imageReceiver.p0(an.M(26.0f));
                view2 = am3Var;
                break;
            case 5:
                view2 = new wq3(context);
                break;
            case 6:
                view2 = new xde(context, 8, 0, false);
                break;
            case 7:
                View mr5Var2 = new mr5(context);
                view2 = mr5Var2;
                if (!yp3Var.R0) {
                    mr5Var2.setPadding(0, 0, 0, an.M(12.0f));
                    view2 = mr5Var2;
                    break;
                }
                break;
            case 8:
                View iuaVar = new iua(context, (dd9) null);
                Drawable Y0 = fqd.Y0(context, R.drawable.greydivider, fqd.V6);
                jr2 jr2Var = new jr2(new ColorDrawable(fqd.v0(null, fqd.U6, false)), Y0);
                jr2Var.x = true;
                iuaVar.setBackgroundDrawable(jr2Var);
                E(iuaVar, Y0);
                view2 = iuaVar;
                break;
            case 9:
            case 12:
            default:
                View ymdVar = new ymd(context);
                view2 = ymdVar;
                if (this.h == 15) {
                    hrd.h(fqd.X5, null, ymdVar);
                    view2 = ymdVar;
                    break;
                }
                break;
            case 10:
                view2 = new iq3(this, context);
                break;
            case 11:
                View fq3Var = new fq3(this, context);
                Drawable Y02 = fqd.Y0(context, R.drawable.greydivider, fqd.V6);
                jr2 jr2Var2 = new jr2(new ColorDrawable(fqd.v0(null, fqd.U6, false)), Y02);
                jr2Var2.x = true;
                fq3Var.setBackgroundDrawable(jr2Var2);
                E(fq3Var, Y02);
                view2 = fq3Var;
                break;
            case 14:
                mr5 mr5Var3 = new mr5(this.c, fqd.Z6, 16, 0, false, null);
                mr5Var3.setHeight(32);
                mr5Var3.setClickable(false);
                view2 = mr5Var3;
                break;
            case 15:
                ks9 ks9Var = new ks9(context);
                ks9Var.b = new ArrayList();
                ks9Var.setOrientation(1);
                hrd.h(fqd.U6, null, ks9Var);
                view2 = ks9Var;
                break;
            case 16:
                view2 = new eq3(this, context);
                break;
            case 17:
                view2 = new xq3(context);
                break;
            case 18:
                ht4Var = new fa2(context, r2);
                view2 = ht4Var;
                break;
            case 19:
                ViewGroup iq3Var = new iq3(this, context);
                iq3Var.addView(new xt(this.c, this.J, null, new cq3(this, b2), null), hyg.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = iq3Var;
                break;
            case 20:
                view2 = new kh5(context, null);
                break;
            case 22:
                view2 = new mr5(context);
                break;
            case 23:
                ul3 ul3Var2 = new ul3(yp3Var, this.c, false, this.J, null);
                if (j != 0) {
                    ul3Var2.R0 = true;
                    ul3Var2.S0 = true;
                }
                view2 = ul3Var2;
                break;
        }
        view2.setLayoutParams(new co9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new zm9(view2);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof ul3) {
            ul3 ul3Var = (ul3) view;
            ul3Var.Y(this.L, false);
            ul3Var.a0(this.y.contains(Long.valueOf(ul3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ul3 ul3Var) {
    }

    public void v(ul3 ul3Var) {
    }
}
