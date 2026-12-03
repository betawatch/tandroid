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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d8a extends lz0 {
    public final a61 O1;
    public final c8a P1;
    public final g95 Q1;
    public final g8a R1;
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
    public final tm d2;
    public String e2;
    public x7a f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public wn0 j2;
    public int k2;
    public zn0 l2;
    public final y87 m2;

    public d8a(e eVar, long j) {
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
        this.g2 = ol.M(134.0f);
        this.m2 = new y87(this, (byte) 27);
        this.s0 = 0;
        this.h2 = yg7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        j63 j63Var = j63.h;
        this.d2 = new tm(viewGroup, 0L, 350L, j63Var);
        g8a g8aVar = new g8a(getContext(), this.H0);
        this.R1 = g8aVar;
        g8aVar.setOnCloseClickListener(new y7a(this, (byte) 7));
        g8aVar.setText(E0());
        g8aVar.setCloseImageVisible(true);
        g8aVar.f.c(false, 0.0f);
        c8a c8aVar = new c8a(this, getContext(), this.H0);
        this.P1 = c8aVar;
        int i = wtb.h5;
        uub.h(i, this.H0, c8aVar);
        c8aVar.setOnSearchTextChange(new a8a(this, (byte) 0));
        this.Q1 = new g95(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(g8aVar, sye.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(c8aVar, sye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        as0 as0Var = new as0(getContext(), this.H0, (lc9) null);
        as0Var.setClickable(true);
        as0Var.setOrientation(1);
        as0Var.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(10.0f));
        uub.h(i, this.H0, as0Var);
        a61 a61Var = new a61(this.H0, getContext(), true);
        this.O1 = a61Var;
        a61Var.setOnClickListener(new z7a(this, (byte) 1));
        as0Var.addView(a61Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(as0Var, sye.f(-2.0f, -1, 87, i4, 0, i4, 0));
        x7a x7aVar = this.f2;
        lc9 lc9Var = this.j1;
        x7aVar.n = arrayList;
        x7aVar.f = lc9Var;
        int i5 = this.s0;
        lc9Var.setPadding(i5, 0, i5, ol.M(60.0f));
        this.j1.j(new lu7(this, (byte) 20));
        this.j1.setOnItemClickListener(new ik9(this, (byte) 25));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63Var);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new wr(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!np8.A(tL_help_country)) {
            return false;
        }
        String lowerCase = ol.J3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || cn9.t(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = ol.J3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || cn9.t(" ", str, lowerCase2);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        x7a x7aVar = new x7a(this.H0, getContext(), true);
        this.f2 = x7aVar;
        return x7aVar;
    }

    @Override // ky0
    public final void E() {
        super.E();
        ol.r(this.m2);
    }

    @Override // lz0
    public final CharSequence E0() {
        byte b = this.i2;
        return b != 1 ? b != 2 ? b != 3 ? "" : of6.M0(2131753273, null) : of6.M0(2131753588, null) : of6.M0(2131749461, null);
    }

    @Override // lz0
    public final void H0(Canvas canvas, int i) {
        this.k2 = i;
        float f = ol.m;
        g8a g8aVar = this.R1;
        g8aVar.setTranslationY(Math.max(i, (((g8aVar.getMeasuredHeight() - ol.m) - ol.M(40.0f)) / 2.0f) + f));
        float translationY = g8aVar.getTranslationY() + g8aVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((r2.getMeasuredHeight() + g8aVar.getMeasuredHeight()) - ol.M(16.0f));
        int v0 = wtb.v0(wtb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        boolean z = max < ol.m;
        tm tmVar = this.d2;
        int V1 = ol.V1(tmVar.d(z), max, 0);
        RectF rectF = ol.P;
        rectF.set(this.s0, V1, this.b.getWidth() - this.s0, ol.M(14.0f) + this.b.getHeight());
        float M = (1.0f - tmVar.c) * ol.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.P1.setText("");
        ol.r(this.m2);
        ArrayList arrayList = this.X1;
        arrayList.clear();
        arrayList.addAll(lo0.f(this.h2.id));
        d1(false, false);
        d1(true, true);
    }

    public final /* synthetic */ void U0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.Z1;
            hashMap.putAll(map);
            this.a2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new k03(this, (byte) 1));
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
            b8a b8aVar = new b8a(this, z, (byte) 0);
            yg7 s1 = yg7.s1(xgc.t0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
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
            connectionsManager.sendRequest(tL_channels_getParticipants, new xl(s1, b8aVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            b8a b8aVar2 = new b8a(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(xgc.t0);
            TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
            tL_help_getCountriesList.lang_code = of6.D0().B != null ? of6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tL_help_getCountriesList, new ff(b8aVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        a8a a8aVar = new a8a(this, b2);
        yg7 s12 = yg7.s1(xgc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(xgc.t0);
        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
        tL_contacts_search.q = str;
        tL_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tL_contacts_search, new rc7((Object) s12, j2, (Object) a8aVar, (byte) 1));
    }

    @Override // ky0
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
            arrayList2.addAll(lo0.f(this.h2.id));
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
        c8a c8aVar = this.P1;
        c8aVar.setText("");
        c8aVar.d.b(false);
        c8aVar.b(false, hashSet2, new y7a(this, (byte) 5), this.b2);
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
                zn0 zn0Var = this.l2;
                if (zn0Var != null) {
                    zn0Var.c.h1.D(0);
                    xo0 xo0Var = zn0Var.a;
                    ArrayList arrayList2 = xo0Var.U1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = mo0.w;
                        xo0Var.Z1 = 0;
                    } else {
                        int i2 = mo0.w;
                        xo0Var.Z1 = 1;
                    }
                    xo0Var.e2 = 0;
                    xo0Var.a1(false, true);
                    xo0Var.Z0(true);
                    xo0Var.R0();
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
                zn0 zn0Var2 = this.l2;
                if (zn0Var2 != null) {
                    ao0 ao0Var = zn0Var2.c;
                    ao0Var.h1.D(0);
                    xo0 xo0Var2 = zn0Var2.a;
                    boolean z2 = !ao0Var.d;
                    ArrayList arrayList4 = xo0Var2.T1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    xo0Var2.a1(z2, true);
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
                zn0 zn0Var3 = this.l2;
                if (zn0Var3 != null) {
                    zn0Var3.c.h1.D(0);
                    xo0 xo0Var3 = zn0Var3.a;
                    ArrayList arrayList7 = xo0Var3.V1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    xo0Var3.a1(false, true);
                }
            }
        }
    }

    public final void Z0(boolean z) {
        lc9 lc9Var = this.j1;
        if (!z) {
            lc9Var.z0(0);
            return;
        }
        w86 w86Var = new w86(getContext(), 2, 0.6f);
        w86Var.a = 1;
        w86Var.p = ol.M(38.0f);
        lc9Var.getLayoutManager().v0(w86Var);
    }

    public final void a1() {
        byte b = this.i2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : of6.G((int) lo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : of6.G((int) lo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : of6.M0(2131753257, null);
        zn0 zn0Var = this.l2;
        if (zn0Var != null) {
            new b41(zn0Var.c.c, zn0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void b1(boolean z) {
        a61 a61Var = this.O1;
        a61Var.setShowZero(false);
        byte b = this.i2;
        a61Var.i(b != 1 ? (b == 2 || b == 3) ? of6.M0(2131745661, null) : "" : of6.M0(2131753274, null), z, true);
        HashSet hashSet = this.V1;
        a61Var.c(hashSet.size(), z);
        a61Var.setEnabled(hashSet.size() > 0);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        x7a x7aVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = of6.M0(2131749315, null);
            w7a w7aVar = new w7a(9, false);
            w7aVar.h = (byte) 1;
            w7aVar.i = R.drawable.menu_random;
            w7aVar.f = M0;
            arrayList2.add(w7aVar);
        }
        w7a w7aVar2 = new w7a(10, false);
        g95 g95Var = this.Q1;
        w7aVar2.p = g95Var;
        arrayList2.add(w7aVar2);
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
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, ol.J3(this.e2).toLowerCase())) {
                        i += ol.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        w7a w7aVar3 = new w7a(6, true);
                        w7aVar3.e = tL_help_country;
                        w7aVar3.j = contains;
                        arrayList4.add(w7aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = ol.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    w7a w7aVar4 = new w7a(7, false);
                    w7aVar4.f = upperCase;
                    arrayList2.add(w7aVar4);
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
            i += ol.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(uh3.m(inputPeer)));
            w7a w7aVar5 = new w7a(3, true);
            w7aVar5.d = inputPeer;
            w7aVar5.c = null;
            w7aVar5.j = contains2;
            arrayList2.add(w7aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new w7a(5, false));
            i += ol.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (ol.q.y * 0.6f)) - i);
        w7a w7aVar6 = new w7a(-1, false);
        w7aVar6.k = max;
        arrayList2.add(w7aVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            g95Var.a(of6.M0(2131743271, null), new z7a(this, b2));
        } else if (z) {
            g95Var.setRightText(null);
        } else {
            zi ziVar = g95Var.b;
            ziVar.c(null, false, true);
            ziVar.setOnClickListener(null);
            ziVar.setVisibility(0);
        }
        if (!z2 || (x7aVar = this.f2) == null) {
            return;
        }
        if (z) {
            x7aVar.E(arrayList, arrayList2);
        } else {
            x7aVar.f();
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            lc9 lc9Var = this.j1;
            if (i >= lc9Var.getChildCount()) {
                b1(z);
                return;
            }
            View childAt = lc9Var.getChildAt(i);
            if (childAt instanceof o8a) {
                int S = RecyclerView.S(childAt) - 1;
                if (S >= 0) {
                    ArrayList arrayList = this.U1;
                    if (S < arrayList.size()) {
                        w7a w7aVar = (w7a) arrayList.get(S);
                        o8a o8aVar = (o8a) childAt;
                        o8aVar.c(w7aVar.j, z);
                        o8aVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof f8a) {
                ((f8a) childAt).c(this.V1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        wn0 wn0Var = this.j2;
        if (wn0Var != null) {
            wn0Var.run();
        }
    }

    public final void e1() {
        String H;
        byte b = this.i2;
        g95 g95Var = this.Q1;
        if (b == 1) {
            TLRPC.Chat chat = this.h2;
            H = of6.H(',', ne2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.f2.F(chat) - 1));
            g95Var.setLayerHeight(32);
        } else if (b == 2) {
            H = of6.G((int) lo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            g95Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = of6.G((int) lo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            g95Var.setLayerHeight(1);
        }
        g95Var.setText(H);
    }
}
