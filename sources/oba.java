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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oba extends wz0 {
    public final o61 O1;
    public final nba P1;
    public final sb5 Q1;
    public final rba R1;
    public final Paint S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final HashSet V1;
    public final HashSet W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final HashMap Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public final gn d2;
    public String e2;
    public iba f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public io0 j2;
    public int k2;
    public lo0 l2;
    public final dd7 m2;

    public oba(e eVar, long j) {
        super(eVar, false);
        this.S1 = new Paint(1);
        this.T1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        this.V1 = new HashSet();
        this.W1 = new HashSet();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new HashMap();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new LinkedHashMap();
        this.g2 = bm.M(134.0f);
        byte b = 26;
        this.m2 = new dd7(this, b);
        this.s0 = 0;
        this.h2 = ij7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        f73 f73Var = f73.h;
        this.d2 = new gn(viewGroup, 0L, 350L, f73Var);
        rba rbaVar = new rba(getContext(), this.H0);
        this.R1 = rbaVar;
        rbaVar.setOnCloseClickListener(new jba(this, (byte) 7));
        rbaVar.setText(E0());
        rbaVar.setCloseImageVisible(true);
        rbaVar.f.c(false, 0.0f);
        nba nbaVar = new nba(this, getContext(), this.H0);
        this.P1 = nbaVar;
        int i = vxb.b5;
        xyb.h(i, this.H0, nbaVar);
        nbaVar.setOnSearchTextChange(new lba(this, (byte) 0));
        this.Q1 = new sb5(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(rbaVar, x2f.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(nbaVar, x2f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ms0 ms0Var = new ms0(getContext(), this.H0, (ag9) null);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        xyb.h(i, this.H0, ms0Var);
        o61 o61Var = new o61(this.H0, getContext(), true);
        this.O1 = o61Var;
        o61Var.setOnClickListener(new kba(this, (byte) 1));
        ms0Var.addView(o61Var, x2f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(ms0Var, x2f.f(-2.0f, -1, 87, i4, 0, i4, 0));
        iba ibaVar = this.f2;
        ag9 ag9Var = this.j1;
        ibaVar.n = arrayList;
        ibaVar.f = ag9Var;
        int i5 = this.s0;
        ag9Var.setPadding(i5, 0, i5, bm.M(60.0f));
        this.j1.k(new wo7(this, (byte) 22));
        this.j1.setOnItemClickListener(new qn9(this, b));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73Var);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 10));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!zs8.B(tL_help_country)) {
            return false;
        }
        String lowerCase = bm.L3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || ms9.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = bm.L3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || ms9.s(" ", str, lowerCase2);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        iba ibaVar = new iba(this.H0, getContext(), true);
        this.f2 = ibaVar;
        return ibaVar;
    }

    @Override // vy0
    public final void E() {
        super.E();
        bm.r(this.m2);
    }

    @Override // wz0
    public final CharSequence E0() {
        byte b = this.i2;
        return b != 1 ? b != 2 ? b != 3 ? "" : fi6.M0(2131753275, null) : fi6.M0(2131753590, null) : fi6.M0(2131749436, null);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        this.k2 = i;
        float f = bm.m;
        rba rbaVar = this.R1;
        rbaVar.setTranslationY(Math.max(i, (((rbaVar.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + f));
        float translationY = rbaVar.getTranslationY() + rbaVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((r2.getMeasuredHeight() + rbaVar.getMeasuredHeight()) - bm.M(16.0f));
        int u0 = vxb.u0(vxb.b5, this.H0);
        Paint paint = this.S1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        boolean z = max < bm.m;
        gn gnVar = this.d2;
        int X1 = bm.X1(gnVar.d(z), max, 0);
        RectF rectF = bm.P;
        rectF.set(this.s0, X1, this.b.getWidth() - this.s0, bm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.P1.setText("");
        bm.r(this.m2);
        ArrayList arrayList = this.X1;
        arrayList.clear();
        arrayList.addAll(xo0.f(this.h2.id));
        d1(false, false);
        d1(true, true);
    }

    public final /* synthetic */ void U0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.Z1;
            hashMap.putAll(map);
            this.a2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new e13(this, (byte) 1));
        }
        if (this.i2 == 3) {
            d1(true, true);
            Z0(true);
        }
    }

    public final void V0(int i, String str, boolean z) {
        byte b = 2;
        TLRPC.Chat chat = this.h2;
        byte b2 = 1;
        if (i == 1) {
            long j = chat.id;
            mba mbaVar = new mba(this, z, (byte) 0);
            ij7 s1 = ij7.s1(wkc.t0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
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
            connectionsManager.sendRequest(tL_channels_getParticipants, new km(s1, mbaVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            mba mbaVar2 = new mba(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(wkc.t0);
            TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
            tL_help_getCountriesList.lang_code = fi6.D0().B != null ? fi6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tL_help_getCountriesList, new tf(mbaVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        lba lbaVar = new lba(this, b2);
        ij7 s12 = ij7.s1(wkc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(wkc.t0);
        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
        tL_contacts_search.q = str;
        tL_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tL_contacts_search, new af7((Object) s12, j2, (Object) lbaVar, (byte) 1));
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        c1(false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(int i, ArrayList arrayList) {
        this.i2 = i;
        this.e2 = null;
        HashSet hashSet = this.W1;
        hashSet.clear();
        HashSet hashSet2 = this.V1;
        hashSet2.clear();
        ArrayList arrayList2 = this.X1;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.c2;
        linkedHashMap.clear();
        if (i == 1) {
            arrayList2.addAll(this.Y1);
        } else if (i == 2) {
            arrayList2.addAll(xo0.f(this.h2.id));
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
        nba nbaVar = this.P1;
        nbaVar.setText("");
        nbaVar.d.b(false);
        nbaVar.b(false, hashSet2, new jba(this, (byte) 5), this.b2);
        e1();
        d1(false, true);
        this.R1.setText(E0());
        b1(false);
        Z0(false);
    }

    public final void Y0(boolean z) {
        HashSet hashSet = this.V1;
        if (hashSet.size() != 0 || z) {
            byte b = this.i2;
            LinkedHashMap linkedHashMap = this.c2;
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
                lo0 lo0Var = this.l2;
                if (lo0Var != null) {
                    lo0Var.c.h1.E(0);
                    jp0 jp0Var = lo0Var.a;
                    ArrayList arrayList2 = jp0Var.U1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = yo0.w;
                        jp0Var.Z1 = 0;
                    } else {
                        int i2 = yo0.w;
                        jp0Var.Z1 = 1;
                    }
                    jp0Var.e2 = 0;
                    jp0Var.a1(false, true);
                    jp0Var.Z0(true);
                    jp0Var.R0();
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
                lo0 lo0Var2 = this.l2;
                if (lo0Var2 != null) {
                    mo0 mo0Var = lo0Var2.c;
                    mo0Var.h1.E(0);
                    jp0 jp0Var2 = lo0Var2.a;
                    boolean z2 = !mo0Var.d;
                    ArrayList arrayList4 = jp0Var2.T1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    jp0Var2.a1(z2, true);
                    return;
                }
                return;
            }
            if (b == 3) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = this.b2;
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
                lo0 lo0Var3 = this.l2;
                if (lo0Var3 != null) {
                    lo0Var3.c.h1.E(0);
                    jp0 jp0Var3 = lo0Var3.a;
                    ArrayList arrayList7 = jp0Var3.V1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    jp0Var3.a1(false, true);
                }
            }
        }
    }

    public final void Z0(boolean z) {
        ag9 ag9Var = this.j1;
        if (!z) {
            ag9Var.A0(0);
            return;
        }
        nb6 nb6Var = new nb6(getContext(), 2, 0.6f);
        nb6Var.a = 1;
        nb6Var.p = bm.M(38.0f);
        ag9Var.getLayoutManager().v0(nb6Var);
    }

    public final void a1() {
        byte b = this.i2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : fi6.G((int) xo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : fi6.G((int) xo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : fi6.M0(2131753259, null);
        lo0 lo0Var = this.l2;
        if (lo0Var != null) {
            new m41(lo0Var.c.c, lo0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void b1(boolean z) {
        o61 o61Var = this.O1;
        o61Var.setShowZero(false);
        byte b = this.i2;
        o61Var.i(b != 1 ? (b == 2 || b == 3) ? fi6.M0(2131745586, null) : "" : fi6.M0(2131753276, null), z, true);
        HashSet hashSet = this.V1;
        o61Var.c(hashSet.size(), z);
        o61Var.setEnabled(hashSet.size() > 0);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        iba ibaVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = fi6.M0(2131749290, null);
            hba hbaVar = new hba(9, false);
            hbaVar.h = (byte) 1;
            hbaVar.i = R.drawable.menu_random;
            hbaVar.f = M0;
            arrayList2.add(hbaVar);
        }
        hba hbaVar2 = new hba(10, false);
        sb5 sb5Var = this.Q1;
        hbaVar2.p = sb5Var;
        arrayList2.add(hbaVar2);
        byte b = this.i2;
        HashSet hashSet = this.V1;
        if (b == 3) {
            ArrayList arrayList3 = this.a2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.Z1.get(str)) {
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, bm.L3(this.e2).toLowerCase())) {
                        i += bm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        hba hbaVar3 = new hba(6, true);
                        hbaVar3.e = tL_help_country;
                        hbaVar3.j = contains;
                        arrayList4.add(hbaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = bm.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    hba hbaVar4 = new hba(7, false);
                    hbaVar4.f = upperCase;
                    arrayList2.add(hbaVar4);
                    arrayList2.addAll(arrayList4);
                    i = M;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.X1;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += bm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(ri3.m(inputPeer)));
            hba hbaVar5 = new hba(3, true);
            hbaVar5.d = inputPeer;
            hbaVar5.c = null;
            hbaVar5.j = contains2;
            arrayList2.add(hbaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new hba(5, false));
            i += bm.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i);
        hba hbaVar6 = new hba(-1, false);
        hbaVar6.k = max;
        arrayList2.add(hbaVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            sb5Var.a(fi6.M0(2131743188, null), new kba(this, b2));
        } else if (z) {
            sb5Var.setRightText(null);
        } else {
            mj mjVar = sb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
        if (!z2 || (ibaVar = this.f2) == null) {
            return;
        }
        if (z) {
            ibaVar.E(arrayList, arrayList2);
        } else {
            ibaVar.f();
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            ag9 ag9Var = this.j1;
            if (i >= ag9Var.getChildCount()) {
                b1(z);
                return;
            }
            View childAt = ag9Var.getChildAt(i);
            if (childAt instanceof zba) {
                int T = RecyclerView.T(childAt) - 1;
                if (T >= 0) {
                    ArrayList arrayList = this.U1;
                    if (T < arrayList.size()) {
                        hba hbaVar = (hba) arrayList.get(T);
                        zba zbaVar = (zba) childAt;
                        zbaVar.c(hbaVar.j, z);
                        zbaVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof qba) {
                ((qba) childAt).c(this.V1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        io0 io0Var = this.j2;
        if (io0Var != null) {
            io0Var.run();
        }
    }

    public final void e1() {
        String H;
        byte b = this.i2;
        sb5 sb5Var = this.Q1;
        if (b == 1) {
            TLRPC.Chat chat = this.h2;
            H = fi6.H(',', bf2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.f2.F(chat) - 1));
            sb5Var.setLayerHeight(32);
        } else if (b == 2) {
            H = fi6.G((int) xo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            sb5Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = fi6.G((int) xo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            sb5Var.setLayerHeight(1);
        }
        sb5Var.setText(H);
    }
}
