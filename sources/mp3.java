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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class mp3 extends an9 implements uk3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public xo3 O;
    public fn3 P;
    public Drawable S;
    public final jp3 T;
    public boolean U;
    public final bp3 V;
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
        boolean z = g31.a;
    }

    public mp3(bp3 bp3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = bp3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = bp3Var.d3;
        if (i2 == 0) {
            jp3 jp3Var = new jp3();
            jp3Var.a = new HashSet();
            jp3Var.b = new HashSet();
            jp3Var.c = new HashSet();
            jp3Var.d = new ArrayList();
            jp3Var.e = new vc(jp3Var, (byte) 29);
            this.T = jp3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                m7c.x(view, drawable, j6c.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        int i = j6c.U6;
        ie3 ie3Var = new ie3((byte) 24);
        ie3 ie3Var2 = new ie3((byte) 25);
        int P = m7c.P(i, -1, 0, 0.0f, null);
        ie3Var2.d(P, view);
        g7c w = m7c.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ie3Var;
        w.o = ie3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
                    return (i == 0 || ep7.s1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return ep7.s1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((kp3) this.Q.get(i)).c != null && ((kp3) this.Q.get(i)).c.id == j) {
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
            i = xv2.l(2, i, ep7.s1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ko7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return ep7.s1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        kp3 kp3Var = (kp3) this.Q.get(i);
        String str = kp3Var.l;
        TLRPC.TL_contact tL_contact = kp3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = kp3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = kp3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = kp3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return ep7.s1(this.J).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = kp3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(bn9 bn9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < bn9Var.getChildCount(); i++) {
            if (bn9Var.getChildAt(i) instanceof yk3) {
                ((yk3) bn9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < bn9Var.getCachedChildCount(); i2++) {
            if (bn9Var.S(i2) instanceof yk3) {
                ((yk3) bn9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < bn9Var.getHiddenChildCount(); i3++) {
            if (bn9Var.Z(i3) instanceof yk3) {
                ((yk3) bn9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < bn9Var.getAttachedScrapChildCount(); i4++) {
            if (bn9Var.R(i4) instanceof yk3) {
                ((yk3) bn9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new iy2(ep7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !ep7.s1(this.J).s.isEmpty();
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
            zpa v = ep7.s1(i10).v(j2);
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
                    M0 = on6.M0(2131751837, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = on6.M0(2131751834, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = on6.M0(2131751835, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = on6.M0(2131751832, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new kp3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        jo7 jo7Var = (jo7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = jo7Var.d;
                        if (dialog4 != null) {
                            this.Q.add(new kp3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = jo7Var.b;
                            if (chat != null) {
                                this.Q.add(new kp3(this, chat));
                            } else {
                                TLRPC.User user = jo7Var.c;
                                if (user != null) {
                                    this.Q.add(new kp3(this, user));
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
        ep7 s1 = ep7.s1(i10);
        int i14 = this.r;
        bp3 bp3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) s1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = bp3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && bp3Var.N3()) {
            xv2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !s1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !gz2.r(i10).n || gz2.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(gz2.r(i10).i0);
            i = i9;
            long j3 = ztc.h(i10).n;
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
                if (j4 == j3 || s1.W.f(j4) != null) {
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
        ko7 I = I();
        if ((I == null || I.d()) && bp3Var.R0) {
            long j5 = bp3Var.U0;
            if (j5 == j) {
                j5 = bp3Var.T0;
            }
            xv2.r(this, 20, this.Q);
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
            this.Q.add(new kp3(this, 0, dialog));
            xv2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                go7 go7Var = (go7) s1.i0.get(I.a);
                tL_chatlists_chatlistUpdates = go7Var == null ? null : go7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new kp3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                xv2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof wo3)) {
                        this.Q.add(new kp3(this, 14, (TLRPC.Dialog) v3.get(i5)));
                    } else {
                        this.Q.add(new kp3(this, 0, (TLRPC.Dialog) v3.get(i5)));
                    }
                }
                xv2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && bp3Var.Q3(this.h);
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
                    xv2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new kp3(this, F(), 0));
                }
                xv2.r(this, 8, this.Q);
                xv2.r(this, 7, this.Q);
                xv2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            xv2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new kp3(this, F(), 0));
                        }
                        xv2.r(this, 8, this.Q);
                        xv2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new kp3(this, 0, (TLRPC.Dialog) v3.get(i19)));
                            i19++;
                        }
                        xv2.r(this, 8, arrayList2);
                        xv2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new kp3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    xv2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        xv2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        xv2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof wo3)) {
                                this.Q.add(new kp3(this, 14, (TLRPC.Dialog) v3.get(i21)));
                            } else {
                                this.Q.add(new kp3(this, 0, (TLRPC.Dialog) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!ep7.s1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    xv2.r(this, 1, this.Q);
                                }
                                xv2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                xv2.r(this, 11, this.Q);
                            }
                            xv2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            xv2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new kp3(this, F(), 0));
                        }
                    }
                    if (s1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            kp3 kp3Var = (kp3) this.Q.get(i23);
                            if (kp3Var.a == 0 && (dialog2 = kp3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = ep7.s1(i3).s.size();
                    xv2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new kp3(this, (TLRPC.RecentMeUrl) ep7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    xv2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        xv2.r(this, 7, this.Q);
                        xv2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        xv2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            xv2.r(this, 12, this.Q);
            if (this.n) {
                xv2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (s1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && bp3Var.V0 != j) {
            xv2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) v3.get(i26)).id == bp3Var.V0) {
                        dialog3 = (TLRPC.Dialog) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = bp3Var.V0;
            }
            z2 = false;
            this.Q.add(new kp3(this, 0, dialog3));
            xv2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            go7 go7Var2 = (go7) s1.i0.get(I.a);
            if (go7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.I = z;
                this.Q.add(new kp3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            xv2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        go7 go7Var22 = (go7) s1.i0.get(I.a);
        if (go7Var22 == null) {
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
        xv2.r(this, 10, this.Q);
    }

    public final void S(bn3 bn3Var) {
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
        c82 c82Var = new c82(this, arrayList2, (byte) 1);
        arrayList3.size();
        qq2 a = h18.a(c82Var, true);
        this.d0 = false;
        if (bn3Var != null) {
            bn3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // gn9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // gn9
    public final long c(int i) {
        return ((kp3) this.Q.get(i)).k;
    }

    @Override // gn9
    public final int d(int i) {
        return ((kp3) this.Q.get(i)).a;
    }

    @Override // gn9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // uk3
    public final void k(yk3 yk3Var) {
        int i = this.J;
        ep7.s1(i);
        if (ep7.s1(i).O1().J(yk3Var.getDialogId())) {
            bp3 bp3Var = this.V;
            bp3Var.getOrCreateStoryViewer().getClass();
            bp3Var.getOrCreateStoryViewer().H(bp3Var.getParentActivity(), yk3Var.getDialogId(), dob.a((bn9) yk3Var.getParent()));
        }
    }

    @Override // uk3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // uk3
    public final void r() {
        vnb O1 = ep7.s1(this.J).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, gl3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new dob(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLRPC.Chat chat;
        String str;
        TLRPC.Chat chat2;
        String str2;
        String H;
        TLRPC.Chat M0;
        String M02;
        int i2;
        String str3;
        int i3;
        int i4 = co9Var.f;
        View view = co9Var.a;
        int i5 = this.J;
        bp3 bp3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                cb9 cb9Var = (cb9) view;
                long dialogId = cb9Var.getDialogId();
                if (dialog.id != 0) {
                    chat = ep7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = ep7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!dg2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? on6.H(',', "Members", i7) : chat.has_geo ? on6.M0(2131748324, null) : !dg2.t0(chat) ? on6.M0(2131748323, null).toLowerCase() : on6.M0(2131748320, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? on6.H(',', "Subscribers", i8) : !dg2.t0(chat) ? on6.M0(2131752293, null).toLowerCase() : on6.M0(2131752282, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = muc.r(X1);
                        if (muc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? on6.M0(2131753143, null) : on6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                cb9Var.P = dialog2 != null;
                cb9Var.x(chat2, null, str2, str, false, false);
                cb9Var.w(arrayList.contains(Long.valueOf(cb9Var.getDialogId())), dialogId == cb9Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            yk3 yk3Var = (yk3) view;
            yk3Var.T0 = this.Z != 0 && dg2.d0(i5, dialog.id);
            yk3Var.v2 = false;
            yk3Var.w2 = false;
            if (this.h == 0 && cm.R1()) {
                yk3Var.setDialogSelected(dialog.id == this.s);
            }
            yk3Var.b0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && bp3Var.R0 && bp3Var.U0 != 0 && dialog.top_message == 0) {
                ko7 I = I();
                yk3Var.setCustomMessage((I == null || I.d()) ? on6.M0(2131745865, null) : null);
            } else if (i == 1 && bp3Var.R0 && bp3Var.T0 != 0 && dialog.top_message == 0) {
                ko7 I2 = I();
                if (I2 == null || I2.d()) {
                    yk3Var.setCustomMessage(gl3.v(bp3Var.T0));
                } else {
                    yk3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && bp3Var.V0 != 0 && dialog.top_message == 0) {
                ko7 I3 = I();
                if (I3 == null || I3.d()) {
                    yk3Var.setCustomMessage(gl3.v(bp3Var.V0));
                } else {
                    yk3Var.setCustomMessage(null);
                }
            } else {
                yk3Var.setCustomMessage(null);
            }
            yk3Var.d0(dialog, this.h, this.r);
            if (yk3Var.getMeasuredHeight() > 0 && yk3Var.getMeasuredHeight() != yk3Var.C()) {
                yk3Var.requestLayout();
            }
            boolean z = yk3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                yk3Var.e = z2;
                yk3Var.requestLayout();
            }
            jp3 jp3Var = this.T;
            if (jp3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = jp3Var.d;
                if (!jp3Var.a.contains(Long.valueOf(j)) && !jp3Var.b.contains(Long.valueOf(j)) && !jp3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((el3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            zp3 zp3Var = (zp3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            f5c f5cVar = zp3Var.n;
            TextView textView = zp3Var.h;
            ei9 ei9Var = zp3Var.f;
            if (zp3Var.r != F) {
                zp3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = on6.M0(2131747838, null);
                    textView.setText(on6.M0(2131747840, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        ei9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(on6.M0(2131750682, null));
                            str3 = on6.M0(2131750681, null);
                        } else {
                            textView.setText(on6.M0(2131750684, null));
                            str3 = on6.M0(2131750683, null);
                        }
                    } else if (F != 4) {
                        ei9Var.setAutoRepeat(true);
                        M02 = on6.M0(2131750767, null);
                        textView.setText(on6.M0(2131750768, null));
                        i2 = R.raw.filter_new;
                    } else {
                        ei9Var.setAutoRepeat(false);
                        textView.setText(on6.M0(2131750680, null));
                        str3 = on6.M0(2131750679, null);
                    }
                    ei9Var.setVisibility(0);
                    if (zp3Var.r == 1) {
                        if (zp3Var.d) {
                            zp3Var.a = 1.0f;
                            String M03 = on6.M0(2131747839, null);
                            if (cm.R1() && !cm.Q1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            f5cVar.a(M03, true, false);
                            zp3Var.requestLayout();
                        } else {
                            zp3Var.a(true);
                        }
                    }
                    if (zp3Var.s != i3) {
                        ei9Var.f(i3, 100, 100, null);
                        ei9Var.d();
                        zp3Var.s = i3;
                    }
                    if (cm.R1() && !cm.Q1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    f5cVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                ei9Var.setVisibility(0);
                if (zp3Var.r == 1) {
                }
                if (zp3Var.s != i3) {
                }
                if (cm.R1()) {
                    str3 = str3.replace('\n', ' ');
                }
                f5cVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    zp3Var.setOnUtyanAnimationEndListener(new fp3(this, objArr == true ? 1 : 0));
                    zp3Var.setOnUtyanAnimationUpdateListener(new fx(this, b));
                    if (!zp3Var.d && this.f == 0) {
                        bp3Var.b5(0.0f);
                        for (ap3 ap3Var : bp3Var.i0) {
                            ((ug6) ap3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                zp3Var.a(false);
                            }
                        } else if (zp3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = zp3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            zp3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(zp3Var.a, 0.0f).setDuration(250L);
                            zp3Var.e = duration;
                            duration.setInterpolator(ry3.d);
                            zp3Var.e.addUpdateListener(new xp3(zp3Var, (byte) 1));
                            zp3Var.e.addListener(new yp3(zp3Var, (byte) 0));
                            zp3Var.e.start();
                        }
                    } else if (!zp3Var.d) {
                        zp3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((wtc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            qq5 qq5Var = (qq5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                qq5Var.setText(on6.M0((this.f == 0 && this.e) ? 2131751763 : 2131742245, null));
            } else if (i == 0) {
                qq5Var.setText(on6.M0(2131748934, null));
            } else {
                qq5Var.setText(on6.M0(2131748933, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        qq5 qq5Var2 = (qq5) view;
                        qq5Var2.setTextSize(14.0f);
                        if (qq5Var2.getTextView() != null) {
                            m7c.X(qq5Var2.getTextView(), j6c.s6, null);
                        } else {
                            qq5Var2.setTextColor(j6c.v0(null, j6c.s6, false));
                        }
                        m7c.h(j6c.Y6, null, qq5Var2);
                        byte b2 = ((wo3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    qq5Var2.setText(on6.M0(2131750733, null));
                                    break;
                                }
                            } else {
                                qq5Var2.setText(on6.M0(2131747979, null));
                                break;
                            }
                        } else {
                            qq5Var2.setText(on6.M0(2131747980, null));
                            break;
                        }
                        break;
                    case 15:
                        ((yr9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((jq3) view).set(requestPeerType);
                        break;
                    case 17:
                        aq3 aq3Var = (aq3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((kp3) this.Q.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            aq3Var.b(cm.Q2(on6.G(size, "FolderUpdatesTitle", new Object[0]), j6c.C6, 0, null, null), on6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                og5 og5Var = (og5) view;
                                if (bp3Var.R0) {
                                    if (i == 0) {
                                        og5Var.setText(on6.M0(bp3Var.U0 != 0 ? 2131745866 : 2131745864, null));
                                        break;
                                    } else {
                                        og5Var.setText(on6.M0(2131745863, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        og5Var.setText(on6.M0(2131750540, null));
                                        break;
                                    } else {
                                        og5Var.setText(on6.M0(2131745863, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                yk3 yk3Var2 = (yk3) view;
                                tk3 tk3Var = new tk3();
                                tk3Var.a = on6.M0(2131744295, null);
                                tk3Var.b = on6.M0(2131744296, null);
                                yk3Var2.v2 = false;
                                yk3Var2.w2 = false;
                                yk3Var2.setDialog(tk3Var);
                                if (yk3Var2.getMeasuredHeight() > 0 && yk3Var2.getMeasuredHeight() != yk3Var2.C()) {
                                    yk3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((qq5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                yk3 yk3Var3 = (yk3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    yk3Var3.T0 = dg2.e0(i5, chat3);
                                    yk3Var3.setCustomMessageWithoutRebuild(on6.G(chat3.participants_count, "Members", new Object[0]));
                                    yk3Var3.c0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    yk3Var3.T0 = dg2.f0(i5, user);
                                    yk3Var3.setCustomMessageWithoutRebuild(on6.M0(2131753143, null));
                                    yk3Var3.c0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof b3c)) {
                    return;
                }
                b3c b3cVar = (b3c) view;
                int i13 = j6c.k6;
                b3cVar.g(i13, i13);
                if (requestPeerType == null) {
                    b3cVar.o(R.drawable.msg_groups_create, on6.M0(2131751706, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    b3cVar.o(R.drawable.msg_channel_create, on6.M0(2131751711, null), true);
                } else {
                    b3cVar.o(R.drawable.msg_groups_create, on6.M0(2131751705, null), true);
                }
                b3cVar.H = true;
                b3cVar.setOffsetFromImage(75);
            }
        } else {
            r3c r3cVar = (r3c) view;
            r3cVar.setText(on6.M0(2131743787, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            mi6 textView2 = r3cVar.getTextView();
            if (textView2 != null) {
                m7c.x(textView2, this.S, j6c.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(cm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, bp3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // uk3
    public final void u(yk3 yk3Var) {
        this.V.k5(yk3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [js4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, ch0, el3] */
    /* JADX WARN: Type inference failed for: r2v16, types: [zp3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [wtc] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, qq5] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, aua] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [lp3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, ip3] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View, qq5] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.view.View, android.widget.LinearLayout, yr9] */
    /* JADX WARN: Type inference failed for: r2v24, types: [hp3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [aq3] */
    /* JADX WARN: Type inference failed for: r2v26, types: [q92] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.ViewGroup, lp3] */
    /* JADX WARN: Type inference failed for: r2v28, types: [og5] */
    /* JADX WARN: Type inference failed for: r2v29, types: [qq5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.View, b3c] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, qq5] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        f6c f6cVar;
        ?? r2;
        yk3 yk3Var;
        byte b = 2;
        bp3 bp3Var = this.V;
        long j = this.Z;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    f6cVar = null;
                    r2 = new cb9(context, null);
                } else {
                    i2 = 15;
                    f6cVar = null;
                    yk3 yk3Var2 = new yk3(bp3Var, this.c, false, this.J, null);
                    if (O()) {
                        gp3 gp3Var = new gp3(this, b2);
                        yk3Var2.M1 = true;
                        yk3Var2.N1 = gp3Var;
                    }
                    yk3Var2.setArchivedPullAnimation(this.P);
                    yk3Var2.setPreloader(this.T);
                    yk3Var2.setDialogCellDelegate(this);
                    yk3Var2.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        yk3Var2.J = new wva(yk3Var2.getContext(), yk3Var2, false, R.drawable.forward_to_stories, yk3Var2.M4);
                        yk3Var2.I = true;
                    }
                    if (j != 0) {
                        yk3Var2.R0 = true;
                    }
                    r2 = yk3Var2;
                }
                if (this.h == i2) {
                    m7c.h(j6c.X5, f6cVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new js4(context, null);
                r2.setIsSingleCell(true);
                r3 = i == 13 ? (byte) 18 : (byte) 7;
                r2.setViewType(r3);
                if (r3 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((cm.q.y * 0.5f) / cm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? qq5Var = new qq5(context);
                qq5Var.setText(on6.M0(2131745966, null));
                TextView textView = new TextView(context);
                xv2.t(textView, 1, 15.0f);
                wz8.y(textView, j6c.F6, null, null, 2131745965);
                textView.setGravity((on6.a0 ? 3 : 5) | 16);
                qq5Var.addView(textView, zdf.d(-1, -1.0f, (on6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kk3(this, b));
                yk3Var = qq5Var;
                r2 = yk3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                m7c.h(j6c.U6, null, r2);
                View view = new View(context);
                m7c.Z(view, context, R.drawable.greydivider, j6c.V6);
                r2.addView(view, zdf.c(-1.0f, -1));
                break;
            case 4:
                r2 = new el3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new ld0((f6c) null);
                r2.w = cm.M(40.0f);
                r2.I = cm.M(10.0f);
                r2.K = ztc.w0;
                j6c.P(context);
                imageReceiver.p0(cm.M(26.0f));
                break;
            case 5:
                r2 = new zp3(context);
                break;
            case 6:
                r2 = new wtc(context, 8, 0, false);
                break;
            case 7:
                r2 = new qq5(context);
                if (!bp3Var.R0) {
                    r2.setPadding(0, 0, 0, cm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new aua(context, (le9) null);
                Drawable W0 = j6c.W0(context, R.drawable.greydivider, j6c.V6);
                pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), W0);
                pq2Var.x = true;
                r2.setBackgroundDrawable(pq2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new b3c(context);
                if (this.h == 15) {
                    m7c.h(j6c.X5, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new lp3(this, context);
                break;
            case 11:
                r2 = new ip3(this, context);
                Drawable W02 = j6c.W0(context, R.drawable.greydivider, j6c.V6);
                pq2 pq2Var2 = new pq2(new ColorDrawable(j6c.v0(null, j6c.U6, false)), W02);
                pq2Var2.x = true;
                r2.setBackgroundDrawable(pq2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new qq5(this.c, j6c.Z6, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new yr9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                m7c.h(j6c.U6, null, r2);
                break;
            case 16:
                r2 = new hp3(this, context);
                break;
            case 17:
                r2 = new aq3(context);
                break;
            case 18:
                r2 = new q92(context, r3);
                break;
            case 19:
                r2 = new lp3(this, context);
                r2.addView(new ys(this.c, this.J, null, new fp3(this, (byte) 1), null), zdf.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new og5(context, null);
                break;
            case 22:
                r2 = new qq5(context);
                break;
            case 23:
                yk3 yk3Var3 = new yk3(bp3Var, this.c, false, this.J, null);
                yk3Var = yk3Var3;
                if (j != 0) {
                    yk3Var3.R0 = true;
                    yk3Var3.S0 = true;
                    yk3Var = yk3Var3;
                }
                r2 = yk3Var;
                break;
        }
        r2.setLayoutParams(new on9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new lm9(r2);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof yk3) {
            yk3 yk3Var = (yk3) view;
            yk3Var.Z(this.L, false);
            yk3Var.b0(this.y.contains(Long.valueOf(yk3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(yk3 yk3Var) {
    }

    public void v(yk3 yk3Var) {
    }
}
