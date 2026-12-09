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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class mm3 extends gf9 implements uh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public xl3 L;
    public fk3 M;
    public Drawable P;
    public final jm3 Q;
    public boolean R;
    public final bm3 S;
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
        boolean z = o21.a;
    }

    public mm3(bm3 bm3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = bm3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = bm3Var.a3;
        if (i2 == 0) {
            jm3 jm3Var = new jm3();
            jm3Var.a = new HashSet();
            jm3Var.b = new HashSet();
            jm3Var.c = new HashSet();
            jm3Var.d = new ArrayList();
            jm3Var.e = new vc(jm3Var, (byte) 29);
            this.Q = jm3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                lxb.x(view, drawable, nwb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        int i = nwb.a7;
        mc3 mc3Var = new mc3((byte) 19);
        mc3 mc3Var2 = new mc3((byte) 20);
        int P = lxb.P(i, -1, 0, 0.0f, null);
        mc3Var2.c(P, view);
        fxb w = lxb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = mc3Var;
        w.o = mc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
                    return (i == 0 || xi7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return xi7.s1(i2).W1.get(i3) ? 2 : 3;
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
            if (((km3) this.N.get(i)).c != null && ((km3) this.N.get(i)).c.id == j) {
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
            i = lu2.j(2, i, xi7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final di7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return xi7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        km3 km3Var = (km3) this.N.get(i);
        String str = km3Var.l;
        TLRPC.TL_contact tL_contact = km3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = km3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = km3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = km3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return xi7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = km3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(hf9 hf9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < hf9Var.getChildCount(); i++) {
            if (hf9Var.getChildAt(i) instanceof yh3) {
                ((yh3) hf9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < hf9Var.getCachedChildCount(); i2++) {
            if (hf9Var.Q(i2) instanceof yh3) {
                ((yh3) hf9Var.Q(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < hf9Var.getHiddenChildCount(); i3++) {
            if (hf9Var.X(i3) instanceof yh3) {
                ((yh3) hf9Var.X(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < hf9Var.getAttachedScrapChildCount(); i4++) {
            if (hf9Var.P(i4) instanceof yh3) {
                ((yh3) hf9Var.P(i4)).e = z;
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
                    Collections.sort(this.d, new tw2(xi7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !xi7.s1(this.G).s.isEmpty();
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
            uga v = xi7.s1(i10).v(j2);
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
                    M0 = kh6.M0(2131751836, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = kh6.M0(2131751833, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = kh6.M0(2131751834, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = kh6.M0(2131751831, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new km3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        ci7 ci7Var = (ci7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = ci7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new km3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = ci7Var.b;
                            if (chat != null) {
                                this.N.add(new km3(this, chat));
                            } else {
                                TLRPC.User user = ci7Var.c;
                                if (user != null) {
                                    this.N.add(new km3(this, user));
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
        xi7 s1 = xi7.s1(i10);
        int i14 = this.r;
        bm3 bm3Var = this.S;
        if (i9 != 0) {
            n3 = (ArrayList) s1.x.f(j2);
            if (n3 == null) {
                n3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            n3 = bm3Var.n3(i10, this.h, i14, this.H);
            if (n3 == null) {
                n3 = new ArrayList();
            }
        }
        int size4 = n3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && bm3Var.F3()) {
            lu2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.W1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !sx2.r(i10).n || sx2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(sx2.r(i10).f0);
            i = i9;
            long j3 = njc.h(i10).n;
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
        di7 I = I();
        if ((I == null || I.d()) && bm3Var.O0) {
            long j5 = bm3Var.R0;
            if (j5 == j) {
                j5 = bm3Var.Q0;
            }
            lu2.r(this, 20, this.N);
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
            this.N.add(new km3(this, 0, dialog));
            lu2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                ai7 ai7Var = (ai7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = ai7Var == null ? null : ai7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new km3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                lu2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < n3.size(); i5++) {
                    if (this.h == 2 && (n3.get(i5) instanceof wl3)) {
                        this.N.add(new km3(this, 14, (TLRPC.Dialog) n3.get(i5)));
                    } else {
                        this.N.add(new km3(this, 0, (TLRPC.Dialog) n3.get(i5)));
                    }
                }
                lu2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && bm3Var.I3(this.h);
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
                    lu2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new km3(this, F(), 0));
                }
                lu2.r(this, 8, this.N);
                lu2.r(this, 7, this.N);
                lu2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            lu2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new km3(this, F(), 0));
                        }
                        lu2.r(this, 8, this.N);
                        lu2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = n3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new km3(this, 0, (TLRPC.Dialog) n3.get(i19)));
                            i19++;
                        }
                        lu2.r(this, 8, arrayList2);
                        lu2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new km3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    lu2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        lu2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        lu2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < n3.size(); i21++) {
                            if (this.h == 2 && (n3.get(i21) instanceof wl3)) {
                                this.N.add(new km3(this, 14, (TLRPC.Dialog) n3.get(i21)));
                            } else {
                                this.N.add(new km3(this, 0, (TLRPC.Dialog) n3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!xi7.s1(i3).W1.get(i7)) {
                                if (this.f != 0) {
                                    lu2.r(this, 1, this.N);
                                }
                                lu2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                lu2.r(this, 11, this.N);
                            }
                            lu2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            lu2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new km3(this, F(), 0));
                        }
                    }
                    if (s1.K0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            km3 km3Var = (km3) this.N.get(i23);
                            if (km3Var.a == 0 && (dialog2 = km3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = xi7.s1(i3).s.size();
                    lu2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new km3(this, (TLRPC.RecentMeUrl) xi7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    lu2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        lu2.r(this, 7, this.N);
                        lu2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        lu2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            lu2.r(this, 12, this.N);
            if (this.n) {
                lu2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.K0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && bm3Var.S0 != j) {
            lu2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= n3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) n3.get(i26)).id == bm3Var.S0) {
                        dialog3 = (TLRPC.Dialog) n3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = bm3Var.S0;
            }
            z2 = false;
            this.N.add(new km3(this, 0, dialog3));
            lu2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            ai7 ai7Var2 = (ai7) s1.f0.get(I.a);
            if (ai7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new km3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < n3.size()) {
            }
            lu2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        ai7 ai7Var22 = (ai7) s1.f0.get(I.a);
        if (ai7Var22 == null) {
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
        lu2.r(this, 10, this.N);
    }

    public final void S(bk3 bk3Var) {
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
        d72 d72Var = new d72(this, arrayList2, (byte) 1);
        arrayList3.size();
        ap2 a = x58.a(d72Var, true);
        this.a0 = false;
        if (bk3Var != null) {
            bk3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // mf9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // mf9
    public final long c(int i) {
        return ((km3) this.N.get(i)).k;
    }

    @Override // mf9
    public final int d(int i) {
        return ((km3) this.N.get(i)).a;
    }

    @Override // mf9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // uh3
    public final void k(yh3 yh3Var) {
        int i = this.G;
        xi7.s1(i);
        if (xi7.s1(i).O1().J(yh3Var.getDialogId())) {
            bm3 bm3Var = this.S;
            bm3Var.getOrCreateStoryViewer().getClass();
            bm3Var.getOrCreateStoryViewer().H(bm3Var.getParentActivity(), yh3Var.getDialogId(), zeb.a((hf9) yh3Var.getParent()));
        }
    }

    @Override // uh3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // uh3
    public final void r() {
        reb O1 = xi7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, gi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new zeb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        int i5 = this.G;
        bm3 bm3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                m39 m39Var = (m39) view;
                long dialogId = m39Var.getDialogId();
                if (dialog.id != 0) {
                    chat = xi7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = xi7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!we2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? kh6.H(',', "Members", i7) : chat.has_geo ? kh6.M0(2131748377, null) : !we2.t0(chat) ? kh6.M0(2131748376, null).toLowerCase() : kh6.M0(2131748373, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? kh6.H(',', "Subscribers", i8) : !we2.t0(chat) ? kh6.M0(2131752292, null).toLowerCase() : kh6.M0(2131752281, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = bkc.r(X1);
                        if (bkc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? kh6.M0(2131753142, null) : kh6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                m39Var.M = dialog2 != null;
                m39Var.x(chat2, null, str2, str, false, false);
                m39Var.w(arrayList.contains(Long.valueOf(m39Var.getDialogId())), dialogId == m39Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            yh3 yh3Var = (yh3) view;
            yh3Var.Q0 = this.W != 0 && we2.d0(i5, dialog.id);
            yh3Var.s2 = false;
            yh3Var.t2 = false;
            if (this.h == 0 && bm.R1()) {
                yh3Var.setDialogSelected(dialog.id == this.s);
            }
            yh3Var.c0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && bm3Var.O0 && bm3Var.R0 != 0 && dialog.top_message == 0) {
                di7 I = I();
                yh3Var.setCustomMessage((I == null || I.d()) ? kh6.M0(2131745925, null) : null);
            } else if (i == 1 && bm3Var.O0 && bm3Var.Q0 != 0 && dialog.top_message == 0) {
                di7 I2 = I();
                if (I2 == null || I2.d()) {
                    yh3Var.setCustomMessage(gi3.v(bm3Var.Q0));
                } else {
                    yh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && bm3Var.S0 != 0 && dialog.top_message == 0) {
                di7 I3 = I();
                if (I3 == null || I3.d()) {
                    yh3Var.setCustomMessage(gi3.v(bm3Var.S0));
                } else {
                    yh3Var.setCustomMessage(null);
                }
            } else {
                yh3Var.setCustomMessage(null);
            }
            yh3Var.e0(dialog, this.h, this.r);
            if (yh3Var.getMeasuredHeight() > 0 && yh3Var.getMeasuredHeight() != yh3Var.E()) {
                yh3Var.requestLayout();
            }
            boolean z = yh3Var.e;
            boolean z2 = this.K;
            if (z != z2) {
                yh3Var.e = z2;
                yh3Var.requestLayout();
            }
            jm3 jm3Var = this.Q;
            if (jm3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = jm3Var.d;
                if (!jm3Var.a.contains(Long.valueOf(j)) && !jm3Var.b.contains(Long.valueOf(j)) && !jm3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((ei3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            zm3 zm3Var = (zm3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            kvb kvbVar = zm3Var.n;
            TextView textView = zm3Var.h;
            la9 la9Var = zm3Var.f;
            if (zm3Var.r != F) {
                zm3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = kh6.M0(2131747898, null);
                    textView.setText(kh6.M0(2131747900, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        la9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(kh6.M0(2131750681, null));
                            str3 = kh6.M0(2131750680, null);
                        } else {
                            textView.setText(kh6.M0(2131750683, null));
                            str3 = kh6.M0(2131750682, null);
                        }
                    } else if (F != 4) {
                        la9Var.setAutoRepeat(true);
                        M02 = kh6.M0(2131750766, null);
                        textView.setText(kh6.M0(2131750767, null));
                        i2 = R.raw.filter_new;
                    } else {
                        la9Var.setAutoRepeat(false);
                        textView.setText(kh6.M0(2131750679, null));
                        str3 = kh6.M0(2131750678, null);
                    }
                    la9Var.setVisibility(0);
                    if (zm3Var.r == 1) {
                        if (zm3Var.d) {
                            zm3Var.a = 1.0f;
                            String M03 = kh6.M0(2131747899, null);
                            if (bm.R1() && !bm.Q1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            kvbVar.a(M03, true, false);
                            zm3Var.requestLayout();
                        } else {
                            zm3Var.a(true);
                        }
                    }
                    if (zm3Var.s != i3) {
                        la9Var.f(i3, 100, 100, null);
                        la9Var.d();
                        zm3Var.s = i3;
                    }
                    if (bm.R1() && !bm.Q1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    kvbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                la9Var.setVisibility(0);
                if (zm3Var.r == 1) {
                }
                if (zm3Var.s != i3) {
                }
                if (bm.R1()) {
                    str3 = str3.replace('\n', ' ');
                }
                kvbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    zm3Var.setOnUtyanAnimationEndListener(new fm3(this, objArr == true ? 1 : 0));
                    zm3Var.setOnUtyanAnimationUpdateListener(new dx(this, b));
                    if (!zm3Var.d && this.f == 0) {
                        bm3Var.T4(0.0f);
                        for (am3 am3Var : bm3Var.f0) {
                            ((ra6) am3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                zm3Var.a(false);
                            }
                        } else if (zm3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = zm3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            zm3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(zm3Var.a, 0.0f).setDuration(250L);
                            zm3Var.e = duration;
                            duration.setInterpolator(pv3.d);
                            zm3Var.e.addUpdateListener(new xm3(zm3Var, (byte) 1));
                            zm3Var.e.addListener(new ym3(zm3Var, (byte) 0));
                            zm3Var.e.start();
                        }
                    } else if (!zm3Var.d) {
                        zm3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((kjc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            zk5 zk5Var = (zk5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                zk5Var.setText(kh6.M0((this.f == 0 && this.e) ? 2131751762 : 2131742317, null));
            } else if (i == 0) {
                zk5Var.setText(kh6.M0(2131748987, null));
            } else {
                zk5Var.setText(kh6.M0(2131748986, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        zk5 zk5Var2 = (zk5) view;
                        zk5Var2.setTextSize(14.0f);
                        if (zk5Var2.getTextView() != null) {
                            lxb.X(zk5Var2.getTextView(), nwb.y6, null);
                        } else {
                            zk5Var2.setTextColor(nwb.x0(null, nwb.y6, false));
                        }
                        lxb.h(nwb.e7, null, zk5Var2);
                        byte b2 = ((wl3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    zk5Var2.setText(kh6.M0(2131750732, null));
                                    break;
                                }
                            } else {
                                zk5Var2.setText(kh6.M0(2131748039, null));
                                break;
                            }
                        } else {
                            zk5Var2.setText(kh6.M0(2131748040, null));
                            break;
                        }
                        break;
                    case 15:
                        ((ek9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((jn3) view).set(requestPeerType);
                        break;
                    case 17:
                        an3 an3Var = (an3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((km3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            an3Var.b(bm.Q2(kh6.G(size, "FolderUpdatesTitle", new Object[0]), nwb.I6, 0, null, null), kh6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                bb5 bb5Var = (bb5) view;
                                if (bm3Var.O0) {
                                    if (i == 0) {
                                        bb5Var.setText(kh6.M0(bm3Var.R0 != 0 ? 2131745926 : 2131745924, null));
                                        break;
                                    } else {
                                        bb5Var.setText(kh6.M0(2131745923, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        bb5Var.setText(kh6.M0(2131750539, null));
                                        break;
                                    } else {
                                        bb5Var.setText(kh6.M0(2131745923, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                yh3 yh3Var2 = (yh3) view;
                                th3 th3Var = new th3();
                                th3Var.a = kh6.M0(2131744361, null);
                                th3Var.b = kh6.M0(2131744362, null);
                                yh3Var2.s2 = false;
                                yh3Var2.t2 = false;
                                yh3Var2.setDialog(th3Var);
                                if (yh3Var2.getMeasuredHeight() > 0 && yh3Var2.getMeasuredHeight() != yh3Var2.E()) {
                                    yh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((zk5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                yh3 yh3Var3 = (yh3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    yh3Var3.Q0 = we2.e0(i5, chat3);
                                    yh3Var3.setCustomMessageWithoutRebuild(kh6.G(chat3.participants_count, "Members", new Object[0]));
                                    yh3Var3.d0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    yh3Var3.Q0 = we2.f0(i5, user);
                                    yh3Var3.setCustomMessageWithoutRebuild(kh6.M0(2131753142, null));
                                    yh3Var3.d0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof gtb)) {
                    return;
                }
                gtb gtbVar = (gtb) view;
                int i13 = nwb.q6;
                gtbVar.g(i13, i13);
                if (requestPeerType == null) {
                    gtbVar.o(R.drawable.msg_groups_create, kh6.M0(2131751705, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    gtbVar.o(R.drawable.msg_channel_create, kh6.M0(2131751710, null), true);
                } else {
                    gtbVar.o(R.drawable.msg_groups_create, kh6.M0(2131751704, null), true);
                }
                gtbVar.y = true;
                gtbVar.setOffsetFromImage(75);
            }
        } else {
            wtb wtbVar = (wtb) view;
            wtbVar.setText(kh6.M0(2131743853, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            ic6 textView2 = wtbVar.getTextView();
            if (textView2 != null) {
                lxb.x(textView2, this.P, nwb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(bm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, bm3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // uh3
    public final void v(yh3 yh3Var) {
        this.S.c5(yh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [bo4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, ei3, rg0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [zm3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [kjc] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, zk5] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, ska] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [lm3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, im3] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View, zk5] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.view.View, android.widget.LinearLayout, ek9] */
    /* JADX WARN: Type inference failed for: r2v24, types: [hm3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [an3] */
    /* JADX WARN: Type inference failed for: r2v26, types: [q82] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.ViewGroup, lm3] */
    /* JADX WARN: Type inference failed for: r2v28, types: [bb5] */
    /* JADX WARN: Type inference failed for: r2v29, types: [zk5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.View, gtb] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, zk5] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        iwb iwbVar;
        ?? r2;
        yh3 yh3Var;
        byte b = 2;
        bm3 bm3Var = this.S;
        long j = this.W;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    iwbVar = null;
                    r2 = new m39(context, null);
                } else {
                    i2 = 15;
                    iwbVar = null;
                    yh3 yh3Var2 = new yh3(bm3Var, this.c, false, this.G, null);
                    if (O()) {
                        gm3 gm3Var = new gm3(this, b2);
                        yh3Var2.J1 = true;
                        yh3Var2.K1 = gm3Var;
                    }
                    yh3Var2.setArchivedPullAnimation(this.M);
                    yh3Var2.setPreloader(this.Q);
                    yh3Var2.setDialogCellDelegate(this);
                    yh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        yh3Var2.G = new pma(yh3Var2.getContext(), yh3Var2, false, R.drawable.forward_to_stories, yh3Var2.J4);
                        yh3Var2.F = true;
                    }
                    if (j != 0) {
                        yh3Var2.O0 = true;
                    }
                    r2 = yh3Var2;
                }
                if (this.h == i2) {
                    lxb.h(nwb.d6, iwbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new bo4(context, null);
                r2.setIsSingleCell(true);
                r3 = i == 13 ? (byte) 18 : (byte) 7;
                r2.setViewType(r3);
                if (r3 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((bm.q.y * 0.5f) / bm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? zk5Var = new zk5(context);
                zk5Var.setText(kh6.M0(2131746026, null));
                TextView textView = new TextView(context);
                lu2.s(textView, 1, 15.0f);
                js8.x(textView, nwb.L6, null, null, 2131746025);
                textView.setGravity((kh6.a0 ? 3 : 5) | 16);
                zk5Var.addView(textView, k1f.d(-1, -1.0f, (kh6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new kh3(this, b));
                yh3Var = zk5Var;
                r2 = yh3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                lxb.h(nwb.a7, null, r2);
                View view = new View(context);
                lxb.Z(view, context, R.drawable.greydivider, nwb.b7);
                r2.addView(view, k1f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new ei3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new zc0((iwb) null);
                r2.w = bm.M(40.0f);
                r2.F = bm.M(10.0f);
                r2.H = njc.t0;
                nwb.S(context);
                imageReceiver.q0(bm.M(26.0f));
                break;
            case 5:
                r2 = new zm3(context);
                break;
            case 6:
                r2 = new kjc(context, 8, 0, false);
                break;
            case 7:
                r2 = new zk5(context);
                if (!bm3Var.O0) {
                    r2.setPadding(0, 0, 0, bm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new ska(context, (op9) null);
                Drawable X0 = nwb.X0(context, R.drawable.greydivider, nwb.b7);
                zo2 zo2Var = new zo2(new ColorDrawable(nwb.x0(null, nwb.a7, false)), X0);
                zo2Var.x = true;
                r2.setBackgroundDrawable(zo2Var);
                E(r2, X0);
                break;
            case 9:
            case 12:
            default:
                r2 = new gtb(context);
                if (this.h == 15) {
                    lxb.h(nwb.d6, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new lm3(this, context);
                break;
            case 11:
                r2 = new im3(this, context);
                Drawable X02 = nwb.X0(context, R.drawable.greydivider, nwb.b7);
                zo2 zo2Var2 = new zo2(new ColorDrawable(nwb.x0(null, nwb.a7, false)), X02);
                zo2Var2.x = true;
                r2.setBackgroundDrawable(zo2Var2);
                E(r2, X02);
                break;
            case 14:
                r2 = new zk5(this.c, nwb.f7, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new ek9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                lxb.h(nwb.a7, null, r2);
                break;
            case 16:
                r2 = new hm3(this, context);
                break;
            case 17:
                r2 = new an3(context);
                break;
            case 18:
                r2 = new q82(context, r3);
                break;
            case 19:
                r2 = new lm3(this, context);
                r2.addView(new ws(this.c, this.G, null, new fm3(this, (byte) 1), null), k1f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new bb5(context, null);
                break;
            case 22:
                r2 = new zk5(context);
                break;
            case 23:
                yh3 yh3Var3 = new yh3(bm3Var, this.c, false, this.G, null);
                yh3Var = yh3Var3;
                if (j != 0) {
                    yh3Var3.O0 = true;
                    yh3Var3.P0 = true;
                    yh3Var = yh3Var3;
                }
                r2 = yh3Var;
                break;
        }
        r2.setLayoutParams(new uf9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new re9(r2);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof yh3) {
            yh3 yh3Var = (yh3) view;
            yh3Var.Z(this.I, false);
            yh3Var.c0(this.y.contains(Long.valueOf(yh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(yh3 yh3Var) {
    }

    public void w(yh3 yh3Var) {
    }
}
