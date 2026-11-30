// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class fm3 extends qa9 {
    public boolean A0;
    public rh4 B0;
    public int C0;
    public boolean D0;
    public String E;
    public int E0;
    public lsb F0;
    public int G0;
    public boolean H0;
    public boolean I0;
    public String N;
    public boolean O;
    public int Q;
    public String S;
    public int T;
    public int U;
    public oj3 V;
    public final byte W;
    public boolean X;
    public boolean Y;
    public String a0;
    public byte b0;
    public String c0;
    public boolean d;
    public int d0;
    public final Activity e;
    public int e0;
    public pl3 f;
    public int f0;
    public int g0;
    public pl3 h;
    public int h0;
    public final int i0;
    public final lc3 j0;
    public final yl3 k0;
    public nsb l0;
    public final long m0;
    public long o0;
    public View p0;
    public ie3 q0;
    public lh7 r;
    public ArrayList r0;
    public final gk3 s0;
    public final int t0;
    public ArrayList u0;
    public final ArrayList v0;
    public int w;
    public final ArrayList w0;
    public int x;
    public String x0;
    public ik6 y0;
    public final ArrayList z0;
    public cm3 c = cm3.d;
    public int n = -1;
    public ArrayList s = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList F = new ArrayList();
    public final ArrayList G = new ArrayList();
    public ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final HashSet M = new HashSet();
    public int P = 0;
    public int R = 0;
    public int Z = -1;
    public boolean n0 = false;

    /* JADX WARN: Multi-variable type inference failed */
    public fm3(Activity activity, gk3 gk3Var, int i, int i2, lc3 lc3Var, boolean z) {
        int i3 = wec.t0;
        this.t0 = i3;
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = null;
        this.y0 = new ik6();
        this.z0 = new ArrayList();
        this.G0 = -1;
        this.H0 = true;
        this.I0 = true;
        this.j0 = lc3Var;
        this.s0 = gk3Var;
        z0a z0aVar = (z0a) this;
        yl3 yl3Var = new yl3(z0aVar);
        this.k0 = yl3Var;
        yl3Var.a = new rq9(z0aVar, (byte) 28);
        yl3Var.p = z;
        this.e = activity;
        this.W = i;
        this.i0 = i2;
        this.m0 = wec.h(i3).e();
        if (i2 != 15) {
            uh7.a0(i3).a.c(new at(i3, i2, (Object) new xl3(this), (byte) 6));
        }
        qu6.d0(i3).P0(true);
    }

    public static boolean X(String str, String str2) {
        if (str2 != null && str != null) {
            String[] split = str.toLowerCase().split(" ");
            for (int i = 0; i < split.length; i++) {
                String str3 = split[i];
                if (str3 != null && (str3.startsWith(str2) || str2.startsWith(split[i]))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 1 || i == 4 || i == 10) ? false : true;
    }

    public final void E() {
        StringBuilder sb;
        boolean z = this.O;
        ArrayList arrayList = this.v0;
        ArrayList arrayList2 = this.w0;
        if (z) {
            sb = null;
            while (arrayList2.size() > 0) {
                em3 em3Var = (em3) arrayList2.remove(0);
                this.u0.remove(em3Var);
                arrayList.remove(em3Var);
                this.y0.l(em3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(em3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(em3Var.c);
                }
            }
            if (sb == null) {
                sb = new StringBuilder("1");
            } else {
                sb.append(")");
            }
        } else {
            arrayList2.clear();
            arrayList.clear();
            this.u0.clear();
            this.y0.b();
            sb = new StringBuilder("1");
        }
        String str = this.N;
        G(str != null ? str.trim() : null);
        f();
        boolean z2 = this.O;
        int i = this.t0;
        if (z2) {
            uh7.a0(i).a.c(new ie3((z0a) this, sb, (byte) 11));
        } else {
            uh7.a0(i).a.c(new gw0(i, (byte) 4));
        }
    }

    public final boolean F(Object obj) {
        if (this.i0 != 14) {
            return true;
        }
        boolean z = obj instanceof TLRPC.User;
        gk3 gk3Var = this.s0;
        if (z) {
            return ((TLRPC.User) obj).bot ? gk3Var.C2 : gk3Var.B2;
        }
        if (!(obj instanceof TLRPC.Chat)) {
            return false;
        }
        TLRPC.Chat chat = (TLRPC.Chat) obj;
        return gd2.T(chat) ? gk3Var.A2 : gd2.n0(chat) ? gk3Var.x2 || gk3Var.y2 : gk3Var.x2 || gk3Var.z2;
    }

    public final void G(String str) {
        oj3 oj3Var;
        String str2;
        String str3;
        this.x0 = str;
        ArrayList arrayList = this.w0;
        arrayList.clear();
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList2 = this.v0;
            arrayList2.clear();
            int size = this.u0.size();
            for (int i = 0; i < size; i++) {
                oj3 oj3Var2 = this.V;
                if ((oj3Var2 == null || oj3Var2.a() != ((em3) this.u0.get(i)).c) && F(((em3) this.u0.get(i)).a)) {
                    arrayList2.add((em3) this.u0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.u0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            em3 em3Var = (em3) this.u0.get(i2);
            if (em3Var != null && em3Var.a != null && (((oj3Var = this.V) == null || oj3Var.a() != em3Var.c) && F(((em3) this.u0.get(i2)).a))) {
                TLObject tLObject = em3Var.a;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    str2 = chat.monoforum ? up4.j(this.t0, chat, false) : chat.title;
                    str3 = ((TLRPC.Chat) em3Var.a).username;
                } else if (tLObject instanceof TLRPC.User) {
                    str2 = jfc.r((TLRPC.User) tLObject);
                    str3 = ((TLRPC.User) em3Var.a).username;
                } else if (tLObject instanceof TLRPC.ChatInvite) {
                    str2 = ((TLRPC.ChatInvite) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(em3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(cm3 cm3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(cm3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new gn2(R.drawable.arrows_select, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    public final Object I(int i) {
        int i2;
        int i3;
        TLRPC.Chat M0;
        int i4;
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (i > 0 && i - 1 < arrayList.size()) {
                return arrayList.get(i4);
            }
            i = ls2.k(1, i, arrayList);
        }
        ArrayList arrayList2 = this.K;
        if (!arrayList2.isEmpty()) {
            if (i > 0) {
                return arrayList2.get(i - 1);
            }
            return null;
        }
        if (O()) {
            ?? L = L();
            ArrayList arrayList3 = this.O ? this.w0 : this.v0;
            if (i > L && (i3 = (i - 1) - (L == true ? 1 : 0)) < arrayList3.size()) {
                TLObject tLObject = ((em3) arrayList3.get(i3)).a;
                boolean z = tLObject instanceof TLRPC.User;
                int i5 = this.t0;
                if (!z) {
                    return (!(tLObject instanceof TLRPC.Chat) || (M0 = ef7.s1(i5).M0(Long.valueOf(((TLRPC.Chat) tLObject).id))) == null) ? tLObject : M0;
                }
                TLRPC.User X1 = ef7.s1(i5).X1(Long.valueOf(((TLRPC.User) tLObject).id));
                return X1 != null ? X1 : tLObject;
            }
            i -= J();
        }
        ArrayList arrayList4 = this.G;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = ls2.k(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.F;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = ls2.k(1, i, arrayList5);
        }
        yl3 yl3Var = this.k0;
        ArrayList arrayList6 = yl3Var.e;
        ArrayList arrayList7 = yl3Var.d;
        ArrayList arrayList8 = yl3Var.j;
        int size = this.s.size();
        int size2 = arrayList7.size();
        if (size + size2 > 0 && (J() > 0 || !arrayList4.isEmpty() || !arrayList.isEmpty())) {
            if (i == 0) {
                return null;
            }
            i--;
        }
        int size3 = arrayList8.size();
        if (size3 > 3 && this.I0) {
            size3 = 3;
        }
        int size4 = arrayList6.size();
        int i6 = (size4 <= 3 || !this.H0) ? size4 : 3;
        boolean isEmpty = arrayList6.isEmpty();
        int i7 = 0;
        ArrayList arrayList9 = this.L;
        int size5 = (isEmpty && arrayList9.isEmpty()) ? 0 : arrayList9.size() + i6 + 1;
        if (i >= 0 && i < size) {
            return this.s.get(i);
        }
        int i8 = i - size;
        if (i8 >= 0 && i8 < size2) {
            return arrayList7.get(i8);
        }
        int i9 = i8 - size2;
        if (i9 >= 0 && i9 < size3) {
            return arrayList8.get(i9);
        }
        int i10 = i9 - size3;
        if (i10 <= 0 || i10 >= size5) {
            i2 = i10 - size5;
        } else {
            int i11 = i10 - 1;
            if (i11 >= 0 && i11 < arrayList9.size()) {
                return arrayList9.get(i11);
            }
            i2 = i11 - arrayList9.size();
            if (i2 >= 0 && i2 < arrayList6.size()) {
                return arrayList6.get(i2);
            }
        }
        ArrayList arrayList10 = this.I;
        int size6 = arrayList10.isEmpty() ? 0 : arrayList10.size() + 1;
        if (i2 > 0 && i2 <= arrayList10.size()) {
            return arrayList10.get(i2 - 1);
        }
        if (!this.Y && !arrayList10.isEmpty()) {
            i7 = 1;
        }
        int i12 = i2 - (size6 + i7);
        ArrayList arrayList11 = this.J;
        if (!arrayList11.isEmpty()) {
            arrayList11.size();
        }
        if (i12 <= 0 || i12 > arrayList11.size()) {
            return null;
        }
        return arrayList11.get(i12 - 1);
    }

    public final int J() {
        ArrayList arrayList = this.O ? this.w0 : this.v0;
        return (L() ? 1 : 0) + (!arrayList.isEmpty() ? arrayList.size() + 1 : 0);
    }

    public final int K() {
        if (this.E0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = arrayList.isEmpty() ? 0 : arrayList.size() + 1;
        ArrayList arrayList2 = this.K;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.O) {
                return size;
            }
        }
        ArrayList arrayList3 = this.G;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.F;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        int size3 = this.k0.d.size();
        int i = size + size2 + size3;
        return size2 + size3 > 0 ? (J() <= 0 && arrayList3.isEmpty() && arrayList.isEmpty()) ? i : i + 1 : i;
    }

    public final boolean L() {
        if (this.O || qu6.d0(this.t0).j1.isEmpty()) {
            return false;
        }
        return this.i0 != 14 || this.s0.B2;
    }

    public final boolean M() {
        return R() && J() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    public final boolean N(int i) {
        int i2;
        int i3;
        if (this.O && this.K.isEmpty()) {
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                i = ls2.k(1, i, arrayList);
            }
            if (O()) {
                ?? L = L();
                ArrayList arrayList2 = this.O ? this.w0 : this.v0;
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList2.size()) {
                    i -= J();
                }
            }
            yl3 yl3Var = this.k0;
            ArrayList arrayList3 = yl3Var.e;
            ArrayList arrayList4 = yl3Var.d;
            int size = this.s.size();
            int size2 = arrayList4.size();
            int size3 = yl3Var.j.size();
            if (size3 > 3 && this.I0) {
                size3 = 3;
            }
            int size4 = arrayList3.size();
            int i4 = (size4 <= 3 || !this.H0) ? size4 : 3;
            boolean isEmpty = arrayList3.isEmpty();
            ArrayList arrayList5 = this.L;
            int size5 = (isEmpty && arrayList5.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            int size6 = this.F.size();
            if (size6 > 0) {
                if (i < 0 || i >= size6) {
                    i -= size6 + 1;
                }
            }
            if (size + size2 > 0 && (J() > 0 || !this.G.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            if ((i < 0 || i >= size) && (((i2 = i - size) < 0 || i2 >= size2) && ((i3 = i2 - size2) <= 0 || i3 >= size3))) {
                int i5 = i3 - size3;
                if (i5 > 0 && i5 < size5) {
                    return true;
                }
                int i6 = i5 - size5;
                ArrayList arrayList6 = this.I;
                int size7 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
                if (i6 <= 0 || i6 >= size7) {
                    ArrayList arrayList7 = this.J;
                    if (!arrayList7.isEmpty()) {
                        arrayList7.size();
                    }
                    if (this.c != cm3.d || this.d) {
                        arrayList7.isEmpty();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O() {
        return this.W != 2 && M();
    }

    public final void P() {
        if ((this.R == 0 || this.P == 0) && this.h0 == this.e0) {
            oj3 oj3Var = this.V;
            if (oj3Var == null || oj3Var.a() == 0 || this.Y) {
                V(this.h0, this.a0);
            } else {
                U(this.h0, this.a0);
            }
        }
    }

    public final void Q(long j, TLObject tLObject) {
        em3 em3Var = (em3) this.y0.f(j);
        if (em3Var == null) {
            em3Var = new em3();
            this.y0.k(j, em3Var);
        } else {
            this.u0.remove(em3Var);
        }
        this.u0.add(0, em3Var);
        em3Var.c = j;
        em3Var.a = tLObject;
        em3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str = this.N;
        G(str != null ? str.trim() : null);
        f();
        int i = this.t0;
        uh7.a0(i).a.c(new am0(i, j, (byte) 2));
    }

    public final boolean R() {
        int i = this.i0;
        return (i == 2 || i == 4 || i == 5 || i == 6 || i == 1 || i == 11 || i == 15) ? false : true;
    }

    public final void S() {
        int K;
        ArrayList arrayList = this.L;
        if (arrayList.isEmpty() || (K = K()) >= b()) {
            return;
        }
        int size = arrayList.size();
        arrayList.clear();
        q(K + 1, size);
        int size2 = this.k0.e.size();
        if (this.H0) {
            size2 = Math.min(3, size2);
        }
        if (size2 <= 0) {
            s(K);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(int i, String str) {
        String str2;
        if (str != null && str.equals(this.N) && (i == this.D0 || TextUtils.isEmpty(str))) {
            return;
        }
        this.N = str;
        this.D0 = i;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        pl3 pl3Var = this.h;
        if (pl3Var != null) {
            hl.r(pl3Var);
            this.h = null;
        }
        lh7 lh7Var = this.r;
        if (lh7Var != null) {
            hl.r(lh7Var);
            this.r = null;
        }
        if (this.n >= 0) {
            ConnectionsManager.getInstance(this.t0).cancelRequest(this.n, true);
            this.n = -1;
        }
        String trim = str != null ? str.trim() : null;
        G(trim);
        byte b = 0;
        if (!TextUtils.equals(this.S, trim)) {
            this.S = trim;
            this.L.clear();
            if (this.T != 0) {
                ConnectionsManager.getInstance(this.t0).cancelRequest(this.T, true);
                this.T = 0;
            }
            if (trim == null || trim.length() < 4 || (wec.h(this.t0).p() && ef7.s1(this.t0).J2())) {
                this.S = null;
            } else {
                TLRPC.TL_contacts_getSponsoredPeers tL_contacts_getSponsoredPeers = new TLRPC.TL_contacts_getSponsoredPeers();
                this.S = trim;
                tL_contacts_getSponsoredPeers.q = trim;
                this.T = ConnectionsManager.getInstance(this.t0).sendRequest(tL_contacts_getSponsoredPeers, new ye((z0a) this, (byte) 19));
            }
        }
        if (TextUtils.isEmpty(trim)) {
            this.x0 = null;
            this.k0.s = false;
            this.s.clear();
            this.H.clear();
            this.K.clear();
            this.w = 0;
            this.x = 0;
            this.E = null;
            this.y.clear();
            this.k0.f(null, null);
            int i2 = this.i0;
            if (i2 != 15) {
                yl3 yl3Var = this.k0;
                boolean z = i2 != 11;
                boolean z2 = z;
                boolean z3 = i2 == 2 || i2 == 11;
                boolean z4 = i2 == 0;
                oj3 oj3Var = this.V;
                yl3Var.h(null, true, true, z, z2, z3, 0L, z4, 0, 0, oj3Var != null ? oj3Var.a() : 0L, null);
            }
            this.O = false;
            this.e0 = 0;
            this.E0 = 0;
            this.H0 = true;
            this.I0 = true;
            oj3 oj3Var2 = this.V;
            if (oj3Var2 != null) {
                oj3Var2.d(false, true);
            }
            if (this.i0 != 15) {
                W(null);
                V(0, null);
                U(0, null);
            }
            f();
            this.z0.clear();
            this.A0 = false;
            rh4 rh4Var = this.B0;
            if (rh4Var != null) {
                ((jh3) rh4Var).i(false, null, this.z0, false);
                return;
            }
            return;
        }
        this.k0.f(this.s, this.w0);
        this.w = 0;
        this.x = 0;
        this.E = null;
        this.y.clear();
        if (this.W != 2 && trim.startsWith("#") && trim.length() == 1) {
            this.X = true;
            yl3 yl3Var2 = this.k0;
            if (yl3Var2.s) {
                this.J.clear();
                this.K.clear();
                ArrayList arrayList = this.k0.q;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    this.K.add(((hz9) arrayList.get(i3)).a);
                }
                this.H0 = true;
                this.I0 = true;
                this.E0 = 0;
                f();
                oj3 oj3Var3 = this.V;
                if (oj3Var3 != null) {
                    oj3Var3.d(false, false);
                }
            } else {
                uh7.a0(yl3Var2.m).a.c(new gz9(yl3Var2, b));
            }
        } else {
            this.K.clear();
        }
        int i4 = this.e0 + 1;
        this.e0 = i4;
        this.E0 = 3;
        this.H0 = true;
        this.I0 = true;
        f();
        oj3 oj3Var4 = this.V;
        if (oj3Var4 != null) {
            oj3Var4.d(true, false);
        }
        if (trim != null) {
            String trim2 = trim.trim();
            if (trim2.length() > 1 && (trim2.charAt(0) == '#' || trim2.charAt(0) == '$')) {
                int indexOf = trim2.indexOf(64);
                String substring = trim2.substring(1);
                if (indexOf >= 0) {
                    trim2.substring(indexOf + 1);
                }
                str2 = substring;
                gp3 gp3Var = Utilities.g;
                z0a z0aVar = (z0a) this;
                pl3 pl3Var2 = new pl3(z0aVar, trim, i4, str, (byte) 0);
                this.f = pl3Var2;
                gp3Var.d(pl3Var2, 300L);
                if (str2 == null) {
                    this.E0++;
                    lh7 lh7Var2 = new lh7((Object) z0aVar, i4, (Object) str2, (byte) 20);
                    this.r = lh7Var2;
                    hl.e3(lh7Var2, 300L);
                    return;
                }
                return;
            }
        }
        str2 = null;
        gp3 gp3Var2 = Utilities.g;
        z0a z0aVar2 = (z0a) this;
        pl3 pl3Var22 = new pl3(z0aVar2, trim, i4, str, (byte) 0);
        this.f = pl3Var22;
        gp3Var2.d(pl3Var22, 300L);
        if (str2 == null) {
        }
    }

    public final void U(int i, String str) {
        oj3 oj3Var = this.V;
        if (oj3Var == null || oj3Var.a() == 0 || this.W == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.a0) && TextUtils.isEmpty(str)) {
            return;
        }
        int i2 = this.R;
        int i3 = this.t0;
        if (i2 != 0) {
            ConnectionsManager.getInstance(i3).cancelRequest(this.R, true);
            this.R = 0;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.I;
        if (isEmpty) {
            this.x0 = null;
            this.J.clear();
            arrayList.clear();
            this.U = 0;
            this.a0 = null;
            this.O = false;
            f();
            return;
        }
        if (this.i0 != 15) {
            long a = this.V.a();
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            tL_messages_search.limit = 20;
            tL_messages_search.q = str;
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_search.peer = ef7.s1(i3).j1(a);
            if (str.equals(this.a0) && !arrayList.isEmpty()) {
                tL_messages_search.add_offset = arrayList.size();
            }
            this.a0 = str;
            int i4 = 1 + this.U;
            this.U = i4;
            this.R = ConnectionsManager.getInstance(i3).sendRequest(tL_messages_search, new ul3(this, str, i4, i, tL_messages_search, (byte) 0), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(int i, String str) {
        if (this.W != 0) {
            if (TextUtils.isEmpty(this.a0) && TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = this.P;
            int i3 = this.t0;
            if (i2 != 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(this.P, true);
                this.P = 0;
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            ArrayList arrayList = this.J;
            if (isEmpty || this.V.a() != 0) {
                this.x0 = null;
                arrayList.clear();
                this.I.clear();
                this.Q = 0;
                this.a0 = null;
                this.b0 = (byte) 0;
                this.O = false;
                f();
                return;
            }
            G(str);
            this.k0.f(this.s, this.w0);
            if (this.i0 == 15) {
                int i4 = this.E0 - 1;
                this.E0 = i4;
                oj3 oj3Var = this.V;
                if (oj3Var != null) {
                    oj3Var.d(i4 > 0, true);
                    this.V.c();
                    return;
                }
                return;
            }
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
            byte b = this.c.a;
            tL_messages_searchGlobal.broadcasts_only = (b & 2) != 0;
            tL_messages_searchGlobal.groups_only = (b & 4) != 0;
            tL_messages_searchGlobal.users_only = (b & 8) != 0;
            tL_messages_searchGlobal.limit = 20;
            tL_messages_searchGlobal.q = str;
            tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_searchGlobal.flags |= 1;
            tL_messages_searchGlobal.folder_id = this.D0 ? 1 : 0;
            if (!str.equals(this.a0)) {
                this.d = false;
            }
            if (str.equals(this.a0) && this.b0 == this.c.a && !arrayList.isEmpty() && this.h0 == this.e0) {
                a77 a77Var = (a77) b00.g(1, arrayList);
                tL_messages_searchGlobal.offset_id = a77Var.e1();
                tL_messages_searchGlobal.offset_rate = this.d0;
                tL_messages_searchGlobal.offset_peer = ef7.s1(i3).j1(a77.B1(a77Var.k.peer_id));
            } else {
                tL_messages_searchGlobal.offset_rate = 0;
                tL_messages_searchGlobal.offset_id = 0;
                tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
            }
            this.a0 = str;
            this.b0 = this.c.a;
            int i5 = this.Q + 1;
            this.Q = i5;
            this.P = ConnectionsManager.getInstance(i3).sendRequest(tL_messages_searchGlobal, new ul3(this, str, i5, i, tL_messages_searchGlobal, (byte) 1), 2);
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.G;
        arrayList.clear();
        oj3 oj3Var = this.V;
        if (oj3Var == null || oj3Var.a() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList l = ef7.s1(this.t0).h4.l(-this.V.a());
            String trim = str.trim();
            for (int i = 0; i < l.size(); i++) {
                if (l.get(i) != null && ((TLRPC.TL_forumTopic) l.get(i)).title.toLowerCase().contains(trim)) {
                    arrayList.add((TLRPC.TL_forumTopic) l.get(i));
                    ((TLRPC.TL_forumTopic) l.get(i)).searchQuery = trim;
                }
            }
        }
        f();
    }

    @Override // xa9
    public final int b() {
        if (this.E0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = !arrayList.isEmpty() ? arrayList.size() + 1 : 0;
        ArrayList arrayList2 = this.K;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.O) {
                return size;
            }
        }
        ArrayList arrayList3 = this.G;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.F;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        yl3 yl3Var = this.k0;
        int size3 = yl3Var.d.size();
        int i = size + size2 + size3;
        int size4 = yl3Var.e.size();
        if (size4 > 3 && this.H0) {
            size4 = 3;
        }
        int size5 = this.L.size() + size4;
        int size6 = yl3Var.j.size();
        if (size6 > 3 && this.I0) {
            size6 = 3;
        }
        if (size2 + size3 > 0 && (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty())) {
            i++;
        }
        if (size5 != 0) {
            i += size5 + 1;
        }
        if (size6 != 0) {
            i += size6;
        }
        ArrayList arrayList5 = this.I;
        int size7 = arrayList5.size();
        if (size7 != 0) {
            i += size7 + 1 + (!this.Y ? 1 : 0);
        }
        if (!this.Y) {
            this.Z = i;
        }
        ArrayList arrayList6 = this.J;
        int size8 = arrayList6.size();
        if ((this.c != cm3.d || this.d) && arrayList6.isEmpty()) {
            size8 = this.d ? 3 : 1;
        }
        int i2 = (arrayList5.isEmpty() || this.Y) ? size8 : 0;
        if (i2 != 0) {
            i += i2 + 1 + (!this.X ? 1 : 0);
        }
        if (this.Y) {
            this.Z = i;
        }
        this.C0 = i;
        return i;
    }

    @Override // xa9
    public final long c(int i) {
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0142, code lost:
    
        if (r14 == 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0144, code lost:
    
        if (r14 != r6) goto L134;
     */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        if (this.K.isEmpty()) {
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                if (i != 0) {
                    int i3 = i - 1;
                    if (i3 < arrayList.size()) {
                        return 9;
                    }
                    i = i3 - arrayList.size();
                }
            }
            if (O()) {
                ?? L = L();
                if (i < L) {
                    return 6;
                }
                if (i != L) {
                    if (i >= J()) {
                        i -= J();
                    }
                    return 0;
                }
            }
            ArrayList arrayList2 = this.G;
            if (!arrayList2.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList2.size()) {
                        return 3;
                    }
                    i = ls2.k(1, i, arrayList2);
                }
            }
            ArrayList arrayList3 = this.F;
            if (!arrayList3.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList3.size()) {
                        return 8;
                    }
                    i = ls2.k(1, i, arrayList3);
                }
            }
            yl3 yl3Var = this.k0;
            ArrayList arrayList4 = yl3Var.e;
            int size = this.s.size();
            int size2 = yl3Var.d.size();
            if (size + size2 > 0 && (J() > 0 || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            int size3 = yl3Var.j.size();
            if (size3 > 3 && this.I0) {
                size3 = 3;
            }
            int size4 = arrayList4.size();
            int i4 = (size4 <= 3 || !this.H0) ? size4 : 3;
            ArrayList arrayList5 = this.L;
            int size5 = (arrayList5.isEmpty() && arrayList4.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            ArrayList arrayList6 = this.J;
            int size6 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
            cm3 cm3Var = this.c;
            cm3 cm3Var2 = cm3.d;
            if ((cm3Var != cm3Var2 || this.d) && arrayList6.isEmpty()) {
                size6 = this.d ? 4 : 2;
            }
            ArrayList arrayList7 = this.I;
            if (!arrayList7.isEmpty() && !this.Y) {
                size6 = 0;
            }
            int size7 = arrayList7.isEmpty() ? 0 : arrayList7.size() + 1;
            if ((i < 0 || i >= size) && ((i2 = i - size) < 0 || i2 >= size2)) {
                int i5 = i2 - size2;
                if (i5 < 0 || i5 >= size3) {
                    int i6 = i5 - size3;
                    if (i6 < 0 || i6 >= size5) {
                        int i7 = i6 - size5;
                        if (size7 > 0) {
                            if (i7 >= 0) {
                                if (this.Y) {
                                }
                            }
                            i7 -= size7 + (!this.Y ? 1 : 0);
                        }
                        if (i7 >= 0 && i7 < size6) {
                            if (i7 != 0) {
                                if (!this.d || !arrayList6.isEmpty()) {
                                    return (this.c == cm3Var2 || !arrayList6.isEmpty()) ? 2 : 10;
                                }
                            }
                        }
                        return 4;
                    }
                    if (i6 != 0) {
                    }
                } else {
                    Object I = I(i5);
                    if (I instanceof String) {
                        if (!"section".equals((String) I)) {
                            return 7;
                        }
                    }
                }
            }
            return 0;
        }
        if (i != 0) {
            return 5;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0342  */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v69, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13, types: [org.telegram.tgnet.TLRPC$Chat] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        long j;
        boolean z;
        boolean z2;
        ArrayList<TLRPC.TL_username> arrayList;
        TLRPC.User user;
        TLRPC.Chat chat;
        String str;
        ?? r7;
        TLRPC.EncryptedChat encryptedChat;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int size;
        int size2;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        Object obj;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer;
        CharSequence charSequence4;
        boolean z6;
        CharSequence charSequence5;
        byte b;
        boolean z7;
        boolean z8;
        CharSequence charSequence6;
        int i3;
        String str2;
        int z1;
        boolean z9;
        TLRPC.Chat chat2;
        String p;
        ArrayList<TLRPC.TL_username> arrayList2;
        int i4;
        int i5;
        String str3;
        String str4;
        final p75 p75Var;
        final byte b2;
        ?? r72;
        Runnable runnable;
        SpannableStringBuilder spannableStringBuilder;
        boolean z10;
        ?? r0;
        char c;
        String str5;
        Object obj2;
        Runnable runnable2;
        String str6;
        int i6 = i;
        int i7 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList3 = this.I;
        ArrayList arrayList4 = this.K;
        ArrayList arrayList5 = this.L;
        ArrayList arrayList6 = this.y;
        int i8 = this.t0;
        ArrayList arrayList7 = this.G;
        yl3 yl3Var = this.k0;
        final byte b3 = 1;
        switch (i7) {
            case 0:
                qy8 qy8Var = (qy8) view;
                vsb.h(xrb.d6, null, qy8Var);
                long dialogId = qy8Var.getDialogId();
                boolean N = N(i6);
                Object I = I(i6);
                boolean z11 = I instanceof TLRPC.TL_sponsoredPeer;
                if (z11) {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer2 = (TLRPC.TL_sponsoredPeer) I;
                    HashSet hashSet = this.M;
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z9 = N;
                            if (!Arrays.equals((byte[]) it.next(), tL_sponsoredPeer2.random_id)) {
                                N = z9;
                            }
                        } else {
                            z9 = N;
                            hashSet.add(tL_sponsoredPeer2.random_id);
                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                            tL_messages_viewSponsoredMessage.random_id = tL_sponsoredPeer2.random_id;
                            ConnectionsManager.getInstance(i8).sendRequest(tL_messages_viewSponsoredMessage, null);
                        }
                    }
                    j = dialogId;
                    long n = ig3.n(tL_sponsoredPeer2.peer);
                    if (n >= 0) {
                        user = ef7.s1(i8).X1(Long.valueOf(n));
                        if (user != null) {
                            ArrayList<TLRPC.TL_username> arrayList8 = user.usernames;
                            p = ig3.p(this.c0, user);
                            arrayList2 = arrayList8;
                            chat2 = null;
                            String str7 = p;
                            chat = chat2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str7;
                            z2 = z9;
                        } else {
                            chat2 = null;
                            arrayList2 = null;
                            p = null;
                            String str72 = p;
                            chat = chat2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str72;
                            z2 = z9;
                        }
                    } else {
                        TLRPC.Chat M0 = ef7.s1(i8).M0(Long.valueOf(-n));
                        if (M0 != null) {
                            ArrayList<TLRPC.TL_username> arrayList9 = M0.usernames;
                            p = ig3.p(this.c0, M0);
                            arrayList2 = arrayList9;
                            chat2 = M0;
                            user = null;
                            String str722 = p;
                            chat = chat2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str722;
                            z2 = z9;
                        } else {
                            chat2 = M0;
                            user = null;
                            arrayList2 = null;
                            p = null;
                            String str7222 = p;
                            chat = chat2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str7222;
                            z2 = z9;
                        }
                    }
                    if (arrayList6.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = true;
                        i6 = ls2.k(1, i6, arrayList6);
                    }
                    if (O()) {
                        if (i6 < J()) {
                            qy8Var.N = i6 != J() + (-1);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i6 -= J();
                    } else {
                        z4 = false;
                    }
                    if (arrayList7.isEmpty()) {
                        z5 = z;
                    } else {
                        z5 = z;
                        i6 = ls2.k(1, i6, arrayList7);
                    }
                    ArrayList arrayList10 = yl3Var.e;
                    int i9 = i6;
                    ArrayList arrayList11 = yl3Var.j;
                    int size3 = this.s.size();
                    int size4 = yl3Var.d.size();
                    i2 = (size3 + size4 > 0 || (J() <= 0 && arrayList7.isEmpty() && arrayList6.isEmpty())) ? i9 : i9 - 1;
                    size = arrayList11.size();
                    if (size > 3 && this.I0) {
                        size = 3;
                    }
                    int i10 = (size > 0 || !(arrayList11.get(size + (-1)) instanceof String)) ? size : size - 2;
                    size2 = arrayList10.size();
                    int i11 = i10;
                    if (size2 > 3 && this.H0) {
                        size2 = 3;
                    }
                    int size5 = (arrayList10.isEmpty() || !arrayList5.isEmpty()) ? arrayList5.size() + size2 + 1 : 0;
                    if (!z4) {
                        qy8Var.N = (i2 == (b() - J()) + (-1) || i2 == ((size3 + i11) + size4) + (-1) || i2 == (((size3 + size5) + size) + size4) + (-1)) ? false : true;
                    }
                    if (i2 >= 0 || i2 >= this.s.size() || user != null) {
                        charSequence = null;
                    } else {
                        charSequence = (CharSequence) this.H.get(i2);
                        String p2 = jfc.p(user);
                        if (charSequence == null || user == null || p2 == null || !charSequence.toString().startsWith("@".concat(p2))) {
                            charSequence2 = charSequence;
                            charSequence = null;
                            if (charSequence == null) {
                                String str8 = z4 ? this.x0 : yl3Var.c;
                                if (!TextUtils.isEmpty(str8)) {
                                    String m = user != null ? wv2.m(0, user.first_name, user.last_name) : r7 != 0 ? r7.monoforum ? up4.j(i8, r7, false) : r7.title : null;
                                    if (m == null || (z1 = hl.z1(m, str8)) == -1) {
                                        charSequence3 = charSequence;
                                        charSequence2 = charSequence2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                                        charSequence3 = charSequence;
                                        spannableStringBuilder2.setSpan(new kp4(xrb.q6, null), z1, str8.length() + z1, 33);
                                        charSequence2 = spannableStringBuilder2;
                                    }
                                    if (arrayList == null || arrayList.size() <= 1) {
                                        obj = I;
                                    } else {
                                        String substring = str8.startsWith("@") ? str8.substring(1) : str8;
                                        int size6 = arrayList.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 < size6) {
                                                TLRPC.TL_username tL_username = arrayList.get(i12);
                                                i12++;
                                                TLRPC.TL_username tL_username2 = tL_username;
                                                obj = I;
                                                if (tL_username2.active && tL_username2.username.startsWith(substring)) {
                                                    str2 = tL_username2.username;
                                                } else {
                                                    I = obj;
                                                }
                                            } else {
                                                obj = I;
                                                str2 = null;
                                            }
                                        }
                                        if (str2 == null) {
                                            int size7 = arrayList.size();
                                            int i13 = 0;
                                            while (true) {
                                                if (i13 < size7) {
                                                    TLRPC.TL_username tL_username3 = arrayList.get(i13);
                                                    i13++;
                                                    TLRPC.TL_username tL_username4 = tL_username3;
                                                    ArrayList<TLRPC.TL_username> arrayList12 = arrayList;
                                                    if (tL_username4.active && tL_username4.username.contains(substring)) {
                                                        str2 = tL_username4.username;
                                                    } else {
                                                        arrayList = arrayList12;
                                                    }
                                                }
                                            }
                                        }
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                    }
                                    if (str != null && (user == null || z2)) {
                                        if (str8.startsWith("@")) {
                                            str8 = str8.substring(1);
                                        }
                                        try {
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                            spannableStringBuilder3.append((CharSequence) "@");
                                            spannableStringBuilder3.append((CharSequence) str);
                                            int z12 = hl.z1(str, str8);
                                            if (z12 != -1) {
                                                int length = str8.length();
                                                if (z12 == 0) {
                                                    length++;
                                                } else {
                                                    z12++;
                                                }
                                                spannableStringBuilder3.setSpan(new kp4(xrb.q6, null), z12, length + z12, 33);
                                            }
                                            charSequence3 = spannableStringBuilder3;
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                            charSequence3 = str;
                                        }
                                    }
                                    qy8Var.y(false, false);
                                    if (user == null && user.id == this.m0 && this.i0 != 16) {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = null;
                                        z6 = true;
                                        charSequence5 = xd6.M0(2131745621, null);
                                    } else {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = charSequence3;
                                        z6 = false;
                                        charSequence5 = charSequence2;
                                    }
                                    CharSequence charSequence7 = charSequence5;
                                    if (r7 != 0 || r7.participants_count == 0) {
                                        if (user != null && user.bot && (i3 = user.bot_active_users) != 0) {
                                            String H = xd6.H(' ', "BotUsersShort", i3);
                                            if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                                ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H);
                                            } else if (TextUtils.isEmpty(charSequence4)) {
                                                b = 2;
                                                z7 = true;
                                                z8 = false;
                                                charSequence6 = H;
                                            } else {
                                                z8 = false;
                                                z7 = true;
                                                b = 2;
                                                charSequence4 = TextUtils.concat(charSequence4, ", ", H);
                                                charSequence6 = charSequence4;
                                            }
                                        }
                                        b = 2;
                                        z7 = true;
                                        z8 = false;
                                        charSequence6 = charSequence4;
                                    } else {
                                        String H2 = (!gd2.T(r7) || r7.megagroup) ? xd6.H(' ', "Members", r7.participants_count) : xd6.H(' ', "Subscribers", r7.participants_count);
                                        if (charSequence4 instanceof SpannableStringBuilder) {
                                            ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H2);
                                        } else {
                                            charSequence4 = !TextUtils.isEmpty(charSequence4) ? TextUtils.concat(charSequence4, ", ", H2) : H2;
                                        }
                                        charSequence6 = charSequence4;
                                        b = 2;
                                        z7 = true;
                                        z8 = false;
                                    }
                                    lk3 lk3Var = new lk3(this, b);
                                    qy8Var.D0 = z4;
                                    qy8Var.E0 = lk3Var;
                                    qy8Var.setOnSponsoredOptionsClick(new u82(this, (byte) 21));
                                    qy8Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                                    qy8Var.z(user != null ? user : r7, encryptedChat, charSequence7, charSequence6, true, z6);
                                    qy8Var.y(this.V.a.K2.contains(Long.valueOf(qy8Var.getDialogId())), j == qy8Var.getDialogId() ? z7 : z8);
                                    break;
                                }
                            }
                            charSequence3 = charSequence;
                            obj = I;
                            qy8Var.y(false, false);
                            if (user == null) {
                            }
                            tL_sponsoredPeer = null;
                            charSequence4 = charSequence3;
                            z6 = false;
                            charSequence5 = charSequence2;
                            CharSequence charSequence72 = charSequence5;
                            if (r7 != 0) {
                            }
                            if (user != null) {
                                String H3 = xd6.H(' ', "BotUsersShort", i3);
                                if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                }
                            }
                            b = 2;
                            z7 = true;
                            z8 = false;
                            charSequence6 = charSequence4;
                            lk3 lk3Var2 = new lk3(this, b);
                            qy8Var.D0 = z4;
                            qy8Var.E0 = lk3Var2;
                            qy8Var.setOnSponsoredOptionsClick(new u82(this, (byte) 21));
                            qy8Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                            qy8Var.z(user != null ? user : r7, encryptedChat, charSequence72, charSequence6, true, z6);
                            qy8Var.y(this.V.a.K2.contains(Long.valueOf(qy8Var.getDialogId())), j == qy8Var.getDialogId() ? z7 : z8);
                        }
                    }
                    charSequence2 = null;
                    if (charSequence == null) {
                    }
                    charSequence3 = charSequence;
                    obj = I;
                    qy8Var.y(false, false);
                    if (user == null) {
                    }
                    tL_sponsoredPeer = null;
                    charSequence4 = charSequence3;
                    z6 = false;
                    charSequence5 = charSequence2;
                    CharSequence charSequence722 = charSequence5;
                    if (r7 != 0) {
                    }
                    if (user != null) {
                    }
                    b = 2;
                    z7 = true;
                    z8 = false;
                    charSequence6 = charSequence4;
                    lk3 lk3Var22 = new lk3(this, b);
                    qy8Var.D0 = z4;
                    qy8Var.E0 = lk3Var22;
                    qy8Var.setOnSponsoredOptionsClick(new u82(this, (byte) 21));
                    qy8Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                    qy8Var.z(user != null ? user : r7, encryptedChat, charSequence722, charSequence6, true, z6);
                    qy8Var.y(this.V.a.K2.contains(Long.valueOf(qy8Var.getDialogId())), j == qy8Var.getDialogId() ? z7 : z8);
                } else {
                    j = dialogId;
                    if (I instanceof TLRPC.User) {
                        user = (TLRPC.User) I;
                        arrayList = user.usernames;
                        str = ig3.p(this.c0, user);
                        z = z11;
                        z2 = N;
                        chat = null;
                    } else {
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) I;
                            z = z11;
                            TLRPC.Chat M02 = ef7.s1(i8).M0(Long.valueOf(chat3.id));
                            if (M02 != null) {
                                chat3 = M02;
                            }
                            arrayList = chat3.usernames;
                            str = ig3.p(this.c0, chat3);
                            z2 = N;
                            encryptedChat = null;
                            r7 = chat3;
                            user = null;
                        } else {
                            z = z11;
                            if (I instanceof TLRPC.EncryptedChat) {
                                TLRPC.EncryptedChat a1 = ef7.s1(i8).a1(Integer.valueOf(((TLRPC.EncryptedChat) I).id));
                                z2 = N;
                                r7 = 0;
                                str = null;
                                encryptedChat = a1;
                                user = ef7.s1(i8).X1(Long.valueOf(a1.user_id));
                                arrayList = null;
                            } else {
                                z2 = N;
                                arrayList = null;
                                user = null;
                                chat = null;
                                str = null;
                            }
                        }
                        if (arrayList6.isEmpty()) {
                        }
                        if (O()) {
                        }
                        if (arrayList7.isEmpty()) {
                        }
                        ArrayList arrayList102 = yl3Var.e;
                        int i92 = i6;
                        ArrayList arrayList112 = yl3Var.j;
                        int size32 = this.s.size();
                        int size42 = yl3Var.d.size();
                        if (size32 + size42 > 0) {
                        }
                        size = arrayList112.size();
                        if (size > 3) {
                            size = 3;
                        }
                        if (size > 0) {
                        }
                        size2 = arrayList102.size();
                        int i112 = i10;
                        if (size2 > 3) {
                            size2 = 3;
                        }
                        if (arrayList102.isEmpty()) {
                        }
                        if (!z4) {
                        }
                        if (i2 >= 0) {
                        }
                        charSequence = null;
                        charSequence2 = null;
                        if (charSequence == null) {
                        }
                        charSequence3 = charSequence;
                        obj = I;
                        qy8Var.y(false, false);
                        if (user == null) {
                        }
                        tL_sponsoredPeer = null;
                        charSequence4 = charSequence3;
                        z6 = false;
                        charSequence5 = charSequence2;
                        CharSequence charSequence7222 = charSequence5;
                        if (r7 != 0) {
                        }
                        if (user != null) {
                        }
                        b = 2;
                        z7 = true;
                        z8 = false;
                        charSequence6 = charSequence4;
                        lk3 lk3Var222 = new lk3(this, b);
                        qy8Var.D0 = z4;
                        qy8Var.E0 = lk3Var222;
                        qy8Var.setOnSponsoredOptionsClick(new u82(this, (byte) 21));
                        qy8Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                        qy8Var.z(user != null ? user : r7, encryptedChat, charSequence7222, charSequence6, true, z6);
                        qy8Var.y(this.V.a.K2.contains(Long.valueOf(qy8Var.getDialogId())), j == qy8Var.getDialogId() ? z7 : z8);
                    }
                }
                encryptedChat = null;
                r7 = chat;
                if (arrayList6.isEmpty()) {
                }
                if (O()) {
                }
                if (arrayList7.isEmpty()) {
                }
                ArrayList arrayList1022 = yl3Var.e;
                int i922 = i6;
                ArrayList arrayList1122 = yl3Var.j;
                int size322 = this.s.size();
                int size422 = yl3Var.d.size();
                if (size322 + size422 > 0) {
                }
                size = arrayList1122.size();
                if (size > 3) {
                }
                if (size > 0) {
                }
                size2 = arrayList1022.size();
                int i1122 = i10;
                if (size2 > 3) {
                }
                if (arrayList1022.isEmpty()) {
                }
                if (!z4) {
                }
                if (i2 >= 0) {
                }
                charSequence = null;
                charSequence2 = null;
                if (charSequence == null) {
                }
                charSequence3 = charSequence;
                obj = I;
                qy8Var.y(false, false);
                if (user == null) {
                }
                tL_sponsoredPeer = null;
                charSequence4 = charSequence3;
                z6 = false;
                charSequence5 = charSequence2;
                CharSequence charSequence72222 = charSequence5;
                if (r7 != 0) {
                }
                if (user != null) {
                }
                b = 2;
                z7 = true;
                z8 = false;
                charSequence6 = charSequence4;
                lk3 lk3Var2222 = new lk3(this, b);
                qy8Var.D0 = z4;
                qy8Var.E0 = lk3Var2222;
                qy8Var.setOnSponsoredOptionsClick(new u82(this, (byte) 21));
                qy8Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                qy8Var.z(user != null ? user : r7, encryptedChat, charSequence72222, charSequence6, true, z6);
                qy8Var.y(this.V.a.K2.contains(Long.valueOf(qy8Var.getDialogId())), j == qy8Var.getDialogId() ? z7 : z8);
                break;
            case 1:
                final p75 p75Var2 = (p75) view;
                if (!arrayList4.isEmpty()) {
                    String M03 = xd6.M0(2131749087, null);
                    String M04 = xd6.M0(2131752056, null);
                    final byte b4 = r6 ? (byte) 1 : (byte) 0;
                    p75Var2.b(M03, M04, new View.OnClickListener(this) { // from class: rl3
                        public final /* synthetic */ fm3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b4;
                            fm3 fm3Var = this.b;
                            switch (b5) {
                                case 0:
                                    oj3 oj3Var = fm3Var.V;
                                    if (oj3Var != null) {
                                        oj3Var.b();
                                        break;
                                    }
                                    break;
                                case 1:
                                    mj3 mj3Var = ((z0a) fm3Var).L0;
                                    x0a x0aVar = mj3Var.y0;
                                    z0a z0aVar = mj3Var.e0;
                                    String str9 = z0aVar.E;
                                    ArrayList arrayList13 = z0aVar.y;
                                    int i14 = z0aVar.x;
                                    int i15 = z0aVar.w;
                                    ArrayList arrayList14 = x0aVar.R;
                                    if (!TextUtils.equals(str9, x0aVar.b0)) {
                                        x0aVar.W();
                                        arrayList14.clear();
                                        arrayList14.addAll(arrayList13);
                                        x0aVar.Z = i15;
                                        x0aVar.Y = i15 > arrayList13.size();
                                        x0aVar.c0 = i14;
                                        x0aVar.b0 = str9;
                                        x0aVar.O(true);
                                    }
                                    mj3Var.t0 = true;
                                    mj3Var.w0.g1(0, 0);
                                    mj3Var.T();
                                    kmc kmcVar = mj3Var.N;
                                    if (kmcVar != null && kmcVar.getCurrentTabId() != 1) {
                                        mj3Var.N.e(1, 1);
                                    }
                                    x0aVar.Z(mj3Var.N0);
                                    break;
                                case 2:
                                    oj3 oj3Var2 = fm3Var.V;
                                    if (oj3Var2 != null) {
                                        oj3Var2.b();
                                        break;
                                    }
                                    break;
                                default:
                                    oj3 oj3Var3 = fm3Var.V;
                                    if (oj3Var3 != null) {
                                        oj3Var3.b();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    if (arrayList6.isEmpty()) {
                        i4 = i6;
                    } else if (i6 == 0) {
                        p75Var2.b(xd6.M0(2131746303, null), hl.F2(xd6.M0(2131746305, null), false, hl.M(-2.0f), hl.M(1.0f)), new View.OnClickListener(this) { // from class: rl3
                            public final /* synthetic */ fm3 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b5 = b3;
                                fm3 fm3Var = this.b;
                                switch (b5) {
                                    case 0:
                                        oj3 oj3Var = fm3Var.V;
                                        if (oj3Var != null) {
                                            oj3Var.b();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        mj3 mj3Var = ((z0a) fm3Var).L0;
                                        x0a x0aVar = mj3Var.y0;
                                        z0a z0aVar = mj3Var.e0;
                                        String str9 = z0aVar.E;
                                        ArrayList arrayList13 = z0aVar.y;
                                        int i14 = z0aVar.x;
                                        int i15 = z0aVar.w;
                                        ArrayList arrayList14 = x0aVar.R;
                                        if (!TextUtils.equals(str9, x0aVar.b0)) {
                                            x0aVar.W();
                                            arrayList14.clear();
                                            arrayList14.addAll(arrayList13);
                                            x0aVar.Z = i15;
                                            x0aVar.Y = i15 > arrayList13.size();
                                            x0aVar.c0 = i14;
                                            x0aVar.b0 = str9;
                                            x0aVar.O(true);
                                        }
                                        mj3Var.t0 = true;
                                        mj3Var.w0.g1(0, 0);
                                        mj3Var.T();
                                        kmc kmcVar = mj3Var.N;
                                        if (kmcVar != null && kmcVar.getCurrentTabId() != 1) {
                                            mj3Var.N.e(1, 1);
                                        }
                                        x0aVar.Z(mj3Var.N0);
                                        break;
                                    case 2:
                                        oj3 oj3Var2 = fm3Var.V;
                                        if (oj3Var2 != null) {
                                            oj3Var2.b();
                                            break;
                                        }
                                        break;
                                    default:
                                        oj3 oj3Var3 = fm3Var.V;
                                        if (oj3Var3 != null) {
                                            oj3Var3.b();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        i4 = ls2.k(1, i6, arrayList6);
                    }
                    ArrayList arrayList13 = yl3Var.e;
                    ArrayList arrayList14 = yl3Var.j;
                    boolean O = O();
                    ArrayList arrayList15 = this.F;
                    if (O || !arrayList7.isEmpty() || !arrayList15.isEmpty() || !arrayList6.isEmpty()) {
                        ?? L = L();
                        if (i4 >= L) {
                            if (i4 != L || !O()) {
                                if (i4 == J() + (arrayList7.isEmpty() ? 0 : arrayList7.size() + 1) + (arrayList15.isEmpty() ? 0 : arrayList15.size() + 1) && !this.s.isEmpty()) {
                                    p75Var2.setText(xd6.M0(2131745543, null));
                                    break;
                                } else {
                                    i4 -= J();
                                }
                            } else if (!this.O) {
                                final byte b5 = 2;
                                p75Var2.b(xd6.M0(2131746089, null), xd6.M0(2131752056, null), new View.OnClickListener(this) { // from class: rl3
                                    public final /* synthetic */ fm3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b5;
                                        fm3 fm3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                oj3 oj3Var = fm3Var.V;
                                                if (oj3Var != null) {
                                                    oj3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                mj3 mj3Var = ((z0a) fm3Var).L0;
                                                x0a x0aVar = mj3Var.y0;
                                                z0a z0aVar = mj3Var.e0;
                                                String str9 = z0aVar.E;
                                                ArrayList arrayList132 = z0aVar.y;
                                                int i14 = z0aVar.x;
                                                int i15 = z0aVar.w;
                                                ArrayList arrayList142 = x0aVar.R;
                                                if (!TextUtils.equals(str9, x0aVar.b0)) {
                                                    x0aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    x0aVar.Z = i15;
                                                    x0aVar.Y = i15 > arrayList132.size();
                                                    x0aVar.c0 = i14;
                                                    x0aVar.b0 = str9;
                                                    x0aVar.O(true);
                                                }
                                                mj3Var.t0 = true;
                                                mj3Var.w0.g1(0, 0);
                                                mj3Var.T();
                                                kmc kmcVar = mj3Var.N;
                                                if (kmcVar != null && kmcVar.getCurrentTabId() != 1) {
                                                    mj3Var.N.e(1, 1);
                                                }
                                                x0aVar.Z(mj3Var.N0);
                                                break;
                                            case 2:
                                                oj3 oj3Var2 = fm3Var.V;
                                                if (oj3Var2 != null) {
                                                    oj3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                oj3 oj3Var3 = fm3Var.V;
                                                if (oj3Var3 != null) {
                                                    oj3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                final byte b6 = 3;
                                p75Var2.b(xd6.M0(2131746089, null), xd6.M0(2131752058, null), new View.OnClickListener(this) { // from class: rl3
                                    public final /* synthetic */ fm3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b6;
                                        fm3 fm3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                oj3 oj3Var = fm3Var.V;
                                                if (oj3Var != null) {
                                                    oj3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                mj3 mj3Var = ((z0a) fm3Var).L0;
                                                x0a x0aVar = mj3Var.y0;
                                                z0a z0aVar = mj3Var.e0;
                                                String str9 = z0aVar.E;
                                                ArrayList arrayList132 = z0aVar.y;
                                                int i14 = z0aVar.x;
                                                int i15 = z0aVar.w;
                                                ArrayList arrayList142 = x0aVar.R;
                                                if (!TextUtils.equals(str9, x0aVar.b0)) {
                                                    x0aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    x0aVar.Z = i15;
                                                    x0aVar.Y = i15 > arrayList132.size();
                                                    x0aVar.c0 = i14;
                                                    x0aVar.b0 = str9;
                                                    x0aVar.O(true);
                                                }
                                                mj3Var.t0 = true;
                                                mj3Var.w0.g1(0, 0);
                                                mj3Var.T();
                                                kmc kmcVar = mj3Var.N;
                                                if (kmcVar != null && kmcVar.getCurrentTabId() != 1) {
                                                    mj3Var.N.e(1, 1);
                                                }
                                                x0aVar.Z(mj3Var.N0);
                                                break;
                                            case 2:
                                                oj3 oj3Var2 = fm3Var.V;
                                                if (oj3Var2 != null) {
                                                    oj3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                oj3 oj3Var3 = fm3Var.V;
                                                if (oj3Var3 != null) {
                                                    oj3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            p75Var2.setText(xd6.M0(2131752194, null));
                            break;
                        }
                    }
                    int size8 = this.s.size();
                    int size9 = yl3Var.d.size();
                    int size10 = arrayList14.size();
                    if (size10 > 3 && this.I0) {
                        size10 = 3;
                    }
                    int size11 = arrayList13.size();
                    if (size11 > 3 && this.H0) {
                        size11 = 3;
                    }
                    int size12 = (arrayList13.isEmpty() && arrayList5.isEmpty()) ? 0 : arrayList5.size() + size11 + 1;
                    int size13 = arrayList3.isEmpty() ? 0 : arrayList3.size() + 1;
                    ArrayList arrayList16 = this.J;
                    if (!arrayList16.isEmpty()) {
                        arrayList16.size();
                    }
                    int i14 = size13;
                    if (this.c != cm3.d || this.d) {
                        arrayList16.isEmpty();
                    }
                    if (arrayList7.isEmpty()) {
                        i5 = 1;
                        str3 = null;
                        str4 = null;
                    } else {
                        if (i4 == 0) {
                            str3 = null;
                            str6 = xd6.M0(2131743643, null);
                        } else {
                            str3 = null;
                            str6 = null;
                        }
                        i5 = 1;
                        i4 = ls2.k(1, i4, arrayList7);
                        str4 = str6;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (i4 == 0) {
                            str4 = xd6.M0(2131748853, str3);
                        }
                        i4 = ls2.k(i5, i4, arrayList15);
                    }
                    if (str4 == null) {
                        int i15 = i4 - (size8 + size9);
                        if (i15 < 0 || i15 >= size10) {
                            int i16 = i15 - size10;
                            if (i16 < 0 || i16 >= size12) {
                                p75Var = p75Var2;
                                r72 = null;
                                if (this.V == null || i14 <= 0 || i16 - size12 > 1) {
                                    this.G0 = i16;
                                    SpannableStringBuilder H4 = H(this.c);
                                    b2 = 1;
                                    Runnable runnable3 = new Runnable(this) { // from class: sl3
                                        public final /* synthetic */ fm3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (b2) {
                                                case 0:
                                                    fm3 fm3Var = this.b;
                                                    boolean z13 = fm3Var.I0;
                                                    fm3Var.I0 = !z13;
                                                    p75Var.setRightText(xd6.M0(!z13 ? 2131745059 : 2131745060, null));
                                                    fm3Var.f();
                                                    break;
                                                default:
                                                    fm3 fm3Var2 = this.b;
                                                    gk3 gk3Var = fm3Var2.s0;
                                                    p75 p75Var3 = p75Var;
                                                    jw5 K = jw5.K(gk3Var, p75Var3);
                                                    for (cm3 cm3Var : cm3.values()) {
                                                        boolean z14 = cm3Var.a == fm3Var2.c.a;
                                                        K.h(new lg((Object) fm3Var2, z14, (Object) p75Var3, (Object) cm3Var, (byte) 15), xd6.M0(cm3Var.b, null), z14);
                                                    }
                                                    K.Y(5);
                                                    K.j0 = true;
                                                    K.t = false;
                                                    K.s = (short) 0;
                                                    K.c0();
                                                    break;
                                            }
                                        }
                                    };
                                    str4 = xd6.M0(2131745476, null);
                                    spannableStringBuilder = H4;
                                    runnable = runnable3;
                                } else {
                                    TLRPC.Chat M05 = ef7.s1(i8).M0(Long.valueOf(-this.V.a()));
                                    if (M05 == null) {
                                        str5 = "null";
                                        c = 0;
                                    } else if (M05.monoforum) {
                                        c = 0;
                                        str5 = up4.j(i8, M05, false);
                                    } else {
                                        c = 0;
                                        str5 = M05.title;
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str5;
                                    str4 = xd6.a0(null, null, 2131745464, objArr);
                                }
                            } else {
                                r72 = null;
                                str4 = xd6.M0(2131749298, null);
                                if (yl3Var.e.size() > 3) {
                                    p75Var = p75Var2;
                                    z10 = this.H0;
                                    spannableStringBuilder = null;
                                    obj2 = new nr6((Object) this, (Object) arrayList13, i, (Object) p75Var, (byte) 20);
                                    b2 = 1;
                                    r0 = obj2;
                                } else {
                                    p75Var = p75Var2;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder4 = r72;
                            spannableStringBuilder = spannableStringBuilder4;
                            z10 = false;
                            obj2 = spannableStringBuilder4;
                            b2 = 1;
                            r0 = obj2;
                        } else {
                            str4 = xd6.M0(2131747002, null);
                            if (arrayList14.size() > 3) {
                                z10 = this.I0;
                                final byte b7 = 0;
                                Runnable runnable4 = new Runnable(this) { // from class: sl3
                                    public final /* synthetic */ fm3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (b7) {
                                            case 0:
                                                fm3 fm3Var = this.b;
                                                boolean z13 = fm3Var.I0;
                                                fm3Var.I0 = !z13;
                                                p75Var2.setRightText(xd6.M0(!z13 ? 2131745059 : 2131745060, null));
                                                fm3Var.f();
                                                break;
                                            default:
                                                fm3 fm3Var2 = this.b;
                                                gk3 gk3Var = fm3Var2.s0;
                                                p75 p75Var3 = p75Var2;
                                                jw5 K = jw5.K(gk3Var, p75Var3);
                                                for (cm3 cm3Var : cm3.values()) {
                                                    boolean z14 = cm3Var.a == fm3Var2.c.a;
                                                    K.h(new lg((Object) fm3Var2, z14, (Object) p75Var3, (Object) cm3Var, (byte) 15), xd6.M0(cm3Var.b, null), z14);
                                                }
                                                K.Y(5);
                                                K.j0 = true;
                                                K.t = false;
                                                K.s = (short) 0;
                                                K.c0();
                                                break;
                                        }
                                    }
                                };
                                p75Var = p75Var2;
                                runnable2 = runnable4;
                                spannableStringBuilder = null;
                            } else {
                                p75Var = p75Var2;
                                runnable2 = null;
                                spannableStringBuilder = null;
                                z10 = false;
                            }
                            b2 = 1;
                            r72 = null;
                            r0 = runnable2;
                        }
                        if (r0 == 0) {
                            if (spannableStringBuilder == null) {
                                p75Var.b(str4, xd6.M0(z10 ? 2131745059 : 2131745060, r72), new ql3(r0, (byte) 0));
                                p75Var.setRightTextMargin(16);
                                break;
                            } else {
                                p75Var.b(str4, spannableStringBuilder, new ql3(r0, b2));
                                p75Var.setRightTextMargin(6);
                                break;
                            }
                        } else {
                            p75Var.setText(str4);
                            break;
                        }
                    } else {
                        p75Var = p75Var2;
                        b2 = 1;
                        r72 = null;
                        runnable = null;
                        spannableStringBuilder = null;
                    }
                    z10 = false;
                    r0 = runnable;
                    if (r0 == 0) {
                    }
                }
                break;
            case 2:
            case 9:
                ag3 ag3Var = (ag3) view;
                vsb.h(xrb.d6, null, ag3Var);
                ag3Var.t2 = i6 != b() - 1;
                a77 a77Var = (a77) I(i6);
                ag3Var.P = arrayList3.contains(a77Var);
                if (a77Var != null) {
                    ag3Var.f0(a77.B0(a77Var.k), a77Var, a77Var.k.date, false, false);
                    break;
                } else {
                    ag3Var.f0(0L, null, 0, false, false);
                    break;
                }
            case 3:
                ((x1c) view).setTopic((TLRPC.TL_forumTopic) I(i6));
                break;
            case 5:
                zg5 zg5Var = (zg5) view;
                vsb.h(xrb.d6, null, zg5Var);
                zg5Var.setText((CharSequence) arrayList4.get(i6 - 1));
                zg5Var.setNeedDivider(i6 != arrayList4.size());
                break;
            case 6:
                ((am3) ((ra9) view).getAdapter()).f();
                break;
            case 7:
                String str9 = (String) I(i6);
                pob pobVar = (pob) view;
                pobVar.g(-1, xrb.o6);
                pobVar.k(xd6.a0("AddContactByPhone", null, 2131754445, ka8.f().e("+" + str9)), false);
                break;
            case 8:
                qy8 qy8Var2 = (qy8) view;
                tv2 tv2Var = (tv2) I(i6);
                qy8Var2.z(tv2Var, null, wv2.m(0, tv2Var.i, tv2Var.j), irb.l(new StringBuilder("+"), (String) tv2Var.g.get(0), ka8.f()), false, false);
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 3;
        int i2 = this.i0;
        boolean z = true;
        trb trbVar = null;
        Activity activity = this.e;
        switch (i) {
            case 0:
                qy8 qy8Var = new qy8(activity, null);
                qy8Var.n0 = i2 == 3;
                view = qy8Var;
                break;
            case 1:
                view = new p75(activity, null);
                break;
            case 2:
            case 9:
                view = new zl3(false ? 1 : 0, activity, z);
                break;
            case 3:
                view = new x1c(activity);
                break;
            case 4:
                ul4 ul4Var = new ul4(activity, null);
                ul4Var.setViewType(1);
                ul4Var.setIsSingleCell(true);
                view = ul4Var;
                break;
            case 5:
                zg5 zg5Var = new zg5(activity);
                zg5Var.setGravity(16);
                zg5Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                zg5Var.setTextSize(1, 17.0f);
                vsb.X(zg5Var, xrb.G6, null);
                view = zg5Var;
                break;
            case 6:
                nsb nsbVar = new nsb(activity, trbVar, (byte) 6);
                vsb.l(nsbVar, 20, xrb.i6, null);
                nsbVar.setTag(9);
                nsbVar.setItemAnimator(null);
                nsbVar.setLayoutAnimation(null);
                zr zrVar = new zr((byte) 5);
                zrVar.i1(0);
                nsbVar.setLayoutManager(zrVar);
                nsbVar.setAdapter(new am3(this.t0, null, this.e, false, i2 == 3));
                nsbVar.setOnItemClickListener(new u(this, (byte) 21));
                nsbVar.setOnItemLongClickListener(new xl3(this));
                this.l0 = nsbVar;
                view = nsbVar;
                break;
            case 7:
            default:
                view = new pob(16, activity, false);
                break;
            case 8:
                view = new qy8(activity, null);
                break;
            case 10:
                lh3 lh3Var = new lh3(this, (byte) 12);
                lsb lsbVar = new lsb(activity, (byte) 4);
                lsbVar.setOrientation(1);
                de0 de0Var = new de0(activity);
                de0Var.setImageDrawable(new p59(R.raw.utyan_empty, hl.M(120.0f), hl.M(120.0f)));
                lsbVar.addView(de0Var, rwe.t(lq7.E1, lq7.E1, 1, 0, 27, 0, 0));
                TextView textView = new TextView(activity);
                textView.setTextSize(1, 17.0f);
                int i3 = xrb.G6;
                vsb.X(textView, i3, null);
                textView.setTypeface(hl.o());
                textView.setText(xd6.M0(2131745469, null));
                textView.setGravity(17);
                lsbVar.addView(textView, rwe.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView2 = new TextView(activity);
                lsbVar.b = textView2;
                textView2.setTextSize(1, 14.0f);
                vsb.X(textView2, i3, null);
                textView2.setText(xd6.a0(null, null, 2131745470, ""));
                textView2.setGravity(17);
                lsbVar.addView(textView2, rwe.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView3 = new TextView(activity);
                textView3.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(4.0f));
                ls2.q(14.0f, 1, 2131745471, textView3, null);
                int i4 = xrb.Fi;
                vsb.X(textView3, i4, null);
                int p1 = xrb.p1(0.15f, xrb.w0(null, i4, false));
                hf0 i0 = xrb.i0(6, 6, 6, 6, 0, p1, p1);
                rsb K = vsb.K(0.15f, i4);
                textView3.setBackground(i0);
                vsb.j(textView3, i0, null, K, null);
                textView3.setOnClickListener(new yh3(lh3Var, b));
                lsbVar.addView(textView3, rwe.t(-2, -2, 1, 0, 0, 0, 38));
                this.F0 = lsbVar;
                textView2.setText(xd6.a0(null, null, 2131745470, this.a0));
                view = lsbVar;
                break;
        }
        if (i == 5) {
            view.setLayoutParams(new gb9(-1, hl.M(86.0f)));
        } else {
            view.setLayoutParams(new gb9(-1, -2));
        }
        return new ba9(view);
    }
}
