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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l9a extends mz0 {
    public final b61 O1;
    public final k9a P1;
    public final q95 Q1;
    public final o9a R1;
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
    public final um d2;
    public String e2;
    public f9a f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public xn0 j2;
    public int k2;
    public ao0 l2;
    public final k97 m2;

    public l9a(e eVar, long j) {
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
        this.g2 = pl.M(134.0f);
        this.m2 = new k97(this, (byte) 27);
        this.s0 = 0;
        this.h2 = kh7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        j63 j63Var = j63.h;
        this.d2 = new um(viewGroup, 0L, 350L, j63Var);
        o9a o9aVar = new o9a(getContext(), this.H0);
        this.R1 = o9aVar;
        o9aVar.setOnCloseClickListener(new g9a(this, (byte) 7));
        o9aVar.setText(E0());
        o9aVar.setCloseImageVisible(true);
        o9aVar.f.c(false, 0.0f);
        k9a k9aVar = new k9a(this, getContext(), this.H0);
        this.P1 = k9aVar;
        int i = lvb.h5;
        jwb.h(i, this.H0, k9aVar);
        k9aVar.setOnSearchTextChange(new i9a(this, (byte) 0));
        this.Q1 = new q95(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(o9aVar, j0f.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(k9aVar, j0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        bs0 bs0Var = new bs0(getContext(), this.H0, (td9) null);
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(10.0f));
        jwb.h(i, this.H0, bs0Var);
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.O1 = b61Var;
        b61Var.setOnClickListener(new h9a(this, (byte) 1));
        bs0Var.addView(b61Var, j0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(bs0Var, j0f.f(-2.0f, -1, 87, i4, 0, i4, 0));
        f9a f9aVar = this.f2;
        td9 td9Var = this.j1;
        f9aVar.n = arrayList;
        f9aVar.f = td9Var;
        int i5 = this.s0;
        td9Var.setPadding(i5, 0, i5, pl.M(60.0f));
        this.j1.j(new qr7(this, (byte) 21));
        this.j1.setOnItemClickListener(new pl9(this, (byte) 25));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63Var);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new xr(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!xq8.A(tL_help_country)) {
            return false;
        }
        String lowerCase = pl.K3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || io9.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = pl.K3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || io9.s(" ", str, lowerCase2);
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        f9a f9aVar = new f9a(this.H0, getContext(), true);
        this.f2 = f9aVar;
        return f9aVar;
    }

    @Override // ly0
    public final void E() {
        super.E();
        pl.r(this.m2);
    }

    @Override // mz0
    public final CharSequence E0() {
        byte b = this.i2;
        return b != 1 ? b != 2 ? b != 3 ? "" : ag6.M0(2131753273, null) : ag6.M0(2131753588, null) : ag6.M0(2131749461, null);
    }

    @Override // mz0
    public final void H0(Canvas canvas, int i) {
        this.k2 = i;
        float f = pl.m;
        o9a o9aVar = this.R1;
        o9aVar.setTranslationY(Math.max(i, (((o9aVar.getMeasuredHeight() - pl.m) - pl.M(40.0f)) / 2.0f) + f));
        float translationY = o9aVar.getTranslationY() + o9aVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((r2.getMeasuredHeight() + o9aVar.getMeasuredHeight()) - pl.M(16.0f));
        int v0 = lvb.v0(lvb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        boolean z = max < pl.m;
        um umVar = this.d2;
        int W1 = pl.W1(umVar.d(z), max, 0);
        RectF rectF = pl.P;
        rectF.set(this.s0, W1, this.b.getWidth() - this.s0, pl.M(14.0f) + this.b.getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.P1.setText("");
        pl.r(this.m2);
        ArrayList arrayList = this.X1;
        arrayList.clear();
        arrayList.addAll(mo0.f(this.h2.id));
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
            j9a j9aVar = new j9a(this, z, (byte) 0);
            kh7 s1 = kh7.s1(nic.t0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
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
            connectionsManager.sendRequest(tL_channels_getParticipants, new yl(s1, j9aVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            j9a j9aVar2 = new j9a(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(nic.t0);
            TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
            tL_help_getCountriesList.lang_code = ag6.D0().B != null ? ag6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tL_help_getCountriesList, new gf(j9aVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        i9a i9aVar = new i9a(this, b2);
        kh7 s12 = kh7.s1(nic.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(nic.t0);
        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
        tL_contacts_search.q = str;
        tL_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tL_contacts_search, new gd7((Object) s12, j2, (Object) i9aVar, (byte) 1));
    }

    @Override // ly0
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
            arrayList2.addAll(mo0.f(this.h2.id));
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
        k9a k9aVar = this.P1;
        k9aVar.setText("");
        k9aVar.d.b(false);
        k9aVar.b(false, hashSet2, new g9a(this, (byte) 5), this.b2);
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
                ao0 ao0Var = this.l2;
                if (ao0Var != null) {
                    ao0Var.c.h1.D(0);
                    yo0 yo0Var = ao0Var.a;
                    ArrayList arrayList2 = yo0Var.U1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = no0.w;
                        yo0Var.Z1 = 0;
                    } else {
                        int i2 = no0.w;
                        yo0Var.Z1 = 1;
                    }
                    yo0Var.e2 = 0;
                    yo0Var.a1(false, true);
                    yo0Var.Z0(true);
                    yo0Var.R0();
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
                ao0 ao0Var2 = this.l2;
                if (ao0Var2 != null) {
                    bo0 bo0Var = ao0Var2.c;
                    bo0Var.h1.D(0);
                    yo0 yo0Var2 = ao0Var2.a;
                    boolean z2 = !bo0Var.d;
                    ArrayList arrayList4 = yo0Var2.T1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    yo0Var2.a1(z2, true);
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
                ao0 ao0Var3 = this.l2;
                if (ao0Var3 != null) {
                    ao0Var3.c.h1.D(0);
                    yo0 yo0Var3 = ao0Var3.a;
                    ArrayList arrayList7 = yo0Var3.V1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    yo0Var3.a1(false, true);
                }
            }
        }
    }

    public final void Z0(boolean z) {
        td9 td9Var = this.j1;
        if (!z) {
            td9Var.z0(0);
            return;
        }
        i96 i96Var = new i96(getContext(), 2, 0.6f);
        i96Var.a = 1;
        i96Var.p = pl.M(38.0f);
        td9Var.getLayoutManager().v0(i96Var);
    }

    public final void a1() {
        byte b = this.i2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : ag6.G((int) mo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : ag6.G((int) mo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : ag6.M0(2131753257, null);
        ao0 ao0Var = this.l2;
        if (ao0Var != null) {
            new c41(ao0Var.c.c, ao0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void b1(boolean z) {
        b61 b61Var = this.O1;
        b61Var.setShowZero(false);
        byte b = this.i2;
        b61Var.i(b != 1 ? (b == 2 || b == 3) ? ag6.M0(2131745618, null) : "" : ag6.M0(2131753274, null), z, true);
        HashSet hashSet = this.V1;
        b61Var.c(hashSet.size(), z);
        b61Var.setEnabled(hashSet.size() > 0);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        f9a f9aVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = ag6.M0(2131749315, null);
            e9a e9aVar = new e9a(9, false);
            e9aVar.h = (byte) 1;
            e9aVar.i = R.drawable.menu_random;
            e9aVar.f = M0;
            arrayList2.add(e9aVar);
        }
        e9a e9aVar2 = new e9a(10, false);
        q95 q95Var = this.Q1;
        e9aVar2.p = q95Var;
        arrayList2.add(e9aVar2);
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
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, pl.K3(this.e2).toLowerCase())) {
                        i += pl.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        e9a e9aVar3 = new e9a(6, true);
                        e9aVar3.e = tL_help_country;
                        e9aVar3.j = contains;
                        arrayList4.add(e9aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = pl.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    e9a e9aVar4 = new e9a(7, false);
                    e9aVar4.f = upperCase;
                    arrayList2.add(e9aVar4);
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
            i += pl.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(uh3.m(inputPeer)));
            e9a e9aVar5 = new e9a(3, true);
            e9aVar5.d = inputPeer;
            e9aVar5.c = null;
            e9aVar5.j = contains2;
            arrayList2.add(e9aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e9a(5, false));
            i += pl.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (pl.q.y * 0.6f)) - i);
        e9a e9aVar6 = new e9a(-1, false);
        e9aVar6.k = max;
        arrayList2.add(e9aVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            q95Var.a(ag6.M0(2131743226, null), new h9a(this, b2));
        } else if (z) {
            q95Var.setRightText(null);
        } else {
            aj ajVar = q95Var.b;
            ajVar.c(null, false, true);
            ajVar.setOnClickListener(null);
            ajVar.setVisibility(0);
        }
        if (!z2 || (f9aVar = this.f2) == null) {
            return;
        }
        if (z) {
            f9aVar.E(arrayList, arrayList2);
        } else {
            f9aVar.f();
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            td9 td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                b1(z);
                return;
            }
            View childAt = td9Var.getChildAt(i);
            if (childAt instanceof w9a) {
                int S = RecyclerView.S(childAt) - 1;
                if (S >= 0) {
                    ArrayList arrayList = this.U1;
                    if (S < arrayList.size()) {
                        e9a e9aVar = (e9a) arrayList.get(S);
                        w9a w9aVar = (w9a) childAt;
                        w9aVar.c(e9aVar.j, z);
                        w9aVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof n9a) {
                ((n9a) childAt).c(this.V1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        xn0 xn0Var = this.j2;
        if (xn0Var != null) {
            xn0Var.run();
        }
    }

    public final void e1() {
        String H;
        byte b = this.i2;
        q95 q95Var = this.Q1;
        if (b == 1) {
            TLRPC.Chat chat = this.h2;
            H = ag6.H(',', ne2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.f2.F(chat) - 1));
            q95Var.setLayerHeight(32);
        } else if (b == 2) {
            H = ag6.G((int) mo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            q95Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = ag6.G((int) mo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            q95Var.setLayerHeight(1);
        }
        q95Var.setText(H);
    }
}
