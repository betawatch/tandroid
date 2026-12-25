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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fka extends j11 {
    public final d81 R1;
    public final eka S1;
    public final rh5 T1;
    public final ika U1;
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
    public yja i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public xp0 m2;
    public int n2;
    public aq0 o2;
    public final vj7 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fka(e eVar, long j) {
        super(eVar, false);
        byte b = 0;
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
        this.p2 = new vj7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = cq7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        k93 k93Var = k93.h;
        this.g2 = new io(viewGroup, 0L, 350L, k93Var);
        ika ikaVar = new ika(getContext(), this.K0);
        this.U1 = ikaVar;
        ikaVar.setOnCloseClickListener(new zja(this, (byte) 7));
        ikaVar.setText(F0());
        ikaVar.setCloseImageVisible(true);
        ikaVar.f.c(false, 0.0f);
        eka ekaVar = new eka(this, getContext(), this.K0);
        this.S1 = ekaVar;
        int i = d7c.b5;
        f8c.h(i, this.K0, ekaVar);
        ekaVar.setOnSearchTextChange(new bka(this, b));
        this.T1 = new rh5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(ikaVar, eff.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(ekaVar, eff.f(-2.0f, -1, 55, i3, 0, i3, 0));
        zt0 zt0Var = new zt0(getContext(), this.K0, (un9) null);
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        f8c.h(i, this.K0, zt0Var);
        d81 d81Var = new d81(this.K0, getContext(), true);
        this.R1 = d81Var;
        d81Var.setOnClickListener(new aka(this, (byte) 1));
        zt0Var.addView(d81Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(zt0Var, eff.f(-2.0f, -1, 87, i4, 0, i4, 0));
        yja yjaVar = this.i2;
        un9 un9Var = this.m1;
        yjaVar.n = arrayList;
        yjaVar.f = un9Var;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(60.0f));
        this.m1.l(new wj7(this, (byte) 23));
        this.m1.setOnItemClickListener(new cka(this, b));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93Var);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new mt(this, (byte) 11));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!k09.B(tL_help_country)) {
            return false;
        }
        String lowerCase = cn.M3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || hd9.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = cn.M3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || hd9.s(" ", str, lowerCase2);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        yja yjaVar = new yja(this.K0, getContext(), true);
        this.i2 = yjaVar;
        return yjaVar;
    }

    @Override // h01
    public final void D() {
        super.D();
        cn.r(this.p2);
    }

    @Override // j11
    public final CharSequence F0() {
        byte b = this.l2;
        return b != 1 ? b != 2 ? b != 3 ? "" : uo6.M0(2131753243, null) : uo6.M0(2131753558, null) : uo6.M0(2131749369, null);
    }

    @Override // j11
    public final void I0(Canvas canvas, int i) {
        this.n2 = i;
        float f = cn.m;
        ika ikaVar = this.U1;
        ikaVar.setTranslationY(Math.max(i, (((ikaVar.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + f));
        float translationY = ikaVar.getTranslationY() + ikaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((r2.getMeasuredHeight() + ikaVar.getMeasuredHeight()) - cn.M(16.0f));
        int u0 = d7c.u0(d7c.b5, this.K0);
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
        arrayList.addAll(mq0.f(this.k2.id));
        e1(false, false);
        e1(true, true);
    }

    public final /* synthetic */ void V0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.c2;
            hashMap.putAll(map);
            this.d2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new j33(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override // h01
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        byte b = 2;
        TLRPC.Chat chat = this.k2;
        byte b2 = 1;
        if (i == 1) {
            long j = chat.id;
            dka dkaVar = new dka(this, z, (byte) 0);
            cq7 w1 = cq7.w1(yuc.w0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
            TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
            tLMethod_channels_getParticipants.channel = w1.j1(j);
            TLRPC.ChannelParticipantsFilter tL_channelParticipantsRecent = str == null ? new TLRPC.TL_channelParticipantsRecent() : new TLRPC.TL_channelParticipantsSearch();
            tLMethod_channels_getParticipants.filter = tL_channelParticipantsRecent;
            if (str == null) {
                str = "";
            }
            tL_channelParticipantsRecent.q = str;
            tLMethod_channels_getParticipants.offset = 0;
            tLMethod_channels_getParticipants.limit = 50;
            connectionsManager.sendRequest(tLMethod_channels_getParticipants, new ln(w1, dkaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            dka dkaVar2 = new dka(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yuc.w0);
            TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
            tLMethod_help_getCountriesList.lang_code = uo6.D0().B != null ? uo6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tLMethod_help_getCountriesList, new ug(dkaVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        bka bkaVar = new bka(this, b2);
        cq7 w12 = cq7.w1(yuc.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(yuc.w0);
        TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
        tLMethod_contacts_search.q = str;
        tLMethod_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tLMethod_contacts_search, new rl7((Object) w12, j2, (Object) bkaVar, (byte) 1));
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
            arrayList2.addAll(mq0.f(this.k2.id));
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
        eka ekaVar = this.S1;
        ekaVar.setText("");
        ekaVar.d.b(false);
        ekaVar.b(false, hashSet2, new zja(this, (byte) 5), this.e2);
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
                aq0 aq0Var = this.o2;
                if (aq0Var != null) {
                    aq0Var.c.k1.E(0);
                    yq0 yq0Var = aq0Var.a;
                    ArrayList arrayList2 = yq0Var.X1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = nq0.w;
                        yq0Var.c2 = 0;
                    } else {
                        int i2 = nq0.w;
                        yq0Var.c2 = 1;
                    }
                    yq0Var.h2 = 0;
                    yq0Var.b1(false, true);
                    yq0Var.a1(true);
                    yq0Var.S0();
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
                aq0 aq0Var2 = this.o2;
                if (aq0Var2 != null) {
                    bq0 bq0Var = aq0Var2.c;
                    bq0Var.k1.E(0);
                    yq0 yq0Var2 = aq0Var2.a;
                    boolean z2 = !bq0Var.d;
                    ArrayList arrayList4 = yq0Var2.W1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    yq0Var2.b1(z2, true);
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
                aq0 aq0Var3 = this.o2;
                if (aq0Var3 != null) {
                    aq0Var3.c.k1.E(0);
                    yq0 yq0Var3 = aq0Var3.a;
                    ArrayList arrayList7 = yq0Var3.Y1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    yq0Var3.b1(false, true);
                }
            }
        }
    }

    public final void a1(boolean z) {
        un9 un9Var = this.m1;
        if (!z) {
            un9Var.B0(0);
            return;
        }
        di6 di6Var = new di6(getContext(), 2, 0.6f);
        di6Var.a = 1;
        di6Var.p = cn.M(38.0f);
        un9Var.getLayoutManager().v0(di6Var);
    }

    public final void b1() {
        byte b = this.l2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : uo6.G((int) mq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : uo6.G((int) mq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : uo6.M0(2131753227, null);
        aq0 aq0Var = this.o2;
        if (aq0Var != null) {
            new b61(aq0Var.c.c, aq0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void c1(boolean z) {
        d81 d81Var = this.R1;
        d81Var.setShowZero(false);
        byte b = this.l2;
        d81Var.i(b != 1 ? (b == 2 || b == 3) ? uo6.M0(2131745508, null) : "" : uo6.M0(2131753244, null), z, true);
        HashSet hashSet = this.Y1;
        d81Var.c(hashSet.size(), z);
        d81Var.setEnabled(hashSet.size() > 0);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        yja yjaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = uo6.M0(2131749211, null);
            xja xjaVar = new xja(9, false);
            xjaVar.h = (byte) 1;
            xjaVar.i = R.drawable.menu_random;
            xjaVar.f = M0;
            arrayList2.add(xjaVar);
        }
        xja xjaVar2 = new xja(10, false);
        rh5 rh5Var = this.T1;
        xjaVar2.p = rh5Var;
        arrayList2.add(xjaVar2);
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
                        xja xjaVar3 = new xja(6, true);
                        xjaVar3.e = tL_help_country;
                        xjaVar3.j = contains;
                        arrayList4.add(xjaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = cn.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    xja xjaVar4 = new xja(7, false);
                    xjaVar4.f = upperCase;
                    arrayList2.add(xjaVar4);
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
            boolean contains2 = hashSet.contains(Long.valueOf(im3.m(inputPeer)));
            xja xjaVar5 = new xja(3, true);
            xjaVar5.d = inputPeer;
            xjaVar5.c = null;
            xjaVar5.j = contains2;
            arrayList2.add(xjaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new xja(5, false));
            i += cn.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i);
        xja xjaVar6 = new xja(-1, false);
        xjaVar6.k = max;
        arrayList2.add(xjaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            rh5Var.a(uo6.M0(2131743079, null), new aka(this, b2));
        } else if (z) {
            rh5Var.setRightText(null);
        } else {
            nk nkVar = rh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
        if (!z2 || (yjaVar = this.i2) == null) {
            return;
        }
        if (z) {
            yjaVar.E(arrayList, arrayList2);
        } else {
            yjaVar.f();
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        xp0 xp0Var = this.m2;
        if (xp0Var != null) {
            xp0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                c1(z);
                return;
            }
            View childAt = un9Var.getChildAt(i);
            if (childAt instanceof qka) {
                int U = RecyclerView.U(childAt) - 1;
                if (U >= 0) {
                    ArrayList arrayList = this.X1;
                    if (U < arrayList.size()) {
                        xja xjaVar = (xja) arrayList.get(U);
                        qka qkaVar = (qka) childAt;
                        qkaVar.c(xjaVar.j, z);
                        qkaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof hka) {
                ((hka) childAt).c(this.Y1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    public final void f1() {
        String H;
        byte b = this.l2;
        rh5 rh5Var = this.T1;
        if (b == 1) {
            TLRPC.Chat chat = this.k2;
            H = uo6.H(',', fh2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.i2.F(chat) - 1));
            rh5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = uo6.G((int) mq0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            rh5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = uo6.G((int) mq0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            rh5Var.setLayerHeight(1);
        }
        rh5Var.setText(H);
    }
}
