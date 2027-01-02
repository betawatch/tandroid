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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uw9 extends z79 {
    public String A0;
    public xj6 B0;
    public final ArrayList C0;
    public boolean D0;
    public hh4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public rve I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public final /* synthetic */ dk3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ mj3 O0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public ki3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public ol3 f;
    public String f0;
    public int g0;
    public ol3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final wb3 m0;
    public final ul3 n0;
    public tve o0;
    public final long p0;
    public ce7 r;
    public long r0;
    public View s0;
    public fe3 t0;
    public ArrayList u0;
    public final dk3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public yl3 c = yl3.d;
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
    public uw9(mj3 mj3Var, Activity activity, dk3 dk3Var, int i, int i2, wb3 wb3Var, boolean z, dk3 dk3Var2, Activity activity2) {
        this.O0 = mj3Var;
        this.M0 = dk3Var2;
        this.N0 = activity2;
        int i3 = yhf.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new xj6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = wb3Var;
        this.v0 = dk3Var;
        ul3 ul3Var = new ul3(this);
        this.n0 = ul3Var;
        ul3Var.a = new ya3((Object) this, (byte) 3);
        ul3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = yhf.h(i3).e();
        if (i2 != 15) {
            hg7.c0(i3).a.b(new nu(i3, i2, (Object) new tl3(this), (byte) 5));
        }
        ut6.e0(i3).Q0(true);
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

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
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
                am3 am3Var = (am3) arrayList2.remove(0);
                this.x0.remove(am3Var);
                arrayList.remove(am3Var);
                this.B0.l(am3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(am3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(am3Var.c);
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
            hg7.c0(i).a.b(new fe3(this, sb, (byte) 12));
        } else {
            hg7.c0(i).a.b(new hx0(i, (byte) 4));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof w8d;
        dk3 dk3Var = this.v0;
        if (z) {
            return ((w8d) obj).bot ? dk3Var.F2 : dk3Var.E2;
        }
        if (!(obj instanceof jlb)) {
            return false;
        }
        jlb jlbVar = (jlb) obj;
        return lc2.T(jlbVar) ? dk3Var.D2 : lc2.n0(jlbVar) ? dk3Var.A2 || dk3Var.B2 : dk3Var.A2 || dk3Var.C2;
    }

    public final void G(String str) {
        ki3 ki3Var;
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
                ki3 ki3Var2 = this.Y;
                if ((ki3Var2 == null || ki3Var2.a() != ((am3) this.x0.get(i)).c) && F(((am3) this.x0.get(i)).a)) {
                    arrayList2.add((am3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            am3 am3Var = (am3) this.x0.get(i2);
            if (am3Var != null && am3Var.a != null && (((ki3Var = this.Y) == null || ki3Var.a() != am3Var.c) && F(((am3) this.x0.get(i2)).a))) {
                TLObject tLObject = am3Var.a;
                if (tLObject instanceof jlb) {
                    jlb jlbVar = (jlb) tLObject;
                    str2 = jlbVar.monoforum ? dp4.i(this.w0, jlbVar, false) : jlbVar.title;
                    str3 = ((jlb) am3Var.a).username;
                } else if (tLObject instanceof w8d) {
                    str2 = hif.r((w8d) tLObject);
                    str3 = ((w8d) am3Var.a).username;
                } else if (tLObject instanceof hnb) {
                    str2 = ((hnb) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(am3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(yl3 yl3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(yl3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new jm2(R.drawable.arrows_select, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    public final Object I(int i) {
        int i2;
        int i3;
        jlb O0;
        int i4;
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (i > 0 && i - 1 < arrayList.size()) {
                return arrayList.get(i4);
            }
            i = sr2.l(1, i, arrayList);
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
                TLObject tLObject = ((am3) arrayList3.get(i3)).a;
                boolean z = tLObject instanceof w8d;
                int i5 = this.w0;
                if (!z) {
                    return (!(tLObject instanceof jlb) || (O0 = rd7.w1(i5).O0(Long.valueOf(((jlb) tLObject).id))) == null) ? tLObject : O0;
                }
                w8d b2 = rd7.w1(i5).b2(Long.valueOf(((w8d) tLObject).id));
                return b2 != null ? b2 : tLObject;
            }
            i -= J();
        }
        ArrayList arrayList4 = this.J;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = sr2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = sr2.l(1, i, arrayList5);
        }
        ul3 ul3Var = this.n0;
        ArrayList arrayList6 = ul3Var.e;
        ArrayList arrayList7 = ul3Var.d;
        ArrayList arrayList8 = ul3Var.j;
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
        if (this.R || ut6.e0(this.w0).m1.isEmpty()) {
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
                i = sr2.l(1, i, arrayList);
            }
            if (O()) {
                ?? L = L();
                ArrayList arrayList2 = this.R ? this.z0 : this.y0;
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList2.size()) {
                    i -= J();
                }
            }
            ul3 ul3Var = this.n0;
            ArrayList arrayList3 = ul3Var.e;
            ArrayList arrayList4 = ul3Var.d;
            int size = this.s.size();
            int size2 = arrayList4.size();
            int size3 = ul3Var.j.size();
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
                    if (this.c != yl3.d || this.d) {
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
            ki3 ki3Var = this.Y;
            if (ki3Var == null || ki3Var.a() == 0 || this.b0) {
                V(this.k0, this.d0);
            } else {
                U(this.k0, this.d0);
            }
        }
    }

    public final void Q(long j, TLObject tLObject) {
        am3 am3Var = (am3) this.B0.f(j);
        if (am3Var == null) {
            am3Var = new am3();
            this.B0.k(j, am3Var);
        } else {
            this.x0.remove(am3Var);
        }
        this.x0.add(0, am3Var);
        am3Var.c = j;
        am3Var.a = tLObject;
        am3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str = this.Q;
        G(str != null ? str.trim() : null);
        f();
        int i = this.w0;
        hg7.c0(i).a.b(new sn0(i, j, (byte) 2));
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
    /* JADX WARN: Removed duplicated region for block: B:105:0x0229  */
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
        ol3 ol3Var = this.h;
        if (ol3Var != null) {
            pm.r(ol3Var);
            this.h = null;
        }
        ce7 ce7Var = this.r;
        if (ce7Var != null) {
            pm.r(ce7Var);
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
            if (trim == null || trim.length() < 4 || (yhf.h(this.w0).p() && rd7.w1(this.w0).N2())) {
                this.V = null;
            } else {
                j5e j5eVar = new j5e();
                this.V = trim;
                j5eVar.q = trim;
                this.W = ConnectionsManager.getInstance(this.w0).sendRequest(j5eVar, new jg(this, (byte) 19));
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
                ul3 ul3Var = this.n0;
                boolean z = i2 != 11;
                boolean z2 = z;
                boolean z3 = i2 == 2 || i2 == 11;
                boolean z4 = i2 == 0;
                ki3 ki3Var = this.Y;
                ul3Var.h(null, true, true, z, z2, z3, 0L, z4, 0, 0, ki3Var != null ? ki3Var.a() : 0L, null);
            }
            this.R = false;
            this.h0 = 0;
            this.H0 = 0;
            this.K0 = true;
            this.L0 = true;
            ki3 ki3Var2 = this.Y;
            if (ki3Var2 != null) {
                ki3Var2.e(false, true);
            }
            if (this.l0 != 15) {
                W(null);
                V(0, null);
                U(0, null);
            }
            f();
            this.C0.clear();
            this.D0 = false;
            hh4 hh4Var = this.E0;
            if (hh4Var != null) {
                ((oh3) hh4Var).h(false, null, this.C0, false);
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
            ul3 ul3Var2 = this.n0;
            if (ul3Var2.s) {
                this.M.clear();
                this.N.clear();
                ArrayList arrayList = this.n0.q;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    this.N.add(((hv9) arrayList.get(i3)).a);
                }
                this.K0 = true;
                this.L0 = true;
                this.H0 = 0;
                f();
                ki3 ki3Var3 = this.Y;
                if (ki3Var3 != null) {
                    ki3Var3.e(false, false);
                }
            } else {
                hg7.c0(ul3Var2.m).a.b(new gv9(ul3Var2, b));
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
        ki3 ki3Var4 = this.Y;
        if (ki3Var4 != null) {
            ki3Var4.e(true, false);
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
                kp3 kp3Var = Utilities.g;
                ol3 ol3Var2 = new ol3(this, trim, i4, str, (byte) 2);
                this.f = ol3Var2;
                kp3Var.c(ol3Var2, 300L);
                if (str2 == null) {
                    this.H0++;
                    ce7 ce7Var2 = new ce7((Object) this, i4, (Object) str2, (byte) 20);
                    this.r = ce7Var2;
                    pm.i3(ce7Var2, 300L);
                    return;
                }
                return;
            }
        }
        str2 = null;
        kp3 kp3Var2 = Utilities.g;
        ol3 ol3Var22 = new ol3(this, trim, i4, str, (byte) 2);
        this.f = ol3Var22;
        kp3Var2.c(ol3Var22, 300L);
        if (str2 == null) {
        }
    }

    public final void U(int i, String str) {
        ki3 ki3Var = this.Y;
        if (ki3Var == null || ki3Var.a() == 0 || this.Z == 0) {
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
            ree reeVar = new ree();
            reeVar.limit = 20;
            reeVar.q = str;
            reeVar.filter = new jhc((byte) 2);
            reeVar.peer = rd7.w1(i3).n1(a);
            if (str.equals(this.d0) && !arrayList.isEmpty()) {
                reeVar.add_offset = arrayList.size();
            }
            this.d0 = str;
            int i4 = 1 + this.X;
            this.X = i4;
            this.U = ConnectionsManager.getInstance(i3).sendRequest(reeVar, new pl3(this, str, i4, i, reeVar, (byte) 0), 2);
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
                ki3 ki3Var = this.Y;
                if (ki3Var != null) {
                    ki3Var.e(i4 > 0, true);
                    this.Y.c();
                    return;
                }
                return;
            }
            uee ueeVar = new uee();
            byte b = this.c.a;
            ueeVar.broadcasts_only = (b & 2) != 0;
            ueeVar.groups_only = (b & 4) != 0;
            ueeVar.users_only = (b & 8) != 0;
            ueeVar.limit = 20;
            ueeVar.q = str;
            ueeVar.filter = new jhc((byte) 2);
            ueeVar.flags |= 1;
            ueeVar.folder_id = this.G0 ? 1 : 0;
            if (!str.equals(this.d0)) {
                this.d = false;
            }
            if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                n57 n57Var = (n57) b50.g(1, arrayList);
                ueeVar.offset_id = n57Var.j1();
                ueeVar.offset_rate = this.g0;
                ueeVar.offset_peer = rd7.w1(i3).n1(n57.G1(n57Var.k.peer_id));
            } else {
                ueeVar.offset_rate = 0;
                ueeVar.offset_id = 0;
                ueeVar.offset_peer = new z2c();
            }
            this.d0 = str;
            this.e0 = this.c.a;
            int i5 = this.T + 1;
            this.T = i5;
            this.S = ConnectionsManager.getInstance(i3).sendRequest(ueeVar, new pl3(this, str, i5, i, ueeVar, (byte) 1), 2);
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.J;
        arrayList.clear();
        ki3 ki3Var = this.Y;
        if (ki3Var == null || ki3Var.a() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList m = rd7.w1(this.w0).m4.m(-this.Y.a());
            String trim = str.trim();
            for (int i = 0; i < m.size(); i++) {
                if (m.get(i) != null && ((xvb) m.get(i)).title.toLowerCase().contains(trim)) {
                    arrayList.add((xvb) m.get(i));
                    ((xvb) m.get(i)).searchQuery = trim;
                }
            }
        }
        f();
    }

    @Override // d89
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
        ul3 ul3Var = this.n0;
        int size3 = ul3Var.d.size();
        int i = size + size2 + size3;
        int size4 = ul3Var.e.size();
        if (size4 > 3 && this.K0) {
            size4 = 3;
        }
        int size5 = this.O.size() + size4;
        int size6 = ul3Var.j.size();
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
        if ((this.c != yl3.d || this.d) && arrayList6.isEmpty()) {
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

    @Override // d89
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
    @Override // d89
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
                    i = sr2.l(1, i, arrayList2);
                }
            }
            ArrayList arrayList3 = this.I;
            if (!arrayList3.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList3.size()) {
                        return 8;
                    }
                    i = sr2.l(1, i, arrayList3);
                }
            }
            ul3 ul3Var = this.n0;
            ArrayList arrayList4 = ul3Var.e;
            int size = this.s.size();
            int size2 = ul3Var.d.size();
            if (size + size2 > 0 && (J() > 0 || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            int size3 = ul3Var.j.size();
            if (size3 > 3 && this.L0) {
                size3 = 3;
            }
            int size4 = arrayList4.size();
            int i4 = (size4 <= 3 || !this.K0) ? size4 : 3;
            ArrayList arrayList5 = this.O;
            int size5 = (arrayList5.isEmpty() && arrayList4.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            ArrayList arrayList6 = this.M;
            int size6 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
            yl3 yl3Var = this.c;
            yl3 yl3Var2 = yl3.d;
            if ((yl3Var != yl3Var2 || this.d) && arrayList6.isEmpty()) {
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
                                    return (this.c == yl3Var2 || !arrayList6.isEmpty()) ? 2 : 10;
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

    @Override // d89
    public final void f() {
        b78 b78Var;
        int i = this.F0;
        super.f();
        mj3 mj3Var = this.O0;
        if (!mj3Var.O0 && (b78Var = mj3Var.e0) != null) {
            b78Var.B0(0);
            mj3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        mj3Var.f0.e(false, false);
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
    /* JADX WARN: Type inference failed for: r7v13, types: [jlb] */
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        long j;
        boolean z;
        boolean z2;
        ArrayList<wad> arrayList;
        w8d w8dVar;
        jlb jlbVar;
        String str;
        ?? r7;
        eub eubVar;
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
        bwc bwcVar;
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
        jlb jlbVar2;
        String p;
        ArrayList<wad> arrayList2;
        int i4;
        int i5;
        String str3;
        String str4;
        final u85 u85Var;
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
        int i7 = z89Var.f;
        View view = z89Var.a;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = this.N;
        ArrayList arrayList5 = this.O;
        ArrayList arrayList6 = this.y;
        int i8 = this.w0;
        ArrayList arrayList7 = this.J;
        ul3 ul3Var = this.n0;
        final byte b3 = 1;
        switch (i7) {
            case 0:
                ww8 ww8Var = (ww8) view;
                fwe.h(eve.X5, null, ww8Var);
                long dialogId = ww8Var.getDialogId();
                boolean N = N(i6);
                Object I = I(i6);
                boolean z11 = I instanceof bwc;
                if (z11) {
                    bwc bwcVar2 = (bwc) I;
                    HashSet hashSet = this.P;
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z9 = N;
                            if (!Arrays.equals((byte[]) it.next(), bwcVar2.random_id)) {
                                N = z9;
                            }
                        } else {
                            z9 = N;
                            hashSet.add(bwcVar2.random_id);
                            sge sgeVar = new sge();
                            sgeVar.random_id = bwcVar2.random_id;
                            ConnectionsManager.getInstance(i8).sendRequest(sgeVar, null);
                        }
                    }
                    j = dialogId;
                    long n = pth.n(bwcVar2.peer);
                    if (n >= 0) {
                        w8dVar = rd7.w1(i8).b2(Long.valueOf(n));
                        if (w8dVar != null) {
                            ArrayList<wad> arrayList8 = w8dVar.usernames;
                            p = pth.p(this.f0, w8dVar);
                            arrayList2 = arrayList8;
                            jlbVar2 = null;
                            String str7 = p;
                            jlbVar = jlbVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str7;
                            z2 = z9;
                        } else {
                            jlbVar2 = null;
                            arrayList2 = null;
                            p = null;
                            String str72 = p;
                            jlbVar = jlbVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str72;
                            z2 = z9;
                        }
                    } else {
                        jlb O0 = rd7.w1(i8).O0(Long.valueOf(-n));
                        if (O0 != null) {
                            ArrayList<wad> arrayList9 = O0.usernames;
                            p = pth.p(this.f0, O0);
                            arrayList2 = arrayList9;
                            jlbVar2 = O0;
                            w8dVar = null;
                            String str722 = p;
                            jlbVar = jlbVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str722;
                            z2 = z9;
                        } else {
                            jlbVar2 = O0;
                            w8dVar = null;
                            arrayList2 = null;
                            p = null;
                            String str7222 = p;
                            jlbVar = jlbVar2;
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
                        i6 = sr2.l(1, i6, arrayList6);
                    }
                    if (O()) {
                        if (i6 < J()) {
                            ww8Var.P = i6 != J() + (-1);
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
                        i6 = sr2.l(1, i6, arrayList7);
                    }
                    ArrayList arrayList10 = ul3Var.e;
                    int i9 = i6;
                    ArrayList arrayList11 = ul3Var.j;
                    int size3 = this.s.size();
                    int size4 = ul3Var.d.size();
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
                        ww8Var.P = (i2 == (b() - J()) + (-1) || i2 == ((size3 + i11) + size4) + (-1) || i2 == (((size3 + size5) + size) + size4) + (-1)) ? false : true;
                    }
                    if (i2 >= 0 || i2 >= this.s.size() || w8dVar != null) {
                        charSequence = null;
                    } else {
                        charSequence = (CharSequence) this.K.get(i2);
                        String p2 = hif.p(w8dVar);
                        if (charSequence == null || w8dVar == null || p2 == null || !charSequence.toString().startsWith("@".concat(p2))) {
                            charSequence2 = charSequence;
                            charSequence = null;
                            if (charSequence == null) {
                                String str8 = z4 ? this.A0 : ul3Var.c;
                                if (!TextUtils.isEmpty(str8)) {
                                    String m = w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : r7 != 0 ? r7.monoforum ? dp4.i(i8, r7, false) : r7.title : null;
                                    if (m == null || (C1 = pm.C1(m, str8)) == -1) {
                                        charSequence3 = charSequence;
                                        charSequence2 = charSequence2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                                        charSequence3 = charSequence;
                                        spannableStringBuilder2.setSpan(new to4(eve.k6, null), C1, str8.length() + C1, 33);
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
                                                wad wadVar = arrayList.get(i12);
                                                i12++;
                                                wad wadVar2 = wadVar;
                                                obj = I;
                                                if (wadVar2.active && wadVar2.username.startsWith(substring)) {
                                                    str2 = wadVar2.username;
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
                                                    wad wadVar3 = arrayList.get(i13);
                                                    i13++;
                                                    wad wadVar4 = wadVar3;
                                                    ArrayList<wad> arrayList12 = arrayList;
                                                    if (wadVar4.active && wadVar4.username.contains(substring)) {
                                                        str2 = wadVar4.username;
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
                                    if (str != null && (w8dVar == null || z2)) {
                                        if (str8.startsWith("@")) {
                                            str8 = str8.substring(1);
                                        }
                                        try {
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                            spannableStringBuilder3.append((CharSequence) "@");
                                            spannableStringBuilder3.append((CharSequence) str);
                                            int C12 = pm.C1(str, str8);
                                            if (C12 != -1) {
                                                int length = str8.length();
                                                if (C12 == 0) {
                                                    length++;
                                                } else {
                                                    C12++;
                                                }
                                                spannableStringBuilder3.setSpan(new to4(eve.k6, null), C12, length + C12, 33);
                                            }
                                            charSequence3 = spannableStringBuilder3;
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                            charSequence3 = str;
                                        }
                                    }
                                    ww8Var.u(false, false);
                                    if (w8dVar == null && w8dVar.id == this.p0 && this.l0 != 16) {
                                        bwcVar = null;
                                        charSequence4 = null;
                                        z6 = true;
                                        charSequence5 = md6.M0(2131745430, null);
                                    } else {
                                        bwcVar = null;
                                        charSequence4 = charSequence3;
                                        z6 = false;
                                        charSequence5 = charSequence2;
                                    }
                                    CharSequence charSequence7 = charSequence5;
                                    if (r7 != 0 || r7.participants_count == 0) {
                                        if (w8dVar != null && w8dVar.bot && (i3 = w8dVar.bot_active_users) != 0) {
                                            String H = md6.H(' ', "BotUsersShort", i3);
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
                                        String H2 = (!lc2.T(r7) || r7.megagroup) ? md6.H(' ', "Members", r7.participants_count) : md6.H(' ', "Subscribers", r7.participants_count);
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
                                    ik3 ik3Var = new ik3(this, b);
                                    ww8Var.F0 = z4;
                                    ww8Var.G0 = ik3Var;
                                    ww8Var.setOnSponsoredOptionsClick(new i82(this, (byte) 21));
                                    ww8Var.setAd(z5 ? (bwc) obj : bwcVar);
                                    ww8Var.v(w8dVar != null ? w8dVar : r7, eubVar, charSequence7, charSequence6, true, z6);
                                    ww8Var.u(this.Y.a.N2.contains(Long.valueOf(ww8Var.getDialogId())), j == ww8Var.getDialogId() ? z7 : z8);
                                    break;
                                }
                            }
                            charSequence3 = charSequence;
                            obj = I;
                            ww8Var.u(false, false);
                            if (w8dVar == null) {
                            }
                            bwcVar = null;
                            charSequence4 = charSequence3;
                            z6 = false;
                            charSequence5 = charSequence2;
                            CharSequence charSequence72 = charSequence5;
                            if (r7 != 0) {
                            }
                            if (w8dVar != null) {
                                String H3 = md6.H(' ', "BotUsersShort", i3);
                                if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                }
                            }
                            b = 2;
                            z7 = true;
                            z8 = false;
                            charSequence6 = charSequence4;
                            ik3 ik3Var2 = new ik3(this, b);
                            ww8Var.F0 = z4;
                            ww8Var.G0 = ik3Var2;
                            ww8Var.setOnSponsoredOptionsClick(new i82(this, (byte) 21));
                            ww8Var.setAd(z5 ? (bwc) obj : bwcVar);
                            ww8Var.v(w8dVar != null ? w8dVar : r7, eubVar, charSequence72, charSequence6, true, z6);
                            ww8Var.u(this.Y.a.N2.contains(Long.valueOf(ww8Var.getDialogId())), j == ww8Var.getDialogId() ? z7 : z8);
                        }
                    }
                    charSequence2 = null;
                    if (charSequence == null) {
                    }
                    charSequence3 = charSequence;
                    obj = I;
                    ww8Var.u(false, false);
                    if (w8dVar == null) {
                    }
                    bwcVar = null;
                    charSequence4 = charSequence3;
                    z6 = false;
                    charSequence5 = charSequence2;
                    CharSequence charSequence722 = charSequence5;
                    if (r7 != 0) {
                    }
                    if (w8dVar != null) {
                    }
                    b = 2;
                    z7 = true;
                    z8 = false;
                    charSequence6 = charSequence4;
                    ik3 ik3Var22 = new ik3(this, b);
                    ww8Var.F0 = z4;
                    ww8Var.G0 = ik3Var22;
                    ww8Var.setOnSponsoredOptionsClick(new i82(this, (byte) 21));
                    ww8Var.setAd(z5 ? (bwc) obj : bwcVar);
                    ww8Var.v(w8dVar != null ? w8dVar : r7, eubVar, charSequence722, charSequence6, true, z6);
                    ww8Var.u(this.Y.a.N2.contains(Long.valueOf(ww8Var.getDialogId())), j == ww8Var.getDialogId() ? z7 : z8);
                } else {
                    j = dialogId;
                    if (I instanceof w8d) {
                        w8dVar = (w8d) I;
                        arrayList = w8dVar.usernames;
                        str = pth.p(this.f0, w8dVar);
                        z = z11;
                        z2 = N;
                        jlbVar = null;
                    } else {
                        if (I instanceof jlb) {
                            jlb jlbVar3 = (jlb) I;
                            z = z11;
                            jlb O02 = rd7.w1(i8).O0(Long.valueOf(jlbVar3.id));
                            if (O02 != null) {
                                jlbVar3 = O02;
                            }
                            arrayList = jlbVar3.usernames;
                            str = pth.p(this.f0, jlbVar3);
                            z2 = N;
                            eubVar = null;
                            r7 = jlbVar3;
                            w8dVar = null;
                        } else {
                            z = z11;
                            if (I instanceof eub) {
                                eub c1 = rd7.w1(i8).c1(Integer.valueOf(((eub) I).id));
                                z2 = N;
                                r7 = 0;
                                str = null;
                                eubVar = c1;
                                w8dVar = rd7.w1(i8).b2(Long.valueOf(c1.user_id));
                                arrayList = null;
                            } else {
                                z2 = N;
                                arrayList = null;
                                w8dVar = null;
                                jlbVar = null;
                                str = null;
                            }
                        }
                        if (arrayList6.isEmpty()) {
                        }
                        if (O()) {
                        }
                        if (arrayList7.isEmpty()) {
                        }
                        ArrayList arrayList102 = ul3Var.e;
                        int i92 = i6;
                        ArrayList arrayList112 = ul3Var.j;
                        int size32 = this.s.size();
                        int size42 = ul3Var.d.size();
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
                        ww8Var.u(false, false);
                        if (w8dVar == null) {
                        }
                        bwcVar = null;
                        charSequence4 = charSequence3;
                        z6 = false;
                        charSequence5 = charSequence2;
                        CharSequence charSequence7222 = charSequence5;
                        if (r7 != 0) {
                        }
                        if (w8dVar != null) {
                        }
                        b = 2;
                        z7 = true;
                        z8 = false;
                        charSequence6 = charSequence4;
                        ik3 ik3Var222 = new ik3(this, b);
                        ww8Var.F0 = z4;
                        ww8Var.G0 = ik3Var222;
                        ww8Var.setOnSponsoredOptionsClick(new i82(this, (byte) 21));
                        ww8Var.setAd(z5 ? (bwc) obj : bwcVar);
                        ww8Var.v(w8dVar != null ? w8dVar : r7, eubVar, charSequence7222, charSequence6, true, z6);
                        ww8Var.u(this.Y.a.N2.contains(Long.valueOf(ww8Var.getDialogId())), j == ww8Var.getDialogId() ? z7 : z8);
                    }
                }
                eubVar = null;
                r7 = jlbVar;
                if (arrayList6.isEmpty()) {
                }
                if (O()) {
                }
                if (arrayList7.isEmpty()) {
                }
                ArrayList arrayList1022 = ul3Var.e;
                int i922 = i6;
                ArrayList arrayList1122 = ul3Var.j;
                int size322 = this.s.size();
                int size422 = ul3Var.d.size();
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
                ww8Var.u(false, false);
                if (w8dVar == null) {
                }
                bwcVar = null;
                charSequence4 = charSequence3;
                z6 = false;
                charSequence5 = charSequence2;
                CharSequence charSequence72222 = charSequence5;
                if (r7 != 0) {
                }
                if (w8dVar != null) {
                }
                b = 2;
                z7 = true;
                z8 = false;
                charSequence6 = charSequence4;
                ik3 ik3Var2222 = new ik3(this, b);
                ww8Var.F0 = z4;
                ww8Var.G0 = ik3Var2222;
                ww8Var.setOnSponsoredOptionsClick(new i82(this, (byte) 21));
                ww8Var.setAd(z5 ? (bwc) obj : bwcVar);
                ww8Var.v(w8dVar != null ? w8dVar : r7, eubVar, charSequence72222, charSequence6, true, z6);
                ww8Var.u(this.Y.a.N2.contains(Long.valueOf(ww8Var.getDialogId())), j == ww8Var.getDialogId() ? z7 : z8);
                break;
            case 1:
                final u85 u85Var2 = (u85) view;
                if (!arrayList4.isEmpty()) {
                    String M0 = md6.M0(2131748983, null);
                    String M02 = md6.M0(2131752022, null);
                    final byte b4 = r6 ? (byte) 1 : (byte) 0;
                    u85Var2.b(M0, M02, new View.OnClickListener(this) { // from class: ml3
                        public final /* synthetic */ uw9 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b4;
                            uw9 uw9Var = this.b;
                            switch (b5) {
                                case 0:
                                    ki3 ki3Var = uw9Var.Y;
                                    if (ki3Var != null) {
                                        ki3Var.b();
                                        break;
                                    }
                                    break;
                                case 1:
                                    mj3 mj3Var = uw9Var.O0;
                                    sw9 sw9Var = mj3Var.B0;
                                    uw9 uw9Var2 = mj3Var.h0;
                                    String str9 = uw9Var2.H;
                                    ArrayList arrayList13 = uw9Var2.y;
                                    int i14 = uw9Var2.x;
                                    int i15 = uw9Var2.w;
                                    ArrayList arrayList14 = sw9Var.U;
                                    if (!TextUtils.equals(str9, sw9Var.e0)) {
                                        sw9Var.W();
                                        arrayList14.clear();
                                        arrayList14.addAll(arrayList13);
                                        sw9Var.c0 = i15;
                                        sw9Var.b0 = i15 > arrayList13.size();
                                        sw9Var.f0 = i14;
                                        sw9Var.e0 = str9;
                                        sw9Var.O(true);
                                    }
                                    mj3Var.w0 = true;
                                    mj3Var.z0.g1(0, 0);
                                    mj3Var.S();
                                    irf irfVar = mj3Var.Q;
                                    if (irfVar != null && irfVar.getCurrentTabId() != 1) {
                                        mj3Var.Q.f(1, 1);
                                    }
                                    sw9Var.Z(mj3Var.Q0);
                                    break;
                                case 2:
                                    ki3 ki3Var2 = uw9Var.Y;
                                    if (ki3Var2 != null) {
                                        ki3Var2.b();
                                        break;
                                    }
                                    break;
                                default:
                                    ki3 ki3Var3 = uw9Var.Y;
                                    if (ki3Var3 != null) {
                                        ki3Var3.b();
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
                        u85Var2.b(md6.M0(2131746115, null), pm.J2(md6.M0(2131746117, null), false, pm.M(-2.0f), pm.M(1.0f)), new View.OnClickListener(this) { // from class: ml3
                            public final /* synthetic */ uw9 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b5 = b3;
                                uw9 uw9Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ki3 ki3Var = uw9Var.Y;
                                        if (ki3Var != null) {
                                            ki3Var.b();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        mj3 mj3Var = uw9Var.O0;
                                        sw9 sw9Var = mj3Var.B0;
                                        uw9 uw9Var2 = mj3Var.h0;
                                        String str9 = uw9Var2.H;
                                        ArrayList arrayList13 = uw9Var2.y;
                                        int i14 = uw9Var2.x;
                                        int i15 = uw9Var2.w;
                                        ArrayList arrayList14 = sw9Var.U;
                                        if (!TextUtils.equals(str9, sw9Var.e0)) {
                                            sw9Var.W();
                                            arrayList14.clear();
                                            arrayList14.addAll(arrayList13);
                                            sw9Var.c0 = i15;
                                            sw9Var.b0 = i15 > arrayList13.size();
                                            sw9Var.f0 = i14;
                                            sw9Var.e0 = str9;
                                            sw9Var.O(true);
                                        }
                                        mj3Var.w0 = true;
                                        mj3Var.z0.g1(0, 0);
                                        mj3Var.S();
                                        irf irfVar = mj3Var.Q;
                                        if (irfVar != null && irfVar.getCurrentTabId() != 1) {
                                            mj3Var.Q.f(1, 1);
                                        }
                                        sw9Var.Z(mj3Var.Q0);
                                        break;
                                    case 2:
                                        ki3 ki3Var2 = uw9Var.Y;
                                        if (ki3Var2 != null) {
                                            ki3Var2.b();
                                            break;
                                        }
                                        break;
                                    default:
                                        ki3 ki3Var3 = uw9Var.Y;
                                        if (ki3Var3 != null) {
                                            ki3Var3.b();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        i4 = sr2.l(1, i6, arrayList6);
                    }
                    ArrayList arrayList13 = ul3Var.e;
                    ArrayList arrayList14 = ul3Var.j;
                    boolean O = O();
                    ArrayList arrayList15 = this.I;
                    if (O || !arrayList7.isEmpty() || !arrayList15.isEmpty() || !arrayList6.isEmpty()) {
                        ?? L = L();
                        if (i4 >= L) {
                            if (i4 != L || !O()) {
                                if (i4 == J() + (arrayList7.isEmpty() ? 0 : arrayList7.size() + 1) + (arrayList15.isEmpty() ? 0 : arrayList15.size() + 1) && !this.s.isEmpty()) {
                                    u85Var2.setText(md6.M0(2131745352, null));
                                    break;
                                } else {
                                    i4 -= J();
                                }
                            } else if (!this.R) {
                                final byte b5 = 2;
                                u85Var2.b(md6.M0(2131745901, null), md6.M0(2131752022, null), new View.OnClickListener(this) { // from class: ml3
                                    public final /* synthetic */ uw9 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b5;
                                        uw9 uw9Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                ki3 ki3Var = uw9Var.Y;
                                                if (ki3Var != null) {
                                                    ki3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                mj3 mj3Var = uw9Var.O0;
                                                sw9 sw9Var = mj3Var.B0;
                                                uw9 uw9Var2 = mj3Var.h0;
                                                String str9 = uw9Var2.H;
                                                ArrayList arrayList132 = uw9Var2.y;
                                                int i14 = uw9Var2.x;
                                                int i15 = uw9Var2.w;
                                                ArrayList arrayList142 = sw9Var.U;
                                                if (!TextUtils.equals(str9, sw9Var.e0)) {
                                                    sw9Var.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    sw9Var.c0 = i15;
                                                    sw9Var.b0 = i15 > arrayList132.size();
                                                    sw9Var.f0 = i14;
                                                    sw9Var.e0 = str9;
                                                    sw9Var.O(true);
                                                }
                                                mj3Var.w0 = true;
                                                mj3Var.z0.g1(0, 0);
                                                mj3Var.S();
                                                irf irfVar = mj3Var.Q;
                                                if (irfVar != null && irfVar.getCurrentTabId() != 1) {
                                                    mj3Var.Q.f(1, 1);
                                                }
                                                sw9Var.Z(mj3Var.Q0);
                                                break;
                                            case 2:
                                                ki3 ki3Var2 = uw9Var.Y;
                                                if (ki3Var2 != null) {
                                                    ki3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                ki3 ki3Var3 = uw9Var.Y;
                                                if (ki3Var3 != null) {
                                                    ki3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                final byte b6 = 3;
                                u85Var2.b(md6.M0(2131745901, null), md6.M0(2131752024, null), new View.OnClickListener(this) { // from class: ml3
                                    public final /* synthetic */ uw9 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b6;
                                        uw9 uw9Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                ki3 ki3Var = uw9Var.Y;
                                                if (ki3Var != null) {
                                                    ki3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                mj3 mj3Var = uw9Var.O0;
                                                sw9 sw9Var = mj3Var.B0;
                                                uw9 uw9Var2 = mj3Var.h0;
                                                String str9 = uw9Var2.H;
                                                ArrayList arrayList132 = uw9Var2.y;
                                                int i14 = uw9Var2.x;
                                                int i15 = uw9Var2.w;
                                                ArrayList arrayList142 = sw9Var.U;
                                                if (!TextUtils.equals(str9, sw9Var.e0)) {
                                                    sw9Var.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    sw9Var.c0 = i15;
                                                    sw9Var.b0 = i15 > arrayList132.size();
                                                    sw9Var.f0 = i14;
                                                    sw9Var.e0 = str9;
                                                    sw9Var.O(true);
                                                }
                                                mj3Var.w0 = true;
                                                mj3Var.z0.g1(0, 0);
                                                mj3Var.S();
                                                irf irfVar = mj3Var.Q;
                                                if (irfVar != null && irfVar.getCurrentTabId() != 1) {
                                                    mj3Var.Q.f(1, 1);
                                                }
                                                sw9Var.Z(mj3Var.Q0);
                                                break;
                                            case 2:
                                                ki3 ki3Var2 = uw9Var.Y;
                                                if (ki3Var2 != null) {
                                                    ki3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                ki3 ki3Var3 = uw9Var.Y;
                                                if (ki3Var3 != null) {
                                                    ki3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            u85Var2.setText(md6.M0(2131752161, null));
                            break;
                        }
                    }
                    int size8 = this.s.size();
                    int size9 = ul3Var.d.size();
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
                    if (this.c != yl3.d || this.d) {
                        arrayList16.isEmpty();
                    }
                    if (arrayList7.isEmpty()) {
                        i5 = 1;
                        str3 = null;
                        str4 = null;
                    } else {
                        if (i4 == 0) {
                            str3 = null;
                            str6 = md6.M0(2131743347, null);
                        } else {
                            str3 = null;
                            str6 = null;
                        }
                        i5 = 1;
                        i4 = sr2.l(1, i4, arrayList7);
                        str4 = str6;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (i4 == 0) {
                            str4 = md6.M0(2131748749, str3);
                        }
                        i4 = sr2.l(i5, i4, arrayList15);
                    }
                    if (str4 == null) {
                        int i15 = i4 - (size8 + size9);
                        if (i15 < 0 || i15 >= size10) {
                            int i16 = i15 - size10;
                            if (i16 < 0 || i16 >= size12) {
                                u85Var = u85Var2;
                                r72 = null;
                                if (this.Y == null || i14 <= 0 || i16 - size12 > 1) {
                                    this.J0 = i16;
                                    SpannableStringBuilder H4 = H(this.c);
                                    b2 = 1;
                                    Runnable runnable3 = new Runnable(this) { // from class: nl3
                                        public final /* synthetic */ uw9 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (b2) {
                                                case 0:
                                                    uw9 uw9Var = this.b;
                                                    boolean z12 = uw9Var.L0;
                                                    uw9Var.L0 = !z12;
                                                    u85Var.setRightText(md6.M0(!z12 ? 2131744862 : 2131744863, null));
                                                    uw9Var.f();
                                                    break;
                                                default:
                                                    uw9 uw9Var2 = this.b;
                                                    dk3 dk3Var = uw9Var2.v0;
                                                    u85 u85Var3 = u85Var;
                                                    uv5 K = uv5.K(dk3Var, u85Var3);
                                                    for (yl3 yl3Var : yl3.values()) {
                                                        boolean z13 = yl3Var.a == uw9Var2.c.a;
                                                        K.h(new hi((Object) uw9Var2, z13, (Object) u85Var3, (Object) yl3Var, (byte) 15), md6.M0(yl3Var.b, null), z13);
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
                                    str4 = md6.M0(2131745285, null);
                                    spannableStringBuilder = H4;
                                    runnable = runnable3;
                                } else {
                                    jlb O03 = rd7.w1(i8).O0(Long.valueOf(-this.Y.a()));
                                    if (O03 == null) {
                                        str5 = "null";
                                        c = 0;
                                    } else if (O03.monoforum) {
                                        c = 0;
                                        str5 = dp4.i(i8, O03, false);
                                    } else {
                                        c = 0;
                                        str5 = O03.title;
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str5;
                                    str4 = md6.a0(null, null, 2131745273, objArr);
                                }
                            } else {
                                r72 = null;
                                str4 = md6.M0(2131749194, null);
                                if (ul3Var.e.size() > 3) {
                                    u85Var = u85Var2;
                                    z10 = this.K0;
                                    spannableStringBuilder = null;
                                    obj2 = new er6((Object) this, (Object) arrayList13, i, (Object) u85Var, (byte) 20);
                                    b2 = 1;
                                    r0 = obj2;
                                } else {
                                    u85Var = u85Var2;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder4 = r72;
                            spannableStringBuilder = spannableStringBuilder4;
                            z10 = false;
                            obj2 = spannableStringBuilder4;
                            b2 = 1;
                            r0 = obj2;
                        } else {
                            str4 = md6.M0(2131746815, null);
                            if (arrayList14.size() > 3) {
                                z10 = this.L0;
                                final byte b7 = 0;
                                Runnable runnable4 = new Runnable(this) { // from class: nl3
                                    public final /* synthetic */ uw9 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (b7) {
                                            case 0:
                                                uw9 uw9Var = this.b;
                                                boolean z12 = uw9Var.L0;
                                                uw9Var.L0 = !z12;
                                                u85Var2.setRightText(md6.M0(!z12 ? 2131744862 : 2131744863, null));
                                                uw9Var.f();
                                                break;
                                            default:
                                                uw9 uw9Var2 = this.b;
                                                dk3 dk3Var = uw9Var2.v0;
                                                u85 u85Var3 = u85Var2;
                                                uv5 K = uv5.K(dk3Var, u85Var3);
                                                for (yl3 yl3Var : yl3.values()) {
                                                    boolean z13 = yl3Var.a == uw9Var2.c.a;
                                                    K.h(new hi((Object) uw9Var2, z13, (Object) u85Var3, (Object) yl3Var, (byte) 15), md6.M0(yl3Var.b, null), z13);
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
                                u85Var = u85Var2;
                                runnable2 = runnable4;
                                spannableStringBuilder = null;
                            } else {
                                u85Var = u85Var2;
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
                                u85Var.b(str4, md6.M0(z10 ? 2131744862 : 2131744863, r72), new ll3(r0, (byte) 0));
                                u85Var.setRightTextMargin(16);
                                break;
                            } else {
                                u85Var.b(str4, spannableStringBuilder, new ll3(r0, b2));
                                u85Var.setRightTextMargin(6);
                                break;
                            }
                        } else {
                            u85Var.setText(str4);
                            break;
                        }
                    } else {
                        u85Var = u85Var2;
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
                fg3 fg3Var = (fg3) view;
                fwe.h(eve.X5, null, fg3Var);
                fg3Var.w2 = i6 != b() - 1;
                n57 n57Var = (n57) I(i6);
                fg3Var.R = arrayList3.contains(n57Var);
                if (n57Var != null) {
                    fg3Var.Z(n57.E0(n57Var.k), n57Var, n57Var.k.date, false, false);
                    break;
                } else {
                    fg3Var.Z(0L, null, 0, false, false);
                    break;
                }
            case 3:
                ((d5f) view).setTopic((xvb) I(i6));
                break;
            case 5:
                og5 og5Var = (og5) view;
                fwe.h(eve.X5, null, og5Var);
                og5Var.setText((CharSequence) arrayList4.get(i6 - 1));
                og5Var.setNeedDivider(i6 != arrayList4.size());
                break;
            case 6:
                ((wl3) ((a89) view).getAdapter()).f();
                break;
            case 7:
                String str9 = (String) I(i6);
                wre wreVar = (wre) view;
                wreVar.g(-1, eve.i6);
                wreVar.k(md6.a0("AddContactByPhone", null, 2131754445, x98.g().f("+" + str9)), false);
                break;
            case 8:
                ww8 ww8Var2 = (ww8) view;
                tu2 tu2Var = (tu2) I(i6);
                ww8Var2.v(tu2Var, null, wu2.m(0, tu2Var.i, tu2Var.j), dja.l(new StringBuilder("+"), (String) tu2Var.g.get(0), x98.g()), false, false);
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 5;
        int i2 = this.l0;
        byte b2 = 1;
        ave aveVar = null;
        Activity activity = this.e;
        switch (i) {
            case 0:
                ww8 ww8Var = new ww8(activity, null);
                ww8Var.p0 = i2 == 3;
                view = ww8Var;
                break;
            case 1:
                view = new u85(activity, null);
                break;
            case 2:
            case 9:
                view = new vl3(false ? 1 : 0, activity, true ? 1 : 0);
                break;
            case 3:
                view = new d5f(activity);
                break;
            case 4:
                fl4 fl4Var = new fl4(activity, null);
                fl4Var.setViewType(1);
                fl4Var.setIsSingleCell(true);
                view = fl4Var;
                break;
            case 5:
                og5 og5Var = new og5(activity);
                og5Var.setGravity(16);
                og5Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                og5Var.setTextSize(1, 17.0f);
                fwe.X(og5Var, eve.A6, null);
                view = og5Var;
                break;
            case 6:
                tve tveVar = new tve(activity, aveVar, (byte) 6);
                fwe.l(tveVar, 20, eve.c6, null);
                tveVar.setTag(9);
                tveVar.setItemAnimator(null);
                tveVar.setLayoutAnimation(null);
                nt ntVar = new nt(b);
                ntVar.i1(0);
                tveVar.setLayoutManager(ntVar);
                tveVar.setAdapter(new wl3(this.w0, null, this.e, false, i2 == 3));
                tveVar.setOnItemClickListener(new t(this, (byte) 22));
                tveVar.setOnItemLongClickListener(new tl3(this));
                this.o0 = tveVar;
                view = tveVar;
                break;
            case 7:
            default:
                view = new wre(16, activity, false);
                break;
            case 8:
                view = new ww8(activity, null);
                break;
            case 10:
                rl3 rl3Var = new rl3(this, b2);
                rve rveVar = new rve(activity, (byte) 5);
                rveVar.setOrientation(1);
                vf0 vf0Var = new vf0(activity);
                vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(120.0f), pm.M(120.0f)));
                rveVar.addView(vf0Var, f2i.t(jq7.E1, jq7.E1, 1, 0, 27, 0, 0));
                TextView textView = new TextView(activity);
                textView.setTextSize(1, 17.0f);
                int i3 = eve.A6;
                fwe.X(textView, i3, null);
                textView.setTypeface(pm.o());
                textView.setText(md6.M0(2131745278, null));
                textView.setGravity(17);
                rveVar.addView(textView, f2i.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView2 = new TextView(activity);
                rveVar.b = textView2;
                textView2.setTextSize(1, 14.0f);
                fwe.X(textView2, i3, null);
                textView2.setText(md6.a0(null, null, 2131745279, ""));
                textView2.setGravity(17);
                rveVar.addView(textView2, f2i.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView3 = new TextView(activity);
                textView3.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
                s98.l(14.0f, 1, 2131745280, textView3, null);
                int i4 = eve.xi;
                fwe.X(textView3, i4, null);
                int q1 = eve.q1(0.15f, eve.v0(null, i4, false));
                km9 h0 = eve.h0(6, 6, 6, 6, 0, q1, q1);
                bwe K = fwe.K(0.15f, i4);
                textView3.setBackground(h0);
                fwe.j(textView3, h0, null, K, null);
                textView3.setOnClickListener(new af3(rl3Var, b));
                rveVar.addView(textView3, f2i.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = rveVar;
                textView2.setText(md6.a0(null, null, 2131745279, this.d0));
                view = rveVar;
                break;
        }
        if (i == 5) {
            view.setLayoutParams(new l89(-1, pm.M(86.0f)));
        } else {
            view.setLayoutParams(new l89(-1, -2));
        }
        return new k79(view);
    }
}
