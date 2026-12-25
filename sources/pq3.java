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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class pq3 extends tn9 implements wl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public aq3 O;
    public io3 P;
    public Drawable S;
    public final mq3 T;
    public boolean U;
    public final eq3 V;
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
        boolean z = e41.a;
    }

    public pq3(eq3 eq3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = eq3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = eq3Var.d3;
        if (i2 == 0) {
            mq3 mq3Var = new mq3();
            mq3Var.a = new HashSet();
            mq3Var.b = new HashSet();
            mq3Var.c = new HashSet();
            mq3Var.d = new ArrayList();
            mq3Var.e = new wd(mq3Var, (byte) 29);
            this.T = mq3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                f8c.x(view, drawable, d7c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        int i = d7c.U6;
        kf3 kf3Var = new kf3((byte) 24);
        kf3 kf3Var2 = new kf3((byte) 25);
        int P = f8c.P(i, -1, 0, 0.0f, null);
        kf3Var2.a(P, view);
        z7c w = f8c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = kf3Var;
        w.o = kf3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
                    return (i == 0 || cq7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return cq7.w1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((nq3) this.Q.get(i)).c != null && ((nq3) this.Q.get(i)).c.id == j) {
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
            i = yw2.l(2, i, cq7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ip7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return cq7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        nq3 nq3Var = (nq3) this.Q.get(i);
        String str = nq3Var.l;
        TLRPC.TL_contact tL_contact = nq3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = nq3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = nq3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = nq3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return cq7.w1(this.J).b2(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = nq3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(un9 un9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < un9Var.getChildCount(); i++) {
            if (un9Var.getChildAt(i) instanceof am3) {
                ((am3) un9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < un9Var.getCachedChildCount(); i2++) {
            if (un9Var.S(i2) instanceof am3) {
                ((am3) un9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < un9Var.getHiddenChildCount(); i3++) {
            if (un9Var.Z(i3) instanceof am3) {
                ((am3) un9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < un9Var.getAttachedScrapChildCount(); i4++) {
            if (un9Var.R(i4) instanceof am3) {
                ((am3) un9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new jz2(cq7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !cq7.w1(this.J).s.isEmpty();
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
        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates;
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
            qqa v = cq7.w1(i10).v(j2);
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
                    M0 = uo6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = uo6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = uo6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = uo6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new nq3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        hp7 hp7Var = (hp7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = hp7Var.d;
                        if (dialog4 != null) {
                            this.Q.add(new nq3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = hp7Var.b;
                            if (chat != null) {
                                this.Q.add(new nq3(this, chat));
                            } else {
                                TLRPC.User user = hp7Var.c;
                                if (user != null) {
                                    this.Q.add(new nq3(this, user));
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
        cq7 w1 = cq7.w1(i10);
        int i14 = this.r;
        eq3 eq3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = eq3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && eq3Var.N3()) {
            yw2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (w1.F0() > 10 || !h03.r(i10).n || h03.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(h03.r(i10).i0);
            i = i9;
            long j3 = yuc.h(i10).n;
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
        ip7 I = I();
        if ((I == null || I.d()) && eq3Var.R0) {
            long j5 = eq3Var.U0;
            if (j5 == j) {
                j5 = eq3Var.T0;
            }
            yw2.r(this, 20, this.Q);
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
            this.Q.add(new nq3(this, 0, dialog));
            yw2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                w1.F(I.a, false);
                ep7 ep7Var = (ep7) w1.i0.get(I.a);
                tL_chatlists_chatlistUpdates = ep7Var == null ? null : ep7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new nq3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                yw2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof zp3)) {
                        this.Q.add(new nq3(this, 14, (TLRPC.Dialog) v3.get(i5)));
                    } else {
                        this.Q.add(new nq3(this, 0, (TLRPC.Dialog) v3.get(i5)));
                    }
                }
                yw2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && eq3Var.Q3(this.h);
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
                    yw2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new nq3(this, F(), 0));
                }
                yw2.r(this, 8, this.Q);
                yw2.r(this, 7, this.Q);
                yw2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            yw2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new nq3(this, F(), 0));
                        }
                        yw2.r(this, 8, this.Q);
                        yw2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new nq3(this, 0, (TLRPC.Dialog) v3.get(i19)));
                            i19++;
                        }
                        yw2.r(this, 8, arrayList2);
                        yw2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new nq3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    yw2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        yw2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        yw2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof zp3)) {
                                this.Q.add(new nq3(this, 14, (TLRPC.Dialog) v3.get(i21)));
                            } else {
                                this.Q.add(new nq3(this, 0, (TLRPC.Dialog) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!cq7.w1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    yw2.r(this, 1, this.Q);
                                }
                                yw2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                yw2.r(this, 11, this.Q);
                            }
                            yw2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            yw2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new nq3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            nq3 nq3Var = (nq3) this.Q.get(i23);
                            if (nq3Var.a == 0 && (dialog2 = nq3Var.c) != null && w1.C2(dialog2.id)) {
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
                    int size8 = cq7.w1(i3).s.size();
                    yw2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new nq3(this, (TLRPC.RecentMeUrl) cq7.w1(i3).s.get(i24)));
                        i24++;
                    }
                    yw2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        yw2.r(this, 7, this.Q);
                        yw2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        yw2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            yw2.r(this, 12, this.Q);
            if (this.n) {
                yw2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && eq3Var.V0 != j) {
            yw2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) v3.get(i26)).id == eq3Var.V0) {
                        dialog3 = (TLRPC.Dialog) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = eq3Var.V0;
            }
            z2 = false;
            this.Q.add(new nq3(this, 0, dialog3));
            yw2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            w1.F(I.a, false);
            ep7 ep7Var2 = (ep7) w1.i0.get(I.a);
            if (ep7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.I = z;
                this.Q.add(new nq3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            yw2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        w1.F(I.a, false);
        ep7 ep7Var22 = (ep7) w1.i0.get(I.a);
        if (ep7Var22 == null) {
        }
        if (tL_chatlists_chatlistUpdates != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i5 < v3.size()) {
        }
        yw2.r(this, 10, this.Q);
    }

    public final void S(eo3 eo3Var) {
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
        x82 x82Var = new x82(this, arrayList2, (byte) 1);
        arrayList3.size();
        rr2 a = wd8.a(x82Var, true);
        this.d0 = false;
        if (eo3Var != null) {
            eo3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // zn9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // zn9
    public final long c(int i) {
        return ((nq3) this.Q.get(i)).k;
    }

    @Override // zn9
    public final int d(int i) {
        return ((nq3) this.Q.get(i)).a;
    }

    @Override // zn9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // wl3
    public final void k(am3 am3Var) {
        int i = this.J;
        cq7.w1(i);
        if (cq7.w1(i).S1().J(am3Var.getDialogId())) {
            eq3 eq3Var = this.V;
            eq3Var.getOrCreateStoryViewer().getClass();
            eq3Var.getOrCreateStoryViewer().H(eq3Var.getParentActivity(), am3Var.getDialogId(), cpb.a((un9) am3Var.getParent()));
        }
    }

    @Override // wl3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // wl3
    public final void r() {
        uob S1 = cq7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, im3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = im3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new cpb(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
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
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        int i5 = this.J;
        eq3 eq3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                ub9 ub9Var = (ub9) view;
                long dialogId = ub9Var.getDialogId();
                if (dialog.id != 0) {
                    chat = cq7.w1(i5).O0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (O0 = cq7.w1(i5).O0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = O0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!fh2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? uo6.H(',', "Members", i7) : chat.has_geo ? uo6.M0(2131748281, null) : !fh2.t0(chat) ? uo6.M0(2131748280, null).toLowerCase() : uo6.M0(2131748277, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? uo6.H(',', "Subscribers", i8) : !fh2.t0(chat) ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(dialog.id));
                    if (b2 != 0) {
                        String r = lvc.r(b2);
                        if (lvc.B(b2)) {
                            chat2 = b2;
                            str = "";
                        } else {
                            chat2 = b2;
                            str = b2.bot ? uo6.M0(2131753111, null) : uo6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                ub9Var.P = dialog2 != null;
                ub9Var.v(chat2, null, str2, str, false, false);
                ub9Var.u(arrayList.contains(Long.valueOf(ub9Var.getDialogId())), dialogId == ub9Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            am3 am3Var = (am3) view;
            am3Var.T0 = this.Z != 0 && fh2.d0(i5, dialog.id);
            am3Var.v2 = false;
            am3Var.w2 = false;
            if (this.h == 0 && cn.S1()) {
                am3Var.setDialogSelected(dialog.id == this.s);
            }
            am3Var.a0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && eq3Var.R0 && eq3Var.U0 != 0 && dialog.top_message == 0) {
                ip7 I = I();
                am3Var.setCustomMessage((I == null || I.d()) ? uo6.M0(2131745823, null) : null);
            } else if (i == 1 && eq3Var.R0 && eq3Var.T0 != 0 && dialog.top_message == 0) {
                ip7 I2 = I();
                if (I2 == null || I2.d()) {
                    am3Var.setCustomMessage(im3.v(eq3Var.T0));
                } else {
                    am3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && eq3Var.V0 != 0 && dialog.top_message == 0) {
                ip7 I3 = I();
                if (I3 == null || I3.d()) {
                    am3Var.setCustomMessage(im3.v(eq3Var.V0));
                } else {
                    am3Var.setCustomMessage(null);
                }
            } else {
                am3Var.setCustomMessage(null);
            }
            am3Var.c0(dialog, this.h, this.r);
            if (am3Var.getMeasuredHeight() > 0 && am3Var.getMeasuredHeight() != am3Var.C()) {
                am3Var.requestLayout();
            }
            boolean z = am3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                am3Var.e = z2;
                am3Var.requestLayout();
            }
            mq3 mq3Var = this.T;
            if (mq3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = mq3Var.d;
                if (!mq3Var.a.contains(Long.valueOf(j)) && !mq3Var.b.contains(Long.valueOf(j)) && !mq3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((gm3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            cr3 cr3Var = (cr3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            a6c a6cVar = cr3Var.n;
            TextView textView = cr3Var.h;
            yi9 yi9Var = cr3Var.f;
            if (cr3Var.r != F) {
                cr3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = uo6.M0(2131747797, null);
                    textView.setText(uo6.M0(2131747799, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        yi9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(uo6.M0(2131750646, null));
                            str3 = uo6.M0(2131750645, null);
                        } else {
                            textView.setText(uo6.M0(2131750648, null));
                            str3 = uo6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        yi9Var.setAutoRepeat(true);
                        M0 = uo6.M0(2131750731, null);
                        textView.setText(uo6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        yi9Var.setAutoRepeat(false);
                        textView.setText(uo6.M0(2131750644, null));
                        str3 = uo6.M0(2131750643, null);
                    }
                    yi9Var.setVisibility(0);
                    if (cr3Var.r == 1) {
                        if (cr3Var.d) {
                            cr3Var.a = 1.0f;
                            String M02 = uo6.M0(2131747798, null);
                            if (cn.S1() && !cn.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            a6cVar.a(M02, true, false);
                            cr3Var.requestLayout();
                        } else {
                            cr3Var.a(true);
                        }
                    }
                    if (cr3Var.s != i3) {
                        yi9Var.f(i3, 100, 100, null);
                        yi9Var.d();
                        cr3Var.s = i3;
                    }
                    if (cn.S1() && !cn.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    a6cVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                yi9Var.setVisibility(0);
                if (cr3Var.r == 1) {
                }
                if (cr3Var.s != i3) {
                }
                if (cn.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                a6cVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    cr3Var.setOnUtyanAnimationEndListener(new iq3(this, objArr == true ? 1 : 0));
                    cr3Var.setOnUtyanAnimationUpdateListener(new gy(this, b));
                    if (!cr3Var.d && this.f == 0) {
                        eq3Var.b5(0.0f);
                        for (dq3 dq3Var : eq3Var.i0) {
                            ((bi6) dq3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                cr3Var.a(false);
                            }
                        } else if (cr3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = cr3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            cr3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(cr3Var.a, 0.0f).setDuration(250L);
                            cr3Var.e = duration;
                            duration.setInterpolator(xz3.d);
                            cr3Var.e.addUpdateListener(new ar3(cr3Var, (byte) 1));
                            cr3Var.e.addListener(new br3(cr3Var, (byte) 0));
                            cr3Var.e.start();
                        }
                    } else if (!cr3Var.d) {
                        cr3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((vuc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            tr5 tr5Var = (tr5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                tr5Var.setText(uo6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742172, null));
            } else if (i == 0) {
                tr5Var.setText(uo6.M0(2131748891, null));
            } else {
                tr5Var.setText(uo6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        tr5 tr5Var2 = (tr5) view;
                        tr5Var2.setTextSize(14.0f);
                        if (tr5Var2.getTextView() != null) {
                            f8c.X(tr5Var2.getTextView(), d7c.s6, null);
                        } else {
                            tr5Var2.setTextColor(d7c.v0(null, d7c.s6, false));
                        }
                        f8c.h(d7c.Y6, null, tr5Var2);
                        byte b3 = ((zp3) J(i)).a;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    tr5Var2.setText(uo6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                tr5Var2.setText(uo6.M0(2131747938, null));
                                break;
                            }
                        } else {
                            tr5Var2.setText(uo6.M0(2131747939, null));
                            break;
                        }
                        break;
                    case 15:
                        ((qs9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((mr3) view).set(requestPeerType);
                        break;
                    case 17:
                        dr3 dr3Var = (dr3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((nq3) this.Q.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            dr3Var.b(cn.R2(uo6.G(size, "FolderUpdatesTitle", new Object[0]), d7c.C6, 0, null, null), uo6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                rh5 rh5Var = (rh5) view;
                                if (eq3Var.R0) {
                                    if (i == 0) {
                                        rh5Var.setText(uo6.M0(eq3Var.U0 != 0 ? 2131745824 : 2131745822, null));
                                        break;
                                    } else {
                                        rh5Var.setText(uo6.M0(2131745821, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        rh5Var.setText(uo6.M0(2131750504, null));
                                        break;
                                    } else {
                                        rh5Var.setText(uo6.M0(2131745821, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                am3 am3Var2 = (am3) view;
                                vl3 vl3Var = new vl3();
                                vl3Var.a = uo6.M0(2131744224, null);
                                vl3Var.b = uo6.M0(2131744225, null);
                                am3Var2.v2 = false;
                                am3Var2.w2 = false;
                                am3Var2.setDialog(vl3Var);
                                if (am3Var2.getMeasuredHeight() > 0 && am3Var2.getMeasuredHeight() != am3Var2.C()) {
                                    am3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((tr5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                am3 am3Var3 = (am3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    am3Var3.T0 = fh2.e0(i5, chat3);
                                    am3Var3.setCustomMessageWithoutRebuild(uo6.G(chat3.participants_count, "Members", new Object[0]));
                                    am3Var3.b0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    am3Var3.T0 = fh2.f0(i5, user);
                                    am3Var3.setCustomMessageWithoutRebuild(uo6.M0(2131753111, null));
                                    am3Var3.b0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof w3c)) {
                    return;
                }
                w3c w3cVar = (w3c) view;
                int i13 = d7c.k6;
                w3cVar.g(i13, i13);
                if (requestPeerType == null) {
                    w3cVar.o(R.drawable.msg_groups_create, uo6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    w3cVar.o(R.drawable.msg_channel_create, uo6.M0(2131751675, null), true);
                } else {
                    w3cVar.o(R.drawable.msg_groups_create, uo6.M0(2131751669, null), true);
                }
                w3cVar.H = true;
                w3cVar.setOffsetFromImage(75);
            }
        } else {
            m4c m4cVar = (m4c) view;
            m4cVar.setText(uo6.M0(2131743716, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            tj6 textView2 = m4cVar.getTextView();
            if (textView2 != null) {
                f8c.x(textView2, this.S, d7c.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(cn.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, eq3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // wl3
    public final void u(am3 am3Var) {
        this.V.k5(am3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [la2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [nt4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [am3, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, tr5] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        View view;
        ?? nt4Var;
        View view2;
        eq3 eq3Var = this.V;
        long j = this.Z;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    z6cVar = null;
                    view = new ub9(context, null);
                } else {
                    z6cVar = null;
                    ?? am3Var = new am3(eq3Var, this.c, false, this.J, null);
                    if (O()) {
                        jq3 jq3Var = new jq3(this, b);
                        am3Var.M1 = true;
                        am3Var.N1 = jq3Var;
                    }
                    am3Var.setArchivedPullAnimation(this.P);
                    am3Var.setPreloader(this.T);
                    am3Var.setDialogCellDelegate(this);
                    am3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        am3Var.J = new lwa(am3Var.getContext(), am3Var, false, R.drawable.forward_to_stories, am3Var.M4);
                        am3Var.I = true;
                    }
                    if (j != 0) {
                        am3Var.R0 = true;
                    }
                    view = am3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    f8c.h(d7c.X5, z6cVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                nt4Var.setViewType(r2);
                if (r2 == 18) {
                    nt4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    nt4Var.setItemsCount((int) ((cn.q.y * 0.5f) / cn.M(64.0f)));
                }
                view2 = nt4Var;
                break;
            case 2:
                ?? tr5Var = new tr5(context);
                tr5Var.setText(uo6.M0(2131745924, null));
                TextView textView = new TextView(context);
                yw2.t(textView, 1, 15.0f);
                k09.y(textView, d7c.F6, null, null, 2131745923);
                byte b3 = 3;
                textView.setGravity((uo6.a0 ? 3 : 5) | 16);
                tr5Var.addView(textView, eff.d(-1, -1.0f, (uo6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vk3(this, b3));
                view2 = tr5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                f8c.h(d7c.U6, null, b6Var);
                View view3 = new View(context);
                f8c.Z(view3, context, R.drawable.greydivider, d7c.V6);
                b6Var.addView(view3, eff.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                gm3 gm3Var = new gm3(context);
                ImageReceiver imageReceiver = new ImageReceiver(gm3Var);
                gm3Var.f = imageReceiver;
                gm3Var.h = new le0((z6c) null);
                gm3Var.w = cn.M(40.0f);
                gm3Var.I = cn.M(10.0f);
                gm3Var.K = yuc.w0;
                d7c.Q(context);
                imageReceiver.p0(cn.M(26.0f));
                view2 = gm3Var;
                break;
            case 5:
                view2 = new cr3(context);
                break;
            case 6:
                view2 = new vuc(context, 8, 0, false);
                break;
            case 7:
                View tr5Var2 = new tr5(context);
                view2 = tr5Var2;
                if (!eq3Var.R0) {
                    tr5Var2.setPadding(0, 0, 0, cn.M(12.0f));
                    view2 = tr5Var2;
                    break;
                }
                break;
            case 8:
                View quaVar = new qua(context, (hd9) null);
                Drawable Y0 = d7c.Y0(context, R.drawable.greydivider, d7c.V6);
                qr2 qr2Var = new qr2(new ColorDrawable(d7c.v0(null, d7c.U6, false)), Y0);
                qr2Var.x = true;
                quaVar.setBackgroundDrawable(qr2Var);
                E(quaVar, Y0);
                view2 = quaVar;
                break;
            case 9:
            case 12:
            default:
                View w3cVar = new w3c(context);
                view2 = w3cVar;
                if (this.h == 15) {
                    f8c.h(d7c.X5, null, w3cVar);
                    view2 = w3cVar;
                    break;
                }
                break;
            case 10:
                view2 = new oq3(this, context);
                break;
            case 11:
                View lq3Var = new lq3(this, context);
                Drawable Y02 = d7c.Y0(context, R.drawable.greydivider, d7c.V6);
                qr2 qr2Var2 = new qr2(new ColorDrawable(d7c.v0(null, d7c.U6, false)), Y02);
                qr2Var2.x = true;
                lq3Var.setBackgroundDrawable(qr2Var2);
                E(lq3Var, Y02);
                view2 = lq3Var;
                break;
            case 14:
                tr5 tr5Var3 = new tr5(this.c, d7c.Z6, 16, 0, false, null);
                tr5Var3.setHeight(32);
                tr5Var3.setClickable(false);
                view2 = tr5Var3;
                break;
            case 15:
                qs9 qs9Var = new qs9(context);
                qs9Var.b = new ArrayList();
                qs9Var.setOrientation(1);
                f8c.h(d7c.U6, null, qs9Var);
                view2 = qs9Var;
                break;
            case 16:
                view2 = new kq3(this, context);
                break;
            case 17:
                view2 = new dr3(context);
                break;
            case 18:
                nt4Var = new la2(context, r2);
                view2 = nt4Var;
                break;
            case 19:
                ViewGroup oq3Var = new oq3(this, context);
                oq3Var.addView(new zt(this.c, this.J, null, new iq3(this, b2), null), eff.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = oq3Var;
                break;
            case 20:
                view2 = new rh5(context, null);
                break;
            case 22:
                view2 = new tr5(context);
                break;
            case 23:
                am3 am3Var2 = new am3(eq3Var, this.c, false, this.J, null);
                if (j != 0) {
                    am3Var2.R0 = true;
                    am3Var2.S0 = true;
                }
                view2 = am3Var2;
                break;
        }
        view2.setLayoutParams(new ho9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new en9(view2);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof am3) {
            am3 am3Var = (am3) view;
            am3Var.X(this.L, false);
            am3Var.a0(this.y.contains(Long.valueOf(am3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(am3 am3Var) {
    }

    public void v(am3 am3Var) {
    }
}
