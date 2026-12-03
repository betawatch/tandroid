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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class cm3 extends kc9 implements ih3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public nl3 L;
    public vj3 M;
    public Drawable P;
    public final zl3 Q;
    public boolean R;
    public final rl3 S;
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
        boolean z = d21.a;
    }

    public cm3(rl3 rl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = rl3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = rl3Var.a3;
        if (i2 == 0) {
            zl3 zl3Var = new zl3();
            zl3Var.a = new HashSet();
            zl3Var.b = new HashSet();
            zl3Var.c = new HashSet();
            zl3Var.d = new ArrayList();
            zl3Var.e = new rc(zl3Var, (byte) 29);
            this.Q = zl3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                uub.x(view, drawable, wtb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        int i = wtb.a7;
        cc3 cc3Var = new cc3((byte) 19);
        cc3 cc3Var2 = new cc3((byte) 20);
        int P = uub.P(i, -1, 0, 0.0f, null);
        cc3Var2.a(P, view);
        oub w = uub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = cc3Var;
        w.o = cc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
                    return (i == 0 || yg7.s1(i2).U1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return yg7.s1(i2).U1.get(i3) ? 2 : 3;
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
            if (((am3) this.N.get(i)).c != null && ((am3) this.N.get(i)).c.id == j) {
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
            i = wt2.k(2, i, yg7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final eg7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return yg7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        am3 am3Var = (am3) this.N.get(i);
        String str = am3Var.l;
        TLRPC.TL_contact tL_contact = am3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = am3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = am3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = am3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return yg7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = am3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(lc9 lc9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < lc9Var.getChildCount(); i++) {
            if (lc9Var.getChildAt(i) instanceof mh3) {
                ((mh3) lc9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < lc9Var.getCachedChildCount(); i2++) {
            if (lc9Var.Q(i2) instanceof mh3) {
                ((mh3) lc9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < lc9Var.getHiddenChildCount(); i3++) {
            if (lc9Var.X(i3) instanceof mh3) {
                ((mh3) lc9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < lc9Var.getAttachedScrapChildCount(); i4++) {
            if (lc9Var.P(i4) instanceof mh3) {
                ((mh3) lc9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new jw2(yg7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !yg7.s1(this.G).s.isEmpty();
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
            c5d v = yg7.s1(i10).v(j2);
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
                    M0 = of6.M0(2131751835, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = of6.M0(2131751832, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = of6.M0(2131751833, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = of6.M0(2131751830, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new am3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        dg7 dg7Var = (dg7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = dg7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new am3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = dg7Var.b;
                            if (chat != null) {
                                this.N.add(new am3(this, chat));
                            } else {
                                TLRPC.User user = dg7Var.c;
                                if (user != null) {
                                    this.N.add(new am3(this, user));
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
        yg7 s1 = yg7.s1(i10);
        int i14 = this.r;
        rl3 rl3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = rl3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && rl3Var.F3()) {
            wt2.s(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.U1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !ix2.r(i10).n || ix2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(ix2.r(i10).f0);
            i = i9;
            long j3 = xgc.h(i10).n;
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
                if (j4 == j3 || s1.R.f(j4) != null) {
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
        eg7 I = I();
        if ((I == null || I.d()) && rl3Var.O0) {
            long j5 = rl3Var.R0;
            if (j5 == j) {
                j5 = rl3Var.Q0;
            }
            wt2.s(this, 20, this.N);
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
            this.N.add(new am3(this, 0, dialog));
            wt2.s(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                bg7 bg7Var = (bg7) s1.d0.get(I.a);
                tL_chatlists_chatlistUpdates = bg7Var == null ? null : bg7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new am3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                wt2.s(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof ml3)) {
                        this.N.add(new am3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new am3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                wt2.s(this, 10, this.N);
            }
            boolean z5 = j2 == j && rl3Var.I3(this.h);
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
                    wt2.s(this, 16, arrayList11);
                } else {
                    arrayList11.add(new am3(this, F(), 0));
                }
                wt2.s(this, 8, this.N);
                wt2.s(this, 7, this.N);
                wt2.s(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            wt2.s(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new am3(this, F(), 0));
                        }
                        wt2.s(this, 8, this.N);
                        wt2.s(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new am3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        wt2.s(this, 8, arrayList2);
                        wt2.s(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new am3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    wt2.s(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        wt2.s(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        wt2.s(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof ml3)) {
                                this.N.add(new am3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new am3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!yg7.s1(i3).U1.get(i7)) {
                                if (this.f != 0) {
                                    wt2.s(this, 1, this.N);
                                }
                                wt2.s(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                wt2.s(this, 11, this.N);
                            }
                            wt2.s(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            wt2.s(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new am3(this, F(), 0));
                        }
                    }
                    if (s1.I0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            am3 am3Var = (am3) this.N.get(i23);
                            if (am3Var.a == 0 && (dialog2 = am3Var.c) != null && s1.x2(dialog2.id)) {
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
                    int size8 = yg7.s1(i3).s.size();
                    wt2.s(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new am3(this, (TLRPC.RecentMeUrl) yg7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    wt2.s(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        wt2.s(this, 7, this.N);
                        wt2.s(this, 12, this.N);
                    } else if (i25 == 12) {
                        wt2.s(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            wt2.s(this, 12, this.N);
            if (this.n) {
                wt2.s(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.I0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && rl3Var.S0 != j) {
            wt2.s(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == rl3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = rl3Var.S0;
            }
            z2 = false;
            this.N.add(new am3(this, 0, dialog3));
            wt2.s(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            bg7 bg7Var2 = (bg7) s1.d0.get(I.a);
            if (bg7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new am3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            wt2.s(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        bg7 bg7Var22 = (bg7) s1.d0.get(I.a);
        if (bg7Var22 == null) {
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
        wt2.s(this, 10, this.N);
    }

    public final void S(rj3 rj3Var) {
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
        u62 u62Var = new u62(this, arrayList2, (byte) 1);
        arrayList3.size();
        qo2 a = a38.a(u62Var, true);
        this.a0 = false;
        if (rj3Var != null) {
            rj3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // rc9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // rc9
    public final long c(int i) {
        return ((am3) this.N.get(i)).k;
    }

    @Override // rc9
    public final int d(int i) {
        return ((am3) this.N.get(i)).a;
    }

    @Override // rc9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        int i = this.G;
        yg7.s1(i);
        if (yg7.s1(i).O1().J(mh3Var.getDialogId())) {
            rl3 rl3Var = this.S;
            rl3Var.getOrCreateStoryViewer().getClass();
            rl3Var.getOrCreateStoryViewer().H(rl3Var.getParentActivity(), mh3Var.getDialogId(), ecb.a((lc9) mh3Var.getParent()));
        }
    }

    @Override // ih3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // ih3
    public final void r() {
        wbb O1 = yg7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, uh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new ecb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        int i4 = od9Var.f;
        View view = od9Var.a;
        int i5 = this.G;
        rl3 rl3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                k09 k09Var = (k09) view;
                long dialogId = k09Var.getDialogId();
                if (dialog.id != 0) {
                    chat = yg7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = yg7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!ne2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? of6.H(',', "Members", i7) : chat.has_geo ? of6.M0(2131748385, null) : !ne2.t0(chat) ? of6.M0(2131748384, null).toLowerCase() : of6.M0(2131748381, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? of6.H(',', "Subscribers", i8) : !ne2.t0(chat) ? of6.M0(2131752291, null).toLowerCase() : of6.M0(2131752280, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = yg7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = lhc.r(X1);
                        if (lhc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? of6.M0(2131753141, null) : of6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                k09Var.N = dialog2 != null;
                k09Var.y(chat2, null, str2, str, false, false);
                k09Var.x(arrayList.contains(Long.valueOf(k09Var.getDialogId())), dialogId == k09Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            mh3 mh3Var = (mh3) view;
            mh3Var.R0 = this.W != 0 && ne2.d0(i5, dialog.id);
            mh3Var.t2 = false;
            mh3Var.u2 = false;
            if (this.h == 0 && ol.P1()) {
                mh3Var.setDialogSelected(dialog.id == this.s);
            }
            mh3Var.e0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && rl3Var.O0 && rl3Var.R0 != 0 && dialog.top_message == 0) {
                eg7 I = I();
                mh3Var.setCustomMessage((I == null || I.d()) ? of6.M0(2131745975, null) : null);
            } else if (i == 1 && rl3Var.O0 && rl3Var.Q0 != 0 && dialog.top_message == 0) {
                eg7 I2 = I();
                if (I2 == null || I2.d()) {
                    mh3Var.setCustomMessage(uh3.v(rl3Var.Q0));
                } else {
                    mh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && rl3Var.S0 != 0 && dialog.top_message == 0) {
                eg7 I3 = I();
                if (I3 == null || I3.d()) {
                    mh3Var.setCustomMessage(uh3.v(rl3Var.S0));
                } else {
                    mh3Var.setCustomMessage(null);
                }
            } else {
                mh3Var.setCustomMessage(null);
            }
            mh3Var.g0(dialog, this.h, this.r);
            if (mh3Var.getMeasuredHeight() > 0 && mh3Var.getMeasuredHeight() != mh3Var.I()) {
                mh3Var.requestLayout();
            }
            boolean z = mh3Var.f;
            boolean z2 = this.K;
            if (z != z2) {
                mh3Var.f = z2;
                mh3Var.requestLayout();
            }
            zl3 zl3Var = this.Q;
            if (zl3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = zl3Var.d;
                if (!zl3Var.a.contains(Long.valueOf(j)) && !zl3Var.b.contains(Long.valueOf(j)) && !zl3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((sh3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            pm3 pm3Var = (pm3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            tsb tsbVar = pm3Var.n;
            TextView textView = pm3Var.h;
            n79 n79Var = pm3Var.f;
            if (pm3Var.r != F) {
                pm3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = of6.M0(2131747946, null);
                    textView.setText(of6.M0(2131747948, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        n79Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(of6.M0(2131750680, null));
                            str3 = of6.M0(2131750679, null);
                        } else {
                            textView.setText(of6.M0(2131750682, null));
                            str3 = of6.M0(2131750681, null);
                        }
                    } else if (F != 4) {
                        n79Var.setAutoRepeat(true);
                        M02 = of6.M0(2131750765, null);
                        textView.setText(of6.M0(2131750766, null));
                        i2 = R.raw.filter_new;
                    } else {
                        n79Var.setAutoRepeat(false);
                        textView.setText(of6.M0(2131750678, null));
                        str3 = of6.M0(2131750677, null);
                    }
                    n79Var.setVisibility(0);
                    if (pm3Var.r == 1) {
                        if (pm3Var.d) {
                            pm3Var.a = 1.0f;
                            String M03 = of6.M0(2131747947, null);
                            if (ol.P1() && !ol.O1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            tsbVar.a(M03, true, false);
                            pm3Var.requestLayout();
                        } else {
                            pm3Var.a(true);
                        }
                    }
                    if (pm3Var.s != i3) {
                        n79Var.f(i3, 100, 100, null);
                        n79Var.d();
                        pm3Var.s = i3;
                    }
                    if (ol.P1() && !ol.O1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    tsbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                n79Var.setVisibility(0);
                if (pm3Var.r == 1) {
                }
                if (pm3Var.s != i3) {
                }
                if (ol.P1()) {
                    str3 = str3.replace('\n', ' ');
                }
                tsbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    pm3Var.setOnUtyanAnimationEndListener(new vl3(this, objArr == true ? 1 : 0));
                    pm3Var.setOnUtyanAnimationUpdateListener(new sw(this, b));
                    if (!pm3Var.d && this.f == 0) {
                        rl3Var.T4(0.0f);
                        for (ql3 ql3Var : rl3Var.f0) {
                            ((u86) ql3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                pm3Var.a(false);
                            }
                        } else if (pm3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = pm3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            pm3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(pm3Var.a, 0.0f).setDuration(250L);
                            pm3Var.e = duration;
                            duration.setInterpolator(fv3.d);
                            pm3Var.e.addUpdateListener(new nm3(pm3Var, (byte) 1));
                            pm3Var.e.addListener(new om3(pm3Var, (byte) 0));
                            pm3Var.e.start();
                        }
                    } else if (!pm3Var.d) {
                        pm3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((ugc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            fj5 fj5Var = (fj5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                fj5Var.setText(of6.M0((this.f == 0 && this.e) ? 2131751761 : 2131742370, null));
            } else if (i == 0) {
                fj5Var.setText(of6.M0(2131748995, null));
            } else {
                fj5Var.setText(of6.M0(2131748994, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        fj5 fj5Var2 = (fj5) view;
                        fj5Var2.setTextSize(14.0f);
                        if (fj5Var2.getTextView() != null) {
                            uub.X(fj5Var2.getTextView(), wtb.y6, null);
                        } else {
                            fj5Var2.setTextColor(wtb.w0(null, wtb.y6, false));
                        }
                        uub.h(wtb.e7, null, fj5Var2);
                        byte b2 = ((ml3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    fj5Var2.setText(of6.M0(2131750731, null));
                                    break;
                                }
                            } else {
                                fj5Var2.setText(of6.M0(2131748047, null));
                                break;
                            }
                        } else {
                            fj5Var2.setText(of6.M0(2131748048, null));
                            break;
                        }
                        break;
                    case 15:
                        ((hh9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((zm3) view).set(requestPeerType);
                        break;
                    case 17:
                        qm3 qm3Var = (qm3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((am3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            qm3Var.b(ol.O2(of6.G(size, "FolderUpdatesTitle", new Object[0]), wtb.I6, 0, null, null), of6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                g95 g95Var = (g95) view;
                                if (rl3Var.O0) {
                                    if (i == 0) {
                                        g95Var.setText(of6.M0(rl3Var.R0 != 0 ? 2131745976 : 2131745974, null));
                                        break;
                                    } else {
                                        g95Var.setText(of6.M0(2131745973, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        g95Var.setText(of6.M0(2131750538, null));
                                        break;
                                    } else {
                                        g95Var.setText(of6.M0(2131745973, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                mh3 mh3Var2 = (mh3) view;
                                hh3 hh3Var = new hh3();
                                hh3Var.a = of6.M0(2131744414, null);
                                hh3Var.b = of6.M0(2131744415, null);
                                mh3Var2.t2 = false;
                                mh3Var2.u2 = false;
                                mh3Var2.setDialog(hh3Var);
                                if (mh3Var2.getMeasuredHeight() > 0 && mh3Var2.getMeasuredHeight() != mh3Var2.I()) {
                                    mh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((fj5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                mh3 mh3Var3 = (mh3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    mh3Var3.R0 = ne2.e0(i5, chat3);
                                    mh3Var3.setCustomMessageWithoutRebuild(of6.G(chat3.participants_count, "Members", new Object[0]));
                                    mh3Var3.f0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    mh3Var3.R0 = ne2.f0(i5, user);
                                    mh3Var3.setCustomMessageWithoutRebuild(of6.M0(2131753141, null));
                                    mh3Var3.f0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof pqb)) {
                    return;
                }
                pqb pqbVar = (pqb) view;
                int i13 = wtb.q6;
                pqbVar.g(i13, i13);
                if (requestPeerType == null) {
                    pqbVar.o(R.drawable.msg_groups_create, of6.M0(2131751704, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    pqbVar.o(R.drawable.msg_channel_create, of6.M0(2131751709, null), true);
                } else {
                    pqbVar.o(R.drawable.msg_groups_create, of6.M0(2131751703, null), true);
                }
                pqbVar.y = true;
                pqbVar.setOffsetFromImage(75);
            }
        } else {
            frb frbVar = (frb) view;
            frbVar.setText(of6.M0(2131743906, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            ma6 textView2 = frbVar.getTextView();
            if (textView2 != null) {
                uub.x(textView2, this.P, wtb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(ol.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, rl3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // ih3
    public final void u(mh3 mh3Var) {
        this.S.c5(mh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [h82] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kn4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, mh3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, fj5] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        View view;
        ?? kn4Var;
        View view2;
        rl3 rl3Var = this.S;
        long j = this.W;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    rtbVar = null;
                    view = new k09(context, null);
                } else {
                    rtbVar = null;
                    ?? mh3Var = new mh3(rl3Var, this.c, false, this.G, null);
                    if (O()) {
                        wl3 wl3Var = new wl3(this, b);
                        mh3Var.K1 = true;
                        mh3Var.L1 = wl3Var;
                    }
                    mh3Var.setArchivedPullAnimation(this.M);
                    mh3Var.setPreloader(this.Q);
                    mh3Var.setDialogCellDelegate(this);
                    mh3Var.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        mh3Var.H = new aka(mh3Var.getContext(), mh3Var, false, R.drawable.forward_to_stories, mh3Var.K4);
                        mh3Var.G = true;
                    }
                    if (j != 0) {
                        mh3Var.P0 = true;
                    }
                    view = mh3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    uub.h(wtb.d6, rtbVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                kn4Var.setViewType(r2);
                if (r2 == 18) {
                    kn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    kn4Var.setItemsCount((int) ((ol.q.y * 0.5f) / ol.M(64.0f)));
                }
                view2 = kn4Var;
                break;
            case 2:
                ?? fj5Var = new fj5(context);
                fj5Var.setText(of6.M0(2131746074, null));
                TextView textView = new TextView(context);
                wt2.t(textView, 1, 15.0f);
                np8.x(textView, wtb.L6, null, null, 2131746073);
                textView.setGravity((of6.a0 ? 3 : 5) | 16);
                fj5Var.addView(textView, sye.d(-1, -1.0f, (of6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kj3(this, b2));
                view2 = fj5Var;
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
                sh3 sh3Var = new sh3(context);
                ImageReceiver imageReceiver = new ImageReceiver(sh3Var);
                sh3Var.h = imageReceiver;
                sh3Var.n = new oc0((rtb) null);
                sh3Var.x = ol.M(40.0f);
                sh3Var.G = ol.M(10.0f);
                sh3Var.I = xgc.t0;
                wtb.S(context);
                imageReceiver.q0(ol.M(26.0f));
                view2 = sh3Var;
                break;
            case 5:
                view2 = new pm3(context);
                break;
            case 6:
                view2 = new ugc(context, 8, 0, false);
                break;
            case 7:
                View fj5Var2 = new fj5(context);
                view2 = fj5Var2;
                if (!rl3Var.O0) {
                    fj5Var2.setPadding(0, 0, 0, ol.M(12.0f));
                    view2 = fj5Var2;
                    break;
                }
                break;
            case 8:
                View eiaVar = new eia(context, (cn9) null);
                Drawable W0 = wtb.W0(context, R.drawable.greydivider, wtb.b7);
                po2 po2Var = new po2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W0);
                po2Var.x = true;
                eiaVar.setBackgroundDrawable(po2Var);
                E(eiaVar, W0);
                view2 = eiaVar;
                break;
            case 9:
            case 12:
            default:
                View pqbVar = new pqb(context);
                view2 = pqbVar;
                if (this.h == 15) {
                    uub.h(wtb.d6, null, pqbVar);
                    view2 = pqbVar;
                    break;
                }
                break;
            case 10:
                view2 = new bm3(this, context);
                break;
            case 11:
                View yl3Var = new yl3(this, context);
                Drawable W02 = wtb.W0(context, R.drawable.greydivider, wtb.b7);
                po2 po2Var2 = new po2(new ColorDrawable(wtb.w0(null, wtb.a7, false)), W02);
                po2Var2.x = true;
                yl3Var.setBackgroundDrawable(po2Var2);
                E(yl3Var, W02);
                view2 = yl3Var;
                break;
            case 14:
                fj5 fj5Var3 = new fj5(this.c, wtb.f7, 16, 0, false, null);
                fj5Var3.setHeight(32);
                fj5Var3.setClickable(false);
                view2 = fj5Var3;
                break;
            case 15:
                hh9 hh9Var = new hh9(context);
                hh9Var.b = new ArrayList();
                hh9Var.setOrientation(1);
                uub.h(wtb.a7, null, hh9Var);
                view2 = hh9Var;
                break;
            case 16:
                view2 = new xl3(this, context);
                break;
            case 17:
                view2 = new qm3(context);
                break;
            case 18:
                kn4Var = new h82(context, r2);
                view2 = kn4Var;
                break;
            case 19:
                ViewGroup bm3Var = new bm3(this, context);
                bm3Var.addView(new ks(this.c, this.G, null, new vl3(this, b2), null), sye.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = bm3Var;
                break;
            case 20:
                view2 = new g95(context, null);
                break;
            case 22:
                view2 = new fj5(context);
                break;
            case 23:
                mh3 mh3Var2 = new mh3(rl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    mh3Var2.P0 = true;
                    mh3Var2.Q0 = true;
                }
                view2 = mh3Var2;
                break;
        }
        view2.setLayoutParams(new ad9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new vb9(view2);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            mh3Var.c0(this.I, false);
            mh3Var.e0(this.y.contains(Long.valueOf(mh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    @Override // ih3
    public void o(mh3 mh3Var) {
    }

    @Override // ih3
    public void v(mh3 mh3Var) {
    }
}
