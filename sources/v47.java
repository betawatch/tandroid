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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v47 extends tb9 implements kr7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public fl6 E;
    public String E0;
    public r47 F;
    public int F0;
    public String G;
    public pu6 G0;
    public t47 H;
    public ov1 H0;
    public t47 I;
    public final atb I0;
    public ArrayList J;
    public ArrayList K;
    public final sda K0;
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
    public final a57 W;
    public fl6 X;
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
    public p14 o0;
    public boolean p0;
    public ok6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final m0a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public o47 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = dgc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final n47 J0 = new n47(this, new m47(this));
    public boolean M0 = false;
    public int N0 = -1;

    public v47(Context context, long j, long j2, a57 a57Var, atb atbVar, boolean z) {
        this.I0 = atbVar;
        this.h = context;
        this.W = a57Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        m0a m0aVar = new m0a(true);
        this.x = m0aVar;
        m0aVar.a = new th4((Object) this, (byte) 20);
        sda sdaVar = (sda) new av0(or7.f(this.f), this).b;
        sdaVar.b(or7.X0);
        sdaVar.b(or7.x0);
        this.K0 = sdaVar;
        sdaVar.b(or7.Y1);
        sdaVar.b(or7.Z1);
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

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return (this.x0 == null || this.i0) && this.B0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (dgc.h(this.f).p() || !z77.W3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new u47(str, document));
                this.C0.put(str2, document);
                p14 p14Var = this.o0;
                if (p14Var != null) {
                    p14Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (dgc.h(this.f).p() || !z77.W3(document))) {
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
                this.B0.add(new u47(obj, document));
                this.C0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        ov1 ov1Var = this.H0;
        if (ov1Var == null || ov1Var.getParentActivity() == null) {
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
            u47 u47Var = (u47) this.B0.get(i);
            TLRPC.PhotoSize x = ud4.x(u47Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                ud4.H(this.f);
                if (!ud4.L(x, "webp", true, true).exists()) {
                    arrayList.add(ud4.s("webp", x));
                    ud4.H(this.f).X(iq5.c(x, u47Var.a), u47Var.b, "webp", 1, 1);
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
                                    str = String.format("%s@%s", this.K.get(i), user != null ? rgc.p(user) : "");
                                } else {
                                    str = String.format("%s", this.K.get(i));
                                }
                                ArrayList arrayList10 = this.R;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new s47(str, user != null ? user.id : 0L);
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
            return ((u47) this.B0.get(i)).a;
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
        return ((u47) this.B0.get(i)).b;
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
        n47 n47Var = this.J0;
        if (n47Var != null) {
            n47Var.o();
        }
        o47 o47Var = this.z0;
        if (o47Var != null) {
            gl.r(o47Var);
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
        v47 v47Var;
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        a57 a57Var = this.W;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            v47Var = this;
            v47Var.x0 = null;
            v47Var.U = null;
            v47Var.i0 = true;
        } else {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            ov1 ov1Var2 = this.H0;
            if (ov1Var2 != null && (chat = ov1Var2.e) != null) {
                boolean t = ae2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    a57Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                if (fg7.s1(this.f).X3.getBoolean("inlinegeo_" + this.x0.id, false) || (ov1Var = this.H0) == null || ov1Var.getParentActivity() == null) {
                    v47Var = this;
                    v47Var.G();
                } else {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = ue6.M0(2131745138, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131745139, null);
                    boolean[] zArr = new boolean[1];
                    v47Var = this;
                    alertDialog$Builder.j(ue6.M0(2131747545, null), new iv2(v47Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), new wp6(v47Var, zArr, (byte) 8));
                    v47Var.H0.showDialog(hdVar, new ff(v47Var, zArr, (byte) 11));
                }
            } else {
                v47Var = this;
            }
        }
        if (v47Var.x0 == null) {
            v47Var.w0 = true;
            v47Var.U = null;
        } else {
            if (a57Var != null) {
                a57Var.b(true);
            }
            v47Var.T(true, v47Var.x0, v47Var.s0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            a57 a57Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                } else {
                    a57Var.a(false);
                }
            }
            o47 o47Var = this.z0;
            if (o47Var != null) {
                gl.r(o47Var);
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
                if (a57Var != null) {
                    a57Var.b(false);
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
                if (a57Var != null) {
                    a57Var.b(false);
                    return;
                }
                return;
            }
            if (a57Var != null) {
                if (this.x0 != null) {
                    a57Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    a57Var.b(false);
                }
            }
            fg7 s1 = fg7.s1(this.f);
            vi7 a0 = vi7.a0(this.f);
            this.s0 = str2;
            o47 o47Var2 = new o47(this, str2, str, s1, a0);
            this.z0 = o47Var2;
            gl.e3(o47Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        if (!this.i0 || !this.d) {
            a57 a57Var = this.W;
            if (a57Var != null) {
                a57Var.b(false);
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
        zo8.z("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.A0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.A0.getLongitude() + this.A0.getLatitude()));
        String sb2 = sb.toString();
        vi7 a0 = vi7.a0(this.f);
        l47 l47Var = new l47(this, str, z, user, str2, a0, sb2);
        long j = user.id;
        if (j != this.T) {
            this.U = null;
            this.T = j;
        }
        if (z) {
            a0.N(sb2, l47Var);
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = fg7.s1(this.f).q1(user);
        tL_messages_getInlineBotResults.query = str;
        tL_messages_getInlineBotResults.offset = str2;
        if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
            tL_messages_getInlineBotResults.flags |= 1;
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = gl.c0(this.A0.getLatitude());
            tL_messages_getInlineBotResults.geo_point._long = gl.c0(this.A0.getLongitude());
        }
        if (bh3.B(this.n)) {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            tL_messages_getInlineBotResults.peer = fg7.s1(this.f).j1(this.n);
        }
        this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, l47Var, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x06a4, code lost:
    
        if (r13.user_id == r6.id) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x079e, code lost:
    
        if (r14.toLowerCase().startsWith(r3) == false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x07b1, code lost:
    
        if (r12.toLowerCase().startsWith(r3) != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x07c1, code lost:
    
        if (r13.toLowerCase().startsWith(r3) != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x03d4, code lost:
    
        if (r9 != ':') goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x03ec, code lost:
    
        if (r26.w != null) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x03ee, code lost:
    
        if (r12 == 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x03f0, code lost:
    
        r26.a0 = r7;
        r26.d0 = r3;
        r26.e0 = r4;
        r26.W.a(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x03fc, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x03fd, code lost:
    
        r26.Y = r12;
        r26.Z = r13.length() + 1;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x04a3, code lost:
    
        r26.Y = r12;
        r26.Z = r13.length() + r14;
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0452, code lost:
    
        r12 = -1;
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x04d8  */
    /* JADX WARN: Type inference failed for: r14v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [fl6, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        boolean z3;
        String str;
        int i2;
        ArrayList arrayList2;
        String str2;
        ov1 ov1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        t47 t47Var;
        t47 t47Var2;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        boolean z5;
        TLRPC.Chat M0;
        TLRPC.ChatFull chatFull;
        long j2;
        String str7;
        String p;
        int i6;
        String str8;
        long j3;
        TLRPC.Chat chat;
        boolean z6;
        String str9 = "";
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        TLRPC.Chat chat2 = this.m0;
        ov1 ov1Var2 = this.H0;
        if (ov1Var2 != null) {
            chat2 = ov1Var2.e;
            ov1Var2.i();
        }
        TLRPC.Chat chat3 = chat2;
        ok6 ok6Var = this.q0;
        if (ok6Var != null) {
            gl.r(ok6Var);
            this.q0 = null;
        }
        if (this.k0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.k0, true);
            this.k0 = 0;
        }
        r47 r47Var = this.F;
        if (r47Var != null) {
            gl.r(r47Var);
            this.F = null;
        }
        pu6 pu6Var = this.G0;
        if (pu6Var != null) {
            gl.r(pu6Var);
            this.G0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > fg7.s1(this.f).t1()) {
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
            p14 p14Var = this.o0;
            if (p14Var != null) {
                p14Var.a();
                return;
            }
            return;
        }
        int i7 = charSequence2.length() > 0 ? i - 1 : i;
        this.a0 = null;
        this.c0 = z;
        this.b0 = z2;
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
            this.E0 = charSequence3.toString().trim();
            str = charSequence2;
        } else {
            z3 = true;
            str = "";
        }
        boolean z8 = (z7 && (yw3.h(str) || yw3.h(this.E0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            gm[] gmVarArr = (gm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gm.class);
            z8 = (gmVarArr == null || gmVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (chat3 == null || ae2.t(chat3))) {
            this.D0.clear();
            int i11 = wja.D;
            if (i11 == 2 || !z8) {
                if (this.p0 && i11 == 2) {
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
            boolean z9 = fg7.s1(this.f).l4.Z0.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.G0 = new pu6(this, charSequence, i2, arrayList2, z, z2);
                nv6.d0(this.f).Y0(false, true, false, 0);
                nv6.d0(this.f).Y0(false, true, false, 2);
                ArrayList arrayList4 = nv6.d0(this.f).g0[0];
                ArrayList arrayList5 = nv6.d0(this.f).g0[2];
                int min = Math.min(20, arrayList4.size());
                int i12 = 0;
                for (int i13 = 0; i13 < min; i13++) {
                    TLRPC.Document document = (TLRPC.Document) arrayList4.get(i13);
                    if (O(document, this.E0)) {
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
                    if (O(document2, this.E0)) {
                        E(document2, "fav");
                    }
                }
                nv6.d0(this.f).D(0);
                HashMap hashMap = nv6.d0(this.f).e0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.E0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.B0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new p47(arrayList5, arrayList4));
                }
            }
            if (wja.D == 0 || z6) {
                String str10 = this.E0;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                tL_messages_getStickers.emoticon = str;
                tL_messages_getStickers.hash = 0L;
                this.F0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getStickers, new vx3(this, str10, (byte) 27));
            }
            ArrayList arrayList8 = this.B0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (wja.D != 0 || this.B0.size() >= 5) {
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
            } else if (!this.c || (ov1Var = this.H0) == null || ov1Var.h != null || (!(chat3 == null || ae2.t(chat3)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.x0 == null) {
            fg7 s1 = fg7.s1(this.f);
            String str11 = this.G;
            this.G = str2;
            byte b = 10;
            if (!z) {
                i4 = i10;
                while (true) {
                    if (i4 < 0) {
                        z4 = false;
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
                            boolean z10 = this.n0;
                            if (z10 || this.f0 || (this.g0 && i4 == 0)) {
                                break;
                            }
                        } else if (charAt4 == '#') {
                            if (ae2.V(chat3) && !TextUtils.isEmpty(ae2.K(chat3, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.G = substring2;
                                if (substring2.length() < 4 || !this.G.matches("^[#$][\\p{L}_-]+$")) {
                                    this.G = null;
                                }
                            }
                            m0a m0aVar = this.x;
                            if (!m0aVar.s) {
                                vi7.a0(m0aVar.m).a.c(new j0a(m0aVar, (byte) 0));
                                this.a0 = charSequence2;
                                this.d0 = i2;
                                this.e0 = arrayList2;
                                return;
                            }
                            this.Y = i4;
                            this.Z = sb.length() + 1;
                            sb.insert(0, charAt4);
                            z4 = false;
                            c = 1;
                        } else if (i4 != 0 || this.X == null || charAt4 != '/') {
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
                            this.Y = i4;
                            this.Z = sb.length() + 1;
                            c = 2;
                            break;
                        }
                        sb.insert(0, charAt4);
                    }
                    i4--;
                }
            } else {
                sb.append(charSequence2.substring(1));
                this.Y = 0;
                this.Z = sb.length();
                c = 0;
            }
            i4 = -1;
            ?? r14 = 0;
            String str12 = this.G;
            if (str11 == null) {
                if (str12 != null) {
                    p(r14, 2);
                }
                t47Var = this.H;
                if (t47Var != 0) {
                    t47Var.a(r14, str12, chat3);
                }
                t47Var2 = this.I;
                if (t47Var2 != null) {
                    t47Var2.a(1, this.G, chat3);
                }
            } else {
                if (str12 == null) {
                    q(r14, 2);
                }
                t47Var = this.H;
                if (t47Var != 0) {
                }
                t47Var2 = this.I;
                if (t47Var2 != null) {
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
                    for (int i18 = 0; i18 < arrayList10.size(); i18++) {
                        k0a k0aVar = (k0a) arrayList10.get(i18);
                        if (k0aVar != null && (str6 = k0aVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(k0aVar.a);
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
                        String[] G0 = gl.G0();
                        if (!Arrays.equals(G0, this.P)) {
                            nv6.d0(this.f).O(G0, false);
                        }
                        this.P = G0;
                        nv6.d0(this.f).W(this.P, sb.toString(), false, new k47(this), wja.E && dgc.h(this.f).p());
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
                for (int i19 = 0; i19 < this.X.m(); i19++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.X.n(i19);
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
                if (this.H0 != null && !bh3.B(this.n)) {
                    ov1 ov1Var3 = this.H0;
                    if (ov1Var3.g4 == 0 && ov1Var3.i() != null && !this.H0.i().bot && !rgc.B(this.H0.i()) && !rgc.C(this.H0.i().id)) {
                        t59 f = t59.f(this.f);
                        f.h();
                        this.M = lowerCase2;
                        this.N = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            s59 s59Var = (s59) f.b.get(i21);
                            if (!t59.g(s59Var.b)) {
                                String lowerCase3 = s59Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || gl.J3(lowerCase3).startsWith(lowerCase2)) {
                                    this.N.add(s59Var);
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
                for (int i22 = 0; i22 < Math.min(100, arrayList2.size()); i22++) {
                    long Z0 = ((z77) arrayList2.get(i22)).Z0();
                    if (Z0 > 0 && !arrayList15.contains(Long.valueOf(Z0))) {
                        arrayList15.add(Long.valueOf(Z0));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            fl6 fl6Var = new fl6();
            fl6 fl6Var2 = new fl6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(nv6.d0(this.f).k1);
            if (chat3 == null || (!ae2.p0(chat3) && !ae2.V(chat3))) {
                arrayList17.addAll(nv6.d0(this.f).l1);
            }
            List.-EL.sort(arrayList17, new ic6(b));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(bh3.n(tL_topPeer.peer)), tL_topPeer);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.g0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    TLRPC.User X1 = s1.X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList18.get(i25)).peer.user_id));
                    if (X1 != null) {
                        String p2 = rgc.p(X1);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(X1);
                            fl6Var.k(X1.id, X1);
                            fl6Var2.k(X1.id, X1);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            ov1 ov1Var4 = this.H0;
            if (ov1Var4 != null) {
                chat3 = ov1Var4.e;
                j = ov1Var4.s4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat3 = s1.M0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            TLRPC.User f2 = dgc.h(this.f).f();
            if (chat3 != null && (chatFull = this.w) != null && chatFull.participants != null && (!ae2.T(chat3) || chat3.megagroup)) {
                int i26 = -2;
                int i27 = -2;
                while (i27 < this.w.participants.participants.size()) {
                    if (i27 != i26) {
                        int i28 = i27;
                        if (i28 == -1) {
                            if (z2) {
                                if (lowerCase4.length() == 0) {
                                    arrayList16.add(chat3);
                                } else {
                                    String str13 = chat3.title;
                                    p = ae2.K(chat3, false);
                                    j2 = j;
                                    i6 = i28;
                                    j3 = -chat3.id;
                                    str7 = str13;
                                    str8 = null;
                                    chat = chat3;
                                    if (!TextUtils.isEmpty(p)) {
                                        arrayList16.add(chat);
                                        fl6Var2.k(j3, chat);
                                    }
                                    arrayList16.add(chat);
                                    fl6Var2.k(j3, chat);
                                }
                            }
                            j2 = j;
                            i6 = i28;
                        } else {
                            TLRPC.ChatParticipant chatParticipant = this.w.participants.participants.get(i28);
                            if (f2 != null) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                            TLRPC.User X12 = s1.X1(Long.valueOf(chatParticipant.user_id));
                            if (X12 != 0 && !rgc.D(X12) && fl6Var.h(X12.id) < 0) {
                                if (lowerCase4.length() != 0 || X12.deleted) {
                                    str7 = X12.first_name;
                                    String str14 = X12.last_name;
                                    p = rgc.p(X12);
                                    i6 = i28;
                                    str8 = str14;
                                    j3 = X12.id;
                                    chat = X12;
                                    if (!TextUtils.isEmpty(p)) {
                                    }
                                    arrayList16.add(chat);
                                    fl6Var2.k(j3, chat);
                                } else {
                                    arrayList16.add(X12);
                                }
                            }
                            i6 = i28;
                        }
                        i27 = i6 + 1;
                        j = j2;
                        i26 = -2;
                    } else if (f2 == null || !z) {
                        j2 = j;
                        i6 = i27;
                        i27 = i6 + 1;
                        j = j2;
                        i26 = -2;
                    } else {
                        str7 = f2.first_name;
                        str8 = f2.last_name;
                        p = rgc.p(f2);
                        i6 = i27;
                        j3 = f2.id;
                        j2 = j;
                        chat = f2;
                        if ((!TextUtils.isEmpty(p) && p.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str7) && str7.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str8) && str8.toLowerCase().startsWith(lowerCase4)) || (z11 && pw2.m(0, str7, str8).toLowerCase().startsWith(lowerCase4))))) {
                            arrayList16.add(chat);
                            fl6Var2.k(j3, chat);
                        }
                        i27 = i6 + 1;
                        j = j2;
                        i26 = -2;
                    }
                }
            }
            long j4 = j;
            if (this.n0) {
                ArrayList arrayList19 = fg7.s1(this.f).y;
                int i29 = 0;
                while (i29 < arrayList19.size()) {
                    if (((TLRPC.Dialog) arrayList19.get(i29)).id > 0) {
                        TLRPC.User X13 = s1.X1(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i29)).id));
                        if (X13 != null && !rgc.D(X13) && fl6Var.h(X13.id) < 0) {
                            if (lowerCase4.length() != 0 || X13.deleted) {
                                String str15 = X13.first_name;
                                String str16 = X13.last_name;
                                String p3 = rgc.p(X13);
                                long j5 = X13.id;
                                if (TextUtils.isEmpty(p3)) {
                                    z5 = z11;
                                } else {
                                    z5 = z11;
                                }
                                if (!TextUtils.isEmpty(str15)) {
                                }
                                if (!TextUtils.isEmpty(str16)) {
                                }
                                if (z5) {
                                    if (!pw2.m(0, str15, str16).toLowerCase().startsWith(lowerCase4)) {
                                    }
                                    arrayList16.add(X13);
                                    fl6Var2.k(j5, X13);
                                }
                            } else {
                                arrayList16.add(X13);
                            }
                        }
                        z5 = z11;
                    } else {
                        z5 = z11;
                        if (!TextUtils.isEmpty(lowerCase4) && (M0 = s1.M0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i29)).id))) != null && M0.username != null && fl6Var.h(M0.id) < 0) {
                            if (lowerCase4.length() == 0) {
                                arrayList16.add(M0);
                            } else {
                                String str17 = M0.title;
                                String str18 = M0.username;
                                long j6 = M0.id;
                                if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                    arrayList16.add(M0);
                                    fl6Var2.k(j6, M0);
                                }
                            }
                        }
                    }
                    i29++;
                    z11 = z5;
                }
            }
            Collections.sort(arrayList16, new q47(fl6Var2, arrayList15));
            this.J = null;
            this.B0 = null;
            this.N = null;
            this.K = null;
            this.R = null;
            this.L = null;
            this.Q = null;
            this.O = null;
            if (((chat3 == null || !chat3.megagroup) && !this.n0) || lowerCase4.length() <= 0) {
                W(fl6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                ok6 ok6Var2 = new ok6((Object) this, (Object) arrayList16, (Object) fl6Var2, (byte) 15);
                this.q0 = ok6Var2;
                gl.e3(ok6Var2, 1000L);
            } else {
                W(fl6Var2, arrayList16, true);
            }
            r47 r47Var2 = new r47(this, chat3, lowerCase4, j4, arrayList16, fl6Var2, s1);
            this.F = r47Var2;
            gl.e3(r47Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.f = dgc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (ov1Var = this.H0) != null && (chat = ov1Var.e) != null) {
            boolean t = ae2.t(chat);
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

    public final void W(fl6 fl6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || rgc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = fl6Var;
        ok6 ok6Var = this.q0;
        if (ok6Var != null) {
            gl.r(ok6Var);
            this.q0 = null;
        }
        this.S = null;
        this.B0 = null;
        if (z) {
            f();
            this.W.a(!this.y.isEmpty());
        }
    }

    @Override // cc9
    public final int b() {
        int K = K();
        this.N0 = K;
        return K;
    }

    @Override // cc9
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pu6 pu6Var;
        if (i == or7.Y1 || i == or7.Z1) {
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
        if (i == or7.X0) {
            pu6 pu6Var2 = this.G0;
            if (pu6Var2 != null) {
                gl.d3(pu6Var2);
                this.G0 = null;
                return;
            }
            return;
        }
        if (i == or7.x0 && ((Integer) objArr[0]).intValue() == 0 && (pu6Var = this.G0) != null) {
            gl.d3(pu6Var);
            this.G0 = null;
        }
    }

    @Override // cc9
    public final void f() {
        jv6 jv6Var;
        String str;
        String str2;
        int i = this.N0;
        a57 a57Var = this.W;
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
                        if (!(obj instanceof s59)) {
                            if (obj != obj2 && ((!(obj instanceof u47) || !(obj2 instanceof u47) || ((u47) obj).a != ((u47) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof jv6) && (obj2 instanceof jv6) && (str = (jv6Var = (jv6) obj).b) != null) {
                                    jv6 jv6Var2 = (jv6) obj2;
                                    if (str.equals(jv6Var2.b) && (str2 = jv6Var.a) != null && str2.equals(jv6Var2.a)) {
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
            if (z && a57Var != null) {
                a57Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (a57Var != null) {
            this.N0 = K();
            a57Var.c();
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

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ov1 ov1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.G;
        int i2 = str != null ? i - 2 : i;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 4) {
            v7b v7bVar = (v7b) view;
            if (i2 < 0 || i2 >= this.B0.size()) {
                return;
            }
            u47 u47Var = (u47) this.B0.get(i2);
            TLRPC.Document document = u47Var.a;
            Object obj = u47Var.b;
            tp8 tp8Var = v7bVar.n;
            ne0 ne0Var = v7bVar.a;
            v7bVar.c = obj;
            boolean W3 = z77.W3(document);
            v7bVar.s = W3;
            if (W3) {
                tp8Var.setColor(etb.w0(null, etb.d6, false));
                tp8Var.I = true;
                tp8Var.J = false;
                tp8Var.invalidate();
            }
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            jlb f2 = rq3.f(document, etb.a7, 1.0f, v7bVar.w);
            if (!z77.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    ne0Var.o(iq5.c(x, document), null, "webp", null, v7bVar.c);
                } else if (x != null) {
                    ne0Var.o(iq5.c(x, document), null, "webp", f2, v7bVar.c);
                } else {
                    ne0Var.o(iq5.b(document), null, "webp", f2, v7bVar.c);
                }
            } else if (f2 != null) {
                ne0Var.o(iq5.b(document), "80_80", null, f2, v7bVar.c);
                f = 1.0f;
            } else if (x != null) {
                f = 1.0f;
                ne0Var.j(iq5.b(document), "80_80", iq5.c(x, document), null, 0, v7bVar.c);
            } else {
                f = 1.0f;
                ne0Var.o(iq5.b(document), "80_80", null, null, v7bVar.c);
            }
            v7bVar.b = document;
            Drawable background = v7bVar.getBackground();
            if (background != null) {
                background.setAlpha(or7.F3);
                cub.x(v7bVar, background, etb.tf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (v7bVar.s) {
                v7bVar.r = true;
            } else {
                v7bVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tp8Var.getLayoutParams();
            if (dgc.h(dgc.t0).p()) {
                int M = gl.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = gl.M(8.0f);
                layoutParams.rightMargin = gl.M(8.0f);
                tp8Var.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
            } else {
                int M2 = gl.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                tp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            }
            tp8Var.setLocked(!dgc.h(dgc.t0).p());
            gl.U3(tp8Var, v7bVar.r, 0.9f, true, false);
            v7bVar.invalidate();
            v7bVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ae2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ue6.M0(2131749307, null));
                    return;
                } else if (gl.C1(chat.banned_rights)) {
                    textView.setText(ue6.M0(2131753952, null));
                    return;
                } else {
                    textView.setText(ue6.a0("AttachInlineRestricted", null, 2131753953, ue6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            o59 o59Var = (o59) view;
            ArrayList arrayList = this.N;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            o59Var.a((s59) this.N.get(i2), this.M, false);
            return;
        }
        ArrayList arrayList2 = this.S;
        if (arrayList2 != null) {
            TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.U;
            boolean z = (tL_inlineBotSwitchPM == null && this.V == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((bu0) view).setText(tL_inlineBotSwitchPM != null ? tL_inlineBotSwitchPM.text : this.V.text);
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
                ((zx2) view).e((TLRPC.BotInlineResult) this.S.get(i2), this.x0, this.y0, i2 != this.S.size() - 1, z && i2 == 0, "gif".equals(this.r0));
                return;
            }
        }
        if (i3 == 6) {
            t47 t47Var = (t47) view;
            int i4 = i2 + 2;
            if (i4 == 0) {
                this.H = t47Var;
            } else {
                this.I = t47Var;
            }
            TLRPC.Chat chat2 = this.m0;
            if (chat2 == null && (ov1Var = this.H0) != null) {
                chat2 = ov1Var.e;
            }
            t47Var.a(i4, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        j47 j47Var = (j47) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                j47Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                j47Var.setChat((TLRPC.Chat) tLObject);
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
                        wb wbVar = j47Var.b;
                        TextView textView2 = j47Var.c;
                        bc0 bc0Var = j47Var.d;
                        j47Var.a();
                        ne0 ne0Var2 = j47Var.a;
                        if (user != null) {
                            ne0Var2.setVisibility(0);
                            bc0Var.q(user);
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                ne0Var2.setImageDrawable(bc0Var);
                            } else {
                                ne0Var2.g(user, bc0Var);
                            }
                        } else {
                            ne0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            zn2 zn2Var = new zn2(R.drawable.mini_ephemeral_hidden_14, 0);
                            zn2Var.a(etb.A6);
                            zn2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            wbVar.setText(spannableStringBuilder);
                        } else {
                            wbVar.setText(str3);
                        }
                        textView2.setText(yw3.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    j47Var.setEmojiSuggestion((jv6) this.O.get(i2));
                }
            } else {
                j47Var.setText((String) this.J.get(i2));
            }
        }
        j47Var.setDivider(false);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        atb atbVar = this.I0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    bu0 bu0Var = new bu0(context);
                    TextView textView = new TextView(context);
                    bu0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    cub.X(textView, etb.uf, null);
                    textView.setTypeface(gl.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(ue6.a0 ? 5 : 3);
                    bu0Var.addView(textView, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = bu0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    cub.X(textView2, etb.z6, atbVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new t47(atbVar, context, z);
                    } else if (i != 7) {
                        v7b v7bVar = new v7b(context);
                        v7bVar.w = atbVar;
                        ne0 ne0Var = new ne0(context);
                        v7bVar.a = ne0Var;
                        ne0Var.setAspectFit(true);
                        ne0Var.setLayerNum(1);
                        v7bVar.addView(ne0Var, vxe.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        v7bVar.setFocusable(true);
                        tp8 tp8Var = new tp8(1, null, context);
                        v7bVar.n = tp8Var;
                        tp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                        tp8Var.setImageReceiver(ne0Var.getImageReceiver());
                        v7bVar.addView(tp8Var, vxe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = v7bVar;
                    } else {
                        View u72Var = new u72(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? etb.p1(0.15f, -1) : etb.v0(etb.a7, atbVar));
                        if (!z) {
                            cub.x(u72Var, colorDrawable, etb.a7, atbVar, PorterDuff.Mode.SRC_IN);
                        }
                        co2 co2Var = new co2(colorDrawable, etb.V0(context, R.drawable.greydivider, etb.v0(etb.b7, atbVar)), 0, 0);
                        co2Var.x = true;
                        u72Var.setBackground(co2Var);
                        view = u72Var;
                    }
                } else {
                    view = new o59(atbVar, context, false);
                }
            } else {
                zx2 zx2Var = new zx2(context);
                zx2Var.setDelegate(new k47(this));
                view2 = zx2Var;
            }
            view = view2;
        } else {
            j47 j47Var = new j47(context, atbVar);
            j47Var.setIsDarkTheme(false);
            view = j47Var;
        }
        return new eb9(view);
    }
}
