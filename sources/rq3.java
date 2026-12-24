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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class rq3 extends to9 implements yl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public cq3 O;
    public ko3 P;
    public Drawable S;
    public final oq3 T;
    public boolean U;
    public final gq3 V;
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
        boolean z = g41.a;
    }

    public rq3(gq3 gq3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = gq3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = gq3Var.d3;
        if (i2 == 0) {
            oq3 oq3Var = new oq3();
            oq3Var.a = new HashSet();
            oq3Var.b = new HashSet();
            oq3Var.c = new HashSet();
            oq3Var.d = new ArrayList();
            oq3Var.e = new wd(oq3Var, (byte) 29);
            this.T = oq3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                n9c.x(view, drawable, l8c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        int i = l8c.U6;
        mf3 mf3Var = new mf3((byte) 24);
        mf3 mf3Var2 = new mf3((byte) 25);
        int P = n9c.P(i, -1, 0, 0.0f, null);
        mf3Var2.d(P, view);
        h9c w = n9c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = mf3Var;
        w.o = mf3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
                    return (i == 0 || pq7.v1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return pq7.v1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((pq3) this.Q.get(i)).c != null && ((pq3) this.Q.get(i)).c.id == j) {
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
            i = ax2.l(2, i, pq7.v1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final vp7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return pq7.v1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        pq3 pq3Var = (pq3) this.Q.get(i);
        String str = pq3Var.l;
        TLRPC.TL_contact tL_contact = pq3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = pq3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = pq3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = pq3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return pq7.v1(this.J).a2(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = pq3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(uo9 uo9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < uo9Var.getChildCount(); i++) {
            if (uo9Var.getChildAt(i) instanceof cm3) {
                ((cm3) uo9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < uo9Var.getCachedChildCount(); i2++) {
            if (uo9Var.S(i2) instanceof cm3) {
                ((cm3) uo9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < uo9Var.getHiddenChildCount(); i3++) {
            if (uo9Var.Z(i3) instanceof cm3) {
                ((cm3) uo9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < uo9Var.getAttachedScrapChildCount(); i4++) {
            if (uo9Var.R(i4) instanceof cm3) {
                ((cm3) uo9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new lz2(pq7.v1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !pq7.v1(this.J).s.isEmpty();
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
            qra v = pq7.v1(i10).v(j2);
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
                    M0 = xo6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = xo6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = xo6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = xo6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new pq3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        up7 up7Var = (up7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = up7Var.d;
                        if (dialog4 != null) {
                            this.Q.add(new pq3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = up7Var.b;
                            if (chat != null) {
                                this.Q.add(new pq3(this, chat));
                            } else {
                                TLRPC.User user = up7Var.c;
                                if (user != null) {
                                    this.Q.add(new pq3(this, user));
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
        pq7 v1 = pq7.v1(i10);
        int i14 = this.r;
        gq3 gq3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) v1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = gq3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && gq3Var.N3()) {
            ax2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !v1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (v1.E0() > 10 || !j03.r(i10).n || j03.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(j03.r(i10).i0);
            i = i9;
            long j3 = hwc.h(i10).n;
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
                if (j4 == j3 || v1.W.f(j4) != null) {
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
        vp7 I = I();
        if ((I == null || I.d()) && gq3Var.R0) {
            long j5 = gq3Var.U0;
            if (j5 == j) {
                j5 = gq3Var.T0;
            }
            ax2.r(this, 20, this.Q);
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
            this.Q.add(new pq3(this, 0, dialog));
            ax2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                v1.F(I.a, false);
                rp7 rp7Var = (rp7) v1.i0.get(I.a);
                tL_chatlists_chatlistUpdates = rp7Var == null ? null : rp7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new pq3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                ax2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof bq3)) {
                        this.Q.add(new pq3(this, 14, (TLRPC.Dialog) v3.get(i5)));
                    } else {
                        this.Q.add(new pq3(this, 0, (TLRPC.Dialog) v3.get(i5)));
                    }
                }
                ax2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && gq3Var.Q3(this.h);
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
                    ax2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new pq3(this, F(), 0));
                }
                ax2.r(this, 8, this.Q);
                ax2.r(this, 7, this.Q);
                ax2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            ax2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new pq3(this, F(), 0));
                        }
                        ax2.r(this, 8, this.Q);
                        ax2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new pq3(this, 0, (TLRPC.Dialog) v3.get(i19)));
                            i19++;
                        }
                        ax2.r(this, 8, arrayList2);
                        ax2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new pq3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    ax2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        ax2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        ax2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof bq3)) {
                                this.Q.add(new pq3(this, 14, (TLRPC.Dialog) v3.get(i21)));
                            } else {
                                this.Q.add(new pq3(this, 0, (TLRPC.Dialog) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!pq7.v1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    ax2.r(this, 1, this.Q);
                                }
                                ax2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                ax2.r(this, 11, this.Q);
                            }
                            ax2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            ax2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new pq3(this, F(), 0));
                        }
                    }
                    if (v1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            pq3 pq3Var = (pq3) this.Q.get(i23);
                            if (pq3Var.a == 0 && (dialog2 = pq3Var.c) != null && v1.B2(dialog2.id)) {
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
                    int size8 = pq7.v1(i3).s.size();
                    ax2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new pq3(this, (TLRPC.RecentMeUrl) pq7.v1(i3).s.get(i24)));
                        i24++;
                    }
                    ax2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        ax2.r(this, 7, this.Q);
                        ax2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        ax2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            ax2.r(this, 12, this.Q);
            if (this.n) {
                ax2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (v1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && gq3Var.V0 != j) {
            ax2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) v3.get(i26)).id == gq3Var.V0) {
                        dialog3 = (TLRPC.Dialog) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = gq3Var.V0;
            }
            z2 = false;
            this.Q.add(new pq3(this, 0, dialog3));
            ax2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            v1.F(I.a, false);
            rp7 rp7Var2 = (rp7) v1.i0.get(I.a);
            if (rp7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.I = z;
                this.Q.add(new pq3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            ax2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        v1.F(I.a, false);
        rp7 rp7Var22 = (rp7) v1.i0.get(I.a);
        if (rp7Var22 == null) {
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
        ax2.r(this, 10, this.Q);
    }

    public final void S(go3 go3Var) {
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
        z82 z82Var = new z82(this, arrayList2, (byte) 1);
        arrayList3.size();
        tr2 a = v28.a(z82Var, true);
        this.d0 = false;
        if (go3Var != null) {
            go3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // zo9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // zo9
    public final long c(int i) {
        return ((pq3) this.Q.get(i)).k;
    }

    @Override // zo9
    public final int d(int i) {
        return ((pq3) this.Q.get(i)).a;
    }

    @Override // zo9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // yl3
    public final void k(cm3 cm3Var) {
        int i = this.J;
        pq7.v1(i);
        if (pq7.v1(i).R1().J(cm3Var.getDialogId())) {
            gq3 gq3Var = this.V;
            gq3Var.getOrCreateStoryViewer().getClass();
            gq3Var.getOrCreateStoryViewer().H(gq3Var.getParentActivity(), cm3Var.getDialogId(), cqb.a((uo9) cm3Var.getParent()));
        }
    }

    @Override // yl3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // yl3
    public final void r() {
        upb R1 = pq7.v1(this.J).R1();
        ArrayList arrayList = R1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = R1.D(0, km3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = km3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || R1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new cqb(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat;
        String str;
        TLRPC.Chat chat2;
        String str2;
        String H;
        TLRPC.Chat N0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        int i5 = this.J;
        gq3 gq3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                tc9 tc9Var = (tc9) view;
                long dialogId = tc9Var.getDialogId();
                if (dialog.id != 0) {
                    chat = pq7.v1(i5).N0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (N0 = pq7.v1(i5).N0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = N0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!hh2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? xo6.H(',', "Members", i7) : chat.has_geo ? xo6.M0(2131748278, null) : !hh2.t0(chat) ? xo6.M0(2131748277, null).toLowerCase() : xo6.M0(2131748274, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? xo6.H(',', "Subscribers", i8) : !hh2.t0(chat) ? xo6.M0(2131752258, null).toLowerCase() : xo6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(dialog.id));
                    if (a2 != 0) {
                        String r = uwc.r(a2);
                        if (uwc.B(a2)) {
                            chat2 = a2;
                            str = "";
                        } else {
                            chat2 = a2;
                            str = a2.bot ? xo6.M0(2131753111, null) : xo6.d0(i5, a2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                tc9Var.P = dialog2 != null;
                tc9Var.v(chat2, null, str2, str, false, false);
                tc9Var.u(arrayList.contains(Long.valueOf(tc9Var.getDialogId())), dialogId == tc9Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            cm3 cm3Var = (cm3) view;
            cm3Var.T0 = this.Z != 0 && hh2.d0(i5, dialog.id);
            cm3Var.v2 = false;
            cm3Var.w2 = false;
            if (this.h == 0 && cn.S1()) {
                cm3Var.setDialogSelected(dialog.id == this.s);
            }
            cm3Var.a0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && gq3Var.R0 && gq3Var.U0 != 0 && dialog.top_message == 0) {
                vp7 I = I();
                cm3Var.setCustomMessage((I == null || I.d()) ? xo6.M0(2131745820, null) : null);
            } else if (i == 1 && gq3Var.R0 && gq3Var.T0 != 0 && dialog.top_message == 0) {
                vp7 I2 = I();
                if (I2 == null || I2.d()) {
                    cm3Var.setCustomMessage(km3.v(gq3Var.T0));
                } else {
                    cm3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && gq3Var.V0 != 0 && dialog.top_message == 0) {
                vp7 I3 = I();
                if (I3 == null || I3.d()) {
                    cm3Var.setCustomMessage(km3.v(gq3Var.V0));
                } else {
                    cm3Var.setCustomMessage(null);
                }
            } else {
                cm3Var.setCustomMessage(null);
            }
            cm3Var.c0(dialog, this.h, this.r);
            if (cm3Var.getMeasuredHeight() > 0 && cm3Var.getMeasuredHeight() != cm3Var.C()) {
                cm3Var.requestLayout();
            }
            boolean z = cm3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                cm3Var.e = z2;
                cm3Var.requestLayout();
            }
            oq3 oq3Var = this.T;
            if (oq3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = oq3Var.d;
                if (!oq3Var.a.contains(Long.valueOf(j)) && !oq3Var.b.contains(Long.valueOf(j)) && !oq3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((im3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            er3 er3Var = (er3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            h7c h7cVar = er3Var.n;
            TextView textView = er3Var.h;
            yj9 yj9Var = er3Var.f;
            if (er3Var.r != F) {
                er3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = xo6.M0(2131747794, null);
                    textView.setText(xo6.M0(2131747796, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        yj9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(xo6.M0(2131750646, null));
                            str3 = xo6.M0(2131750645, null);
                        } else {
                            textView.setText(xo6.M0(2131750648, null));
                            str3 = xo6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        yj9Var.setAutoRepeat(true);
                        M0 = xo6.M0(2131750731, null);
                        textView.setText(xo6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        yj9Var.setAutoRepeat(false);
                        textView.setText(xo6.M0(2131750644, null));
                        str3 = xo6.M0(2131750643, null);
                    }
                    yj9Var.setVisibility(0);
                    if (er3Var.r == 1) {
                        if (er3Var.d) {
                            er3Var.a = 1.0f;
                            String M02 = xo6.M0(2131747795, null);
                            if (cn.S1() && !cn.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            h7cVar.a(M02, true, false);
                            er3Var.requestLayout();
                        } else {
                            er3Var.a(true);
                        }
                    }
                    if (er3Var.s != i3) {
                        yj9Var.f(i3, 100, 100, null);
                        yj9Var.d();
                        er3Var.s = i3;
                    }
                    if (cn.S1() && !cn.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    h7cVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                yj9Var.setVisibility(0);
                if (er3Var.r == 1) {
                }
                if (er3Var.s != i3) {
                }
                if (cn.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                h7cVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    er3Var.setOnUtyanAnimationEndListener(new kq3(this, objArr == true ? 1 : 0));
                    er3Var.setOnUtyanAnimationUpdateListener(new gy(this, b));
                    if (!er3Var.d && this.f == 0) {
                        gq3Var.b5(0.0f);
                        for (fq3 fq3Var : gq3Var.i0) {
                            ((di6) fq3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                er3Var.a(false);
                            }
                        } else if (er3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = er3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            er3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(er3Var.a, 0.0f).setDuration(250L);
                            er3Var.e = duration;
                            duration.setInterpolator(zz3.d);
                            er3Var.e.addUpdateListener(new cr3(er3Var, (byte) 1));
                            er3Var.e.addListener(new dr3(er3Var, (byte) 0));
                            er3Var.e.start();
                        }
                    } else if (!er3Var.d) {
                        er3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((ewc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            xr5 xr5Var = (xr5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                xr5Var.setText(xo6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742169, null));
            } else if (i == 0) {
                xr5Var.setText(xo6.M0(2131748888, null));
            } else {
                xr5Var.setText(xo6.M0(2131748887, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        xr5 xr5Var2 = (xr5) view;
                        xr5Var2.setTextSize(14.0f);
                        if (xr5Var2.getTextView() != null) {
                            n9c.X(xr5Var2.getTextView(), l8c.s6, null);
                        } else {
                            xr5Var2.setTextColor(l8c.v0(null, l8c.s6, false));
                        }
                        n9c.h(l8c.Y6, null, xr5Var2);
                        byte b2 = ((bq3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    xr5Var2.setText(xo6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                xr5Var2.setText(xo6.M0(2131747935, null));
                                break;
                            }
                        } else {
                            xr5Var2.setText(xo6.M0(2131747936, null));
                            break;
                        }
                        break;
                    case 15:
                        ((qt9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((or3) view).set(requestPeerType);
                        break;
                    case 17:
                        fr3 fr3Var = (fr3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((pq3) this.Q.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            fr3Var.b(cn.R2(xo6.G(size, "FolderUpdatesTitle", new Object[0]), l8c.C6, 0, null, null), xo6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                vh5 vh5Var = (vh5) view;
                                if (gq3Var.R0) {
                                    if (i == 0) {
                                        vh5Var.setText(xo6.M0(gq3Var.U0 != 0 ? 2131745821 : 2131745819, null));
                                        break;
                                    } else {
                                        vh5Var.setText(xo6.M0(2131745818, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        vh5Var.setText(xo6.M0(2131750504, null));
                                        break;
                                    } else {
                                        vh5Var.setText(xo6.M0(2131745818, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                cm3 cm3Var2 = (cm3) view;
                                xl3 xl3Var = new xl3();
                                xl3Var.a = xo6.M0(2131744221, null);
                                xl3Var.b = xo6.M0(2131744222, null);
                                cm3Var2.v2 = false;
                                cm3Var2.w2 = false;
                                cm3Var2.setDialog(xl3Var);
                                if (cm3Var2.getMeasuredHeight() > 0 && cm3Var2.getMeasuredHeight() != cm3Var2.C()) {
                                    cm3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((xr5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                cm3 cm3Var3 = (cm3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    cm3Var3.T0 = hh2.e0(i5, chat3);
                                    cm3Var3.setCustomMessageWithoutRebuild(xo6.G(chat3.participants_count, "Members", new Object[0]));
                                    cm3Var3.b0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    cm3Var3.T0 = hh2.f0(i5, user);
                                    cm3Var3.setCustomMessageWithoutRebuild(xo6.M0(2131753111, null));
                                    cm3Var3.b0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof c5c)) {
                    return;
                }
                c5c c5cVar = (c5c) view;
                int i13 = l8c.k6;
                c5cVar.g(i13, i13);
                if (requestPeerType == null) {
                    c5cVar.o(R.drawable.msg_groups_create, xo6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    c5cVar.o(R.drawable.msg_channel_create, xo6.M0(2131751675, null), true);
                } else {
                    c5cVar.o(R.drawable.msg_groups_create, xo6.M0(2131751669, null), true);
                }
                c5cVar.H = true;
                c5cVar.setOffsetFromImage(75);
            }
        } else {
            s5c s5cVar = (s5c) view;
            s5cVar.setText(xo6.M0(2131743713, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            vj6 textView2 = s5cVar.getTextView();
            if (textView2 != null) {
                n9c.x(textView2, this.S, l8c.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(cn.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, gq3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // yl3
    public final void u(cm3 cm3Var) {
        this.V.k5(cm3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [na2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [pt4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, cm3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, xr5] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        View view;
        ?? pt4Var;
        View view2;
        gq3 gq3Var = this.V;
        long j = this.Z;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    h8cVar = null;
                    view = new tc9(context, null);
                } else {
                    h8cVar = null;
                    ?? cm3Var = new cm3(gq3Var, this.c, false, this.J, null);
                    if (O()) {
                        lq3 lq3Var = new lq3(this, b);
                        cm3Var.M1 = true;
                        cm3Var.N1 = lq3Var;
                    }
                    cm3Var.setArchivedPullAnimation(this.P);
                    cm3Var.setPreloader(this.T);
                    cm3Var.setDialogCellDelegate(this);
                    cm3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        cm3Var.J = new lxa(cm3Var.getContext(), cm3Var, false, R.drawable.forward_to_stories, cm3Var.M4);
                        cm3Var.I = true;
                    }
                    if (j != 0) {
                        cm3Var.R0 = true;
                    }
                    view = cm3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    n9c.h(l8c.X5, h8cVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                pt4Var.setViewType(r2);
                if (r2 == 18) {
                    pt4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    pt4Var.setItemsCount((int) ((cn.q.y * 0.5f) / cn.M(64.0f)));
                }
                view2 = pt4Var;
                break;
            case 2:
                ?? xr5Var = new xr5(context);
                xr5Var.setText(xo6.M0(2131745921, null));
                TextView textView = new TextView(context);
                ax2.t(textView, 1, 15.0f);
                j19.y(textView, l8c.F6, null, null, 2131745920);
                byte b3 = 3;
                textView.setGravity((xo6.a0 ? 3 : 5) | 16);
                xr5Var.addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new xk3(this, b3));
                view2 = xr5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                n9c.h(l8c.U6, null, b6Var);
                View view3 = new View(context);
                n9c.Z(view3, context, R.drawable.greydivider, l8c.V6);
                b6Var.addView(view3, mgf.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                im3 im3Var = new im3(context);
                ImageReceiver imageReceiver = new ImageReceiver(im3Var);
                im3Var.f = imageReceiver;
                im3Var.h = new le0((h8c) null);
                im3Var.w = cn.M(40.0f);
                im3Var.I = cn.M(10.0f);
                im3Var.K = hwc.w0;
                l8c.Q(context);
                imageReceiver.p0(cn.M(26.0f));
                view2 = im3Var;
                break;
            case 5:
                view2 = new er3(context);
                break;
            case 6:
                view2 = new ewc(context, 8, 0, false);
                break;
            case 7:
                View xr5Var2 = new xr5(context);
                view2 = xr5Var2;
                if (!gq3Var.R0) {
                    xr5Var2.setPadding(0, 0, 0, cn.M(12.0f));
                    view2 = xr5Var2;
                    break;
                }
                break;
            case 8:
                View qvaVar = new qva(context, (dg9) null);
                Drawable Y0 = l8c.Y0(context, R.drawable.greydivider, l8c.V6);
                sr2 sr2Var = new sr2(new ColorDrawable(l8c.v0(null, l8c.U6, false)), Y0);
                sr2Var.x = true;
                qvaVar.setBackgroundDrawable(sr2Var);
                E(qvaVar, Y0);
                view2 = qvaVar;
                break;
            case 9:
            case 12:
            default:
                View c5cVar = new c5c(context);
                view2 = c5cVar;
                if (this.h == 15) {
                    n9c.h(l8c.X5, null, c5cVar);
                    view2 = c5cVar;
                    break;
                }
                break;
            case 10:
                view2 = new qq3(this, context);
                break;
            case 11:
                View nq3Var = new nq3(this, context);
                Drawable Y02 = l8c.Y0(context, R.drawable.greydivider, l8c.V6);
                sr2 sr2Var2 = new sr2(new ColorDrawable(l8c.v0(null, l8c.U6, false)), Y02);
                sr2Var2.x = true;
                nq3Var.setBackgroundDrawable(sr2Var2);
                E(nq3Var, Y02);
                view2 = nq3Var;
                break;
            case 14:
                xr5 xr5Var3 = new xr5(this.c, l8c.Z6, 16, 0, false, null);
                xr5Var3.setHeight(32);
                xr5Var3.setClickable(false);
                view2 = xr5Var3;
                break;
            case 15:
                qt9 qt9Var = new qt9(context);
                qt9Var.b = new ArrayList();
                qt9Var.setOrientation(1);
                n9c.h(l8c.U6, null, qt9Var);
                view2 = qt9Var;
                break;
            case 16:
                view2 = new mq3(this, context);
                break;
            case 17:
                view2 = new fr3(context);
                break;
            case 18:
                pt4Var = new na2(context, r2);
                view2 = pt4Var;
                break;
            case 19:
                ViewGroup qq3Var = new qq3(this, context);
                qq3Var.addView(new zt(this.c, this.J, null, new kq3(this, b2), null), mgf.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = qq3Var;
                break;
            case 20:
                view2 = new vh5(context, null);
                break;
            case 22:
                view2 = new xr5(context);
                break;
            case 23:
                cm3 cm3Var2 = new cm3(gq3Var, this.c, false, this.J, null);
                if (j != 0) {
                    cm3Var2.R0 = true;
                    cm3Var2.S0 = true;
                }
                view2 = cm3Var2;
                break;
        }
        view2.setLayoutParams(new hp9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new eo9(view2);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof cm3) {
            cm3 cm3Var = (cm3) view;
            cm3Var.X(this.L, false);
            cm3Var.a0(this.y.contains(Long.valueOf(cm3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(cm3 cm3Var) {
    }

    public void v(cm3 cm3Var) {
    }
}
