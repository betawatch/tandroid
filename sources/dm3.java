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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class dm3 extends lc9 implements jh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public ol3 L;
    public wj3 M;
    public Drawable P;
    public final am3 Q;
    public boolean R;
    public final sl3 S;
    public boolean T;
    public final TLRPC.RequestPeerType U;
    public boolean V;
    public final long W;
    public boolean a0;
    public final Context c;
    public ArrayList d;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public int X = 10;
    public final LongSparseIntArray Y = new LongSparseIntArray();
    public final HashMap Z = new HashMap();
    public int b0 = -1;

    static {
        boolean z = e21.a;
    }

    public dm3(sl3 sl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = sl3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = sl3Var.a3;
        if (i2 == 0) {
            am3 am3Var = new am3();
            am3Var.a = new HashSet();
            am3Var.b = new HashSet();
            am3Var.c = new HashSet();
            am3Var.d = new ArrayList();
            am3Var.e = new sc(am3Var, (byte) 29);
            this.Q = am3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                uub.x(view, drawable, wtb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        int i = wtb.a7;
        dc3 dc3Var = new dc3((byte) 19);
        dc3 dc3Var2 = new dc3((byte) 20);
        int P = uub.P(i, -1, 0, 0.0f, null);
        dc3Var2.a(P, view);
        oub w = uub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = dc3Var;
        w.o = dc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 1 || i == 5 || i == 3 || i == 8 || i == 7 || i == 10 || i == 11 || i == 13 || i == 15 || i == 16 || i == 18 || i == 19 || i == 20) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F() {
        boolean z;
        if (this.W == 0) {
            if (this.S.I3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.G;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || ah7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return ah7.s1(i2).W1.get(i3) ? 2 : 3;
                }
                if (i3 != 1) {
                    return this.d != null ? 1 : 0;
                }
                return 2;
            }
        }
        z = false;
        int i4 = this.h;
        int i22 = this.G;
        int i32 = this.r;
        if (!z) {
        }
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((bm3) this.N.get(i)).c != null && ((bm3) this.N.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.F) {
            i--;
        }
        if (this.E) {
            i = zt2.j(2, i, ah7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final gg7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return ah7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        bm3 bm3Var = (bm3) this.N.get(i);
        String str = bm3Var.l;
        TLRPC.TL_contact tL_contact = bm3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = bm3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = bm3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = bm3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return ah7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = bm3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(mc9 mc9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < mc9Var.getChildCount(); i++) {
            if (mc9Var.getChildAt(i) instanceof nh3) {
                ((nh3) mc9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < mc9Var.getCachedChildCount(); i2++) {
            if (mc9Var.Q(i2) instanceof nh3) {
                ((nh3) mc9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < mc9Var.getHiddenChildCount(); i3++) {
            if (mc9Var.X(i3) instanceof nh3) {
                ((nh3) mc9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < mc9Var.getAttachedScrapChildCount(); i4++) {
            if (mc9Var.P(i4) instanceof nh3) {
                ((nh3) mc9Var.P(i4)).f = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.G;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.J >= 2000) {
                this.J = SystemClock.elapsedRealtime();
                byte b = 1;
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new kw2(ah7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !ah7.s1(this.G).s.isEmpty();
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
        ArrayList o3;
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
        long j2 = this.W;
        int i9 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ArrayList arrayList6 = this.N;
        int i10 = this.G;
        if (i9 != 0) {
            arrayList6.clear();
            Q();
            d5d v = ah7.s1(i10).v(j2);
            ArrayList arrayList7 = (ArrayList) v.b;
            int size = arrayList7.size();
            ArrayList arrayList8 = (ArrayList) v.c;
            int size2 = arrayList8.size() + size;
            ArrayList arrayList9 = (ArrayList) v.d;
            int size3 = arrayList9.size() + size2;
            ArrayList arrayList10 = (ArrayList) v.e;
            this.f = arrayList10.size() + size3;
            this.V = false;
            int i11 = this.h == 3 ? 2 : 4;
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 == 0) {
                    M0 = qf6.M0(2131751835, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = qf6.M0(2131751832, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = qf6.M0(2131751833, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = qf6.M0(2131751830, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new bm3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        fg7 fg7Var = (fg7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = fg7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new bm3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = fg7Var.b;
                            if (chat != null) {
                                this.N.add(new bm3(this, chat));
                            } else {
                                TLRPC.User user = fg7Var.c;
                                if (user != null) {
                                    this.N.add(new bm3(this, user));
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
        ah7 s1 = ah7.s1(i10);
        int i14 = this.r;
        sl3 sl3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = sl3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && sl3Var.F3()) {
            zt2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.W1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !jx2.r(i10).n || jx2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(jx2.r(i10).f0);
            i = i9;
            long j3 = ygc.h(i10).n;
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
                if (j4 == j3 || s1.T.f(j4) != null) {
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
        gg7 I = I();
        if ((I == null || I.d()) && sl3Var.O0) {
            long j5 = sl3Var.R0;
            if (j5 == j) {
                j5 = sl3Var.Q0;
            }
            zt2.r(this, 20, this.N);
            int i17 = 0;
            while (true) {
                if (i17 >= o3.size()) {
                    i3 = i10;
                    dialog = null;
                    break;
                }
                i3 = i10;
                if (((TLRPC.Dialog) o3.get(i17)).id == j5) {
                    dialog = (TLRPC.Dialog) o3.get(i17);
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
            this.N.add(new bm3(this, 0, dialog));
            zt2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                dg7 dg7Var = (dg7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = dg7Var == null ? null : dg7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new bm3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                zt2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof nl3)) {
                        this.N.add(new bm3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new bm3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                zt2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && sl3Var.I3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= o3.size()) {
                        break;
                    }
                    if (!(o3.get(i18) instanceof TLRPC.TL_dialogFolder)) {
                        z6 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z5) {
                this.V = true;
                ArrayList arrayList11 = this.N;
                if (requestPeerType != null) {
                    zt2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new bm3(this, F(), 0));
                }
                zt2.r(this, 8, this.N);
                zt2.r(this, 7, this.N);
                zt2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            zt2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new bm3(this, F(), 0));
                        }
                        zt2.r(this, 8, this.N);
                        zt2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new bm3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        zt2.r(this, 8, arrayList2);
                        zt2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new bm3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    zt2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        zt2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        zt2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof nl3)) {
                                this.N.add(new bm3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new bm3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!ah7.s1(i3).W1.get(i7)) {
                                if (this.f != 0) {
                                    zt2.r(this, 1, this.N);
                                }
                                zt2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                zt2.r(this, 11, this.N);
                            }
                            zt2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            zt2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new bm3(this, F(), 0));
                        }
                    }
                    if (s1.K0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            bm3 bm3Var = (bm3) this.N.get(i23);
                            if (bm3Var.a == 0 && (dialog2 = bm3Var.c) != null && s1.y2(dialog2.id)) {
                                this.N.remove(i23);
                                i23--;
                            }
                            i23++;
                        }
                        return;
                    }
                    return;
                }
                if (this.E) {
                    int size8 = ah7.s1(i3).s.size();
                    zt2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new bm3(this, (TLRPC.RecentMeUrl) ah7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    zt2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        zt2.r(this, 7, this.N);
                        zt2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        zt2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            zt2.r(this, 12, this.N);
            if (this.n) {
                zt2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.K0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && sl3Var.S0 != j) {
            zt2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == sl3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = sl3Var.S0;
            }
            z2 = false;
            this.N.add(new bm3(this, 0, dialog3));
            zt2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            dg7 dg7Var2 = (dg7) s1.f0.get(I.a);
            if (dg7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new bm3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            zt2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        dg7 dg7Var22 = (dg7) s1.f0.get(I.a);
        if (dg7Var22 == null) {
        }
        if (tL_chatlists_chatlistUpdates != null) {
        }
        requestPeerType = this.U;
        if (requestPeerType != null) {
        }
        if (this.K) {
        }
        while (i5 < o3.size()) {
        }
        zt2.r(this, 10, this.N);
    }

    public final void S(sj3 sj3Var) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        arrayList.addAll(this.N);
        R();
        ArrayList arrayList2 = new ArrayList(this.N);
        ArrayList arrayList3 = this.O;
        this.N = arrayList3;
        v62 v62Var = new v62(this, arrayList2, (byte) 1);
        arrayList3.size();
        ro2 a = b38.a(v62Var, true);
        this.a0 = false;
        if (sj3Var != null) {
            sj3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // sc9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // sc9
    public final long c(int i) {
        return ((bm3) this.N.get(i)).k;
    }

    @Override // sc9
    public final int d(int i) {
        return ((bm3) this.N.get(i)).a;
    }

    @Override // sc9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // jh3
    public final void k(nh3 nh3Var) {
        int i = this.G;
        ah7.s1(i);
        if (ah7.s1(i).O1().J(nh3Var.getDialogId())) {
            sl3 sl3Var = this.S;
            sl3Var.getOrCreateStoryViewer().getClass();
            sl3Var.getOrCreateStoryViewer().H(sl3Var.getParentActivity(), nh3Var.getDialogId(), fcb.a((mc9) nh3Var.getParent()));
        }
    }

    @Override // jh3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // jh3
    public final void r() {
        xbb O1 = ah7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, vh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new fcb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        int i5 = this.G;
        sl3 sl3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                m09 m09Var = (m09) view;
                long dialogId = m09Var.getDialogId();
                if (dialog.id != 0) {
                    chat = ah7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = ah7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!oe2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? qf6.H(',', "Members", i7) : chat.has_geo ? qf6.M0(2131748385, null) : !oe2.t0(chat) ? qf6.M0(2131748384, null).toLowerCase() : qf6.M0(2131748381, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? qf6.H(',', "Subscribers", i8) : !oe2.t0(chat) ? qf6.M0(2131752291, null).toLowerCase() : qf6.M0(2131752280, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = ah7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = mhc.r(X1);
                        if (mhc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? qf6.M0(2131753141, null) : qf6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                m09Var.N = dialog2 != null;
                m09Var.y(chat2, null, str2, str, false, false);
                m09Var.x(arrayList.contains(Long.valueOf(m09Var.getDialogId())), dialogId == m09Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            nh3 nh3Var = (nh3) view;
            nh3Var.R0 = this.W != 0 && oe2.d0(i5, dialog.id);
            nh3Var.t2 = false;
            nh3Var.u2 = false;
            if (this.h == 0 && pl.Q1()) {
                nh3Var.setDialogSelected(dialog.id == this.s);
            }
            nh3Var.e0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && sl3Var.O0 && sl3Var.R0 != 0 && dialog.top_message == 0) {
                gg7 I = I();
                nh3Var.setCustomMessage((I == null || I.d()) ? qf6.M0(2131745973, null) : null);
            } else if (i == 1 && sl3Var.O0 && sl3Var.Q0 != 0 && dialog.top_message == 0) {
                gg7 I2 = I();
                if (I2 == null || I2.d()) {
                    nh3Var.setCustomMessage(vh3.v(sl3Var.Q0));
                } else {
                    nh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && sl3Var.S0 != 0 && dialog.top_message == 0) {
                gg7 I3 = I();
                if (I3 == null || I3.d()) {
                    nh3Var.setCustomMessage(vh3.v(sl3Var.S0));
                } else {
                    nh3Var.setCustomMessage(null);
                }
            } else {
                nh3Var.setCustomMessage(null);
            }
            nh3Var.g0(dialog, this.h, this.r);
            if (nh3Var.getMeasuredHeight() > 0 && nh3Var.getMeasuredHeight() != nh3Var.I()) {
                nh3Var.requestLayout();
            }
            boolean z = nh3Var.f;
            boolean z2 = this.K;
            if (z != z2) {
                nh3Var.f = z2;
                nh3Var.requestLayout();
            }
            am3 am3Var = this.Q;
            if (am3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = am3Var.d;
                if (!am3Var.a.contains(Long.valueOf(j)) && !am3Var.b.contains(Long.valueOf(j)) && !am3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((th3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            qm3 qm3Var = (qm3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            usb usbVar = qm3Var.n;
            TextView textView = qm3Var.h;
            o79 o79Var = qm3Var.f;
            if (qm3Var.r != F) {
                qm3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = qf6.M0(2131747946, null);
                    textView.setText(qf6.M0(2131747948, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        o79Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(qf6.M0(2131750680, null));
                            str3 = qf6.M0(2131750679, null);
                        } else {
                            textView.setText(qf6.M0(2131750682, null));
                            str3 = qf6.M0(2131750681, null);
                        }
                    } else if (F != 4) {
                        o79Var.setAutoRepeat(true);
                        M02 = qf6.M0(2131750765, null);
                        textView.setText(qf6.M0(2131750766, null));
                        i2 = R.raw.filter_new;
                    } else {
                        o79Var.setAutoRepeat(false);
                        textView.setText(qf6.M0(2131750678, null));
                        str3 = qf6.M0(2131750677, null);
                    }
                    o79Var.setVisibility(0);
                    if (qm3Var.r == 1) {
                        if (qm3Var.d) {
                            qm3Var.a = 1.0f;
                            String M03 = qf6.M0(2131747947, null);
                            if (pl.Q1() && !pl.P1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            usbVar.a(M03, true, false);
                            qm3Var.requestLayout();
                        } else {
                            qm3Var.a(true);
                        }
                    }
                    if (qm3Var.s != i3) {
                        o79Var.f(i3, 100, 100, null);
                        o79Var.d();
                        qm3Var.s = i3;
                    }
                    if (pl.Q1() && !pl.P1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    usbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                o79Var.setVisibility(0);
                if (qm3Var.r == 1) {
                }
                if (qm3Var.s != i3) {
                }
                if (pl.Q1()) {
                    str3 = str3.replace('\n', ' ');
                }
                usbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    qm3Var.setOnUtyanAnimationEndListener(new wl3(this, objArr == true ? 1 : 0));
                    qm3Var.setOnUtyanAnimationUpdateListener(new tw(this, b));
                    if (!qm3Var.d && this.f == 0) {
                        sl3Var.T4(0.0f);
                        for (rl3 rl3Var : sl3Var.f0) {
                            ((w86) rl3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                qm3Var.a(false);
                            }
                        } else if (qm3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = qm3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            qm3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(qm3Var.a, 0.0f).setDuration(250L);
                            qm3Var.e = duration;
                            duration.setInterpolator(gv3.d);
                            qm3Var.e.addUpdateListener(new om3(qm3Var, (byte) 1));
                            qm3Var.e.addListener(new pm3(qm3Var, (byte) 0));
                            qm3Var.e.start();
                        }
                    } else if (!qm3Var.d) {
                        qm3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((vgc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            hj5 hj5Var = (hj5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                hj5Var.setText(qf6.M0((this.f == 0 && this.e) ? 2131751761 : 2131742367, null));
            } else if (i == 0) {
                hj5Var.setText(qf6.M0(2131748995, null));
            } else {
                hj5Var.setText(qf6.M0(2131748994, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        hj5 hj5Var2 = (hj5) view;
                        hj5Var2.setTextSize(14.0f);
                        if (hj5Var2.getTextView() != null) {
                            uub.X(hj5Var2.getTextView(), wtb.y6, null);
                        } else {
                            hj5Var2.setTextColor(wtb.w0(null, wtb.y6, false));
                        }
                        uub.h(wtb.e7, null, hj5Var2);
                        byte b2 = ((nl3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    hj5Var2.setText(qf6.M0(2131750731, null));
                                    break;
                                }
                            } else {
                                hj5Var2.setText(qf6.M0(2131748047, null));
                                break;
                            }
                        } else {
                            hj5Var2.setText(qf6.M0(2131748048, null));
                            break;
                        }
                        break;
                    case 15:
                        ((ih9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((an3) view).set(requestPeerType);
                        break;
                    case 17:
                        rm3 rm3Var = (rm3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((bm3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            rm3Var.b(pl.P2(qf6.G(size, "FolderUpdatesTitle", new Object[0]), wtb.I6, 0, null, null), qf6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                i95 i95Var = (i95) view;
                                if (sl3Var.O0) {
                                    if (i == 0) {
                                        i95Var.setText(qf6.M0(sl3Var.R0 != 0 ? 2131745974 : 2131745972, null));
                                        break;
                                    } else {
                                        i95Var.setText(qf6.M0(2131745971, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        i95Var.setText(qf6.M0(2131750538, null));
                                        break;
                                    } else {
                                        i95Var.setText(qf6.M0(2131745971, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                nh3 nh3Var2 = (nh3) view;
                                ih3 ih3Var = new ih3();
                                ih3Var.a = qf6.M0(2131744411, null);
                                ih3Var.b = qf6.M0(2131744412, null);
                                nh3Var2.t2 = false;
                                nh3Var2.u2 = false;
                                nh3Var2.setDialog(ih3Var);
                                if (nh3Var2.getMeasuredHeight() > 0 && nh3Var2.getMeasuredHeight() != nh3Var2.I()) {
                                    nh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((hj5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                nh3 nh3Var3 = (nh3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    nh3Var3.R0 = oe2.e0(i5, chat3);
                                    nh3Var3.setCustomMessageWithoutRebuild(qf6.G(chat3.participants_count, "Members", new Object[0]));
                                    nh3Var3.f0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    nh3Var3.R0 = oe2.f0(i5, user);
                                    nh3Var3.setCustomMessageWithoutRebuild(qf6.M0(2131753141, null));
                                    nh3Var3.f0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof qqb)) {
                    return;
                }
                qqb qqbVar = (qqb) view;
                int i13 = wtb.q6;
                qqbVar.g(i13, i13);
                if (requestPeerType == null) {
                    qqbVar.o(R.drawable.msg_groups_create, qf6.M0(2131751704, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    qqbVar.o(R.drawable.msg_channel_create, qf6.M0(2131751709, null), true);
                } else {
                    qqbVar.o(R.drawable.msg_groups_create, qf6.M0(2131751703, null), true);
                }
                qqbVar.y = true;
                qqbVar.setOffsetFromImage(75);
            }
        } else {
            grb grbVar = (grb) view;
            grbVar.setText(qf6.M0(2131743903, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            oa6 textView2 = grbVar.getTextView();
            if (textView2 != null) {
                uub.x(textView2, this.P, wtb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(pl.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, sl3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // jh3
    public final void u(nh3 nh3Var) {
        this.S.c5(nh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [i82] */
    /* JADX WARN: Type inference failed for: r0v3, types: [mn4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, nh3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, hj5] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        View view;
        ?? mn4Var;
        View view2;
        sl3 sl3Var = this.S;
        long j = this.W;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    stbVar = null;
                    view = new m09(context, null);
                } else {
                    stbVar = null;
                    ?? nh3Var = new nh3(sl3Var, this.c, false, this.G, null);
                    if (O()) {
                        xl3 xl3Var = new xl3(this, b);
                        nh3Var.K1 = true;
                        nh3Var.L1 = xl3Var;
                    }
                    nh3Var.setArchivedPullAnimation(this.M);
                    nh3Var.setPreloader(this.Q);
                    nh3Var.setDialogCellDelegate(this);
                    nh3Var.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        nh3Var.H = new bka(nh3Var.getContext(), nh3Var, false, R.drawable.forward_to_stories, nh3Var.K4);
                        nh3Var.G = true;
                    }
                    if (j != 0) {
                        nh3Var.P0 = true;
                    }
                    view = nh3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    uub.h(wtb.d6, stbVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                mn4Var.setViewType(r2);
                if (r2 == 18) {
                    mn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    mn4Var.setItemsCount((int) ((pl.q.y * 0.5f) / pl.M(64.0f)));
                }
                view2 = mn4Var;
                break;
            case 2:
                ?? hj5Var = new hj5(context);
                hj5Var.setText(qf6.M0(2131746074, null));
                TextView textView = new TextView(context);
                zt2.s(textView, 1, 15.0f);
                op8.x(textView, wtb.L6, null, null, 2131746073);
                textView.setGravity((qf6.a0 ? 3 : 5) | 16);
                hj5Var.addView(textView, sye.d(-1, -1.0f, (qf6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new lj3(this, b2));
                view2 = hj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                uub.h(wtb.a7, null, b6Var);
                View view3 = new View(context);
                uub.Z(view3, context, R.drawable.greydivider, wtb.b7);
                b6Var.addView(view3, sye.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                th3 th3Var = new th3(context);
                ImageReceiver imageReceiver = new ImageReceiver(th3Var);
                th3Var.h = imageReceiver;
                th3Var.n = new pc0((stb) null);
                th3Var.x = pl.M(40.0f);
                th3Var.G = pl.M(10.0f);
                th3Var.I = ygc.t0;
                wtb.S(context);
                imageReceiver.q0(pl.M(26.0f));
                view2 = th3Var;
                break;
            case 5:
                view2 = new qm3(context);
                break;
            case 6:
                view2 = new vgc(context, 8, 0, false);
                break;
            case 7:
                View hj5Var2 = new hj5(context);
                view2 = hj5Var2;
                if (!sl3Var.O0) {
                    hj5Var2.setPadding(0, 0, 0, pl.M(12.0f));
                    view2 = hj5Var2;
                    break;
                }
                break;
            case 8:
                View fiaVar = new fia(context, (ep9) null);
                Drawable W0 = wtb.W0(context, R.drawable.greydivider, wtb.b7);
                qo2 qo2Var = new qo2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W0);
                qo2Var.x = true;
                fiaVar.setBackgroundDrawable(qo2Var);
                E(fiaVar, W0);
                view2 = fiaVar;
                break;
            case 9:
            case 12:
            default:
                View qqbVar = new qqb(context);
                view2 = qqbVar;
                if (this.h == 15) {
                    uub.h(wtb.d6, null, qqbVar);
                    view2 = qqbVar;
                    break;
                }
                break;
            case 10:
                view2 = new cm3(this, context);
                break;
            case 11:
                View zl3Var = new zl3(this, context);
                Drawable W02 = wtb.W0(context, R.drawable.greydivider, wtb.b7);
                qo2 qo2Var2 = new qo2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W02);
                qo2Var2.x = true;
                zl3Var.setBackgroundDrawable(qo2Var2);
                E(zl3Var, W02);
                view2 = zl3Var;
                break;
            case 14:
                hj5 hj5Var3 = new hj5(this.c, wtb.f7, 16, 0, false, null);
                hj5Var3.setHeight(32);
                hj5Var3.setClickable(false);
                view2 = hj5Var3;
                break;
            case 15:
                ih9 ih9Var = new ih9(context);
                ih9Var.b = new ArrayList();
                ih9Var.setOrientation(1);
                uub.h(wtb.a7, null, ih9Var);
                view2 = ih9Var;
                break;
            case 16:
                view2 = new yl3(this, context);
                break;
            case 17:
                view2 = new rm3(context);
                break;
            case 18:
                mn4Var = new i82(context, r2);
                view2 = mn4Var;
                break;
            case 19:
                ViewGroup cm3Var = new cm3(this, context);
                cm3Var.addView(new ls(this.c, this.G, null, new wl3(this, b2), null), sye.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = cm3Var;
                break;
            case 20:
                view2 = new i95(context, null);
                break;
            case 22:
                view2 = new hj5(context);
                break;
            case 23:
                nh3 nh3Var2 = new nh3(sl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    nh3Var2.P0 = true;
                    nh3Var2.Q0 = true;
                }
                view2 = nh3Var2;
                break;
        }
        view2.setLayoutParams(new bd9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new wb9(view2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof nh3) {
            nh3 nh3Var = (nh3) view;
            nh3Var.c0(this.I, false);
            nh3Var.e0(this.y.contains(Long.valueOf(nh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    @Override // jh3
    public void o(nh3 nh3Var) {
    }

    @Override // jh3
    public void v(nh3 nh3Var) {
    }
}
