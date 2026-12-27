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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ue7 extends no9 implements a38 {
    public TLRPC.User A0;
    public boolean B0;
    public ne7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public fv6 H;
    public String H0;
    public qe7 I;
    public int I0;
    public String J;
    public p47 J0;
    public se7 K;
    public rx1 K0;
    public se7 L;
    public final krd L0;
    public ArrayList M;
    public ArrayList N;
    public final t5f N0;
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
    public n3c X;
    public o3c Y;
    public final ze7 Z;
    public fv6 a0;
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
    public TLRPC.Chat p0;
    public final long r;
    public d74 r0;
    public final boolean s;
    public boolean s0;
    public rt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final oda x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = mfe.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final me7 M0 = new me7(this, new le7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public ue7(Context context, long j, long j2, ze7 ze7Var, krd krdVar, boolean z) {
        this.L0 = krdVar;
        this.h = context;
        this.Z = ze7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        oda odaVar = new oda(true);
        this.x = odaVar;
        odaVar.a = new zo4((Object) this, (byte) 19);
        t5f t5fVar = (t5f) new fx0(e38.f(this.f), this).b;
        t5fVar.b(e38.Z0);
        t5fVar.b(e38.z0);
        this.N0 = t5fVar;
        t5fVar.b(e38.a2);
        t5fVar.b(e38.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                String str2 = documentAttribute.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (mfe.h(this.f).p() || !vh7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new te7(str, document));
                this.F0.put(str2, document);
                d74 d74Var = this.r0;
                if (d74Var != null) {
                    d74Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (mfe.h(this.f).p() || !vh7.i4(document))) {
                int size2 = document.attributes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        obj = documentAttribute.stickerset;
                        break;
                    }
                    i2++;
                }
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new te7(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        rx1 rx1Var = this.K0;
        if (rx1Var == null || rx1Var.getParentActivity() == null) {
            return;
        }
        if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        TLRPC.User user = this.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        this.M0.n();
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            te7 te7Var = (te7) this.E0.get(i);
            TLRPC.PhotoSize y = hk4.y(te7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                hk4.I(this.f);
                if (!hk4.M(y, "webp", true, true).exists()) {
                    arrayList.add(hk4.t("webp", y));
                    hk4.I(this.f).Y(oz5.c(y, te7Var.a), te7Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final n3c I() {
        TLRPC.User user = this.A0;
        if (user == null || user.id == this.W) {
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
        TLRPC.User user = null;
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
                o3c o3cVar = this.Y;
                if (o3cVar == null) {
                    n3c n3cVar = this.X;
                    if (n3cVar != null) {
                        if (i == 0) {
                            return n3cVar;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return o3cVar;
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
                                if (arrayList9 == null || (this.k0 == 1 && !(this.w instanceof TLRPC.TL_channelFull))) {
                                    str = (String) this.N.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    user = (TLRPC.User) this.T.get(i);
                                    str = String.format("%s@%s", this.N.get(i), user != null ? zfe.p(user) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new re7(str, user != null ? user.id : 0L);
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
            return ((te7) this.E0.get(i)).a;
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
        return ((te7) this.E0.get(i)).b;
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
        me7 me7Var = this.M0;
        if (me7Var != null) {
            me7Var.o();
        }
        ne7 ne7Var = this.C0;
        if (ne7Var != null) {
            an.r(ne7Var);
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
        TLRPC.User user = this.A0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.D0 = location;
        location.setLatitude(-1000.0d);
        this.D0.setLongitude(-1000.0d);
        T(true, this.A0, this.v0, "");
    }

    public final void R(TLRPC.User user) {
        ue7 ue7Var;
        rx1 rx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        ze7 ze7Var = this.Z;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            ue7Var = this;
            ue7Var.A0 = null;
            ue7Var.X = null;
            ue7Var.l0 = true;
        } else {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            rx1 rx1Var2 = this.K0;
            if (rx1Var2 != null && (chat = rx1Var2.e) != null) {
                boolean t = yg2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    ze7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (kq7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (rx1Var = this.K0) == null || rx1Var.getParentActivity() == null) {
                    ue7Var = this;
                    ue7Var.G();
                } else {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = qo6.M0(2131744979, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    ue7Var = this;
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new wy2(ue7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new tt6(ue7Var, zArr, (byte) 12));
                    ue7Var.K0.showDialog(dfVar, new bh(ue7Var, zArr, (byte) 11));
                }
            } else {
                ue7Var = this;
            }
        }
        if (ue7Var.A0 == null) {
            ue7Var.z0 = true;
            ue7Var.X = null;
        } else {
            if (ze7Var != null) {
                ze7Var.b(true);
            }
            ue7Var.T(true, ue7Var.A0, ue7Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            ze7 ze7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    ze7Var.a(false);
                }
            }
            ne7 ne7Var = this.C0;
            if (ne7Var != null) {
                an.r(ne7Var);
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
                this.M0.o();
                this.z0 = false;
                if (ze7Var != null) {
                    ze7Var.b(false);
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
                if (ze7Var != null) {
                    ze7Var.b(false);
                    return;
                }
                return;
            }
            if (ze7Var != null) {
                if (this.A0 != null) {
                    ze7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    ze7Var.b(false);
                }
            }
            kq7 w1 = kq7.w1(this.f);
            at7 b0 = at7.b0(this.f);
            this.v0 = str2;
            ne7 ne7Var2 = new ne7(this, str2, str, w1, b0);
            this.C0 = ne7Var2;
            an.i3(ne7Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            ze7 ze7Var = this.Z;
            if (ze7Var != null) {
                ze7Var.b(false);
                return;
            }
            return;
        }
        if (str == null || user == null) {
            this.v0 = null;
            return;
        }
        if (user.bot_inline_geo && this.D0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        g19.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        at7 b0 = at7.b0(this.f);
        qt6 qt6Var = new qt6(this, str, z, user, str2, b0, sb2);
        long j = user.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            b0.O(sb2, qt6Var);
            return;
        }
        v6d v6dVar = new v6d();
        v6dVar.bot = kq7.w1(this.f).u1(user);
        v6dVar.query = str;
        v6dVar.offset = str2;
        if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            v6dVar.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = an.c0(this.D0.getLatitude());
            v6dVar.geo_point._long = an.c0(this.D0.getLongitude());
        }
        if (dm3.B(this.n)) {
            v6dVar.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            v6dVar.peer = kq7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(v6dVar, qt6Var, 2);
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
        r28.Z.a(false);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [ze7] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v58, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, to9, ue7] */
    /* JADX WARN: Type inference failed for: r5v16, types: [se7] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [fv6, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, org.telegram.tgnet.TLRPC$User] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        rx1 rx1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        se7 se7Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        TLRPC.Chat O0;
        TLRPC.ChatFull chatFull;
        int i6;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        TLRPC.Chat chat;
        long j3;
        TLRPC.Chat chat2;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        TLRPC.Chat chat3 = this.p0;
        rx1 rx1Var2 = this.K0;
        if (rx1Var2 != null) {
            chat3 = rx1Var2.e;
            rx1Var2.j();
        }
        TLRPC.Chat chat4 = chat3;
        rt6 rt6Var = this.t0;
        if (rt6Var != null) {
            an.r(rt6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        qe7 qe7Var = this.I;
        if (qe7Var != null) {
            an.r(qe7Var);
            this.I = null;
        }
        p47 p47Var = this.J0;
        if (p47Var != null) {
            an.r(p47Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > kq7.w1(this.f).x1()) {
            S(null, null);
            this.Z.a(false);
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
            d74 d74Var = this.r0;
            if (d74Var != null) {
                d74Var.a();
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
        boolean z8 = (z7 && (p24.h(str) || p24.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            ao[] aoVarArr = (ao[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ao.class);
            z8 = (aoVarArr == null || aoVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (chat4 == null || yg2.t(chat4))) {
            this.G0.clear();
            int i11 = pxa.C;
            if (i11 == 2 || !z8) {
                if (this.s0 && i11 == 2) {
                    this.s0 = false;
                    this.Z.a(false);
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
            boolean z9 = kq7.w1(this.f).r4.h1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new p47((ue7) this, charSequence, i2, arrayList2, z, z2);
                q57.e0(this.f).Z0(false, true, false, 0);
                q57.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = q57.e0(this.f).j0[0];
                ArrayList arrayList5 = q57.e0(this.f).j0[2];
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
                q57.e0(this.f).E(0);
                HashMap hashMap = q57.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new oe7(arrayList5, arrayList4));
                }
            }
            if (pxa.C == 0 || z6) {
                String str10 = this.H0;
                k8d k8dVar = new k8d();
                k8dVar.emoticon = str;
                k8dVar.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(k8dVar, new l34(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (pxa.C != 0 || this.E0.size() >= 5) {
                    H();
                    this.Z.a(this.G0.isEmpty());
                    this.s0 = true;
                } else {
                    this.Z.a(false);
                    this.s0 = false;
                }
                f();
            } else if (this.s0) {
                this.Z.a(false);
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
            } else if (!this.c || (rx1Var = this.K0) == null || rx1Var.h != null || (!(chat4 == null || yg2.t(chat4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            kq7 w1 = kq7.w1(this.f);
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
                            if (yg2.V(chat4) && !TextUtils.isEmpty(yg2.K(chat4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            oda odaVar = this.x;
                            if (!odaVar.s) {
                                at7.b0(odaVar.m).a.b(new lda(odaVar, (byte) 0));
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
                    r5.a(r11, str12, chat4);
                }
                se7Var = this.L;
                if (se7Var != null) {
                    se7Var.a(1, this.J, chat4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                se7Var = this.L;
                if (se7Var != null) {
                }
            }
            if (c == 65535) {
                this.B0 = r11;
                this.V = null;
                this.Z.a(r11);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        mda mdaVar = (mda) arrayList10.get(i18);
                        if (mdaVar != null && (str6 = mdaVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(mdaVar.a);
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
                    this.Z.a((this.M.isEmpty() && this.J == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = an.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            q57.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        q57.e0(this.f).X(this.S, sb.toString(), false, new ke7(this), pxa.D && mfe.h(this.f).p());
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
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.a0.n(i19);
                    for (int i20 = 0; i20 < botInfo.commands.size(); i20++) {
                        TLRPC.BotCommand botCommand = botInfo.commands.get(i20);
                        if (botCommand != null && (str5 = botCommand.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + botCommand.command);
                            arrayList12.add(botCommand.description);
                            arrayList13.add(w1.b2(Long.valueOf(botInfo.user_id)));
                            arrayList14.add(Boolean.valueOf(botCommand.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !dm3.B(this.n)) {
                    rx1 rx1Var3 = this.K0;
                    if (rx1Var3.k4 == 0 && rx1Var3.j() != null && !this.K0.j().bot && !zfe.B(this.K0.j()) && !zfe.C(this.K0.j().id)) {
                        pi9 f = pi9.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            oi9 oi9Var = (oi9) f.b.get(i21);
                            if (!pi9.g(oi9Var.b)) {
                                String lowerCase3 = oi9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || an.N3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(oi9Var);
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
                        this.Z.a(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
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
                this.Z.a(arrayList11.isEmpty() || !((arrayList3 = this.Q) == null || arrayList3.isEmpty()));
                return;
            }
            this.B0 = r11;
            this.V = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long d1 = ((vh7) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            fv6 fv6Var = new fv6();
            fv6 fv6Var2 = new fv6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(q57.e0(this.f).n1);
            if (chat4 == null || (!yg2.p0(chat4) && !yg2.V(chat4))) {
                arrayList17.addAll(q57.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new cm6((byte) 11));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                t9c t9cVar = (t9c) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(dm3.n(t9cVar.peer)), t9cVar);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    TLRPC.User b2 = w1.b2(Long.valueOf(((t9c) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = zfe.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            fv6Var.k(b2.id, b2);
                            fv6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            rx1 rx1Var4 = this.K0;
            if (rx1Var4 != null) {
                chat4 = rx1Var4.e;
                j = rx1Var4.w4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat4 = w1.O0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            ?? f2 = mfe.h(this.f).f();
            if (chat4 != null && (chatFull = this.w) != null && chatFull.participants != null && (!yg2.T(chat4) || chat4.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        i6 = i27;
                        if (i6 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(chat4);
                                } else {
                                    String str13 = chat4.title;
                                    p = yg2.K(chat4, false);
                                    j2 = j;
                                    chat2 = chat4;
                                    chat = f2;
                                    j3 = -chat4.id;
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
                            chat = f2;
                        } else {
                            TLRPC.ChatParticipant chatParticipant = this.w.participants.participants.get(i6);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? b22 = w1.b2(Long.valueOf(chatParticipant.user_id));
                            if (b22 != 0 && !zfe.D(b22) && fv6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = zfe.p(b22);
                                    str8 = str14;
                                    chat = f2;
                                    j3 = b22.id;
                                    chat2 = b22;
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
                            chat = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z11;
                        j2 = j;
                        i6 = i27;
                        chat = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = zfe.p(f2);
                        j2 = j;
                        TLRPC.Chat chat5 = f2;
                        j3 = f2.id;
                        i6 = i27;
                        chat = chat5;
                        chat2 = chat5;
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
                            if (b03.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(chat2);
                            fv6Var2.k(j3, chat2);
                        }
                    }
                    int i28 = i6 + 1;
                    j = j2;
                    f2 = chat;
                    i26 = -2;
                    i27 = i28;
                    z11 = z5;
                }
            }
            boolean z12 = z11;
            long j4 = j;
            if (this.q0) {
                ArrayList arrayList19 = kq7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((TLRPC.Dialog) arrayList19.get(i29)).id > 0) {
                        TLRPC.User b23 = w1.b2(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i29)).id));
                        if (b23 != null && !zfe.D(b23) && fv6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = zfe.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && b03.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    fv6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i29)).id))) != null && O0.username != null && fv6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                fv6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new pe7(fv6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((chat4 == null || !chat4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(fv6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                rt6 rt6Var2 = new rt6((Object) this, (Object) arrayList16, (Object) fv6Var2, (byte) 21);
                this.t0 = rt6Var2;
                an.i3(rt6Var2, 1000L);
            } else {
                W(fv6Var2, arrayList16, true);
            }
            qe7 qe7Var2 = new qe7(this, chat4, lowerCase4, j4, arrayList16, fv6Var2, w1);
            this.I = qe7Var2;
            an.i3(qe7Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        rx1 rx1Var;
        TLRPC.Chat chat;
        this.f = mfe.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (rx1Var = this.K0) != null && (chat = rx1Var.e) != null) {
            boolean t = yg2.t(chat);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.a(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(fv6 fv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || zfe.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = fv6Var;
        rt6 rt6Var = this.t0;
        if (rt6Var != null) {
            an.r(rt6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.a(!this.y.isEmpty());
        }
    }

    @Override // to9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // to9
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        p47 p47Var;
        if (i == e38.a2 || i == e38.b2) {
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
                this.Z.a(K() > 0);
                return;
            }
            return;
        }
        if (i == e38.Z0) {
            p47 p47Var2 = this.J0;
            if (p47Var2 != null) {
                an.h3(p47Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == e38.z0 && ((Integer) objArr[0]).intValue() == 0 && (p47Var = this.J0) != null) {
            an.h3(p47Var);
            this.J0 = null;
        }
    }

    @Override // to9
    public final void f() {
        m57 m57Var;
        String str;
        String str2;
        int i = this.Q0;
        ze7 ze7Var = this.Z;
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
                        if (!(obj instanceof oi9)) {
                            if (obj != obj2 && ((!(obj instanceof te7) || !(obj2 instanceof te7) || ((te7) obj).a != ((te7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof m57) && (obj2 instanceof m57) && (str = (m57Var = (m57) obj).b) != null) {
                                    m57 m57Var2 = (m57) obj2;
                                    if (str.equals(m57Var2.b) && (str2 = m57Var.a) != null && str2.equals(m57Var2.a)) {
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
            if (z && ze7Var != null) {
                ze7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (ze7Var != null) {
            this.Q0 = K();
            ze7Var.c();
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        rx1 rx1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 4) {
            cmb cmbVar = (cmb) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            te7 te7Var = (te7) this.E0.get(i2);
            TLRPC.Document document = te7Var.a;
            Object obj = te7Var.b;
            b29 b29Var = cmbVar.n;
            vg0 vg0Var = cmbVar.a;
            cmbVar.c = obj;
            boolean i4 = vh7.i4(document);
            cmbVar.s = i4;
            if (i4) {
                b29Var.setColor(ord.v0(null, ord.X5, false));
                b29Var.L = true;
                b29Var.M = false;
                b29Var.invalidate();
            }
            TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
            j0c f2 = bw3.f(document, ord.U6, 1.0f, cmbVar.w);
            if (!vh7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    vg0Var.o(oz5.c(y, document), null, "webp", null, cmbVar.c);
                } else if (y != null) {
                    vg0Var.o(oz5.c(y, document), null, "webp", f2, cmbVar.c);
                } else {
                    vg0Var.o(oz5.b(document), null, "webp", f2, cmbVar.c);
                }
            } else if (f2 != null) {
                vg0Var.o(oz5.b(document), "80_80", null, f2, cmbVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                vg0Var.j(oz5.b(document), "80_80", oz5.c(y, document), null, 0, cmbVar.c);
            } else {
                f = 1.0f;
                vg0Var.o(oz5.b(document), "80_80", null, null, cmbVar.c);
            }
            cmbVar.b = document;
            Drawable background = cmbVar.getBackground();
            if (background != null) {
                background.setAlpha(e38.G3);
                qsd.x(cmbVar, background, ord.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (cmbVar.s) {
                cmbVar.r = true;
            } else {
                cmbVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b29Var.getLayoutParams();
            if (mfe.h(mfe.w0).p()) {
                int M = an.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = an.M(8.0f);
                layoutParams.rightMargin = an.M(8.0f);
                b29Var.setPadding(an.M(f), an.M(f), an.M(f), an.M(f));
            } else {
                int M2 = an.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            }
            b29Var.setLocked(!mfe.h(mfe.w0).p());
            an.Y3(b29Var, cmbVar.r, 0.9f, true, false);
            cmbVar.invalidate();
            cmbVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!yg2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(qo6.M0(2131749203, null));
                    return;
                } else if (an.F1(chat.banned_rights)) {
                    textView.setText(qo6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(qo6.a0("AttachInlineRestricted", null, 2131753921, qo6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            ki9 ki9Var = (ki9) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            ki9Var.a((oi9) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            n3c n3cVar = this.X;
            boolean z = (n3cVar == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((gw0) view).setText(n3cVar != null ? n3cVar.text : this.Y.text);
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
                ((l13) view).e((TLRPC.BotInlineResult) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            se7 se7Var = (se7) view;
            int i5 = i2 + 2;
            if (i5 == 0) {
                this.K = se7Var;
            } else {
                this.L = se7Var;
            }
            TLRPC.Chat chat2 = this.p0;
            if (chat2 == null && (rx1Var = this.K0) != null) {
                chat2 = rx1Var.e;
            }
            se7Var.a(i5, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        je7 je7Var = (je7) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                je7Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                je7Var.setChat((TLRPC.Chat) tLObject);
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
                        TLRPC.User user = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (TLRPC.User) this.T.get(i2);
                        ArrayList arrayList9 = this.U;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.U.get(i2)).booleanValue();
                        String str3 = (String) this.N.get(i2);
                        ac acVar = je7Var.b;
                        TextView textView2 = je7Var.c;
                        je0 je0Var = je7Var.d;
                        je7Var.a();
                        vg0 vg0Var2 = je7Var.a;
                        if (user != null) {
                            vg0Var2.setVisibility(0);
                            je0Var.q(user);
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                vg0Var2.setImageDrawable(je0Var);
                            } else {
                                vg0Var2.g(user, je0Var);
                            }
                        } else {
                            vg0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            hr2 hr2Var = new hr2(R.drawable.mini_ephemeral_hidden_14, 0);
                            hr2Var.a(ord.u6);
                            hr2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            acVar.setText(spannableStringBuilder);
                        } else {
                            acVar.setText(str3);
                        }
                        textView2.setText(p24.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    je7Var.setEmojiSuggestion((m57) this.R.get(i2));
                }
            } else {
                je7Var.setText((String) this.M.get(i2));
            }
        }
        je7Var.setDivider(false);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        krd krdVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    gw0 gw0Var = new gw0(context);
                    TextView textView = new TextView(context);
                    gw0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    qsd.X(textView, ord.of, null);
                    textView.setTypeface(an.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(qo6.a0 ? 5 : 3);
                    gw0Var.addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = gw0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(textView2, ord.t6, krdVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new se7(krdVar, context, z);
                    } else if (i != 7) {
                        cmb cmbVar = new cmb(context);
                        cmbVar.w = krdVar;
                        vg0 vg0Var = new vg0(context);
                        cmbVar.a = vg0Var;
                        vg0Var.setAspectFit(true);
                        vg0Var.setLayerNum(1);
                        cmbVar.addView(vg0Var, tzg.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        cmbVar.setFocusable(true);
                        b29 b29Var = new b29(1, null, context);
                        cmbVar.n = b29Var;
                        b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                        b29Var.setImageReceiver(vg0Var.getImageReceiver());
                        cmbVar.addView(b29Var, tzg.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = cmbVar;
                    } else {
                        View ga2Var = new ga2(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? ord.q1(0.15f, -1) : ord.u0(ord.U6, krdVar));
                        if (!z) {
                            qsd.x(ga2Var, colorDrawable, ord.U6, krdVar, PorterDuff.Mode.SRC_IN);
                        }
                        kr2 kr2Var = new kr2(colorDrawable, ord.X0(context, R.drawable.greydivider, ord.u0(ord.V6, krdVar)), 0, 0);
                        kr2Var.x = true;
                        ga2Var.setBackground(kr2Var);
                        view = ga2Var;
                    }
                } else {
                    view = new ki9(krdVar, context, false);
                }
            } else {
                l13 l13Var = new l13(context);
                l13Var.setDelegate(new ke7(this));
                view2 = l13Var;
            }
            view = view2;
        } else {
            je7 je7Var = new je7(context, krdVar);
            je7Var.setIsDarkTheme(false);
            view = je7Var;
        }
        return new yn9(view);
    }
}
