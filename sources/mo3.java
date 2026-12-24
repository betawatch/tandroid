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
import org.telegram.tlgen.TLMethod_contacts_getSponsoredPeers;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class mo3 extends ai9 {
    public boolean A0;
    public lk4 B0;
    public int C0;
    public boolean D0;
    public String E;
    public int E0;
    public d1c F0;
    public int G0;
    public boolean H0;
    public boolean I0;
    public String N;
    public boolean O;
    public int Q;
    public String S;
    public int T;
    public int U;
    public wl3 V;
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
    public wn3 f;
    public int f0;
    public int g0;
    public wn3 h;
    public int h0;
    public final int i0;
    public final qe3 j0;
    public final fo3 k0;
    public f1c l0;
    public final long m0;
    public long o0;
    public View p0;
    public uj3 q0;
    public um7 r;
    public ArrayList r0;
    public final om3 s0;
    public final int t0;
    public ArrayList u0;
    public final ArrayList v0;
    public int w;
    public final ArrayList w0;
    public int x;
    public String x0;
    public kp6 y0;
    public final ArrayList z0;
    public jo3 c = jo3.d;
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
    public mo3(Activity activity, om3 om3Var, int i, int i2, qe3 qe3Var, boolean z) {
        int i3 = znc.t0;
        this.t0 = i3;
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = null;
        this.y0 = new kp6();
        this.z0 = new ArrayList();
        this.G0 = -1;
        this.H0 = true;
        this.I0 = true;
        this.j0 = qe3Var;
        this.s0 = om3Var;
        b8a b8aVar = (b8a) this;
        fo3 fo3Var = new fo3(b8aVar);
        this.k0 = fo3Var;
        fo3Var.a = new zd3(b8aVar);
        fo3Var.p = z;
        this.e = activity;
        this.W = i;
        this.i0 = i2;
        this.m0 = znc.h(i3).e();
        if (i2 != 15) {
            en7.a0(i3).a.b(new au(i3, i2, (Object) new eo3(this), (byte) 6));
        }
        uz6.e0(i3).Q0(true);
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

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
                lo3 lo3Var = (lo3) arrayList2.remove(0);
                this.u0.remove(lo3Var);
                arrayList.remove(lo3Var);
                this.y0.l(lo3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(lo3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(lo3Var.c);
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
            en7.a0(i).a.b(new uj3((b8a) this, sb, (byte) 9));
        } else {
            en7.a0(i).a.b(new kx0(i, (byte) 4));
        }
    }

    public final boolean F(Object obj) {
        if (this.i0 != 14) {
            return true;
        }
        boolean z = obj instanceof TLRPC.User;
        om3 om3Var = this.s0;
        if (z) {
            return ((TLRPC.User) obj).bot ? om3Var.C2 : om3Var.B2;
        }
        if (!(obj instanceof TLRPC.Chat)) {
            return false;
        }
        TLRPC.Chat chat = (TLRPC.Chat) obj;
        return bf2.T(chat) ? om3Var.A2 : bf2.n0(chat) ? om3Var.x2 || om3Var.y2 : om3Var.x2 || om3Var.z2;
    }

    public final void G(String str) {
        wl3 wl3Var;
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
                wl3 wl3Var2 = this.V;
                if ((wl3Var2 == null || wl3Var2.a() != ((lo3) this.u0.get(i)).c) && F(((lo3) this.u0.get(i)).a)) {
                    arrayList2.add((lo3) this.u0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.u0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            lo3 lo3Var = (lo3) this.u0.get(i2);
            if (lo3Var != null && lo3Var.a != null && (((wl3Var = this.V) == null || wl3Var.a() != lo3Var.c) && F(((lo3) this.u0.get(i2)).a))) {
                TLObject tLObject = lo3Var.a;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    str2 = chat.monoforum ? ps4.i(this.t0, chat, false) : chat.title;
                    str3 = ((TLRPC.Chat) lo3Var.a).username;
                } else if (tLObject instanceof TLRPC.User) {
                    str2 = moc.r((TLRPC.User) tLObject);
                    str3 = ((TLRPC.User) lo3Var.a).username;
                } else if (tLObject instanceof TLRPC.ChatInvite) {
                    str2 = ((TLRPC.ChatInvite) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(lo3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(jo3 jo3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(jo3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new gp2(R.drawable.arrows_select, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
            i = xu2.i(1, i, arrayList);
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
                TLObject tLObject = ((lo3) arrayList3.get(i3)).a;
                boolean z = tLObject instanceof TLRPC.User;
                int i5 = this.t0;
                if (!z) {
                    return (!(tLObject instanceof TLRPC.Chat) || (M0 = pk7.u1(i5).M0(Long.valueOf(((TLRPC.Chat) tLObject).id))) == null) ? tLObject : M0;
                }
                TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(((TLRPC.User) tLObject).id));
                return Z1 != null ? Z1 : tLObject;
            }
            i -= J();
        }
        ArrayList arrayList4 = this.G;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = xu2.i(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.F;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = xu2.i(1, i, arrayList5);
        }
        fo3 fo3Var = this.k0;
        ArrayList arrayList6 = fo3Var.e;
        ArrayList arrayList7 = fo3Var.d;
        ArrayList arrayList8 = fo3Var.j;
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
        if (this.O || uz6.e0(this.t0).j1.isEmpty()) {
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
                i = xu2.i(1, i, arrayList);
            }
            if (O()) {
                ?? L = L();
                ArrayList arrayList2 = this.O ? this.w0 : this.v0;
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList2.size()) {
                    i -= J();
                }
            }
            fo3 fo3Var = this.k0;
            ArrayList arrayList3 = fo3Var.e;
            ArrayList arrayList4 = fo3Var.d;
            int size = this.s.size();
            int size2 = arrayList4.size();
            int size3 = fo3Var.j.size();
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
                    if (this.c != jo3.d || this.d) {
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
            wl3 wl3Var = this.V;
            if (wl3Var == null || wl3Var.a() == 0 || this.Y) {
                V(this.h0, this.a0);
            } else {
                U(this.h0, this.a0);
            }
        }
    }

    public final void Q(long j, TLObject tLObject) {
        lo3 lo3Var = (lo3) this.y0.f(j);
        if (lo3Var == null) {
            lo3Var = new lo3();
            this.y0.k(j, lo3Var);
        } else {
            this.u0.remove(lo3Var);
        }
        this.u0.add(0, lo3Var);
        lo3Var.c = j;
        lo3Var.a = tLObject;
        lo3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str = this.N;
        G(str != null ? str.trim() : null);
        f();
        int i = this.t0;
        en7.a0(i).a.b(new in0(i, j, (byte) 2));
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
    /* JADX WARN: Removed duplicated region for block: B:105:0x0229  */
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
        wn3 wn3Var = this.h;
        if (wn3Var != null) {
            bm.r(wn3Var);
            this.h = null;
        }
        um7 um7Var = this.r;
        if (um7Var != null) {
            bm.r(um7Var);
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
            if (trim == null || trim.length() < 4 || (znc.h(this.t0).p() && pk7.u1(this.t0).K2())) {
                this.S = null;
            } else {
                TLMethod_contacts_getSponsoredPeers tLMethod_contacts_getSponsoredPeers = new TLMethod_contacts_getSponsoredPeers();
                this.S = trim;
                tLMethod_contacts_getSponsoredPeers.q = trim;
                this.T = ConnectionsManager.getInstance(this.t0).sendRequest(tLMethod_contacts_getSponsoredPeers, new tf(this, (byte) 19));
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
                fo3 fo3Var = this.k0;
                boolean z = i2 != 11;
                boolean z2 = z;
                boolean z3 = i2 == 2 || i2 == 11;
                boolean z4 = i2 == 0;
                wl3 wl3Var = this.V;
                fo3Var.h(null, true, true, z, z2, z3, 0L, z4, 0, 0, wl3Var != null ? wl3Var.a() : 0L, null);
            }
            this.O = false;
            this.e0 = 0;
            this.E0 = 0;
            this.H0 = true;
            this.I0 = true;
            wl3 wl3Var2 = this.V;
            if (wl3Var2 != null) {
                wl3Var2.d(false, true);
            }
            if (this.i0 != 15) {
                W(null);
                V(0, null);
                U(0, null);
            }
            f();
            this.z0.clear();
            this.A0 = false;
            lk4 lk4Var = this.B0;
            if (lk4Var != null) {
                ((sj3) lk4Var).h(false, null, this.z0, false);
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
            fo3 fo3Var2 = this.k0;
            if (fo3Var2.s) {
                this.J.clear();
                this.K.clear();
                ArrayList arrayList = this.k0.q;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    this.K.add(((k6a) arrayList.get(i3)).a);
                }
                this.H0 = true;
                this.I0 = true;
                this.E0 = 0;
                f();
                wl3 wl3Var3 = this.V;
                if (wl3Var3 != null) {
                    wl3Var3.d(false, false);
                }
            } else {
                en7.a0(fo3Var2.m).a.b(new j6a(fo3Var2, b));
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
        wl3 wl3Var4 = this.V;
        if (wl3Var4 != null) {
            wl3Var4.d(true, false);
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
                wr3 wr3Var = Utilities.g;
                wn3 wn3Var2 = new wn3(this, trim, i4, str, (byte) 0);
                this.f = wn3Var2;
                wr3Var.c(wn3Var2, 300L);
                if (str2 == null) {
                    this.E0++;
                    um7 um7Var2 = new um7((Object) this, i4, (Object) str2, (byte) 20);
                    this.r = um7Var2;
                    bm.h3(um7Var2, 300L);
                    return;
                }
                return;
            }
        }
        str2 = null;
        wr3 wr3Var2 = Utilities.g;
        wn3 wn3Var22 = new wn3(this, trim, i4, str, (byte) 0);
        this.f = wn3Var22;
        wr3Var2.c(wn3Var22, 300L);
        if (str2 == null) {
        }
    }

    public final void U(int i, String str) {
        wl3 wl3Var = this.V;
        if (wl3Var == null || wl3Var.a() == 0 || this.W == 0) {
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
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            tLMethod_messages_search.limit = 20;
            tLMethod_messages_search.q = str;
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_search.peer = pk7.u1(i3).l1(a);
            if (str.equals(this.a0) && !arrayList.isEmpty()) {
                tLMethod_messages_search.add_offset = arrayList.size();
            }
            this.a0 = str;
            int i4 = 1 + this.U;
            this.U = i4;
            this.R = ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_search, new ao3(this, str, i4, i, tLMethod_messages_search, (byte) 0), 2);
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
                wl3 wl3Var = this.V;
                if (wl3Var != null) {
                    wl3Var.d(i4 > 0, true);
                    this.V.c();
                    return;
                }
                return;
            }
            TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
            byte b = this.c.a;
            tLMethod_messages_searchGlobal.broadcasts_only = (b & 2) != 0;
            tLMethod_messages_searchGlobal.groups_only = (b & 4) != 0;
            tLMethod_messages_searchGlobal.users_only = (b & 8) != 0;
            tLMethod_messages_searchGlobal.limit = 20;
            tLMethod_messages_searchGlobal.q = str;
            tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_searchGlobal.flags |= 1;
            tLMethod_messages_searchGlobal.folder_id = this.D0 ? 1 : 0;
            if (!str.equals(this.a0)) {
                this.d = false;
            }
            if (str.equals(this.a0) && this.b0 == this.c.a && !arrayList.isEmpty() && this.h0 == this.e0) {
                fc7 fc7Var = (fc7) o40.h(1, arrayList);
                tLMethod_messages_searchGlobal.offset_id = fc7Var.i1();
                tLMethod_messages_searchGlobal.offset_rate = this.d0;
                tLMethod_messages_searchGlobal.offset_peer = pk7.u1(i3).l1(fc7.F1(fc7Var.k.peer_id));
            } else {
                tLMethod_messages_searchGlobal.offset_rate = 0;
                tLMethod_messages_searchGlobal.offset_id = 0;
                tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
            }
            this.a0 = str;
            this.b0 = this.c.a;
            int i5 = this.Q + 1;
            this.Q = i5;
            this.P = ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_searchGlobal, new ao3(this, str, i5, i, tLMethod_messages_searchGlobal, (byte) 1), 2);
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.G;
        arrayList.clear();
        wl3 wl3Var = this.V;
        if (wl3Var == null || wl3Var.a() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList m = pk7.u1(this.t0).j4.m(-this.V.a());
            String trim = str.trim();
            for (int i = 0; i < m.size(); i++) {
                if (m.get(i) != null && ((TLRPC.TL_forumTopic) m.get(i)).title.toLowerCase().contains(trim)) {
                    arrayList.add((TLRPC.TL_forumTopic) m.get(i));
                    ((TLRPC.TL_forumTopic) m.get(i)).searchQuery = trim;
                }
            }
        }
        f();
    }

    @Override // gi9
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
        fo3 fo3Var = this.k0;
        int size3 = fo3Var.d.size();
        int i = size + size2 + size3;
        int size4 = fo3Var.e.size();
        if (size4 > 3 && this.H0) {
            size4 = 3;
        }
        int size5 = this.L.size() + size4;
        int size6 = fo3Var.j.size();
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
        if ((this.c != jo3.d || this.d) && arrayList6.isEmpty()) {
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

    @Override // gi9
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
    @Override // gi9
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
                    i = xu2.i(1, i, arrayList2);
                }
            }
            ArrayList arrayList3 = this.F;
            if (!arrayList3.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList3.size()) {
                        return 8;
                    }
                    i = xu2.i(1, i, arrayList3);
                }
            }
            fo3 fo3Var = this.k0;
            ArrayList arrayList4 = fo3Var.e;
            int size = this.s.size();
            int size2 = fo3Var.d.size();
            if (size + size2 > 0 && (J() > 0 || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            int size3 = fo3Var.j.size();
            if (size3 > 3 && this.I0) {
                size3 = 3;
            }
            int size4 = arrayList4.size();
            int i4 = (size4 <= 3 || !this.H0) ? size4 : 3;
            ArrayList arrayList5 = this.L;
            int size5 = (arrayList5.isEmpty() && arrayList4.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            ArrayList arrayList6 = this.J;
            int size6 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
            jo3 jo3Var = this.c;
            jo3 jo3Var2 = jo3.d;
            if ((jo3Var != jo3Var2 || this.d) && arrayList6.isEmpty()) {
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
                                    return (this.c == jo3Var2 || !arrayList6.isEmpty()) ? 2 : 10;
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
    /* JADX WARN: Removed duplicated region for block: B:325:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0746  */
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        boolean z7;
        boolean z8;
        CharSequence charSequence6;
        int i3;
        String str2;
        int C1;
        boolean z9;
        TLRPC.Chat chat2;
        String p;
        ArrayList<TLRPC.TL_username> arrayList2;
        int i4;
        int i5;
        String str3;
        String str4;
        final ec5 ec5Var;
        final byte b;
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
        int i7 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList3 = this.I;
        ArrayList arrayList4 = this.K;
        ArrayList arrayList5 = this.L;
        ArrayList arrayList6 = this.y;
        int i8 = this.t0;
        ArrayList arrayList7 = this.G;
        fo3 fo3Var = this.k0;
        final byte b2 = 1;
        switch (i7) {
            case 0:
                d69 d69Var = (d69) view;
                r1c.h(p0c.X5, null, d69Var);
                long dialogId = d69Var.getDialogId();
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
                            TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
                            tLMethod_messages_viewSponsoredMessage.random_id = tL_sponsoredPeer2.random_id;
                            ConnectionsManager.getInstance(i8).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
                        }
                    }
                    j = dialogId;
                    long n = qi3.n(tL_sponsoredPeer2.peer);
                    if (n >= 0) {
                        user = pk7.u1(i8).Z1(Long.valueOf(n));
                        if (user != null) {
                            ArrayList<TLRPC.TL_username> arrayList8 = user.usernames;
                            p = qi3.p(this.c0, user);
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
                        TLRPC.Chat M0 = pk7.u1(i8).M0(Long.valueOf(-n));
                        if (M0 != null) {
                            ArrayList<TLRPC.TL_username> arrayList9 = M0.usernames;
                            p = qi3.p(this.c0, M0);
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
                        i6 = xu2.i(1, i6, arrayList6);
                    }
                    if (O()) {
                        if (i6 < J()) {
                            d69Var.M = i6 != J() + (-1);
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
                        i6 = xu2.i(1, i6, arrayList7);
                    }
                    ArrayList arrayList10 = fo3Var.e;
                    int i9 = i6;
                    ArrayList arrayList11 = fo3Var.j;
                    int size3 = this.s.size();
                    int size4 = fo3Var.d.size();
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
                        d69Var.M = (i2 == (b() - J()) + (-1) || i2 == ((size3 + i11) + size4) + (-1) || i2 == (((size3 + size5) + size) + size4) + (-1)) ? false : true;
                    }
                    if (i2 >= 0 || i2 >= this.s.size() || user != null) {
                        charSequence = null;
                    } else {
                        charSequence = (CharSequence) this.H.get(i2);
                        String p2 = moc.p(user);
                        if (charSequence == null || user == null || p2 == null || !charSequence.toString().startsWith("@".concat(p2))) {
                            charSequence2 = charSequence;
                            charSequence = null;
                            if (charSequence == null) {
                                String str8 = z4 ? this.x0 : fo3Var.c;
                                if (!TextUtils.isEmpty(str8)) {
                                    String m = user != null ? yx2.m(0, user.first_name, user.last_name) : r7 != 0 ? r7.monoforum ? ps4.i(i8, r7, false) : r7.title : null;
                                    if (m == null || (C1 = bm.C1(m, str8)) == -1) {
                                        charSequence3 = charSequence;
                                        charSequence2 = charSequence2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                                        charSequence3 = charSequence;
                                        spannableStringBuilder2.setSpan(new fs4(p0c.k6, null), C1, str8.length() + C1, 33);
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
                                            int C12 = bm.C1(str, str8);
                                            if (C12 != -1) {
                                                int length = str8.length();
                                                if (C12 == 0) {
                                                    length++;
                                                } else {
                                                    C12++;
                                                }
                                                spannableStringBuilder3.setSpan(new fs4(p0c.k6, null), C12, length + C12, 33);
                                            }
                                            charSequence3 = spannableStringBuilder3;
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                            charSequence3 = str;
                                        }
                                    }
                                    d69Var.v(false, false);
                                    if (user == null && user.id == this.m0 && this.i0 != 16) {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = null;
                                        z6 = true;
                                        charSequence5 = wi6.M0(2131745491, null);
                                    } else {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = charSequence3;
                                        z6 = false;
                                        charSequence5 = charSequence2;
                                    }
                                    CharSequence charSequence7 = charSequence5;
                                    if (r7 != 0 || r7.participants_count == 0) {
                                        if (user != null && user.bot && (i3 = user.bot_active_users) != 0) {
                                            String H = wi6.H(' ', "BotUsersShort", i3);
                                            if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                                ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H);
                                            } else if (TextUtils.isEmpty(charSequence4)) {
                                                z7 = true;
                                                z8 = false;
                                                charSequence6 = H;
                                            } else {
                                                z8 = false;
                                                z7 = true;
                                                charSequence4 = TextUtils.concat(charSequence4, ", ", H);
                                                charSequence6 = charSequence4;
                                            }
                                        }
                                        z7 = true;
                                        z8 = false;
                                        charSequence6 = charSequence4;
                                    } else {
                                        String H2 = (!bf2.T(r7) || r7.megagroup) ? wi6.H(' ', "Members", r7.participants_count) : wi6.H(' ', "Subscribers", r7.participants_count);
                                        if (charSequence4 instanceof SpannableStringBuilder) {
                                            ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H2);
                                        } else {
                                            charSequence4 = !TextUtils.isEmpty(charSequence4) ? TextUtils.concat(charSequence4, ", ", H2) : H2;
                                        }
                                        charSequence6 = charSequence4;
                                        z7 = true;
                                        z8 = false;
                                    }
                                    zh3 zh3Var = new zh3(this, (byte) 3);
                                    d69Var.C0 = z4;
                                    d69Var.D0 = zh3Var;
                                    d69Var.setOnSponsoredOptionsClick(new ka2(this, (byte) 21));
                                    d69Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                                    d69Var.x(user != null ? user : r7, encryptedChat, charSequence7, charSequence6, true, z6);
                                    d69Var.v(this.V.a.K2.contains(Long.valueOf(d69Var.getDialogId())), j == d69Var.getDialogId() ? z7 : z8);
                                    break;
                                }
                            }
                            charSequence3 = charSequence;
                            obj = I;
                            d69Var.v(false, false);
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
                                String H3 = wi6.H(' ', "BotUsersShort", i3);
                                if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                }
                            }
                            z7 = true;
                            z8 = false;
                            charSequence6 = charSequence4;
                            zh3 zh3Var2 = new zh3(this, (byte) 3);
                            d69Var.C0 = z4;
                            d69Var.D0 = zh3Var2;
                            d69Var.setOnSponsoredOptionsClick(new ka2(this, (byte) 21));
                            d69Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                            d69Var.x(user != null ? user : r7, encryptedChat, charSequence72, charSequence6, true, z6);
                            d69Var.v(this.V.a.K2.contains(Long.valueOf(d69Var.getDialogId())), j == d69Var.getDialogId() ? z7 : z8);
                        }
                    }
                    charSequence2 = null;
                    if (charSequence == null) {
                    }
                    charSequence3 = charSequence;
                    obj = I;
                    d69Var.v(false, false);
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
                    z7 = true;
                    z8 = false;
                    charSequence6 = charSequence4;
                    zh3 zh3Var22 = new zh3(this, (byte) 3);
                    d69Var.C0 = z4;
                    d69Var.D0 = zh3Var22;
                    d69Var.setOnSponsoredOptionsClick(new ka2(this, (byte) 21));
                    d69Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                    d69Var.x(user != null ? user : r7, encryptedChat, charSequence722, charSequence6, true, z6);
                    d69Var.v(this.V.a.K2.contains(Long.valueOf(d69Var.getDialogId())), j == d69Var.getDialogId() ? z7 : z8);
                } else {
                    j = dialogId;
                    if (I instanceof TLRPC.User) {
                        user = (TLRPC.User) I;
                        arrayList = user.usernames;
                        str = qi3.p(this.c0, user);
                        z = z11;
                        z2 = N;
                        chat = null;
                    } else {
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) I;
                            z = z11;
                            TLRPC.Chat M02 = pk7.u1(i8).M0(Long.valueOf(chat3.id));
                            if (M02 != null) {
                                chat3 = M02;
                            }
                            arrayList = chat3.usernames;
                            str = qi3.p(this.c0, chat3);
                            z2 = N;
                            encryptedChat = null;
                            r7 = chat3;
                            user = null;
                        } else {
                            z = z11;
                            if (I instanceof TLRPC.EncryptedChat) {
                                TLRPC.EncryptedChat a1 = pk7.u1(i8).a1(Integer.valueOf(((TLRPC.EncryptedChat) I).id));
                                z2 = N;
                                r7 = 0;
                                str = null;
                                encryptedChat = a1;
                                user = pk7.u1(i8).Z1(Long.valueOf(a1.user_id));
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
                        ArrayList arrayList102 = fo3Var.e;
                        int i92 = i6;
                        ArrayList arrayList112 = fo3Var.j;
                        int size32 = this.s.size();
                        int size42 = fo3Var.d.size();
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
                        d69Var.v(false, false);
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
                        z7 = true;
                        z8 = false;
                        charSequence6 = charSequence4;
                        zh3 zh3Var222 = new zh3(this, (byte) 3);
                        d69Var.C0 = z4;
                        d69Var.D0 = zh3Var222;
                        d69Var.setOnSponsoredOptionsClick(new ka2(this, (byte) 21));
                        d69Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                        d69Var.x(user != null ? user : r7, encryptedChat, charSequence7222, charSequence6, true, z6);
                        d69Var.v(this.V.a.K2.contains(Long.valueOf(d69Var.getDialogId())), j == d69Var.getDialogId() ? z7 : z8);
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
                ArrayList arrayList1022 = fo3Var.e;
                int i922 = i6;
                ArrayList arrayList1122 = fo3Var.j;
                int size322 = this.s.size();
                int size422 = fo3Var.d.size();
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
                d69Var.v(false, false);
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
                z7 = true;
                z8 = false;
                charSequence6 = charSequence4;
                zh3 zh3Var2222 = new zh3(this, (byte) 3);
                d69Var.C0 = z4;
                d69Var.D0 = zh3Var2222;
                d69Var.setOnSponsoredOptionsClick(new ka2(this, (byte) 21));
                d69Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                d69Var.x(user != null ? user : r7, encryptedChat, charSequence72222, charSequence6, true, z6);
                d69Var.v(this.V.a.K2.contains(Long.valueOf(d69Var.getDialogId())), j == d69Var.getDialogId() ? z7 : z8);
                break;
            case 1:
                final ec5 ec5Var2 = (ec5) view;
                if (!arrayList4.isEmpty()) {
                    String M03 = wi6.M0(2131749013, null);
                    String M04 = wi6.M0(2131752055, null);
                    final byte b3 = r6 ? (byte) 1 : (byte) 0;
                    ec5Var2.b(M03, M04, new View.OnClickListener(this) { // from class: yn3
                        public final /* synthetic */ mo3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b3;
                            mo3 mo3Var = this.b;
                            switch (b4) {
                                case 0:
                                    wl3 wl3Var = mo3Var.V;
                                    if (wl3Var != null) {
                                        wl3Var.b();
                                        break;
                                    }
                                    break;
                                case 1:
                                    ul3 ul3Var = ((b8a) mo3Var).L0;
                                    z7a z7aVar = ul3Var.y0;
                                    b8a b8aVar = ul3Var.e0;
                                    String str9 = b8aVar.E;
                                    ArrayList arrayList13 = b8aVar.y;
                                    int i14 = b8aVar.x;
                                    int i15 = b8aVar.w;
                                    ArrayList arrayList14 = z7aVar.R;
                                    if (!TextUtils.equals(str9, z7aVar.b0)) {
                                        z7aVar.W();
                                        arrayList14.clear();
                                        arrayList14.addAll(arrayList13);
                                        z7aVar.Z = i15;
                                        z7aVar.Y = i15 > arrayList13.size();
                                        z7aVar.c0 = i14;
                                        z7aVar.b0 = str9;
                                        z7aVar.O(true);
                                    }
                                    ul3Var.t0 = true;
                                    ul3Var.w0.g1(0, 0);
                                    ul3Var.S();
                                    ewc ewcVar = ul3Var.N;
                                    if (ewcVar != null && ewcVar.getCurrentTabId() != 1) {
                                        ul3Var.N.f(1, 1);
                                    }
                                    z7aVar.Z(ul3Var.N0);
                                    break;
                                case 2:
                                    wl3 wl3Var2 = mo3Var.V;
                                    if (wl3Var2 != null) {
                                        wl3Var2.b();
                                        break;
                                    }
                                    break;
                                default:
                                    wl3 wl3Var3 = mo3Var.V;
                                    if (wl3Var3 != null) {
                                        wl3Var3.b();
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
                        ec5Var2.b(wi6.M0(2131746176, null), bm.I2(wi6.M0(2131746178, null), false, bm.M(-2.0f), bm.M(1.0f)), new View.OnClickListener(this) { // from class: yn3
                            public final /* synthetic */ mo3 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b4 = b2;
                                mo3 mo3Var = this.b;
                                switch (b4) {
                                    case 0:
                                        wl3 wl3Var = mo3Var.V;
                                        if (wl3Var != null) {
                                            wl3Var.b();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        ul3 ul3Var = ((b8a) mo3Var).L0;
                                        z7a z7aVar = ul3Var.y0;
                                        b8a b8aVar = ul3Var.e0;
                                        String str9 = b8aVar.E;
                                        ArrayList arrayList13 = b8aVar.y;
                                        int i14 = b8aVar.x;
                                        int i15 = b8aVar.w;
                                        ArrayList arrayList14 = z7aVar.R;
                                        if (!TextUtils.equals(str9, z7aVar.b0)) {
                                            z7aVar.W();
                                            arrayList14.clear();
                                            arrayList14.addAll(arrayList13);
                                            z7aVar.Z = i15;
                                            z7aVar.Y = i15 > arrayList13.size();
                                            z7aVar.c0 = i14;
                                            z7aVar.b0 = str9;
                                            z7aVar.O(true);
                                        }
                                        ul3Var.t0 = true;
                                        ul3Var.w0.g1(0, 0);
                                        ul3Var.S();
                                        ewc ewcVar = ul3Var.N;
                                        if (ewcVar != null && ewcVar.getCurrentTabId() != 1) {
                                            ul3Var.N.f(1, 1);
                                        }
                                        z7aVar.Z(ul3Var.N0);
                                        break;
                                    case 2:
                                        wl3 wl3Var2 = mo3Var.V;
                                        if (wl3Var2 != null) {
                                            wl3Var2.b();
                                            break;
                                        }
                                        break;
                                    default:
                                        wl3 wl3Var3 = mo3Var.V;
                                        if (wl3Var3 != null) {
                                            wl3Var3.b();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        i4 = xu2.i(1, i6, arrayList6);
                    }
                    ArrayList arrayList13 = fo3Var.e;
                    ArrayList arrayList14 = fo3Var.j;
                    boolean O = O();
                    ArrayList arrayList15 = this.F;
                    if (O || !arrayList7.isEmpty() || !arrayList15.isEmpty() || !arrayList6.isEmpty()) {
                        ?? L = L();
                        if (i4 >= L) {
                            if (i4 != L || !O()) {
                                if (i4 == J() + (arrayList7.isEmpty() ? 0 : arrayList7.size() + 1) + (arrayList15.isEmpty() ? 0 : arrayList15.size() + 1) && !this.s.isEmpty()) {
                                    ec5Var2.setText(wi6.M0(2131745413, null));
                                    break;
                                } else {
                                    i4 -= J();
                                }
                            } else if (!this.O) {
                                final byte b4 = 2;
                                ec5Var2.b(wi6.M0(2131745962, null), wi6.M0(2131752055, null), new View.OnClickListener(this) { // from class: yn3
                                    public final /* synthetic */ mo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b42 = b4;
                                        mo3 mo3Var = this.b;
                                        switch (b42) {
                                            case 0:
                                                wl3 wl3Var = mo3Var.V;
                                                if (wl3Var != null) {
                                                    wl3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                ul3 ul3Var = ((b8a) mo3Var).L0;
                                                z7a z7aVar = ul3Var.y0;
                                                b8a b8aVar = ul3Var.e0;
                                                String str9 = b8aVar.E;
                                                ArrayList arrayList132 = b8aVar.y;
                                                int i14 = b8aVar.x;
                                                int i15 = b8aVar.w;
                                                ArrayList arrayList142 = z7aVar.R;
                                                if (!TextUtils.equals(str9, z7aVar.b0)) {
                                                    z7aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    z7aVar.Z = i15;
                                                    z7aVar.Y = i15 > arrayList132.size();
                                                    z7aVar.c0 = i14;
                                                    z7aVar.b0 = str9;
                                                    z7aVar.O(true);
                                                }
                                                ul3Var.t0 = true;
                                                ul3Var.w0.g1(0, 0);
                                                ul3Var.S();
                                                ewc ewcVar = ul3Var.N;
                                                if (ewcVar != null && ewcVar.getCurrentTabId() != 1) {
                                                    ul3Var.N.f(1, 1);
                                                }
                                                z7aVar.Z(ul3Var.N0);
                                                break;
                                            case 2:
                                                wl3 wl3Var2 = mo3Var.V;
                                                if (wl3Var2 != null) {
                                                    wl3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                wl3 wl3Var3 = mo3Var.V;
                                                if (wl3Var3 != null) {
                                                    wl3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                final byte b5 = 3;
                                ec5Var2.b(wi6.M0(2131745962, null), wi6.M0(2131752057, null), new View.OnClickListener(this) { // from class: yn3
                                    public final /* synthetic */ mo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b42 = b5;
                                        mo3 mo3Var = this.b;
                                        switch (b42) {
                                            case 0:
                                                wl3 wl3Var = mo3Var.V;
                                                if (wl3Var != null) {
                                                    wl3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                ul3 ul3Var = ((b8a) mo3Var).L0;
                                                z7a z7aVar = ul3Var.y0;
                                                b8a b8aVar = ul3Var.e0;
                                                String str9 = b8aVar.E;
                                                ArrayList arrayList132 = b8aVar.y;
                                                int i14 = b8aVar.x;
                                                int i15 = b8aVar.w;
                                                ArrayList arrayList142 = z7aVar.R;
                                                if (!TextUtils.equals(str9, z7aVar.b0)) {
                                                    z7aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    z7aVar.Z = i15;
                                                    z7aVar.Y = i15 > arrayList132.size();
                                                    z7aVar.c0 = i14;
                                                    z7aVar.b0 = str9;
                                                    z7aVar.O(true);
                                                }
                                                ul3Var.t0 = true;
                                                ul3Var.w0.g1(0, 0);
                                                ul3Var.S();
                                                ewc ewcVar = ul3Var.N;
                                                if (ewcVar != null && ewcVar.getCurrentTabId() != 1) {
                                                    ul3Var.N.f(1, 1);
                                                }
                                                z7aVar.Z(ul3Var.N0);
                                                break;
                                            case 2:
                                                wl3 wl3Var2 = mo3Var.V;
                                                if (wl3Var2 != null) {
                                                    wl3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                wl3 wl3Var3 = mo3Var.V;
                                                if (wl3Var3 != null) {
                                                    wl3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            ec5Var2.setText(wi6.M0(2131752193, null));
                            break;
                        }
                    }
                    int size8 = this.s.size();
                    int size9 = fo3Var.d.size();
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
                    if (this.c != jo3.d || this.d) {
                        arrayList16.isEmpty();
                    }
                    if (arrayList7.isEmpty()) {
                        i5 = 1;
                        str3 = null;
                        str4 = null;
                    } else {
                        if (i4 == 0) {
                            str3 = null;
                            str6 = wi6.M0(2131743473, null);
                        } else {
                            str3 = null;
                            str6 = null;
                        }
                        i5 = 1;
                        i4 = xu2.i(1, i4, arrayList7);
                        str4 = str6;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (i4 == 0) {
                            str4 = wi6.M0(2131748779, str3);
                        }
                        i4 = xu2.i(i5, i4, arrayList15);
                    }
                    if (str4 == null) {
                        int i15 = i4 - (size8 + size9);
                        if (i15 < 0 || i15 >= size10) {
                            int i16 = i15 - size10;
                            if (i16 < 0 || i16 >= size12) {
                                ec5Var = ec5Var2;
                                r72 = null;
                                if (this.V == null || i14 <= 0 || i16 - size12 > 1) {
                                    this.G0 = i16;
                                    SpannableStringBuilder H4 = H(this.c);
                                    b = 1;
                                    Runnable runnable3 = new Runnable(this) { // from class: zn3
                                        public final /* synthetic */ mo3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (b) {
                                                case 0:
                                                    mo3 mo3Var = this.b;
                                                    boolean z12 = mo3Var.I0;
                                                    mo3Var.I0 = !z12;
                                                    ec5Var.setRightText(wi6.M0(!z12 ? 2131744923 : 2131744924, null));
                                                    mo3Var.f();
                                                    break;
                                                default:
                                                    mo3 mo3Var2 = this.b;
                                                    om3 om3Var = mo3Var2.s0;
                                                    ec5 ec5Var3 = ec5Var;
                                                    g16 K = g16.K(om3Var, ec5Var3);
                                                    for (jo3 jo3Var : jo3.values()) {
                                                        boolean z13 = jo3Var.a == mo3Var2.c.a;
                                                        K.h(new fh((Object) mo3Var2, z13, (Object) ec5Var3, (Object) jo3Var, (byte) 15), wi6.M0(jo3Var.b, null), z13);
                                                    }
                                                    K.Y(5);
                                                    K.q0 = true;
                                                    K.t = false;
                                                    K.s = (short) 0;
                                                    K.c0();
                                                    break;
                                            }
                                        }
                                    };
                                    str4 = wi6.M0(2131745346, null);
                                    spannableStringBuilder = H4;
                                    runnable = runnable3;
                                } else {
                                    TLRPC.Chat M05 = pk7.u1(i8).M0(Long.valueOf(-this.V.a()));
                                    if (M05 == null) {
                                        str5 = "null";
                                        c = 0;
                                    } else if (M05.monoforum) {
                                        c = 0;
                                        str5 = ps4.i(i8, M05, false);
                                    } else {
                                        c = 0;
                                        str5 = M05.title;
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str5;
                                    str4 = wi6.a0(null, null, 2131745334, objArr);
                                }
                            } else {
                                r72 = null;
                                str4 = wi6.M0(2131749224, null);
                                if (fo3Var.e.size() > 3) {
                                    ec5Var = ec5Var2;
                                    z10 = this.H0;
                                    spannableStringBuilder = null;
                                    obj2 = new rw6((Object) this, (Object) arrayList13, i, (Object) ec5Var, (byte) 20);
                                    b = 1;
                                    r0 = obj2;
                                } else {
                                    ec5Var = ec5Var2;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder4 = r72;
                            spannableStringBuilder = spannableStringBuilder4;
                            z10 = false;
                            obj2 = spannableStringBuilder4;
                            b = 1;
                            r0 = obj2;
                        } else {
                            str4 = wi6.M0(2131746876, null);
                            if (arrayList14.size() > 3) {
                                z10 = this.I0;
                                final byte b6 = 0;
                                Runnable runnable4 = new Runnable(this) { // from class: zn3
                                    public final /* synthetic */ mo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (b6) {
                                            case 0:
                                                mo3 mo3Var = this.b;
                                                boolean z12 = mo3Var.I0;
                                                mo3Var.I0 = !z12;
                                                ec5Var2.setRightText(wi6.M0(!z12 ? 2131744923 : 2131744924, null));
                                                mo3Var.f();
                                                break;
                                            default:
                                                mo3 mo3Var2 = this.b;
                                                om3 om3Var = mo3Var2.s0;
                                                ec5 ec5Var3 = ec5Var2;
                                                g16 K = g16.K(om3Var, ec5Var3);
                                                for (jo3 jo3Var : jo3.values()) {
                                                    boolean z13 = jo3Var.a == mo3Var2.c.a;
                                                    K.h(new fh((Object) mo3Var2, z13, (Object) ec5Var3, (Object) jo3Var, (byte) 15), wi6.M0(jo3Var.b, null), z13);
                                                }
                                                K.Y(5);
                                                K.q0 = true;
                                                K.t = false;
                                                K.s = (short) 0;
                                                K.c0();
                                                break;
                                        }
                                    }
                                };
                                ec5Var = ec5Var2;
                                runnable2 = runnable4;
                                spannableStringBuilder = null;
                            } else {
                                ec5Var = ec5Var2;
                                runnable2 = null;
                                spannableStringBuilder = null;
                                z10 = false;
                            }
                            b = 1;
                            r72 = null;
                            r0 = runnable2;
                        }
                        if (r0 == 0) {
                            if (spannableStringBuilder == null) {
                                ec5Var.b(str4, wi6.M0(z10 ? 2131744923 : 2131744924, r72), new xn3(r0, (byte) 0));
                                ec5Var.setRightTextMargin(16);
                                break;
                            } else {
                                ec5Var.b(str4, spannableStringBuilder, new xn3(r0, b));
                                ec5Var.setRightTextMargin(6);
                                break;
                            }
                        } else {
                            ec5Var.setText(str4);
                            break;
                        }
                    } else {
                        ec5Var = ec5Var2;
                        b = 1;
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
                ii3 ii3Var = (ii3) view;
                r1c.h(p0c.X5, null, ii3Var);
                ii3Var.s2 = i6 != b() - 1;
                fc7 fc7Var = (fc7) I(i6);
                ii3Var.O = arrayList3.contains(fc7Var);
                if (fc7Var != null) {
                    ii3Var.c0(fc7.E0(fc7Var.k), fc7Var, fc7Var.k.date, false, false);
                    break;
                } else {
                    ii3Var.c0(0L, null, 0, false, false);
                    break;
                }
            case 3:
                ((bbc) view).setTopic((TLRPC.TL_forumTopic) I(i6));
                break;
            case 5:
                ul5 ul5Var = (ul5) view;
                r1c.h(p0c.X5, null, ul5Var);
                ul5Var.setText((CharSequence) arrayList4.get(i6 - 1));
                ul5Var.setNeedDivider(i6 != arrayList4.size());
                break;
            case 6:
                ((ho3) ((bi9) view).getAdapter()).f();
                break;
            case 7:
                String str9 = (String) I(i6);
                gxb gxbVar = (gxb) view;
                gxbVar.g(-1, p0c.i6);
                gxbVar.k(wi6.a0("AddContactByPhone", null, 2131754445, mh8.g().f("+" + str9)), false);
                break;
            case 8:
                d69 d69Var2 = (d69) view;
                vx2 vx2Var = (vx2) I(i6);
                d69Var2.x(vx2Var, null, yx2.m(0, vx2Var.i, vx2Var.j), m0c.k(new StringBuilder("+"), (String) vx2Var.g.get(0), mh8.g()), false, false);
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2 = this.i0;
        byte b = 1;
        k0c k0cVar = null;
        Activity activity = this.e;
        switch (i) {
            case 0:
                d69 d69Var = new d69(activity, null);
                d69Var.m0 = i2 == 3;
                view = d69Var;
                break;
            case 1:
                view = new ec5(activity, null);
                break;
            case 2:
            case 9:
                view = new go3(false ? 1 : 0, activity, true ? 1 : 0);
                break;
            case 3:
                view = new bbc(activity);
                break;
            case 4:
                po4 po4Var = new po4(activity, null);
                po4Var.setViewType(1);
                po4Var.setIsSingleCell(true);
                view = po4Var;
                break;
            case 5:
                ul5 ul5Var = new ul5(activity);
                ul5Var.setGravity(16);
                ul5Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                ul5Var.setTextSize(1, 17.0f);
                r1c.X(ul5Var, p0c.A6, null);
                view = ul5Var;
                break;
            case 6:
                f1c f1cVar = new f1c(activity, k0cVar, (byte) 6);
                r1c.l(f1cVar, 20, p0c.c6, null);
                f1cVar.setTag(9);
                f1cVar.setItemAnimator(null);
                f1cVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 5);
                ysVar.i1(0);
                f1cVar.setLayoutManager(ysVar);
                f1cVar.setAdapter(new ho3(this.t0, null, this.e, false, i2 == 3));
                f1cVar.setOnItemClickListener(new u(this, (byte) 21));
                f1cVar.setOnItemLongClickListener(new eo3(this));
                this.l0 = f1cVar;
                view = f1cVar;
                break;
            case 7:
            default:
                view = new gxb(16, activity, false);
                break;
            case 8:
                view = new d69(activity, null);
                break;
            case 10:
                d1c d1cVar = new d1c(activity, (byte) 4);
                d1cVar.setOrientation(1);
                mf0 mf0Var = new mf0(activity);
                mf0Var.setImageDrawable(new cd9(R.raw.utyan_empty, bm.M(120.0f), bm.M(120.0f)));
                d1cVar.addView(mf0Var, n6f.t(xw7.E1, xw7.E1, 1, 0, 27, 0, 0));
                TextView textView = new TextView(activity);
                textView.setTextSize(1, 17.0f);
                int i3 = p0c.A6;
                r1c.X(textView, i3, null);
                textView.setTypeface(bm.o());
                textView.setText(wi6.M0(2131745339, null));
                textView.setGravity(17);
                d1cVar.addView(textView, n6f.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView2 = new TextView(activity);
                d1cVar.b = textView2;
                textView2.setTextSize(1, 14.0f);
                r1c.X(textView2, i3, null);
                textView2.setText(wi6.a0(null, null, 2131745340, ""));
                textView2.setGravity(17);
                d1cVar.addView(textView2, n6f.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView3 = new TextView(activity);
                textView3.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
                xu2.p(14.0f, 1, 2131745341, textView3, null);
                int i4 = p0c.xi;
                r1c.X(textView3, i4, null);
                int p1 = p0c.p1(0.15f, p0c.v0(null, i4, false));
                tx9 h0 = p0c.h0(6, 6, 6, 6, 0, p1, p1);
                n1c K = r1c.K(0.15f, i4);
                textView3.setBackground(h0);
                r1c.j(textView3, h0, null, K, null);
                textView3.setOnClickListener(new th3(new co3(this, b), (byte) 4));
                d1cVar.addView(textView3, n6f.t(-2, -2, 1, 0, 0, 0, 38));
                this.F0 = d1cVar;
                textView2.setText(wi6.a0(null, null, 2131745340, this.a0));
                view = d1cVar;
                break;
        }
        if (i == 5) {
            view.setLayoutParams(new oi9(-1, bm.M(86.0f)));
        } else {
            view.setLayoutParams(new oi9(-1, -2));
        }
        return new lh9(view);
    }
}
