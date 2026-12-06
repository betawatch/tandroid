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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class im3 extends be9 implements oh3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public tl3 L;
    public bk3 M;
    public Drawable P;
    public final fm3 Q;
    public boolean R;
    public final xl3 S;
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
        boolean z = j21.a;
    }

    public im3(xl3 xl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = xl3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = xl3Var.a3;
        if (i2 == 0) {
            fm3 fm3Var = new fm3();
            fm3Var.a = new HashSet();
            fm3Var.b = new HashSet();
            fm3Var.c = new HashSet();
            fm3Var.d = new ArrayList();
            fm3Var.e = new uc(fm3Var, (byte) 29);
            this.Q = fm3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                qwb.x(view, drawable, svb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        int i = svb.a7;
        hc3 hc3Var = new hc3((byte) 19);
        hc3 hc3Var2 = new hc3((byte) 20);
        int P = qwb.P(i, -1, 0, 0.0f, null);
        hc3Var2.e(P, view);
        kwb w = qwb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = hc3Var;
        w.o = hc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
                    return (i == 0 || qh7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return qh7.s1(i2).W1.get(i3) ? 2 : 3;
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
            if (((gm3) this.N.get(i)).c != null && ((gm3) this.N.get(i)).c.id == j) {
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
            i = gu2.j(2, i, qh7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final wg7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return qh7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        gm3 gm3Var = (gm3) this.N.get(i);
        String str = gm3Var.l;
        TLRPC.TL_contact tL_contact = gm3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = gm3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = gm3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = gm3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return qh7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = gm3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(ce9 ce9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ce9Var.getChildCount(); i++) {
            if (ce9Var.getChildAt(i) instanceof sh3) {
                ((sh3) ce9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ce9Var.getCachedChildCount(); i2++) {
            if (ce9Var.Q(i2) instanceof sh3) {
                ((sh3) ce9Var.Q(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ce9Var.getHiddenChildCount(); i3++) {
            if (ce9Var.X(i3) instanceof sh3) {
                ((sh3) ce9Var.X(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ce9Var.getAttachedScrapChildCount(); i4++) {
            if (ce9Var.P(i4) instanceof sh3) {
                ((sh3) ce9Var.P(i4)).e = z;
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
                    Collections.sort(this.d, new ow2(qh7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !qh7.s1(this.G).s.isEmpty();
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
            z6d v = qh7.s1(i10).v(j2);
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
                    M0 = fg6.M0(2131751836, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = fg6.M0(2131751833, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = fg6.M0(2131751834, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = fg6.M0(2131751831, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new gm3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        vg7 vg7Var = (vg7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = vg7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new gm3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = vg7Var.b;
                            if (chat != null) {
                                this.N.add(new gm3(this, chat));
                            } else {
                                TLRPC.User user = vg7Var.c;
                                if (user != null) {
                                    this.N.add(new gm3(this, user));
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
        qh7 s1 = qh7.s1(i10);
        int i14 = this.r;
        xl3 xl3Var = this.S;
        if (i9 != 0) {
            n3 = (ArrayList) s1.x.f(j2);
            if (n3 == null) {
                n3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            n3 = xl3Var.n3(i10, this.h, i14, this.H);
            if (n3 == null) {
                n3 = new ArrayList();
            }
        }
        int size4 = n3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && xl3Var.F3()) {
            gu2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.W1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !nx2.r(i10).n || nx2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(nx2.r(i10).f0);
            i = i9;
            long j3 = uic.h(i10).n;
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
        wg7 I = I();
        if ((I == null || I.d()) && xl3Var.O0) {
            long j5 = xl3Var.R0;
            if (j5 == j) {
                j5 = xl3Var.Q0;
            }
            gu2.r(this, 20, this.N);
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
            this.N.add(new gm3(this, 0, dialog));
            gu2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                tg7 tg7Var = (tg7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = tg7Var == null ? null : tg7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new gm3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                gu2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < n3.size(); i5++) {
                    if (this.h == 2 && (n3.get(i5) instanceof sl3)) {
                        this.N.add(new gm3(this, 14, (TLRPC.Dialog) n3.get(i5)));
                    } else {
                        this.N.add(new gm3(this, 0, (TLRPC.Dialog) n3.get(i5)));
                    }
                }
                gu2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && xl3Var.I3(this.h);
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
                    gu2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new gm3(this, F(), 0));
                }
                gu2.r(this, 8, this.N);
                gu2.r(this, 7, this.N);
                gu2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            gu2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new gm3(this, F(), 0));
                        }
                        gu2.r(this, 8, this.N);
                        gu2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = n3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new gm3(this, 0, (TLRPC.Dialog) n3.get(i19)));
                            i19++;
                        }
                        gu2.r(this, 8, arrayList2);
                        gu2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new gm3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    gu2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        gu2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        gu2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < n3.size(); i21++) {
                            if (this.h == 2 && (n3.get(i21) instanceof sl3)) {
                                this.N.add(new gm3(this, 14, (TLRPC.Dialog) n3.get(i21)));
                            } else {
                                this.N.add(new gm3(this, 0, (TLRPC.Dialog) n3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!qh7.s1(i3).W1.get(i7)) {
                                if (this.f != 0) {
                                    gu2.r(this, 1, this.N);
                                }
                                gu2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                gu2.r(this, 11, this.N);
                            }
                            gu2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            gu2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new gm3(this, F(), 0));
                        }
                    }
                    if (s1.K0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            gm3 gm3Var = (gm3) this.N.get(i23);
                            if (gm3Var.a == 0 && (dialog2 = gm3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = qh7.s1(i3).s.size();
                    gu2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new gm3(this, (TLRPC.RecentMeUrl) qh7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    gu2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        gu2.r(this, 7, this.N);
                        gu2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        gu2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            gu2.r(this, 12, this.N);
            if (this.n) {
                gu2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.K0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && xl3Var.S0 != j) {
            gu2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= n3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) n3.get(i26)).id == xl3Var.S0) {
                        dialog3 = (TLRPC.Dialog) n3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = xl3Var.S0;
            }
            z2 = false;
            this.N.add(new gm3(this, 0, dialog3));
            gu2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            tg7 tg7Var2 = (tg7) s1.f0.get(I.a);
            if (tg7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new gm3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < n3.size()) {
            }
            gu2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        tg7 tg7Var22 = (tg7) s1.f0.get(I.a);
        if (tg7Var22 == null) {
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
        gu2.r(this, 10, this.N);
    }

    public final void S(xj3 xj3Var) {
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
        z62 z62Var = new z62(this, arrayList2, (byte) 1);
        arrayList3.size();
        vo2 a = p48.a(z62Var, true);
        this.a0 = false;
        if (xj3Var != null) {
            xj3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // ie9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // ie9
    public final long c(int i) {
        return ((gm3) this.N.get(i)).k;
    }

    @Override // ie9
    public final int d(int i) {
        return ((gm3) this.N.get(i)).a;
    }

    @Override // ie9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // oh3
    public final void k(sh3 sh3Var) {
        int i = this.G;
        qh7.s1(i);
        if (qh7.s1(i).O1().J(sh3Var.getDialogId())) {
            xl3 xl3Var = this.S;
            xl3Var.getOrCreateStoryViewer().getClass();
            xl3Var.getOrCreateStoryViewer().H(xl3Var.getParentActivity(), sh3Var.getDialogId(), deb.a((ce9) sh3Var.getParent()));
        }
    }

    @Override // oh3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // oh3
    public final void s() {
        vdb O1 = qh7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ai3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new deb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        int i5 = this.G;
        xl3 xl3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                c29 c29Var = (c29) view;
                long dialogId = c29Var.getDialogId();
                if (dialog.id != 0) {
                    chat = qh7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = qh7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!se2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? fg6.H(',', "Members", i7) : chat.has_geo ? fg6.M0(2131748386, null) : !se2.t0(chat) ? fg6.M0(2131748385, null).toLowerCase() : fg6.M0(2131748382, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? fg6.H(',', "Subscribers", i8) : !se2.t0(chat) ? fg6.M0(2131752292, null).toLowerCase() : fg6.M0(2131752281, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = qh7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = ijc.r(X1);
                        if (ijc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? fg6.M0(2131753142, null) : fg6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                c29Var.M = dialog2 != null;
                c29Var.z(chat2, null, str2, str, false, false);
                c29Var.x(arrayList.contains(Long.valueOf(c29Var.getDialogId())), dialogId == c29Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            sh3 sh3Var = (sh3) view;
            sh3Var.Q0 = this.W != 0 && se2.d0(i5, dialog.id);
            sh3Var.s2 = false;
            sh3Var.t2 = false;
            if (this.h == 0 && ul.Q1()) {
                sh3Var.setDialogSelected(dialog.id == this.s);
            }
            sh3Var.d0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && xl3Var.O0 && xl3Var.R0 != 0 && dialog.top_message == 0) {
                wg7 I = I();
                sh3Var.setCustomMessage((I == null || I.d()) ? fg6.M0(2131745934, null) : null);
            } else if (i == 1 && xl3Var.O0 && xl3Var.Q0 != 0 && dialog.top_message == 0) {
                wg7 I2 = I();
                if (I2 == null || I2.d()) {
                    sh3Var.setCustomMessage(ai3.v(xl3Var.Q0));
                } else {
                    sh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && xl3Var.S0 != 0 && dialog.top_message == 0) {
                wg7 I3 = I();
                if (I3 == null || I3.d()) {
                    sh3Var.setCustomMessage(ai3.v(xl3Var.S0));
                } else {
                    sh3Var.setCustomMessage(null);
                }
            } else {
                sh3Var.setCustomMessage(null);
            }
            sh3Var.f0(dialog, this.h, this.r);
            if (sh3Var.getMeasuredHeight() > 0 && sh3Var.getMeasuredHeight() != sh3Var.G()) {
                sh3Var.requestLayout();
            }
            boolean z = sh3Var.e;
            boolean z2 = this.K;
            if (z != z2) {
                sh3Var.e = z2;
                sh3Var.requestLayout();
            }
            fm3 fm3Var = this.Q;
            if (fm3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = fm3Var.d;
                if (!fm3Var.a.contains(Long.valueOf(j)) && !fm3Var.b.contains(Long.valueOf(j)) && !fm3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((yh3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            vm3 vm3Var = (vm3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            oub oubVar = vm3Var.n;
            TextView textView = vm3Var.h;
            g99 g99Var = vm3Var.f;
            if (vm3Var.r != F) {
                vm3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = fg6.M0(2131747907, null);
                    textView.setText(fg6.M0(2131747909, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        g99Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(fg6.M0(2131750681, null));
                            str3 = fg6.M0(2131750680, null);
                        } else {
                            textView.setText(fg6.M0(2131750683, null));
                            str3 = fg6.M0(2131750682, null);
                        }
                    } else if (F != 4) {
                        g99Var.setAutoRepeat(true);
                        M02 = fg6.M0(2131750766, null);
                        textView.setText(fg6.M0(2131750767, null));
                        i2 = R.raw.filter_new;
                    } else {
                        g99Var.setAutoRepeat(false);
                        textView.setText(fg6.M0(2131750679, null));
                        str3 = fg6.M0(2131750678, null);
                    }
                    g99Var.setVisibility(0);
                    if (vm3Var.r == 1) {
                        if (vm3Var.d) {
                            vm3Var.a = 1.0f;
                            String M03 = fg6.M0(2131747908, null);
                            if (ul.Q1() && !ul.P1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            oubVar.a(M03, true, false);
                            vm3Var.requestLayout();
                        } else {
                            vm3Var.a(true);
                        }
                    }
                    if (vm3Var.s != i3) {
                        g99Var.f(i3, 100, 100, null);
                        g99Var.d();
                        vm3Var.s = i3;
                    }
                    if (ul.Q1() && !ul.P1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    oubVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                g99Var.setVisibility(0);
                if (vm3Var.r == 1) {
                }
                if (vm3Var.s != i3) {
                }
                if (ul.Q1()) {
                    str3 = str3.replace('\n', ' ');
                }
                oubVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    vm3Var.setOnUtyanAnimationEndListener(new bm3(this, objArr == true ? 1 : 0));
                    vm3Var.setOnUtyanAnimationUpdateListener(new yw(this, b));
                    if (!vm3Var.d && this.f == 0) {
                        xl3Var.T4(0.0f);
                        for (wl3 wl3Var : xl3Var.f0) {
                            ((l96) wl3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                vm3Var.a(false);
                            }
                        } else if (vm3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = vm3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            vm3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(vm3Var.a, 0.0f).setDuration(250L);
                            vm3Var.e = duration;
                            duration.setInterpolator(lv3.d);
                            vm3Var.e.addUpdateListener(new tm3(vm3Var, (byte) 1));
                            vm3Var.e.addListener(new um3(vm3Var, (byte) 0));
                            vm3Var.e.start();
                        }
                    } else if (!vm3Var.d) {
                        vm3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((ric) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            vj5 vj5Var = (vj5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                vj5Var.setText(fg6.M0((this.f == 0 && this.e) ? 2131751762 : 2131742326, null));
            } else if (i == 0) {
                vj5Var.setText(fg6.M0(2131748996, null));
            } else {
                vj5Var.setText(fg6.M0(2131748995, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        vj5 vj5Var2 = (vj5) view;
                        vj5Var2.setTextSize(14.0f);
                        if (vj5Var2.getTextView() != null) {
                            qwb.X(vj5Var2.getTextView(), svb.y6, null);
                        } else {
                            vj5Var2.setTextColor(svb.x0(null, svb.y6, false));
                        }
                        qwb.h(svb.e7, null, vj5Var2);
                        byte b2 = ((sl3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    vj5Var2.setText(fg6.M0(2131750732, null));
                                    break;
                                }
                            } else {
                                vj5Var2.setText(fg6.M0(2131748048, null));
                                break;
                            }
                        } else {
                            vj5Var2.setText(fg6.M0(2131748049, null));
                            break;
                        }
                        break;
                    case 15:
                        ((zi9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((fn3) view).set(requestPeerType);
                        break;
                    case 17:
                        wm3 wm3Var = (wm3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((gm3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            wm3Var.b(ul.P2(fg6.G(size, "FolderUpdatesTitle", new Object[0]), svb.I6, 0, null, null), fg6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                w95 w95Var = (w95) view;
                                if (xl3Var.O0) {
                                    if (i == 0) {
                                        w95Var.setText(fg6.M0(xl3Var.R0 != 0 ? 2131745935 : 2131745933, null));
                                        break;
                                    } else {
                                        w95Var.setText(fg6.M0(2131745932, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        w95Var.setText(fg6.M0(2131750539, null));
                                        break;
                                    } else {
                                        w95Var.setText(fg6.M0(2131745932, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                sh3 sh3Var2 = (sh3) view;
                                nh3 nh3Var = new nh3();
                                nh3Var.a = fg6.M0(2131744370, null);
                                nh3Var.b = fg6.M0(2131744371, null);
                                sh3Var2.s2 = false;
                                sh3Var2.t2 = false;
                                sh3Var2.setDialog(nh3Var);
                                if (sh3Var2.getMeasuredHeight() > 0 && sh3Var2.getMeasuredHeight() != sh3Var2.G()) {
                                    sh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((vj5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                sh3 sh3Var3 = (sh3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    sh3Var3.Q0 = se2.e0(i5, chat3);
                                    sh3Var3.setCustomMessageWithoutRebuild(fg6.G(chat3.participants_count, "Members", new Object[0]));
                                    sh3Var3.e0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    sh3Var3.Q0 = se2.f0(i5, user);
                                    sh3Var3.setCustomMessageWithoutRebuild(fg6.M0(2131753142, null));
                                    sh3Var3.e0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof ksb)) {
                    return;
                }
                ksb ksbVar = (ksb) view;
                int i13 = svb.q6;
                ksbVar.g(i13, i13);
                if (requestPeerType == null) {
                    ksbVar.o(R.drawable.msg_groups_create, fg6.M0(2131751705, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    ksbVar.o(R.drawable.msg_channel_create, fg6.M0(2131751710, null), true);
                } else {
                    ksbVar.o(R.drawable.msg_groups_create, fg6.M0(2131751704, null), true);
                }
                ksbVar.y = true;
                ksbVar.setOffsetFromImage(75);
            }
        } else {
            atb atbVar = (atb) view;
            atbVar.setText(fg6.M0(2131743862, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            db6 textView2 = atbVar.getTextView();
            if (textView2 != null) {
                qwb.x(textView2, this.P, svb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(ul.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, xl3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // oh3
    public final void v(sh3 sh3Var) {
        this.S.c5(sh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [m82] */
    /* JADX WARN: Type inference failed for: r0v3, types: [wn4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, sh3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, vj5] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        View view;
        ?? wn4Var;
        View view2;
        xl3 xl3Var = this.S;
        long j = this.W;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    nvbVar = null;
                    view = new c29(context, null);
                } else {
                    nvbVar = null;
                    ?? sh3Var = new sh3(xl3Var, this.c, false, this.G, null);
                    if (O()) {
                        cm3 cm3Var = new cm3(this, b);
                        sh3Var.J1 = true;
                        sh3Var.K1 = cm3Var;
                    }
                    sh3Var.setArchivedPullAnimation(this.M);
                    sh3Var.setPreloader(this.Q);
                    sh3Var.setDialogCellDelegate(this);
                    sh3Var.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        sh3Var.G = new sla(sh3Var.getContext(), sh3Var, false, R.drawable.forward_to_stories, sh3Var.J4);
                        sh3Var.F = true;
                    }
                    if (j != 0) {
                        sh3Var.O0 = true;
                    }
                    view = sh3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    qwb.h(svb.d6, nvbVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                wn4Var.setViewType(r2);
                if (r2 == 18) {
                    wn4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    wn4Var.setItemsCount((int) ((ul.q.y * 0.5f) / ul.M(64.0f)));
                }
                view2 = wn4Var;
                break;
            case 2:
                ?? vj5Var = new vj5(context);
                vj5Var.setText(fg6.M0(2131746035, null));
                TextView textView = new TextView(context);
                gu2.s(textView, 1, 15.0f);
                er8.x(textView, svb.L6, null, null, 2131746034);
                textView.setGravity((fg6.a0 ? 3 : 5) | 16);
                vj5Var.addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new qj3(this, b2));
                view2 = vj5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                qwb.h(svb.a7, null, b6Var);
                View view3 = new View(context);
                qwb.Z(view3, context, R.drawable.greydivider, svb.b7);
                b6Var.addView(view3, n0f.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                yh3 yh3Var = new yh3(context);
                ImageReceiver imageReceiver = new ImageReceiver(yh3Var);
                yh3Var.f = imageReceiver;
                yh3Var.h = new uc0((nvb) null);
                yh3Var.w = ul.M(40.0f);
                yh3Var.F = ul.M(10.0f);
                yh3Var.H = uic.t0;
                svb.S(context);
                imageReceiver.q0(ul.M(26.0f));
                view2 = yh3Var;
                break;
            case 5:
                view2 = new vm3(context);
                break;
            case 6:
                view2 = new ric(context, 8, 0, false);
                break;
            case 7:
                View vj5Var2 = new vj5(context);
                view2 = vj5Var2;
                if (!xl3Var.O0) {
                    vj5Var2.setPadding(0, 0, 0, ul.M(12.0f));
                    view2 = vj5Var2;
                    break;
                }
                break;
            case 8:
                View xjaVar = new xja(context, (to9) null);
                Drawable X0 = svb.X0(context, R.drawable.greydivider, svb.b7);
                uo2 uo2Var = new uo2(new ColorDrawable(svb.x0(null, svb.a7, false)), X0);
                uo2Var.x = true;
                xjaVar.setBackgroundDrawable(uo2Var);
                E(xjaVar, X0);
                view2 = xjaVar;
                break;
            case 9:
            case 12:
            default:
                View ksbVar = new ksb(context);
                view2 = ksbVar;
                if (this.h == 15) {
                    qwb.h(svb.d6, null, ksbVar);
                    view2 = ksbVar;
                    break;
                }
                break;
            case 10:
                view2 = new hm3(this, context);
                break;
            case 11:
                View em3Var = new em3(this, context);
                Drawable X02 = svb.X0(context, R.drawable.greydivider, svb.b7);
                uo2 uo2Var2 = new uo2(new ColorDrawable(svb.x0(null, svb.a7, false)), X02);
                uo2Var2.x = true;
                em3Var.setBackgroundDrawable(uo2Var2);
                E(em3Var, X02);
                view2 = em3Var;
                break;
            case 14:
                vj5 vj5Var3 = new vj5(this.c, svb.f7, 16, 0, false, null);
                vj5Var3.setHeight(32);
                vj5Var3.setClickable(false);
                view2 = vj5Var3;
                break;
            case 15:
                zi9 zi9Var = new zi9(context);
                zi9Var.b = new ArrayList();
                zi9Var.setOrientation(1);
                qwb.h(svb.a7, null, zi9Var);
                view2 = zi9Var;
                break;
            case 16:
                view2 = new dm3(this, context);
                break;
            case 17:
                view2 = new wm3(context);
                break;
            case 18:
                wn4Var = new m82(context, r2);
                view2 = wn4Var;
                break;
            case 19:
                ViewGroup hm3Var = new hm3(this, context);
                hm3Var.addView(new qs(this.c, this.G, null, new bm3(this, b2), null), n0f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = hm3Var;
                break;
            case 20:
                view2 = new w95(context, null);
                break;
            case 22:
                view2 = new vj5(context);
                break;
            case 23:
                sh3 sh3Var2 = new sh3(xl3Var, this.c, false, this.G, null);
                if (j != 0) {
                    sh3Var2.O0 = true;
                    sh3Var2.P0 = true;
                }
                view2 = sh3Var2;
                break;
        }
        view2.setLayoutParams(new qe9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new md9(view2);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof sh3) {
            sh3 sh3Var = (sh3) view;
            sh3Var.b0(this.I, false);
            sh3Var.d0(this.y.contains(Long.valueOf(sh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(sh3 sh3Var) {
    }

    public void w(sh3 sh3Var) {
    }
}
