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
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b97 extends ai9 implements tw7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public kp6 E;
    public String E0;
    public x87 F;
    public int F0;
    public String G;
    public uy6 G0;
    public z87 H;
    public zv1 H0;
    public z87 I;
    public final k0c I0;
    public ArrayList J;
    public ArrayList K;
    public final xcd K0;
    public ArrayList L;
    public Object[] L0;
    public String M;
    public ArrayList N;
    public ArrayList O;
    public String[] P;
    public ArrayList Q;
    public ArrayList R;
    public ArrayList S;
    public long T;
    public TLRPC.TL_inlineBotSwitchPM U;
    public TLRPC.TL_inlineBotWebView V;
    public final g97 W;
    public kp6 X;
    public int Y;
    public int Z;
    public String a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public ArrayList e0;
    public final Context h;
    public int h0;
    public int j0;
    public int k0;
    public boolean l0;
    public TLRPC.Chat m0;
    public long n;
    public h34 o0;
    public boolean p0;
    public vn6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final m6a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public u87 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = znc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final t87 J0 = new t87(this, new s87(this));
    public boolean M0 = false;
    public int N0 = -1;

    public b97(Context context, long j, long j2, g97 g97Var, k0c k0cVar, boolean z) {
        this.I0 = k0cVar;
        this.h = context;
        this.W = g97Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        m6a m6aVar = new m6a(true);
        this.x = m6aVar;
        m6aVar.a = new pr4((Object) this, (byte) 18);
        xcd xcdVar = (xcd) new tv0(xw7.f(this.f), this).b;
        xcdVar.b(xw7.Z0);
        xcdVar.b(xw7.z0);
        this.K0 = xcdVar;
        xcdVar.b(xw7.a2);
        xcdVar.b(xw7.b2);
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

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return (this.x0 == null || this.i0) && this.B0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (znc.h(this.f).p() || !fc7.g4(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new a97(str, document));
                this.C0.put(str2, document);
                h34 h34Var = this.o0;
                if (h34Var != null) {
                    h34Var.a();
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
            HashMap hashMap = this.C0;
            if ((hashMap == null || !hashMap.containsKey(str2)) && (znc.h(this.f).p() || !fc7.g4(document))) {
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
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new a97(obj, document));
                this.C0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        zv1 zv1Var = this.H0;
        if (zv1Var == null || zv1Var.getParentActivity() == null) {
            return;
        }
        if (this.H0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            this.H0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        TLRPC.User user = this.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        this.J0.n();
    }

    public final void H() {
        if (this.B0 == null) {
            return;
        }
        ArrayList arrayList = this.D0;
        arrayList.clear();
        int min = Math.min(6, this.B0.size());
        for (int i = 0; i < min; i++) {
            a97 a97Var = (a97) this.B0.get(i);
            TLRPC.PhotoSize y = uf4.y(a97Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                uf4.I(this.f);
                if (!uf4.M(y, "webp", true, true).exists()) {
                    arrayList.add(uf4.t("webp", y));
                    uf4.I(this.f).Y(gu5.c(y, a97Var.a), a97Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final TLRPC.TL_inlineBotSwitchPM I() {
        TLRPC.User user = this.x0;
        if (user == null || user.id == this.T) {
            return this.U;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0083, code lost:
    
        if (r6.K != null) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(int i) {
        String str;
        TLRPC.User user = null;
        if (this.G != null) {
            if (i >= 2) {
                i -= 2;
            }
            return null;
        }
        ArrayList arrayList = this.B0;
        if (arrayList == null) {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                TLRPC.TL_inlineBotWebView tL_inlineBotWebView = this.V;
                if (tL_inlineBotWebView == null) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.U;
                    if (tL_inlineBotSwitchPM != null) {
                        if (i == 0) {
                            return tL_inlineBotSwitchPM;
                        }
                    }
                    if (i >= 0 && i < arrayList2.size()) {
                        return this.S.get(i);
                    }
                } else if (i == 0) {
                    return tL_inlineBotWebView;
                }
                i--;
                if (i >= 0) {
                    return this.S.get(i);
                }
            } else {
                ArrayList arrayList3 = this.y;
                if (arrayList3 == null) {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 == null) {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 == null) {
                            ArrayList arrayList6 = this.N;
                            if (arrayList6 != null) {
                                if (i >= 0 && i < arrayList6.size()) {
                                    return this.N.get(i);
                                }
                                ArrayList arrayList7 = this.N;
                                if (arrayList7 != null) {
                                    i -= arrayList7.size();
                                }
                            }
                            ArrayList arrayList8 = this.K;
                            if (arrayList8 != null && i >= 0 && i < arrayList8.size()) {
                                ArrayList arrayList9 = this.Q;
                                if (arrayList9 == null || (this.h0 == 1 && !(this.w instanceof TLRPC.TL_channelFull))) {
                                    str = (String) this.K.get(i);
                                } else if (arrayList9.get(i) != null) {
                                    user = (TLRPC.User) this.Q.get(i);
                                    str = String.format("%s@%s", this.K.get(i), user != null ? moc.p(user) : "");
                                } else {
                                    str = String.format("%s", this.K.get(i));
                                }
                                ArrayList arrayList10 = this.R;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new y87(str, user != null ? user.id : 0L);
                            }
                        } else if (i >= 0 && i < arrayList5.size()) {
                            return this.O.get(i);
                        }
                    } else if (i >= 0 && i < arrayList4.size()) {
                        return this.J.get(i);
                    }
                } else if (i >= 0 && i < arrayList3.size()) {
                    return this.y.get(i);
                }
            }
        } else if (i >= 0 && i < arrayList.size()) {
            return ((a97) this.B0.get(i)).a;
        }
        return null;
    }

    public final int K() {
        int size;
        int i = 1;
        if (this.x0 != null && !this.i0) {
            return 1;
        }
        int i2 = this.G != null ? 2 : 0;
        ArrayList arrayList = this.B0;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                if (this.U == null && this.V == null) {
                    i = 0;
                }
                return size2 + i + i2;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.J;
                if (arrayList4 != null) {
                    size = arrayList4.size();
                } else {
                    if (this.K != null || this.N != null) {
                        ArrayList arrayList5 = this.N;
                        int size3 = arrayList5 == null ? 0 : arrayList5.size();
                        ArrayList arrayList6 = this.K;
                        return size3 + (arrayList6 != null ? arrayList6.size() : 0) + i2;
                    }
                    ArrayList arrayList7 = this.O;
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
        if (this.G != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.B0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((a97) this.B0.get(i)).b;
    }

    public final int M(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        return this.S != null ? (this.U == null && this.V == null) ? i : i - 1 : i;
    }

    public final boolean N() {
        return this.B0 != null;
    }

    public final void P() {
        t87 t87Var = this.J0;
        if (t87Var != null) {
            t87Var.o();
        }
        u87 u87Var = this.z0;
        if (u87Var != null) {
            bm.r(u87Var);
            this.z0 = null;
        }
        if (this.u0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
            this.u0 = 0;
        }
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        this.x0 = null;
        this.U = null;
        this.i0 = true;
        this.r0 = null;
        this.s0 = null;
        this.w0 = false;
        this.K0.a();
    }

    public final void Q() {
        TLRPC.User user = this.x0;
        if (user == null || !user.bot_inline_geo) {
            return;
        }
        Location location = new Location("network");
        this.A0 = location;
        location.setLatitude(-1000.0d);
        this.A0.setLongitude(-1000.0d);
        T(true, this.x0, this.s0, "");
    }

    public final void R(TLRPC.User user) {
        b97 b97Var;
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        g97 g97Var = this.W;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            b97Var = this;
            b97Var.x0 = null;
            b97Var.U = null;
            b97Var.i0 = true;
        } else {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            zv1 zv1Var2 = this.H0;
            if (zv1Var2 != null && (chat = zv1Var2.e) != null) {
                boolean t = bf2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    g97Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                if (pk7.u1(this.f).Z3.getBoolean("inlinegeo_" + this.x0.id, false) || (zv1Var = this.H0) == null || zv1Var.getParentActivity() == null) {
                    b97Var = this;
                    b97Var.G();
                } else {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = wi6.M0(2131745007, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131745008, null);
                    boolean[] zArr = new boolean[1];
                    b97Var = this;
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new tw2(b97Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new yo6(b97Var, zArr, (byte) 10));
                    b97Var.H0.showDialog(deVar, new bg(b97Var, zArr, (byte) 11));
                }
            } else {
                b97Var = this;
            }
        }
        if (b97Var.x0 == null) {
            b97Var.w0 = true;
            b97Var.U = null;
        } else {
            if (g97Var != null) {
                g97Var.b(true);
            }
            b97Var.T(true, b97Var.x0, b97Var.s0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            g97 g97Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                } else {
                    g97Var.a(false);
                }
            }
            u87 u87Var = this.z0;
            if (u87Var != null) {
                bm.r(u87Var);
                this.z0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.r0) != null && !str3.equals(str))) {
                if (this.u0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
                    this.u0 = 0;
                }
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.x0 = null;
                this.U = null;
                this.i0 = true;
                this.r0 = null;
                this.s0 = null;
                this.J0.o();
                this.w0 = false;
                if (g97Var != null) {
                    g97Var.b(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.s0 = null;
                if (g97Var != null) {
                    g97Var.b(false);
                    return;
                }
                return;
            }
            if (g97Var != null) {
                if (this.x0 != null) {
                    g97Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    g97Var.b(false);
                }
            }
            pk7 u1 = pk7.u1(this.f);
            en7 a0 = en7.a0(this.f);
            this.s0 = str2;
            u87 u87Var2 = new u87(this, str2, str, u1, a0);
            this.z0 = u87Var2;
            bm.h3(u87Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        if (!this.i0 || !this.d) {
            g97 g97Var = this.W;
            if (g97Var != null) {
                g97Var.b(false);
                return;
            }
            return;
        }
        if (str == null || user == null) {
            this.s0 = null;
            return;
        }
        if (user.bot_inline_geo && this.A0 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.n);
        sb.append("_");
        sb.append(str);
        vu8.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.A0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.A0.getLongitude() + this.A0.getLatitude()));
        String sb2 = sb.toString();
        en7 a0 = en7.a0(this.f);
        un6 un6Var = new un6(this, str, z, user, str2, a0, sb2);
        long j = user.id;
        if (j != this.T) {
            this.U = null;
            this.T = j;
        }
        if (z) {
            a0.N(sb2, un6Var);
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = pk7.u1(this.f).s1(user);
        tLMethod_messages_getInlineBotResults.query = str;
        tLMethod_messages_getInlineBotResults.offset = str2;
        if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = bm.c0(this.A0.getLatitude());
            tLMethod_messages_getInlineBotResults.geo_point._long = bm.c0(this.A0.getLongitude());
        }
        if (qi3.B(this.n)) {
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            tLMethod_messages_getInlineBotResults.peer = pk7.u1(this.f).l1(this.n);
        }
        this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, un6Var, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x06f1, code lost:
    
        if (r17.toLowerCase().startsWith(r3) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0704, code lost:
    
        if (r14.toLowerCase().startsWith(r3) != false) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0714, code lost:
    
        if (r15.toLowerCase().startsWith(r3) != false) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x06a6, code lost:
    
        if (r13.user_id == r11.id) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x03cd, code lost:
    
        if (r6 != ':') goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x03e5, code lost:
    
        if (r27.w != null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03e7, code lost:
    
        if (r12 == 0) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03e9, code lost:
    
        r27.a0 = r7;
        r27.d0 = r3;
        r27.e0 = r4;
        r27.W.a(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03f5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x03f6, code lost:
    
        r27.Y = r12;
        r27.Z = r13.length() + 1;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x049c, code lost:
    
        r27.Y = r12;
        r27.Z = r13.length() + r14;
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x044b, code lost:
    
        r12 = -1;
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x072d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x04d1  */
    /* JADX WARN: Type inference failed for: r0v60, types: [g97] */
    /* JADX WARN: Type inference failed for: r11v18, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v35, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r14v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r27v0, types: [b97, gi9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17, types: [z87] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.ArrayList, kp6] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r9v42, types: [java.lang.Object, org.telegram.tgnet.TLRPC$User] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        zv1 zv1Var;
        char c;
        int i3;
        String str3;
        String str4;
        boolean z4;
        int i4;
        ?? r5;
        z87 z87Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        TLRPC.Chat M0;
        TLRPC.ChatFull chatFull;
        int i5;
        long j2;
        boolean z5;
        String str7;
        String p;
        String str8;
        TLRPC.Chat chat;
        long j3;
        TLRPC.Chat chat2;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        TLRPC.Chat chat3 = this.m0;
        zv1 zv1Var2 = this.H0;
        if (zv1Var2 != null) {
            chat3 = zv1Var2.e;
            zv1Var2.i();
        }
        TLRPC.Chat chat4 = chat3;
        vn6 vn6Var = this.q0;
        if (vn6Var != null) {
            bm.r(vn6Var);
            this.q0 = null;
        }
        if (this.k0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.k0, true);
            this.k0 = 0;
        }
        x87 x87Var = this.F;
        if (x87Var != null) {
            bm.r(x87Var);
            this.F = null;
        }
        uy6 uy6Var = this.G0;
        if (uy6Var != null) {
            bm.r(uy6Var);
            this.G0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > pk7.u1(this.f).v1()) {
            S(null, null);
            this.W.a(false);
            this.a0 = null;
            this.E0 = null;
            this.B0 = null;
            this.C0 = null;
            f();
            this.p0 = false;
            if (this.F0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.F0, true);
                this.F0 = 0;
            }
            h34 h34Var = this.o0;
            if (h34Var != null) {
                h34Var.a();
                return;
            }
            return;
        }
        int i6 = charSequence2.length() > 0 ? i - 1 : i;
        this.a0 = null;
        this.c0 = z;
        this.b0 = z2;
        StringBuilder sb = new StringBuilder();
        boolean z6 = !z && charSequence2.length() > 0 && charSequence2.length() <= 14;
        if (z6) {
            int length = charSequence2.length();
            z3 = true;
            int i7 = 0;
            CharSequence charSequence3 = charSequence2;
            while (i7 < length) {
                char charAt = charSequence3.charAt(i7);
                int i8 = length - 1;
                char charAt2 = i7 < i8 ? charSequence3.charAt(i7 + 1) : (char) 0;
                if (i7 < i8 && charAt == 55356 && charAt2 >= 57339 && charAt2 <= 57343) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i7), charSequence3.subSequence(i7 + 2, charSequence3.length()));
                    length -= 2;
                } else if (charAt == 65039) {
                    charSequence3 = TextUtils.concat(charSequence3.subSequence(0, i7), charSequence3.subSequence(i7 + 1, charSequence3.length()));
                    length--;
                } else {
                    i7++;
                }
                i7--;
                i7++;
            }
            this.E0 = charSequence3.toString().trim();
            str = charSequence2;
        } else {
            z3 = true;
            str = "";
        }
        boolean z7 = (z6 && (sy3.h(str) || sy3.h(this.E0))) ? z3 : false;
        if (z7 && (charSequence instanceof Spanned)) {
            bn[] bnVarArr = (bn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bn.class);
            z7 = (bnVarArr == null || bnVarArr.length == 0) ? z3 : false;
        }
        if (this.c && z7 && (chat4 == null || bf2.t(chat4))) {
            this.D0.clear();
            int i9 = hqa.C;
            if (i9 == 2 || !z7) {
                if (this.p0 && i9 == 2) {
                    this.p0 = false;
                    this.W.a(false);
                    f();
                    return;
                }
                return;
            }
            this.B0 = null;
            this.C0 = null;
            if (this.F0 != 0) {
                ConnectionsManager.getInstance(this.f).cancelRequest(this.F0, z3);
                this.F0 = 0;
            }
            boolean z8 = pk7.u1(this.f).n4.f1.f;
            if (z8) {
                i2 = i;
                arrayList2 = arrayList;
            } else {
                i2 = i;
                arrayList2 = arrayList;
                this.G0 = new uy6((b97) this, charSequence, i2, arrayList2, z, z2);
                uz6.e0(this.f).Z0(false, true, false, 0);
                uz6.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = uz6.e0(this.f).g0[0];
                ArrayList arrayList5 = uz6.e0(this.f).g0[2];
                int min = Math.min(20, arrayList4.size());
                int i10 = 0;
                for (int i11 = 0; i11 < min; i11++) {
                    TLRPC.Document document = (TLRPC.Document) arrayList4.get(i11);
                    if (O(document, this.E0)) {
                        E(document, "recent");
                        int i12 = i10 + 1;
                        if (i12 >= 5) {
                            break;
                        } else {
                            i10 = i12;
                        }
                    }
                }
                int size = arrayList5.size();
                for (int i13 = 0; i13 < size; i13++) {
                    TLRPC.Document document2 = (TLRPC.Document) arrayList5.get(i13);
                    if (O(document2, this.E0)) {
                        E(document2, "fav");
                    }
                }
                uz6.e0(this.f).E(0);
                HashMap hashMap = uz6.e0(this.f).e0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.E0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.B0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new v87(arrayList5, arrayList4));
                }
            }
            if (hqa.C == 0 || z8) {
                String str10 = this.E0;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                tLMethod_messages_getStickers.emoticon = str;
                tLMethod_messages_getStickers.hash = 0L;
                this.F0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getStickers, new oz3(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.B0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (hqa.C != 0 || this.B0.size() >= 5) {
                    H();
                    this.W.a(this.D0.isEmpty());
                    this.p0 = true;
                } else {
                    this.W.a(false);
                    this.p0 = false;
                }
                f();
            } else if (this.p0) {
                this.W.a(false);
                this.p0 = false;
            }
            c = 4;
            str2 = null;
        } else {
            i2 = i;
            arrayList2 = arrayList;
            if (!z && this.g0 && charSequence2.charAt(0) == '@') {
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
                    int i14 = 1;
                    while (true) {
                        if (i14 >= str3.length()) {
                            str9 = str3;
                            break;
                        }
                        char charAt3 = str3.charAt(i14);
                        if ((charAt3 < '0' || charAt3 > '9') && ((charAt3 < 'a' || charAt3 > 'z') && ((charAt3 < 'A' || charAt3 > 'Z') && charAt3 != '_'))) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
                S(str9, str4);
                str2 = null;
            } else if (!this.c || (zv1Var = this.H0) == null || zv1Var.h != null || (!(chat4 == null || bf2.t(chat4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.x0 == null) {
            pk7 u1 = pk7.u1(this.f);
            String str11 = this.G;
            this.G = str2;
            if (!z) {
                while (true) {
                    if (i6 < 0) {
                        z4 = false;
                        break;
                    }
                    if (i6 < charSequence2.length()) {
                        char charAt4 = charSequence2.charAt(i6);
                        if (i6 != 0) {
                            int i15 = i6 - 1;
                            if (charSequence2.charAt(i15) != ' ') {
                                if (charSequence2.charAt(i15) != '\n') {
                                }
                            }
                        }
                        if (charAt4 == '@') {
                            boolean z9 = this.n0;
                            if (z9 || this.f0 || (this.g0 && i6 == 0)) {
                                break;
                            }
                        } else if (charAt4 == '#') {
                            if (bf2.V(chat4) && !TextUtils.isEmpty(bf2.K(chat4, false))) {
                                String substring2 = charSequence2.substring(i6);
                                this.G = substring2;
                                if (substring2.length() < 4 || !this.G.matches("^[#$][\\p{L}_-]+$")) {
                                    this.G = null;
                                }
                            }
                            m6a m6aVar = this.x;
                            if (!m6aVar.s) {
                                en7.a0(m6aVar.m).a.b(new j6a(m6aVar, (byte) 0));
                                this.a0 = charSequence2;
                                this.d0 = i2;
                                this.e0 = arrayList2;
                                return;
                            }
                            this.Y = i6;
                            this.Z = sb.length() + 1;
                            sb.insert(0, charAt4);
                            z4 = false;
                            c = 1;
                        } else if (i6 != 0 || this.X == null || charAt4 != '/') {
                            if (charAt4 == ':' && sb.length() > 0) {
                                if (" !\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~\n".indexOf(sb.charAt(0)) >= 0) {
                                    i4 = 1;
                                    if (sb.length() > 1) {
                                        break;
                                    }
                                } else {
                                    i4 = 1;
                                    break;
                                }
                            }
                        } else {
                            this.Y = i6;
                            this.Z = sb.length() + 1;
                            c = 2;
                            break;
                        }
                        sb.insert(0, charAt4);
                    }
                    i6--;
                }
            } else {
                sb.append(charSequence2.substring(1));
                this.Y = 0;
                this.Z = sb.length();
                c = 0;
            }
            i6 = -1;
            ?? r14 = 0;
            String str12 = this.G;
            if (str11 == null) {
                if (str12 != null) {
                    p(r14, 2);
                }
                r5 = this.H;
                if (r5 != 0) {
                    r5.a(r14, str12, chat4);
                }
                z87Var = this.I;
                if (z87Var != null) {
                    z87Var.a(1, this.G, chat4);
                }
            } else {
                if (str12 == null) {
                    q(r14, 2);
                }
                r5 = this.H;
                if (r5 != 0) {
                }
                z87Var = this.I;
                if (z87Var != null) {
                }
            }
            if (c == 65535) {
                this.y0 = r14;
                this.S = null;
                this.W.a(r14);
                return;
            }
            if (c != 0) {
                if (c == 1) {
                    ArrayList arrayList9 = new ArrayList();
                    String lowerCase = sb.toString().toLowerCase();
                    ArrayList arrayList10 = this.x.q;
                    for (int i16 = 0; i16 < arrayList10.size(); i16++) {
                        k6a k6aVar = (k6a) arrayList10.get(i16);
                        if (k6aVar != null && (str6 = k6aVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(k6aVar.a);
                        }
                    }
                    this.J = arrayList9;
                    this.B0 = null;
                    this.y = null;
                    this.E = null;
                    this.N = null;
                    this.K = null;
                    this.R = null;
                    this.L = null;
                    this.Q = null;
                    this.O = null;
                    this.y0 = false;
                    this.S = null;
                    f();
                    this.W.a((this.J.isEmpty() && this.G == null) ? false : true);
                    return;
                }
                if (c != 2) {
                    if (c == 3) {
                        String[] H0 = bm.H0();
                        if (!Arrays.equals(H0, this.P)) {
                            uz6.e0(this.f).P(H0, false);
                        }
                        this.P = H0;
                        uz6.e0(this.f).X(this.P, sb.toString(), false, new r87(this), hqa.D && znc.h(this.f).p());
                        return;
                    }
                    if (c == 4) {
                        this.J = null;
                        this.y = null;
                        this.E = null;
                        this.O = null;
                        this.K = null;
                        this.R = null;
                        this.N = null;
                        this.L = null;
                        this.Q = null;
                        return;
                    }
                    return;
                }
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                String lowerCase2 = sb.toString().toLowerCase();
                for (int i17 = 0; i17 < this.X.m(); i17++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.X.n(i17);
                    for (int i18 = 0; i18 < botInfo.commands.size(); i18++) {
                        TLRPC.BotCommand botCommand = botInfo.commands.get(i18);
                        if (botCommand != null && (str5 = botCommand.command) != null && str5.startsWith(lowerCase2)) {
                            arrayList11.add("/" + botCommand.command);
                            arrayList12.add(botCommand.description);
                            arrayList13.add(u1.Z1(Long.valueOf(botInfo.user_id)));
                            arrayList14.add(Boolean.valueOf(botCommand.ephemeral));
                        }
                    }
                }
                if (this.H0 != null && !qi3.B(this.n)) {
                    zv1 zv1Var3 = this.H0;
                    if (zv1Var3.h4 == 0 && zv1Var3.i() != null && !this.H0.i().bot && !moc.B(this.H0.i()) && !moc.C(this.H0.i().id)) {
                        bc9 f = bc9.f(this.f);
                        f.h();
                        this.M = lowerCase2;
                        this.N = new ArrayList();
                        for (int i19 = 0; i19 < f.b.size(); i19++) {
                            ac9 ac9Var = (ac9) f.b.get(i19);
                            if (!bc9.g(ac9Var.b)) {
                                String lowerCase3 = ac9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || bm.M3(lowerCase3).startsWith(lowerCase2)) {
                                    this.N.add(ac9Var);
                                }
                            }
                        }
                        r6 = 0;
                        this.J = r6;
                        this.B0 = r6;
                        this.y = r6;
                        this.E = r6;
                        this.O = r6;
                        this.K = arrayList11;
                        this.L = arrayList12;
                        this.Q = arrayList13;
                        this.R = arrayList14;
                        this.y0 = false;
                        this.S = r6;
                        f();
                        this.W.a(arrayList11.isEmpty() || !((arrayList3 = this.N) == null || arrayList3.isEmpty()));
                        return;
                    }
                }
                r6 = 0;
                this.M = null;
                this.N = null;
                this.J = r6;
                this.B0 = r6;
                this.y = r6;
                this.E = r6;
                this.O = r6;
                this.K = arrayList11;
                this.L = arrayList12;
                this.Q = arrayList13;
                this.R = arrayList14;
                this.y0 = false;
                this.S = r6;
                f();
                this.W.a(arrayList11.isEmpty() || !((arrayList3 = this.N) == null || arrayList3.isEmpty()));
                return;
            }
            this.y0 = r14;
            this.S = null;
            ArrayList arrayList15 = new ArrayList();
            if (arrayList2 != null) {
                for (int i20 = 0; i20 < Math.min(100, arrayList2.size()); i20++) {
                    long d1 = ((fc7) arrayList2.get(i20)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z10 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            kp6 kp6Var = new kp6();
            kp6 kp6Var2 = new kp6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(uz6.e0(this.f).k1);
            if (chat4 == null || (!bf2.p0(chat4) && !bf2.V(chat4))) {
                arrayList17.addAll(uz6.e0(this.f).l1);
            }
            List.-EL.sort(arrayList17, new ig6((byte) 11));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i21 = 0;
            while (i21 < size2) {
                Object obj = arrayList17.get(i21);
                i21++;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(qi3.n(tL_topPeer.peer)), tL_topPeer);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.g0 && i6 == 0 && !arrayList18.isEmpty()) {
                int i22 = 0;
                for (int i23 = 0; i23 < arrayList18.size(); i23++) {
                    TLRPC.User Z1 = u1.Z1(Long.valueOf(((TLRPC.TL_topPeer) arrayList18.get(i23)).peer.user_id));
                    if (Z1 != null) {
                        String p2 = moc.p(Z1);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(Z1);
                            kp6Var.k(Z1.id, Z1);
                            kp6Var2.k(Z1.id, Z1);
                            i22++;
                        }
                        if (i22 == 5) {
                            break;
                        }
                    }
                }
            }
            zv1 zv1Var4 = this.H0;
            if (zv1Var4 != null) {
                chat4 = zv1Var4.e;
                j = zv1Var4.t4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat4 = u1.M0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            ?? f2 = znc.h(this.f).f();
            if (chat4 != null && (chatFull = this.w) != null && chatFull.participants != null && (!bf2.T(chat4) || chat4.megagroup)) {
                int i24 = -2;
                int i25 = -2;
                while (i25 < this.w.participants.participants.size()) {
                    if (i25 != i24) {
                        i5 = i25;
                        if (i5 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(chat4);
                                } else {
                                    String str13 = chat4.title;
                                    p = bf2.K(chat4, false);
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
                            z5 = z10;
                            j2 = j;
                            chat = f2;
                        } else {
                            TLRPC.ChatParticipant chatParticipant = this.w.participants.participants.get(i5);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            ?? Z12 = u1.Z1(Long.valueOf(chatParticipant.user_id));
                            if (Z12 != 0 && !moc.D(Z12) && kp6Var.h(Z12.id) < 0) {
                                if (lowerCase4.length() != 0 || Z12.deleted) {
                                    str7 = Z12.first_name;
                                    String str14 = Z12.last_name;
                                    p = moc.p(Z12);
                                    str8 = str14;
                                    chat = f2;
                                    j3 = Z12.id;
                                    chat2 = Z12;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    arrayList16.add(Z12);
                                }
                            }
                            z5 = z10;
                            chat = f2;
                        }
                    } else if (f2 == null || !z) {
                        z5 = z10;
                        j2 = j;
                        i5 = i25;
                        chat = f2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = moc.p(f2);
                        j2 = j;
                        TLRPC.Chat chat5 = f2;
                        j3 = f2.id;
                        i5 = i25;
                        chat = chat5;
                        chat2 = chat5;
                        if (TextUtils.isEmpty(p)) {
                            z5 = z10;
                        } else {
                            z5 = z10;
                        }
                        if (!TextUtils.isEmpty(str7)) {
                        }
                        if (!TextUtils.isEmpty(str8)) {
                        }
                        if (!z5) {
                            if (yx2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(chat2);
                            kp6Var2.k(j3, chat2);
                        }
                    }
                    int i26 = i5 + 1;
                    j = j2;
                    f2 = chat;
                    i24 = -2;
                    i25 = i26;
                    z10 = z5;
                }
            }
            boolean z11 = z10;
            long j4 = j;
            if (this.n0) {
                ArrayList arrayList19 = pk7.u1(this.f).y;
                for (int i27 = 0; i27 < arrayList19.size(); i27++) {
                    if (((TLRPC.Dialog) arrayList19.get(i27)).id > 0) {
                        TLRPC.User Z13 = u1.Z1(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i27)).id));
                        if (Z13 != null && !moc.D(Z13) && kp6Var.h(Z13.id) < 0) {
                            if (lowerCase4.length() != 0 || Z13.deleted) {
                                String str15 = Z13.first_name;
                                String str16 = Z13.last_name;
                                String p3 = moc.p(Z13);
                                long j5 = Z13.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z11 && yx2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(Z13);
                                    kp6Var2.k(j5, Z13);
                                }
                            } else {
                                arrayList16.add(Z13);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (M0 = u1.M0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i27)).id))) != null && M0.username != null && kp6Var.h(M0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(M0);
                        } else {
                            String str17 = M0.title;
                            String str18 = M0.username;
                            long j6 = M0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(M0);
                                kp6Var2.k(j6, M0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new w87(kp6Var2, arrayList15));
            this.J = null;
            this.B0 = null;
            this.N = null;
            this.K = null;
            this.R = null;
            this.L = null;
            this.Q = null;
            this.O = null;
            if (((chat4 == null || !chat4.megagroup) && !this.n0) || lowerCase4.length() <= 0) {
                W(kp6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                vn6 vn6Var2 = new vn6(this, arrayList16, kp6Var2, (byte) 20);
                this.q0 = vn6Var2;
                bm.h3(vn6Var2, 1000L);
            } else {
                W(kp6Var2, arrayList16, true);
            }
            x87 x87Var2 = new x87(this, chat4, lowerCase4, j4, arrayList16, kp6Var2, u1);
            this.F = x87Var2;
            bm.h3(x87Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.f = znc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (zv1Var = this.H0) != null && (chat = zv1Var.e) != null) {
            boolean t = bf2.t(chat);
            this.i0 = t;
            if (t) {
                this.y = null;
                f();
                this.W.a(false);
                R(this.x0);
            }
        }
        String str = this.a0;
        if (str != null) {
            U(str, this.d0, this.e0, this.c0, this.b0);
        }
    }

    public final void W(kp6 kp6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || moc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = kp6Var;
        vn6 vn6Var = this.q0;
        if (vn6Var != null) {
            bm.r(vn6Var);
            this.q0 = null;
        }
        this.S = null;
        this.B0 = null;
        if (z) {
            f();
            this.W.a(!this.y.isEmpty());
        }
    }

    @Override // gi9
    public final int b() {
        int K = K();
        this.N0 = K;
        return K;
    }

    @Override // gi9
    public final int d(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.B0 != null) {
            return 4;
        }
        if (this.x0 != null && !this.i0) {
            return 3;
        }
        if (this.S == null) {
            ArrayList arrayList = this.N;
            return (arrayList == null || i < 0 || i >= arrayList.size()) ? 0 : 5;
        }
        if (i == 0) {
            return (this.U == null && this.V == null) ? 1 : 2;
        }
        return 1;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy6 uy6Var;
        if (i == xw7.a2 || i == xw7.b2) {
            ArrayList arrayList = this.B0;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = this.D0;
            if (arrayList2.isEmpty() || !this.p0) {
                return;
            }
            arrayList2.remove((String) objArr[0]);
            if (arrayList2.isEmpty()) {
                this.W.a(K() > 0);
                return;
            }
            return;
        }
        if (i == xw7.Z0) {
            uy6 uy6Var2 = this.G0;
            if (uy6Var2 != null) {
                bm.g3(uy6Var2);
                this.G0 = null;
                return;
            }
            return;
        }
        if (i == xw7.z0 && ((Integer) objArr[0]).intValue() == 0 && (uy6Var = this.G0) != null) {
            bm.g3(uy6Var);
            this.G0 = null;
        }
    }

    @Override // gi9
    public final void f() {
        qz6 qz6Var;
        String str;
        String str2;
        int i = this.N0;
        g97 g97Var = this.W;
        int i2 = 0;
        if (i != -1 && this.L0 != null) {
            int K = K();
            this.N0 = K;
            boolean z = i != K;
            int min = Math.min(i, K);
            Object[] objArr = new Object[K];
            for (int i3 = 0; i3 < K; i3++) {
                objArr[i3] = J(i3);
            }
            while (i2 < min) {
                if (i2 >= 0) {
                    Object[] objArr2 = this.L0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof ac9)) {
                            if (obj != obj2 && ((!(obj instanceof a97) || !(obj2 instanceof a97) || ((a97) obj).a != ((a97) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof qz6) && (obj2 instanceof qz6) && (str = (qz6Var = (qz6) obj).b) != null) {
                                    qz6 qz6Var2 = (qz6) obj2;
                                    if (str.equals(qz6Var2.b) && (str2 = qz6Var.a) != null && str2.equals(qz6Var2.a)) {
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
            if (z && g97Var != null) {
                g97Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (g97Var != null) {
            this.N0 = K();
            g97Var.c();
        }
        super.f();
        int K2 = K();
        this.N0 = K2;
        this.L0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.L0;
            if (i2 >= objArr3.length) {
                return;
            }
            objArr3[i2] = J(i2);
            i2++;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        zv1 zv1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.G;
        int i2 = str != null ? i - 2 : i;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 4) {
            oeb oebVar = (oeb) view;
            if (i2 < 0 || i2 >= this.B0.size()) {
                return;
            }
            a97 a97Var = (a97) this.B0.get(i2);
            TLRPC.Document document = a97Var.a;
            Object obj = a97Var.b;
            qv8 qv8Var = oebVar.n;
            mf0 mf0Var = oebVar.a;
            oebVar.c = obj;
            boolean g4 = fc7.g4(document);
            oebVar.s = g4;
            if (g4) {
                qv8Var.setColor(p0c.v0(null, p0c.X5, false));
                qv8Var.I = true;
                qv8Var.J = false;
                qv8Var.invalidate();
            }
            TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
            tsb f2 = os3.f(document, p0c.U6, 1.0f, oebVar.w);
            if (!fc7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    mf0Var.o(gu5.c(y, document), null, "webp", null, oebVar.c);
                } else if (y != null) {
                    mf0Var.o(gu5.c(y, document), null, "webp", f2, oebVar.c);
                } else {
                    mf0Var.o(gu5.b(document), null, "webp", f2, oebVar.c);
                }
            } else if (f2 != null) {
                mf0Var.o(gu5.b(document), "80_80", null, f2, oebVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                mf0Var.j(gu5.b(document), "80_80", gu5.c(y, document), null, 0, oebVar.c);
            } else {
                f = 1.0f;
                mf0Var.o(gu5.b(document), "80_80", null, null, oebVar.c);
            }
            oebVar.b = document;
            Drawable background = oebVar.getBackground();
            if (background != null) {
                background.setAlpha(xw7.G3);
                r1c.x(oebVar, background, p0c.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (oebVar.s) {
                oebVar.r = true;
            } else {
                oebVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qv8Var.getLayoutParams();
            if (znc.h(znc.t0).p()) {
                int M = bm.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = bm.M(8.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                qv8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
            } else {
                int M2 = bm.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            }
            qv8Var.setLocked(!znc.h(znc.t0).p());
            bm.X3(qv8Var, oebVar.r, 0.9f, true, false);
            oebVar.invalidate();
            oebVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!bf2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(wi6.M0(2131749233, null));
                    return;
                } else if (bm.F1(chat.banned_rights)) {
                    textView.setText(wi6.M0(2131753952, null));
                    return;
                } else {
                    textView.setText(wi6.a0("AttachInlineRestricted", null, 2131753953, wi6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            wb9 wb9Var = (wb9) view;
            ArrayList arrayList = this.N;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            wb9Var.a((ac9) this.N.get(i2), this.M, false);
            return;
        }
        ArrayList arrayList2 = this.S;
        if (arrayList2 != null) {
            TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.U;
            boolean z = (tL_inlineBotSwitchPM == null && this.V == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((uu0) view).setText(tL_inlineBotSwitchPM != null ? tL_inlineBotSwitchPM.text : this.V.text);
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
                ((jz2) view).e((TLRPC.BotInlineResult) this.S.get(i2), this.x0, this.y0, i2 != this.S.size() - 1, z && i2 == 0, "gif".equals(this.r0));
                return;
            }
        }
        if (i3 == 6) {
            z87 z87Var = (z87) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.H = z87Var;
            } else {
                this.I = z87Var;
            }
            TLRPC.Chat chat2 = this.m0;
            if (chat2 == null && (zv1Var = this.H0) != null) {
                chat2 = zv1Var.e;
            }
            z87Var.a(i4, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        q87 q87Var = (q87) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                q87Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                q87Var.setChat((TLRPC.Chat) tLObject);
            }
        } else {
            ArrayList arrayList4 = this.J;
            if (arrayList4 == null || i2 < 0 || i2 >= arrayList4.size()) {
                ArrayList arrayList5 = this.O;
                if (arrayList5 == null || i2 < 0 || i2 >= arrayList5.size()) {
                    ArrayList arrayList6 = this.K;
                    if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                        ArrayList arrayList7 = this.L;
                        String str2 = (arrayList7 == null || i2 < 0 || i2 >= arrayList7.size()) ? null : (String) this.L.get(i2);
                        ArrayList arrayList8 = this.Q;
                        TLRPC.User user = (arrayList8 == null || i2 < 0 || i2 >= arrayList8.size()) ? null : (TLRPC.User) this.Q.get(i2);
                        ArrayList arrayList9 = this.R;
                        boolean booleanValue = ((arrayList9 == null || i2 < 0 || i2 >= arrayList9.size()) ? null : (Boolean) this.R.get(i2)).booleanValue();
                        String str3 = (String) this.K.get(i2);
                        ac acVar = q87Var.b;
                        TextView textView2 = q87Var.c;
                        ad0 ad0Var = q87Var.d;
                        q87Var.a();
                        mf0 mf0Var2 = q87Var.a;
                        if (user != null) {
                            mf0Var2.setVisibility(0);
                            ad0Var.q(user);
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                mf0Var2.setImageDrawable(ad0Var);
                            } else {
                                mf0Var2.g(user, ad0Var);
                            }
                        } else {
                            mf0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            gp2 gp2Var = new gp2(R.drawable.mini_ephemeral_hidden_14, 0);
                            gp2Var.a(p0c.u6);
                            gp2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            acVar.setText(spannableStringBuilder);
                        } else {
                            acVar.setText(str3);
                        }
                        textView2.setText(sy3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    q87Var.setEmojiSuggestion((qz6) this.O.get(i2));
                }
            } else {
                q87Var.setText((String) this.J.get(i2));
            }
        }
        q87Var.setDivider(false);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        k0c k0cVar = this.I0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    uu0 uu0Var = new uu0(context);
                    TextView textView = new TextView(context);
                    uu0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    r1c.X(textView, p0c.of, null);
                    textView.setTypeface(bm.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(wi6.a0 ? 5 : 3);
                    uu0Var.addView(textView, o6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = uu0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    r1c.X(textView2, p0c.t6, k0cVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new z87(k0cVar, context, z);
                    } else if (i != 7) {
                        oeb oebVar = new oeb(context);
                        oebVar.w = k0cVar;
                        mf0 mf0Var = new mf0(context);
                        oebVar.a = mf0Var;
                        mf0Var.setAspectFit(true);
                        mf0Var.setLayerNum(1);
                        oebVar.addView(mf0Var, o6f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        oebVar.setFocusable(true);
                        qv8 qv8Var = new qv8(1, null, context);
                        oebVar.n = qv8Var;
                        qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                        qv8Var.setImageReceiver(mf0Var.getImageReceiver());
                        oebVar.addView(qv8Var, o6f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = oebVar;
                    } else {
                        View i82Var = new i82(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? p0c.p1(0.15f, -1) : p0c.u0(p0c.U6, k0cVar));
                        if (!z) {
                            r1c.x(i82Var, colorDrawable, p0c.U6, k0cVar, PorterDuff.Mode.SRC_IN);
                        }
                        jp2 jp2Var = new jp2(colorDrawable, p0c.W0(context, R.drawable.greydivider, p0c.u0(p0c.V6, k0cVar)), 0, 0);
                        jp2Var.x = true;
                        i82Var.setBackground(jp2Var);
                        view = i82Var;
                    }
                } else {
                    view = new wb9(k0cVar, context, false);
                }
            } else {
                jz2 jz2Var = new jz2(context);
                jz2Var.setDelegate(new r87(this));
                view2 = jz2Var;
            }
            view = view2;
        } else {
            q87 q87Var = new q87(context, k0cVar);
            q87Var.setIsDarkTheme(false);
            view = q87Var;
        }
        return new lh9(view);
    }
}
