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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d57 extends qb9 implements ss7 {
    public s8d A0;
    public boolean B0;
    public w47 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public bm6 H;
    public String H0;
    public z47 I;
    public int I0;
    public String J;
    public mv6 J0;
    public b57 K;
    public wu1 K0;
    public b57 L;
    public final wue L0;
    public ArrayList M;
    public ArrayList N;
    public final r7g N0;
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
    public hzb X;
    public izb Y;
    public final nw3 Z;
    public bm6 a0;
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
    public iqb p0;
    public final long r;
    public z14 r0;
    public final boolean s;
    public boolean s0;
    public dk6 t0;
    public String u0;
    public String v0;
    public lqb w;
    public String w0;
    public final sz9 x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = zhf.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final v47 M0 = new v47(this, new bn3((Object) this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public d57(Context context, long j, long j2, nw3 nw3Var, wue wueVar, boolean z) {
        this.L0 = wueVar;
        this.h = context;
        this.Z = nw3Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        sz9 sz9Var = new sz9(true);
        this.x = sz9Var;
        sz9Var.a = new lh3((Object) this, (byte) 25);
        r7g r7gVar = (r7g) new uv0(ws7.f(this.f), this).b;
        r7gVar.b(ws7.Z0);
        r7gVar.b(ws7.z0);
        this.N0 = r7gVar;
        r7gVar.b(ws7.a2);
        r7gVar.b(ws7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof pvb) {
                String str2 = jvbVar.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (zhf.h(this.f).p() || !z77.k4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c57(str, document));
                this.F0.put(str2, document);
                z14 z14Var = this.r0;
                if (z14Var != null) {
                    z14Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (zhf.h(this.f).p() || !z77.k4(document))) {
                int size2 = document.attributes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    jvb jvbVar = document.attributes.get(i2);
                    if (jvbVar instanceof pvb) {
                        obj = jvbVar.stickerset;
                        break;
                    }
                    i2++;
                }
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c57(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        wu1 wu1Var = this.K0;
        if (wu1Var == null || wu1Var.getParentActivity() == null) {
            return;
        }
        if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        s8d s8dVar = this.A0;
        if (s8dVar == null || !s8dVar.bot_inline_geo) {
            return;
        }
        this.M0.q();
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            c57 c57Var = (c57) this.E0.get(i);
            TLRPC.PhotoSize y = le4.y(c57Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                le4.I(this.f);
                if (!le4.M(y, "webp", true, true).exists()) {
                    arrayList.add(le4.t("webp", y));
                    le4.I(this.f).Y(tq5.d(y, c57Var.a), c57Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final hzb I() {
        s8d s8dVar = this.A0;
        if (s8dVar == null || s8dVar.id == this.W) {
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
        s8d s8dVar = null;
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
                izb izbVar = this.Y;
                if (izbVar == null) {
                    hzb hzbVar = this.X;
                    if (hzbVar != null) {
                        if (i == 0) {
                            return hzbVar;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return izbVar;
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
                                if (arrayList9 == null || (this.k0 == 1 && !(this.w instanceof mqb))) {
                                    str = (String) this.N.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    s8dVar = (s8d) this.T.get(i);
                                    str = String.format("%s@%s", this.N.get(i), s8dVar != null ? iif.p(s8dVar) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new a57(str, s8dVar != null ? s8dVar.id : 0L);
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
            return ((c57) this.E0.get(i)).a;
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
        return ((c57) this.E0.get(i)).b;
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
        v47 v47Var = this.M0;
        if (v47Var != null) {
            v47Var.r();
        }
        w47 w47Var = this.C0;
        if (w47Var != null) {
            pm.r(w47Var);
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
        s8d s8dVar = this.A0;
        if (s8dVar == null || !s8dVar.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.D0 = location;
        location.setLatitude(-1000.0d);
        this.D0.setLongitude(-1000.0d);
        T(true, this.A0, this.v0, "");
    }

    public final void R(s8d s8dVar) {
        d57 d57Var;
        wu1 wu1Var;
        iqb iqbVar;
        this.x0 = 0;
        this.M0.r();
        nw3 nw3Var = this.Z;
        if (s8dVar == null || !s8dVar.bot || s8dVar.bot_inline_placeholder == null) {
            d57Var = this;
            d57Var.A0 = null;
            d57Var.X = null;
            d57Var.l0 = true;
        } else {
            this.A0 = s8dVar;
            long j = s8dVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            wu1 wu1Var2 = this.K0;
            if (wu1Var2 != null && (iqbVar = wu1Var2.e) != null) {
                boolean t = gd2.t(iqbVar);
                this.l0 = t;
                if (!t) {
                    f();
                    nw3Var.T(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (gg7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (wu1Var = this.K0) == null || wu1Var.getParentActivity() == null) {
                    d57Var = this;
                    d57Var.G();
                } else {
                    s8d s8dVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = rf6.M0(2131744946, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131744947, null);
                    boolean[] zArr = new boolean[1];
                    d57Var = this;
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new qu2(d57Var, zArr, s8dVar2, false, (byte) 19));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new jk6(d57Var, zArr, (byte) 12));
                    d57Var.K0.showDialog(bfVar, new ah(d57Var, zArr, (byte) 11));
                }
            } else {
                d57Var = this;
            }
        }
        if (d57Var.A0 == null) {
            d57Var.z0 = true;
            d57Var.X = null;
        } else {
            if (nw3Var != null) {
                nw3Var.U(true);
            }
            d57Var.T(true, d57Var.A0, d57Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        s8d s8dVar = this.A0;
        if (s8dVar == null || (str4 = s8dVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            s8d s8dVar2 = this.A0;
            nw3 nw3Var = this.Z;
            if (s8dVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    nw3Var.T(false);
                }
            }
            w47 w47Var = this.C0;
            if (w47Var != null) {
                pm.r(w47Var);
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
                this.M0.r();
                this.z0 = false;
                if (nw3Var != null) {
                    nw3Var.U(false);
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
                if (nw3Var != null) {
                    nw3Var.U(false);
                    return;
                }
                return;
            }
            if (nw3Var != null) {
                if (this.A0 != null) {
                    nw3Var.U(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    nw3Var.U(false);
                }
            }
            gg7 w1 = gg7.w1(this.f);
            wi7 c0 = wi7.c0(this.f);
            this.v0 = str2;
            w47 w47Var2 = new w47(this, str2, str, w1, c0);
            this.C0 = w47Var2;
            pm.i3(w47Var2, 400L);
        }
    }

    public final void T(boolean z, s8d s8dVar, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            nw3 nw3Var = this.Z;
            if (nw3Var != null) {
                nw3Var.U(false);
                return;
            }
            return;
        }
        if (str == null || s8dVar == null) {
            this.v0 = null;
            return;
        }
        if (s8dVar.bot_inline_geo && this.D0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        qp8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(s8dVar.id);
        sb.append("_");
        sb.append((!s8dVar.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        wi7 c0 = wi7.c0(this.f);
        pk6 pk6Var = new pk6(this, str, z, s8dVar, str2, c0, sb2);
        long j = s8dVar.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            c0.P(sb2, pk6Var);
            return;
        }
        sae saeVar = new sae();
        saeVar.bot = gg7.w1(this.f).u1(s8dVar);
        saeVar.query = str;
        saeVar.offset = str2;
        if (s8dVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            b2c b2cVar = new b2c((byte) 0);
            saeVar.geo_point = b2cVar;
            b2cVar.lat = pm.c0(this.D0.getLatitude());
            saeVar.geo_point._long = pm.c0(this.D0.getLongitude());
        }
        if (nth.B(this.n)) {
            saeVar.peer = new p4c();
        } else {
            saeVar.peer = gg7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(saeVar, pk6Var, 2);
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
        r28.Z.T(false);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [nw3] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [s8d] */
    /* JADX WARN: Type inference failed for: r11v58, types: [s8d] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [d57, java.lang.Object, vb9] */
    /* JADX WARN: Type inference failed for: r5v16, types: [b57] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [bm6, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, s8d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        wu1 wu1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        b57 b57Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        iqb O0;
        lqb lqbVar;
        int i6;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        iqb iqbVar;
        long j3;
        iqb iqbVar2;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        iqb iqbVar3 = this.p0;
        wu1 wu1Var2 = this.K0;
        if (wu1Var2 != null) {
            iqbVar3 = wu1Var2.e;
            wu1Var2.h();
        }
        iqb iqbVar4 = iqbVar3;
        dk6 dk6Var = this.t0;
        if (dk6Var != null) {
            pm.r(dk6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        z47 z47Var = this.I;
        if (z47Var != null) {
            pm.r(z47Var);
            this.I = null;
        }
        mv6 mv6Var = this.J0;
        if (mv6Var != null) {
            pm.r(mv6Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > gg7.w1(this.f).x1()) {
            S(null, null);
            this.Z.T(false);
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
            z14 z14Var = this.r0;
            if (z14Var != null) {
                z14Var.a();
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
        boolean z8 = (z7 && (wx3.h(str) || wx3.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            pn[] pnVarArr = (pn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pn.class);
            z8 = (pnVarArr == null || pnVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (iqbVar4 == null || gd2.t(iqbVar4))) {
            this.G0.clear();
            int i11 = oia.C;
            if (i11 == 2 || !z8) {
                if (this.s0 && i11 == 2) {
                    this.s0 = false;
                    this.Z.T(false);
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
            boolean z9 = gg7.w1(this.f).r4.i1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new mv6((d57) this, charSequence, i2, arrayList2, z, z2);
                cw6.e0(this.f).Z0(false, true, false, 0);
                cw6.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = cw6.e0(this.f).j0[0];
                ArrayList arrayList5 = cw6.e0(this.f).j0[2];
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
                cw6.e0(this.f).E(0);
                HashMap hashMap = cw6.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new x47(arrayList5, arrayList4));
                }
            }
            if (oia.C == 0 || z6) {
                String str10 = this.H0;
                gce gceVar = new gce();
                gceVar.emoticon = str;
                gceVar.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(gceVar, new sy3(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (oia.C != 0 || this.E0.size() >= 5) {
                    H();
                    this.Z.T(this.G0.isEmpty());
                    this.s0 = true;
                } else {
                    this.Z.T(false);
                    this.s0 = false;
                }
                f();
            } else if (this.s0) {
                this.Z.T(false);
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
            } else if (!this.c || (wu1Var = this.K0) == null || wu1Var.h != null || (!(iqbVar4 == null || gd2.t(iqbVar4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            gg7 w1 = gg7.w1(this.f);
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
                            if (gd2.V(iqbVar4) && !TextUtils.isEmpty(gd2.K(false, iqbVar4))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            sz9 sz9Var = this.x;
                            if (!sz9Var.s) {
                                wi7.c0(sz9Var.m).a.b(new pz9(sz9Var, (byte) 0));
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
                    r5.a(r11, str12, iqbVar4);
                }
                b57Var = this.L;
                if (b57Var != null) {
                    b57Var.a(1, this.J, iqbVar4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                b57Var = this.L;
                if (b57Var != null) {
                }
            }
            if (c == 65535) {
                this.B0 = r11;
                this.V = null;
                this.Z.T(r11);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        qz9 qz9Var = (qz9) arrayList10.get(i18);
                        if (qz9Var != null && (str6 = qz9Var.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(qz9Var.a);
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
                    this.Z.T((this.M.isEmpty() && this.J == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = pm.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            cw6.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        cw6.e0(this.f).X(this.S, sb.toString(), false, new u47(this), oia.D && zhf.h(this.f).p());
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
                    qlb qlbVar = (qlb) this.a0.n(i19);
                    for (int i20 = 0; i20 < qlbVar.commands.size(); i20++) {
                        nlb nlbVar = qlbVar.commands.get(i20);
                        if (nlbVar != null && (str5 = nlbVar.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + nlbVar.command);
                            arrayList12.add(nlbVar.description);
                            arrayList13.add(w1.b2(Long.valueOf(qlbVar.user_id)));
                            arrayList14.add(Boolean.valueOf(nlbVar.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !nth.B(this.n)) {
                    wu1 wu1Var3 = this.K0;
                    if (wu1Var3.k4 == 0 && wu1Var3.h() != null && !this.K0.h().bot && !iif.B(this.K0.h()) && !iif.C(this.K0.h().id)) {
                        c69 f = c69.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            b69 b69Var = (b69) f.b.get(i21);
                            if (!c69.g(b69Var.b)) {
                                String lowerCase3 = b69Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || pm.N3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(b69Var);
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
                        this.Z.T(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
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
                this.Z.T(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                return;
            }
            this.B0 = r11;
            this.V = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long d1 = ((z77) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            bm6 bm6Var = new bm6();
            bm6 bm6Var2 = new bm6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(cw6.e0(this.f).n1);
            if (iqbVar4 == null || (!gd2.p0(iqbVar4) && !gd2.V(iqbVar4))) {
                arrayList17.addAll(cw6.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new ic6((byte) 15));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                v1d v1dVar = (v1d) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(nth.n(v1dVar.peer)), v1dVar);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    s8d b2 = w1.b2(Long.valueOf(((v1d) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = iif.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            bm6Var.k(b2.id, b2);
                            bm6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            wu1 wu1Var4 = this.K0;
            if (wu1Var4 != null) {
                iqbVar4 = wu1Var4.e;
                j = wu1Var4.w4;
            } else {
                lqb lqbVar2 = this.w;
                if (lqbVar2 != null) {
                    iqbVar4 = w1.O0(Long.valueOf(lqbVar2.id));
                }
                j = 0;
            }
            ?? f2 = zhf.h(this.f).f();
            if (iqbVar4 != null && (lqbVar = this.w) != null && lqbVar.participants != null && (!gd2.T(iqbVar4) || iqbVar4.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        i6 = i27;
                        if (i6 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(iqbVar4);
                                } else {
                                    String str13 = iqbVar4.title;
                                    p = gd2.K(false, iqbVar4);
                                    j2 = j;
                                    iqbVar2 = iqbVar4;
                                    iqbVar = f2;
                                    j3 = -iqbVar4.id;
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
                            iqbVar = f2;
                        } else {
                            ksb ksbVar = this.w.participants.participants.get(i6);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? b22 = w1.b2(Long.valueOf(ksbVar.user_id));
                            if (b22 != 0 && !iif.D(b22) && bm6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = iif.p(b22);
                                    str8 = str14;
                                    iqbVar = f2;
                                    j3 = b22.id;
                                    iqbVar2 = b22;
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
                            iqbVar = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z11;
                        j2 = j;
                        i6 = i27;
                        iqbVar = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = iif.p(f2);
                        j2 = j;
                        iqb iqbVar5 = f2;
                        j3 = f2.id;
                        i6 = i27;
                        iqbVar = iqbVar5;
                        iqbVar2 = iqbVar5;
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
                            if (uv2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(iqbVar2);
                            bm6Var2.k(j3, iqbVar2);
                        }
                    }
                    int i28 = i6 + 1;
                    j = j2;
                    f2 = iqbVar;
                    i26 = -2;
                    i27 = i28;
                    z11 = z5;
                }
            }
            boolean z12 = z11;
            long j4 = j;
            if (this.q0) {
                ArrayList arrayList19 = gg7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((qub) arrayList19.get(i29)).id > 0) {
                        s8d b23 = w1.b2(Long.valueOf(((qub) arrayList19.get(i29)).id));
                        if (b23 != null && !iif.D(b23) && bm6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = iif.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && uv2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    bm6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((qub) arrayList19.get(i29)).id))) != null && O0.username != null && bm6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                bm6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new y47(bm6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((iqbVar4 == null || !iqbVar4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(bm6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                dk6 dk6Var2 = new dk6(this, arrayList16, bm6Var2, (byte) 22);
                this.t0 = dk6Var2;
                pm.i3(dk6Var2, 1000L);
            } else {
                W(bm6Var2, arrayList16, true);
            }
            z47 z47Var2 = new z47(this, iqbVar4, lowerCase4, j4, arrayList16, bm6Var2, w1);
            this.I = z47Var2;
            pm.i3(z47Var2, 200L);
        }
    }

    public final void V(lqb lqbVar) {
        wu1 wu1Var;
        iqb iqbVar;
        this.f = zhf.w0;
        this.w = lqbVar;
        if (!this.l0 && this.A0 != null && (wu1Var = this.K0) != null && (iqbVar = wu1Var.e) != null) {
            boolean t = gd2.t(iqbVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.T(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(bm6 bm6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof iqb) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject;
                    if (s8dVar.bot || iif.C(s8dVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = bm6Var;
        dk6 dk6Var = this.t0;
        if (dk6Var != null) {
            pm.r(dk6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.T(!this.y.isEmpty());
        }
    }

    @Override // vb9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // vb9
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mv6 mv6Var;
        if (i == ws7.a2 || i == ws7.b2) {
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
                this.Z.T(K() > 0);
                return;
            }
            return;
        }
        if (i == ws7.Z0) {
            mv6 mv6Var2 = this.J0;
            if (mv6Var2 != null) {
                pm.h3(mv6Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == ws7.z0 && ((Integer) objArr[0]).intValue() == 0 && (mv6Var = this.J0) != null) {
            pm.h3(mv6Var);
            this.J0 = null;
        }
    }

    @Override // vb9
    public final void f() {
        yv6 yv6Var;
        String str;
        String str2;
        int i = this.Q0;
        nw3 nw3Var = this.Z;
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
                        if (!(obj instanceof b69)) {
                            if (obj != obj2 && ((!(obj instanceof c57) || !(obj2 instanceof c57) || ((c57) obj).a != ((c57) obj2).a) && ((!(obj instanceof s8d) || !(obj2 instanceof s8d) || ((s8d) obj).id != ((s8d) obj2).id) && ((!(obj instanceof iqb) || !(obj2 instanceof iqb) || ((iqb) obj).id != ((iqb) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof yv6) && (obj2 instanceof yv6) && (str = (yv6Var = (yv6) obj).b) != null) {
                                    yv6 yv6Var2 = (yv6) obj2;
                                    if (str.equals(yv6Var2.b) && (str2 = yv6Var.a) != null && str2.equals(yv6Var2.a)) {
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
            if (z && nw3Var != null) {
                nw3Var.X();
            }
            this.O0 = objArr;
            return;
        }
        if (nw3Var != null) {
            this.Q0 = K();
            nw3Var.X();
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

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        wu1 wu1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 == 4) {
            m5b m5bVar = (m5b) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            c57 c57Var = (c57) this.E0.get(i2);
            TLRPC.Document document = c57Var.a;
            Object obj = c57Var.b;
            lq8 lq8Var = m5bVar.n;
            wf0 wf0Var = m5bVar.a;
            m5bVar.c = obj;
            boolean k4 = z77.k4(document);
            m5bVar.s = k4;
            if (k4) {
                lq8Var.setColor(ave.v0(null, ave.X5, false));
                lq8Var.L = true;
                lq8Var.M = false;
                lq8Var.invalidate();
            }
            TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
            ijb f2 = lr3.f(document, ave.U6, 1.0f, m5bVar.w);
            if (!z77.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    wf0Var.o(tq5.d(y, document), null, "webp", null, m5bVar.c);
                } else if (y != null) {
                    wf0Var.o(tq5.d(y, document), null, "webp", f2, m5bVar.c);
                } else {
                    wf0Var.o(tq5.c(document), null, "webp", f2, m5bVar.c);
                }
            } else if (f2 != null) {
                wf0Var.o(tq5.c(document), "80_80", null, f2, m5bVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                wf0Var.j(tq5.c(document), "80_80", tq5.d(y, document), null, 0, m5bVar.c);
            } else {
                f = 1.0f;
                wf0Var.o(tq5.c(document), "80_80", null, null, m5bVar.c);
            }
            m5bVar.b = document;
            Drawable background = m5bVar.getBackground();
            if (background != null) {
                background.setAlpha(ws7.G3);
                bwe.x(m5bVar, background, ave.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (m5bVar.s) {
                m5bVar.r = true;
            } else {
                m5bVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lq8Var.getLayoutParams();
            if (zhf.h(zhf.w0).p()) {
                int M = pm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = pm.M(8.0f);
                layoutParams.rightMargin = pm.M(8.0f);
                lq8Var.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
            } else {
                int M2 = pm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            }
            lq8Var.setLocked(!zhf.h(zhf.w0).p());
            pm.Y3(lq8Var, m5bVar.r, 0.9f, true, false);
            m5bVar.invalidate();
            m5bVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            iqb iqbVar = this.K0.e;
            if (iqbVar != null) {
                if (!gd2.N(iqbVar) && (tL_chatBannedRights = iqbVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(rf6.M0(2131749203, null));
                    return;
                } else if (pm.F1(iqbVar.banned_rights)) {
                    textView.setText(rf6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(rf6.a0("AttachInlineRestricted", null, 2131753921, rf6.v(iqbVar.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            x59 x59Var = (x59) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            x59Var.a((b69) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            hzb hzbVar = this.X;
            boolean z = (hzbVar == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((vu0) view).setText(hzbVar != null ? hzbVar.text : this.Y.text);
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
                ((dx2) view).e((pmb) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            b57 b57Var = (b57) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.K = b57Var;
            } else {
                this.L = b57Var;
            }
            iqb iqbVar2 = this.p0;
            if (iqbVar2 == null && (wu1Var = this.K0) != null) {
                iqbVar2 = wu1Var.e;
            }
            b57Var.a(i4, str, iqbVar2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        t47 t47Var = (t47) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof s8d) {
                t47Var.setUser((s8d) tLObject);
            } else if (tLObject instanceof iqb) {
                t47Var.setChat((iqb) tLObject);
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
                        s8d s8dVar = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (s8d) this.T.get(i2);
                        ArrayList arrayList9 = this.U;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.U.get(i2)).booleanValue();
                        String str3 = (String) this.N.get(i2);
                        s47 s47Var = t47Var.b;
                        TextView textView2 = t47Var.c;
                        nd0 nd0Var = t47Var.d;
                        t47Var.a();
                        wf0 wf0Var2 = t47Var.a;
                        if (s8dVar != null) {
                            wf0Var2.setVisibility(0);
                            nd0Var.p(s8dVar);
                            q9d q9dVar = s8dVar.photo;
                            if (q9dVar == null || q9dVar.photo_small == null) {
                                wf0Var2.setImageDrawable(nd0Var);
                            } else {
                                wf0Var2.g(s8dVar, nd0Var);
                            }
                        } else {
                            wf0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            fn2 fn2Var = new fn2(R.drawable.mini_ephemeral_hidden_14, 0);
                            fn2Var.a(ave.u6);
                            fn2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            s47Var.setText(spannableStringBuilder);
                        } else {
                            s47Var.setText(str3);
                        }
                        textView2.setText(wx3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    t47Var.setEmojiSuggestion((yv6) this.R.get(i2));
                }
            } else {
                t47Var.setText((String) this.M.get(i2));
            }
        }
        t47Var.setDivider(false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wue wueVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    vu0 vu0Var = new vu0(context);
                    TextView textView = new TextView(context);
                    vu0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    bwe.X(textView, ave.of, null);
                    textView.setTypeface(pm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(rf6.a0 ? 5 : 3);
                    vu0Var.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = vu0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    bwe.X(textView2, ave.t6, wueVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new b57(wueVar, context, z);
                    } else if (i != 7) {
                        m5b m5bVar = new m5b(context);
                        m5bVar.w = wueVar;
                        wf0 wf0Var = new wf0(context);
                        m5bVar.a = wf0Var;
                        wf0Var.setAspectFit(true);
                        wf0Var.setLayerNum(1);
                        m5bVar.addView(wf0Var, g2i.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        m5bVar.setFocusable(true);
                        lq8 lq8Var = new lq8(1, null, context);
                        m5bVar.n = lq8Var;
                        lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                        lq8Var.setImageReceiver(wf0Var.getImageReceiver());
                        m5bVar.addView(lq8Var, g2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = m5bVar;
                    } else {
                        View b72Var = new b72(context, (byte) 14);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? ave.q1(0.15f, -1) : ave.u0(ave.U6, wueVar));
                        if (!z) {
                            bwe.x(b72Var, colorDrawable, ave.U6, wueVar, PorterDuff.Mode.SRC_IN);
                        }
                        in2 in2Var = new in2(colorDrawable, ave.X0(context, R.drawable.greydivider, ave.u0(ave.V6, wueVar)), 0, 0);
                        in2Var.x = true;
                        b72Var.setBackground(in2Var);
                        view = b72Var;
                    }
                } else {
                    view = new x59(wueVar, context, false);
                }
            } else {
                dx2 dx2Var = new dx2(context);
                dx2Var.setDelegate(new u47(this));
                view2 = dx2Var;
            }
            view = view2;
        } else {
            t47 t47Var = new t47(context, wueVar);
            t47Var.setIsDarkTheme(false);
            view = t47Var;
        }
        return new bb9(view);
    }
}
