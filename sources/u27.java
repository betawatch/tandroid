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
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u27 extends z79 implements fq7 {
    public w8d A0;
    public boolean B0;
    public o27 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public xj6 H;
    public String H0;
    public q27 I;
    public int I0;
    public String J;
    public dt6 J0;
    public s27 K;
    public ku1 K0;
    public s27 L;
    public final ave L0;
    public ArrayList M;
    public ArrayList N;
    public final f8a N0;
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
    public zwb X;
    public axb Y;
    public final cu3 Z;
    public xj6 a0;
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
    public jlb p0;
    public final long r;
    public j04 r0;
    public final boolean s;
    public boolean s0;
    public yh6 t0;
    public String u0;
    public String v0;
    public nlb w;
    public String w0;
    public final jv9 x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = yhf.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final n27 M0 = new n27(this, new mq6((Object) this, (byte) 2));
    public boolean P0 = false;
    public int Q0 = -1;

    public u27(Context context, long j, long j2, cu3 cu3Var, ave aveVar, boolean z) {
        this.L0 = aveVar;
        this.h = context;
        this.Z = cu3Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        jv9 jv9Var = new jv9(true);
        this.x = jv9Var;
        jv9Var.a = new se3((Object) this, (byte) 26);
        f8a f8aVar = (f8a) new qv0(jq7.f(this.f), this).b;
        f8aVar.d(jq7.Z0);
        f8aVar.d(jq7.z0);
        this.N0 = f8aVar;
        f8aVar.d(jq7.a2);
        f8aVar.d(jq7.b2);
    }

    public static boolean O(dsb dsbVar, String str) {
        int size = dsbVar.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof msb) {
                String str2 = esbVar.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(dsb dsbVar, String str) {
        String str2 = dsbVar.dc_id + "_" + dsbVar.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (yhf.h(this.f).p() || !n57.k4(dsbVar)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new t27(dsbVar, str));
                this.F0.put(str2, dsbVar);
                j04 j04Var = this.r0;
                if (j04Var != null) {
                    j04Var.a();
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
            dsb dsbVar = (dsb) arrayList.get(i);
            String str2 = dsbVar.dc_id + "_" + dsbVar.id;
            HashMap hashMap = this.F0;
            if ((hashMap == null || !hashMap.containsKey(str2)) && (yhf.h(this.f).p() || !n57.k4(dsbVar))) {
                int size2 = dsbVar.attributes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    esb esbVar = dsbVar.attributes.get(i2);
                    if (esbVar instanceof msb) {
                        obj = esbVar.stickerset;
                        break;
                    }
                    i2++;
                }
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new t27(dsbVar, obj));
                this.F0.put(str2, dsbVar);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        ku1 ku1Var = this.K0;
        if (ku1Var == null || ku1Var.getParentActivity() == null) {
            return;
        }
        if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        w8d w8dVar = this.A0;
        if (w8dVar == null || !w8dVar.bot_inline_geo) {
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
            t27 t27Var = (t27) this.E0.get(i);
            qnc y = sc4.y(t27Var.a.thumbs, 90, false, null, false);
            if ((y instanceof unc) || (y instanceof wnc)) {
                sc4.I(this.f);
                if (!sc4.M(y, "webp", true, true).exists()) {
                    arrayList.add(sc4.t("webp", y));
                    sc4.I(this.f).Y(vo5.c(y, t27Var.a), t27Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final zwb I() {
        w8d w8dVar = this.A0;
        if (w8dVar == null || w8dVar.id == this.W) {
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
        w8d w8dVar = null;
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
                axb axbVar = this.Y;
                if (axbVar == null) {
                    zwb zwbVar = this.X;
                    if (zwbVar != null) {
                        if (i == 0) {
                            return zwbVar;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return axbVar;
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
                                if (arrayList9 == null || (this.k0 == 1 && !(this.w instanceof olb))) {
                                    str = (String) this.N.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    w8dVar = (w8d) this.T.get(i);
                                    str = String.format("%s@%s", this.N.get(i), w8dVar != null ? hif.p(w8dVar) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new r27(str, w8dVar != null ? w8dVar.id : 0L);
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
            return ((t27) this.E0.get(i)).a;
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
        return ((t27) this.E0.get(i)).b;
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
        n27 n27Var = this.M0;
        if (n27Var != null) {
            n27Var.r();
        }
        o27 o27Var = this.C0;
        if (o27Var != null) {
            pm.r(o27Var);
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
        this.N0.c();
    }

    public final void Q() {
        w8d w8dVar = this.A0;
        if (w8dVar == null || !w8dVar.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.D0 = location;
        location.setLatitude(-1000.0d);
        this.D0.setLongitude(-1000.0d);
        T(true, this.A0, this.v0, "");
    }

    public final void R(w8d w8dVar) {
        u27 u27Var;
        ku1 ku1Var;
        jlb jlbVar;
        this.x0 = 0;
        this.M0.r();
        cu3 cu3Var = this.Z;
        if (w8dVar == null || !w8dVar.bot || w8dVar.bot_inline_placeholder == null) {
            u27Var = this;
            u27Var.A0 = null;
            u27Var.X = null;
            u27Var.l0 = true;
        } else {
            this.A0 = w8dVar;
            long j = w8dVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            ku1 ku1Var2 = this.K0;
            if (ku1Var2 != null && (jlbVar = ku1Var2.e) != null) {
                boolean t = lc2.t(jlbVar);
                this.l0 = t;
                if (!t) {
                    f();
                    cu3Var.B(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (rd7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (ku1Var = this.K0) == null || ku1Var.getParentActivity() == null) {
                    u27Var = this;
                    u27Var.G();
                } else {
                    w8d w8dVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = md6.M0(2131744946, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131744947, null);
                    boolean[] zArr = new boolean[1];
                    u27Var = this;
                    alertDialog$Builder.j(md6.M0(2131747363, null), new st2(u27Var, zArr, w8dVar2, false, (byte) 19));
                    alertDialog$Builder.g(md6.M0(2131752532, null), new fi6(u27Var, zArr, (byte) 12));
                    u27Var.K0.showDialog(bfVar, new ch(u27Var, zArr, (byte) 11));
                }
            } else {
                u27Var = this;
            }
        }
        if (u27Var.A0 == null) {
            u27Var.z0 = true;
            u27Var.X = null;
        } else {
            if (cu3Var != null) {
                cu3Var.E(true);
            }
            u27Var.T(true, u27Var.A0, u27Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        w8d w8dVar = this.A0;
        if (w8dVar == null || (str4 = w8dVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            w8d w8dVar2 = this.A0;
            cu3 cu3Var = this.Z;
            if (w8dVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    cu3Var.B(false);
                }
            }
            o27 o27Var = this.C0;
            if (o27Var != null) {
                pm.r(o27Var);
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
                if (cu3Var != null) {
                    cu3Var.E(false);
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
                if (cu3Var != null) {
                    cu3Var.E(false);
                    return;
                }
                return;
            }
            if (cu3Var != null) {
                if (this.A0 != null) {
                    cu3Var.E(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    cu3Var.E(false);
                }
            }
            rd7 w1 = rd7.w1(this.f);
            hg7 c0 = hg7.c0(this.f);
            this.v0 = str2;
            o27 o27Var2 = new o27(this, str2, str, w1, c0);
            this.C0 = o27Var2;
            pm.i3(o27Var2, 400L);
        }
    }

    public final void T(boolean z, w8d w8dVar, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            cu3 cu3Var = this.Z;
            if (cu3Var != null) {
                cu3Var.E(false);
                return;
            }
            return;
        }
        if (str == null || w8dVar == null) {
            this.v0 = null;
            return;
        }
        if (w8dVar.bot_inline_geo && this.D0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        qm8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(w8dVar.id);
        sb.append("_");
        sb.append((!w8dVar.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        hg7 c0 = hg7.c0(this.f);
        li6 li6Var = new li6(this, str, z, w8dVar, str2, c0, sb2);
        long j = w8dVar.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            c0.P(sb2, li6Var);
            return;
        }
        xae xaeVar = new xae();
        xaeVar.bot = rd7.w1(this.f).u1(w8dVar);
        xaeVar.query = str;
        xaeVar.offset = str2;
        if (w8dVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            h0c h0cVar = new h0c();
            xaeVar.geo_point = h0cVar;
            h0cVar.lat = pm.c0(this.D0.getLatitude());
            xaeVar.geo_point._long = pm.c0(this.D0.getLongitude());
        }
        if (pth.B(this.n)) {
            xaeVar.peer = new z2c();
        } else {
            xaeVar.peer = rd7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(xaeVar, li6Var, 2);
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
        r28.Z.B(false);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [cu3] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [w8d] */
    /* JADX WARN: Type inference failed for: r11v58, types: [w8d] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [d89, java.lang.Object, u27] */
    /* JADX WARN: Type inference failed for: r5v16, types: [s27] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList, xj6] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, w8d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        ku1 ku1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        s27 s27Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        jlb O0;
        nlb nlbVar;
        int i6;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        jlb jlbVar;
        long j3;
        jlb jlbVar2;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        jlb jlbVar3 = this.p0;
        ku1 ku1Var2 = this.K0;
        if (ku1Var2 != null) {
            jlbVar3 = ku1Var2.e;
            ku1Var2.l();
        }
        jlb jlbVar4 = jlbVar3;
        yh6 yh6Var = this.t0;
        if (yh6Var != null) {
            pm.r(yh6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        q27 q27Var = this.I;
        if (q27Var != null) {
            pm.r(q27Var);
            this.I = null;
        }
        dt6 dt6Var = this.J0;
        if (dt6Var != null) {
            pm.r(dt6Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > rd7.w1(this.f).x1()) {
            S(null, null);
            this.Z.B(false);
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
            j04 j04Var = this.r0;
            if (j04Var != null) {
                j04Var.a();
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
        boolean z8 = (z7 && (lw3.h(str) || lw3.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            pn[] pnVarArr = (pn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pn.class);
            z8 = (pnVarArr == null || pnVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (jlbVar4 == null || lc2.t(jlbVar4))) {
            this.G0.clear();
            int i11 = yda.C;
            if (i11 == 2 || !z8) {
                if (this.s0 && i11 == 2) {
                    this.s0 = false;
                    this.Z.B(false);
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
            boolean z9 = rd7.w1(this.f).r4.i1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new dt6((u27) this, charSequence, i2, arrayList2, z, z2);
                ut6.e0(this.f).Z0(false, true, false, 0);
                ut6.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = ut6.e0(this.f).j0[0];
                ArrayList arrayList5 = ut6.e0(this.f).j0[2];
                int min = Math.min(20, arrayList4.size());
                int i12 = 0;
                for (int i13 = 0; i13 < min; i13++) {
                    dsb dsbVar = (dsb) arrayList4.get(i13);
                    if (O(dsbVar, this.H0)) {
                        E(dsbVar, "recent");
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
                    dsb dsbVar2 = (dsb) arrayList5.get(i15);
                    if (O(dsbVar2, this.H0)) {
                        E(dsbVar2, "fav");
                    }
                }
                ut6.e0(this.f).E(0);
                HashMap hashMap = ut6.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new p27(arrayList5, arrayList4));
                }
            }
            if (yda.C == 0 || z6) {
                String str10 = this.H0;
                mce mceVar = new mce();
                mceVar.emoticon = str;
                mceVar.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(mceVar, new fx3(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (yda.C != 0 || this.E0.size() >= 5) {
                    H();
                    this.Z.B(this.G0.isEmpty());
                    this.s0 = true;
                } else {
                    this.Z.B(false);
                    this.s0 = false;
                }
                f();
            } else if (this.s0) {
                this.Z.B(false);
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
            } else if (!this.c || (ku1Var = this.K0) == null || ku1Var.h != null || (!(jlbVar4 == null || lc2.t(jlbVar4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            rd7 w1 = rd7.w1(this.f);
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
                            if (lc2.V(jlbVar4) && !TextUtils.isEmpty(lc2.K(false, jlbVar4))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            jv9 jv9Var = this.x;
                            if (!jv9Var.s) {
                                hg7.c0(jv9Var.m).a.b(new gv9(jv9Var, (byte) 0));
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
                    r5.a(r11, str12, jlbVar4);
                }
                s27Var = this.L;
                if (s27Var != null) {
                    s27Var.a(1, this.J, jlbVar4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                s27Var = this.L;
                if (s27Var != null) {
                }
            }
            if (c == 65535) {
                this.B0 = r11;
                this.V = null;
                this.Z.B(r11);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        hv9 hv9Var = (hv9) arrayList10.get(i18);
                        if (hv9Var != null && (str6 = hv9Var.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(hv9Var.a);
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
                    this.Z.B((this.M.isEmpty() && this.J == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = pm.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            ut6.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        ut6.e0(this.f).X(this.S, sb.toString(), false, new m27(this), yda.D && yhf.h(this.f).p());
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
                    igb igbVar = (igb) this.a0.n(i19);
                    for (int i20 = 0; i20 < igbVar.commands.size(); i20++) {
                        fgb fgbVar = igbVar.commands.get(i20);
                        if (fgbVar != null && (str5 = fgbVar.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + fgbVar.command);
                            arrayList12.add(fgbVar.description);
                            arrayList13.add(w1.b2(Long.valueOf(igbVar.user_id)));
                            arrayList14.add(Boolean.valueOf(fgbVar.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !pth.B(this.n)) {
                    ku1 ku1Var3 = this.K0;
                    if (ku1Var3.k4 == 0 && ku1Var3.l() != null && !this.K0.l().bot && !hif.B(this.K0.l()) && !hif.C(this.K0.l().id)) {
                        p29 f = p29.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            o29 o29Var = (o29) f.b.get(i21);
                            if (!p29.g(o29Var.b)) {
                                String lowerCase3 = o29Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || pm.N3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(o29Var);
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
                        this.Z.B(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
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
                this.Z.B(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                return;
            }
            this.B0 = r11;
            this.V = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long d1 = ((n57) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            xj6 xj6Var = new xj6();
            xj6 xj6Var2 = new xj6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(ut6.e0(this.f).n1);
            if (jlbVar4 == null || (!lc2.p0(jlbVar4) && !lc2.V(jlbVar4))) {
                arrayList17.addAll(ut6.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new ia6((byte) 15));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                z1d z1dVar = (z1d) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(pth.n(z1dVar.peer)), z1dVar);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    w8d b2 = w1.b2(Long.valueOf(((z1d) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = hif.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            xj6Var.k(b2.id, b2);
                            xj6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            ku1 ku1Var4 = this.K0;
            if (ku1Var4 != null) {
                jlbVar4 = ku1Var4.e;
                j = ku1Var4.w4;
            } else {
                nlb nlbVar2 = this.w;
                if (nlbVar2 != null) {
                    jlbVar4 = w1.O0(Long.valueOf(nlbVar2.id));
                }
                j = 0;
            }
            ?? f2 = yhf.h(this.f).f();
            if (jlbVar4 != null && (nlbVar = this.w) != null && nlbVar.participants != null && (!lc2.T(jlbVar4) || jlbVar4.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        i6 = i27;
                        if (i6 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(jlbVar4);
                                } else {
                                    String str13 = jlbVar4.title;
                                    p = lc2.K(false, jlbVar4);
                                    j2 = j;
                                    jlbVar2 = jlbVar4;
                                    jlbVar = f2;
                                    j3 = -jlbVar4.id;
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
                            jlbVar = f2;
                        } else {
                            qnb qnbVar = this.w.participants.participants.get(i6);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? b22 = w1.b2(Long.valueOf(qnbVar.user_id));
                            if (b22 != 0 && !hif.D(b22) && xj6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = hif.p(b22);
                                    str8 = str14;
                                    jlbVar = f2;
                                    j3 = b22.id;
                                    jlbVar2 = b22;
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
                            jlbVar = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z11;
                        j2 = j;
                        i6 = i27;
                        jlbVar = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = hif.p(f2);
                        j2 = j;
                        jlb jlbVar5 = f2;
                        j3 = f2.id;
                        i6 = i27;
                        jlbVar = jlbVar5;
                        jlbVar2 = jlbVar5;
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
                            if (wu2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(jlbVar2);
                            xj6Var2.k(j3, jlbVar2);
                        }
                    }
                    int i28 = i6 + 1;
                    j = j2;
                    f2 = jlbVar;
                    i26 = -2;
                    i27 = i28;
                    z11 = z5;
                }
            }
            boolean z12 = z11;
            long j4 = j;
            if (this.q0) {
                ArrayList arrayList19 = rd7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((krb) arrayList19.get(i29)).id > 0) {
                        w8d b23 = w1.b2(Long.valueOf(((krb) arrayList19.get(i29)).id));
                        if (b23 != null && !hif.D(b23) && xj6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = hif.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && wu2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    xj6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((krb) arrayList19.get(i29)).id))) != null && O0.username != null && xj6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                xj6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new p27(xj6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((jlbVar4 == null || !jlbVar4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(xj6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                yh6 yh6Var2 = new yh6(this, arrayList16, xj6Var2, (byte) 22);
                this.t0 = yh6Var2;
                pm.i3(yh6Var2, 1000L);
            } else {
                W(xj6Var2, arrayList16, true);
            }
            q27 q27Var2 = new q27(this, jlbVar4, lowerCase4, j4, arrayList16, xj6Var2, w1);
            this.I = q27Var2;
            pm.i3(q27Var2, 200L);
        }
    }

    public final void V(nlb nlbVar) {
        ku1 ku1Var;
        jlb jlbVar;
        this.f = yhf.w0;
        this.w = nlbVar;
        if (!this.l0 && this.A0 != null && (ku1Var = this.K0) != null && (jlbVar = ku1Var.e) != null) {
            boolean t = lc2.t(jlbVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.B(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(xj6 xj6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof jlb) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof w8d) {
                    w8d w8dVar = (w8d) tLObject;
                    if (w8dVar.bot || hif.C(w8dVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = xj6Var;
        yh6 yh6Var = this.t0;
        if (yh6Var != null) {
            pm.r(yh6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.B(!this.y.isEmpty());
        }
    }

    @Override // d89
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // d89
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dt6 dt6Var;
        if (i == jq7.a2 || i == jq7.b2) {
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
                this.Z.B(K() > 0);
                return;
            }
            return;
        }
        if (i == jq7.Z0) {
            dt6 dt6Var2 = this.J0;
            if (dt6Var2 != null) {
                pm.h3(dt6Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == jq7.z0 && ((Integer) objArr[0]).intValue() == 0 && (dt6Var = this.J0) != null) {
            pm.h3(dt6Var);
            this.J0 = null;
        }
    }

    @Override // d89
    public final void f() {
        qt6 qt6Var;
        String str;
        String str2;
        int i = this.Q0;
        cu3 cu3Var = this.Z;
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
                        if (!(obj instanceof o29)) {
                            if (obj != obj2 && ((!(obj instanceof t27) || !(obj2 instanceof t27) || ((t27) obj).a != ((t27) obj2).a) && ((!(obj instanceof w8d) || !(obj2 instanceof w8d) || ((w8d) obj).id != ((w8d) obj2).id) && ((!(obj instanceof jlb) || !(obj2 instanceof jlb) || ((jlb) obj).id != ((jlb) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof qt6) && (obj2 instanceof qt6) && (str = (qt6Var = (qt6) obj).b) != null) {
                                    qt6 qt6Var2 = (qt6) obj2;
                                    if (str.equals(qt6Var2.b) && (str2 = qt6Var.a) != null && str2.equals(qt6Var2.a)) {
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
            if (z && cu3Var != null) {
                cu3Var.F();
            }
            this.O0 = objArr;
            return;
        }
        if (cu3Var != null) {
            this.Q0 = K();
            cu3Var.F();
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
        ku1 ku1Var;
        mlb mlbVar;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 == 4) {
            m0b m0bVar = (m0b) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            t27 t27Var = (t27) this.E0.get(i2);
            dsb dsbVar = t27Var.a;
            Object obj = t27Var.b;
            ln8 ln8Var = m0bVar.n;
            vf0 vf0Var = m0bVar.a;
            m0bVar.c = obj;
            boolean k4 = n57.k4(dsbVar);
            m0bVar.s = k4;
            if (k4) {
                ln8Var.setColor(eve.v0(null, eve.X5, false));
                ln8Var.L = true;
                ln8Var.M = false;
                ln8Var.invalidate();
            }
            qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
            aeb e = iuh.e(dsbVar, eve.U6, 1.0f, m0bVar.w);
            if (!n57.p(dsbVar)) {
                f = 1.0f;
                if (e == null) {
                    vf0Var.n(vo5.c(y, dsbVar), null, "webp", null, m0bVar.c);
                } else if (y != null) {
                    vf0Var.n(vo5.c(y, dsbVar), null, "webp", e, m0bVar.c);
                } else {
                    vf0Var.n(vo5.b(dsbVar), null, "webp", e, m0bVar.c);
                }
            } else if (e != null) {
                vf0Var.n(vo5.b(dsbVar), "80_80", null, e, m0bVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                vf0Var.j(vo5.b(dsbVar), "80_80", vo5.c(y, dsbVar), null, 0, m0bVar.c);
            } else {
                f = 1.0f;
                vf0Var.n(vo5.b(dsbVar), "80_80", null, null, m0bVar.c);
            }
            m0bVar.b = dsbVar;
            Drawable background = m0bVar.getBackground();
            if (background != null) {
                background.setAlpha(jq7.G3);
                fwe.x(m0bVar, background, eve.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (m0bVar.s) {
                m0bVar.r = true;
            } else {
                m0bVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ln8Var.getLayoutParams();
            if (yhf.h(yhf.w0).p()) {
                int M = pm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = pm.M(8.0f);
                layoutParams.rightMargin = pm.M(8.0f);
                ln8Var.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
            } else {
                int M2 = pm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                ln8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            }
            ln8Var.setLocked(!yhf.h(yhf.w0).p());
            pm.Y3(ln8Var, m0bVar.r, 0.9f, true, false);
            m0bVar.invalidate();
            m0bVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            jlb jlbVar = this.K0.e;
            if (jlbVar != null) {
                if (!lc2.N(jlbVar) && (mlbVar = jlbVar.default_banned_rights) != null && mlbVar.send_inline) {
                    textView.setText(md6.M0(2131749203, null));
                    return;
                } else if (pm.F1(jlbVar.banned_rights)) {
                    textView.setText(md6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(md6.a0("AttachInlineRestricted", null, 2131753921, md6.v(jlbVar.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            k29 k29Var = (k29) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            k29Var.a((o29) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            zwb zwbVar = this.X;
            boolean z = (zwbVar == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((su0) view).setText(zwbVar != null ? zwbVar.text : this.Y.text);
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
                ((ew2) view).e((ghb) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            s27 s27Var = (s27) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.K = s27Var;
            } else {
                this.L = s27Var;
            }
            jlb jlbVar2 = this.p0;
            if (jlbVar2 == null && (ku1Var = this.K0) != null) {
                jlbVar2 = ku1Var.e;
            }
            s27Var.a(i4, str, jlbVar2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        l27 l27Var = (l27) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof w8d) {
                l27Var.setUser((w8d) tLObject);
            } else if (tLObject instanceof jlb) {
                l27Var.setChat((jlb) tLObject);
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
                        w8d w8dVar = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (w8d) this.T.get(i2);
                        ArrayList arrayList9 = this.U;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.U.get(i2)).booleanValue();
                        String str3 = (String) this.N.get(i2);
                        k27 k27Var = l27Var.b;
                        TextView textView2 = l27Var.c;
                        md0 md0Var = l27Var.d;
                        l27Var.a();
                        vf0 vf0Var2 = l27Var.a;
                        if (w8dVar != null) {
                            vf0Var2.setVisibility(0);
                            md0Var.p(w8dVar);
                            u9d u9dVar = w8dVar.photo;
                            if (u9dVar == null || u9dVar.photo_small == null) {
                                vf0Var2.setImageDrawable(md0Var);
                            } else {
                                vf0Var2.h(w8dVar, md0Var);
                            }
                        } else {
                            vf0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            jm2 jm2Var = new jm2(R.drawable.mini_ephemeral_hidden_14, 0);
                            jm2Var.a(eve.u6);
                            jm2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            k27Var.setText(spannableStringBuilder);
                        } else {
                            k27Var.setText(str3);
                        }
                        textView2.setText(lw3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    l27Var.setEmojiSuggestion((qt6) this.R.get(i2));
                }
            } else {
                l27Var.setText((String) this.M.get(i2));
            }
        }
        l27Var.setDivider(false);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ave aveVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    su0 su0Var = new su0(context);
                    TextView textView = new TextView(context);
                    su0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    fwe.X(textView, eve.of, null);
                    textView.setTypeface(pm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(md6.a0 ? 5 : 3);
                    su0Var.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = su0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    fwe.X(textView2, eve.t6, aveVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new s27(aveVar, context, z);
                    } else if (i != 7) {
                        m0b m0bVar = new m0b(context);
                        m0bVar.w = aveVar;
                        vf0 vf0Var = new vf0(context);
                        m0bVar.a = vf0Var;
                        vf0Var.setAspectFit(true);
                        vf0Var.setLayerNum(1);
                        m0bVar.addView(vf0Var, f2i.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        m0bVar.setFocusable(true);
                        ln8 ln8Var = new ln8(1, null, context);
                        m0bVar.n = ln8Var;
                        ln8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                        ln8Var.setImageReceiver(vf0Var.getImageReceiver());
                        m0bVar.addView(ln8Var, f2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = m0bVar;
                    } else {
                        View m62Var = new m62(context, (byte) 14);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? eve.q1(0.15f, -1) : eve.u0(eve.U6, aveVar));
                        if (!z) {
                            fwe.x(m62Var, colorDrawable, eve.U6, aveVar, PorterDuff.Mode.SRC_IN);
                        }
                        mm2 mm2Var = new mm2(colorDrawable, eve.X0(context, R.drawable.greydivider, eve.u0(eve.V6, aveVar)), 0, 0);
                        mm2Var.x = true;
                        m62Var.setBackground(mm2Var);
                        view = m62Var;
                    }
                } else {
                    view = new k29(aveVar, context, false);
                }
            } else {
                ew2 ew2Var = new ew2(context);
                ew2Var.setDelegate(new m27(this));
                view2 = ew2Var;
            }
            view = view2;
        } else {
            l27 l27Var = new l27(context, aveVar);
            l27Var.setIsDarkTheme(false);
            view = l27Var;
        }
        return new k79(view);
    }
}
