// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.List;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d97 extends bh9 implements ax7 {
    public k2d A0;
    public boolean B0;
    public w87 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public sp6 H;
    public String H0;
    public z87 I;
    public int I0;
    public String J;
    public zy6 J0;
    public b97 K;
    public yv1 K0;
    public b97 L;
    public final ule L0;
    public ArrayList M;
    public ArrayList N;
    public final zia N0;
    public ArrayList O;
    public Object[] O0;
    public String P;
    public ArrayList Q;
    public ArrayList R;
    public String[] S;
    public ArrayList T;
    public ArrayList U;
    public ArrayList V;
    public long W;
    public e4c X;
    public f4c Y;
    public final kf4 Z;
    public sp6 a0;
    public int b0;
    public int c0;
    public String d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public final Context h;
    public ArrayList h0;
    public int k0;
    public int m0;
    public long n;
    public int n0;
    public boolean o0;
    public bxb p0;
    public final long r;
    public t34 r0;
    public final boolean s;
    public boolean s0;
    public un6 t0;
    public String u0;
    public String v0;
    public dxb w;
    public String w0;
    public final q5a x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = t9f.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final u87 M0 = new u87(this, new cf3((Object) this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public d97(Context context, long j, long j2, kf4 kf4Var, ule uleVar, boolean z) {
        this.L0 = uleVar;
        this.h = context;
        this.Z = kf4Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        q5a q5aVar = new q5a(true);
        this.x = q5aVar;
        q5aVar.a = new v87((Object) this, (byte) 0);
        zia ziaVar = (zia) new fw0(ex7.f(this.f), this).b;
        ziaVar.b(ex7.Z0);
        ziaVar.b(ex7.z0);
        this.N0 = ziaVar;
        ziaVar.b(ex7.a2);
        ziaVar.b(ex7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof a1c) {
                String str2 = u0cVar.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (t9f.h(this.f).p() || !dc7.k4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c97(str, document));
                this.F0.put(str2, document);
                t34 t34Var = this.r0;
                if (t34Var != null) {
                    t34Var.a();
                }
            }
        }
    }

    public final void F(String str, ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        Object obj = str;
        while (i < size) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            String str2 = document.dc_id + "_" + document.id;
            HashMap hashMap = this.F0;
            if ((hashMap == null || !hashMap.containsKey(str2)) && (t9f.h(this.f).p() || !dc7.k4(document))) {
                int size2 = document.attributes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    u0c u0cVar = document.attributes.get(i2);
                    if (u0cVar instanceof a1c) {
                        obj = u0cVar.stickerset;
                        break;
                    }
                    i2++;
                }
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c97(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        yv1 yv1Var = this.K0;
        if (yv1Var == null || yv1Var.getParentActivity() == null) {
            return;
        }
        if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        k2d k2dVar = this.A0;
        if (k2dVar == null || !k2dVar.bot_inline_geo) {
            return;
        }
        this.M0.p();
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            c97 c97Var = (c97) this.E0.get(i);
            TLRPC.PhotoSize y = pg4.y(c97Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                pg4.I(this.f);
                if (!pg4.M(y, "webp", true, true).exists()) {
                    arrayList.add(pg4.t("webp", y));
                    pg4.I(this.f).Y(au5.c(y, c97Var.a), c97Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final e4c I() {
        k2d k2dVar = this.A0;
        if (k2dVar == null || k2dVar.id == this.W) {
            return this.X;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0083, code lost:
    
        if (r6.N != null) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(int i) {
        String str;
        k2d k2dVar = null;
        if (this.J != null) {
            if (i >= 2) {
                i -= 2;
            }
            return null;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null) {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                f4c f4cVar = this.Y;
                if (f4cVar == null) {
                    e4c e4cVar = this.X;
                    if (e4cVar != null) {
                        if (i == 0) {
                            return e4cVar;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return f4cVar;
                }
                i--;
                if (i >= 0) {
                    return this.V.get(i);
                }
            } else {
                ArrayList arrayList3 = this.y;
                if (arrayList3 == null) {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 == null) {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 == null) {
                            ArrayList arrayList6 = this.Q;
                            if (arrayList6 != null) {
                                if (i >= 0 && i < arrayList6.size()) {
                                    return this.Q.get(i);
                                }
                                ArrayList arrayList7 = this.Q;
                                if (arrayList7 != null) {
                                    i -= arrayList7.size();
                                }
                            }
                            ArrayList arrayList8 = this.N;
                            if (arrayList8 != null && i >= 0 && i < arrayList8.size()) {
                                ArrayList arrayList9 = this.T;
                                if (arrayList9 == null || (this.k0 == 1 && !(this.w instanceof exb))) {
                                    str = (String) this.N.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    k2dVar = (k2d) this.T.get(i);
                                    str = String.format("%s@%s", this.N.get(i), k2dVar != null ? faf.p(k2dVar) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new a97(str, k2dVar != null ? k2dVar.id : 0L);
                            }
                        } else if (i >= 0 && i < arrayList5.size()) {
                            return this.R.get(i);
                        }
                    } else if (i >= 0 && i < arrayList4.size()) {
                        return this.M.get(i);
                    }
                } else if (i >= 0 && i < arrayList3.size()) {
                    return this.y.get(i);
                }
            }
        } else if (i >= 0 && i < arrayList.size()) {
            return ((c97) this.E0.get(i)).a;
        }
        return null;
    }

    public final int K() {
        int size;
        int i = 1;
        if (this.A0 != null && !this.l0) {
            return 1;
        }
        int i2 = this.J != null ? 2 : 0;
        ArrayList arrayList = this.E0;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                if (this.X == null && this.Y == null) {
                    i = 0;
                }
                return size2 + i + i2;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.M;
                if (arrayList4 != null) {
                    size = arrayList4.size();
                } else {
                    if (this.N != null || this.Q != null) {
                        ArrayList arrayList5 = this.Q;
                        int size3 = arrayList5 == null ? 0 : arrayList5.size();
                        ArrayList arrayList6 = this.N;
                        return size3 + (arrayList6 != null ? arrayList6.size() : 0) + i2;
                    }
                    ArrayList arrayList7 = this.R;
                    if (arrayList7 == null) {
                        return i2;
                    }
                    size = arrayList7.size();
                }
            }
        }
        return size + i2;
    }

    public final Object L(int i) {
        if (this.J != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((c97) this.E0.get(i)).b;
    }

    public final int M(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        return this.V != null ? (this.X == null && this.Y == null) ? i : i - 1 : i;
    }

    public final boolean N() {
        return this.E0 != null;
    }

    public final void P() {
        u87 u87Var = this.M0;
        if (u87Var != null) {
            u87Var.q();
        }
        w87 w87Var = this.C0;
        if (w87Var != null) {
            nm.r(w87Var);
            this.C0 = null;
        }
        if (this.x0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
            this.x0 = 0;
        }
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        this.A0 = null;
        this.X = null;
        this.l0 = true;
        this.u0 = null;
        this.v0 = null;
        this.z0 = false;
        this.N0.a();
    }

    public final void Q() {
        k2d k2dVar = this.A0;
        if (k2dVar == null || !k2dVar.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.D0 = location;
        location.setLatitude(-1000.0d);
        this.D0.setLongitude(-1000.0d);
        T(true, this.A0, this.v0, "");
    }

    public final void R(k2d k2dVar) {
        d97 d97Var;
        yv1 yv1Var;
        bxb bxbVar;
        this.x0 = 0;
        this.M0.q();
        kf4 kf4Var = this.Z;
        if (k2dVar == null || !k2dVar.bot || k2dVar.bot_inline_placeholder == null) {
            d97Var = this;
            d97Var.A0 = null;
            d97Var.X = null;
            d97Var.l0 = true;
        } else {
            this.A0 = k2dVar;
            long j = k2dVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yv1 yv1Var2 = this.K0;
            if (yv1Var2 != null && (bxbVar = yv1Var2.e) != null) {
                boolean t = qe2.t(bxbVar);
                this.l0 = t;
                if (!t) {
                    f();
                    kf4Var.O(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (mk7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (yv1Var = this.K0) == null || yv1Var.getParentActivity() == null) {
                    d97Var = this;
                    d97Var.G();
                } else {
                    k2d k2dVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = fj6.M0(2131744946, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131744947, null);
                    boolean[] zArr = new boolean[1];
                    d97Var = this;
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new fw2(d97Var, zArr, k2dVar2, false, (byte) 19));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new ao6(d97Var, zArr, (byte) 13));
                    d97Var.K0.showDialog(zeVar, new yg(d97Var, zArr, (byte) 11));
                }
            } else {
                d97Var = this;
            }
        }
        if (d97Var.A0 == null) {
            d97Var.z0 = true;
            d97Var.X = null;
        } else {
            if (kf4Var != null) {
                kf4Var.P(true);
            }
            d97Var.T(true, d97Var.A0, d97Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        k2d k2dVar = this.A0;
        if (k2dVar == null || (str4 = k2dVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            k2d k2dVar2 = this.A0;
            kf4 kf4Var = this.Z;
            if (k2dVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    kf4Var.O(false);
                }
            }
            w87 w87Var = this.C0;
            if (w87Var != null) {
                nm.r(w87Var);
                this.C0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.u0) != null && !str3.equals(str))) {
                if (this.x0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
                    this.x0 = 0;
                }
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.A0 = null;
                this.X = null;
                this.l0 = true;
                this.u0 = null;
                this.v0 = null;
                this.M0.q();
                this.z0 = false;
                if (kf4Var != null) {
                    kf4Var.P(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.v0 = null;
                if (kf4Var != null) {
                    kf4Var.P(false);
                    return;
                }
                return;
            }
            if (kf4Var != null) {
                if (this.A0 != null) {
                    kf4Var.P(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    kf4Var.P(false);
                }
            }
            mk7 w1 = mk7.w1(this.f);
            cn7 c0 = cn7.c0(this.f);
            this.v0 = str2;
            w87 w87Var2 = new w87(this, str2, str, w1, c0);
            this.C0 = w87Var2;
            nm.i3(w87Var2, 400L);
        }
    }

    public final void T(boolean z, k2d k2dVar, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            kf4 kf4Var = this.Z;
            if (kf4Var != null) {
                kf4Var.P(false);
                return;
            }
            return;
        }
        if (str == null || k2dVar == null) {
            this.v0 = null;
            return;
        }
        if (k2dVar.bot_inline_geo && this.D0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        nu8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(k2dVar.id);
        sb.append("_");
        sb.append((!k2dVar.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        cn7 c0 = cn7.c0(this.f);
        fo6 fo6Var = new fo6(this, str, z, k2dVar, str2, c0, sb2);
        long j = k2dVar.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            c0.P(sb2, fo6Var);
            return;
        }
        r1e r1eVar = new r1e();
        r1eVar.bot = mk7.w1(this.f).u1(k2dVar);
        r1eVar.query = str;
        r1eVar.offset = str2;
        if (k2dVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            x6c x6cVar = new x6c((byte) 0);
            r1eVar.geo_point = x6cVar;
            x6cVar.lat = nm.c0(this.D0.getLatitude());
            r1eVar.geo_point._long = nm.c0(this.D0.getLongitude());
        }
        if (gj3.B(this.n)) {
            r1eVar.peer = new o8c();
        } else {
            r1eVar.peer = mk7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(r1eVar, fo6Var, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x06f7, code lost:
    
        if (r17.toLowerCase().startsWith(r3) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x070a, code lost:
    
        if (r14.toLowerCase().startsWith(r3) != false) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x071a, code lost:
    
        if (r15.toLowerCase().startsWith(r3) != false) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x06ac, code lost:
    
        if (r13.user_id == r11.id) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x03d4, code lost:
    
        if (r6 != ':') goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03ec, code lost:
    
        if (r28.w != null) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03ee, code lost:
    
        if (r12 == 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03f0, code lost:
    
        r28.d0 = r7;
        r28.g0 = r3;
        r28.h0 = r4;
        r28.Z.O(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x03fc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x03fd, code lost:
    
        r28.b0 = r12;
        r28.c0 = r13.length() + 1;
        r0 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x04a4, code lost:
    
        r28.b0 = r12;
        r28.c0 = r13.length() + r11;
        r0 = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0733 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x04d7  */
    /* JADX WARN: Type inference failed for: r0v59, types: [kf4] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [k2d] */
    /* JADX WARN: Type inference failed for: r11v58, types: [k2d] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [d97, gh9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [b97] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList, sp6] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, k2d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        yv1 yv1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        b97 b97Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        bxb O0;
        dxb dxbVar;
        int i6;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        bxb bxbVar;
        long j3;
        bxb bxbVar2;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        bxb bxbVar3 = this.p0;
        yv1 yv1Var2 = this.K0;
        if (yv1Var2 != null) {
            bxbVar3 = yv1Var2.e;
            yv1Var2.i();
        }
        bxb bxbVar4 = bxbVar3;
        un6 un6Var = this.t0;
        if (un6Var != null) {
            nm.r(un6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        z87 z87Var = this.I;
        if (z87Var != null) {
            nm.r(z87Var);
            this.I = null;
        }
        zy6 zy6Var = this.J0;
        if (zy6Var != null) {
            nm.r(zy6Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > mk7.w1(this.f).x1()) {
            S(null, null);
            this.Z.O(false);
            this.d0 = null;
            this.H0 = null;
            this.E0 = null;
            this.F0 = null;
            f();
            this.s0 = false;
            if (this.I0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.I0, true);
                this.I0 = 0;
            }
            t34 t34Var = this.r0;
            if (t34Var != null) {
                t34Var.a();
                return;
            }
            return;
        }
        int i7 = charSequence2.length() > 0 ? i - 1 : i;
        this.d0 = null;
        this.f0 = z;
        this.e0 = z2;
        StringBuilder sb = new StringBuilder();
        boolean z7 = !z && charSequence2.length() > 0 && charSequence2.length() <= 14;
        if (z7) {
            int length = charSequence2.length();
            z3 = true;
            int i8 = 0;
            CharSequence charSequence3 = charSequence2;
            while (i8 < length) {
                char charAt = charSequence3.charAt(i8);
                int i9 = length - 1;
                char charAt2 = i8 < i9 ? charSequence3.charAt(i8 + 1) : (char) 0;
                if (i8 < i9 && charAt == 55356 && charAt2 >= 57339 && charAt2 <= 57343) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i8), charSequence3.subSequence(i8 + 2, charSequence3.length()));
                    length -= 2;
                } else if (charAt == 65039) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i8), charSequence3.subSequence(i8 + 1, charSequence3.length()));
                    length--;
                } else {
                    i8++;
                }
                i8--;
                i8++;
            }
            this.H0 = charSequence3.toString().trim();
            str = charSequence2;
        } else {
            z3 = true;
            str = "";
        }
        boolean z8 = (z7 && (oz3.h(str) || oz3.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            nn[] nnVarArr = (nn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nn.class);
            z8 = (nnVarArr == null || nnVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (bxbVar4 == null || qe2.t(bxbVar4))) {
            this.G0.clear();
            int i11 = apa.C;
            if (i11 == 2 || !z8) {
                if (this.s0 && i11 == 2) {
                    this.s0 = false;
                    this.Z.O(false);
                    f();
                    return;
                }
                return;
            }
            this.E0 = null;
            this.F0 = null;
            if (this.I0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.I0, z3);
                this.I0 = 0;
            }
            boolean z9 = mk7.w1(this.f).r4.i1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new zy6((d97) this, charSequence, i2, arrayList2, z, z2);
                zz6.e0(this.f).Z0(false, true, false, 0);
                zz6.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = zz6.e0(this.f).j0[0];
                ArrayList arrayList5 = zz6.e0(this.f).j0[2];
                int min = Math.min(20, arrayList4.size());
                int i12 = 0;
                for (int i13 = 0; i13 < min; i13++) {
                    TLRPC.Document document = (TLRPC.Document) arrayList4.get(i13);
                    if (O(document, this.H0)) {
                        E(document, "recent");
                        int i14 = i12 + 1;
                        if (i14 >= 5) {
                            break;
                        } else {
                            i12 = i14;
                        }
                    }
                }
                int size = arrayList5.size();
                for (int i15 = 0; i15 < size; i15++) {
                    TLRPC.Document document2 = (TLRPC.Document) arrayList5.get(i15);
                    if (O(document2, this.H0)) {
                        E(document2, "fav");
                    }
                }
                zz6.e0(this.f).E(0);
                HashMap hashMap = zz6.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new x87(arrayList5, arrayList4));
                }
            }
            if (apa.C == 0 || z6) {
                String str10 = this.H0;
                f3e f3eVar = new f3e();
                f3eVar.emoticon = str;
                f3eVar.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(f3eVar, new j04(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (apa.C != 0 || this.E0.size() >= 5) {
                    H();
                    this.Z.O(this.G0.isEmpty());
                    this.s0 = true;
                } else {
                    this.Z.O(false);
                    this.s0 = false;
                }
                f();
            } else if (this.s0) {
                this.Z.O(false);
                this.s0 = false;
            }
            c = 4;
            str2 = null;
        } else {
            i2 = i;
            arrayList2 = arrayList;
            if (!z && this.j0 && charSequence2.charAt(0) == '@') {
                int indexOf = charSequence2.indexOf(32);
                int length2 = charSequence2.length();
                if (indexOf > 0) {
                    String substring = charSequence2.substring(1, indexOf);
                    str4 = charSequence2.substring(indexOf + 1);
                    str3 = substring;
                    i3 = 1;
                } else if (charSequence2.charAt(length2 - 1) == 't' && charSequence2.charAt(length2 - 2) == 'o' && charSequence2.charAt(length2 - 3) == 'b') {
                    i3 = 1;
                    str3 = charSequence2.substring(1);
                    str4 = "";
                } else {
                    i3 = 1;
                    S(null, null);
                    str3 = null;
                    str4 = null;
                }
                if (str3 != null && str3.length() >= i3) {
                    int i16 = 1;
                    while (true) {
                        if (i16 >= str3.length()) {
                            str9 = str3;
                            break;
                        }
                        char charAt3 = str3.charAt(i16);
                        if ((charAt3 < '0' || charAt3 > '9') && ((charAt3 < 'a' || charAt3 > 'z') && ((charAt3 < 'A' || charAt3 > 'Z') && charAt3 != '_'))) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                S(str9, str4);
                str2 = null;
            } else if (!this.c || (yv1Var = this.K0) == null || yv1Var.h != null || (!(bxbVar4 == null || qe2.t(bxbVar4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            mk7 w1 = mk7.w1(this.f);
            String str11 = this.J;
            this.J = str2;
            if (z) {
                sb.append(charSequence2.substring(1));
                this.b0 = 0;
                this.c0 = sb.length();
                c = 0;
            } else {
                i4 = i10;
                while (true) {
                    if (i4 < 0) {
                        break;
                    }
                    if (i4 < charSequence2.length()) {
                        char charAt4 = charSequence2.charAt(i4);
                        if (i4 != 0) {
                            int i17 = i4 - 1;
                            if (charSequence2.charAt(i17) != ' ') {
                                if (charSequence2.charAt(i17) != '\n') {
                                }
                            }
                        }
                        if (charAt4 == '@') {
                            boolean z10 = this.q0;
                            if (z10 || this.i0 || (this.j0 && i4 == 0)) {
                                break;
                            }
                        } else if (charAt4 == '#') {
                            if (qe2.V(bxbVar4) && !TextUtils.isEmpty(qe2.K(bxbVar4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            q5a q5aVar = this.x;
                            if (!q5aVar.s) {
                                cn7.c0(q5aVar.m).a.b(new n5a(q5aVar, (byte) 0));
                                this.d0 = charSequence2;
                                this.g0 = i2;
                                this.h0 = arrayList2;
                                return;
                            }
                            this.b0 = i4;
                            this.c0 = sb.length() + 1;
                            z4 = false;
                            sb.insert(0, charAt4);
                            c = 1;
                        } else if (i4 != 0 || this.a0 == null || charAt4 != '/') {
                            if (charAt4 == ':' && sb.length() > 0) {
                                if (" !\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~\n".indexOf(sb.charAt(0)) >= 0) {
                                    i5 = 1;
                                    if (sb.length() > 1) {
                                        break;
                                    }
                                } else {
                                    i5 = 1;
                                    break;
                                }
                            }
                        } else {
                            this.b0 = i4;
                            this.c0 = sb.length() + 1;
                            c = 2;
                            break;
                        }
                        sb.insert(0, charAt4);
                    }
                    i4--;
                }
            }
            z4 = false;
            i4 = -1;
            ?? r11 = z4;
            String str12 = this.J;
            if (str11 == null) {
                if (str12 != null) {
                    p(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                    r5.a(r11, str12, bxbVar4);
                }
                b97Var = this.L;
                if (b97Var != null) {
                    b97Var.a(1, this.J, bxbVar4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                b97Var = this.L;
                if (b97Var != null) {
                }
            }
            if (c == 65535) {
                this.B0 = r11;
                this.V = null;
                this.Z.O(r11);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        o5a o5aVar = (o5a) arrayList10.get(i18);
                        if (o5aVar != null && (str6 = o5aVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(o5aVar.a);
                        }
                    }
                    this.M = arrayList9;
                    this.E0 = null;
                    this.y = null;
                    this.H = null;
                    this.Q = null;
                    this.N = null;
                    this.U = null;
                    this.O = null;
                    this.T = null;
                    this.R = null;
                    this.B0 = false;
                    this.V = null;
                    f();
                    this.Z.O((this.M.isEmpty() && this.J == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = nm.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            zz6.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        zz6.e0(this.f).X(this.S, sb.toString(), false, new t87(this), apa.D && t9f.h(this.f).p());
                        return;
                    }
                    if (c == 4) {
                        this.M = null;
                        this.y = null;
                        this.H = null;
                        this.R = null;
                        this.N = null;
                        this.U = null;
                        this.Q = null;
                        this.O = null;
                        this.T = null;
                        return;
                    }
                    return;
                }
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                String lowerCase2 = sb.toString().toLowerCase();
                for (int i19 = 0; i19 < this.a0.m(); i19++) {
                    wsb wsbVar = (wsb) this.a0.n(i19);
                    for (int i20 = 0; i20 < wsbVar.commands.size(); i20++) {
                        tsb tsbVar = wsbVar.commands.get(i20);
                        if (tsbVar != null && (str5 = tsbVar.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + tsbVar.command);
                            arrayList12.add(tsbVar.description);
                            arrayList13.add(w1.b2(Long.valueOf(wsbVar.user_id)));
                            arrayList14.add(Boolean.valueOf(tsbVar.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !gj3.B(this.n)) {
                    yv1 yv1Var3 = this.K0;
                    if (yv1Var3.k4 == 0 && yv1Var3.i() != null && !this.K0.i().bot && !faf.B(this.K0.i()) && !faf.C(this.K0.i().id)) {
                        jb9 f = jb9.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            ib9 ib9Var = (ib9) f.b.get(i21);
                            if (!jb9.g(ib9Var.b)) {
                                String lowerCase3 = ib9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || nm.N3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(ib9Var);
                                }
                            }
                        }
                        r6 = 0;
                        this.M = r6;
                        this.E0 = r6;
                        this.y = r6;
                        this.H = r6;
                        this.R = r6;
                        this.N = arrayList11;
                        this.O = arrayList12;
                        this.T = arrayList13;
                        this.U = arrayList14;
                        this.B0 = false;
                        this.V = r6;
                        f();
                        this.Z.O(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                        return;
                    }
                }
                r6 = 0;
                this.P = null;
                this.Q = null;
                this.M = r6;
                this.E0 = r6;
                this.y = r6;
                this.H = r6;
                this.R = r6;
                this.N = arrayList11;
                this.O = arrayList12;
                this.T = arrayList13;
                this.U = arrayList14;
                this.B0 = false;
                this.V = r6;
                f();
                this.Z.O(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                return;
            }
            this.B0 = r11;
            this.V = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long d1 = ((dc7) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            sp6 sp6Var = new sp6();
            sp6 sp6Var2 = new sp6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(zz6.e0(this.f).n1);
            if (bxbVar4 == null || (!qe2.p0(bxbVar4) && !qe2.V(bxbVar4))) {
                arrayList17.addAll(zz6.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new wf6((byte) 15));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                mvc mvcVar = (mvc) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(gj3.n(mvcVar.peer)), mvcVar);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    k2d b2 = w1.b2(Long.valueOf(((mvc) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = faf.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            sp6Var.k(b2.id, b2);
                            sp6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            yv1 yv1Var4 = this.K0;
            if (yv1Var4 != null) {
                bxbVar4 = yv1Var4.e;
                j = yv1Var4.w4;
            } else {
                dxb dxbVar2 = this.w;
                if (dxbVar2 != null) {
                    bxbVar4 = w1.O0(Long.valueOf(dxbVar2.id));
                }
                j = 0;
            }
            ?? f2 = t9f.h(this.f).f();
            if (bxbVar4 != null && (dxbVar = this.w) != null && dxbVar.participants != null && (!qe2.T(bxbVar4) || bxbVar4.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        i6 = i27;
                        if (i6 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(bxbVar4);
                                } else {
                                    String str13 = bxbVar4.title;
                                    p = qe2.K(bxbVar4, false);
                                    j2 = j;
                                    bxbVar2 = bxbVar4;
                                    bxbVar = f2;
                                    j3 = -bxbVar4.id;
                                    str7 = str13;
                                    str8 = null;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                }
                            }
                            z5 = z11;
                            j2 = j;
                            bxbVar = f2;
                        } else {
                            TLRPC.ChatParticipant chatParticipant = this.w.participants.participants.get(i6);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? b22 = w1.b2(Long.valueOf(chatParticipant.user_id));
                            if (b22 != 0 && !faf.D(b22) && sp6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = faf.p(b22);
                                    str8 = str14;
                                    bxbVar = f2;
                                    j3 = b22.id;
                                    bxbVar2 = b22;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    arrayList16.add(b22);
                                }
                            }
                            z5 = z11;
                            bxbVar = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z11;
                        j2 = j;
                        i6 = i27;
                        bxbVar = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = faf.p(f2);
                        j2 = j;
                        bxb bxbVar5 = f2;
                        j3 = f2.id;
                        i6 = i27;
                        bxbVar = bxbVar5;
                        bxbVar2 = bxbVar5;
                        if (TextUtils.isEmpty(p)) {
                            z5 = z11;
                        } else {
                            z5 = z11;
                        }
                        if (!TextUtils.isEmpty(str7)) {
                        }
                        if (!TextUtils.isEmpty(str8)) {
                        }
                        if (!z5) {
                            if (jx2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(bxbVar2);
                            sp6Var2.k(j3, bxbVar2);
                        }
                    }
                    int i28 = i6 + 1;
                    j = j2;
                    f2 = bxbVar;
                    i26 = -2;
                    i27 = i28;
                    z11 = z5;
                }
            }
            boolean z12 = z11;
            long j4 = j;
            if (this.q0) {
                ArrayList arrayList19 = mk7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((g0c) arrayList19.get(i29)).id > 0) {
                        k2d b23 = w1.b2(Long.valueOf(((g0c) arrayList19.get(i29)).id));
                        if (b23 != null && !faf.D(b23) && sp6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = faf.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && jx2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    sp6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((g0c) arrayList19.get(i29)).id))) != null && O0.username != null && sp6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                sp6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new y87(sp6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((bxbVar4 == null || !bxbVar4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(sp6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                un6 un6Var2 = new un6(this, arrayList16, sp6Var2, (byte) 22);
                this.t0 = un6Var2;
                nm.i3(un6Var2, 1000L);
            } else {
                W(sp6Var2, arrayList16, true);
            }
            z87 z87Var2 = new z87(this, bxbVar4, lowerCase4, j4, arrayList16, sp6Var2, w1);
            this.I = z87Var2;
            nm.i3(z87Var2, 200L);
        }
    }

    public final void V(dxb dxbVar) {
        yv1 yv1Var;
        bxb bxbVar;
        this.f = t9f.w0;
        this.w = dxbVar;
        if (!this.l0 && this.A0 != null && (yv1Var = this.K0) != null && (bxbVar = yv1Var.e) != null) {
            boolean t = qe2.t(bxbVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.O(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(sp6 sp6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof bxb) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject;
                    if (k2dVar.bot || faf.C(k2dVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = sp6Var;
        un6 un6Var = this.t0;
        if (un6Var != null) {
            nm.r(un6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.O(!this.y.isEmpty());
        }
    }

    @Override // gh9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // gh9
    public final int d(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.E0 != null) {
            return 4;
        }
        if (this.A0 != null && !this.l0) {
            return 3;
        }
        if (this.V == null) {
            ArrayList arrayList = this.Q;
            return (arrayList == null || i < 0 || i >= arrayList.size()) ? 0 : 5;
        }
        if (i == 0) {
            return (this.X == null && this.Y == null) ? 1 : 2;
        }
        return 1;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zy6 zy6Var;
        if (i == ex7.a2 || i == ex7.b2) {
            ArrayList arrayList = this.E0;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = this.G0;
            if (arrayList2.isEmpty() || !this.s0) {
                return;
            }
            arrayList2.remove((String) objArr[0]);
            if (arrayList2.isEmpty()) {
                this.Z.O(K() > 0);
                return;
            }
            return;
        }
        if (i == ex7.Z0) {
            zy6 zy6Var2 = this.J0;
            if (zy6Var2 != null) {
                nm.h3(zy6Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == ex7.z0 && ((Integer) objArr[0]).intValue() == 0 && (zy6Var = this.J0) != null) {
            nm.h3(zy6Var);
            this.J0 = null;
        }
    }

    @Override // gh9
    public final void f() {
        vz6 vz6Var;
        String str;
        String str2;
        int i = this.Q0;
        kf4 kf4Var = this.Z;
        int i2 = 0;
        if (i != -1 && this.O0 != null) {
            int K = K();
            this.Q0 = K;
            boolean z = i != K;
            int min = Math.min(i, K);
            Object[] objArr = new Object[K];
            for (int i3 = 0; i3 < K; i3++) {
                objArr[i3] = J(i3);
            }
            while (i2 < min) {
                if (i2 >= 0) {
                    Object[] objArr2 = this.O0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof ib9)) {
                            if (obj != obj2 && ((!(obj instanceof c97) || !(obj2 instanceof c97) || ((c97) obj).a != ((c97) obj2).a) && ((!(obj instanceof k2d) || !(obj2 instanceof k2d) || ((k2d) obj).id != ((k2d) obj2).id) && ((!(obj instanceof bxb) || !(obj2 instanceof bxb) || ((bxb) obj).id != ((bxb) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof vz6) && (obj2 instanceof vz6) && (str = (vz6Var = (vz6) obj).b) != null) {
                                    vz6 vz6Var2 = (vz6) obj2;
                                    if (str.equals(vz6Var2.b) && (str2 = vz6Var.a) != null && str2.equals(vz6Var2.a)) {
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                g(i2);
                z = true;
                i2++;
            }
            q(min, i - min);
            p(min, K - min);
            if (z && kf4Var != null) {
                kf4Var.R();
            }
            this.O0 = objArr;
            return;
        }
        if (kf4Var != null) {
            this.Q0 = K();
            kf4Var.R();
        }
        super.f();
        int K2 = K();
        this.Q0 = K2;
        this.O0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.O0;
            if (i2 >= objArr3.length) {
                return;
            }
            objArr3[i2] = J(i2);
            i2++;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        yv1 yv1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 == 4) {
            ncb ncbVar = (ncb) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            c97 c97Var = (c97) this.E0.get(i2);
            TLRPC.Document document = c97Var.a;
            Object obj = c97Var.b;
            iv8 iv8Var = ncbVar.n;
            cg0 cg0Var = ncbVar.a;
            ncbVar.c = obj;
            boolean k4 = dc7.k4(document);
            ncbVar.s = k4;
            if (k4) {
                iv8Var.setColor(yle.v0(null, yle.X5, false));
                iv8Var.L = true;
                iv8Var.M = false;
                iv8Var.invalidate();
            }
            TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
            tqb f2 = bt3.f(document, yle.U6, 1.0f, ncbVar.w);
            if (!dc7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    cg0Var.o(au5.c(y, document), null, "webp", null, ncbVar.c);
                } else if (y != null) {
                    cg0Var.o(au5.c(y, document), null, "webp", f2, ncbVar.c);
                } else {
                    cg0Var.o(au5.b(document), null, "webp", f2, ncbVar.c);
                }
            } else if (f2 != null) {
                cg0Var.o(au5.b(document), "80_80", null, f2, ncbVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                cg0Var.i(au5.b(document), "80_80", au5.c(y, document), null, 0, ncbVar.c);
            } else {
                f = 1.0f;
                cg0Var.o(au5.b(document), "80_80", null, null, ncbVar.c);
            }
            ncbVar.b = document;
            Drawable background = ncbVar.getBackground();
            if (background != null) {
                background.setAlpha(ex7.G3);
                ane.x(ncbVar, background, yle.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (ncbVar.s) {
                ncbVar.r = true;
            } else {
                ncbVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
            if (t9f.h(t9f.w0).p()) {
                int M = nm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = nm.M(8.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                iv8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
            } else {
                int M2 = nm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            }
            iv8Var.setLocked(!t9f.h(t9f.w0).p());
            nm.Y3(iv8Var, ncbVar.r, 0.9f, true, false);
            ncbVar.invalidate();
            ncbVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            bxb bxbVar = this.K0.e;
            if (bxbVar != null) {
                if (!qe2.N(bxbVar) && (tL_chatBannedRights = bxbVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(fj6.M0(2131749203, null));
                    return;
                } else if (nm.F1(bxbVar.banned_rights)) {
                    textView.setText(fj6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(fj6.a0("AttachInlineRestricted", null, 2131753921, fj6.v(bxbVar.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            eb9 eb9Var = (eb9) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            eb9Var.a((ib9) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            e4c e4cVar = this.X;
            boolean z = (e4cVar == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((gv0) view).setText(e4cVar != null ? e4cVar.text : this.Y.text);
                    return;
                }
                return;
            } else {
                if (z) {
                    i2--;
                }
                if (i2 < 0 || i2 >= arrayList2.size()) {
                    return;
                }
                ((sy2) view).e((ntb) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            b97 b97Var = (b97) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.K = b97Var;
            } else {
                this.L = b97Var;
            }
            bxb bxbVar2 = this.p0;
            if (bxbVar2 == null && (yv1Var = this.K0) != null) {
                bxbVar2 = yv1Var.e;
            }
            b97Var.a(i4, str, bxbVar2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        s87 s87Var = (s87) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof k2d) {
                s87Var.setUser((k2d) tLObject);
            } else if (tLObject instanceof bxb) {
                s87Var.setChat((bxb) tLObject);
            }
        } else {
            ArrayList arrayList4 = this.M;
            if (arrayList4 == null || i2 < 0 || i2 >= arrayList4.size()) {
                ArrayList arrayList5 = this.R;
                if (arrayList5 == null || i2 < 0 || i2 >= arrayList5.size()) {
                    ArrayList arrayList6 = this.N;
                    if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                        ArrayList arrayList7 = this.O;
                        String str2 = (arrayList7 == null || i2 < 0 || i2 >= arrayList7.size()) ? null : (String) this.O.get(i2);
                        ArrayList arrayList8 = this.T;
                        k2d k2dVar = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (k2d) this.T.get(i2);
                        ArrayList arrayList9 = this.U;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.U.get(i2)).booleanValue();
                        String str3 = (String) this.N.get(i2);
                        r87 r87Var = s87Var.b;
                        TextView textView2 = s87Var.c;
                        sd0 sd0Var = s87Var.d;
                        s87Var.a();
                        cg0 cg0Var2 = s87Var.a;
                        if (k2dVar != null) {
                            cg0Var2.setVisibility(0);
                            sd0Var.p(k2dVar);
                            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                cg0Var2.setImageDrawable(sd0Var);
                            } else {
                                cg0Var2.g(k2dVar, sd0Var);
                            }
                        } else {
                            cg0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            to2 to2Var = new to2(R.drawable.mini_ephemeral_hidden_14, 0);
                            to2Var.a(yle.u6);
                            to2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            r87Var.setText(spannableStringBuilder);
                        } else {
                            r87Var.setText(str3);
                        }
                        textView2.setText(oz3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    s87Var.setEmojiSuggestion((vz6) this.R.get(i2));
                }
            } else {
                s87Var.setText((String) this.M.get(i2));
            }
        }
        s87Var.setDivider(false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ule uleVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    gv0 gv0Var = new gv0(context);
                    TextView textView = new TextView(context);
                    gv0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    ane.X(textView, yle.of, null);
                    textView.setTypeface(nm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(fj6.a0 ? 5 : 3);
                    gv0Var.addView(textView, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = gv0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    ane.X(textView2, yle.t6, uleVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new b97(uleVar, context, z);
                    } else if (i != 7) {
                        ncb ncbVar = new ncb(context);
                        ncbVar.w = uleVar;
                        cg0 cg0Var = new cg0(context);
                        ncbVar.a = cg0Var;
                        cg0Var.setAspectFit(true);
                        cg0Var.setLayerNum(1);
                        ncbVar.addView(cg0Var, euh.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        ncbVar.setFocusable(true);
                        iv8 iv8Var = new iv8(1, null, context);
                        ncbVar.n = iv8Var;
                        iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                        iv8Var.setImageReceiver(cg0Var.getImageReceiver());
                        ncbVar.addView(iv8Var, euh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = ncbVar;
                    } else {
                        View h82Var = new h82(context, (byte) 14);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? yle.q1(0.15f, -1) : yle.u0(yle.U6, uleVar));
                        if (!z) {
                            ane.x(h82Var, colorDrawable, yle.U6, uleVar, PorterDuff.Mode.SRC_IN);
                        }
                        wo2 wo2Var = new wo2(colorDrawable, yle.X0(context, R.drawable.greydivider, yle.u0(yle.V6, uleVar)), 0, 0);
                        wo2Var.x = true;
                        h82Var.setBackground(wo2Var);
                        view = h82Var;
                    }
                } else {
                    view = new eb9(uleVar, context, false);
                }
            } else {
                sy2 sy2Var = new sy2(context);
                sy2Var.setDelegate(new t87(this));
                view2 = sy2Var;
            }
            view = view2;
        } else {
            s87 s87Var = new s87(context, uleVar);
            s87Var.setIsDarkTheme(false);
            view = s87Var;
        }
        return new mg9(view);
    }
}
