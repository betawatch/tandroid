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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o7a extends zy0 {
    public final o51 O1;
    public final n7a P1;
    public final n85 Q1;
    public final r7a R1;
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
    public final lm d2;
    public String e2;
    public i7a f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public kn0 j2;
    public int k2;
    public nn0 l2;
    public final g87 m2;

    public o7a(e eVar, long j) {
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
        this.g2 = gl.M(134.0f);
        this.m2 = new g87(this, (byte) 27);
        this.s0 = 0;
        this.h2 = fg7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        q53 q53Var = q53.h;
        this.d2 = new lm(viewGroup, 0L, 350L, q53Var);
        r7a r7aVar = new r7a(getContext(), this.H0);
        this.R1 = r7aVar;
        r7aVar.setOnCloseClickListener(new j7a(this, (byte) 7));
        r7aVar.setText(E0());
        r7aVar.setCloseImageVisible(true);
        r7aVar.f.c(false, 0.0f);
        n7a n7aVar = new n7a(this, getContext(), this.H0);
        this.P1 = n7aVar;
        int i = ctb.h5;
        aub.h(i, this.H0, n7aVar);
        n7aVar.setOnSearchTextChange(new l7a(this, (byte) 0));
        this.Q1 = new n85(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(r7aVar, uxe.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(n7aVar, uxe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        or0 or0Var = new or0(getContext(), this.H0, (tb9) null);
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        aub.h(i, this.H0, or0Var);
        o51 o51Var = new o51(this.H0, getContext(), true);
        this.O1 = o51Var;
        o51Var.setOnClickListener(new k7a(this, (byte) 1));
        or0Var.addView(o51Var, uxe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(or0Var, uxe.f(-2.0f, -1, 87, i4, 0, i4, 0));
        i7a i7aVar = this.f2;
        tb9 tb9Var = this.j1;
        i7aVar.n = arrayList;
        i7aVar.f = tb9Var;
        int i5 = this.s0;
        tb9Var.setPadding(i5, 0, i5, gl.M(60.0f));
        this.j1.j(new vt7(this, (byte) 20));
        this.j1.setOnItemClickListener(new fg9(this, (byte) 26));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53Var);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new jr(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!yo8.A(tL_help_country)) {
            return false;
        }
        String lowerCase = gl.J3(tL_help_country.default_name).toLowerCase();
        if (lowerCase.startsWith(str) || mm9.s(" ", str, lowerCase)) {
            return true;
        }
        String lowerCase2 = gl.J3(tL_help_country.iso2).toLowerCase();
        return lowerCase2.startsWith(str) || mm9.s(" ", str, lowerCase2);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        i7a i7aVar = new i7a(this.H0, getContext(), true);
        this.f2 = i7aVar;
        return i7aVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        byte b = this.i2;
        return b != 1 ? b != 2 ? b != 3 ? "" : ve6.M0(2131753273, null) : ve6.M0(2131753588, null) : ve6.M0(2131749461, null);
    }

    @Override // yx0
    public final void F() {
        super.F();
        gl.r(this.m2);
    }

    @Override // zy0
    public final void H0(Canvas canvas, int i) {
        this.k2 = i;
        float f = gl.m;
        r7a r7aVar = this.R1;
        r7aVar.setTranslationY(Math.max(i, (((r7aVar.getMeasuredHeight() - gl.m) - gl.M(40.0f)) / 2.0f) + f));
        float translationY = r7aVar.getTranslationY() + r7aVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((r2.getMeasuredHeight() + r7aVar.getMeasuredHeight()) - gl.M(16.0f));
        int v0 = ctb.v0(ctb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        boolean z = max < gl.m;
        lm lmVar = this.d2;
        int V1 = gl.V1(lmVar.d(z), max, 0);
        RectF rectF = gl.P;
        rectF.set(this.s0, V1, this.b.getWidth() - this.s0, gl.M(14.0f) + this.b.getHeight());
        float M = (1.0f - lmVar.c) * gl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.P1.setText("");
        gl.r(this.m2);
        ArrayList arrayList = this.X1;
        arrayList.clear();
        arrayList.addAll(zn0.f(this.h2.id));
        d1(false, false);
        d1(true, true);
    }

    public final /* synthetic */ void U0(boolean z, Pair pair) {
        if (z) {
            Map map = (Map) pair.first;
            HashMap hashMap = this.Z1;
            hashMap.putAll(map);
            this.a2.addAll((Collection) pair.second);
            Map.-EL.forEach(hashMap, new rz2(this, (byte) 1));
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
            m7a m7aVar = new m7a(this, z, (byte) 0);
            fg7 s1 = fg7.s1(bgc.t0);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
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
            connectionsManager.sendRequest(tL_channels_getParticipants, new pl(s1, m7aVar, b));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            m7a m7aVar2 = new m7a(this, z, (byte) 1);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(bgc.t0);
            TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
            tL_help_getCountriesList.lang_code = ve6.D0().B != null ? ve6.D0().B.c() : Locale.getDefault().getCountry();
            connectionsManager2.sendRequest(tL_help_getCountriesList, new xe(m7aVar2, (byte) 4));
            return;
        }
        long j2 = chat.id;
        l7a l7aVar = new l7a(this, b2);
        fg7 s12 = fg7.s1(bgc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(bgc.t0);
        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
        tL_contacts_search.q = str;
        tL_contacts_search.limit = 50;
        connectionsManager3.sendRequest(tL_contacts_search, new zb7((Object) s12, j2, (Object) l7aVar, (byte) 1));
    }

    @Override // yx0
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
            arrayList2.addAll(zn0.f(this.h2.id));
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
        n7a n7aVar = this.P1;
        n7aVar.setText("");
        n7aVar.d.b(false);
        n7aVar.b(false, hashSet2, new j7a(this, (byte) 5), this.b2);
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
                nn0 nn0Var = this.l2;
                if (nn0Var != null) {
                    nn0Var.c.h1.E(0);
                    lo0 lo0Var = nn0Var.a;
                    ArrayList arrayList2 = lo0Var.U1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (arrayList.isEmpty()) {
                        int i = ao0.w;
                        lo0Var.Z1 = 0;
                    } else {
                        int i2 = ao0.w;
                        lo0Var.Z1 = 1;
                    }
                    lo0Var.e2 = 0;
                    lo0Var.a1(false, true);
                    lo0Var.Z0(true);
                    lo0Var.R0();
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
                nn0 nn0Var2 = this.l2;
                if (nn0Var2 != null) {
                    on0 on0Var = nn0Var2.c;
                    on0Var.h1.E(0);
                    lo0 lo0Var2 = nn0Var2.a;
                    boolean z2 = !on0Var.d;
                    ArrayList arrayList4 = lo0Var2.T1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    lo0Var2.a1(z2, true);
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
                nn0 nn0Var3 = this.l2;
                if (nn0Var3 != null) {
                    nn0Var3.c.h1.E(0);
                    lo0 lo0Var3 = nn0Var3.a;
                    ArrayList arrayList7 = lo0Var3.V1;
                    arrayList7.clear();
                    arrayList7.addAll(arrayList5);
                    lo0Var3.a1(false, true);
                }
            }
        }
    }

    public final void Z0(boolean z) {
        tb9 tb9Var = this.j1;
        if (!z) {
            tb9Var.z0(0);
            return;
        }
        d86 d86Var = new d86(getContext(), 2, 0.6f);
        d86Var.a = 1;
        d86Var.p = gl.M(38.0f);
        tb9Var.getLayoutManager().v0(d86Var);
    }

    public final void a1() {
        byte b = this.i2;
        String G = b != 1 ? b != 2 ? b != 3 ? "" : ve6.G((int) zn0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]) : ve6.G((int) zn0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]) : ve6.M0(2131753257, null);
        nn0 nn0Var = this.l2;
        if (nn0Var != null) {
            new p31(nn0Var.c.c, nn0Var.b).Q(R.raw.chats_infotip, 36, G).k(true);
        }
    }

    public final void b1(boolean z) {
        o51 o51Var = this.O1;
        o51Var.setShowZero(false);
        byte b = this.i2;
        o51Var.i(b != 1 ? (b == 2 || b == 3) ? ve6.M0(2131745666, null) : "" : ve6.M0(2131753274, null), z, true);
        HashSet hashSet = this.V1;
        o51Var.c(hashSet.size(), z);
        o51Var.setEnabled(hashSet.size() > 0);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        i7a i7aVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = ve6.M0(2131749315, null);
            h7a h7aVar = new h7a(9, false);
            h7aVar.h = (byte) 1;
            h7aVar.i = R.drawable.menu_random;
            h7aVar.f = M0;
            arrayList2.add(h7aVar);
        }
        h7a h7aVar2 = new h7a(10, false);
        n85 n85Var = this.Q1;
        h7aVar2.p = n85Var;
        arrayList2.add(h7aVar2);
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
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, gl.J3(this.e2).toLowerCase())) {
                        i += gl.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        h7a h7aVar3 = new h7a(6, true);
                        h7aVar3.e = tL_help_country;
                        h7aVar3.j = contains;
                        arrayList4.add(h7aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    int M = gl.M(32.0f) + i;
                    String upperCase = str.toUpperCase();
                    h7a h7aVar4 = new h7a(7, false);
                    h7aVar4.f = upperCase;
                    arrayList2.add(h7aVar4);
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
            i += gl.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(bh3.m(inputPeer)));
            h7a h7aVar5 = new h7a(3, true);
            h7aVar5.d = inputPeer;
            h7aVar5.c = null;
            h7aVar5.j = contains2;
            arrayList2.add(h7aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new h7a(5, false));
            i += gl.M(150.0f);
        }
        byte b2 = 0;
        int max = Math.max(0, ((int) (gl.q.y * 0.6f)) - i);
        h7a h7aVar6 = new h7a(-1, false);
        h7aVar6.k = max;
        arrayList2.add(h7aVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            n85Var.a(ve6.M0(2131743277, null), new k7a(this, b2));
        } else if (z) {
            n85Var.setRightText(null);
        } else {
            ri riVar = n85Var.b;
            riVar.c(null, false, true);
            riVar.setOnClickListener(null);
            riVar.setVisibility(0);
        }
        if (!z2 || (i7aVar = this.f2) == null) {
            return;
        }
        if (z) {
            i7aVar.E(arrayList, arrayList2);
        } else {
            i7aVar.f();
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            tb9 tb9Var = this.j1;
            if (i >= tb9Var.getChildCount()) {
                b1(z);
                return;
            }
            View childAt = tb9Var.getChildAt(i);
            if (childAt instanceof z7a) {
                int S = RecyclerView.S(childAt) - 1;
                if (S >= 0) {
                    ArrayList arrayList = this.U1;
                    if (S < arrayList.size()) {
                        h7a h7aVar = (h7a) arrayList.get(S);
                        z7a z7aVar = (z7a) childAt;
                        z7aVar.c(h7aVar.j, z);
                        z7aVar.i(z, 1.0f);
                    }
                }
                i++;
            }
            if (childAt instanceof q7a) {
                ((q7a) childAt).c(this.V1.contains(Long.valueOf(r0.getCountry().default_name.hashCode())), true);
            }
            i++;
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        kn0 kn0Var = this.j2;
        if (kn0Var != null) {
            kn0Var.run();
        }
    }

    public final void e1() {
        String H;
        byte b = this.i2;
        n85 n85Var = this.Q1;
        if (b == 1) {
            TLRPC.Chat chat = this.h2;
            H = ve6.H(',', ae2.V(chat) ? "Subscribers" : "Members", Math.max(0, this.f2.F(chat) - 1));
            n85Var.setLayerHeight(32);
        } else if (b == 2) {
            H = ve6.G((int) zn0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
            n85Var.setLayerHeight(32);
        } else if (b != 3) {
            H = "";
        } else {
            H = ve6.G((int) zn0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
            n85Var.setLayerHeight(1);
        }
        n85Var.setText(H);
    }
}
