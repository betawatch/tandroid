// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gla extends k11 {
    public final f81 R1;
    public final fla S1;
    public final vh5 T1;
    public final jla U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final io g2;
    public String h2;
    public ala i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public yp0 m2;
    public int n2;
    public bq0 o2;
    public final kk7 p2;

    public gla(e eVar, long j) {
        super(eVar, false);
        byte b = 1;
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = cn.M(134.0f);
        this.p2 = new kk7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = pq7.v1(this.a).N0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        m93 m93Var = m93.h;
        this.g2 = new io(viewGroup, 0L, 350L, m93Var);
        jla jlaVar = new jla(getContext(), this.K0);
        this.U1 = jlaVar;
        jlaVar.setOnCloseClickListener(new bla(this, (byte) 7));
        jlaVar.setText(F0());
        jlaVar.setCloseImageVisible(true);
        jlaVar.f.c(false, 0.0f);
        fla flaVar = new fla(this, getContext(), this.K0);
        this.S1 = flaVar;
        int i = l8c.b5;
        n9c.h(i, this.K0, flaVar);
        flaVar.setOnSearchTextChange(new dla(this, (byte) 0));
        this.T1 = new vh5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(jlaVar, mgf.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(flaVar, mgf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        au0 au0Var = new au0(getContext(), this.K0, (uo9) null);
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        n9c.h(i, this.K0, au0Var);
        f81 f81Var = new f81(this.K0, getContext(), true);
        this.R1 = f81Var;
        f81Var.setOnClickListener(new cla(this, b));
        au0Var.addView(f81Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(au0Var, mgf.f(-2.0f, -1, 87, i4, 0, i4, 0));
        ala alaVar = this.i2;
        uo9 uo9Var = this.m1;
        alaVar.n = arrayList;
        alaVar.f = uo9Var;
        int i5 = this.v0;
        uo9Var.setPadding(i5, 0, i5, cn.M(60.0f));
        this.m1.l(new lk7(this, (byte) 23));
        this.m1.setOnItemClickListener(new wka(this, b));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93Var);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new mt(this, (byte) 11));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!j19.B(tL_help_country)) {
            return false;
        }
        String lowerCase = cn.M3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || dg9.t(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = cn.M3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || dg9.t(" ", str, lowerCase2);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        ala alaVar = new ala(this.K0, getContext(), true);
        this.i2 = alaVar;
        return alaVar;
    }

    @Override // i01
    public final void D() {
        super.D();
        cn.r(this.p2);
    }

    @Override // k11
    public final CharSequence F0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : xo6.M0(2131753243, null) : xo6.M0(2131753558, null) : xo6.M0(2131749366, null);
    }

    @Override // k11
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = cn.m;
        jla jlaVar = this.U1;
        jlaVar.setTranslationY(Math.max(i, (((jlaVar.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + f));
        float translationY = jlaVar.getTranslationY() + jlaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + jlaVar.getMeasuredHeight()) - cn.M(16.0f));
        int u0 = l8c.u0(l8c.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < cn.m;
        io ioVar = this.g2;
        int Y1 = cn.Y1(ioVar.e(z), max, 0);
        RectF rectF = cn.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, cn.M(14.0f) + this.b.getHeight());
        float M = (1.0f - ioVar.c) * cn.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.S1.setText("");
        cn.r(this.p2);
        ArrayList arrayList = this.a2;
        arrayList.clear();
        arrayList.addAll(nq0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new l33(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override // i01
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        TLRPC.Chat chat = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = chat.id;
            ela elaVar = new ela(this, z, (byte) 0);
            pq7 v1 = pq7.v1(hwc.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
            TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
            tLMethod_channels_getParticipants.channel = v1.i1(j);
            TLRPC.ChannelParticipantsFilter tL_channelParticipantsRecent = str == null ? new TLRPC.TL_channelParticipantsRecent() : new TLRPC.TL_channelParticipantsSearch();
            tLMethod_channels_getParticipants.filter = tL_channelParticipantsRecent;
            if (str == null) {
                str = "";
            }
            tL_channelParticipantsRecent.q = str;
            tLMethod_channels_getParticipants.offset = 0;
            tLMethod_channels_getParticipants.limit = 50;
            connectionsManager.sendRequest(tLMethod_channels_getParticipants, new ln(v1, elaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            ela elaVar2 = new ela(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(hwc.w0);
            TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
            tLMethod_help_getCountriesList.lang_code = xo6.D0().B != null ? xo6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tLMethod_help_getCountriesList, new ug(elaVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        dla dlaVar = new dla(this, b2);
        pq7 v12 = pq7.v1(hwc.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(hwc.w0);
        TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
        tLMethod_contacts_search.q = str;
        tLMethod_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tLMethod_contacts_search, new im7((Object) v12, j2, (Object) dlaVar, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(int i, ArrayList arrayList) {
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i == 1) {
            arrayList2.addAll(this.b2);
        } else if (i == 2) {
            arrayList2.addAll(nq0.f(this.k2.id));
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                long j = tLObject instanceof TLRPC.TL_inputPeerChat ? -((TLRPC.TL_inputPeerChat) tLObject).chat_id : 0L;
                if (tLObject instanceof TLRPC.TL_inputPeerChannel) {
                    j = -((TLRPC.TL_inputPeerChannel) tLObject).channel_id;
                }
                if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                }
                if (tLObject instanceof TLRPC.TL_help_country) {
                    j = ((TLRPC.TL_help_country) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        fla flaVar = this.S1;
        flaVar.setText("");
        flaVar.d.b(false);
        flaVar.b(false, hashSet2, new bla(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b == 1) {
                ArrayList arrayList = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(user);
                        }
                    }
                }
                bq0 bq0Var = this.o2;
                if (bq0Var != null) {
                    bq0Var.c.k1.E(0);
                    zq0 zq0Var = bq0Var.a;
                    ArrayList arrayList2 = zq0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = oq0.w;
                        zq0Var.c2 = 0;
                    } else {
                        int i2 = oq0.w;
                        zq0Var.c2 = 1;
                    }
                    zq0Var.h2 = 0;
                    zq0Var.b1(false, true);
                    zq0Var.a1(true);
                    zq0Var.S0();
                    return;
                }
                return;
            }
            if (b == 2) {
                ArrayList arrayList3 = new ArrayList();
                for (TLObject tLObject2 : linkedHashMap.values()) {
                    if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                        if (hashSet.contains(Long.valueOf(-chat.id))) {
                            arrayList3.add(chat);
                        }
                    }
                }
                bq0 bq0Var2 = this.o2;
                if (bq0Var2 != null) {
                    cq0 cq0Var = bq0Var2.c;
                    cq0Var.k1.E(0);
                    zq0 zq0Var2 = bq0Var2.a;
                    boolean z2 = !cq0Var.d;
                    ArrayList arrayList4 = zq0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    zq0Var2.b1(z2, true);
                    return;
                }
                return;
            }
            if (b == 3) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = this.e2;
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList6.get(i3);
                    i3++;
                    TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                    if (hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()))) {
                        arrayList5.add(tL_help_country);
                    }
                }
                bq0 bq0Var3 = this.o2;
                if (bq0Var3 != null) {
                    bq0Var3.c.k1.E(0);
                    zq0 zq0Var3 = bq0Var3.a;
                    ArrayList arrayList7 = zq0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    zq0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        uo9 uo9Var = this.m1;
        if (!z) {
            uo9Var.B0(0);
            return;
        }
        fi6 fi6Var = new fi6(getContext(), 2, 0.6f);
        fi6Var.a = 1;
        fi6Var.p = cn.M(38.0f);
        uo9Var.getLayoutManager().v0(fi6Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : xo6.G((int) nq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : xo6.G((int) nq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : xo6.M0(2131753227, null);
        bq0 bq0Var = this.o2;
        if (bq0Var != null) {
            new d61(bq0Var.c.c, bq0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        f81 f81Var = this.R1;
        f81Var.setShowZero(false);
        byte b = this.l2;
        f81Var.i(b != 1 ? (b == 2 || b == 3) ? xo6.M0(2131745505, null) : "" : xo6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        f81Var.c(hashSet.size(), z);
        f81Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        ala alaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = xo6.M0(2131749208, null);
            zka zkaVar = new zka(9, false);
            zkaVar.h = (byte) 1;
            zkaVar.i = R.drawable.menu_random;
            zkaVar.f = M0;
            arrayList2.add(zkaVar);
        }
        zka zkaVar2 = new zka(10, false);
        vh5 vh5Var = this.T1;
        zkaVar2.p = vh5Var;
        arrayList2.add(zkaVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(tL_help_country, cn.M3(this.h2).toLowerCase())) {
                        i += cn.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        zka zkaVar3 = new zka(6, true);
                        zkaVar3.e = tL_help_country;
                        zkaVar3.j = contains;
                        arrayList4.add(zkaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = cn.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    zka zkaVar4 = new zka(7, false);
                    zkaVar4.f = upperCase;
                    arrayList2.add(zkaVar4);
                    arrayList2.addAll(arrayList4);
                    i = M;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += cn.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(km3.m(inputPeer)));
            zka zkaVar5 = new zka(3, true);
            zkaVar5.d = inputPeer;
            zkaVar5.c = null;
            zkaVar5.j = contains2;
            arrayList2.add(zkaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new zka(5, false));
            i += cn.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i);
        zka zkaVar6 = new zka(-1, false);
        zkaVar6.k = max;
        arrayList2.add(zkaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            vh5Var.a(xo6.M0(2131743076, null), new cla(this, b2));
        } else if (z) {
            vh5Var.setRightText(null);
        } else {
            nk nkVar = vh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
        if (!z2 || (alaVar = this.i2) == null) {
            return;
        }
        if (z) {
            alaVar.E(arrayList, arrayList2);
        } else {
            alaVar.f();
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        yp0 yp0Var = this.m2;
        if (yp0Var != null) {
            yp0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = uo9Var.getChildAt(i);
            if (childAt instanceof rla) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        zka zkaVar = (zka) arrayList.get(U);
                        rla rlaVar = (rla) childAt;
                        rlaVar.c(zkaVar.j, z);
                        rlaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof ila) {
                ((ila) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        vh5 vh5Var = this.T1;
        if (b == 1) {
            TLRPC.Chat chat = this.k2;
            H = xo6.H(',', hh2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.i2.F(chat) - 1));
            vh5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = xo6.G((int) nq0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            vh5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = xo6.G((int) nq0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            vh5Var.setLayerHeight(1);
        }
        vh5Var.setText(H);
    }
}
