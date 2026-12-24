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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class es3 extends to9 {
    public String A0;
    public mv6 B0;
    public final ArrayList C0;
    public boolean D0;
    public mp4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public z8c I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public pp3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public pr3 f;
    public String f0;
    public int g0;
    public pr3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final th3 m0;
    public final xr3 n0;
    public b9c o0;
    public final long p0;
    public us7 r;
    public long r0;
    public View s0;
    public dk3 t0;
    public ArrayList u0;
    public final gq3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public bs3 c = bs3.d;
    public int n = -1;
    public ArrayList s = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final HashSet P = new HashSet();
    public int S = 0;
    public int U = 0;
    public int c0 = -1;
    public boolean q0 = false;

    /* JADX WARN: Multi-variable type inference failed */
    public es3(Activity activity, gq3 gq3Var, int i, int i2, th3 th3Var, boolean z) {
        int i3 = hwc.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new mv6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = th3Var;
        this.v0 = gq3Var;
        lfa lfaVar = (lfa) this;
        xr3 xr3Var = new xr3(lfaVar);
        this.n0 = xr3Var;
        xr3Var.a = new fxd(lfaVar, (byte) 28);
        xr3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = hwc.h(i3).e();
        if (i2 != 15) {
            et7.a0(i3).a.b(new cv(i3, i2, (Object) new wr3(this), (byte) 6));
        }
        x57.e0(i3).Q0(true);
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

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 1 || i == 4 || i == 10) ? false : true;
    }

    public final void E() {
        StringBuilder sb;
        boolean z = this.R;
        ArrayList arrayList = this.y0;
        ArrayList arrayList2 = this.z0;
        if (z) {
            sb = null;
            while (arrayList2.size() > 0) {
                ds3 ds3Var = (ds3) arrayList2.remove(0);
                this.x0.remove(ds3Var);
                arrayList.remove(ds3Var);
                this.B0.l(ds3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(ds3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(ds3Var.c);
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
            this.x0.clear();
            this.B0.b();
            sb = new StringBuilder("1");
        }
        String str = this.Q;
        G(str != null ? str.trim() : null);
        f();
        boolean z2 = this.R;
        int i = this.w0;
        if (z2) {
            et7.a0(i).a.b(new dk3((lfa) this, sb, (byte) 12));
        } else {
            et7.a0(i).a.b(new bz0(i, (byte) 4));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof TLRPC.User;
        gq3 gq3Var = this.v0;
        if (z) {
            return ((TLRPC.User) obj).bot ? gq3Var.F2 : gq3Var.E2;
        }
        if (!(obj instanceof TLRPC.Chat)) {
            return false;
        }
        TLRPC.Chat chat = (TLRPC.Chat) obj;
        return hh2.T(chat) ? gq3Var.D2 : hh2.n0(chat) ? gq3Var.A2 || gq3Var.B2 : gq3Var.A2 || gq3Var.C2;
    }

    public final void G(String str) {
        pp3 pp3Var;
        String str2;
        String str3;
        this.A0 = str;
        ArrayList arrayList = this.z0;
        arrayList.clear();
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList2 = this.y0;
            arrayList2.clear();
            int size = this.x0.size();
            for (int i = 0; i < size; i++) {
                pp3 pp3Var2 = this.Y;
                if ((pp3Var2 == null || pp3Var2.a() != ((ds3) this.x0.get(i)).c) && F(((ds3) this.x0.get(i)).a)) {
                    arrayList2.add((ds3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ds3 ds3Var = (ds3) this.x0.get(i2);
            if (ds3Var != null && ds3Var.a != null && (((pp3Var = this.Y) == null || pp3Var.a() != ds3Var.c) && F(((ds3) this.x0.get(i2)).a))) {
                TLObject tLObject = ds3Var.a;
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    str2 = chat.monoforum ? px4.i(this.w0, chat, false) : chat.title;
                    str3 = ((TLRPC.Chat) ds3Var.a).username;
                } else if (tLObject instanceof TLRPC.User) {
                    str2 = uwc.r((TLRPC.User) tLObject);
                    str3 = ((TLRPC.User) ds3Var.a).username;
                } else if (tLObject instanceof TLRPC.ChatInvite) {
                    str2 = ((TLRPC.ChatInvite) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(ds3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(bs3 bs3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(bs3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new pr2(R.drawable.arrows_select, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    public final Object I(int i) {
        int i2;
        int i3;
        TLRPC.Chat N0;
        int i4;
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (i > 0 && i - 1 < arrayList.size()) {
                return arrayList.get(i4);
            }
            i = ax2.l(1, i, arrayList);
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            if (i > 0) {
                return arrayList2.get(i - 1);
            }
            return null;
        }
        if (O()) {
            ?? L = L();
            ArrayList arrayList3 = this.R ? this.z0 : this.y0;
            if (i > L && (i3 = (i - 1) - (L == true ? 1 : 0)) < arrayList3.size()) {
                TLObject tLObject = ((ds3) arrayList3.get(i3)).a;
                boolean z = tLObject instanceof TLRPC.User;
                int i5 = this.w0;
                if (!z) {
                    return (!(tLObject instanceof TLRPC.Chat) || (N0 = pq7.v1(i5).N0(Long.valueOf(((TLRPC.Chat) tLObject).id))) == null) ? tLObject : N0;
                }
                TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(((TLRPC.User) tLObject).id));
                return a2 != null ? a2 : tLObject;
            }
            i -= J();
        }
        ArrayList arrayList4 = this.J;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = ax2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = ax2.l(1, i, arrayList5);
        }
        xr3 xr3Var = this.n0;
        ArrayList arrayList6 = xr3Var.e;
        ArrayList arrayList7 = xr3Var.d;
        ArrayList arrayList8 = xr3Var.j;
        int size = this.s.size();
        int size2 = arrayList7.size();
        if (size + size2 > 0 && (J() > 0 || !arrayList4.isEmpty() || !arrayList.isEmpty())) {
            if (i == 0) {
                return null;
            }
            i--;
        }
        int size3 = arrayList8.size();
        if (size3 > 3 && this.L0) {
            size3 = 3;
        }
        int size4 = arrayList6.size();
        int i6 = (size4 <= 3 || !this.K0) ? size4 : 3;
        boolean isEmpty = arrayList6.isEmpty();
        int i7 = 0;
        ArrayList arrayList9 = this.O;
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
        ArrayList arrayList10 = this.L;
        int size6 = arrayList10.isEmpty() ? 0 : arrayList10.size() + 1;
        if (i2 > 0 && i2 <= arrayList10.size()) {
            return arrayList10.get(i2 - 1);
        }
        if (!this.b0 && !arrayList10.isEmpty()) {
            i7 = 1;
        }
        int i12 = i2 - (size6 + i7);
        ArrayList arrayList11 = this.M;
        if (!arrayList11.isEmpty()) {
            arrayList11.size();
        }
        if (i12 <= 0 || i12 > arrayList11.size()) {
            return null;
        }
        return arrayList11.get(i12 - 1);
    }

    public final int J() {
        ArrayList arrayList = this.R ? this.z0 : this.y0;
        return (L() ? 1 : 0) + (!arrayList.isEmpty() ? arrayList.size() + 1 : 0);
    }

    public final int K() {
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = arrayList.isEmpty() ? 0 : arrayList.size() + 1;
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.R) {
                return size;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        int size3 = this.n0.d.size();
        int i = size + size2 + size3;
        return size2 + size3 > 0 ? (J() <= 0 && arrayList3.isEmpty() && arrayList.isEmpty()) ? i : i + 1 : i;
    }

    public final boolean L() {
        if (this.R || x57.e0(this.w0).m1.isEmpty()) {
            return false;
        }
        return this.l0 != 14 || this.v0.E2;
    }

    public final boolean M() {
        return R() && J() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    public final boolean N(int i) {
        int i2;
        int i3;
        if (this.R && this.N.isEmpty()) {
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                i = ax2.l(1, i, arrayList);
            }
            if (O()) {
                ?? L = L();
                ArrayList arrayList2 = this.R ? this.z0 : this.y0;
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList2.size()) {
                    i -= J();
                }
            }
            xr3 xr3Var = this.n0;
            ArrayList arrayList3 = xr3Var.e;
            ArrayList arrayList4 = xr3Var.d;
            int size = this.s.size();
            int size2 = arrayList4.size();
            int size3 = xr3Var.j.size();
            if (size3 > 3 && this.L0) {
                size3 = 3;
            }
            int size4 = arrayList3.size();
            int i4 = (size4 <= 3 || !this.K0) ? size4 : 3;
            boolean isEmpty = arrayList3.isEmpty();
            ArrayList arrayList5 = this.O;
            int size5 = (isEmpty && arrayList5.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            int size6 = this.I.size();
            if (size6 > 0) {
                if (i < 0 || i >= size6) {
                    i -= size6 + 1;
                }
            }
            if (size + size2 > 0 && (J() > 0 || !this.J.isEmpty() || !arrayList.isEmpty())) {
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
                ArrayList arrayList6 = this.L;
                int size7 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
                if (i6 <= 0 || i6 >= size7) {
                    ArrayList arrayList7 = this.M;
                    if (!arrayList7.isEmpty()) {
                        arrayList7.size();
                    }
                    if (this.c != bs3.d || this.d) {
                        arrayList7.isEmpty();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O() {
        return this.Z != 2 && M();
    }

    public final void P() {
        if ((this.U == 0 || this.S == 0) && this.k0 == this.h0) {
            pp3 pp3Var = this.Y;
            if (pp3Var == null || pp3Var.a() == 0 || this.b0) {
                V(this.k0, this.d0);
            } else {
                U(this.k0, this.d0);
            }
        }
    }

    public final void Q(long j, TLObject tLObject) {
        ds3 ds3Var = (ds3) this.B0.f(j);
        if (ds3Var == null) {
            ds3Var = new ds3();
            this.B0.k(j, ds3Var);
        } else {
            this.x0.remove(ds3Var);
        }
        this.x0.add(0, ds3Var);
        ds3Var.c = j;
        ds3Var.a = tLObject;
        ds3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str = this.Q;
        G(str != null ? str.trim() : null);
        f();
        int i = this.w0;
        et7.a0(i).a.b(new bp0(i, j, (byte) 2));
    }

    public final boolean R() {
        int i = this.l0;
        return (i == 2 || i == 4 || i == 5 || i == 6 || i == 1 || i == 11 || i == 15) ? false : true;
    }

    public final void S() {
        int K;
        ArrayList arrayList = this.O;
        if (arrayList.isEmpty() || (K = K()) >= b()) {
            return;
        }
        int size = arrayList.size();
        arrayList.clear();
        q(K + 1, size);
        int size2 = this.n0.e.size();
        if (this.K0) {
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
        if (str != null && str.equals(this.Q) && (i == this.G0 || TextUtils.isEmpty(str))) {
            return;
        }
        this.Q = str;
        this.G0 = i;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        pr3 pr3Var = this.h;
        if (pr3Var != null) {
            cn.r(pr3Var);
            this.h = null;
        }
        us7 us7Var = this.r;
        if (us7Var != null) {
            cn.r(us7Var);
            this.r = null;
        }
        if (this.n >= 0) {
            ConnectionsManager.getInstance(this.w0).cancelRequest(this.n, true);
            this.n = -1;
        }
        String trim = str != null ? str.trim() : null;
        G(trim);
        byte b = 0;
        if (!TextUtils.equals(this.V, trim)) {
            this.V = trim;
            this.O.clear();
            if (this.W != 0) {
                ConnectionsManager.getInstance(this.w0).cancelRequest(this.W, true);
                this.W = 0;
            }
            if (trim == null || trim.length() < 4 || (hwc.h(this.w0).p() && pq7.v1(this.w0).M2())) {
                this.V = null;
            } else {
                TLMethod_contacts_getSponsoredPeers tLMethod_contacts_getSponsoredPeers = new TLMethod_contacts_getSponsoredPeers();
                this.V = trim;
                tLMethod_contacts_getSponsoredPeers.q = trim;
                this.W = ConnectionsManager.getInstance(this.w0).sendRequest(tLMethod_contacts_getSponsoredPeers, new ug((lfa) this, (byte) 19));
            }
        }
        if (TextUtils.isEmpty(trim)) {
            this.A0 = null;
            this.n0.s = false;
            this.s.clear();
            this.K.clear();
            this.N.clear();
            this.w = 0;
            this.x = 0;
            this.H = null;
            this.y.clear();
            this.n0.f(null, null);
            int i2 = this.l0;
            if (i2 != 15) {
                xr3 xr3Var = this.n0;
                boolean z = i2 != 11;
                boolean z2 = z;
                boolean z3 = i2 == 2 || i2 == 11;
                boolean z4 = i2 == 0;
                pp3 pp3Var = this.Y;
                xr3Var.h(null, true, true, z, z2, z3, 0L, z4, 0, 0, pp3Var != null ? pp3Var.a() : 0L, null);
            }
            this.R = false;
            this.h0 = 0;
            this.H0 = 0;
            this.K0 = true;
            this.L0 = true;
            pp3 pp3Var2 = this.Y;
            if (pp3Var2 != null) {
                pp3Var2.d(false, true);
            }
            if (this.l0 != 15) {
                W(null);
                V(0, null);
                U(0, null);
            }
            f();
            this.C0.clear();
            this.D0 = false;
            mp4 mp4Var = this.E0;
            if (mp4Var != null) {
                ((mn3) mp4Var).h(false, null, this.C0, false);
                return;
            }
            return;
        }
        this.n0.f(this.s, this.z0);
        this.w = 0;
        this.x = 0;
        this.H = null;
        this.y.clear();
        if (this.Z != 2 && trim.startsWith("#") && trim.length() == 1) {
            this.a0 = true;
            xr3 xr3Var2 = this.n0;
            if (xr3Var2.s) {
                this.M.clear();
                this.N.clear();
                ArrayList arrayList = this.n0.q;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    this.N.add(((uda) arrayList.get(i3)).a);
                }
                this.K0 = true;
                this.L0 = true;
                this.H0 = 0;
                f();
                pp3 pp3Var3 = this.Y;
                if (pp3Var3 != null) {
                    pp3Var3.d(false, false);
                }
            } else {
                et7.a0(xr3Var2.m).a.b(new tda(xr3Var2, b));
            }
        } else {
            this.N.clear();
        }
        int i4 = this.h0 + 1;
        this.h0 = i4;
        this.H0 = 3;
        this.K0 = true;
        this.L0 = true;
        f();
        pp3 pp3Var4 = this.Y;
        if (pp3Var4 != null) {
            pp3Var4.d(true, false);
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
                pv3 pv3Var = Utilities.g;
                lfa lfaVar = (lfa) this;
                pr3 pr3Var2 = new pr3(lfaVar, trim, i4, str, (byte) 0);
                this.f = pr3Var2;
                pv3Var.c(pr3Var2, 300L);
                if (str2 == null) {
                    this.H0++;
                    us7 us7Var2 = new us7((Object) lfaVar, i4, (Object) str2, (byte) 20);
                    this.r = us7Var2;
                    cn.h3(us7Var2, 300L);
                    return;
                }
                return;
            }
        }
        str2 = null;
        pv3 pv3Var2 = Utilities.g;
        lfa lfaVar2 = (lfa) this;
        pr3 pr3Var22 = new pr3(lfaVar2, trim, i4, str, (byte) 0);
        this.f = pr3Var22;
        pv3Var2.c(pr3Var22, 300L);
        if (str2 == null) {
        }
    }

    public final void U(int i, String str) {
        pp3 pp3Var = this.Y;
        if (pp3Var == null || pp3Var.a() == 0 || this.Z == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.d0) && TextUtils.isEmpty(str)) {
            return;
        }
        int i2 = this.U;
        int i3 = this.w0;
        if (i2 != 0) {
            ConnectionsManager.getInstance(i3).cancelRequest(this.U, true);
            this.U = 0;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.L;
        if (isEmpty) {
            this.A0 = null;
            this.M.clear();
            arrayList.clear();
            this.X = 0;
            this.d0 = null;
            this.R = false;
            f();
            return;
        }
        if (this.l0 != 15) {
            long a = this.Y.a();
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            tLMethod_messages_search.limit = 20;
            tLMethod_messages_search.q = str;
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_search.peer = pq7.v1(i3).m1(a);
            if (str.equals(this.d0) && !arrayList.isEmpty()) {
                tLMethod_messages_search.add_offset = arrayList.size();
            }
            this.d0 = str;
            int i4 = 1 + this.X;
            this.X = i4;
            this.U = ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_search, new tr3(this, str, i4, i, tLMethod_messages_search, (byte) 0), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(int i, String str) {
        if (this.Z != 0) {
            if (TextUtils.isEmpty(this.d0) && TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = this.S;
            int i3 = this.w0;
            if (i2 != 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(this.S, true);
                this.S = 0;
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            ArrayList arrayList = this.M;
            if (isEmpty || this.Y.a() != 0) {
                this.A0 = null;
                arrayList.clear();
                this.L.clear();
                this.T = 0;
                this.d0 = null;
                this.e0 = (byte) 0;
                this.R = false;
                f();
                return;
            }
            G(str);
            this.n0.f(this.s, this.z0);
            if (this.l0 == 15) {
                int i4 = this.H0 - 1;
                this.H0 = i4;
                pp3 pp3Var = this.Y;
                if (pp3Var != null) {
                    pp3Var.d(i4 > 0, true);
                    this.Y.c();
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
            tLMethod_messages_searchGlobal.folder_id = this.G0 ? 1 : 0;
            if (!str.equals(this.d0)) {
                this.d = false;
            }
            if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                fi7 fi7Var = (fi7) y50.g(1, arrayList);
                tLMethod_messages_searchGlobal.offset_id = fi7Var.i1();
                tLMethod_messages_searchGlobal.offset_rate = this.g0;
                tLMethod_messages_searchGlobal.offset_peer = pq7.v1(i3).m1(fi7.F1(fi7Var.k.peer_id));
            } else {
                tLMethod_messages_searchGlobal.offset_rate = 0;
                tLMethod_messages_searchGlobal.offset_id = 0;
                tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
            }
            this.d0 = str;
            this.e0 = this.c.a;
            int i5 = this.T + 1;
            this.T = i5;
            this.S = ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_searchGlobal, new tr3(this, str, i5, i, tLMethod_messages_searchGlobal, (byte) 1), 2);
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.J;
        arrayList.clear();
        pp3 pp3Var = this.Y;
        if (pp3Var == null || pp3Var.a() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList m = pq7.v1(this.w0).m4.m(-this.Y.a());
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

    @Override // zo9
    public final int b() {
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = !arrayList.isEmpty() ? arrayList.size() + 1 : 0;
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.R) {
                return size;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        xr3 xr3Var = this.n0;
        int size3 = xr3Var.d.size();
        int i = size + size2 + size3;
        int size4 = xr3Var.e.size();
        if (size4 > 3 && this.K0) {
            size4 = 3;
        }
        int size5 = this.O.size() + size4;
        int size6 = xr3Var.j.size();
        if (size6 > 3 && this.L0) {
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
        ArrayList arrayList5 = this.L;
        int size7 = arrayList5.size();
        if (size7 != 0) {
            i += size7 + 1 + (!this.b0 ? 1 : 0);
        }
        if (!this.b0) {
            this.c0 = i;
        }
        ArrayList arrayList6 = this.M;
        int size8 = arrayList6.size();
        if ((this.c != bs3.d || this.d) && arrayList6.isEmpty()) {
            size8 = this.d ? 3 : 1;
        }
        int i2 = (arrayList5.isEmpty() || this.b0) ? size8 : 0;
        if (i2 != 0) {
            i += i2 + 1 + (!this.a0 ? 1 : 0);
        }
        if (this.b0) {
            this.c0 = i;
        }
        this.F0 = i;
        return i;
    }

    @Override // zo9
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        if (this.N.isEmpty()) {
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
            ArrayList arrayList2 = this.J;
            if (!arrayList2.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList2.size()) {
                        return 3;
                    }
                    i = ax2.l(1, i, arrayList2);
                }
            }
            ArrayList arrayList3 = this.I;
            if (!arrayList3.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList3.size()) {
                        return 8;
                    }
                    i = ax2.l(1, i, arrayList3);
                }
            }
            xr3 xr3Var = this.n0;
            ArrayList arrayList4 = xr3Var.e;
            int size = this.s.size();
            int size2 = xr3Var.d.size();
            if (size + size2 > 0 && (J() > 0 || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            int size3 = xr3Var.j.size();
            if (size3 > 3 && this.L0) {
                size3 = 3;
            }
            int size4 = arrayList4.size();
            int i4 = (size4 <= 3 || !this.K0) ? size4 : 3;
            ArrayList arrayList5 = this.O;
            int size5 = (arrayList5.isEmpty() && arrayList4.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            ArrayList arrayList6 = this.M;
            int size6 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
            bs3 bs3Var = this.c;
            bs3 bs3Var2 = bs3.d;
            if ((bs3Var != bs3Var2 || this.d) && arrayList6.isEmpty()) {
                size6 = this.d ? 4 : 2;
            }
            ArrayList arrayList7 = this.L;
            if (!arrayList7.isEmpty() && !this.b0) {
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
                                if (this.b0) {
                                }
                            }
                            i7 -= size7 + (!this.b0 ? 1 : 0);
                        }
                        if (i7 >= 0 && i7 < size6) {
                            if (i7 != 0) {
                                if (!this.d || !arrayList6.isEmpty()) {
                                    return (this.c == bs3Var2 || !arrayList6.isEmpty()) ? 2 : 10;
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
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
        int C1;
        boolean z9;
        TLRPC.Chat chat2;
        String p;
        ArrayList<TLRPC.TL_username> arrayList2;
        int i4;
        int i5;
        String str3;
        String str4;
        final vh5 vh5Var;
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
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = this.N;
        ArrayList arrayList5 = this.O;
        ArrayList arrayList6 = this.y;
        int i8 = this.w0;
        ArrayList arrayList7 = this.J;
        xr3 xr3Var = this.n0;
        final byte b3 = 1;
        switch (i7) {
            case 0:
                tc9 tc9Var = (tc9) view;
                n9c.h(l8c.X5, null, tc9Var);
                long dialogId = tc9Var.getDialogId();
                boolean N = N(i6);
                Object I = I(i6);
                boolean z11 = I instanceof TLRPC.TL_sponsoredPeer;
                if (z11) {
                    TLRPC.TL_sponsoredPeer tL_sponsoredPeer2 = (TLRPC.TL_sponsoredPeer) I;
                    HashSet hashSet = this.P;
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
                    long n = km3.n(tL_sponsoredPeer2.peer);
                    if (n >= 0) {
                        user = pq7.v1(i8).a2(Long.valueOf(n));
                        if (user != null) {
                            ArrayList<TLRPC.TL_username> arrayList8 = user.usernames;
                            p = km3.p(this.f0, user);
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
                        TLRPC.Chat N0 = pq7.v1(i8).N0(Long.valueOf(-n));
                        if (N0 != null) {
                            ArrayList<TLRPC.TL_username> arrayList9 = N0.usernames;
                            p = km3.p(this.f0, N0);
                            arrayList2 = arrayList9;
                            chat2 = N0;
                            user = null;
                            String str722 = p;
                            chat = chat2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str722;
                            z2 = z9;
                        } else {
                            chat2 = N0;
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
                        i6 = ax2.l(1, i6, arrayList6);
                    }
                    if (O()) {
                        if (i6 < J()) {
                            tc9Var.P = i6 != J() + (-1);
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
                        i6 = ax2.l(1, i6, arrayList7);
                    }
                    ArrayList arrayList10 = xr3Var.e;
                    int i9 = i6;
                    ArrayList arrayList11 = xr3Var.j;
                    int size3 = this.s.size();
                    int size4 = xr3Var.d.size();
                    i2 = (size3 + size4 > 0 || (J() <= 0 && arrayList7.isEmpty() && arrayList6.isEmpty())) ? i9 : i9 - 1;
                    size = arrayList11.size();
                    if (size > 3 && this.L0) {
                        size = 3;
                    }
                    int i10 = (size > 0 || !(arrayList11.get(size + (-1)) instanceof String)) ? size : size - 2;
                    size2 = arrayList10.size();
                    int i11 = i10;
                    if (size2 > 3 && this.K0) {
                        size2 = 3;
                    }
                    int size5 = (arrayList10.isEmpty() || !arrayList5.isEmpty()) ? arrayList5.size() + size2 + 1 : 0;
                    if (!z4) {
                        tc9Var.P = (i2 == (b() - J()) + (-1) || i2 == ((size3 + i11) + size4) + (-1) || i2 == (((size3 + size5) + size) + size4) + (-1)) ? false : true;
                    }
                    if (i2 >= 0 || i2 >= this.s.size() || user != null) {
                        charSequence = null;
                    } else {
                        charSequence = (CharSequence) this.K.get(i2);
                        String p2 = uwc.p(user);
                        if (charSequence == null || user == null || p2 == null || !charSequence.toString().startsWith("@".concat(p2))) {
                            charSequence2 = charSequence;
                            charSequence = null;
                            if (charSequence == null) {
                                String str8 = z4 ? this.A0 : xr3Var.c;
                                if (!TextUtils.isEmpty(str8)) {
                                    String m = user != null ? j03.m(0, user.first_name, user.last_name) : r7 != 0 ? r7.monoforum ? px4.i(i8, r7, false) : r7.title : null;
                                    if (m == null || (C1 = cn.C1(m, str8)) == -1) {
                                        charSequence3 = charSequence;
                                        charSequence2 = charSequence2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                                        charSequence3 = charSequence;
                                        spannableStringBuilder2.setSpan(new fx4(l8c.k6, null), C1, str8.length() + C1, 33);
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
                                            int C12 = cn.C1(str, str8);
                                            if (C12 != -1) {
                                                int length = str8.length();
                                                if (C12 == 0) {
                                                    length++;
                                                } else {
                                                    C12++;
                                                }
                                                spannableStringBuilder3.setSpan(new fx4(l8c.k6, null), C12, length + C12, 33);
                                            }
                                            charSequence3 = spannableStringBuilder3;
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                            charSequence3 = str;
                                        }
                                    }
                                    tc9Var.u(false, false);
                                    if (user == null && user.id == this.p0 && this.l0 != 16) {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = null;
                                        z6 = true;
                                        charSequence5 = xo6.M0(2131745460, null);
                                    } else {
                                        tL_sponsoredPeer = null;
                                        charSequence4 = charSequence3;
                                        z6 = false;
                                        charSequence5 = charSequence2;
                                    }
                                    CharSequence charSequence7 = charSequence5;
                                    if (r7 != 0 || r7.participants_count == 0) {
                                        if (user != null && user.bot && (i3 = user.bot_active_users) != 0) {
                                            String H = xo6.H(' ', "BotUsersShort", i3);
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
                                        String H2 = (!hh2.T(r7) || r7.megagroup) ? xo6.H(' ', "Members", r7.participants_count) : xo6.H(' ', "Subscribers", r7.participants_count);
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
                                    lq3 lq3Var = new lq3(this, b);
                                    tc9Var.F0 = z4;
                                    tc9Var.G0 = lq3Var;
                                    tc9Var.setOnSponsoredOptionsClick(new pc2(this, (byte) 21));
                                    tc9Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                                    tc9Var.v(user != null ? user : r7, encryptedChat, charSequence7, charSequence6, true, z6);
                                    tc9Var.u(this.Y.a.N2.contains(Long.valueOf(tc9Var.getDialogId())), j == tc9Var.getDialogId() ? z7 : z8);
                                    break;
                                }
                            }
                            charSequence3 = charSequence;
                            obj = I;
                            tc9Var.u(false, false);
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
                                String H3 = xo6.H(' ', "BotUsersShort", i3);
                                if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                }
                            }
                            b = 2;
                            z7 = true;
                            z8 = false;
                            charSequence6 = charSequence4;
                            lq3 lq3Var2 = new lq3(this, b);
                            tc9Var.F0 = z4;
                            tc9Var.G0 = lq3Var2;
                            tc9Var.setOnSponsoredOptionsClick(new pc2(this, (byte) 21));
                            tc9Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                            tc9Var.v(user != null ? user : r7, encryptedChat, charSequence72, charSequence6, true, z6);
                            tc9Var.u(this.Y.a.N2.contains(Long.valueOf(tc9Var.getDialogId())), j == tc9Var.getDialogId() ? z7 : z8);
                        }
                    }
                    charSequence2 = null;
                    if (charSequence == null) {
                    }
                    charSequence3 = charSequence;
                    obj = I;
                    tc9Var.u(false, false);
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
                    lq3 lq3Var22 = new lq3(this, b);
                    tc9Var.F0 = z4;
                    tc9Var.G0 = lq3Var22;
                    tc9Var.setOnSponsoredOptionsClick(new pc2(this, (byte) 21));
                    tc9Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                    tc9Var.v(user != null ? user : r7, encryptedChat, charSequence722, charSequence6, true, z6);
                    tc9Var.u(this.Y.a.N2.contains(Long.valueOf(tc9Var.getDialogId())), j == tc9Var.getDialogId() ? z7 : z8);
                } else {
                    j = dialogId;
                    if (I instanceof TLRPC.User) {
                        user = (TLRPC.User) I;
                        arrayList = user.usernames;
                        str = km3.p(this.f0, user);
                        z = z11;
                        z2 = N;
                        chat = null;
                    } else {
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) I;
                            z = z11;
                            TLRPC.Chat N02 = pq7.v1(i8).N0(Long.valueOf(chat3.id));
                            if (N02 != null) {
                                chat3 = N02;
                            }
                            arrayList = chat3.usernames;
                            str = km3.p(this.f0, chat3);
                            z2 = N;
                            encryptedChat = null;
                            r7 = chat3;
                            user = null;
                        } else {
                            z = z11;
                            if (I instanceof TLRPC.EncryptedChat) {
                                TLRPC.EncryptedChat b1 = pq7.v1(i8).b1(Integer.valueOf(((TLRPC.EncryptedChat) I).id));
                                z2 = N;
                                r7 = 0;
                                str = null;
                                encryptedChat = b1;
                                user = pq7.v1(i8).a2(Long.valueOf(b1.user_id));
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
                        ArrayList arrayList102 = xr3Var.e;
                        int i92 = i6;
                        ArrayList arrayList112 = xr3Var.j;
                        int size32 = this.s.size();
                        int size42 = xr3Var.d.size();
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
                        tc9Var.u(false, false);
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
                        lq3 lq3Var222 = new lq3(this, b);
                        tc9Var.F0 = z4;
                        tc9Var.G0 = lq3Var222;
                        tc9Var.setOnSponsoredOptionsClick(new pc2(this, (byte) 21));
                        tc9Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                        tc9Var.v(user != null ? user : r7, encryptedChat, charSequence7222, charSequence6, true, z6);
                        tc9Var.u(this.Y.a.N2.contains(Long.valueOf(tc9Var.getDialogId())), j == tc9Var.getDialogId() ? z7 : z8);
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
                ArrayList arrayList1022 = xr3Var.e;
                int i922 = i6;
                ArrayList arrayList1122 = xr3Var.j;
                int size322 = this.s.size();
                int size422 = xr3Var.d.size();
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
                tc9Var.u(false, false);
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
                lq3 lq3Var2222 = new lq3(this, b);
                tc9Var.F0 = z4;
                tc9Var.G0 = lq3Var2222;
                tc9Var.setOnSponsoredOptionsClick(new pc2(this, (byte) 21));
                tc9Var.setAd(z5 ? (TLRPC.TL_sponsoredPeer) obj : tL_sponsoredPeer);
                tc9Var.v(user != null ? user : r7, encryptedChat, charSequence72222, charSequence6, true, z6);
                tc9Var.u(this.Y.a.N2.contains(Long.valueOf(tc9Var.getDialogId())), j == tc9Var.getDialogId() ? z7 : z8);
                break;
            case 1:
                final vh5 vh5Var2 = (vh5) view;
                if (!arrayList4.isEmpty()) {
                    String M0 = xo6.M0(2131748980, null);
                    String M02 = xo6.M0(2131752022, null);
                    final byte b4 = r6 ? (byte) 1 : (byte) 0;
                    vh5Var2.b(M0, M02, new View.OnClickListener(this) { // from class: rr3
                        public final /* synthetic */ es3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b4;
                            es3 es3Var = this.b;
                            switch (b5) {
                                case 0:
                                    pp3 pp3Var = es3Var.Y;
                                    if (pp3Var != null) {
                                        pp3Var.b();
                                        break;
                                    }
                                    break;
                                case 1:
                                    np3 np3Var = ((lfa) es3Var).O0;
                                    jfa jfaVar = np3Var.B0;
                                    lfa lfaVar = np3Var.h0;
                                    String str9 = lfaVar.H;
                                    ArrayList arrayList13 = lfaVar.y;
                                    int i14 = lfaVar.x;
                                    int i15 = lfaVar.w;
                                    ArrayList arrayList14 = jfaVar.U;
                                    if (!TextUtils.equals(str9, jfaVar.e0)) {
                                        jfaVar.W();
                                        arrayList14.clear();
                                        arrayList14.addAll(arrayList13);
                                        jfaVar.c0 = i15;
                                        jfaVar.b0 = i15 > arrayList13.size();
                                        jfaVar.f0 = i14;
                                        jfaVar.e0 = str9;
                                        jfaVar.O(true);
                                    }
                                    np3Var.w0 = true;
                                    np3Var.z0.g1(0, 0);
                                    np3Var.S();
                                    p5d p5dVar = np3Var.Q;
                                    if (p5dVar != null && p5dVar.getCurrentTabId() != 1) {
                                        np3Var.Q.f(1, 1);
                                    }
                                    jfaVar.Z(np3Var.Q0);
                                    break;
                                case 2:
                                    pp3 pp3Var2 = es3Var.Y;
                                    if (pp3Var2 != null) {
                                        pp3Var2.b();
                                        break;
                                    }
                                    break;
                                default:
                                    pp3 pp3Var3 = es3Var.Y;
                                    if (pp3Var3 != null) {
                                        pp3Var3.b();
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
                        vh5Var2.b(xo6.M0(2131746145, null), cn.I2(xo6.M0(2131746147, null), false, cn.M(-2.0f), cn.M(1.0f)), new View.OnClickListener(this) { // from class: rr3
                            public final /* synthetic */ es3 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b5 = b3;
                                es3 es3Var = this.b;
                                switch (b5) {
                                    case 0:
                                        pp3 pp3Var = es3Var.Y;
                                        if (pp3Var != null) {
                                            pp3Var.b();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        np3 np3Var = ((lfa) es3Var).O0;
                                        jfa jfaVar = np3Var.B0;
                                        lfa lfaVar = np3Var.h0;
                                        String str9 = lfaVar.H;
                                        ArrayList arrayList13 = lfaVar.y;
                                        int i14 = lfaVar.x;
                                        int i15 = lfaVar.w;
                                        ArrayList arrayList14 = jfaVar.U;
                                        if (!TextUtils.equals(str9, jfaVar.e0)) {
                                            jfaVar.W();
                                            arrayList14.clear();
                                            arrayList14.addAll(arrayList13);
                                            jfaVar.c0 = i15;
                                            jfaVar.b0 = i15 > arrayList13.size();
                                            jfaVar.f0 = i14;
                                            jfaVar.e0 = str9;
                                            jfaVar.O(true);
                                        }
                                        np3Var.w0 = true;
                                        np3Var.z0.g1(0, 0);
                                        np3Var.S();
                                        p5d p5dVar = np3Var.Q;
                                        if (p5dVar != null && p5dVar.getCurrentTabId() != 1) {
                                            np3Var.Q.f(1, 1);
                                        }
                                        jfaVar.Z(np3Var.Q0);
                                        break;
                                    case 2:
                                        pp3 pp3Var2 = es3Var.Y;
                                        if (pp3Var2 != null) {
                                            pp3Var2.b();
                                            break;
                                        }
                                        break;
                                    default:
                                        pp3 pp3Var3 = es3Var.Y;
                                        if (pp3Var3 != null) {
                                            pp3Var3.b();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        i4 = ax2.l(1, i6, arrayList6);
                    }
                    ArrayList arrayList13 = xr3Var.e;
                    ArrayList arrayList14 = xr3Var.j;
                    boolean O = O();
                    ArrayList arrayList15 = this.I;
                    if (O || !arrayList7.isEmpty() || !arrayList15.isEmpty() || !arrayList6.isEmpty()) {
                        ?? L = L();
                        if (i4 >= L) {
                            if (i4 != L || !O()) {
                                if (i4 == J() + (arrayList7.isEmpty() ? 0 : arrayList7.size() + 1) + (arrayList15.isEmpty() ? 0 : arrayList15.size() + 1) && !this.s.isEmpty()) {
                                    vh5Var2.setText(xo6.M0(2131745382, null));
                                    break;
                                } else {
                                    i4 -= J();
                                }
                            } else if (!this.R) {
                                final byte b5 = 2;
                                vh5Var2.b(xo6.M0(2131745931, null), xo6.M0(2131752022, null), new View.OnClickListener(this) { // from class: rr3
                                    public final /* synthetic */ es3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b5;
                                        es3 es3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                pp3 pp3Var = es3Var.Y;
                                                if (pp3Var != null) {
                                                    pp3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                np3 np3Var = ((lfa) es3Var).O0;
                                                jfa jfaVar = np3Var.B0;
                                                lfa lfaVar = np3Var.h0;
                                                String str9 = lfaVar.H;
                                                ArrayList arrayList132 = lfaVar.y;
                                                int i14 = lfaVar.x;
                                                int i15 = lfaVar.w;
                                                ArrayList arrayList142 = jfaVar.U;
                                                if (!TextUtils.equals(str9, jfaVar.e0)) {
                                                    jfaVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    jfaVar.c0 = i15;
                                                    jfaVar.b0 = i15 > arrayList132.size();
                                                    jfaVar.f0 = i14;
                                                    jfaVar.e0 = str9;
                                                    jfaVar.O(true);
                                                }
                                                np3Var.w0 = true;
                                                np3Var.z0.g1(0, 0);
                                                np3Var.S();
                                                p5d p5dVar = np3Var.Q;
                                                if (p5dVar != null && p5dVar.getCurrentTabId() != 1) {
                                                    np3Var.Q.f(1, 1);
                                                }
                                                jfaVar.Z(np3Var.Q0);
                                                break;
                                            case 2:
                                                pp3 pp3Var2 = es3Var.Y;
                                                if (pp3Var2 != null) {
                                                    pp3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                pp3 pp3Var3 = es3Var.Y;
                                                if (pp3Var3 != null) {
                                                    pp3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                final byte b6 = 3;
                                vh5Var2.b(xo6.M0(2131745931, null), xo6.M0(2131752024, null), new View.OnClickListener(this) { // from class: rr3
                                    public final /* synthetic */ es3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b6;
                                        es3 es3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                pp3 pp3Var = es3Var.Y;
                                                if (pp3Var != null) {
                                                    pp3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                np3 np3Var = ((lfa) es3Var).O0;
                                                jfa jfaVar = np3Var.B0;
                                                lfa lfaVar = np3Var.h0;
                                                String str9 = lfaVar.H;
                                                ArrayList arrayList132 = lfaVar.y;
                                                int i14 = lfaVar.x;
                                                int i15 = lfaVar.w;
                                                ArrayList arrayList142 = jfaVar.U;
                                                if (!TextUtils.equals(str9, jfaVar.e0)) {
                                                    jfaVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    jfaVar.c0 = i15;
                                                    jfaVar.b0 = i15 > arrayList132.size();
                                                    jfaVar.f0 = i14;
                                                    jfaVar.e0 = str9;
                                                    jfaVar.O(true);
                                                }
                                                np3Var.w0 = true;
                                                np3Var.z0.g1(0, 0);
                                                np3Var.S();
                                                p5d p5dVar = np3Var.Q;
                                                if (p5dVar != null && p5dVar.getCurrentTabId() != 1) {
                                                    np3Var.Q.f(1, 1);
                                                }
                                                jfaVar.Z(np3Var.Q0);
                                                break;
                                            case 2:
                                                pp3 pp3Var2 = es3Var.Y;
                                                if (pp3Var2 != null) {
                                                    pp3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                pp3 pp3Var3 = es3Var.Y;
                                                if (pp3Var3 != null) {
                                                    pp3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            vh5Var2.setText(xo6.M0(2131752161, null));
                            break;
                        }
                    }
                    int size8 = this.s.size();
                    int size9 = xr3Var.d.size();
                    int size10 = arrayList14.size();
                    if (size10 > 3 && this.L0) {
                        size10 = 3;
                    }
                    int size11 = arrayList13.size();
                    if (size11 > 3 && this.K0) {
                        size11 = 3;
                    }
                    int size12 = (arrayList13.isEmpty() && arrayList5.isEmpty()) ? 0 : arrayList5.size() + size11 + 1;
                    int size13 = arrayList3.isEmpty() ? 0 : arrayList3.size() + 1;
                    ArrayList arrayList16 = this.M;
                    if (!arrayList16.isEmpty()) {
                        arrayList16.size();
                    }
                    int i14 = size13;
                    if (this.c != bs3.d || this.d) {
                        arrayList16.isEmpty();
                    }
                    if (arrayList7.isEmpty()) {
                        i5 = 1;
                        str3 = null;
                        str4 = null;
                    } else {
                        if (i4 == 0) {
                            str3 = null;
                            str6 = xo6.M0(2131743442, null);
                        } else {
                            str3 = null;
                            str6 = null;
                        }
                        i5 = 1;
                        i4 = ax2.l(1, i4, arrayList7);
                        str4 = str6;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (i4 == 0) {
                            str4 = xo6.M0(2131748746, str3);
                        }
                        i4 = ax2.l(i5, i4, arrayList15);
                    }
                    if (str4 == null) {
                        int i15 = i4 - (size8 + size9);
                        if (i15 < 0 || i15 >= size10) {
                            int i16 = i15 - size10;
                            if (i16 < 0 || i16 >= size12) {
                                vh5Var = vh5Var2;
                                r72 = null;
                                if (this.Y == null || i14 <= 0 || i16 - size12 > 1) {
                                    this.J0 = i16;
                                    SpannableStringBuilder H4 = H(this.c);
                                    b2 = 1;
                                    Runnable runnable3 = new Runnable(this) { // from class: sr3
                                        public final /* synthetic */ es3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (b2) {
                                                case 0:
                                                    es3 es3Var = this.b;
                                                    boolean z12 = es3Var.L0;
                                                    es3Var.L0 = !z12;
                                                    vh5Var.setRightText(xo6.M0(!z12 ? 2131744892 : 2131744893, null));
                                                    es3Var.f();
                                                    break;
                                                default:
                                                    es3 es3Var2 = this.b;
                                                    gq3 gq3Var = es3Var2.v0;
                                                    vh5 vh5Var3 = vh5Var;
                                                    g76 K = g76.K(gq3Var, vh5Var3);
                                                    for (bs3 bs3Var : bs3.values()) {
                                                        boolean z13 = bs3Var.a == es3Var2.c.a;
                                                        K.h(new gi((Object) es3Var2, z13, (Object) vh5Var3, (Object) bs3Var, (byte) 15), xo6.M0(bs3Var.b, null), z13);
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
                                    str4 = xo6.M0(2131745315, null);
                                    spannableStringBuilder = H4;
                                    runnable = runnable3;
                                } else {
                                    TLRPC.Chat N03 = pq7.v1(i8).N0(Long.valueOf(-this.Y.a()));
                                    if (N03 == null) {
                                        str5 = "null";
                                        c = 0;
                                    } else if (N03.monoforum) {
                                        c = 0;
                                        str5 = px4.i(i8, N03, false);
                                    } else {
                                        c = 0;
                                        str5 = N03.title;
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str5;
                                    str4 = xo6.a0(null, null, 2131745303, objArr);
                                }
                            } else {
                                r72 = null;
                                str4 = xo6.M0(2131749191, null);
                                if (xr3Var.e.size() > 3) {
                                    vh5Var = vh5Var2;
                                    z10 = this.K0;
                                    spannableStringBuilder = null;
                                    obj2 = new u27((Object) this, (Object) arrayList13, i, (Object) vh5Var, (byte) 20);
                                    b2 = 1;
                                    r0 = obj2;
                                } else {
                                    vh5Var = vh5Var2;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder4 = r72;
                            spannableStringBuilder = spannableStringBuilder4;
                            z10 = false;
                            obj2 = spannableStringBuilder4;
                            b2 = 1;
                            r0 = obj2;
                        } else {
                            str4 = xo6.M0(2131746845, null);
                            if (arrayList14.size() > 3) {
                                z10 = this.L0;
                                final byte b7 = 0;
                                Runnable runnable4 = new Runnable(this) { // from class: sr3
                                    public final /* synthetic */ es3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (b7) {
                                            case 0:
                                                es3 es3Var = this.b;
                                                boolean z12 = es3Var.L0;
                                                es3Var.L0 = !z12;
                                                vh5Var2.setRightText(xo6.M0(!z12 ? 2131744892 : 2131744893, null));
                                                es3Var.f();
                                                break;
                                            default:
                                                es3 es3Var2 = this.b;
                                                gq3 gq3Var = es3Var2.v0;
                                                vh5 vh5Var3 = vh5Var2;
                                                g76 K = g76.K(gq3Var, vh5Var3);
                                                for (bs3 bs3Var : bs3.values()) {
                                                    boolean z13 = bs3Var.a == es3Var2.c.a;
                                                    K.h(new gi((Object) es3Var2, z13, (Object) vh5Var3, (Object) bs3Var, (byte) 15), xo6.M0(bs3Var.b, null), z13);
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
                                vh5Var = vh5Var2;
                                runnable2 = runnable4;
                                spannableStringBuilder = null;
                            } else {
                                vh5Var = vh5Var2;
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
                                vh5Var.b(str4, xo6.M0(z10 ? 2131744892 : 2131744893, r72), new qr3(r0, (byte) 0));
                                vh5Var.setRightTextMargin(16);
                                break;
                            } else {
                                vh5Var.b(str4, spannableStringBuilder, new qr3(r0, b2));
                                vh5Var.setRightTextMargin(6);
                                break;
                            }
                        } else {
                            vh5Var.setText(str4);
                            break;
                        }
                    } else {
                        vh5Var = vh5Var2;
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
                cm3 cm3Var = (cm3) view;
                n9c.h(l8c.X5, null, cm3Var);
                cm3Var.v2 = i6 != b() - 1;
                fi7 fi7Var = (fi7) I(i6);
                cm3Var.R = arrayList3.contains(fi7Var);
                if (fi7Var != null) {
                    cm3Var.b0(fi7.E0(fi7Var.k), fi7Var, fi7Var.k.date, false, false);
                    break;
                } else {
                    cm3Var.b0(0L, null, 0, false, false);
                    break;
                }
            case 3:
                ((zic) view).setTopic((TLRPC.TL_forumTopic) I(i6));
                break;
            case 5:
                ir5 ir5Var = (ir5) view;
                n9c.h(l8c.X5, null, ir5Var);
                ir5Var.setText((CharSequence) arrayList4.get(i6 - 1));
                ir5Var.setNeedDivider(i6 != arrayList4.size());
                break;
            case 6:
                ((zr3) ((uo9) view).getAdapter()).f();
                break;
            case 7:
                String str9 = (String) I(i6);
                c5c c5cVar = (c5c) view;
                c5cVar.g(-1, l8c.i6);
                c5cVar.k(xo6.a0("AddContactByPhone", null, 2131754445, ao8.g().f("+" + str9)), false);
                break;
            case 8:
                tc9 tc9Var2 = (tc9) view;
                g03 g03Var = (g03) I(i6);
                tc9Var2.v(g03Var, null, j03.m(0, g03Var.i, g03Var.j), xyb.j(new StringBuilder("+"), (String) g03Var.g.get(0), ao8.g()), false, false);
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 5;
        int i2 = this.l0;
        boolean z = true;
        h8c h8cVar = null;
        Activity activity = this.e;
        switch (i) {
            case 0:
                tc9 tc9Var = new tc9(activity, null);
                tc9Var.p0 = i2 == 3;
                view = tc9Var;
                break;
            case 1:
                view = new vh5(activity, null);
                break;
            case 2:
            case 9:
                view = new yr3(false ? 1 : 0, activity, z);
                break;
            case 3:
                view = new zic(activity);
                break;
            case 4:
                pt4 pt4Var = new pt4(activity, null);
                pt4Var.setViewType(1);
                pt4Var.setIsSingleCell(true);
                view = pt4Var;
                break;
            case 5:
                ir5 ir5Var = new ir5(activity);
                ir5Var.setGravity(16);
                ir5Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                ir5Var.setTextSize(1, 17.0f);
                n9c.X(ir5Var, l8c.A6, null);
                view = ir5Var;
                break;
            case 6:
                b9c b9cVar = new b9c(activity, h8cVar, (byte) 6);
                n9c.l(b9cVar, 20, l8c.c6, null);
                b9cVar.setTag(9);
                b9cVar.setItemAnimator(null);
                b9cVar.setLayoutAnimation(null);
                au auVar = new au(b);
                auVar.i1(0);
                b9cVar.setLayoutManager(auVar);
                b9cVar.setAdapter(new zr3(this.w0, null, this.e, false, i2 == 3));
                b9cVar.setOnItemClickListener(new t(this, (byte) 22));
                b9cVar.setOnItemLongClickListener(new wr3(this));
                this.o0 = b9cVar;
                view = b9cVar;
                break;
            case 7:
            default:
                view = new c5c(16, activity, false);
                break;
            case 8:
                view = new tc9(activity, null);
                break;
            case 10:
                kg3 kg3Var = new kg3(this, (byte) 17);
                z8c z8cVar = new z8c(activity, (byte) 4);
                z8cVar.setOrientation(1);
                yg0 yg0Var = new yg0(activity);
                yg0Var.setImageDrawable(new vj9(R.raw.utyan_empty, cn.M(120.0f), cn.M(120.0f)));
                z8cVar.addView(yg0Var, mgf.t(j38.E1, j38.E1, 1, 0, 27, 0, 0));
                TextView textView = new TextView(activity);
                textView.setTextSize(1, 17.0f);
                int i3 = l8c.A6;
                n9c.X(textView, i3, null);
                textView.setTypeface(cn.o());
                textView.setText(xo6.M0(2131745308, null));
                textView.setGravity(17);
                z8cVar.addView(textView, mgf.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView2 = new TextView(activity);
                z8cVar.b = textView2;
                textView2.setTextSize(1, 14.0f);
                n9c.X(textView2, i3, null);
                textView2.setText(xo6.a0(null, null, 2131745309, ""));
                textView2.setGravity(17);
                z8cVar.addView(textView2, mgf.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView3 = new TextView(activity);
                textView3.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
                ax2.q(14.0f, 1, 2131745310, textView3, null);
                int i4 = l8c.xi;
                n9c.X(textView3, i4, null);
                int q1 = l8c.q1(0.15f, l8c.v0(null, i4, false));
                l4a h0 = l8c.h0(6, 6, 6, 6, 0, q1, q1);
                j9c K = n9c.K(0.15f, i4);
                textView3.setBackground(h0);
                n9c.j(textView3, h0, null, K, null);
                textView3.setOnClickListener(new xk3(kg3Var, b));
                z8cVar.addView(textView3, mgf.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = z8cVar;
                textView2.setText(xo6.a0(null, null, 2131745309, this.d0));
                view = z8cVar;
                break;
        }
        if (i == 5) {
            view.setLayoutParams(new hp9(-1, cn.M(86.0f)));
        } else {
            view.setLayoutParams(new hp9(-1, -2));
        }
        return new eo9(view);
    }
}
