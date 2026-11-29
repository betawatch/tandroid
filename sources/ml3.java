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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ml3 extends t99 implements tg3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public xk3 L;
    public ej3 M;
    public Drawable P;
    public final jl3 Q;
    public boolean R;
    public final bl3 S;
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
        boolean z = f21.a;
    }

    public ml3(bl3 bl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = bl3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = bl3Var.a3;
        if (i2 == 0) {
            jl3 jl3Var = new jl3();
            jl3Var.a = new HashSet();
            jl3Var.b = new HashSet();
            jl3Var.c = new HashSet();
            jl3Var.d = new ArrayList();
            jl3Var.e = new kd(jl3Var, (byte) 29);
            this.Q = jl3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                asb.x(view, drawable, brb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        int i = brb.a7;
        lb3 lb3Var = new lb3((byte) 19);
        lb3 lb3Var2 = new lb3((byte) 20);
        int P = asb.P(i, -1, 0, 0.0f, null);
        lb3Var2.a(P, view);
        urb w = asb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = lb3Var;
        w.o = lb3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
                    return (i == 0 || ye7.t1(i2).U1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return ye7.t1(i2).U1.get(i3) ? 2 : 3;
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
            if (((kl3) this.N.get(i)).c != null && ((kl3) this.N.get(i)).c.id == j) {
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
            i = ht2.k(2, i, ye7.t1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final ee7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return ye7.t1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        kl3 kl3Var = (kl3) this.N.get(i);
        String str = kl3Var.l;
        TLRPC.TL_contact tL_contact = kl3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = kl3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = kl3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = kl3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return ye7.t1(this.G).Y1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = kl3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(u99 u99Var, boolean z) {
        this.K = z;
        for (int i = 0; i < u99Var.getChildCount(); i++) {
            if (u99Var.getChildAt(i) instanceof xg3) {
                ((xg3) u99Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < u99Var.getCachedChildCount(); i2++) {
            if (u99Var.Q(i2) instanceof xg3) {
                ((xg3) u99Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < u99Var.getHiddenChildCount(); i3++) {
            if (u99Var.X(i3) instanceof xg3) {
                ((xg3) u99Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < u99Var.getAttachedScrapChildCount(); i4++) {
            if (u99Var.P(i4) instanceof xg3) {
                ((xg3) u99Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new sv2(ye7.t1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !ye7.t1(this.G).s.isEmpty();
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
            t1d v = ye7.t1(i10).v(j2);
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
                    M0 = nd6.M0(2131751811, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = nd6.M0(2131751808, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = nd6.M0(2131751809, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = nd6.M0(2131751806, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new kl3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        de7 de7Var = (de7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = de7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new kl3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = de7Var.b;
                            if (chat != null) {
                                this.N.add(new kl3(this, chat));
                            } else {
                                TLRPC.User user = de7Var.c;
                                if (user != null) {
                                    this.N.add(new kl3(this, user));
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
        ye7 t1 = ye7.t1(i10);
        int i14 = this.r;
        bl3 bl3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) t1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = bl3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && bl3Var.F3()) {
            ht2.s(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !t1.U1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (t1.E0() > 10 || !rw2.r(i10).n || rw2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(rw2.r(i10).f0);
            i = i9;
            long j3 = aec.h(i10).n;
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
                if (j4 == j3 || t1.R.f(j4) != null) {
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
        ee7 I = I();
        if ((I == null || I.d()) && bl3Var.O0) {
            long j5 = bl3Var.R0;
            if (j5 == j) {
                j5 = bl3Var.Q0;
            }
            ht2.s(this, 20, this.N);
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
            this.N.add(new kl3(this, 0, dialog));
            ht2.s(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                t1.F(I.a, false);
                be7 be7Var = (be7) t1.d0.get(I.a);
                tL_chatlists_chatlistUpdates = be7Var == null ? null : be7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new kl3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                ht2.s(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof wk3)) {
                        this.N.add(new kl3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new kl3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                ht2.s(this, 10, this.N);
            }
            boolean z5 = j2 == j && bl3Var.I3(this.h);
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
                    ht2.s(this, 16, arrayList11);
                } else {
                    arrayList11.add(new kl3(this, F(), 0));
                }
                ht2.s(this, 8, this.N);
                ht2.s(this, 7, this.N);
                ht2.s(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            ht2.s(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new kl3(this, F(), 0));
                        }
                        ht2.s(this, 8, this.N);
                        ht2.s(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new kl3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        ht2.s(this, 8, arrayList2);
                        ht2.s(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new kl3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    ht2.s(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        ht2.s(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        ht2.s(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof wk3)) {
                                this.N.add(new kl3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new kl3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!ye7.t1(i3).U1.get(i7)) {
                                if (this.f != 0) {
                                    ht2.s(this, 1, this.N);
                                }
                                ht2.s(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                ht2.s(this, 11, this.N);
                            }
                            ht2.s(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            ht2.s(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new kl3(this, F(), 0));
                        }
                    }
                    if (t1.I0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            kl3 kl3Var = (kl3) this.N.get(i23);
                            if (kl3Var.a == 0 && (dialog2 = kl3Var.c) != null && t1.z2(dialog2.id)) {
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
                    int size8 = ye7.t1(i3).s.size();
                    ht2.s(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new kl3(this, (TLRPC.RecentMeUrl) ye7.t1(i3).s.get(i24)));
                        i24++;
                    }
                    ht2.s(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        ht2.s(this, 7, this.N);
                        ht2.s(this, 12, this.N);
                    } else if (i25 == 12) {
                        ht2.s(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            ht2.s(this, 12, this.N);
            if (this.n) {
                ht2.s(this, 21, this.N);
            }
            if (!z3) {
            }
            if (t1.I0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && bl3Var.S0 != j) {
            ht2.s(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == bl3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = bl3Var.S0;
            }
            z2 = false;
            this.N.add(new kl3(this, 0, dialog3));
            ht2.s(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            t1.F(I.a, false);
            be7 be7Var2 = (be7) t1.d0.get(I.a);
            if (be7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new kl3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            ht2.s(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        t1.F(I.a, false);
        be7 be7Var22 = (be7) t1.d0.get(I.a);
        if (be7Var22 == null) {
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
        ht2.s(this, 10, this.N);
    }

    public final void S(aj3 aj3Var) {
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
        l62 l62Var = new l62(this, arrayList2, (byte) 1);
        arrayList3.size();
        ho2 a = l08.a(l62Var, true);
        this.a0 = false;
        if (aj3Var != null) {
            aj3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // aa9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // aa9
    public final long c(int i) {
        return ((kl3) this.N.get(i)).k;
    }

    @Override // aa9
    public final int d(int i) {
        return ((kl3) this.N.get(i)).a;
    }

    @Override // aa9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // tg3
    public final void k(xg3 xg3Var) {
        int i = this.G;
        ye7.t1(i);
        if (ye7.t1(i).P1().J(xg3Var.getDialogId())) {
            bl3 bl3Var = this.S;
            bl3Var.getOrCreateStoryViewer().getClass();
            bl3Var.getOrCreateStoryViewer().H(bl3Var.getParentActivity(), xg3Var.getDialogId(), i9b.a((u99) xg3Var.getParent()));
        }
    }

    @Override // tg3
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override // tg3
    public final void r() {
        z8b P1 = ye7.t1(this.G).P1();
        ArrayList arrayList = P1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = P1.D(0, fh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || P1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new i9b(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        int i5 = this.G;
        bl3 bl3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                rx8 rx8Var = (rx8) view;
                long dialogId = rx8Var.getDialogId();
                if (dialog.id != 0) {
                    chat = ye7.t1(i5).N0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (N0 = ye7.t1(i5).N0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = N0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!de2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? nd6.H(',', "Members", i7) : chat.has_geo ? nd6.M0(2131748364, null) : !de2.t0(chat) ? nd6.M0(2131748363, null).toLowerCase() : nd6.M0(2131748360, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? nd6.H(',', "Subscribers", i8) : !de2.t0(chat) ? nd6.M0(2131752267, null).toLowerCase() : nd6.M0(2131752256, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User Y1 = ye7.t1(i5).Y1(Long.valueOf(dialog.id));
                    if (Y1 != 0) {
                        String r = nec.r(Y1);
                        if (nec.B(Y1)) {
                            chat2 = Y1;
                            str = "";
                        } else {
                            chat2 = Y1;
                            str = Y1.bot ? nd6.M0(2131753117, null) : nd6.d0(i5, Y1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                rx8Var.N = dialog2 != null;
                rx8Var.z(chat2, null, str2, str, false, false);
                rx8Var.y(arrayList.contains(Long.valueOf(rx8Var.getDialogId())), dialogId == rx8Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            xg3 xg3Var = (xg3) view;
            xg3Var.R0 = this.W != 0 && de2.d0(i5, dialog.id);
            xg3Var.t2 = false;
            xg3Var.u2 = false;
            if (this.h == 0 && hm.O1()) {
                xg3Var.setDialogSelected(dialog.id == this.s);
            }
            xg3Var.e0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && bl3Var.O0 && bl3Var.R0 != 0 && dialog.top_message == 0) {
                ee7 I = I();
                xg3Var.setCustomMessage((I == null || I.d()) ? nd6.M0(2131745956, null) : null);
            } else if (i == 1 && bl3Var.O0 && bl3Var.Q0 != 0 && dialog.top_message == 0) {
                ee7 I2 = I();
                if (I2 == null || I2.d()) {
                    xg3Var.setCustomMessage(fh3.v(bl3Var.Q0));
                } else {
                    xg3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && bl3Var.S0 != 0 && dialog.top_message == 0) {
                ee7 I3 = I();
                if (I3 == null || I3.d()) {
                    xg3Var.setCustomMessage(fh3.v(bl3Var.S0));
                } else {
                    xg3Var.setCustomMessage(null);
                }
            } else {
                xg3Var.setCustomMessage(null);
            }
            xg3Var.g0(dialog, this.h, this.r);
            if (xg3Var.getMeasuredHeight() > 0 && xg3Var.getMeasuredHeight() != xg3Var.H()) {
                xg3Var.requestLayout();
            }
            boolean z = xg3Var.f;
            boolean z2 = this.K;
            if (z != z2) {
                xg3Var.f = z2;
                xg3Var.requestLayout();
            }
            jl3 jl3Var = this.Q;
            if (jl3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = jl3Var.d;
                if (!jl3Var.a.contains(Long.valueOf(j)) && !jl3Var.b.contains(Long.valueOf(j)) && !jl3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((dh3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            zl3 zl3Var = (zl3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            xpb xpbVar = zl3Var.n;
            TextView textView = zl3Var.h;
            t49 t49Var = zl3Var.f;
            if (zl3Var.r != F) {
                zl3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = nd6.M0(2131747927, null);
                    textView.setText(nd6.M0(2131747929, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        t49Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(nd6.M0(2131750656, null));
                            str3 = nd6.M0(2131750655, null);
                        } else {
                            textView.setText(nd6.M0(2131750658, null));
                            str3 = nd6.M0(2131750657, null);
                        }
                    } else if (F != 4) {
                        t49Var.setAutoRepeat(true);
                        M0 = nd6.M0(2131750741, null);
                        textView.setText(nd6.M0(2131750742, null));
                        i2 = R.raw.filter_new;
                    } else {
                        t49Var.setAutoRepeat(false);
                        textView.setText(nd6.M0(2131750654, null));
                        str3 = nd6.M0(2131750653, null);
                    }
                    t49Var.setVisibility(0);
                    if (zl3Var.r == 1) {
                        if (zl3Var.d) {
                            zl3Var.a = 1.0f;
                            String M02 = nd6.M0(2131747928, null);
                            if (hm.O1() && !hm.N1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            xpbVar.a(M02, true, false);
                            zl3Var.requestLayout();
                        } else {
                            zl3Var.a(true);
                        }
                    }
                    if (zl3Var.s != i3) {
                        t49Var.f(i3, 100, 100, null);
                        t49Var.d();
                        zl3Var.s = i3;
                    }
                    if (hm.O1() && !hm.N1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    xpbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                t49Var.setVisibility(0);
                if (zl3Var.r == 1) {
                }
                if (zl3Var.s != i3) {
                }
                if (hm.O1()) {
                    str3 = str3.replace('\n', ' ');
                }
                xpbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    zl3Var.setOnUtyanAnimationEndListener(new fl3(this, objArr == true ? 1 : 0));
                    zl3Var.setOnUtyanAnimationUpdateListener(new gx(this, b));
                    if (!zl3Var.d && this.f == 0) {
                        bl3Var.T4(0.0f);
                        for (al3 al3Var : bl3Var.f0) {
                            ((v66) al3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                zl3Var.a(false);
                            }
                        } else if (zl3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = zl3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            zl3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(zl3Var.a, 0.0f).setDuration(250L);
                            zl3Var.e = duration;
                            duration.setInterpolator(mu3.d);
                            zl3Var.e.addUpdateListener(new xl3(zl3Var, (byte) 1));
                            zl3Var.e.addListener(new yl3(zl3Var, (byte) 0));
                            zl3Var.e.start();
                        }
                    } else if (!zl3Var.d) {
                        zl3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((xdc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            fh5 fh5Var = (fh5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                fh5Var.setText(nd6.M0((this.f == 0 && this.e) ? 2131751737 : 2131742425, null));
            } else if (i == 0) {
                fh5Var.setText(nd6.M0(2131748971, null));
            } else {
                fh5Var.setText(nd6.M0(2131748970, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        fh5 fh5Var2 = (fh5) view;
                        fh5Var2.setTextSize(14.0f);
                        if (fh5Var2.getTextView() != null) {
                            asb.X(fh5Var2.getTextView(), brb.y6, null);
                        } else {
                            fh5Var2.setTextColor(brb.w0(null, brb.y6, false));
                        }
                        asb.h(brb.e7, null, fh5Var2);
                        byte b2 = ((wk3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    fh5Var2.setText(nd6.M0(2131750707, null));
                                    break;
                                }
                            } else {
                                fh5Var2.setText(nd6.M0(2131748026, null));
                                break;
                            }
                        } else {
                            fh5Var2.setText(nd6.M0(2131748027, null));
                            break;
                        }
                        break;
                    case 15:
                        ((re9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((jm3) view).set(requestPeerType);
                        break;
                    case 17:
                        am3 am3Var = (am3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((kl3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            am3Var.b(hm.N2(nd6.G(size, "FolderUpdatesTitle", new Object[0]), brb.I6, 0, null, null), nd6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                h75 h75Var = (h75) view;
                                if (bl3Var.O0) {
                                    if (i == 0) {
                                        h75Var.setText(nd6.M0(bl3Var.R0 != 0 ? 2131745957 : 2131745955, null));
                                        break;
                                    } else {
                                        h75Var.setText(nd6.M0(2131745954, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        h75Var.setText(nd6.M0(2131750514, null));
                                        break;
                                    } else {
                                        h75Var.setText(nd6.M0(2131745954, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                xg3 xg3Var2 = (xg3) view;
                                sg3 sg3Var = new sg3();
                                sg3Var.a = nd6.M0(2131744396, null);
                                sg3Var.b = nd6.M0(2131744397, null);
                                xg3Var2.t2 = false;
                                xg3Var2.u2 = false;
                                xg3Var2.setDialog(sg3Var);
                                if (xg3Var2.getMeasuredHeight() > 0 && xg3Var2.getMeasuredHeight() != xg3Var2.H()) {
                                    xg3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((fh5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                xg3 xg3Var3 = (xg3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    xg3Var3.R0 = de2.e0(i5, chat3);
                                    xg3Var3.setCustomMessageWithoutRebuild(nd6.G(chat3.participants_count, "Members", new Object[0]));
                                    xg3Var3.f0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    xg3Var3.R0 = de2.f0(i5, user);
                                    xg3Var3.setCustomMessageWithoutRebuild(nd6.M0(2131753117, null));
                                    xg3Var3.f0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof tnb)) {
                    return;
                }
                tnb tnbVar = (tnb) view;
                int i13 = brb.q6;
                tnbVar.g(i13, i13);
                if (requestPeerType == null) {
                    tnbVar.o(R.drawable.msg_groups_create, nd6.M0(2131751680, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    tnbVar.o(R.drawable.msg_channel_create, nd6.M0(2131751685, null), true);
                } else {
                    tnbVar.o(R.drawable.msg_groups_create, nd6.M0(2131751679, null), true);
                }
                tnbVar.y = true;
                tnbVar.setOffsetFromImage(75);
            }
        } else {
            job jobVar = (job) view;
            jobVar.setText(nd6.M0(2131743888, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            n86 textView2 = jobVar.getTextView();
            if (textView2 != null) {
                asb.x(textView2, this.P, brb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(hm.L(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, bl3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // tg3
    public final void u(xg3 xg3Var) {
        this.S.c5(xg3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [xl4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, dh3, jg0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [zl3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [xdc] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, fh5] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, kfa] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [ll3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, il3] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View, fh5] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.view.View, android.widget.LinearLayout, re9] */
    /* JADX WARN: Type inference failed for: r2v24, types: [hl3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [am3] */
    /* JADX WARN: Type inference failed for: r2v26, types: [w72] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.ViewGroup, ll3] */
    /* JADX WARN: Type inference failed for: r2v28, types: [h75] */
    /* JADX WARN: Type inference failed for: r2v29, types: [fh5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.View, tnb] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, fh5] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        wqb wqbVar;
        ?? r2;
        xg3 xg3Var;
        byte b = 2;
        bl3 bl3Var = this.S;
        long j = this.W;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    wqbVar = null;
                    r2 = new rx8(context, null);
                } else {
                    i2 = 15;
                    wqbVar = null;
                    xg3 xg3Var2 = new xg3(bl3Var, this.c, false, this.G, null);
                    if (O()) {
                        gl3 gl3Var = new gl3(this, b2);
                        xg3Var2.K1 = true;
                        xg3Var2.L1 = gl3Var;
                    }
                    xg3Var2.setArchivedPullAnimation(this.M);
                    xg3Var2.setPreloader(this.Q);
                    xg3Var2.setDialogCellDelegate(this);
                    xg3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        xg3Var2.H = new gha(xg3Var2.getContext(), xg3Var2, false, R.drawable.forward_to_stories, xg3Var2.K4);
                        xg3Var2.G = true;
                    }
                    if (j != 0) {
                        xg3Var2.P0 = true;
                    }
                    r2 = xg3Var2;
                }
                if (this.h == i2) {
                    asb.h(brb.d6, wqbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new xl4(context, null);
                r2.setIsSingleCell(true);
                r3 = i == 13 ? (byte) 18 : (byte) 7;
                r2.setViewType(r3);
                if (r3 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((hm.q.y * 0.5f) / hm.L(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? fh5Var = new fh5(context);
                fh5Var.setText(nd6.M0(2131746055, null));
                TextView textView = new TextView(context);
                ht2.t(textView, 1, 15.0f);
                um8.x(textView, brb.L6, null, null, 2131746054);
                textView.setGravity((nd6.a0 ? 3 : 5) | 16);
                fh5Var.addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new jg3(this, b));
                xg3Var = fh5Var;
                r2 = xg3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                asb.h(brb.a7, null, r2);
                View view = new View(context);
                asb.Z(view, context, R.drawable.greydivider, brb.b7);
                r2.addView(view, dve.c(-1.0f, -1));
                break;
            case 4:
                r2 = new dh3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.h = imageReceiver;
                r2.n = new rc0((wqb) null);
                r2.x = hm.L(40.0f);
                r2.G = hm.L(10.0f);
                r2.I = aec.t0;
                brb.S(context);
                imageReceiver.q0(hm.L(26.0f));
                break;
            case 5:
                r2 = new zl3(context);
                break;
            case 6:
                r2 = new xdc(context, 8, 0, false);
                break;
            case 7:
                r2 = new fh5(context);
                if (!bl3Var.O0) {
                    r2.setPadding(0, 0, 0, hm.L(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new kfa(context, (mk9) null);
                Drawable W0 = brb.W0(context, R.drawable.greydivider, brb.b7);
                go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.a7, false)), W0);
                go2Var.x = true;
                r2.setBackgroundDrawable(go2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new tnb(context);
                if (this.h == 15) {
                    asb.h(brb.d6, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new ll3(this, context);
                break;
            case 11:
                r2 = new il3(this, context);
                Drawable W02 = brb.W0(context, R.drawable.greydivider, brb.b7);
                go2 go2Var2 = new go2(new ColorDrawable(brb.w0(null, brb.a7, false)), W02);
                go2Var2.x = true;
                r2.setBackgroundDrawable(go2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new fh5(this.c, brb.f7, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new re9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                asb.h(brb.a7, null, r2);
                break;
            case 16:
                r2 = new hl3(this, context);
                break;
            case 17:
                r2 = new am3(context);
                break;
            case 18:
                r2 = new w72(context, r3);
                break;
            case 19:
                r2 = new ll3(this, context);
                r2.addView(new ys(this.c, this.G, null, new fl3(this, (byte) 1), null), dve.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new h75(context, null);
                break;
            case 22:
                r2 = new fh5(context);
                break;
            case 23:
                xg3 xg3Var3 = new xg3(bl3Var, this.c, false, this.G, null);
                xg3Var = xg3Var3;
                if (j != 0) {
                    xg3Var3.P0 = true;
                    xg3Var3.Q0 = true;
                    xg3Var = xg3Var3;
                }
                r2 = xg3Var;
                break;
        }
        r2.setLayoutParams(new ja9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new e99(r2);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof xg3) {
            xg3 xg3Var = (xg3) view;
            xg3Var.c0(this.I, false);
            xg3Var.e0(this.y.contains(Long.valueOf(xg3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(xg3 xg3Var) {
    }

    public void v(xg3 xg3Var) {
    }
}
