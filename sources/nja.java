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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nja extends k01 {
    public final f71 R1;
    public final mja S1;
    public final og5 T1;
    public final qja U1;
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
    public final hn g2;
    public String h2;
    public hja i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public yo0 m2;
    public int n2;
    public bp0 o2;
    public final zi7 p2;

    public nja(e eVar, long j) {
        super(eVar, false);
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
        this.j2 = cm.M(134.0f);
        this.p2 = new zi7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = ep7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        i83 i83Var = i83.h;
        this.g2 = new hn(viewGroup, 0L, 350L, i83Var);
        qja qjaVar = new qja(getContext(), this.K0);
        this.U1 = qjaVar;
        qjaVar.setOnCloseClickListener(new ija(this, (byte) 7));
        qjaVar.setText(E0());
        qjaVar.setCloseImageVisible(true);
        qjaVar.f.c(false, 0.0f);
        mja mjaVar = new mja(this, getContext(), this.K0);
        this.S1 = mjaVar;
        int i = j6c.b5;
        m7c.h(i, this.K0, mjaVar);
        mjaVar.setOnSearchTextChange(new kja(this, (byte) 0));
        this.T1 = new og5(getContext(), this.K0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(qjaVar, zdf.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(mjaVar, zdf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        at0 at0Var = new at0(getContext(), this.K0, (bn9) null);
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(10.0f));
        m7c.h(i, this.K0, at0Var);
        f71 f71Var = new f71(this.K0, getContext(), true);
        this.R1 = f71Var;
        f71Var.setOnClickListener(new jja(this, (byte) 1));
        at0Var.addView(f71Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(at0Var, zdf.f(-2.0f, -1, 87, i4, 0, i4, 0));
        hja hjaVar = this.i2;
        bn9 bn9Var = this.m1;
        hjaVar.n = arrayList;
        hjaVar.f = bn9Var;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(60.0f));
        this.m1.l(new xu7(this, (byte) 22));
        this.m1.setOnItemClickListener(new dp9((Object) this, (byte) 28));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83Var);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        this.m1.i(new ls(this, (byte) 11));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!wz8.B(tL_help_country)) {
            return false;
        }
        String lowerCase = cm.L3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || le9.t(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = cm.L3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || le9.t(" ", str, lowerCase2);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        hja hjaVar = new hja(this.K0, getContext(), true);
        this.i2 = hjaVar;
        return hjaVar;
    }

    @Override // jz0
    public final void C() {
        super.C();
        cm.r(this.p2);
    }

    @Override // k01
    public final CharSequence E0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : on6.M0(2131753275, null) : on6.M0(2131753590, null) : on6.M0(2131749412, null);
    }

    @Override // k01
    public final void H0(Canvas canvas, int i) {
        this.n2 = i;
        float f = cm.m;
        qja qjaVar = this.U1;
        qjaVar.setTranslationY(Math.max(i, (((qjaVar.getMeasuredHeight() - cm.m) - cm.M(40.0f)) / 2.0f) + f));
        float translationY = qjaVar.getTranslationY() + qjaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + qjaVar.getMeasuredHeight()) - cm.M(16.0f));
        int u0 = j6c.u0(j6c.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < cm.m;
        hn hnVar = this.g2;
        int X1 = cm.X1(hnVar.d(z), max, 0);
        RectF rectF = cm.P;
        rectF.set(this.v0, X1, this.b.getWidth() - this.v0, cm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - hnVar.c) * cm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.S1.setText("");
        cm.r(this.p2);
        ArrayList arrayList = this.a2;
        arrayList.clear();
        arrayList.addAll(np0.f(this.k2.id));
        d1(false, false);
        d1(true, true);
    }

    public final /* synthetic */ void U0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new j23(this, (byte) 1));
        }
        if (this.l2 == 3) {
            d1(true, true);
            Z0(true);
        }
    }

    @Override // jz0
    public final void V(Configuration configuration) {
        c1(false, true);
    }

    public final void V0(int i, String str, boolean z) {
        byte b = 2;
        TLRPC.Chat chat = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = chat.id;
            lja ljaVar = new lja(this, z, (byte) 0);
            ep7 s1 = ep7.s1(ztc.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
            TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
            tL_channels_getParticipants.channel = s1.h1(j);
            TLRPC.ChannelParticipantsFilter tL_channelParticipantsRecent = str == null ? new TLRPC.TL_channelParticipantsRecent() : new TLRPC.TL_channelParticipantsSearch();
            tL_channels_getParticipants.filter = tL_channelParticipantsRecent;
            if (str == null) {
                str = "";
            }
            tL_channelParticipantsRecent.q = str;
            tL_channels_getParticipants.offset = 0;
            tL_channels_getParticipants.limit = 50;
            connectionsManager.sendRequest(tL_channels_getParticipants, new lm(s1, ljaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            lja ljaVar2 = new lja(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ztc.w0);
            TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
            tL_help_getCountriesList.lang_code = on6.D0().B != null ? on6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tL_help_getCountriesList, new uf(ljaVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        kja kjaVar = new kja(this, b2);
        ep7 s12 = ep7.s1(ztc.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(ztc.w0);
        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
        tL_contacts_search.q = str;
        tL_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tL_contacts_search, new vk7((Object) s12, j2, (Object) kjaVar, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(int i, ArrayList arrayList) {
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
            arrayList2.addAll(np0.f(this.k2.id));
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
        mja mjaVar = this.S1;
        mjaVar.setText("");
        mjaVar.d.b(false);
        mjaVar.b(false, hashSet2, new ija(this, (byte) 5), this.e2);
        e1();
        d1(false, true);
        this.U1.setText(E0());
        b1(false);
        Z0(false);
    }

    public final void Y0(boolean z) {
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
                bp0 bp0Var = this.o2;
                if (bp0Var != null) {
                    bp0Var.c.k1.E(0);
                    zp0 zp0Var = bp0Var.a;
                    ArrayList arrayList2 = zp0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = op0.w;
                        zp0Var.c2 = 0;
                    } else {
                        int i2 = op0.w;
                        zp0Var.c2 = 1;
                    }
                    zp0Var.h2 = 0;
                    zp0Var.a1(false, true);
                    zp0Var.Z0(true);
                    zp0Var.R0();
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
                bp0 bp0Var2 = this.o2;
                if (bp0Var2 != null) {
                    cp0 cp0Var = bp0Var2.c;
                    cp0Var.k1.E(0);
                    zp0 zp0Var2 = bp0Var2.a;
                    boolean z2 = !cp0Var.d;
                    ArrayList arrayList4 = zp0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    zp0Var2.a1(z2, true);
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
                bp0 bp0Var3 = this.o2;
                if (bp0Var3 != null) {
                    bp0Var3.c.k1.E(0);
                    zp0 zp0Var3 = bp0Var3.a;
                    ArrayList arrayList7 = zp0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    zp0Var3.a1(false, true);
                }
            }
        }
    }

    public final void Z0(boolean z) {
        bn9 bn9Var = this.m1;
        if (!z) {
            bn9Var.B0(0);
            return;
        }
        wg6 wg6Var = new wg6(getContext(), 2, 0.6f);
        wg6Var.a = 1;
        wg6Var.p = cm.M(38.0f);
        bn9Var.getLayoutManager().v0(wg6Var);
    }

    public final void a1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : on6.G((int) np0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : on6.G((int) np0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : on6.M0(2131753259, null);
        bp0 bp0Var = this.o2;
        if (bp0Var != null) {
            new d51(bp0Var.c.c, bp0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void b1(boolean z) {
        f71 f71Var = this.R1;
        f71Var.setShowZero(false);
        byte b = this.l2;
        f71Var.i(b != 1 ? (b == 2 || b == 3) ? on6.M0(2131745550, null) : "" : on6.M0(2131753276, null), z, true);
        HashSet hashSet = this.Y1;
        f71Var.c(hashSet.size(), z);
        f71Var.setEnabled(hashSet.size() > 0);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        hja hjaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = on6.M0(2131749254, null);
            gja gjaVar = new gja(9, false);
            gjaVar.h = (byte) 1;
            gjaVar.i = R.drawable.menu_random;
            gjaVar.f = M0;
            arrayList2.add(gjaVar);
        }
        gja gjaVar2 = new gja(10, false);
        og5 og5Var = this.T1;
        gjaVar2.p = og5Var;
        arrayList2.add(gjaVar2);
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
                    if (TextUtils.isEmpty(this.h2) || W0(tL_help_country, cm.L3(this.h2).toLowerCase())) {
                        i += cm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        gja gjaVar3 = new gja(6, true);
                        gjaVar3.e = tL_help_country;
                        gjaVar3.j = contains;
                        arrayList4.add(gjaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = cm.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    gja gjaVar4 = new gja(7, false);
                    gjaVar4.f = upperCase;
                    arrayList2.add(gjaVar4);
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
            i += cm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(gl3.m(inputPeer)));
            gja gjaVar5 = new gja(3, true);
            gjaVar5.d = inputPeer;
            gjaVar5.c = null;
            gjaVar5.j = contains2;
            arrayList2.add(gjaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new gja(5, false));
            i += cm.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (cm.q.y * 0.6f)) - i);
        gja gjaVar6 = new gja(-1, false);
        gjaVar6.k = max;
        arrayList2.add(gjaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            og5Var.a(on6.M0(2131743152, null), new jja(this, b2));
        } else if (z) {
            og5Var.setRightText(null);
        } else {
            nj njVar = og5Var.b;
            njVar.c(null, false, true);
            njVar.setOnClickListener(null);
            njVar.setVisibility(0);
        }
        if (!z2 || (hjaVar = this.i2) == null) {
            return;
        }
        if (z) {
            hjaVar.E(arrayList, arrayList2);
        } else {
            hjaVar.f();
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                b1(z);
                return;
            }
            View childAt = bn9Var.getChildAt(i);
            if (childAt instanceof yja) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        gja gjaVar = (gja) arrayList.get(U);
                        yja yjaVar = (yja) childAt;
                        yjaVar.c(gjaVar.j, z);
                        yjaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof pja) {
                ((pja) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        yo0 yo0Var = this.m2;
        if (yo0Var != null) {
            yo0Var.run();
        }
    }

    public final void e1() {
        String H;
        byte b = this.l2;
        og5 og5Var = this.T1;
        if (b == 1) {
            TLRPC.Chat chat = this.k2;
            H = on6.H(',', dg2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.i2.F(chat) - 1));
            og5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = on6.G((int) np0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            og5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = on6.G((int) np0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            og5Var.setLayerHeight(1);
        }
        og5Var.setText(H);
    }
}
