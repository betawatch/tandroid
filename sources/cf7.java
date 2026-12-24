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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cf7 extends to9 implements f38 {
    public TLRPC.User A0;
    public boolean B0;
    public ve7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public mv6 H;
    public String H0;
    public ye7 I;
    public int I0;
    public String J;
    public w47 J0;
    public af7 K;
    public yx1 K0;
    public af7 L;
    public final h8c L0;
    public ArrayList M;
    public ArrayList N;
    public final qra N0;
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
    public final hf7 Z;
    public mv6 a0;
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
    public j74 r0;
    public final boolean s;
    public boolean s0;
    public yt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final wda x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = hwc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final ue7 M0 = new ue7(this, new te7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public cf7(Context context, long j, long j2, hf7 hf7Var, h8c h8cVar, boolean z) {
        this.L0 = h8cVar;
        this.h = context;
        this.Z = hf7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        wda wdaVar = new wda(true);
        this.x = wdaVar;
        wdaVar.a = new up4((Object) this, (byte) 21);
        qra qraVar = (qra) new kx0(j38.f(this.f), this).b;
        qraVar.b(j38.Z0);
        qraVar.b(j38.z0);
        this.N0 = qraVar;
        qraVar.b(j38.a2);
        qraVar.b(j38.b2);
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

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (hwc.h(this.f).p() || !fi7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new bf7(str, document));
                this.F0.put(str2, document);
                j74 j74Var = this.r0;
                if (j74Var != null) {
                    j74Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (hwc.h(this.f).p() || !fi7.i4(document))) {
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
                this.E0.add(new bf7(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        yx1 yx1Var = this.K0;
        if (yx1Var == null || yx1Var.getParentActivity() == null) {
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
            bf7 bf7Var = (bf7) this.E0.get(i);
            TLRPC.PhotoSize y = ok4.y(bf7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                ok4.I(this.f);
                if (!ok4.M(y, "webp", true, true).exists()) {
                    arrayList.add(ok4.t("webp", y));
                    ok4.I(this.f).Y(xz5.c(y, bf7Var.a), bf7Var.b, "webp", 1, 1);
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
                                    str = String.format("%s@%s", this.N.get(i), user != null ? uwc.p(user) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new ze7(str, user != null ? user.id : 0L);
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
            return ((bf7) this.E0.get(i)).a;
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
        return ((bf7) this.E0.get(i)).b;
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
        ue7 ue7Var = this.M0;
        if (ue7Var != null) {
            ue7Var.o();
        }
        ve7 ve7Var = this.C0;
        if (ve7Var != null) {
            cn.r(ve7Var);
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
        cf7 cf7Var;
        yx1 yx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        hf7 hf7Var = this.Z;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            cf7Var = this;
            cf7Var.A0 = null;
            cf7Var.X = null;
            cf7Var.l0 = true;
        } else {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yx1 yx1Var2 = this.K0;
            if (yx1Var2 != null && (chat = yx1Var2.e) != null) {
                boolean t = hh2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    hf7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (pq7.v1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (yx1Var = this.K0) == null || yx1Var.getParentActivity() == null) {
                    cf7Var = this;
                    cf7Var.G();
                } else {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = xo6.M0(2131744976, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131744977, null);
                    boolean[] zArr = new boolean[1];
                    cf7Var = this;
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new ez2(cf7Var, zArr, user2, false, (byte) 19));
                    byte b = 11;
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new wu6(cf7Var, zArr, b));
                    cf7Var.K0.showDialog(efVar, new ch(cf7Var, zArr, b));
                }
            } else {
                cf7Var = this;
            }
        }
        if (cf7Var.A0 == null) {
            cf7Var.z0 = true;
            cf7Var.X = null;
        } else {
            if (hf7Var != null) {
                hf7Var.b(true);
            }
            cf7Var.T(true, cf7Var.A0, cf7Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            hf7 hf7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    hf7Var.a(false);
                }
            }
            ve7 ve7Var = this.C0;
            if (ve7Var != null) {
                cn.r(ve7Var);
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
                if (hf7Var != null) {
                    hf7Var.b(false);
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
                if (hf7Var != null) {
                    hf7Var.b(false);
                    return;
                }
                return;
            }
            if (hf7Var != null) {
                if (this.A0 != null) {
                    hf7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    hf7Var.b(false);
                }
            }
            pq7 v1 = pq7.v1(this.f);
            et7 a0 = et7.a0(this.f);
            this.v0 = str2;
            ve7 ve7Var2 = new ve7(this, str2, str, v1, a0);
            this.C0 = ve7Var2;
            cn.h3(ve7Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            hf7 hf7Var = this.Z;
            if (hf7Var != null) {
                hf7Var.b(false);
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
        j19.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        et7 a0 = et7.a0(this.f);
        xt6 xt6Var = new xt6(this, str, z, user, str2, a0, sb2);
        long j = user.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            a0.N(sb2, xt6Var);
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = pq7.v1(this.f).t1(user);
        tLMethod_messages_getInlineBotResults.query = str;
        tLMethod_messages_getInlineBotResults.offset = str2;
        if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = cn.c0(this.D0.getLatitude());
            tLMethod_messages_getInlineBotResults.geo_point._long = cn.c0(this.D0.getLongitude());
        }
        if (km3.B(this.n)) {
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            tLMethod_messages_getInlineBotResults.peer = pq7.v1(this.f).m1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, xt6Var, 2);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [hf7] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v58, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [cf7, java.lang.Object, zo9] */
    /* JADX WARN: Type inference failed for: r5v16, types: [af7] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList, mv6] */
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
        yx1 yx1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        af7 af7Var;
        ?? r6;
        ArrayList arrayList3;
        String str5;
        String str6;
        long j;
        TLRPC.Chat N0;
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
        yx1 yx1Var2 = this.K0;
        if (yx1Var2 != null) {
            chat3 = yx1Var2.e;
            yx1Var2.j();
        }
        TLRPC.Chat chat4 = chat3;
        yt6 yt6Var = this.t0;
        if (yt6Var != null) {
            cn.r(yt6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        ye7 ye7Var = this.I;
        if (ye7Var != null) {
            cn.r(ye7Var);
            this.I = null;
        }
        w47 w47Var = this.J0;
        if (w47Var != null) {
            cn.r(w47Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > pq7.v1(this.f).w1()) {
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
            j74 j74Var = this.r0;
            if (j74Var != null) {
                j74Var.a();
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
        boolean z8 = (z7 && (u24.h(str) || u24.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            co[] coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class);
            z8 = (coVarArr == null || coVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (chat4 == null || hh2.t(chat4))) {
            this.G0.clear();
            int i11 = yxa.C;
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
            boolean z9 = pq7.v1(this.f).r4.f1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new w47((cf7) this, charSequence, i2, arrayList2, z, z2);
                x57.e0(this.f).Z0(false, true, false, 0);
                x57.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = x57.e0(this.f).j0[0];
                ArrayList arrayList5 = x57.e0(this.f).j0[2];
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
                x57.e0(this.f).E(0);
                HashMap hashMap = x57.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new we7(arrayList5, arrayList4));
                }
            }
            if (yxa.C == 0 || z6) {
                String str10 = this.H0;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                tLMethod_messages_getStickers.emoticon = str;
                tLMethod_messages_getStickers.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getStickers, new q34(this, str10, (byte) 29));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (yxa.C != 0 || this.E0.size() >= 5) {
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
            } else if (!this.c || (yx1Var = this.K0) == null || yx1Var.h != null || (!(chat4 == null || hh2.t(chat4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            pq7 v1 = pq7.v1(this.f);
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
                            if (hh2.V(chat4) && !TextUtils.isEmpty(hh2.K(chat4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            wda wdaVar = this.x;
                            if (!wdaVar.s) {
                                et7.a0(wdaVar.m).a.b(new tda(wdaVar, (byte) 0));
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
                af7Var = this.L;
                if (af7Var != null) {
                    af7Var.a(1, this.J, chat4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                af7Var = this.L;
                if (af7Var != null) {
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
                        uda udaVar = (uda) arrayList10.get(i18);
                        if (udaVar != null && (str6 = udaVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(udaVar.a);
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
                        String[] H0 = cn.H0();
                        if (!Arrays.equals(H0, this.S)) {
                            x57.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        x57.e0(this.f).X(this.S, sb.toString(), false, new se7(this), yxa.D && hwc.h(this.f).p());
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
                            arrayList13.add(v1.a2(Long.valueOf(botInfo.user_id)));
                            arrayList14.add(Boolean.valueOf(botCommand.ephemeral));
                        }
                    }
                }
                if (this.K0 != null && !km3.B(this.n)) {
                    yx1 yx1Var3 = this.K0;
                    if (yx1Var3.k4 == 0 && yx1Var3.j() != null && !this.K0.j().bot && !uwc.B(this.K0.j()) && !uwc.C(this.K0.j().id)) {
                        vi9 f = vi9.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            ui9 ui9Var = (ui9) f.b.get(i21);
                            if (!vi9.g(ui9Var.b)) {
                                String lowerCase3 = ui9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || cn.M3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(ui9Var);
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
                    long d1 = ((fi7) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            mv6 mv6Var = new mv6();
            mv6 mv6Var2 = new mv6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(x57.e0(this.f).n1);
            if (chat4 == null || (!hh2.p0(chat4) && !hh2.V(chat4))) {
                arrayList17.addAll(x57.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new jm6((byte) 11));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(km3.n(tL_topPeer.peer)), tL_topPeer);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    TLRPC.User a2 = v1.a2(Long.valueOf(((TLRPC.TL_topPeer) arrayList18.get(i25)).peer.user_id));
                    if (a2 != null) {
                        String p2 = uwc.p(a2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(a2);
                            mv6Var.k(a2.id, a2);
                            mv6Var2.k(a2.id, a2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            yx1 yx1Var4 = this.K0;
            if (yx1Var4 != null) {
                chat4 = yx1Var4.e;
                j = yx1Var4.w4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat4 = v1.N0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            ?? f2 = hwc.h(this.f).f();
            if (chat4 != null && (chatFull = this.w) != null && chatFull.participants != null && (!hh2.T(chat4) || chat4.megagroup)) {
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
                                    p = hh2.K(chat4, false);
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
                            ?? a22 = v1.a2(Long.valueOf(chatParticipant.user_id));
                            if (a22 != 0 && !uwc.D(a22) && mv6Var.h(a22.id) < 0) {
                                if (lowerCase4.length() != 0 || a22.deleted) {
                                    str7 = a22.first_name;
                                    String str14 = a22.last_name;
                                    p = uwc.p(a22);
                                    str8 = str14;
                                    chat = f2;
                                    j3 = a22.id;
                                    chat2 = a22;
                                    if (TextUtils.isEmpty(p)) {
                                    }
                                    if (!TextUtils.isEmpty(str7)) {
                                    }
                                    if (!TextUtils.isEmpty(str8)) {
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    arrayList16.add(a22);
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
                        p = uwc.p(f2);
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
                            if (j03.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(chat2);
                            mv6Var2.k(j3, chat2);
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
                ArrayList arrayList19 = pq7.v1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((TLRPC.Dialog) arrayList19.get(i29)).id > 0) {
                        TLRPC.User a23 = v1.a2(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i29)).id));
                        if (a23 != null && !uwc.D(a23) && mv6Var.h(a23.id) < 0) {
                            if (lowerCase4.length() != 0 || a23.deleted) {
                                String str15 = a23.first_name;
                                String str16 = a23.last_name;
                                String p3 = uwc.p(a23);
                                long j5 = a23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && j03.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(a23);
                                    mv6Var2.k(j5, a23);
                                }
                            } else {
                                arrayList16.add(a23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (N0 = v1.N0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i29)).id))) != null && N0.username != null && mv6Var.h(N0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(N0);
                        } else {
                            String str17 = N0.title;
                            String str18 = N0.username;
                            long j6 = N0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(N0);
                                mv6Var2.k(j6, N0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new xe7(mv6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((chat4 == null || !chat4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(mv6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                yt6 yt6Var2 = new yt6((Object) this, (Object) arrayList16, (Object) mv6Var2, (byte) 21);
                this.t0 = yt6Var2;
                cn.h3(yt6Var2, 1000L);
            } else {
                W(mv6Var2, arrayList16, true);
            }
            ye7 ye7Var2 = new ye7(this, chat4, lowerCase4, j4, arrayList16, mv6Var2, v1);
            this.I = ye7Var2;
            cn.h3(ye7Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        yx1 yx1Var;
        TLRPC.Chat chat;
        this.f = hwc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (yx1Var = this.K0) != null && (chat = yx1Var.e) != null) {
            boolean t = hh2.t(chat);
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

    public final void W(mv6 mv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || uwc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = mv6Var;
        yt6 yt6Var = this.t0;
        if (yt6Var != null) {
            cn.r(yt6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.a(!this.y.isEmpty());
        }
    }

    @Override // zo9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // zo9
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        w47 w47Var;
        if (i == j38.a2 || i == j38.b2) {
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
        if (i == j38.Z0) {
            w47 w47Var2 = this.J0;
            if (w47Var2 != null) {
                cn.g3(w47Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == j38.z0 && ((Integer) objArr[0]).intValue() == 0 && (w47Var = this.J0) != null) {
            cn.g3(w47Var);
            this.J0 = null;
        }
    }

    @Override // zo9
    public final void f() {
        t57 t57Var;
        String str;
        String str2;
        int i = this.Q0;
        hf7 hf7Var = this.Z;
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
                        if (!(obj instanceof ui9)) {
                            if (obj != obj2 && ((!(obj instanceof bf7) || !(obj2 instanceof bf7) || ((bf7) obj).a != ((bf7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof t57) && (obj2 instanceof t57) && (str = (t57Var = (t57) obj).b) != null) {
                                    t57 t57Var2 = (t57) obj2;
                                    if (str.equals(t57Var2.b) && (str2 = t57Var.a) != null && str2.equals(t57Var2.a)) {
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
            if (z && hf7Var != null) {
                hf7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (hf7Var != null) {
            this.Q0 = K();
            hf7Var.c();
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

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        yx1 yx1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 4) {
            jmb jmbVar = (jmb) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            bf7 bf7Var = (bf7) this.E0.get(i2);
            TLRPC.Document document = bf7Var.a;
            Object obj = bf7Var.b;
            e29 e29Var = jmbVar.n;
            yg0 yg0Var = jmbVar.a;
            jmbVar.c = obj;
            boolean i4 = fi7.i4(document);
            jmbVar.s = i4;
            if (i4) {
                e29Var.setColor(l8c.v0(null, l8c.X5, false));
                e29Var.L = true;
                e29Var.M = false;
                e29Var.invalidate();
            }
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            q0c f2 = hw3.f(document, l8c.U6, 1.0f, jmbVar.w);
            if (!fi7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    yg0Var.o(xz5.c(y, document), null, "webp", null, jmbVar.c);
                } else if (y != null) {
                    yg0Var.o(xz5.c(y, document), null, "webp", f2, jmbVar.c);
                } else {
                    yg0Var.o(xz5.b(document), null, "webp", f2, jmbVar.c);
                }
            } else if (f2 != null) {
                yg0Var.o(xz5.b(document), "80_80", null, f2, jmbVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                yg0Var.j(xz5.b(document), "80_80", xz5.c(y, document), null, 0, jmbVar.c);
            } else {
                f = 1.0f;
                yg0Var.o(xz5.b(document), "80_80", null, null, jmbVar.c);
            }
            jmbVar.b = document;
            Drawable background = jmbVar.getBackground();
            if (background != null) {
                background.setAlpha(j38.G3);
                n9c.x(jmbVar, background, l8c.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (jmbVar.s) {
                jmbVar.r = true;
            } else {
                jmbVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e29Var.getLayoutParams();
            if (hwc.h(hwc.w0).p()) {
                int M = cn.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = cn.M(8.0f);
                layoutParams.rightMargin = cn.M(8.0f);
                e29Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
            } else {
                int M2 = cn.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            }
            e29Var.setLocked(!hwc.h(hwc.w0).p());
            cn.X3(e29Var, jmbVar.r, 0.9f, true, false);
            jmbVar.invalidate();
            jmbVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!hh2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(xo6.M0(2131749200, null));
                    return;
                } else if (cn.F1(chat.banned_rights)) {
                    textView.setText(xo6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(xo6.a0("AttachInlineRestricted", null, 2131753921, xo6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            qi9 qi9Var = (qi9) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            qi9Var.a((ui9) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.X;
            boolean z = (tL_inlineBotSwitchPM == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((lw0) view).setText(tL_inlineBotSwitchPM != null ? tL_inlineBotSwitchPM.text : this.Y.text);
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
                ((t13) view).e((TLRPC.BotInlineResult) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            af7 af7Var = (af7) view;
            int i5 = i2 + 2;
            if (i5 == 0) {
                this.K = af7Var;
            } else {
                this.L = af7Var;
            }
            TLRPC.Chat chat2 = this.p0;
            if (chat2 == null && (yx1Var = this.K0) != null) {
                chat2 = yx1Var.e;
            }
            af7Var.a(i5, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        re7 re7Var = (re7) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                re7Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                re7Var.setChat((TLRPC.Chat) tLObject);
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
                        ac acVar = re7Var.b;
                        TextView textView2 = re7Var.c;
                        le0 le0Var = re7Var.d;
                        re7Var.a();
                        yg0 yg0Var2 = re7Var.a;
                        if (user != null) {
                            yg0Var2.setVisibility(0);
                            le0Var.q(user);
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
                                yg0Var2.setImageDrawable(le0Var);
                            } else {
                                yg0Var2.g(user, le0Var);
                            }
                        } else {
                            yg0Var2.setVisibility(4);
                        }
                        textView2.setVisibility(0);
                        if (booleanValue) {
                            pr2 pr2Var = new pr2(R.drawable.mini_ephemeral_hidden_14, 0);
                            pr2Var.a(l8c.u6);
                            pr2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            acVar.setText(spannableStringBuilder);
                        } else {
                            acVar.setText(str3);
                        }
                        textView2.setText(u24.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    re7Var.setEmojiSuggestion((t57) this.R.get(i2));
                }
            } else {
                re7Var.setText((String) this.M.get(i2));
            }
        }
        re7Var.setDivider(false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        h8c h8cVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    lw0 lw0Var = new lw0(context);
                    TextView textView = new TextView(context);
                    lw0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    n9c.X(textView, l8c.of, null);
                    textView.setTypeface(cn.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(xo6.a0 ? 5 : 3);
                    lw0Var.addView(textView, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = lw0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    n9c.X(textView2, l8c.t6, h8cVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new af7(h8cVar, context, z);
                    } else if (i != 7) {
                        jmb jmbVar = new jmb(context);
                        jmbVar.w = h8cVar;
                        yg0 yg0Var = new yg0(context);
                        jmbVar.a = yg0Var;
                        yg0Var.setAspectFit(true);
                        yg0Var.setLayerNum(1);
                        jmbVar.addView(yg0Var, mgf.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        jmbVar.setFocusable(true);
                        e29 e29Var = new e29(1, null, context);
                        jmbVar.n = e29Var;
                        e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                        e29Var.setImageReceiver(yg0Var.getImageReceiver());
                        jmbVar.addView(e29Var, mgf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = jmbVar;
                    } else {
                        View na2Var = new na2(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? l8c.q1(0.15f, -1) : l8c.u0(l8c.U6, h8cVar));
                        if (!z) {
                            n9c.x(na2Var, colorDrawable, l8c.U6, h8cVar, PorterDuff.Mode.SRC_IN);
                        }
                        sr2 sr2Var = new sr2(colorDrawable, l8c.X0(context, R.drawable.greydivider, l8c.u0(l8c.V6, h8cVar)), 0, 0);
                        sr2Var.x = true;
                        na2Var.setBackground(sr2Var);
                        view = na2Var;
                    }
                } else {
                    view = new qi9(h8cVar, context, false);
                }
            } else {
                t13 t13Var = new t13(context);
                t13Var.setDelegate(new se7(this));
                view2 = t13Var;
            }
            view = view2;
        } else {
            re7 re7Var = new re7(context, h8cVar);
            re7Var.setIsDarkTheme(false);
            view = re7Var;
        }
        return new eo9(view);
    }
}
