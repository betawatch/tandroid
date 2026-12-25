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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ne7 extends tn9 implements r28 {
    public TLRPC.User A0;
    public boolean B0;
    public ge7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public jv6 H;
    public String H0;
    public je7 I;
    public int I0;
    public String J;
    public i47 J0;
    public le7 K;
    public wx1 K0;
    public le7 L;
    public final z6c L0;
    public ArrayList M;
    public ArrayList N;
    public final qqa N0;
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
    public final se7 Z;
    public jv6 a0;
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
    public h74 r0;
    public final boolean s;
    public boolean s0;
    public vt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final wca x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = yuc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final fe7 M0 = new fe7(this, new ee7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public ne7(Context context, long j, long j2, se7 se7Var, z6c z6cVar, boolean z) {
        this.L0 = z6cVar;
        this.h = context;
        this.Z = se7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        wca wcaVar = new wca(true);
        this.x = wcaVar;
        wcaVar.a = new sp4((Object) this, (byte) 21);
        qqa qqaVar = (qqa) new jx0(v28.f(this.f), this).b;
        qqaVar.b(v28.Z0);
        qqaVar.b(v28.z0);
        this.N0 = qqaVar;
        qqaVar.b(v28.a2);
        qqaVar.b(v28.b2);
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

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return (this.A0 == null || this.l0) && this.E0 == null;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (yuc.h(this.f).p() || !qh7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new me7(str, document));
                this.F0.put(str2, document);
                h74 h74Var = this.r0;
                if (h74Var != null) {
                    h74Var.a();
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
            if ((hashMap == null || !hashMap.containsKey(str2)) && (yuc.h(this.f).p() || !qh7.i4(document))) {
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
                this.E0.add(new me7(obj, document));
                this.F0.put(str2, document);
            }
            i++;
            obj = obj;
        }
    }

    public final void G() {
        wx1 wx1Var = this.K0;
        if (wx1Var == null || wx1Var.getParentActivity() == null) {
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
            me7 me7Var = (me7) this.E0.get(i);
            TLRPC.PhotoSize y = mk4.y(me7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                mk4.I(this.f);
                if (!mk4.M(y, "webp", true, true).exists()) {
                    arrayList.add(mk4.t("webp", y));
                    mk4.I(this.f).Y(tz5.c(y, me7Var.a), me7Var.b, "webp", 1, 1);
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
                                    str = String.format("%s@%s", this.N.get(i), user != null ? lvc.p(user) : "");
                                } else {
                                    str = String.format("%s", this.N.get(i));
                                }
                                ArrayList arrayList10 = this.U;
                                if (arrayList10 == null || !((Boolean) arrayList10.get(i)).booleanValue()) {
                                    return str;
                                }
                                return new ke7(str, user != null ? user.id : 0L);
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
            return ((me7) this.E0.get(i)).a;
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
        return ((me7) this.E0.get(i)).b;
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
        fe7 fe7Var = this.M0;
        if (fe7Var != null) {
            fe7Var.o();
        }
        ge7 ge7Var = this.C0;
        if (ge7Var != null) {
            cn.r(ge7Var);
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
        ne7 ne7Var;
        wx1 wx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        se7 se7Var = this.Z;
        if (user == null || !user.bot || user.bot_inline_placeholder == null) {
            ne7Var = this;
            ne7Var.A0 = null;
            ne7Var.X = null;
            ne7Var.l0 = true;
        } else {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            wx1 wx1Var2 = this.K0;
            if (wx1Var2 != null && (chat = wx1Var2.e) != null) {
                boolean t = fh2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    se7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                if (cq7.w1(this.f).c4.getBoolean("inlinegeo_" + this.A0.id, false) || (wx1Var = this.K0) == null || wx1Var.getParentActivity() == null) {
                    ne7Var = this;
                    ne7Var.G();
                } else {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = uo6.M0(2131744979, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    ne7Var = this;
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new cz2(ne7Var, zArr, user2, false, (byte) 19));
                    byte b = 11;
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new tu6(ne7Var, zArr, b));
                    ne7Var.K0.showDialog(efVar, new ch(ne7Var, zArr, b));
                }
            } else {
                ne7Var = this;
            }
        }
        if (ne7Var.A0 == null) {
            ne7Var.z0 = true;
            ne7Var.X = null;
        } else {
            if (se7Var != null) {
                se7Var.b(true);
            }
            ne7Var.T(true, ne7Var.A0, ne7Var.v0, "");
        }
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            se7 se7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                } else {
                    se7Var.a(false);
                }
            }
            ge7 ge7Var = this.C0;
            if (ge7Var != null) {
                cn.r(ge7Var);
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
                if (se7Var != null) {
                    se7Var.b(false);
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
                if (se7Var != null) {
                    se7Var.b(false);
                    return;
                }
                return;
            }
            if (se7Var != null) {
                if (this.A0 != null) {
                    se7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    se7Var.b(false);
                }
            }
            cq7 w1 = cq7.w1(this.f);
            qs7 a0 = qs7.a0(this.f);
            this.v0 = str2;
            ge7 ge7Var2 = new ge7(this, str2, str, w1, a0);
            this.C0 = ge7Var2;
            cn.h3(ge7Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (!this.l0 || !this.d) {
            se7 se7Var = this.Z;
            if (se7Var != null) {
                se7Var.b(false);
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
        k09.A("_", str2, "_", sb);
        sb.append(this.n);
        sb.append("_");
        sb.append(user.id);
        sb.append("_");
        sb.append((!user.bot_inline_geo || this.D0.getLatitude() == -1000.0d) ? "" : Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude()));
        String sb2 = sb.toString();
        qs7 a0 = qs7.a0(this.f);
        ut6 ut6Var = new ut6(this, str, z, user, str2, a0, sb2);
        long j = user.id;
        if (j != this.W) {
            this.X = null;
            this.W = j;
        }
        if (z) {
            a0.N(sb2, ut6Var);
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = cq7.w1(this.f).u1(user);
        tLMethod_messages_getInlineBotResults.query = str;
        tLMethod_messages_getInlineBotResults.offset = str2;
        if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
            TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
            tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
            tL_inputGeoPoint.lat = cn.c0(this.D0.getLatitude());
            tLMethod_messages_getInlineBotResults.geo_point._long = cn.c0(this.D0.getLongitude());
        }
        if (im3.B(this.n)) {
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        } else {
            tLMethod_messages_getInlineBotResults.peer = cq7.w1(this.f).n1(this.n);
        }
        this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, ut6Var, 2);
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
    /* JADX WARN: Type inference failed for: r0v59, types: [se7] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v39, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v58, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v90 */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, ne7, zn9] */
    /* JADX WARN: Type inference failed for: r5v16, types: [le7] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList, jv6] */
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
        wx1 wx1Var;
        char c;
        int i3;
        String str3;
        String str4;
        int i4;
        boolean z4;
        int i5;
        ?? r5;
        le7 le7Var;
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
        wx1 wx1Var2 = this.K0;
        if (wx1Var2 != null) {
            chat3 = wx1Var2.e;
            wx1Var2.j();
        }
        TLRPC.Chat chat4 = chat3;
        vt6 vt6Var = this.t0;
        if (vt6Var != null) {
            cn.r(vt6Var);
            this.t0 = null;
        }
        if (this.n0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.n0, true);
            this.n0 = 0;
        }
        je7 je7Var = this.I;
        if (je7Var != null) {
            cn.r(je7Var);
            this.I = null;
        }
        i47 i47Var = this.J0;
        if (i47Var != null) {
            cn.r(i47Var);
            this.J0 = null;
        }
        if (TextUtils.isEmpty(charSequence2) || charSequence2.length() > cq7.w1(this.f).x1()) {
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
            h74 h74Var = this.r0;
            if (h74Var != null) {
                h74Var.a();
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
        boolean z8 = (z7 && (s24.h(str) || s24.h(this.H0))) ? z3 : false;
        if (z8 && (charSequence instanceof Spanned)) {
            co[] coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class);
            z8 = (coVarArr == null || coVarArr.length == 0) ? z3 : false;
        }
        int i10 = i7;
        if (this.c && z8 && (chat4 == null || fh2.t(chat4))) {
            this.G0.clear();
            int i11 = xwa.C;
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
            boolean z9 = cq7.w1(this.f).r4.f1.f;
            if (z9) {
                i2 = i;
                arrayList2 = arrayList;
                z6 = z9;
            } else {
                arrayList2 = arrayList;
                z6 = z9;
                i2 = i;
                this.J0 = new i47((ne7) this, charSequence, i2, arrayList2, z, z2);
                i57.e0(this.f).Z0(false, true, false, 0);
                i57.e0(this.f).Z0(false, true, false, 2);
                ArrayList arrayList4 = i57.e0(this.f).j0[0];
                ArrayList arrayList5 = i57.e0(this.f).j0[2];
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
                i57.e0(this.f).E(0);
                HashMap hashMap = i57.e0(this.f).h0;
                ArrayList arrayList6 = hashMap != null ? (ArrayList) hashMap.get(this.H0) : null;
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    F(null, arrayList6);
                }
                ArrayList arrayList7 = this.E0;
                if (arrayList7 != null) {
                    Collections.sort(arrayList7, new he7(arrayList5, arrayList4));
                }
            }
            if (xwa.C == 0 || z6) {
                String str10 = this.H0;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                tLMethod_messages_getStickers.emoticon = str;
                tLMethod_messages_getStickers.hash = 0L;
                this.I0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getStickers, new o34(this, str10, (byte) 28));
            }
            ArrayList arrayList8 = this.E0;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                if (xwa.C != 0 || this.E0.size() >= 5) {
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
            } else if (!this.c || (wx1Var = this.K0) == null || wx1Var.h != null || (!(chat4 == null || fh2.t(chat4)) || charSequence2.trim().length() < 2 || charSequence2.trim().indexOf(32) >= 0)) {
                str2 = null;
                S(null, null);
            } else {
                str2 = null;
                S(null, null);
            }
            c = 65535;
        }
        if (this.A0 == null) {
            cq7 w1 = cq7.w1(this.f);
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
                            if (fh2.V(chat4) && !TextUtils.isEmpty(fh2.K(chat4, false))) {
                                String substring2 = charSequence2.substring(i4);
                                this.J = substring2;
                                if (substring2.length() < 4 || !this.J.matches("^[#$][\\p{L}_-]+$")) {
                                    this.J = null;
                                }
                            }
                            wca wcaVar = this.x;
                            if (!wcaVar.s) {
                                qs7.a0(wcaVar.m).a.b(new tca(wcaVar, (byte) 0));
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
                le7Var = this.L;
                if (le7Var != null) {
                    le7Var.a(1, this.J, chat4);
                }
            } else {
                if (str12 == null) {
                    q(r11, 2);
                }
                r5 = this.K;
                if (r5 != 0) {
                }
                le7Var = this.L;
                if (le7Var != null) {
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
                        uca ucaVar = (uca) arrayList10.get(i18);
                        if (ucaVar != null && (str6 = ucaVar.a) != null && str6.startsWith(lowerCase)) {
                            arrayList9.add(ucaVar.a);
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
                            i57.e0(this.f).P(H0, false);
                        }
                        this.S = H0;
                        i57.e0(this.f).X(this.S, sb.toString(), false, new de7(this), xwa.D && yuc.h(this.f).p());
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
                if (this.K0 != null && !im3.B(this.n)) {
                    wx1 wx1Var3 = this.K0;
                    if (wx1Var3.k4 == 0 && wx1Var3.j() != null && !this.K0.j().bot && !lvc.B(this.K0.j()) && !lvc.C(this.K0.j().id)) {
                        vh9 f = vh9.f(this.f);
                        f.h();
                        this.P = lowerCase2;
                        this.Q = new ArrayList();
                        for (int i21 = 0; i21 < f.b.size(); i21++) {
                            uh9 uh9Var = (uh9) f.b.get(i21);
                            if (!vh9.g(uh9Var.b)) {
                                String lowerCase3 = uh9Var.b.toLowerCase();
                                if (lowerCase3.startsWith(lowerCase2) || cn.M3(lowerCase3).startsWith(lowerCase2)) {
                                    this.Q.add(uh9Var);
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
                    long d1 = ((qh7) arrayList2.get(i22)).d1();
                    if (d1 > 0 && !arrayList15.contains(Long.valueOf(d1))) {
                        arrayList15.add(Long.valueOf(d1));
                    }
                }
            }
            String lowerCase4 = sb.toString().toLowerCase();
            boolean z11 = lowerCase4.indexOf(32) >= 0;
            ArrayList arrayList16 = new ArrayList();
            jv6 jv6Var = new jv6();
            jv6 jv6Var2 = new jv6();
            ArrayList arrayList17 = new ArrayList();
            arrayList17.addAll(i57.e0(this.f).n1);
            if (chat4 == null || (!fh2.p0(chat4) && !fh2.V(chat4))) {
                arrayList17.addAll(i57.e0(this.f).o1);
            }
            List.-EL.sort(arrayList17, new gm6((byte) 11));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList17.size();
            int i23 = 0;
            while (i23 < size2) {
                Object obj = arrayList17.get(i23);
                i23++;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                Map.-EL.putIfAbsent(linkedHashMap, Long.valueOf(im3.n(tL_topPeer.peer)), tL_topPeer);
            }
            ArrayList arrayList18 = new ArrayList(linkedHashMap.values());
            if (!z && this.j0 && i4 == 0 && !arrayList18.isEmpty()) {
                int i24 = 0;
                for (int i25 = 0; i25 < arrayList18.size(); i25++) {
                    TLRPC.User b2 = w1.b2(Long.valueOf(((TLRPC.TL_topPeer) arrayList18.get(i25)).peer.user_id));
                    if (b2 != null) {
                        String p2 = lvc.p(b2);
                        if (!TextUtils.isEmpty(p2) && (lowerCase4.length() == 0 || p2.toLowerCase().startsWith(lowerCase4))) {
                            arrayList16.add(b2);
                            jv6Var.k(b2.id, b2);
                            jv6Var2.k(b2.id, b2);
                            i24++;
                        }
                        if (i24 == 5) {
                            break;
                        }
                    }
                }
            }
            wx1 wx1Var4 = this.K0;
            if (wx1Var4 != null) {
                chat4 = wx1Var4.e;
                j = wx1Var4.w4;
            } else {
                TLRPC.ChatFull chatFull2 = this.w;
                if (chatFull2 != null) {
                    chat4 = w1.O0(Long.valueOf(chatFull2.id));
                }
                j = 0;
            }
            ?? f2 = yuc.h(this.f).f();
            if (chat4 != null && (chatFull = this.w) != null && chatFull.participants != null && (!fh2.T(chat4) || chat4.megagroup)) {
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
                                    p = fh2.K(chat4, false);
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
                            if (b22 != 0 && !lvc.D(b22) && jv6Var.h(b22.id) < 0) {
                                if (lowerCase4.length() != 0 || b22.deleted) {
                                    str7 = b22.first_name;
                                    String str14 = b22.last_name;
                                    p = lvc.p(b22);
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
                        p = lvc.p(f2);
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
                            if (h03.m(0, str7, str8).toLowerCase().startsWith(lowerCase4)) {
                            }
                            arrayList16.add(chat2);
                            jv6Var2.k(j3, chat2);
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
                ArrayList arrayList19 = cq7.w1(this.f).y;
                for (int i29 = 0; i29 < arrayList19.size(); i29++) {
                    if (((TLRPC.Dialog) arrayList19.get(i29)).id > 0) {
                        TLRPC.User b23 = w1.b2(Long.valueOf(((TLRPC.Dialog) arrayList19.get(i29)).id));
                        if (b23 != null && !lvc.D(b23) && jv6Var.h(b23.id) < 0) {
                            if (lowerCase4.length() != 0 || b23.deleted) {
                                String str15 = b23.first_name;
                                String str16 = b23.last_name;
                                String p3 = lvc.p(b23);
                                long j5 = b23.id;
                                if ((!TextUtils.isEmpty(p3) && p3.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str15) && str15.toLowerCase().startsWith(lowerCase4)) || ((!TextUtils.isEmpty(str16) && str16.toLowerCase().startsWith(lowerCase4)) || (z12 && h03.m(0, str15, str16).toLowerCase().startsWith(lowerCase4))))) {
                                    arrayList16.add(b23);
                                    jv6Var2.k(j5, b23);
                                }
                            } else {
                                arrayList16.add(b23);
                            }
                        }
                    } else if (!TextUtils.isEmpty(lowerCase4) && (O0 = w1.O0(Long.valueOf(-((TLRPC.Dialog) arrayList19.get(i29)).id))) != null && O0.username != null && jv6Var.h(O0.id) < 0) {
                        if (lowerCase4.length() == 0) {
                            arrayList16.add(O0);
                        } else {
                            String str17 = O0.title;
                            String str18 = O0.username;
                            long j6 = O0.id;
                            if ((!TextUtils.isEmpty(str18) && str18.toLowerCase().startsWith(lowerCase4)) || (!TextUtils.isEmpty(str17) && str17.toLowerCase().startsWith(lowerCase4))) {
                                arrayList16.add(O0);
                                jv6Var2.k(j6, O0);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList16, new ie7(jv6Var2, arrayList15));
            this.M = null;
            this.E0 = null;
            this.Q = null;
            this.N = null;
            this.U = null;
            this.O = null;
            this.T = null;
            this.R = null;
            if (((chat4 == null || !chat4.megagroup) && !this.q0) || lowerCase4.length() <= 0) {
                W(jv6Var2, arrayList16, true);
                return;
            }
            if (arrayList16.size() < 5) {
                vt6 vt6Var2 = new vt6((Object) this, (Object) arrayList16, (Object) jv6Var2, (byte) 21);
                this.t0 = vt6Var2;
                cn.h3(vt6Var2, 1000L);
            } else {
                W(jv6Var2, arrayList16, true);
            }
            je7 je7Var2 = new je7(this, chat4, lowerCase4, j4, arrayList16, jv6Var2, w1);
            this.I = je7Var2;
            cn.h3(je7Var2, 200L);
        }
    }

    public final void V(TLRPC.ChatFull chatFull) {
        wx1 wx1Var;
        TLRPC.Chat chat;
        this.f = yuc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (wx1Var = this.K0) != null && (chat = wx1Var.e) != null) {
            boolean t = fh2.t(chat);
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

    public final void W(jv6 jv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || lvc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = jv6Var;
        vt6 vt6Var = this.t0;
        if (vt6Var != null) {
            cn.r(vt6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.a(!this.y.isEmpty());
        }
    }

    @Override // zn9
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override // zn9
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i47 i47Var;
        if (i == v28.a2 || i == v28.b2) {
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
        if (i == v28.Z0) {
            i47 i47Var2 = this.J0;
            if (i47Var2 != null) {
                cn.g3(i47Var2);
                this.J0 = null;
                return;
            }
            return;
        }
        if (i == v28.z0 && ((Integer) objArr[0]).intValue() == 0 && (i47Var = this.J0) != null) {
            cn.g3(i47Var);
            this.J0 = null;
        }
    }

    @Override // zn9
    public final void f() {
        e57 e57Var;
        String str;
        String str2;
        int i = this.Q0;
        se7 se7Var = this.Z;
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
                        if (!(obj instanceof uh9)) {
                            if (obj != obj2 && ((!(obj instanceof me7) || !(obj2 instanceof me7) || ((me7) obj).a != ((me7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof e57) && (obj2 instanceof e57) && (str = (e57Var = (e57) obj).b) != null) {
                                    e57 e57Var2 = (e57) obj2;
                                    if (str.equals(e57Var2.b) && (str2 = e57Var.a) != null && str2.equals(e57Var2.a)) {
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
            if (z && se7Var != null) {
                se7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (se7Var != null) {
            this.Q0 = K();
            se7Var.c();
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        wx1 wx1Var;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str = this.J;
        int i2 = str != null ? i - 2 : i;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 4) {
            klb klbVar = (klb) view;
            if (i2 < 0 || i2 >= this.E0.size()) {
                return;
            }
            me7 me7Var = (me7) this.E0.get(i2);
            TLRPC.Document document = me7Var.a;
            Object obj = me7Var.b;
            f19 f19Var = klbVar.n;
            yg0 yg0Var = klbVar.a;
            klbVar.c = obj;
            boolean i4 = qh7.i4(document);
            klbVar.s = i4;
            if (i4) {
                f19Var.setColor(d7c.v0(null, d7c.X5, false));
                f19Var.L = true;
                f19Var.M = false;
                f19Var.invalidate();
            }
            TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
            jzb f2 = fw3.f(document, d7c.U6, 1.0f, klbVar.w);
            if (!qh7.p(document)) {
                f = 1.0f;
                if (f2 == null) {
                    yg0Var.o(tz5.c(y, document), null, "webp", null, klbVar.c);
                } else if (y != null) {
                    yg0Var.o(tz5.c(y, document), null, "webp", f2, klbVar.c);
                } else {
                    yg0Var.o(tz5.b(document), null, "webp", f2, klbVar.c);
                }
            } else if (f2 != null) {
                yg0Var.o(tz5.b(document), "80_80", null, f2, klbVar.c);
                f = 1.0f;
            } else if (y != null) {
                f = 1.0f;
                yg0Var.j(tz5.b(document), "80_80", tz5.c(y, document), null, 0, klbVar.c);
            } else {
                f = 1.0f;
                yg0Var.o(tz5.b(document), "80_80", null, null, klbVar.c);
            }
            klbVar.b = document;
            Drawable background = klbVar.getBackground();
            if (background != null) {
                background.setAlpha(v28.G3);
                f8c.x(klbVar, background, d7c.nf, null, PorterDuff.Mode.MULTIPLY);
            }
            if (klbVar.s) {
                klbVar.r = true;
            } else {
                klbVar.r = false;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f19Var.getLayoutParams();
            if (yuc.h(yuc.w0).p()) {
                int M = cn.M(16.0f);
                layoutParams.width = M;
                layoutParams.height = M;
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = cn.M(8.0f);
                layoutParams.rightMargin = cn.M(8.0f);
                f19Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
            } else {
                int M2 = cn.M(24.0f);
                layoutParams.width = M2;
                layoutParams.height = M2;
                layoutParams.gravity = 81;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            }
            f19Var.setLocked(!yuc.h(yuc.w0).p());
            cn.X3(f19Var, klbVar.r, 0.9f, true, false);
            klbVar.invalidate();
            klbVar.setClearsInputField(true);
            return;
        }
        if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!fh2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(uo6.M0(2131749203, null));
                    return;
                } else if (cn.F1(chat.banned_rights)) {
                    textView.setText(uo6.M0(2131753920, null));
                    return;
                } else {
                    textView.setText(uo6.a0("AttachInlineRestricted", null, 2131753921, uo6.v(chat.banned_rights.until_date)));
                    return;
                }
            }
            return;
        }
        if (i3 == 5) {
            qh9 qh9Var = (qh9) view;
            ArrayList arrayList = this.Q;
            if (arrayList == null || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            qh9Var.a((uh9) this.Q.get(i2), this.P, false);
            return;
        }
        ArrayList arrayList2 = this.V;
        if (arrayList2 != null) {
            TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.X;
            boolean z = (tL_inlineBotSwitchPM == null && this.Y == null) ? false : true;
            if (i3 == 2) {
                if (z) {
                    ((kw0) view).setText(tL_inlineBotSwitchPM != null ? tL_inlineBotSwitchPM.text : this.Y.text);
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
                ((r13) view).e((TLRPC.BotInlineResult) this.V.get(i2), this.A0, this.B0, i2 != this.V.size() - 1, z && i2 == 0, "gif".equals(this.u0));
                return;
            }
        }
        if (i3 == 6) {
            le7 le7Var = (le7) view;
            int i5 = i2 + 2;
            if (i5 == 0) {
                this.K = le7Var;
            } else {
                this.L = le7Var;
            }
            TLRPC.Chat chat2 = this.p0;
            if (chat2 == null && (wx1Var = this.K0) != null) {
                chat2 = wx1Var.e;
            }
            le7Var.a(i5, str, chat2);
            return;
        }
        if (i3 == 7) {
            return;
        }
        ce7 ce7Var = (ce7) view;
        ArrayList arrayList3 = this.y;
        if (arrayList3 != null) {
            TLObject tLObject = (TLObject) arrayList3.get(i2);
            if (tLObject instanceof TLRPC.User) {
                ce7Var.setUser((TLRPC.User) tLObject);
            } else if (tLObject instanceof TLRPC.Chat) {
                ce7Var.setChat((TLRPC.Chat) tLObject);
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
                        ac acVar = ce7Var.b;
                        TextView textView2 = ce7Var.c;
                        le0 le0Var = ce7Var.d;
                        ce7Var.a();
                        yg0 yg0Var2 = ce7Var.a;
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
                            nr2 nr2Var = new nr2(R.drawable.mini_ephemeral_hidden_14, 0);
                            nr2Var.a(d7c.u6);
                            nr2Var.n = 1;
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                            spannableStringBuilder.append((CharSequence) " *");
                            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            acVar.setText(spannableStringBuilder);
                        } else {
                            acVar.setText(str3);
                        }
                        textView2.setText(s24.m(str2, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                } else {
                    ce7Var.setEmojiSuggestion((e57) this.R.get(i2));
                }
            } else {
                ce7Var.setText((String) this.M.get(i2));
            }
        }
        ce7Var.setDivider(false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        z6c z6cVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    kw0 kw0Var = new kw0(context);
                    TextView textView = new TextView(context);
                    kw0Var.a = textView;
                    textView.setTextSize(1, 15.0f);
                    f8c.X(textView, d7c.of, null);
                    textView.setTypeface(cn.o());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setGravity(uo6.a0 ? 5 : 3);
                    kw0Var.addView(textView, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    view = kw0Var;
                } else if (i == 3) {
                    TextView textView2 = new TextView(context);
                    textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    textView2.setTextSize(1, 14.0f);
                    f8c.X(textView2, d7c.t6, z6cVar);
                    view = textView2;
                } else if (i != 5) {
                    boolean z = this.s;
                    if (i == 6) {
                        view2 = new le7(z6cVar, context, z);
                    } else if (i != 7) {
                        klb klbVar = new klb(context);
                        klbVar.w = z6cVar;
                        yg0 yg0Var = new yg0(context);
                        klbVar.a = yg0Var;
                        yg0Var.setAspectFit(true);
                        yg0Var.setLayerNum(1);
                        klbVar.addView(yg0Var, eff.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                        klbVar.setFocusable(true);
                        f19 f19Var = new f19(1, null, context);
                        klbVar.n = f19Var;
                        f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                        f19Var.setImageReceiver(yg0Var.getImageReceiver());
                        klbVar.addView(f19Var, eff.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                        view = klbVar;
                    } else {
                        View la2Var = new la2(context, (byte) 13);
                        ColorDrawable colorDrawable = new ColorDrawable(z ? d7c.q1(0.15f, -1) : d7c.u0(d7c.U6, z6cVar));
                        if (!z) {
                            f8c.x(la2Var, colorDrawable, d7c.U6, z6cVar, PorterDuff.Mode.SRC_IN);
                        }
                        qr2 qr2Var = new qr2(colorDrawable, d7c.X0(context, R.drawable.greydivider, d7c.u0(d7c.V6, z6cVar)), 0, 0);
                        qr2Var.x = true;
                        la2Var.setBackground(qr2Var);
                        view = la2Var;
                    }
                } else {
                    view = new qh9(z6cVar, context, false);
                }
            } else {
                r13 r13Var = new r13(context);
                r13Var.setDelegate(new de7(this));
                view2 = r13Var;
            }
            view = view2;
        } else {
            ce7 ce7Var = new ce7(context, z6cVar);
            ce7Var.setIsDarkTheme(false);
            view = ce7Var;
        }
        return new en9(view);
    }
}
