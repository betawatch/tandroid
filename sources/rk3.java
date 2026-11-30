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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class rk3 extends qa9 implements wf3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public ck3 L;
    public ji3 M;
    public Drawable P;
    public final ok3 Q;
    public boolean R;
    public final gk3 S;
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
        boolean z = g11.a;
    }

    public rk3(gk3 gk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = gk3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = gk3Var.a3;
        if (i2 == 0) {
            ok3 ok3Var = new ok3();
            ok3Var.a = new HashSet();
            ok3Var.b = new HashSet();
            ok3Var.c = new HashSet();
            ok3Var.d = new ArrayList();
            ok3Var.e = new kc(ok3Var, (byte) 29);
            this.Q = ok3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                vsb.x(view, drawable, xrb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        int i = xrb.a7;
        pa3 pa3Var = new pa3((byte) 19);
        pa3 pa3Var2 = new pa3((byte) 20);
        int P = vsb.P(i, -1, 0, 0.0f, null);
        pa3Var2.a(P, view);
        psb w = vsb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = pa3Var;
        w.o = pa3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
            if (this.S.H3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.G;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || ef7.s1(i2).U1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return ef7.s1(i2).U1.get(i3) ? 2 : 3;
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
            if (((pk3) this.N.get(i)).c != null && ((pk3) this.N.get(i)).c.id == j) {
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
            i = ls2.k(2, i, ef7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ke7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return ef7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        pk3 pk3Var = (pk3) this.N.get(i);
        String str = pk3Var.l;
        TLRPC.TL_contact tL_contact = pk3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = pk3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = pk3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = pk3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return ef7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = pk3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(ra9 ra9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ra9Var.getChildCount(); i++) {
            if (ra9Var.getChildAt(i) instanceof ag3) {
                ((ag3) ra9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < ra9Var.getCachedChildCount(); i2++) {
            if (ra9Var.Q(i2) instanceof ag3) {
                ((ag3) ra9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < ra9Var.getHiddenChildCount(); i3++) {
            if (ra9Var.X(i3) instanceof ag3) {
                ((ag3) ra9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < ra9Var.getAttachedScrapChildCount(); i4++) {
            if (ra9Var.P(i4) instanceof ag3) {
                ((ag3) ra9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new xu2(ef7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !ef7.s1(this.G).s.isEmpty();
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
        ArrayList n3;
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
            a3d v = ef7.s1(i10).v(j2);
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
                    M0 = xd6.M0(2131751835, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = xd6.M0(2131751832, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = xd6.M0(2131751833, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = xd6.M0(2131751830, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new pk3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        je7 je7Var = (je7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = je7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new pk3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = je7Var.b;
                            if (chat != null) {
                                this.N.add(new pk3(this, chat));
                            } else {
                                TLRPC.User user = je7Var.c;
                                if (user != null) {
                                    this.N.add(new pk3(this, user));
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
        ef7 s1 = ef7.s1(i10);
        int i14 = this.r;
        gk3 gk3Var = this.S;
        if (i9 != 0) {
            n3 = (ArrayList) s1.x.f(j2);
            if (n3 == null) {
                n3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            n3 = gk3Var.n3(i10, this.h, i14, this.H);
            if (n3 == null) {
                n3 = new ArrayList();
            }
        }
        int size4 = n3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && gk3Var.E3()) {
            ls2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.U1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !wv2.r(i10).n || wv2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(wv2.r(i10).f0);
            i = i9;
            long j3 = wec.h(i10).n;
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
        ke7 I = I();
        if ((I == null || I.d()) && gk3Var.O0) {
            long j5 = gk3Var.R0;
            if (j5 == j) {
                j5 = gk3Var.Q0;
            }
            ls2.r(this, 20, this.N);
            int i17 = 0;
            while (true) {
                if (i17 >= n3.size()) {
                    i3 = i10;
                    dialog = null;
                    break;
                }
                i3 = i10;
                if (((TLRPC.Dialog) n3.get(i17)).id == j5) {
                    dialog = (TLRPC.Dialog) n3.get(i17);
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
            this.N.add(new pk3(this, 0, dialog));
            ls2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                he7 he7Var = (he7) s1.d0.get(I.a);
                tL_chatlists_chatlistUpdates = he7Var == null ? null : he7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new pk3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                ls2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < n3.size(); i5++) {
                    if (this.h == 2 && (n3.get(i5) instanceof bk3)) {
                        this.N.add(new pk3(this, 14, (TLRPC.Dialog) n3.get(i5)));
                    } else {
                        this.N.add(new pk3(this, 0, (TLRPC.Dialog) n3.get(i5)));
                    }
                }
                ls2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && gk3Var.H3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= n3.size()) {
                        break;
                    }
                    if (!(n3.get(i18) instanceof TLRPC.TL_dialogFolder)) {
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
                    ls2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new pk3(this, F(), 0));
                }
                ls2.r(this, 8, this.N);
                ls2.r(this, 7, this.N);
                ls2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            ls2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new pk3(this, F(), 0));
                        }
                        ls2.r(this, 8, this.N);
                        ls2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = n3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new pk3(this, 0, (TLRPC.Dialog) n3.get(i19)));
                            i19++;
                        }
                        ls2.r(this, 8, arrayList2);
                        ls2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new pk3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    ls2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        ls2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        ls2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < n3.size(); i21++) {
                            if (this.h == 2 && (n3.get(i21) instanceof bk3)) {
                                this.N.add(new pk3(this, 14, (TLRPC.Dialog) n3.get(i21)));
                            } else {
                                this.N.add(new pk3(this, 0, (TLRPC.Dialog) n3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!ef7.s1(i3).U1.get(i7)) {
                                if (this.f != 0) {
                                    ls2.r(this, 1, this.N);
                                }
                                ls2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                ls2.r(this, 11, this.N);
                            }
                            ls2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            ls2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new pk3(this, F(), 0));
                        }
                    }
                    if (s1.I0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            pk3 pk3Var = (pk3) this.N.get(i23);
                            if (pk3Var.a == 0 && (dialog2 = pk3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = ef7.s1(i3).s.size();
                    ls2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new pk3(this, (TLRPC.RecentMeUrl) ef7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    ls2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        ls2.r(this, 7, this.N);
                        ls2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        ls2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            ls2.r(this, 12, this.N);
            if (this.n) {
                ls2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.I0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && gk3Var.S0 != j) {
            ls2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= n3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) n3.get(i26)).id == gk3Var.S0) {
                        dialog3 = (TLRPC.Dialog) n3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = gk3Var.S0;
            }
            z2 = false;
            this.N.add(new pk3(this, 0, dialog3));
            ls2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            he7 he7Var2 = (he7) s1.d0.get(I.a);
            if (he7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new pk3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < n3.size()) {
            }
            ls2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        he7 he7Var22 = (he7) s1.d0.get(I.a);
        if (he7Var22 == null) {
        }
        if (tL_chatlists_chatlistUpdates != null) {
        }
        requestPeerType = this.U;
        if (requestPeerType != null) {
        }
        if (this.K) {
        }
        while (i5 < n3.size()) {
        }
        ls2.r(this, 10, this.N);
    }

    public final void S(fi3 fi3Var) {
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
        p52 p52Var = new p52(this, arrayList2, (byte) 1);
        arrayList3.size();
        kn2 a = g18.a(p52Var, true);
        this.a0 = false;
        if (fi3Var != null) {
            fi3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // xa9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // xa9
    public final long c(int i) {
        return ((pk3) this.N.get(i)).k;
    }

    @Override // xa9
    public final int d(int i) {
        return ((pk3) this.N.get(i)).a;
    }

    @Override // xa9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // wf3
    public final void k(ag3 ag3Var) {
        int i = this.G;
        ef7.s1(i);
        if (ef7.s1(i).O1().J(ag3Var.getDialogId())) {
            gk3 gk3Var = this.S;
            gk3Var.getOrCreateStoryViewer().getClass();
            gk3Var.getOrCreateStoryViewer().H(gk3Var.getParentActivity(), ag3Var.getDialogId(), hab.a((ra9) ag3Var.getParent()));
        }
    }

    @Override // wf3
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override // wf3
    public final void r() {
        z9b O1 = ef7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ig3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ig3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new hab(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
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
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        int i5 = this.G;
        gk3 gk3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                qy8 qy8Var = (qy8) view;
                long dialogId = qy8Var.getDialogId();
                if (dialog.id != 0) {
                    chat = ef7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = ef7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!gd2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? xd6.H(',', "Members", i7) : chat.has_geo ? xd6.M0(2131748388, null) : !gd2.t0(chat) ? xd6.M0(2131748387, null).toLowerCase() : xd6.M0(2131748384, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? xd6.H(',', "Subscribers", i8) : !gd2.t0(chat) ? xd6.M0(2131752291, null).toLowerCase() : xd6.M0(2131752280, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = ef7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = jfc.r(X1);
                        if (jfc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? xd6.M0(2131753141, null) : xd6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                qy8Var.N = dialog2 != null;
                qy8Var.z(chat2, null, str2, str, false, false);
                qy8Var.y(arrayList.contains(Long.valueOf(qy8Var.getDialogId())), dialogId == qy8Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            ag3 ag3Var = (ag3) view;
            ag3Var.R0 = this.W != 0 && gd2.d0(i5, dialog.id);
            ag3Var.t2 = false;
            ag3Var.u2 = false;
            if (this.h == 0 && hl.P1()) {
                ag3Var.setDialogSelected(dialog.id == this.s);
            }
            ag3Var.e0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && gk3Var.O0 && gk3Var.R0 != 0 && dialog.top_message == 0) {
                ke7 I = I();
                ag3Var.setCustomMessage((I == null || I.d()) ? xd6.M0(2131745980, null) : null);
            } else if (i == 1 && gk3Var.O0 && gk3Var.Q0 != 0 && dialog.top_message == 0) {
                ke7 I2 = I();
                if (I2 == null || I2.d()) {
                    ag3Var.setCustomMessage(ig3.v(gk3Var.Q0));
                } else {
                    ag3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && gk3Var.S0 != 0 && dialog.top_message == 0) {
                ke7 I3 = I();
                if (I3 == null || I3.d()) {
                    ag3Var.setCustomMessage(ig3.v(gk3Var.S0));
                } else {
                    ag3Var.setCustomMessage(null);
                }
            } else {
                ag3Var.setCustomMessage(null);
            }
            ag3Var.g0(dialog, this.h, this.r);
            if (ag3Var.getMeasuredHeight() > 0 && ag3Var.getMeasuredHeight() != ag3Var.H()) {
                ag3Var.requestLayout();
            }
            boolean z = ag3Var.f;
            boolean z2 = this.K;
            if (z != z2) {
                ag3Var.f = z2;
                ag3Var.requestLayout();
            }
            ok3 ok3Var = this.Q;
            if (ok3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = ok3Var.d;
                if (!ok3Var.a.contains(Long.valueOf(j)) && !ok3Var.b.contains(Long.valueOf(j)) && !ok3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((gg3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            el3 el3Var = (el3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            uqb uqbVar = el3Var.n;
            TextView textView = el3Var.h;
            s59 s59Var = el3Var.f;
            if (el3Var.r != F) {
                el3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = xd6.M0(2131747951, null);
                    textView.setText(xd6.M0(2131747953, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        s59Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(xd6.M0(2131750680, null));
                            str3 = xd6.M0(2131750679, null);
                        } else {
                            textView.setText(xd6.M0(2131750682, null));
                            str3 = xd6.M0(2131750681, null);
                        }
                    } else if (F != 4) {
                        s59Var.setAutoRepeat(true);
                        M02 = xd6.M0(2131750765, null);
                        textView.setText(xd6.M0(2131750766, null));
                        i2 = R.raw.filter_new;
                    } else {
                        s59Var.setAutoRepeat(false);
                        textView.setText(xd6.M0(2131750678, null));
                        str3 = xd6.M0(2131750677, null);
                    }
                    s59Var.setVisibility(0);
                    if (el3Var.r == 1) {
                        if (el3Var.d) {
                            el3Var.a = 1.0f;
                            String M03 = xd6.M0(2131747952, null);
                            if (hl.P1() && !hl.O1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            uqbVar.a(M03, true, false);
                            el3Var.requestLayout();
                        } else {
                            el3Var.a(true);
                        }
                    }
                    if (el3Var.s != i3) {
                        s59Var.f(i3, 100, 100, null);
                        s59Var.d();
                        el3Var.s = i3;
                    }
                    if (hl.P1() && !hl.O1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    uqbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                s59Var.setVisibility(0);
                if (el3Var.r == 1) {
                }
                if (el3Var.s != i3) {
                }
                if (hl.P1()) {
                    str3 = str3.replace('\n', ' ');
                }
                uqbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    el3Var.setOnUtyanAnimationEndListener(new kk3(this, objArr == true ? 1 : 0));
                    el3Var.setOnUtyanAnimationUpdateListener(new gw(this, b));
                    if (!el3Var.d && this.f == 0) {
                        gk3Var.S4(0.0f);
                        for (fk3 fk3Var : gk3Var.f0) {
                            ((e76) fk3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                el3Var.a(false);
                            }
                        } else if (el3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = el3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            el3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(el3Var.a, 0.0f).setDuration(250L);
                            el3Var.e = duration;
                            duration.setInterpolator(rt3.d);
                            el3Var.e.addUpdateListener(new cl3(el3Var, (byte) 1));
                            el3Var.e.addListener(new dl3(el3Var, (byte) 0));
                            el3Var.e.start();
                        }
                    } else if (!el3Var.d) {
                        el3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((tec) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            oh5 oh5Var = (oh5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                oh5Var.setText(xd6.M0((this.f == 0 && this.e) ? 2131751761 : 2131742376, null));
            } else if (i == 0) {
                oh5Var.setText(xd6.M0(2131748995, null));
            } else {
                oh5Var.setText(xd6.M0(2131748994, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        oh5 oh5Var2 = (oh5) view;
                        oh5Var2.setTextSize(14.0f);
                        if (oh5Var2.getTextView() != null) {
                            vsb.X(oh5Var2.getTextView(), xrb.y6, null);
                        } else {
                            oh5Var2.setTextColor(xrb.w0(null, xrb.y6, false));
                        }
                        vsb.h(xrb.e7, null, oh5Var2);
                        byte b2 = ((bk3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    oh5Var2.setText(xd6.M0(2131750731, null));
                                    break;
                                }
                            } else {
                                oh5Var2.setText(xd6.M0(2131748050, null));
                                break;
                            }
                        } else {
                            oh5Var2.setText(xd6.M0(2131748051, null));
                            break;
                        }
                        break;
                    case 15:
                        ((of9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((ol3) view).set(requestPeerType);
                        break;
                    case 17:
                        fl3 fl3Var = (fl3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((pk3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            fl3Var.b(hl.O2(xd6.G(size, "FolderUpdatesTitle", new Object[0]), xrb.I6, 0, null, null), xd6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                p75 p75Var = (p75) view;
                                if (gk3Var.O0) {
                                    if (i == 0) {
                                        p75Var.setText(xd6.M0(gk3Var.R0 != 0 ? 2131745981 : 2131745979, null));
                                        break;
                                    } else {
                                        p75Var.setText(xd6.M0(2131745978, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        p75Var.setText(xd6.M0(2131750538, null));
                                        break;
                                    } else {
                                        p75Var.setText(xd6.M0(2131745978, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                ag3 ag3Var2 = (ag3) view;
                                vf3 vf3Var = new vf3();
                                vf3Var.a = xd6.M0(2131744420, null);
                                vf3Var.b = xd6.M0(2131744421, null);
                                ag3Var2.t2 = false;
                                ag3Var2.u2 = false;
                                ag3Var2.setDialog(vf3Var);
                                if (ag3Var2.getMeasuredHeight() > 0 && ag3Var2.getMeasuredHeight() != ag3Var2.H()) {
                                    ag3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((oh5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                ag3 ag3Var3 = (ag3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    ag3Var3.R0 = gd2.e0(i5, chat3);
                                    ag3Var3.setCustomMessageWithoutRebuild(xd6.G(chat3.participants_count, "Members", new Object[0]));
                                    ag3Var3.f0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    ag3Var3.R0 = gd2.f0(i5, user);
                                    ag3Var3.setCustomMessageWithoutRebuild(xd6.M0(2131753141, null));
                                    ag3Var3.f0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof pob)) {
                    return;
                }
                pob pobVar = (pob) view;
                int i13 = xrb.q6;
                pobVar.g(i13, i13);
                if (requestPeerType == null) {
                    pobVar.o(R.drawable.msg_groups_create, xd6.M0(2131751704, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    pobVar.o(R.drawable.msg_channel_create, xd6.M0(2131751709, null), true);
                } else {
                    pobVar.o(R.drawable.msg_groups_create, xd6.M0(2131751703, null), true);
                }
                pobVar.y = true;
                pobVar.setOffsetFromImage(75);
            }
        } else {
            fpb fpbVar = (fpb) view;
            fpbVar.setText(xd6.M0(2131743912, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            v86 textView2 = fpbVar.getTextView();
            if (textView2 != null) {
                vsb.x(textView2, this.P, xrb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(hl.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, gk3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // wf3
    public final void u(ag3 ag3Var) {
        this.S.b5(ag3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [a72] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ul4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [ag3, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, oh5] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        View view;
        ?? ul4Var;
        View view2;
        gk3 gk3Var = this.S;
        long j = this.W;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    trbVar = null;
                    view = new qy8(context, null);
                } else {
                    trbVar = null;
                    ?? ag3Var = new ag3(gk3Var, this.c, false, this.G, null);
                    if (O()) {
                        lk3 lk3Var = new lk3(this, b);
                        ag3Var.K1 = true;
                        ag3Var.L1 = lk3Var;
                    }
                    ag3Var.setArchivedPullAnimation(this.M);
                    ag3Var.setPreloader(this.Q);
                    ag3Var.setDialogCellDelegate(this);
                    ag3Var.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        ag3Var.H = new fia(ag3Var.getContext(), ag3Var, false, R.drawable.forward_to_stories, ag3Var.K4);
                        ag3Var.G = true;
                    }
                    if (j != 0) {
                        ag3Var.P0 = true;
                    }
                    view = ag3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    vsb.h(xrb.d6, trbVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                ul4Var.setViewType(r2);
                if (r2 == 18) {
                    ul4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    ul4Var.setItemsCount((int) ((hl.q.y * 0.5f) / hl.M(64.0f)));
                }
                view2 = ul4Var;
                break;
            case 2:
                ?? oh5Var = new oh5(context);
                oh5Var.setText(xd6.M0(2131746079, null));
                TextView textView = new TextView(context);
                ls2.s(textView, 1, 15.0f);
                tn8.x(textView, xrb.L6, null, null, 2131746078);
                textView.setGravity((xd6.a0 ? 3 : 5) | 16);
                oh5Var.addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new yh3(this, b2));
                view2 = oh5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                vsb.h(xrb.a7, null, b6Var);
                View view3 = new View(context);
                vsb.Z(view3, context, R.drawable.greydivider, xrb.b7);
                b6Var.addView(view3, rwe.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                gg3 gg3Var = new gg3(context);
                ImageReceiver imageReceiver = new ImageReceiver(gg3Var);
                gg3Var.h = imageReceiver;
                gg3Var.n = new rb0((trb) null);
                gg3Var.x = hl.M(40.0f);
                gg3Var.G = hl.M(10.0f);
                gg3Var.I = wec.t0;
                xrb.S(context);
                imageReceiver.q0(hl.M(26.0f));
                view2 = gg3Var;
                break;
            case 5:
                view2 = new el3(context);
                break;
            case 6:
                view2 = new tec(context, 8, 0, false);
                break;
            case 7:
                View oh5Var2 = new oh5(context);
                view2 = oh5Var2;
                if (!gk3Var.O0) {
                    oh5Var2.setPadding(0, 0, 0, hl.M(12.0f));
                    view2 = oh5Var2;
                    break;
                }
                break;
            case 8:
                View kgaVar = new kga(context, (jl9) null);
                Drawable W0 = xrb.W0(context, R.drawable.greydivider, xrb.b7);
                jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), W0);
                jn2Var.x = true;
                kgaVar.setBackgroundDrawable(jn2Var);
                E(kgaVar, W0);
                view2 = kgaVar;
                break;
            case 9:
            case 12:
            default:
                View pobVar = new pob(context);
                view2 = pobVar;
                if (this.h == 15) {
                    vsb.h(xrb.d6, null, pobVar);
                    view2 = pobVar;
                    break;
                }
                break;
            case 10:
                view2 = new qk3(this, context);
                break;
            case 11:
                View nk3Var = new nk3(this, context);
                Drawable W02 = xrb.W0(context, R.drawable.greydivider, xrb.b7);
                jn2 jn2Var2 = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), W02);
                jn2Var2.x = true;
                nk3Var.setBackgroundDrawable(jn2Var2);
                E(nk3Var, W02);
                view2 = nk3Var;
                break;
            case 14:
                oh5 oh5Var3 = new oh5(this.c, xrb.f7, 16, 0, false, null);
                oh5Var3.setHeight(32);
                oh5Var3.setClickable(false);
                view2 = oh5Var3;
                break;
            case 15:
                of9 of9Var = new of9(context);
                of9Var.b = new ArrayList();
                of9Var.setOrientation(1);
                vsb.h(xrb.a7, null, of9Var);
                view2 = of9Var;
                break;
            case 16:
                view2 = new mk3(this, context);
                break;
            case 17:
                view2 = new fl3(context);
                break;
            case 18:
                ul4Var = new a72(context, r2);
                view2 = ul4Var;
                break;
            case 19:
                ViewGroup qk3Var = new qk3(this, context);
                qk3Var.addView(new yr(this.c, this.G, null, new kk3(this, b2), null), rwe.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = qk3Var;
                break;
            case 20:
                view2 = new p75(context, null);
                break;
            case 22:
                view2 = new oh5(context);
                break;
            case 23:
                ag3 ag3Var2 = new ag3(gk3Var, this.c, false, this.G, null);
                if (j != 0) {
                    ag3Var2.P0 = true;
                    ag3Var2.Q0 = true;
                }
                view2 = ag3Var2;
                break;
        }
        view2.setLayoutParams(new gb9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new ba9(view2);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ag3) {
            ag3 ag3Var = (ag3) view;
            ag3Var.c0(this.I, false);
            ag3Var.e0(this.y.contains(Long.valueOf(ag3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ag3 ag3Var) {
    }

    public void v(ag3 ag3Var) {
    }
}
