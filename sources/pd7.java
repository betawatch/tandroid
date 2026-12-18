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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pd7 extends an9 implements r18 {
    public TLRPC.User A0;
    public boolean B0;
    public id7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public cu6 H;
    public String H0;
    public ld7 I;
    public int I0;
    public String J;
    public n37 J0;
    public nd7 K;
    public zw1 K0;
    public nd7 L;
    public final f6c L0;
    public ArrayList M;
    public ArrayList N;
    public final zpa N0;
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
    public TLRPC.TL_inlineBotSwitchPM X;
    public TLRPC.TL_inlineBotWebView Y;
    public final ud7 Z;
    public cu6 a0;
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
    public c64 r0;
    public final boolean s;
    public boolean s0;
    public qs6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final ica x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = ztc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final hd7 M0 = new hd7(this, new gd7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public pd7(Context context, long j, long j2, ud7 ud7Var, f6c f6cVar, boolean z) {
        this.L0 = f6cVar;
        this.h = context;
        this.Z = ud7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        ica icaVar = new ica(true);
        this.x = icaVar;
        icaVar.a = new br4((Object) this, (byte) 18);
        zpa zpaVar = (zpa) new lw0(v18.f(this.f), this).b;
        zpaVar.c(v18.Z0);
        zpaVar.c(v18.z0);
        this.N0 = zpaVar;
        zpaVar.c(v18.a2);
        zpaVar.c(v18.b2);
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

    @Override // an9
    public final boolean D(co9 co9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (ztc.h(this.f).p() || !ug7.b4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new od7(str, document));
                this.F0.put(str2, document);
                c64 c64Var = this.r0;
                if (c64Var != null) {
                    c64Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (ztc.h(this.f).p() || !ug7.b4(document))) {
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
                this.E0.add(new od7(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        zw1 zw1Var = this.K0;
        if (zw1Var == null || zw1Var.getParentActivity() == null) {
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
            od7 od7Var = (od7) this.E0.get(i);
            TLRPC.PhotoSize x = kj4.x(od7Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                kj4.H(this.f);
                if (!kj4.L(x, "webp", true, true).exists()) {
                    arrayList.add(kj4.s("webp", x));
                    kj4.H(this.f).X(qy5.c(x, od7Var.a), od7Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final TLRPC.TL_inlineBotSwitchPM I() {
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
                TLRPC.TL_inlineBotWebView tL_inlineBotWebView = this.Y;
                if (tL_inlineBotWebView == null) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.X;
                    if (tL_inlineBotSwitchPM != null) {
                        if (i == 0) {
                            return tL_inlineBotSwitchPM;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.V.get(i);
                    }
                } else if (i == 0) {
                    return tL_inlineBotWebView;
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
                                    str = String.format("%s@%s", this.N.get(i), user != null ? muc.p(user) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new md7(str, user != null ? user.id : 0L);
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
            return ((od7) this.E0.get(i)).a;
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
        return ((od7) this.E0.get(i)).b;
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
        hd7 hd7Var = this.M0;
        if (hd7Var != null) {
            hd7Var.o();
        }
        id7 id7Var = this.C0;
        if (id7Var != null) {
            cm.r(id7Var);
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
        pd7 pd7Var;
        zw1 zw1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        ud7 ud7Var = this.Z;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            pd7Var = this;
            pd7Var.A0 = null;
            pd7Var.X = null;
            pd7Var.l0 = true;
        } else {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            zw1 zw1Var2 = this.K0;
            if (zw1Var2 != null && (chat = zw1Var2.e) != null) {
                boolean t = dg2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    ud7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (ep7.s1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (zw1Var = this.K0) == null || zw1Var.getParentActivity() == null) {
                    pd7Var = this;
                    pd7Var.G();
                } else {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = on6.M0(2131745021, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131745022, null);
                    boolean[] zArr = new boolean[1];
                    pd7Var = this;
                    alertDialog$Builder.j(on6.M0(2131747437, null), new by2(pd7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(on6.M0(2131752564, null), new mt6(pd7Var, zArr, (byte) 10));
                    pd7Var.K0.showDialog(eeVar, new cg(pd7Var, zArr, (byte) 11));
                }
            } else {
                pd7Var = this;
            }
        }
        if (pd7Var.A0 == null) {
            pd7Var.z0 = true;
            pd7Var.X = null;
        } else {
            if (ud7Var != null) {
                ud7Var.b(true);
            }
            pd7Var.T(true, pd7Var.A0, pd7Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            ud7 ud7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    ud7Var.a(false);
                }
            }
            id7 id7Var = this.C0;
            if (id7Var != null) {
                cm.r(id7Var);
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
                if (ud7Var != null) {
                    ud7Var.b(false);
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
                if (ud7Var != null) {
                    ud7Var.b(false);
                    return;
                }
                return;
            }
            if (ud7Var != null) {
                if (this.A0 != null) {
                    ud7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    ud7Var.b(false);
                }
            }
            ep7 s1 = ep7.s1(this.f);
            sr7 a0 = sr7.a0(this.f);
            this.v0 = str2;
            id7 id7Var2 = new id7(this, str2, str, s1, a0);
            this.C0 = id7Var2;
            cm.g3(id7Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            ud7 ud7Var = this.Z;
            if (ud7Var != null) {
                ud7Var.b(false);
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
        wz8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        sr7 a0 = sr7.a0(this.f);
        fd7 fd7Var = new fd7(this, str, z, user, str2, a0, sb2);
        long j = user.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            a0.N(sb2, fd7Var);
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = ep7.s1(this.f).q1(user);
        tL_messages_getInlineBotResults.query = str;
        tL_messages_getInlineBotResults.offset = str2;
        if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            tL_messages_getInlineBotResults.flags |= 1;
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = cm.c0(this.D0.getLatitude());
            tL_messages_getInlineBotResults.geo_point._long = cm.c0(this.D0.getLongitude());
        }
        if (gl3.B(this.n)) {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            tL_messages_getInlineBotResults.peer = ep7.s1(this.f).j1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, fd7Var, 2);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [ud7] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v58, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [gn9, java.lang.Object, pd7] */
    /* JADX WARN: Type inference failed for: r5v16, types: [nd7] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [cu6, java.util.ArrayList] */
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
        zw1 zw1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        nd7 nd7Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        TLRPC.Chat M0;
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
        zw1 zw1Var2 = this.K0;
        if (zw1Var2 != null) {
            chat3 = zw1Var2.e;
            zw1Var2.j();
        }
        TLRPC.Chat chat4 = chat3;
        qs6 qs6Var = this.t0;
        if (qs6Var != null) {
            cm.r(qs6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        ld7 ld7Var = this.I;
        if (ld7Var != null) {
            cm.r(ld7Var);
            this.I = null;
        }
        n37 n37Var = this.J0;
        if (n37Var != null) {
            cm.r(n37Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > ep7.s1(this.f).t1()) {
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
            c64 c64Var = this.r0;
            if (c64Var != null) {
                c64Var.a();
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
        boolean z8 = (z7 && (m14.h(str) || m14.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            cn[] cnVarArr = (cn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cn.class);
            z8 = (cnVarArr == null || cnVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (chat4 == null || dg2.t(chat4))) {
            this.G0.clear();
            int i11 = hwa.D;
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
            boolean z9 = ep7.s1(this.f).q4.a1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new n37((pd7) this, charSequence, i2, arrayList2, z, z2);
                l47.d0(this.f).Y0(false, true, false, 0);
                l47.d0(this.f).Y0(false, true, false, 2);
                ArrayList arrayList4 = l47.d0(this.f).j0[0];
                ArrayList arrayList5 = l47.d0(this.f).j0[2];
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
                l47.d0(this.f).D(0);
                HashMap hashMap = l47.d0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new jd7(arrayList5, arrayList4));
                }
            }
            if (hwa.D == 0 || z6) {
                String str10 = this.H0;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                tL_messages_getStickers.emoticon = str;
                tL_messages_getStickers.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getStickers, new i24(this, str10, (byte) 28));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (hwa.D != 0 || this.E0.size() >= 5) {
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
            } else if (!this.c || (zw1Var = this.K0) == null || zw1Var.h != null || (!(chat4 == null || dg2.t(chat4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            ep7 s1 = ep7.s1(this.f);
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
                            if (dg2.V(chat4) && !TextUtils.isEmpty(dg2.K(chat4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            ica icaVar = this.x;
                            if (!icaVar.s) {
                                sr7.a0(icaVar.m).a.b(new fca(icaVar, (byte) 0));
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
                nd7Var = this.L;
                if (nd7Var != null) {
                    nd7Var.a(1, this.J, chat4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                nd7Var = this.L;
                if (nd7Var != null) {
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
                        gca gcaVar = (gca) arrayList10.get(i18);
                        if (gcaVar != null && (str6 = gcaVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(gcaVar.a);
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
                        String[] G0 = cm.G0();
                        if (!Arrays.equals(G0, this.S)) {
                            l47.d0(this.f).O(G0, false);
                        }
                        this.S = G0;
                        l47.d0(this.f).W(this.S, sb.toString(), false, new ed7(this), hwa.E && ztc.h(this.f).p());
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
                            arrayList13.add(s1.X1(Long.valueOf(botInfo.user_id)));
                            arrayList14.add(Boolean.valueOf(botCommand.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !gl3.B(this.n)) {
                    zw1 zw1Var3 = this.K0;
                    if (zw1Var3.j4 == 0 && zw1Var3.j() != null && !this.K0.j().bot && !muc.B(this.K0.j()) && !muc.C(this.K0.j().id)) {
                        bh9 f = bh9.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            ah9 ah9Var = (ah9) f.b.get(i21);
                            if (!bh9.g(ah9Var.b)) {
                                String lowerCase3 = ah9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || cm.L3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(ah9Var);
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
                    long a1 = ((ug7) arrayList2.get(i22)).a1();
                    if (a1 > 0 && !arrayList15.contains(Long.valueOf(a1))) {
                        arrayList15.add(Long.valueOf(a1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            cu6 cu6Var = new cu6();
            cu6 cu6Var2 = new cu6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(l47.d0(this.f).n1);
            if (chat4 == null || (!dg2.p0(chat4) && !dg2.V(chat4))) {
                arrayList17.addAll(l47.d0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new al6((byte) 11));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(gl3.n(tL_topPeer.peer)), tL_topPeer);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList18.get(i25)).peer.user_id));
                    if (X1 != null) {
                        String p2 = muc.p(X1);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(X1);
                            cu6Var.k(X1.id, X1);
                            cu6Var2.k(X1.id, X1);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            zw1 zw1Var4 = this.K0;
            if (zw1Var4 != null) {
                chat4 = zw1Var4.e;
                j = zw1Var4.v4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat4 = s1.M0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            ?? f2 = ztc.h(this.f).f();
            if (chat4 != null && (chatFull = this.w) != null && chatFull.participants != null && (!dg2.T(chat4) || chat4.megagroup)) {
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
                                    p = dg2.K(chat4, false);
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
                            ?? X12 = s1.X1(Long.valueOf(chatParticipant.user_id));
                            if (X12 != 0 && !muc.D(X12) && cu6Var.h(X12.id) < 0) {
                                if (lowerCase4.length() != 0 || X12.deleted) {
                                    str7 = X12.first_name;
                                    String str14 = X12.last_name;
                                    p = muc.p(X12);
                                    str8 = str14;
                                    chat = f2;
                                    j3 = X12.id;
                                    chat2 = X12;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    arrayList16.add(X12);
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
                        p = muc.p(f2);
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
                            if (gz2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(chat2);
                            cu6Var2.k(j3, chat2);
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
                ArrayList arrayList19 = ep7.s1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((TLRPC.Dialog) arrayList19.get(i29)).id > 0) {
                        TLRPC.User X13 = s1.X1(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i29)).id));
                        if (X13 != null && !muc.D(X13) && cu6Var.h(X13.id) < 0) {
                            if (lowerCase4.length() != 0 || X13.deleted) {
                                String str15 = X13.first_name;
                                String str16 = X13.last_name;
                                String p3 = muc.p(X13);
                                long j5 = X13.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && gz2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(X13);
                                    cu6Var2.k(j5, X13);
                                }
                            } else {
                                arrayList16.add(X13);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (M0 = s1.M0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i29)).id))) != null && M0.username != null && cu6Var.h(M0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(M0);
                        } else {
                            String str17 = M0.title;
                            String str18 = M0.username;
                            long j6 = M0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(M0);
                                cu6Var2.k(j6, M0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new kd7(cu6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((chat4 == null || !chat4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(cu6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                qs6 qs6Var2 = new qs6((Object) this, (Object) arrayList16, (Object) cu6Var2, (byte) 18);
                this.t0 = qs6Var2;
                cm.g3(qs6Var2, 1000L);
            } else {
                W(cu6Var2, arrayList16, true);
            }
            ld7 ld7Var2 = new ld7(this, chat4, lowerCase4, j4, arrayList16, cu6Var2, s1);
            this.I = ld7Var2;
            cm.g3(ld7Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        zw1 zw1Var;
        TLRPC.Chat chat;
        this.f = ztc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (zw1Var = this.K0) != null && (chat = zw1Var.e) != null) {
            boolean t = dg2.t(chat);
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

    public final void W(cu6 cu6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || muc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = cu6Var;
        qs6 qs6Var = this.t0;
        if (qs6Var != null) {
            cm.r(qs6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.a(!this.y.isEmpty());
        }
    }

    @Override // gn9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // gn9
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n37 n37Var;
        if (i == v18.a2 || i == v18.b2) {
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
        if (i == v18.Z0) {
            n37 n37Var2 = this.J0;
            if (n37Var2 != null) {
                cm.f3(n37Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == v18.z0 && ((Integer) objArr[0]).intValue() == 0 && (n37Var = this.J0) != null) {
            cm.f3(n37Var);
            this.J0 = null;
        }
    }

    @Override // gn9
    public final void f() {
        h47 h47Var;
        String str;
        String str2;
        int i = this.Q0;
        ud7 ud7Var = this.Z;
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
                        if (!(obj instanceof ah9)) {
                            if (obj != obj2 && ((!(obj instanceof od7) || !(obj2 instanceof od7) || ((od7) obj).a != ((od7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof h47) && (obj2 instanceof h47) && (str = (h47Var = (h47) obj).b) != null) {
                                    h47 h47Var2 = (h47) obj2;
                                    if (str.equals(h47Var2.b) && (str2 = h47Var.a) != null && str2.equals(h47Var2.a)) {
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
            if (z && ud7Var != null) {
                ud7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (ud7Var != null) {
            this.Q0 = K();
            ud7Var.c();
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        zw1 zw1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 4) {
            mkb mkbVar = (mkb) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            od7 od7Var = (od7) this.E0.get(i2);
            TLRPC.Document document = od7Var.a;
            Object obj = od7Var.b;
            r09 r09Var = mkbVar.n;
            xf0 xf0Var = mkbVar.a;
            mkbVar.c = obj;
            boolean b4 = ug7.b4(document);
            mkbVar.s = b4;
            if (b4) {
                r09Var.setColor(j6c.v0(null, j6c.X5, false));
                r09Var.L = true;
                r09Var.M = false;
                r09Var.invalidate();
            }
            TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
            oyb f2 = av3.f(document, j6c.U6, 1.0f, mkbVar.w);
            if (!ug7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    xf0Var.o(qy5.c(x, document), null, "webp", null, mkbVar.c);
                } else if (x != null) {
                    xf0Var.o(qy5.c(x, document), null, "webp", f2, mkbVar.c);
                } else {
                    xf0Var.o(qy5.b(document), null, "webp", f2, mkbVar.c);
                }
            } else if (f2 != null) {
                xf0Var.o(qy5.b(document), "80_80", null, f2, mkbVar.c);
                f = 1.0f;
            } else if (x != null) {
                f = 1.0f;
                xf0Var.j(qy5.b(document), "80_80", qy5.c(x, document), null, 0, mkbVar.c);
            } else {
                f = 1.0f;
                xf0Var.o(qy5.b(document), "80_80", null, null, mkbVar.c);
            }
            mkbVar.b = document;
            Drawable background = mkbVar.getBackground();
            if (background != null) {
                background.setAlpha(v18.G3);
                m7c.x(mkbVar, background, j6c.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (mkbVar.s) {
                mkbVar.r = true;
            } else {
                mkbVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r09Var.getLayoutParams();
            if (ztc.h(ztc.w0).p()) {
                int M = cm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = cm.M(8.0f);
                layoutParams.rightMargin = cm.M(8.0f);
                r09Var.setPadding(cm.M(f), cm.M(f), cm.M(f), cm.M(f));
            } else {
                int M2 = cm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            }
            r09Var.setLocked(!ztc.h(ztc.w0).p());
            cm.W3(r09Var, mkbVar.r, 0.9f, true, false);
            mkbVar.invalidate();
            mkbVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!dg2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(on6.M0(2131749246, null));
                    return;
                } else if (cm.E1(chat.banned_rights)) {
                    textView.setText(on6.M0(2131753952, null));
                    return;
                } else {
                    textView.setText(on6.a0("AttachInlineRestricted", null, 2131753953, on6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            wg9 wg9Var = (wg9) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            wg9Var.a((ah9) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.X;
            boolean z = (tL_inlineBotSwitchPM == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((mv0) view).setText(tL_inlineBotSwitchPM != null ? tL_inlineBotSwitchPM.text : this.Y.text);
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
                ((r03) view).e((TLRPC.BotInlineResult) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            nd7 nd7Var = (nd7) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.K = nd7Var;
            } else {
                this.L = nd7Var;
            }
            TLRPC.Chat chat2 = this.p0;
            if (chat2 == null && (zw1Var = this.K0) != null) {
                chat2 = zw1Var.e;
            }
            nd7Var.a(i4, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        dd7 dd7Var = (dd7) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                dd7Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                dd7Var.setChat((TLRPC.Chat) tLObject);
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
                        ac acVar = dd7Var.b;
                        TextView textView2 = dd7Var.c;
                        ld0 ld0Var = dd7Var.d;
                        dd7Var.a();
                        xf0 xf0Var2 = dd7Var.a;
                        if (user != null) {
                            xf0Var2.setVisibility(0);
                            ld0Var.q(user);
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                xf0Var2.setImageDrawable(ld0Var);
                            } else {
                                xf0Var2.g(user, ld0Var);
                            }
                        } else {
                            xf0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            mq2 mq2Var = new mq2(R.drawable.mini_ephemeral_hidden_14, 0);
                            mq2Var.a(j6c.u6);
                            mq2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            acVar.setText(spannableStringBuilder);
                        } else {
                            acVar.setText(str3);
                        }
                        textView2.setText(m14.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    dd7Var.setEmojiSuggestion((h47) this.R.get(i2));
                }
            } else {
                dd7Var.setText((String) this.M.get(i2));
            }
        }
        dd7Var.setDivider(false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        f6c f6cVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    mv0 mv0Var = new mv0(context);
                    TextView textView = new TextView(context);
                    mv0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    m7c.X(textView, j6c.of, null);
                    textView.setTypeface(cm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(on6.a0 ? 5 : 3);
                    mv0Var.addView(textView, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = mv0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    m7c.X(textView2, j6c.t6, f6cVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new nd7(f6cVar, context, z);
                    } else if (i != 7) {
                        mkb mkbVar = new mkb(context);
                        mkbVar.w = f6cVar;
                        xf0 xf0Var = new xf0(context);
                        mkbVar.a = xf0Var;
                        xf0Var.setAspectFit(true);
                        xf0Var.setLayerNum(1);
                        mkbVar.addView(xf0Var, zdf.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        mkbVar.setFocusable(true);
                        r09 r09Var = new r09(1, null, context);
                        mkbVar.n = r09Var;
                        r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                        r09Var.setImageReceiver(xf0Var.getImageReceiver());
                        mkbVar.addView(r09Var, zdf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = mkbVar;
                    } else {
                        View q92Var = new q92(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? j6c.p1(0.15f, -1) : j6c.u0(j6c.U6, f6cVar));
                        if (!z) {
                            m7c.x(q92Var, colorDrawable, j6c.U6, f6cVar, PorterDuff.Mode.SRC_IN);
                        }
                        pq2 pq2Var = new pq2(colorDrawable, j6c.V0(context, R.drawable.greydivider, j6c.u0(j6c.V6, f6cVar)), 0, 0);
                        pq2Var.x = true;
                        q92Var.setBackground(pq2Var);
                        view = q92Var;
                    }
                } else {
                    view = new wg9(f6cVar, context, false);
                }
            } else {
                r03 r03Var = new r03(context);
                r03Var.setDelegate(new ed7(this));
                view2 = r03Var;
            }
            view = view2;
        } else {
            dd7 dd7Var = new dd7(context, f6cVar);
            dd7Var.setIsDarkTheme(false);
            view = dd7Var;
        }
        return new lm9(view);
    }
}
