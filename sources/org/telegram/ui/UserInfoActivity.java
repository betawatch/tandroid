package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends q4f implements uv7 {
    public String I;
    public String J;
    public String K;
    public gqb L;
    public long M;
    public gqb N;
    public tub O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public e6f e;
    public e6f f;
    public int firstNameRow;
    public e6f h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public pta x;
    public xa y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final f6f R = new f6f(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String l0(gqb gqbVar) {
        if (gqbVar == null) {
            return "—";
        }
        if ((gqbVar.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, gqbVar.month - 1);
            calendar.set(5, gqbVar.day);
            return ki6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, gqbVar.year);
        calendar2.set(2, gqbVar.month - 1);
        calendar2.set(5, gqbVar.day);
        return ki6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean m0(gqb gqbVar, gqb gqbVar2) {
        return (gqbVar == null) != (gqbVar2 != null) && (gqbVar == null || (gqbVar.day == gqbVar2.day && gqbVar.month == gqbVar2.month && gqbVar.year == gqbVar2.year));
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        e6f e6fVar = new e6f(this, context, ki6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = e6fVar;
        e6fVar.setDivider(true);
        e6f e6fVar2 = this.e;
        e6fVar2.getClass();
        e6fVar2.d(new x82(e6fVar2, (byte) 1));
        e6f e6fVar3 = new e6f(this, context, ki6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = e6fVar3;
        e6fVar3.d(new x82(e6fVar3, (byte) 1));
        String M0 = ki6.M0(2131751177, null);
        gj7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ss ssVar = messagesController.r4;
        e6f e6fVar4 = new e6f(this, context, M0, (p ? ssVar.B1 : ssVar.A1).f(), this.resourceProvider);
        this.h = e6fVar4;
        e6fVar4.setShowLimitWhenEmpty(true);
        r0();
        this.r = nm.S2(ki6.M0(2131751176, null), -1, 0, new c6f(this, (byte) 0), null);
        super.createView(context);
        xa xaVar = this.a;
        this.y = xaVar;
        xaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y4f(this, b));
        this.x = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        n0(false);
        q0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<pxb> arrayList;
        if (i == yv7.G0) {
            q0();
            return;
        }
        if (i == 2) {
            xa xaVar = this.y;
            if (xaVar != null) {
                xaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == yv7.m0) {
            r0();
            xa xaVar2 = this.y;
            if (xaVar2 != null) {
                xaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == yv7.h4) {
            e3d e3dVar = p51.a(this.currentAccount).c;
            if (e3dVar == null || (arrayList = e3dVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            xa xaVar3 = this.y;
            if (xaVar3 != null) {
                xaVar3.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (b6f.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new v5a((byte) 23));
        arrayList.add(d3f.v(ki6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(d3f.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(d3f.k(this.f));
        arrayList.add(d3f.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(d3f.k(this.h));
        arrayList.add(d3f.E(this.r));
        qzc f = getUserConfig().f();
        arrayList.add(d3f.v(ki6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(vja.i(7, -11154873, -14175180, R.drawable.settings_calls, emb.l(new StringBuilder("+"), f.phone, sf8.g()), ki6.M0(2131743709, null), null));
        }
        this.usernameRow = arrayList.size();
        if (n6f.p(f) != null) {
            arrayList.add(vja.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + n6f.p(f), ki6.M0(2131743123, null), null));
        } else {
            arrayList.add(vja.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, ki6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        gqb gqbVar = this.N;
        if (gqbVar != null) {
            arrayList.add(vja.i(9, -14899731, -15431455, R.drawable.filled_birthday, l0(gqbVar), ki6.M0(2131751726, null), null));
        } else {
            arrayList.add(vja.i(9, -14899731, -15431455, R.drawable.filled_birthday, ki6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = ki6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof pkc) {
                        M0 = ki6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof lkc) || (v.get(i2) instanceof skc)) {
                        M0 = ki6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = nm.I2(nm.S2(M0, -1, 0, new c6f(this, b), null), true);
        }
        arrayList.add(d3f.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(vja.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, ki6.M0(2131751154, null), null, ki6.M0(2131751159, null)));
        } else {
            arrayList.add(vja.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, ki6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(vja.i(4, -881871, -1940716, R.drawable.filled_premium_hours, ki6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(vja.i(5, -765355, -2148011, R.drawable.filled_location, ki6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(vja.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, tfe.b(ki6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(((pxb) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(n6f.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(vja.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, ki6.M0(2131751153, null), sb, null));
        }
        arrayList.add(d3f.D(-3, ki6.M0(2131751152, null)));
        boolean z = b6f.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = ki6.M0(2131754477, null);
            int i4 = g6f.b;
            d3f M = d3f.M(g6f.class);
            M.d = 10;
            M.k = R.drawable.outline_add_account;
            M.m = M02;
            M.n = null;
            M.A = 0;
            M.r = true;
            arrayList.add(M);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(d3f.v(ki6.M0(2131745048, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = tja.b;
                d3f M2 = d3f.M(tja.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (b6f.n()) {
                arrayList.add(d3f.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (b6f.n() ? 5 : 3) - b6f.c());
                arrayList.add(d3f.E(TextUtils.concat(max > 0 ? ki6.H(',', "AddAccountInfo1", max).concat(" ") : "", nm.S2(ki6.H(',', "AddAccountInfo2", b6f.n() ? 5 : 3), -1, 0, new c6f(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = ki6.M0(2131748382, null);
        int i7 = g6f.b;
        d3f M3 = d3f.M(g6f.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(d3f.D(-4, null));
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131751257, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (d3fVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!b6f.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!b6f.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new po6(num.intValue()));
                return;
            } else {
                if (b6f.n()) {
                    return;
                }
                showDialog(new gb6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (d3fVar.J(tja.class)) {
            int i3 = d3fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = d3fVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = ki6.M0(2131751161, null);
            String M02 = ki6.M0(2131751166, null);
            gqb gqbVar = this.N;
            showDialog((dz0) qk.l(parentActivity, M0, M02, gqbVar, new d6f(this, objArr == true ? 1 : 0), null, false, gqbVar != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            xa xaVar = this.y;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
            n0(true);
            return;
        }
        if (i4 == 3) {
            tub tubVar = this.O;
            presentFragment(new wi2(this.R, tubVar == null ? 0L : tubVar.id, new d6f(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new pj6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new q28());
            return;
        }
        if (i4 == 6) {
            presentFragment(new hi2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new v8(3));
        } else if (i4 == 8) {
            presentFragment(new mg1(null));
        } else if (i4 == 11) {
            presentFragment(new so6(null));
        }
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void n0(boolean z) {
        boolean z2;
        if (this.x == null) {
            return;
        }
        String str = this.I;
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(str, this.e.getText().toString())) {
            String str2 = this.J;
            if (str2 == null) {
                str2 = "";
            }
            if (TextUtils.equals(str2, this.f.getText().toString())) {
                String str3 = this.K;
                if (TextUtils.equals(str3 != null ? str3 : "", this.h.getText().toString()) && m0(this.L, this.N)) {
                    long j = this.M;
                    tub tubVar = this.O;
                    if (j == (tubVar != null ? tubVar.id : 0L)) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void o0(TLRPC.TL_error tL_error, TLMethod tLMethod, gqb gqbVar, rzc rzcVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (emb.d(hqb.a, tLObject)) {
                this.x.b(false);
                emb.w(null, 2131743328, u41.b0(this), null);
                return;
            }
            this.T = true;
            int i = iArr[0] + 1;
            iArr[0] = i;
            if (i == arrayList.size()) {
                finishFragment();
                return;
            }
            return;
        }
        this.x.b(false);
        boolean z = tLMethod instanceof ymd;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            u41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ki6.M0(2131746418, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131746419, null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            showDialog(zeVar);
        }
        if (z) {
            int i2 = rzcVar.flags;
            if (gqbVar != null) {
                rzcVar.flags = i2 | 32;
            } else {
                rzcVar.flags = i2 & (-33);
            }
            rzcVar.birthday = gqbVar;
            getMessagesStorage().q2(rzcVar, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.G0);
        getNotificationCenter().b(this, yv7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.h4);
        getContactsController().D(false);
        p51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, yv7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        p0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        f6f f6fVar = this.R;
        f6fVar.b = false;
        f6fVar.e.add(new c6f(this, (byte) 1));
        if (!f6fVar.b && !f6fVar.c) {
            f6fVar.c = true;
            sqd sqdVar = new sqd();
            sqdVar.for_personal = true;
            ConnectionsManager.getInstance(f6fVar.a).sendRequest(sqdVar, new kpa(f6fVar, (byte) 20));
        }
        this.s = null;
        xa xaVar = this.y;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
    }

    public final void p0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            oy0.H.a();
            e6f e6fVar = this.e;
            int i = -this.U;
            this.U = i;
            nm.F3(i, e6fVar, null);
            return;
        }
        this.x.b(true);
        qzc f = getUserConfig().f();
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (f == null || c2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            knd kndVar = new knd();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            kndVar.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            kndVar.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            kndVar.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(kndVar);
        }
        gqb gqbVar = c2.birthday;
        if (!m0(this.L, this.N)) {
            ymd ymdVar = new ymd();
            gqb gqbVar2 = this.N;
            int i3 = c2.flags2;
            if (gqbVar2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = gqbVar2;
                ymdVar.birthday = gqbVar2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(ymdVar);
            getMessagesController().n2();
            yv7.f(this.currentAccount).k(yv7.p5, new Object[0]);
        }
        long j = this.M;
        tub tubVar = this.O;
        if (j != (tubVar != null ? tubVar.id : 0L)) {
            jnd jndVar = new jnd();
            jndVar.channel = gj7.k1(this.O);
            tub tubVar2 = this.O;
            int i4 = c2.flags;
            if (tubVar2 != null) {
                c2.flags = i4 | 64;
                long j2 = c2.personal_channel_id;
                long j3 = tubVar2.id;
                if (j2 != j3) {
                    c2.personal_channel_message = 0;
                }
                c2.personal_channel_id = j3;
            } else {
                c2.flags = i4 & (-65);
                c2.personal_channel_message = 0;
                c2.personal_channel_id = 0L;
            }
            arrayList.add(jndVar);
        }
        if (arrayList.isEmpty()) {
            finishFragment();
            return;
        }
        int[] iArr = {0};
        int i5 = 0;
        while (i5 < arrayList.size()) {
            TLMethod<?> tLMethod = (TLMethod) arrayList.get(i5);
            UserInfoActivity userInfoActivity = this;
            this.getConnectionsManager().sendRequest(tLMethod, new ip0((Object) userInfoActivity, (Object) tLMethod, (Object) gqbVar, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().q2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        yv7.f(userInfoActivity2.currentAccount).k(yv7.l0, new Object[0]);
        yv7 f2 = yv7.f(userInfoActivity2.currentAccount);
        int i6 = gj7.A5;
        f2.k(2, 1);
    }

    public final void q0() {
        o4f o4fVar;
        if (this.S) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        qzc qzcVar = c2.user;
        if (qzcVar == null) {
            qzcVar = getUserConfig().f();
        }
        if (qzcVar == null) {
            return;
        }
        e6f e6fVar = this.e;
        String str = qzcVar.first_name;
        this.I = str;
        e6fVar.setText(str);
        e6f e6fVar2 = this.f;
        String str2 = qzcVar.last_name;
        this.J = str2;
        e6fVar2.setText(str2);
        e6f e6fVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        e6fVar3.setText(str3);
        gqb gqbVar = c2.birthday;
        this.L = gqbVar;
        this.N = gqbVar;
        if ((c2.flags2 & 64) != 0) {
            this.M = c2.personal_channel_id;
            this.O = getMessagesController().O0(Long.valueOf(this.M));
        } else {
            this.M = 0L;
            this.O = null;
        }
        this.P = c2.business_work_hours != null;
        this.Q = c2.business_location != null;
        n0(true);
        xa xaVar = this.y;
        if (xaVar != null && (o4fVar = xaVar.j3) != null) {
            o4fVar.O(true);
        }
        this.S = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r11 == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0() {
        int hash;
        xa xaVar;
        int i = this.n;
        e6f e6fVar = this.h;
        byte b = 0;
        if (e6fVar == null || TextUtils.isEmpty(e6fVar.getText())) {
            this.r = ki6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = ki6.M0(2131748418, null);
                hash = Objects.hash(1);
                this.n = hash;
            } else {
                int i2 = 0;
                int i3 = 0;
                boolean z = false;
                char c = 65535;
                for (int i4 = 0; i4 < v.size(); i4++) {
                    kkc kkcVar = (kkc) v.get(i4);
                    if (kkcVar instanceof nkc) {
                        nkc nkcVar = (nkc) kkcVar;
                        int size = nkcVar.chats.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            tub O0 = getMessagesController().O0(nkcVar.chats.get(i5));
                            if (O0 != null) {
                                i3 = Math.max(0, O0.participants_count - 1) + i3;
                            }
                        }
                    } else if (kkcVar instanceof ukc) {
                        ukc ukcVar = (ukc) kkcVar;
                        int size2 = ukcVar.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            tub O02 = getMessagesController().O0(ukcVar.chats.get(i6));
                            if (O02 != null) {
                                i2 = Math.max(0, O02.participants_count - 1) + i2;
                            }
                        }
                    } else if (kkcVar instanceof rkc) {
                        i3 += ((rkc) kkcVar).users.size();
                    } else if (kkcVar instanceof wkc) {
                        i2 += ((wkc) kkcVar).users.size();
                    } else {
                        boolean z2 = kkcVar instanceof lkc;
                        if (!z2) {
                            boolean z3 = kkcVar instanceof skc;
                            if (!z3 || z) {
                                if (kkcVar instanceof pkc) {
                                    z = true;
                                } else if (c == 65535) {
                                    if (!z2) {
                                        if (z3) {
                                        }
                                    }
                                }
                                c = 2;
                            }
                            c = 1;
                        }
                        c = 0;
                    }
                }
                int i7 = (c == 0 || (c == 65535 && i2 > 0)) ? 0 : (c == 2 || (c == 65535 && i2 > 0 && i3 > 0)) ? 2 : (c == 1 || (c == 65535 && i3 > 0)) ? 1 : -1;
                if (i7 == 0) {
                    if (i2 <= 0) {
                        this.r = nm.I2(nm.S2(ki6.M0(2131751173, null), -1, 0, new c6f(this, b), null), true);
                    } else {
                        this.r = nm.I2(nm.S2(ki6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new c6f(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String j = i3 > 0 ? emb.j(i3, "+") : "";
                        if (i2 > 0) {
                            if (j.length() > 0) {
                                j = j.concat(", ");
                            }
                            j = j + "-" + i2;
                        }
                        this.r = nm.I2(nm.S2(ki6.a0(null, null, 2131751174, j), -1, 0, new c6f(this, b), null), true);
                    } else {
                        this.r = nm.I2(nm.S2(ki6.M0(2131751175, null), -1, 0, new c6f(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = nm.S2(ki6.M0(2131751169, null), -1, 0, new c6f(this, b), null);
                } else if (i3 <= 0) {
                    this.r = nm.I2(nm.S2(ki6.M0(2131751171, null), -1, 0, new c6f(this, b), null), true);
                } else {
                    this.r = nm.I2(nm.S2(ki6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new c6f(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (xaVar = this.y) == null) {
            return;
        }
        xaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
