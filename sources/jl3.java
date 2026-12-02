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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class jl3 extends tb9 implements pg3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public uk3 L;
    public cj3 M;
    public Drawable P;
    public final gl3 Q;
    public boolean R;
    public final yk3 S;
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
        boolean z = r11.a;
    }

    public jl3(yk3 yk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = yk3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = yk3Var.a3;
        if (i2 == 0) {
            gl3 gl3Var = new gl3();
            gl3Var.a = new HashSet();
            gl3Var.b = new HashSet();
            gl3Var.c = new HashSet();
            gl3Var.d = new ArrayList();
            gl3Var.e = new jc(gl3Var, (byte) 29);
            this.Q = gl3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                cub.x(view, drawable, etb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        int i = etb.a7;
        jb3 jb3Var = new jb3((byte) 19);
        jb3 jb3Var2 = new jb3((byte) 20);
        int P = cub.P(i, -1, 0, 0.0f, null);
        jb3Var2.a(P, view);
        wtb w = cub.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = jb3Var;
        w.o = jb3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
                    return (i == 0 || fg7.s1(i2).U1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return fg7.s1(i2).U1.get(i3) ? 2 : 3;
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
            if (((hl3) this.N.get(i)).c != null && ((hl3) this.N.get(i)).c.id == j) {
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
            i = et2.k(2, i, fg7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final lf7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return fg7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        hl3 hl3Var = (hl3) this.N.get(i);
        String str = hl3Var.l;
        TLRPC.TL_contact tL_contact = hl3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = hl3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = hl3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = hl3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return fg7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = hl3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(ub9 ub9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ub9Var.getChildCount(); i++) {
            if (ub9Var.getChildAt(i) instanceof tg3) {
                ((tg3) ub9Var.getChildAt(i)).f = z;
            }
        }
        for (int i2 = 0; i2 < ub9Var.getCachedChildCount(); i2++) {
            if (ub9Var.Q(i2) instanceof tg3) {
                ((tg3) ub9Var.Q(i2)).f = z;
            }
        }
        for (int i3 = 0; i3 < ub9Var.getHiddenChildCount(); i3++) {
            if (ub9Var.X(i3) instanceof tg3) {
                ((tg3) ub9Var.X(i3)).f = z;
            }
        }
        for (int i4 = 0; i4 < ub9Var.getAttachedScrapChildCount(); i4++) {
            if (ub9Var.P(i4) instanceof tg3) {
                ((tg3) ub9Var.P(i4)).f = z;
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
                    Collections.sort(this.d, new qv2(fg7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !fg7.s1(this.G).s.isEmpty();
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
            e4d v = fg7.s1(i10).v(j2);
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
                    M0 = ue6.M0(2131751835, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = ue6.M0(2131751832, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = ue6.M0(2131751833, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = ue6.M0(2131751830, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new hl3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        kf7 kf7Var = (kf7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = kf7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new hl3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = kf7Var.b;
                            if (chat != null) {
                                this.N.add(new hl3(this, chat));
                            } else {
                                TLRPC.User user = kf7Var.c;
                                if (user != null) {
                                    this.N.add(new hl3(this, user));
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
        fg7 s1 = fg7.s1(i10);
        int i14 = this.r;
        yk3 yk3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = yk3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && yk3Var.F3()) {
            et2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.U1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !pw2.r(i10).n || pw2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(pw2.r(i10).f0);
            i = i9;
            long j3 = dgc.h(i10).n;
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
        lf7 I = I();
        if ((I == null || I.d()) && yk3Var.O0) {
            long j5 = yk3Var.R0;
            if (j5 == j) {
                j5 = yk3Var.Q0;
            }
            et2.r(this, 20, this.N);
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
            this.N.add(new hl3(this, 0, dialog));
            et2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                if7 if7Var = (if7) s1.d0.get(I.a);
                tL_chatlists_chatlistUpdates = if7Var == null ? null : if7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new hl3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                et2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof tk3)) {
                        this.N.add(new hl3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new hl3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                et2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && yk3Var.I3(this.h);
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
                    et2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new hl3(this, F(), 0));
                }
                et2.r(this, 8, this.N);
                et2.r(this, 7, this.N);
                et2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            et2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new hl3(this, F(), 0));
                        }
                        et2.r(this, 8, this.N);
                        et2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new hl3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        et2.r(this, 8, arrayList2);
                        et2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new hl3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    et2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        et2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        et2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof tk3)) {
                                this.N.add(new hl3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new hl3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!fg7.s1(i3).U1.get(i7)) {
                                if (this.f != 0) {
                                    et2.r(this, 1, this.N);
                                }
                                et2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                et2.r(this, 11, this.N);
                            }
                            et2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            et2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new hl3(this, F(), 0));
                        }
                    }
                    if (s1.I0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            hl3 hl3Var = (hl3) this.N.get(i23);
                            if (hl3Var.a == 0 && (dialog2 = hl3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = fg7.s1(i3).s.size();
                    et2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new hl3(this, (TLRPC.RecentMeUrl) fg7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    et2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        et2.r(this, 7, this.N);
                        et2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        et2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            et2.r(this, 12, this.N);
            if (this.n) {
                et2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.I0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && yk3Var.S0 != j) {
            et2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == yk3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = yk3Var.S0;
            }
            z2 = false;
            this.N.add(new hl3(this, 0, dialog3));
            et2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            if7 if7Var2 = (if7) s1.d0.get(I.a);
            if (if7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new hl3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            et2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        if7 if7Var22 = (if7) s1.d0.get(I.a);
        if (if7Var22 == null) {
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
        et2.r(this, 10, this.N);
    }

    public final void S(yi3 yi3Var) {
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
        h62 h62Var = new h62(this, arrayList2, (byte) 1);
        arrayList3.size();
        do2 a = l28.a(h62Var, true);
        this.a0 = false;
        if (yi3Var != null) {
            yi3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // cc9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // cc9
    public final long c(int i) {
        return ((hl3) this.N.get(i)).k;
    }

    @Override // cc9
    public final int d(int i) {
        return ((hl3) this.N.get(i)).a;
    }

    @Override // cc9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // pg3
    public final void k(tg3 tg3Var) {
        int i = this.G;
        fg7.s1(i);
        if (fg7.s1(i).O1().J(tg3Var.getDialogId())) {
            yk3 yk3Var = this.S;
            yk3Var.getOrCreateStoryViewer().getClass();
            yk3Var.getOrCreateStoryViewer().H(yk3Var.getParentActivity(), tg3Var.getDialogId(), mbb.a((ub9) tg3Var.getParent()));
        }
    }

    @Override // pg3
    public final boolean m() {
        return this.y.isEmpty();
    }

    @Override // pg3
    public final void r() {
        ebb O1 = fg7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, bh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new mbb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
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
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        int i5 = this.G;
        yk3 yk3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                uz8 uz8Var = (uz8) view;
                long dialogId = uz8Var.getDialogId();
                if (dialog.id != 0) {
                    chat = fg7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = fg7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!ae2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? ue6.H(',', "Members", i7) : chat.has_geo ? ue6.M0(2131748385, null) : !ae2.t0(chat) ? ue6.M0(2131748384, null).toLowerCase() : ue6.M0(2131748381, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? ue6.H(',', "Subscribers", i8) : !ae2.t0(chat) ? ue6.M0(2131752291, null).toLowerCase() : ue6.M0(2131752280, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = rgc.r(X1);
                        if (rgc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? ue6.M0(2131753141, null) : ue6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                uz8Var.N = dialog2 != null;
                uz8Var.y(chat2, null, str2, str, false, false);
                uz8Var.x(arrayList.contains(Long.valueOf(uz8Var.getDialogId())), dialogId == uz8Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            tg3 tg3Var = (tg3) view;
            tg3Var.R0 = this.W != 0 && ae2.d0(i5, dialog.id);
            tg3Var.t2 = false;
            tg3Var.u2 = false;
            if (this.h == 0 && gl.P1()) {
                tg3Var.setDialogSelected(dialog.id == this.s);
            }
            tg3Var.d0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && yk3Var.O0 && yk3Var.R0 != 0 && dialog.top_message == 0) {
                lf7 I = I();
                tg3Var.setCustomMessage((I == null || I.d()) ? ue6.M0(2131745975, null) : null);
            } else if (i == 1 && yk3Var.O0 && yk3Var.Q0 != 0 && dialog.top_message == 0) {
                lf7 I2 = I();
                if (I2 == null || I2.d()) {
                    tg3Var.setCustomMessage(bh3.v(yk3Var.Q0));
                } else {
                    tg3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && yk3Var.S0 != 0 && dialog.top_message == 0) {
                lf7 I3 = I();
                if (I3 == null || I3.d()) {
                    tg3Var.setCustomMessage(bh3.v(yk3Var.S0));
                } else {
                    tg3Var.setCustomMessage(null);
                }
            } else {
                tg3Var.setCustomMessage(null);
            }
            tg3Var.f0(dialog, this.h, this.r);
            if (tg3Var.getMeasuredHeight() > 0 && tg3Var.getMeasuredHeight() != tg3Var.F()) {
                tg3Var.requestLayout();
            }
            boolean z = tg3Var.f;
            boolean z2 = this.K;
            if (z != z2) {
                tg3Var.f = z2;
                tg3Var.requestLayout();
            }
            gl3 gl3Var = this.Q;
            if (gl3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = gl3Var.d;
                if (!gl3Var.a.contains(Long.valueOf(j)) && !gl3Var.b.contains(Long.valueOf(j)) && !gl3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((zg3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            wl3 wl3Var = (wl3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            bsb bsbVar = wl3Var.n;
            TextView textView = wl3Var.h;
            w69 w69Var = wl3Var.f;
            if (wl3Var.r != F) {
                wl3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = ue6.M0(2131747946, null);
                    textView.setText(ue6.M0(2131747948, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        w69Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(ue6.M0(2131750680, null));
                            str3 = ue6.M0(2131750679, null);
                        } else {
                            textView.setText(ue6.M0(2131750682, null));
                            str3 = ue6.M0(2131750681, null);
                        }
                    } else if (F != 4) {
                        w69Var.setAutoRepeat(true);
                        M02 = ue6.M0(2131750765, null);
                        textView.setText(ue6.M0(2131750766, null));
                        i2 = R.raw.filter_new;
                    } else {
                        w69Var.setAutoRepeat(false);
                        textView.setText(ue6.M0(2131750678, null));
                        str3 = ue6.M0(2131750677, null);
                    }
                    w69Var.setVisibility(0);
                    if (wl3Var.r == 1) {
                        if (wl3Var.d) {
                            wl3Var.a = 1.0f;
                            String M03 = ue6.M0(2131747947, null);
                            if (gl.P1() && !gl.O1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            bsbVar.a(M03, true, false);
                            wl3Var.requestLayout();
                        } else {
                            wl3Var.a(true);
                        }
                    }
                    if (wl3Var.s != i3) {
                        w69Var.f(i3, 100, 100, null);
                        w69Var.d();
                        wl3Var.s = i3;
                    }
                    if (gl.P1() && !gl.O1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    bsbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                w69Var.setVisibility(0);
                if (wl3Var.r == 1) {
                }
                if (wl3Var.s != i3) {
                }
                if (gl.P1()) {
                    str3 = str3.replace('\n', ' ');
                }
                bsbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    wl3Var.setOnUtyanAnimationEndListener(new cl3(this, objArr == true ? 1 : 0));
                    wl3Var.setOnUtyanAnimationUpdateListener(new fw(this, b));
                    if (!wl3Var.d && this.f == 0) {
                        yk3Var.T4(0.0f);
                        for (xk3 xk3Var : yk3Var.f0) {
                            ((a86) xk3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                wl3Var.a(false);
                            }
                        } else if (wl3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = wl3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            wl3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(wl3Var.a, 0.0f).setDuration(250L);
                            wl3Var.e = duration;
                            duration.setInterpolator(lu3.d);
                            wl3Var.e.addUpdateListener(new ul3(wl3Var, (byte) 1));
                            wl3Var.e.addListener(new vl3(wl3Var, (byte) 0));
                            wl3Var.e.start();
                        }
                    } else if (!wl3Var.d) {
                        wl3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((agc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            li5 li5Var = (li5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                li5Var.setText(ue6.M0((this.f == 0 && this.e) ? 2131751761 : 2131742371, null));
            } else if (i == 0) {
                li5Var.setText(ue6.M0(2131748995, null));
            } else {
                li5Var.setText(ue6.M0(2131748994, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        li5 li5Var2 = (li5) view;
                        li5Var2.setTextSize(14.0f);
                        if (li5Var2.getTextView() != null) {
                            cub.X(li5Var2.getTextView(), etb.y6, null);
                        } else {
                            li5Var2.setTextColor(etb.w0(null, etb.y6, false));
                        }
                        cub.h(etb.e7, null, li5Var2);
                        byte b2 = ((tk3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    li5Var2.setText(ue6.M0(2131750731, null));
                                    break;
                                }
                            } else {
                                li5Var2.setText(ue6.M0(2131748047, null));
                                break;
                            }
                        } else {
                            li5Var2.setText(ue6.M0(2131748048, null));
                            break;
                        }
                        break;
                    case 15:
                        ((sg9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((gm3) view).set(requestPeerType);
                        break;
                    case 17:
                        xl3 xl3Var = (xl3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((hl3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            xl3Var.b(gl.O2(ue6.G(size, "FolderUpdatesTitle", new Object[0]), etb.I6, 0, null, null), ue6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                m85 m85Var = (m85) view;
                                if (yk3Var.O0) {
                                    if (i == 0) {
                                        m85Var.setText(ue6.M0(yk3Var.R0 != 0 ? 2131745976 : 2131745974, null));
                                        break;
                                    } else {
                                        m85Var.setText(ue6.M0(2131745973, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        m85Var.setText(ue6.M0(2131750538, null));
                                        break;
                                    } else {
                                        m85Var.setText(ue6.M0(2131745973, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                tg3 tg3Var2 = (tg3) view;
                                og3 og3Var = new og3();
                                og3Var.a = ue6.M0(2131744415, null);
                                og3Var.b = ue6.M0(2131744416, null);
                                tg3Var2.t2 = false;
                                tg3Var2.u2 = false;
                                tg3Var2.setDialog(og3Var);
                                if (tg3Var2.getMeasuredHeight() > 0 && tg3Var2.getMeasuredHeight() != tg3Var2.F()) {
                                    tg3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((li5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                tg3 tg3Var3 = (tg3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    tg3Var3.R0 = ae2.e0(i5, chat3);
                                    tg3Var3.setCustomMessageWithoutRebuild(ue6.G(chat3.participants_count, "Members", new Object[0]));
                                    tg3Var3.e0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    tg3Var3.R0 = ae2.f0(i5, user);
                                    tg3Var3.setCustomMessageWithoutRebuild(ue6.M0(2131753141, null));
                                    tg3Var3.e0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof xpb)) {
                    return;
                }
                xpb xpbVar = (xpb) view;
                int i13 = etb.q6;
                xpbVar.g(i13, i13);
                if (requestPeerType == null) {
                    xpbVar.o(R.drawable.msg_groups_create, ue6.M0(2131751704, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    xpbVar.o(R.drawable.msg_channel_create, ue6.M0(2131751709, null), true);
                } else {
                    xpbVar.o(R.drawable.msg_groups_create, ue6.M0(2131751703, null), true);
                }
                xpbVar.y = true;
                xpbVar.setOffsetFromImage(75);
            }
        } else {
            nqb nqbVar = (nqb) view;
            nqbVar.setText(ue6.M0(2131743907, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            t96 textView2 = nqbVar.getTextView();
            if (textView2 != null) {
                cub.x(textView2, this.P, etb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(gl.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, yk3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // pg3
    public final void u(tg3 tg3Var) {
        this.S.c5(tg3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [u72] */
    /* JADX WARN: Type inference failed for: r0v3, types: [rm4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, tg3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, li5] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar;
        View view;
        ?? rm4Var;
        View view2;
        yk3 yk3Var = this.S;
        long j = this.W;
        byte b = 0;
        byte b2 = 1;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    atbVar = null;
                    view = new uz8(context, null);
                } else {
                    atbVar = null;
                    ?? tg3Var = new tg3(yk3Var, this.c, false, this.G, null);
                    if (O()) {
                        dl3 dl3Var = new dl3(this, b);
                        tg3Var.K1 = true;
                        tg3Var.L1 = dl3Var;
                    }
                    tg3Var.setArchivedPullAnimation(this.M);
                    tg3Var.setPreloader(this.Q);
                    tg3Var.setDialogCellDelegate(this);
                    tg3Var.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        tg3Var.H = new lja(tg3Var.getContext(), tg3Var, false, R.drawable.forward_to_stories, tg3Var.K4);
                        tg3Var.G = true;
                    }
                    if (j != 0) {
                        tg3Var.P0 = true;
                    }
                    view = tg3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    cub.h(etb.d6, atbVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                rm4Var.setViewType(r2);
                if (r2 == 18) {
                    rm4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    rm4Var.setItemsCount((int) ((gl.q.y * 0.5f) / gl.M(64.0f)));
                }
                view2 = rm4Var;
                break;
            case 2:
                ?? li5Var = new li5(context);
                li5Var.setText(ue6.M0(2131746074, null));
                TextView textView = new TextView(context);
                et2.s(textView, 1, 15.0f);
                zo8.x(textView, etb.L6, null, null, 2131746073);
                textView.setGravity((ue6.a0 ? 3 : 5) | 16);
                li5Var.addView(textView, vxe.d(-1, -1.0f, (ue6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new ri3(this, b2));
                view2 = li5Var;
                break;
            case 3:
                ViewGroup b6Var = new b6(context, (byte) 11);
                cub.h(etb.a7, null, b6Var);
                View view3 = new View(context);
                cub.Z(view3, context, R.drawable.greydivider, etb.b7);
                b6Var.addView(view3, vxe.c(-1.0f, -1));
                view2 = b6Var;
                break;
            case 4:
                zg3 zg3Var = new zg3(context);
                ImageReceiver imageReceiver = new ImageReceiver(zg3Var);
                zg3Var.h = imageReceiver;
                zg3Var.n = new bc0((atb) null);
                zg3Var.x = gl.M(40.0f);
                zg3Var.G = gl.M(10.0f);
                zg3Var.I = dgc.t0;
                etb.S(context);
                imageReceiver.q0(gl.M(26.0f));
                view2 = zg3Var;
                break;
            case 5:
                view2 = new wl3(context);
                break;
            case 6:
                view2 = new agc(context, 8, 0, false);
                break;
            case 7:
                View li5Var2 = new li5(context);
                view2 = li5Var2;
                if (!yk3Var.O0) {
                    li5Var2.setPadding(0, 0, 0, gl.M(12.0f));
                    view2 = li5Var2;
                    break;
                }
                break;
            case 8:
                View phaVar = new pha(context, (nm9) null);
                Drawable W0 = etb.W0(context, R.drawable.greydivider, etb.b7);
                co2 co2Var = new co2(new ColorDrawable(etb.w0(null, etb.a7, false)), W0);
                co2Var.x = true;
                phaVar.setBackgroundDrawable(co2Var);
                E(phaVar, W0);
                view2 = phaVar;
                break;
            case 9:
            case 12:
            default:
                View xpbVar = new xpb(context);
                view2 = xpbVar;
                if (this.h == 15) {
                    cub.h(etb.d6, null, xpbVar);
                    view2 = xpbVar;
                    break;
                }
                break;
            case 10:
                view2 = new il3(this, context);
                break;
            case 11:
                View fl3Var = new fl3(this, context);
                Drawable W02 = etb.W0(context, R.drawable.greydivider, etb.b7);
                co2 co2Var2 = new co2(new ColorDrawable(etb.w0(null, etb.a7, false)), W02);
                co2Var2.x = true;
                fl3Var.setBackgroundDrawable(co2Var2);
                E(fl3Var, W02);
                view2 = fl3Var;
                break;
            case 14:
                li5 li5Var3 = new li5(this.c, etb.f7, 16, 0, false, null);
                li5Var3.setHeight(32);
                li5Var3.setClickable(false);
                view2 = li5Var3;
                break;
            case 15:
                sg9 sg9Var = new sg9(context);
                sg9Var.b = new ArrayList();
                sg9Var.setOrientation(1);
                cub.h(etb.a7, null, sg9Var);
                view2 = sg9Var;
                break;
            case 16:
                view2 = new el3(this, context);
                break;
            case 17:
                view2 = new xl3(context);
                break;
            case 18:
                rm4Var = new u72(context, r2);
                view2 = rm4Var;
                break;
            case 19:
                ViewGroup il3Var = new il3(this, context);
                il3Var.addView(new xr(this.c, this.G, null, new cl3(this, b2), null), vxe.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = il3Var;
                break;
            case 20:
                view2 = new m85(context, null);
                break;
            case 22:
                view2 = new li5(context);
                break;
            case 23:
                tg3 tg3Var2 = new tg3(yk3Var, this.c, false, this.G, null);
                if (j != 0) {
                    tg3Var2.P0 = true;
                    tg3Var2.Q0 = true;
                }
                view2 = tg3Var2;
                break;
        }
        view2.setLayoutParams(new lc9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new eb9(view2);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof tg3) {
            tg3 tg3Var = (tg3) view;
            tg3Var.a0(this.I, false);
            tg3Var.d0(this.y.contains(Long.valueOf(tg3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(tg3 tg3Var) {
    }

    public void w(tg3 tg3Var) {
    }
}
