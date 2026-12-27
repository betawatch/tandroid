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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class kq3 extends no9 implements rl3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public vp3 O;
    public do3 P;
    public Drawable S;
    public final hq3 T;
    public boolean U;
    public final zp3 V;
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
        boolean z = a41.a;
    }

    public kq3(zp3 zp3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = zp3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = zp3Var.d3;
        if (i2 == 0) {
            hq3 hq3Var = new hq3();
            hq3Var.a = new HashSet();
            hq3Var.b = new HashSet();
            hq3Var.c = new HashSet();
            hq3Var.d = new ArrayList();
            hq3Var.e = new wd(hq3Var, (byte) 28);
            this.T = hq3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                qsd.x(view, drawable, ord.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        int i = ord.U6;
        ef3 ef3Var = new ef3((byte) 24);
        ef3 ef3Var2 = new ef3((byte) 25);
        int P = qsd.P(i, -1, 0, 0.0f, null);
        ef3Var2.d(P, view);
        ksd w = qsd.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ef3Var;
        w.o = ef3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
                    return (i == 0 || kq7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return kq7.w1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((iq3) this.Q.get(i)).c != null && ((iq3) this.Q.get(i)).c.id == j) {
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
            i = sw2.l(2, i, kq7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final qp7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return kq7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        iq3 iq3Var = (iq3) this.Q.get(i);
        String str = iq3Var.l;
        TLRPC.TL_contact tL_contact = iq3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = iq3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = iq3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = iq3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return kq7.w1(this.J).b2(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = iq3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(oo9 oo9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < oo9Var.getChildCount(); i++) {
            if (oo9Var.getChildAt(i) instanceof vl3) {
                ((vl3) oo9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < oo9Var.getCachedChildCount(); i2++) {
            if (oo9Var.S(i2) instanceof vl3) {
                ((vl3) oo9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < oo9Var.getHiddenChildCount(); i3++) {
            if (oo9Var.Z(i3) instanceof vl3) {
                ((vl3) oo9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < oo9Var.getAttachedScrapChildCount(); i4++) {
            if (oo9Var.R(i4) instanceof vl3) {
                ((vl3) oo9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new dz2(kq7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !kq7.w1(this.J).s.isEmpty();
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
        vic vicVar;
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
            t5f v = kq7.w1(i10).v(j2);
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
                    M0 = qo6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = qo6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = qo6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = qo6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new iq3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        pp7 pp7Var = (pp7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = pp7Var.d;
                        if (dialog4 != null) {
                            this.Q.add(new iq3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = pp7Var.b;
                            if (chat != null) {
                                this.Q.add(new iq3(this, chat));
                            } else {
                                TLRPC.User user = pp7Var.c;
                                if (user != null) {
                                    this.Q.add(new iq3(this, user));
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
        kq7 w1 = kq7.w1(i10);
        int i14 = this.r;
        zp3 zp3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = zp3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && zp3Var.N3()) {
            sw2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (w1.F0() > 10 || !b03.r(i10).n || b03.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(b03.r(i10).i0);
            i = i9;
            long j3 = mfe.h(i10).n;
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
        qp7 I = I();
        if ((I == null || I.d()) && zp3Var.R0) {
            long j5 = zp3Var.U0;
            if (j5 == j) {
                j5 = zp3Var.T0;
            }
            sw2.r(this, 20, this.Q);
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
            this.Q.add(new iq3(this, 0, dialog));
            sw2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                w1.F(I.a, false);
                mp7 mp7Var = (mp7) w1.i0.get(I.a);
                vicVar = mp7Var == null ? null : mp7Var.c;
                if (vicVar != null && vicVar.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new iq3(this, vicVar));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                sw2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof up3)) {
                        this.Q.add(new iq3(this, 14, (TLRPC.Dialog) v3.get(i5)));
                    } else {
                        this.Q.add(new iq3(this, 0, (TLRPC.Dialog) v3.get(i5)));
                    }
                }
                sw2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && zp3Var.Q3(this.h);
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
                    sw2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new iq3(this, F(), 0));
                }
                sw2.r(this, 8, this.Q);
                sw2.r(this, 7, this.Q);
                sw2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            sw2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new iq3(this, F(), 0));
                        }
                        sw2.r(this, 8, this.Q);
                        sw2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new iq3(this, 0, (TLRPC.Dialog) v3.get(i19)));
                            i19++;
                        }
                        sw2.r(this, 8, arrayList2);
                        sw2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new iq3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    sw2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        sw2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        sw2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof up3)) {
                                this.Q.add(new iq3(this, 14, (TLRPC.Dialog) v3.get(i21)));
                            } else {
                                this.Q.add(new iq3(this, 0, (TLRPC.Dialog) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!kq7.w1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    sw2.r(this, 1, this.Q);
                                }
                                sw2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                sw2.r(this, 11, this.Q);
                            }
                            sw2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            sw2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new iq3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            iq3 iq3Var = (iq3) this.Q.get(i23);
                            if (iq3Var.a == 0 && (dialog2 = iq3Var.c) != null && w1.C2(dialog2.id)) {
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
                    int size8 = kq7.w1(i3).s.size();
                    sw2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new iq3(this, (TLRPC.RecentMeUrl) kq7.w1(i3).s.get(i24)));
                        i24++;
                    }
                    sw2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        sw2.r(this, 7, this.Q);
                        sw2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        sw2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            sw2.r(this, 12, this.Q);
            if (this.n) {
                sw2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && zp3Var.V0 != j) {
            sw2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) v3.get(i26)).id == zp3Var.V0) {
                        dialog3 = (TLRPC.Dialog) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = zp3Var.V0;
            }
            z2 = false;
            this.Q.add(new iq3(this, 0, dialog3));
            sw2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            w1.F(I.a, false);
            mp7 mp7Var2 = (mp7) w1.i0.get(I.a);
            if (mp7Var2 == null) {
            }
            if (vicVar != null) {
                this.I = z;
                this.Q.add(new iq3(this, vicVar));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            sw2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        w1.F(I.a, false);
        mp7 mp7Var22 = (mp7) w1.i0.get(I.a);
        if (mp7Var22 == null) {
        }
        if (vicVar != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i5 < v3.size()) {
        }
        sw2.r(this, 10, this.Q);
    }

    public final void S(zn3 zn3Var) {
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
        s82 s82Var = new s82(this, arrayList2, (byte) 1);
        arrayList3.size();
        lr2 a = re8.a(s82Var, true);
        this.d0 = false;
        if (zn3Var != null) {
            zn3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // to9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // to9
    public final long c(int i) {
        return ((iq3) this.Q.get(i)).k;
    }

    @Override // to9
    public final int d(int i) {
        return ((iq3) this.Q.get(i)).a;
    }

    @Override // to9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // rl3
    public final void k(vl3 vl3Var) {
        int i = this.J;
        kq7.w1(i);
        if (kq7.w1(i).S1().J(vl3Var.getDialogId())) {
            zp3 zp3Var = this.V;
            zp3Var.getOrCreateStoryViewer().getClass();
            zp3Var.getOrCreateStoryViewer().H(zp3Var.getParentActivity(), vl3Var.getDialogId(), vpb.a((oo9) vl3Var.getParent()));
        }
    }

    @Override // rl3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // rl3
    public final void r() {
        npb S1 = kq7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, dm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = dm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new vpb(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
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
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        int i5 = this.J;
        zp3 zp3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                pc9 pc9Var = (pc9) view;
                long dialogId = pc9Var.getDialogId();
                if (dialog.id != 0) {
                    chat = kq7.w1(i5).O0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (O0 = kq7.w1(i5).O0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = O0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!yg2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? qo6.H(',', "Members", i7) : chat.has_geo ? qo6.M0(2131748281, null) : !yg2.t0(chat) ? qo6.M0(2131748280, null).toLowerCase() : qo6.M0(2131748277, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? qo6.H(',', "Subscribers", i8) : !yg2.t0(chat) ? qo6.M0(2131752258, null).toLowerCase() : qo6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(dialog.id));
                    if (b2 != 0) {
                        String r = zfe.r(b2);
                        if (zfe.B(b2)) {
                            chat2 = b2;
                            str = "";
                        } else {
                            chat2 = b2;
                            str = b2.bot ? qo6.M0(2131753111, null) : qo6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                pc9Var.P = dialog2 != null;
                pc9Var.t(chat2, null, str2, str, false, false);
                pc9Var.s(arrayList.contains(Long.valueOf(pc9Var.getDialogId())), dialogId == pc9Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            vl3 vl3Var = (vl3) view;
            vl3Var.T0 = this.Z != 0 && yg2.d0(i5, dialog.id);
            vl3Var.w2 = false;
            vl3Var.x2 = false;
            if (this.h == 0 && an.S1()) {
                vl3Var.setDialogSelected(dialog.id == this.s);
            }
            vl3Var.a0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && zp3Var.R0 && zp3Var.U0 != 0 && dialog.top_message == 0) {
                qp7 I = I();
                vl3Var.setCustomMessage((I == null || I.d()) ? qo6.M0(2131745823, null) : null);
            } else if (i == 1 && zp3Var.R0 && zp3Var.T0 != 0 && dialog.top_message == 0) {
                qp7 I2 = I();
                if (I2 == null || I2.d()) {
                    vl3Var.setCustomMessage(dm3.v(zp3Var.T0));
                } else {
                    vl3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && zp3Var.V0 != 0 && dialog.top_message == 0) {
                qp7 I3 = I();
                if (I3 == null || I3.d()) {
                    vl3Var.setCustomMessage(dm3.v(zp3Var.V0));
                } else {
                    vl3Var.setCustomMessage(null);
                }
            } else {
                vl3Var.setCustomMessage(null);
            }
            vl3Var.c0(dialog, this.h, this.r);
            if (vl3Var.getMeasuredHeight() > 0 && vl3Var.getMeasuredHeight() != vl3Var.A()) {
                vl3Var.requestLayout();
            }
            boolean z = vl3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                vl3Var.e = z2;
                vl3Var.requestLayout();
            }
            hq3 hq3Var = this.T;
            if (hq3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = hq3Var.d;
                if (!hq3Var.a.contains(Long.valueOf(j)) && !hq3Var.b.contains(Long.valueOf(j)) && !hq3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((bm3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            xq3 xq3Var = (xq3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            lqd lqdVar = xq3Var.n;
            TextView textView = xq3Var.h;
            tj9 tj9Var = xq3Var.f;
            if (xq3Var.r != F) {
                xq3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = qo6.M0(2131747797, null);
                    textView.setText(qo6.M0(2131747799, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        tj9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(qo6.M0(2131750646, null));
                            str3 = qo6.M0(2131750645, null);
                        } else {
                            textView.setText(qo6.M0(2131750648, null));
                            str3 = qo6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        tj9Var.setAutoRepeat(true);
                        M0 = qo6.M0(2131750731, null);
                        textView.setText(qo6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        tj9Var.setAutoRepeat(false);
                        textView.setText(qo6.M0(2131750644, null));
                        str3 = qo6.M0(2131750643, null);
                    }
                    tj9Var.setVisibility(0);
                    if (xq3Var.r == 1) {
                        if (xq3Var.d) {
                            xq3Var.a = 1.0f;
                            String M02 = qo6.M0(2131747798, null);
                            if (an.S1() && !an.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            lqdVar.a(M02, true, false);
                            xq3Var.requestLayout();
                        } else {
                            xq3Var.a(true);
                        }
                    }
                    if (xq3Var.s != i3) {
                        tj9Var.f(i3, 100, 100, null);
                        tj9Var.d();
                        xq3Var.s = i3;
                    }
                    if (an.S1() && !an.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    lqdVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                tj9Var.setVisibility(0);
                if (xq3Var.r == 1) {
                }
                if (xq3Var.s != i3) {
                }
                if (an.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                lqdVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    xq3Var.setOnUtyanAnimationEndListener(new dq3(this, objArr == true ? 1 : 0));
                    xq3Var.setOnUtyanAnimationUpdateListener(new ey(this, b));
                    if (!xq3Var.d && this.f == 0) {
                        zp3Var.b5(0.0f);
                        for (yp3 yp3Var : zp3Var.i0) {
                            ((xh6) yp3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                xq3Var.a(false);
                            }
                        } else if (xq3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = xq3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            xq3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(xq3Var.a, 0.0f).setDuration(250L);
                            xq3Var.e = duration;
                            duration.setInterpolator(tz3.d);
                            xq3Var.e.addUpdateListener(new vq3(xq3Var, (byte) 1));
                            xq3Var.e.addListener(new wq3(xq3Var, (byte) 0));
                            xq3Var.e.start();
                        }
                    } else if (!xq3Var.d) {
                        xq3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((jfe) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            or5 or5Var = (or5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                or5Var.setText(qo6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742172, null));
            } else if (i == 0) {
                or5Var.setText(qo6.M0(2131748891, null));
            } else {
                or5Var.setText(qo6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        or5 or5Var2 = (or5) view;
                        or5Var2.setTextSize(14.0f);
                        if (or5Var2.getTextView() != null) {
                            qsd.X(or5Var2.getTextView(), ord.s6, null);
                        } else {
                            or5Var2.setTextColor(ord.v0(null, ord.s6, false));
                        }
                        qsd.h(ord.Y6, null, or5Var2);
                        byte b3 = ((up3) J(i)).a;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    or5Var2.setText(qo6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                or5Var2.setText(qo6.M0(2131747938, null));
                                break;
                            }
                        } else {
                            or5Var2.setText(qo6.M0(2131747939, null));
                            break;
                        }
                        break;
                    case 15:
                        ((jt9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((hr3) view).set(requestPeerType);
                        break;
                    case 17:
                        yq3 yq3Var = (yq3) view;
                        vic vicVar = ((iq3) this.Q.get(i)).i;
                        if (vicVar != null) {
                            int size = vicVar.missing_peers.size();
                            yq3Var.b(an.S2(qo6.G(size, "FolderUpdatesTitle", new Object[0]), ord.C6, 0, null, null), qo6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                mh5 mh5Var = (mh5) view;
                                if (zp3Var.R0) {
                                    if (i == 0) {
                                        mh5Var.setText(qo6.M0(zp3Var.U0 != 0 ? 2131745824 : 2131745822, null));
                                        break;
                                    } else {
                                        mh5Var.setText(qo6.M0(2131745821, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        mh5Var.setText(qo6.M0(2131750504, null));
                                        break;
                                    } else {
                                        mh5Var.setText(qo6.M0(2131745821, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                vl3 vl3Var2 = (vl3) view;
                                ql3 ql3Var = new ql3();
                                ql3Var.a = qo6.M0(2131744224, null);
                                ql3Var.b = qo6.M0(2131744225, null);
                                vl3Var2.w2 = false;
                                vl3Var2.x2 = false;
                                vl3Var2.setDialog(ql3Var);
                                if (vl3Var2.getMeasuredHeight() > 0 && vl3Var2.getMeasuredHeight() != vl3Var2.A()) {
                                    vl3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((or5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                vl3 vl3Var3 = (vl3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    vl3Var3.T0 = yg2.e0(i5, chat3);
                                    vl3Var3.setCustomMessageWithoutRebuild(qo6.G(chat3.participants_count, "Members", new Object[0]));
                                    vl3Var3.b0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    vl3Var3.T0 = yg2.f0(i5, user);
                                    vl3Var3.setCustomMessageWithoutRebuild(qo6.M0(2131753111, null));
                                    vl3Var3.b0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof hod)) {
                    return;
                }
                hod hodVar = (hod) view;
                int i13 = ord.k6;
                hodVar.g(i13, i13);
                if (requestPeerType == null) {
                    hodVar.o(R.drawable.msg_groups_create, qo6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    hodVar.o(R.drawable.msg_channel_create, qo6.M0(2131751675, null), true);
                } else {
                    hodVar.o(R.drawable.msg_groups_create, qo6.M0(2131751669, null), true);
                }
                hodVar.H = true;
                hodVar.setOffsetFromImage(75);
            }
        } else {
            xod xodVar = (xod) view;
            xodVar.setText(qo6.M0(2131743716, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            pj6 textView2 = xodVar.getTextView();
            if (textView2 != null) {
                qsd.x(textView2, this.S, ord.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(an.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, zp3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // rl3
    public final void u(vl3 vl3Var) {
        this.V.k5(vl3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [ga2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [it4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, vl3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, or5] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        View view;
        ?? it4Var;
        View view2;
        zp3 zp3Var = this.V;
        long j = this.Z;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    krdVar = null;
                    view = new pc9(context, null);
                } else {
                    krdVar = null;
                    ?? vl3Var = new vl3(zp3Var, this.c, false, this.J, null);
                    if (O()) {
                        eq3 eq3Var = new eq3(this, b);
                        vl3Var.M1 = true;
                        vl3Var.N1 = eq3Var;
                    }
                    vl3Var.setArchivedPullAnimation(this.P);
                    vl3Var.setPreloader(this.T);
                    vl3Var.setDialogCellDelegate(this);
                    vl3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        vl3Var.J = new dxa(vl3Var.getContext(), vl3Var, false, R.drawable.forward_to_stories, vl3Var.N4);
                        vl3Var.I = true;
                    }
                    if (j != 0) {
                        vl3Var.R0 = true;
                    }
                    view = vl3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    qsd.h(ord.X5, krdVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                it4Var.setViewType(r2);
                if (r2 == 18) {
                    it4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    it4Var.setItemsCount((int) ((an.q.y * 0.5f) / an.M(64.0f)));
                }
                view2 = it4Var;
                break;
            case 2:
                ?? or5Var = new or5(context);
                or5Var.setText(qo6.M0(2131745924, null));
                TextView textView = new TextView(context);
                sw2.t(textView, 1, 15.0f);
                g19.y(textView, ord.F6, null, null, 2131745923);
                byte b3 = 3;
                textView.setGravity((qo6.a0 ? 3 : 5) | 16);
                or5Var.addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new pk3(this, b3));
                view2 = or5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 12);
                qsd.h(ord.U6, null, b6Var);
                View view3 = new View(context);
                qsd.Z(view3, context, R.drawable.greydivider, ord.V6);
                b6Var.addView(view3, tzg.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                bm3 bm3Var = new bm3(context);
                ImageReceiver imageReceiver = new ImageReceiver(bm3Var);
                bm3Var.f = imageReceiver;
                bm3Var.h = new je0((krd) null);
                bm3Var.w = an.M(40.0f);
                bm3Var.I = an.M(10.0f);
                bm3Var.K = mfe.w0;
                ord.Q(context);
                imageReceiver.p0(an.M(26.0f));
                view2 = bm3Var;
                break;
            case 5:
                view2 = new xq3(context);
                break;
            case 6:
                view2 = new jfe(context, 8, 0, false);
                break;
            case 7:
                View or5Var2 = new or5(context);
                view2 = or5Var2;
                if (!zp3Var.R0) {
                    or5Var2.setPadding(0, 0, 0, an.M(12.0f));
                    view2 = or5Var2;
                    break;
                }
                break;
            case 8:
                View ivaVar = new iva(context, (de9) null);
                Drawable Y0 = ord.Y0(context, R.drawable.greydivider, ord.V6);
                kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.U6, false)), Y0);
                kr2Var.x = true;
                ivaVar.setBackgroundDrawable(kr2Var);
                E(ivaVar, Y0);
                view2 = ivaVar;
                break;
            case 9:
            case 12:
            default:
                View hodVar = new hod(context);
                view2 = hodVar;
                if (this.h == 15) {
                    qsd.h(ord.X5, null, hodVar);
                    view2 = hodVar;
                    break;
                }
                break;
            case 10:
                view2 = new jq3(this, context);
                break;
            case 11:
                View gq3Var = new gq3(this, context);
                Drawable Y02 = ord.Y0(context, R.drawable.greydivider, ord.V6);
                kr2 kr2Var2 = new kr2(new ColorDrawable(ord.v0(null, ord.U6, false)), Y02);
                kr2Var2.x = true;
                gq3Var.setBackgroundDrawable(kr2Var2);
                E(gq3Var, Y02);
                view2 = gq3Var;
                break;
            case 14:
                or5 or5Var3 = new or5(this.c, ord.Z6, 16, 0, false, null);
                or5Var3.setHeight(32);
                or5Var3.setClickable(false);
                view2 = or5Var3;
                break;
            case 15:
                jt9 jt9Var = new jt9(context);
                jt9Var.b = new ArrayList();
                jt9Var.setOrientation(1);
                qsd.h(ord.U6, null, jt9Var);
                view2 = jt9Var;
                break;
            case 16:
                view2 = new fq3(this, context);
                break;
            case 17:
                view2 = new yq3(context);
                break;
            case 18:
                it4Var = new ga2(context, r2);
                view2 = it4Var;
                break;
            case 19:
                ViewGroup jq3Var = new jq3(this, context);
                jq3Var.addView(new xt(this.c, this.J, null, new dq3(this, b2), null), tzg.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = jq3Var;
                break;
            case 20:
                view2 = new mh5(context, null);
                break;
            case 22:
                view2 = new or5(context);
                break;
            case 23:
                vl3 vl3Var2 = new vl3(zp3Var, this.c, false, this.J, null);
                if (j != 0) {
                    vl3Var2.R0 = true;
                    vl3Var2.S0 = true;
                }
                view2 = vl3Var2;
                break;
        }
        view2.setLayoutParams(new bp9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new yn9(view2);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof vl3) {
            vl3 vl3Var = (vl3) view;
            vl3Var.X(this.L, false);
            vl3Var.a0(this.y.contains(Long.valueOf(vl3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(vl3 vl3Var) {
    }

    public void v(vl3 vl3Var) {
    }
}
