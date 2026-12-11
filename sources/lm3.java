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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class lm3 extends xe9 implements th3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public wl3 L;
    public ek3 M;
    public Drawable P;
    public final im3 Q;
    public boolean R;
    public final am3 S;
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

    public lm3(am3 am3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.S = am3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.E = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.G = i3;
        this.W = am3Var.a3;
        if (i2 == 0) {
            im3 im3Var = new im3();
            im3Var.a = new HashSet();
            im3Var.b = new HashSet();
            im3Var.c = new HashSet();
            im3Var.d = new ArrayList();
            im3Var.e = new uc(im3Var, (byte) 29);
            this.Q = im3Var;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                hxb.x(view, drawable, jwb.b7, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        int i = jwb.a7;
        kc3 kc3Var = new kc3((byte) 19);
        kc3 kc3Var2 = new kc3((byte) 20);
        int P = hxb.P(i, -1, 0, 0.0f, null);
        kc3Var2.c(P, view);
        bxb w = hxb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = kc3Var;
        w.o = kc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
            if (this.S.J3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.G;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || li7.s1(i2).W1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return li7.s1(i2).W1.get(i3) ? 2 : 3;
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
            if (((jm3) this.N.get(i)).c != null && ((jm3) this.N.get(i)).c.id == j) {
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
            i = ku2.j(2, i, li7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final qh7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return li7.s1(this.G).N[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.N.size()) {
            return null;
        }
        jm3 jm3Var = (jm3) this.N.get(i);
        String str = jm3Var.l;
        TLRPC.TL_contact tL_contact = jm3Var.e;
        if (str != null) {
            return str;
        }
        TLRPC.Chat chat = jm3Var.m;
        if (chat != null) {
            return chat;
        }
        TLRPC.User user = jm3Var.n;
        if (user != null) {
            return user;
        }
        TLRPC.Dialog dialog = jm3Var.c;
        if (dialog != null) {
            return dialog;
        }
        if (tL_contact != null) {
            return li7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
        }
        TLRPC.RecentMeUrl recentMeUrl = jm3Var.d;
        if (recentMeUrl != null) {
            return recentMeUrl;
        }
        return null;
    }

    public final void N(ye9 ye9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < ye9Var.getChildCount(); i++) {
            if (ye9Var.getChildAt(i) instanceof xh3) {
                ((xh3) ye9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ye9Var.getCachedChildCount(); i2++) {
            if (ye9Var.Q(i2) instanceof xh3) {
                ((xh3) ye9Var.Q(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ye9Var.getHiddenChildCount(); i3++) {
            if (ye9Var.X(i3) instanceof xh3) {
                ((xh3) ye9Var.X(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ye9Var.getAttachedScrapChildCount(); i4++) {
            if (ye9Var.P(i4) instanceof xh3) {
                ((xh3) ye9Var.P(i4)).e = z;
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
                    Collections.sort(this.d, new rw2(li7.s1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.E = this.r == 0 && this.h == 0 && !this.x && !li7.s1(this.G).s.isEmpty();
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
            mga v = li7.s1(i10).v(j2);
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
                    M0 = jh6.M0(2131751837, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = jh6.M0(2131751834, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = jh6.M0(2131751835, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = jh6.M0(2131751832, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.N.add(new jm3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        ph7 ph7Var = (ph7) arrayList5.get(i13);
                        TLRPC.Dialog dialog4 = ph7Var.d;
                        if (dialog4 != null) {
                            this.N.add(new jm3(this, 0, dialog4));
                        } else {
                            TLRPC.Chat chat = ph7Var.b;
                            if (chat != null) {
                                this.N.add(new jm3(this, chat));
                            } else {
                                TLRPC.User user = ph7Var.c;
                                if (user != null) {
                                    this.N.add(new jm3(this, user));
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
        li7 s1 = li7.s1(i10);
        int i14 = this.r;
        am3 am3Var = this.S;
        if (i9 != 0) {
            o3 = (ArrayList) s1.x.f(j2);
            if (o3 == null) {
                o3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            o3 = am3Var.o3(i10, this.h, i14, this.H);
            if (o3 == null) {
                o3 = new ArrayList();
            }
        }
        int size4 = o3.size();
        this.f = size4;
        this.V = false;
        if (size4 == 0 && am3Var.G3()) {
            ku2.r(this, 19, this.N);
            return;
        }
        if (this.E || this.h != 0 || i14 != 0 || !s1.W1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (s1.D0() > 10 || !px2.r(i10).n || px2.r(i10).f0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(px2.r(i10).f0);
            i = i9;
            long j3 = djc.h(i10).n;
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
        qh7 I = I();
        if ((I == null || I.d()) && am3Var.O0) {
            long j5 = am3Var.R0;
            if (j5 == j) {
                j5 = am3Var.Q0;
            }
            ku2.r(this, 20, this.N);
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
            this.N.add(new jm3(this, 0, dialog));
            ku2.r(this, 20, this.N);
            z2 = false;
            this.F = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                s1.F(I.a, false);
                mh7 mh7Var = (mh7) s1.f0.get(I.a);
                tL_chatlists_chatlistUpdates = mh7Var == null ? null : mh7Var.c;
                if (tL_chatlists_chatlistUpdates != null && tL_chatlists_chatlistUpdates.missing_peers.size() > 0) {
                    this.F = z;
                    this.N.add(new jm3(this, tL_chatlists_chatlistUpdates));
                }
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
                ku2.r(this, 15, this.N);
            }
            if (!this.K || this.T) {
                for (i5 = 0; i5 < o3.size(); i5++) {
                    if (this.h == 2 && (o3.get(i5) instanceof vl3)) {
                        this.N.add(new jm3(this, 14, (TLRPC.Dialog) o3.get(i5)));
                    } else {
                        this.N.add(new jm3(this, 0, (TLRPC.Dialog) o3.get(i5)));
                    }
                }
                ku2.r(this, 10, this.N);
            }
            boolean z5 = j2 == j && am3Var.J3(this.h);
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
                    ku2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new jm3(this, F(), 0));
                }
                ku2.r(this, 8, this.N);
                ku2.r(this, 7, this.N);
                ku2.r(this, 13, this.N);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.V = true;
                        ArrayList arrayList13 = this.N;
                        if (requestPeerType != null) {
                            ku2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new jm3(this, F(), 0));
                        }
                        ku2.r(this, 8, this.N);
                        ku2.r(this, 7, this.N);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = o3.size();
                            arrayList2 = this.N;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new jm3(this, 0, (TLRPC.Dialog) o3.get(i19)));
                            i19++;
                        }
                        ku2.r(this, 8, arrayList2);
                        ku2.r(this, 7, this.N);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.N;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new jm3(this, (TLRPC.TL_contact) this.d.get(i20)));
                        i20++;
                    }
                    ku2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        ku2.r(this, 12, this.N);
                    }
                    if (this.n && this.h == 3) {
                        ku2.r(this, 21, this.N);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < o3.size(); i21++) {
                            if (this.h == 2 && (o3.get(i21) instanceof vl3)) {
                                this.N.add(new jm3(this, 14, (TLRPC.Dialog) o3.get(i21)));
                            } else {
                                this.N.add(new jm3(this, 0, (TLRPC.Dialog) o3.get(i21)));
                            }
                        }
                        if (i != 0 || this.R || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!li7.s1(i3).W1.get(i7)) {
                                if (this.f != 0) {
                                    ku2.r(this, 1, this.N);
                                }
                                ku2.r(this, 10, this.N);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                ku2.r(this, 11, this.N);
                            }
                            ku2.r(this, 10, this.N);
                        }
                        this.V = z4;
                        ArrayList arrayList14 = this.N;
                        if (requestPeerType != null) {
                            ku2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new jm3(this, F(), 0));
                        }
                    }
                    if (s1.K0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.N.size()) {
                            jm3 jm3Var = (jm3) this.N.get(i23);
                            if (jm3Var.a == 0 && (dialog2 = jm3Var.c) != null && s1.y2(dialog2.id)) {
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
                    int size8 = li7.s1(i3).s.size();
                    ku2.r(this, 2, this.N);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.N;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new jm3(this, (TLRPC.RecentMeUrl) li7.s1(i3).s.get(i24)));
                        i24++;
                    }
                    ku2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        ku2.r(this, 7, this.N);
                        ku2.r(this, 12, this.N);
                    } else if (i25 == 12) {
                        ku2.r(this, 7, this.N);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            ku2.r(this, 12, this.N);
            if (this.n) {
                ku2.r(this, 21, this.N);
            }
            if (!z3) {
            }
            if (s1.K0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && am3Var.S0 != j) {
            ku2.r(this, 20, this.N);
            int i26 = 0;
            while (true) {
                if (i26 >= o3.size()) {
                    dialog3 = null;
                    break;
                } else {
                    if (((TLRPC.Dialog) o3.get(i26)).id == am3Var.S0) {
                        dialog3 = (TLRPC.Dialog) o3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (dialog3 == null) {
                dialog3 = new TLRPC.TL_dialog();
                dialog3.id = am3Var.S0;
            }
            z2 = false;
            this.N.add(new jm3(this, 0, dialog3));
            ku2.r(this, 20, this.N);
            this.F = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            s1.F(I.a, false);
            mh7 mh7Var2 = (mh7) s1.f0.get(I.a);
            if (mh7Var2 == null) {
            }
            if (tL_chatlists_chatlistUpdates != null) {
                this.F = z;
                this.N.add(new jm3(this, tL_chatlists_chatlistUpdates));
            }
            requestPeerType = this.U;
            if (requestPeerType != null) {
            }
            if (this.K) {
            }
            while (i5 < o3.size()) {
            }
            ku2.r(this, 10, this.N);
        }
        z2 = false;
        this.F = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        s1.F(I.a, false);
        mh7 mh7Var22 = (mh7) s1.f0.get(I.a);
        if (mh7Var22 == null) {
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
        ku2.r(this, 10, this.N);
    }

    public final void S(ak3 ak3Var) {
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
        a72 a72Var = new a72(this, arrayList2, (byte) 1);
        arrayList3.size();
        ap2 a = m58.a(a72Var, true);
        this.a0 = false;
        if (ak3Var != null) {
            ak3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override // df9
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override // df9
    public final long c(int i) {
        return ((jm3) this.N.get(i)).k;
    }

    @Override // df9
    public final int d(int i) {
        return ((jm3) this.N.get(i)).a;
    }

    @Override // df9
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override // th3
    public final void k(xh3 xh3Var) {
        int i = this.G;
        li7.s1(i);
        if (li7.s1(i).O1().J(xh3Var.getDialogId())) {
            am3 am3Var = this.S;
            am3Var.getOrCreateStoryViewer().getClass();
            am3Var.getOrCreateStoryViewer().H(am3Var.getParentActivity(), xh3Var.getDialogId(), ueb.a((ye9) xh3Var.getParent()));
        }
    }

    @Override // th3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // th3
    public final void s() {
        meb O1 = li7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, fi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new ueb(this.L, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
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
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        int i5 = this.G;
        am3 am3Var = this.S;
        Object[] objArr = 0;
        if (i4 == 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) J(i);
            Object J = J(i + 1);
            TLRPC.Dialog dialog2 = J instanceof TLRPC.Dialog ? (TLRPC.Dialog) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                b39 b39Var = (b39) view;
                long dialogId = b39Var.getDialogId();
                if (dialog.id != 0) {
                    chat = li7.s1(i5).M0(Long.valueOf(-dialog.id));
                    if (chat != null && chat.migrated_to != null && (M0 = li7.s1(i5).M0(Long.valueOf(chat.migrated_to.channel_id))) != null) {
                        chat = M0;
                    }
                } else {
                    chat = null;
                }
                if (chat != null) {
                    String str4 = chat.title;
                    if (!ve2.T(chat) || chat.megagroup) {
                        int i7 = chat.participants_count;
                        H = i7 != 0 ? jh6.H(',', "Members", i7) : chat.has_geo ? jh6.M0(2131748369, null) : !ve2.t0(chat) ? jh6.M0(2131748368, null).toLowerCase() : jh6.M0(2131748365, null).toLowerCase();
                    } else {
                        int i8 = chat.participants_count;
                        H = i8 != 0 ? jh6.H(',', "Subscribers", i8) : !ve2.t0(chat) ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131752282, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    chat2 = chat;
                } else {
                    TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(dialog.id));
                    if (X1 != 0) {
                        String r = rjc.r(X1);
                        if (rjc.B(X1)) {
                            chat2 = X1;
                            str = "";
                        } else {
                            chat2 = X1;
                            str = X1.bot ? jh6.M0(2131753143, null) : jh6.d0(i5, X1, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        chat2 = null;
                        str2 = null;
                    }
                }
                b39Var.M = dialog2 != null;
                b39Var.x(chat2, null, str2, str, false, false);
                b39Var.w(arrayList.contains(Long.valueOf(b39Var.getDialogId())), dialogId == b39Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            xh3 xh3Var = (xh3) view;
            xh3Var.Q0 = this.W != 0 && ve2.d0(i5, dialog.id);
            xh3Var.s2 = false;
            xh3Var.t2 = false;
            if (this.h == 0 && am.R1()) {
                xh3Var.setDialogSelected(dialog.id == this.s);
            }
            xh3Var.c0(arrayList.contains(Long.valueOf(dialog.id)), false);
            if (i == 1 && am3Var.O0 && am3Var.R0 != 0 && dialog.top_message == 0) {
                qh7 I = I();
                xh3Var.setCustomMessage((I == null || I.d()) ? jh6.M0(2131745917, null) : null);
            } else if (i == 1 && am3Var.O0 && am3Var.Q0 != 0 && dialog.top_message == 0) {
                qh7 I2 = I();
                if (I2 == null || I2.d()) {
                    xh3Var.setCustomMessage(fi3.v(am3Var.Q0));
                } else {
                    xh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && am3Var.S0 != 0 && dialog.top_message == 0) {
                qh7 I3 = I();
                if (I3 == null || I3.d()) {
                    xh3Var.setCustomMessage(fi3.v(am3Var.S0));
                } else {
                    xh3Var.setCustomMessage(null);
                }
            } else {
                xh3Var.setCustomMessage(null);
            }
            xh3Var.e0(dialog, this.h, this.r);
            if (xh3Var.getMeasuredHeight() > 0 && xh3Var.getMeasuredHeight() != xh3Var.D()) {
                xh3Var.requestLayout();
            }
            boolean z = xh3Var.e;
            boolean z2 = this.K;
            if (z != z2) {
                xh3Var.e = z2;
                xh3Var.requestLayout();
            }
            im3 im3Var = this.Q;
            if (im3Var != null && i < 10) {
                long j = dialog.id;
                ArrayList arrayList2 = im3Var.d;
                if (!im3Var.a.contains(Long.valueOf(j)) && !im3Var.b.contains(Long.valueOf(j)) && !im3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((di3) view).setRecentMeUrl((TLRPC.RecentMeUrl) J(i));
        } else if (i4 == 5) {
            ym3 ym3Var = (ym3) view;
            int i9 = this.b0;
            int F = F();
            this.b0 = F;
            gvb gvbVar = ym3Var.n;
            TextView textView = ym3Var.h;
            ca9 ca9Var = ym3Var.f;
            if (ym3Var.r != F) {
                ym3Var.r = F;
                if (F == 0 || F == 1) {
                    M02 = jh6.M0(2131747890, null);
                    textView.setText(jh6.M0(2131747892, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        ca9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(jh6.M0(2131750682, null));
                            str3 = jh6.M0(2131750681, null);
                        } else {
                            textView.setText(jh6.M0(2131750684, null));
                            str3 = jh6.M0(2131750683, null);
                        }
                    } else if (F != 4) {
                        ca9Var.setAutoRepeat(true);
                        M02 = jh6.M0(2131750767, null);
                        textView.setText(jh6.M0(2131750768, null));
                        i2 = R.raw.filter_new;
                    } else {
                        ca9Var.setAutoRepeat(false);
                        textView.setText(jh6.M0(2131750680, null));
                        str3 = jh6.M0(2131750679, null);
                    }
                    ca9Var.setVisibility(0);
                    if (ym3Var.r == 1) {
                        if (ym3Var.d) {
                            ym3Var.a = 1.0f;
                            String M03 = jh6.M0(2131747891, null);
                            if (am.R1() && !am.Q1()) {
                                M03 = M03.replace('\n', ' ');
                            }
                            gvbVar.a(M03, true, false);
                            ym3Var.requestLayout();
                        } else {
                            ym3Var.a(true);
                        }
                    }
                    if (ym3Var.s != i3) {
                        ca9Var.f(i3, 100, 100, null);
                        ca9Var.d();
                        ym3Var.s = i3;
                    }
                    if (am.R1() && !am.Q1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    gvbVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M02;
                i3 = i10;
                ca9Var.setVisibility(0);
                if (ym3Var.r == 1) {
                }
                if (ym3Var.s != i3) {
                }
                if (am.R1()) {
                    str3 = str3.replace('\n', ' ');
                }
                gvbVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.b0 != 4) {
                    ym3Var.setOnUtyanAnimationEndListener(new em3(this, objArr == true ? 1 : 0));
                    ym3Var.setOnUtyanAnimationUpdateListener(new cx(this, b));
                    if (!ym3Var.d && this.f == 0) {
                        am3Var.U4(0.0f);
                        for (zl3 zl3Var : am3Var.f0) {
                            ((pa6) zl3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                ym3Var.a(false);
                            }
                        } else if (ym3Var.d && this.b0 == 0) {
                            ValueAnimator valueAnimator = ym3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ym3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(ym3Var.a, 0.0f).setDuration(250L);
                            ym3Var.e = duration;
                            duration.setInterpolator(nv3.d);
                            ym3Var.e.addUpdateListener(new wm3(ym3Var, (byte) 1));
                            ym3Var.e.addListener(new xm3(ym3Var, (byte) 0));
                            ym3Var.e.start();
                        }
                    } else if (!ym3Var.d) {
                        ym3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((ajc) view).d((TLRPC.User) J(i), null, null, false);
        } else if (i4 == 7) {
            yk5 yk5Var = (yk5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                yk5Var.setText(jh6.M0((this.f == 0 && this.e) ? 2131751763 : 2131742303, null));
            } else if (i == 0) {
                yk5Var.setText(jh6.M0(2131748979, null));
            } else {
                yk5Var.setText(jh6.M0(2131748978, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.U;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        yk5 yk5Var2 = (yk5) view;
                        yk5Var2.setTextSize(14.0f);
                        if (yk5Var2.getTextView() != null) {
                            hxb.X(yk5Var2.getTextView(), jwb.y6, null);
                        } else {
                            yk5Var2.setTextColor(jwb.x0(null, jwb.y6, false));
                        }
                        hxb.h(jwb.e7, null, yk5Var2);
                        byte b2 = ((vl3) J(i)).a;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                if (b2 == 2) {
                                    yk5Var2.setText(jh6.M0(2131750733, null));
                                    break;
                                }
                            } else {
                                yk5Var2.setText(jh6.M0(2131748031, null));
                                break;
                            }
                        } else {
                            yk5Var2.setText(jh6.M0(2131748032, null));
                            break;
                        }
                        break;
                    case 15:
                        ((vj9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((in3) view).set(requestPeerType);
                        break;
                    case 17:
                        zm3 zm3Var = (zm3) view;
                        TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = ((jm3) this.N.get(i)).i;
                        if (tL_chatlists_chatlistUpdates != null) {
                            int size = tL_chatlists_chatlistUpdates.missing_peers.size();
                            zm3Var.b(am.Q2(jh6.G(size, "FolderUpdatesTitle", new Object[0]), jwb.I6, 0, null, null), jh6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                ab5 ab5Var = (ab5) view;
                                if (am3Var.O0) {
                                    if (i == 0) {
                                        ab5Var.setText(jh6.M0(am3Var.R0 != 0 ? 2131745918 : 2131745916, null));
                                        break;
                                    } else {
                                        ab5Var.setText(jh6.M0(2131745915, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        ab5Var.setText(jh6.M0(2131750540, null));
                                        break;
                                    } else {
                                        ab5Var.setText(jh6.M0(2131745915, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                xh3 xh3Var2 = (xh3) view;
                                sh3 sh3Var = new sh3();
                                sh3Var.a = jh6.M0(2131744347, null);
                                sh3Var.b = jh6.M0(2131744348, null);
                                xh3Var2.s2 = false;
                                xh3Var2.t2 = false;
                                xh3Var2.setDialog(sh3Var);
                                if (xh3Var2.getMeasuredHeight() > 0 && xh3Var2.getMeasuredHeight() != xh3Var2.D()) {
                                    xh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((yk5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                xh3 xh3Var3 = (xh3) view;
                                if (J2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat3 = (TLRPC.Chat) J2;
                                    xh3Var3.Q0 = ve2.e0(i5, chat3);
                                    xh3Var3.setCustomMessageWithoutRebuild(jh6.G(chat3.participants_count, "Members", new Object[0]));
                                    xh3Var3.d0(-chat3.id, null, 0, false, false);
                                    break;
                                } else {
                                    TLRPC.User user = (TLRPC.User) J2;
                                    xh3Var3.Q0 = ve2.f0(i5, user);
                                    xh3Var3.setCustomMessageWithoutRebuild(jh6.M0(2131753143, null));
                                    xh3Var3.d0(user.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof btb)) {
                    return;
                }
                btb btbVar = (btb) view;
                int i13 = jwb.q6;
                btbVar.g(i13, i13);
                if (requestPeerType == null) {
                    btbVar.o(R.drawable.msg_groups_create, jh6.M0(2131751706, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    btbVar.o(R.drawable.msg_channel_create, jh6.M0(2131751711, null), true);
                } else {
                    btbVar.o(R.drawable.msg_groups_create, jh6.M0(2131751705, null), true);
                }
                btbVar.E = true;
                btbVar.setOffsetFromImage(75);
            }
        } else {
            rtb rtbVar = (rtb) view;
            rtbVar.setText(jh6.M0(2131743839, null));
            if (this.P == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.P = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.B6, false), PorterDuff.Mode.MULTIPLY));
            }
            hc6 textView2 = rtbVar.getTextView();
            if (textView2 != null) {
                hxb.x(textView2, this.P, jwb.B6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(am.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, am3Var.R3 ? null : this.P, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // th3
    public final void v(xh3 xh3Var) {
        this.S.d5(xh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [ao4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.view.View, android.view.ViewGroup, b6] */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.view.View, di3, rg0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [ym3] */
    /* JADX WARN: Type inference failed for: r2v17, types: [ajc] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.view.View, yk5] */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, mka] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v20, types: [km3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.view.View, hm3] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.view.View, yk5] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.view.View, android.widget.LinearLayout, vj9] */
    /* JADX WARN: Type inference failed for: r2v24, types: [gm3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [zm3] */
    /* JADX WARN: Type inference failed for: r2v26, types: [n82] */
    /* JADX WARN: Type inference failed for: r2v27, types: [android.view.ViewGroup, km3] */
    /* JADX WARN: Type inference failed for: r2v28, types: [ab5] */
    /* JADX WARN: Type inference failed for: r2v29, types: [yk5] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.view.View, btb] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, yk5] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        ewb ewbVar;
        ?? r2;
        xh3 xh3Var;
        byte b = 2;
        am3 am3Var = this.S;
        long j = this.W;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i3 = this.h;
                if (i3 == 2 || i3 == 15) {
                    i2 = 15;
                    ewbVar = null;
                    r2 = new b39(context, null);
                } else {
                    i2 = 15;
                    ewbVar = null;
                    xh3 xh3Var2 = new xh3(am3Var, this.c, false, this.G, null);
                    if (O()) {
                        fm3 fm3Var = new fm3(this, b2);
                        xh3Var2.J1 = true;
                        xh3Var2.K1 = fm3Var;
                    }
                    xh3Var2.setArchivedPullAnimation(this.M);
                    xh3Var2.setPreloader(this.Q);
                    xh3Var2.setDialogCellDelegate(this);
                    xh3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        xh3Var2.G = new ima(xh3Var2.getContext(), xh3Var2, false, R.drawable.forward_to_stories, xh3Var2.J4);
                        xh3Var2.F = true;
                    }
                    if (j != 0) {
                        xh3Var2.O0 = true;
                    }
                    r2 = xh3Var2;
                }
                if (this.h == i2) {
                    hxb.h(jwb.d6, ewbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new ao4(context, null);
                r2.setIsSingleCell(true);
                r3 = i == 13 ? (byte) 18 : (byte) 7;
                r2.setViewType(r3);
                if (r3 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((am.q.y * 0.5f) / am.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? yk5Var = new yk5(context);
                yk5Var.setText(jh6.M0(2131746018, null));
                TextView textView = new TextView(context);
                ku2.s(textView, 1, 15.0f);
                zr8.x(textView, jwb.L6, null, null, 2131746017);
                textView.setGravity((jh6.a0 ? 3 : 5) | 16);
                yk5Var.addView(textView, b1f.d(-1, -1.0f, (jh6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new jh3(this, b));
                xh3Var = yk5Var;
                r2 = xh3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                hxb.h(jwb.a7, null, r2);
                View view = new View(context);
                hxb.Z(view, context, R.drawable.greydivider, jwb.b7);
                r2.addView(view, b1f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new di3(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new zc0((ewb) null);
                r2.w = am.M(40.0f);
                r2.F = am.M(10.0f);
                r2.H = djc.t0;
                jwb.S(context);
                imageReceiver.q0(am.M(26.0f));
                break;
            case 5:
                r2 = new ym3(context);
                break;
            case 6:
                r2 = new ajc(context, 8, 0, false);
                break;
            case 7:
                r2 = new yk5(context);
                if (!am3Var.O0) {
                    r2.setPadding(0, 0, 0, am.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new mka(context, (gp9) null);
                Drawable X0 = jwb.X0(context, R.drawable.greydivider, jwb.b7);
                zo2 zo2Var = new zo2(new ColorDrawable(jwb.x0(null, jwb.a7, false)), X0);
                zo2Var.x = true;
                r2.setBackgroundDrawable(zo2Var);
                E(r2, X0);
                break;
            case 9:
            case 12:
            default:
                r2 = new btb(context);
                if (this.h == 15) {
                    hxb.h(jwb.d6, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new km3(this, context);
                break;
            case 11:
                r2 = new hm3(this, context);
                Drawable X02 = jwb.X0(context, R.drawable.greydivider, jwb.b7);
                zo2 zo2Var2 = new zo2(new ColorDrawable(jwb.x0(null, jwb.a7, false)), X02);
                zo2Var2.x = true;
                r2.setBackgroundDrawable(zo2Var2);
                E(r2, X02);
                break;
            case 14:
                r2 = new yk5(this.c, jwb.f7, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new vj9(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                hxb.h(jwb.a7, null, r2);
                break;
            case 16:
                r2 = new gm3(this, context);
                break;
            case 17:
                r2 = new zm3(context);
                break;
            case 18:
                r2 = new n82(context, r3);
                break;
            case 19:
                r2 = new km3(this, context);
                r2.addView(new ws(this.c, this.G, null, new em3(this, (byte) 1), null), b1f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new ab5(context, null);
                break;
            case 22:
                r2 = new yk5(context);
                break;
            case 23:
                xh3 xh3Var3 = new xh3(am3Var, this.c, false, this.G, null);
                xh3Var = xh3Var3;
                if (j != 0) {
                    xh3Var3.O0 = true;
                    xh3Var3.P0 = true;
                    xh3Var = xh3Var3;
                }
                r2 = xh3Var;
                break;
        }
        r2.setLayoutParams(new lf9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new ie9(r2);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof xh3) {
            xh3 xh3Var = (xh3) view;
            xh3Var.Z(this.I, false);
            xh3Var.c0(this.y.contains(Long.valueOf(xh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(xh3 xh3Var) {
    }

    public void w(xh3 xh3Var) {
    }
}
