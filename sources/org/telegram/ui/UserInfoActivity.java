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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class UserInfoActivity extends mgf implements ss7 {
    public String I;
    public String J;
    public String K;
    public elb L;
    public long M;
    public elb N;
    public iqb O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public cif e;
    public cif f;
    public int firstNameRow;
    public cif h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public soa x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final p39 R = new p39(this.currentAccount, (byte) 2);
    public boolean T = false;
    public int U = -4;

    public static String k0(elb elbVar) {
        if (elbVar == null) {
            return "—";
        }
        if ((elbVar.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, elbVar.month - 1);
            calendar.set(5, elbVar.day);
            return rf6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, elbVar.year);
        calendar2.set(2, elbVar.month - 1);
        calendar2.set(5, elbVar.day);
        return rf6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(elb elbVar, elb elbVar2) {
        return (elbVar == null) != (elbVar2 != null) && (elbVar == null || (elbVar.day == elbVar2.day && elbVar.month == elbVar2.month && elbVar.year == elbVar2.year));
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        cif cifVar = new cif(this, context, rf6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = cifVar;
        cifVar.setDivider(true);
        cif cifVar2 = this.e;
        cifVar2.getClass();
        cifVar2.d(new r72(cifVar2, (byte) 1));
        cif cifVar3 = new cif(this, context, rf6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = cifVar3;
        cifVar3.d(new r72(cifVar3, (byte) 1));
        String M0 = rf6.M0(2131751177, null);
        gg7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        us usVar = messagesController.r4;
        cif cifVar4 = new cif(this, context, M0, (p ? usVar.D1 : usVar.C1).f(), this.resourceProvider);
        this.h = cifVar4;
        cifVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = pm.S2(rf6.M0(2131751176, null), -1, 0, new aif(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 6));
        this.x = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<hub> arrayList;
        if (i == ws7.G0) {
            p0();
            return;
        }
        if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == ws7.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == ws7.h4) {
            aed aedVar = e51.a(this.currentAccount).c;
            if (aedVar == null || (arrayList = aedVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.j3.O(true);
            }
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (zhf.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new mx9((byte) 28));
        arrayList.add(aff.v(rf6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(aff.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(aff.k(this.f));
        arrayList.add(aff.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(aff.k(this.h));
        arrayList.add(aff.E(this.r));
        s8d f = getUserConfig().f();
        arrayList.add(aff.v(rf6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(ffa.i(7, -11154873, -14175180, R.drawable.settings_calls, loa.m(new StringBuilder("+"), f.phone, oc8.g()), rf6.M0(2131743673, null), null));
        }
        this.usernameRow = arrayList.size();
        if (iif.p(f) != null) {
            arrayList.add(ffa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + iif.p(f), rf6.M0(2131743087, null), null));
        } else {
            arrayList.add(ffa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, rf6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        elb elbVar = this.N;
        if (elbVar != null) {
            arrayList.add(ffa.i(9, -14899731, -15431455, R.drawable.filled_birthday, k0(elbVar), rf6.M0(2131751726, null), null));
        } else {
            arrayList.add(ffa.i(9, -14899731, -15431455, R.drawable.filled_birthday, rf6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = rf6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof dqc) {
                        M0 = rf6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof zpc) || (v.get(i2) instanceof gqc)) {
                        M0 = rf6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = pm.I2(pm.S2(M0, -1, 0, new aif(this, b), null), true);
        }
        arrayList.add(aff.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(ffa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, rf6.M0(2131751154, null), null, rf6.M0(2131751159, null)));
        } else {
            arrayList.add(ffa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, rf6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(ffa.i(4, -881871, -1940716, R.drawable.filled_premium_hours, rf6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(ffa.i(5, -765355, -2148011, R.drawable.filled_location, rf6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(ffa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, rre.b(rf6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(((hub) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(iif.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(ffa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, rf6.M0(2131751153, null), sb, null));
        }
        arrayList.add(aff.D(-3, rf6.M0(2131751152, null)));
        boolean z = zhf.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = rf6.M0(2131754477, null);
            int i4 = dif.b;
            aff M = aff.M(dif.class);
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
                arrayList.add(aff.v(rf6.M0(2131745015, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = dfa.b;
                aff M2 = aff.M(dfa.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (zhf.n()) {
                arrayList.add(aff.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (zhf.n() ? 5 : 3) - zhf.c());
                arrayList.add(aff.E(TextUtils.concat(max > 0 ? rf6.H(',', "AddAccountInfo1", max).concat(" ") : "", pm.S2(rf6.H(',', "AddAccountInfo2", zhf.n() ? 5 : 3), -1, 0, new aif(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = rf6.M0(2131748349, null);
        int i7 = dif.b;
        aff M3 = aff.M(dif.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(aff.D(-4, null));
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131751257, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (affVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!zhf.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!zhf.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new tl6(num.intValue()));
                return;
            } else {
                if (zhf.n()) {
                    return;
                }
                showDialog(new z76(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (affVar.J(dfa.class)) {
            int i3 = affVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = affVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = rf6.M0(2131751161, null);
            String M02 = rf6.M0(2131751166, null);
            elb elbVar = this.N;
            showDialog((sy0) sk.l(parentActivity, M0, M02, elbVar, new bif(this, objArr == true ? 1 : 0), null, false, elbVar != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
            m0(true);
            return;
        }
        if (i4 == 3) {
            iqb iqbVar = this.O;
            presentFragment(new kh2(this.R, iqbVar == null ? 0L : iqbVar.id, new bif(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new ug6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new xz7());
            return;
        }
        if (i4 == 6) {
            presentFragment(new vg2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new yf1(null));
        } else if (i4 == 11) {
            presentFragment(new wl6(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void m0(boolean z) {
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
                if (TextUtils.equals(str3 != null ? str3 : "", this.h.getText().toString()) && l0(this.L, this.N)) {
                    long j = this.M;
                    iqb iqbVar = this.O;
                    if (j == (iqbVar != null ? iqbVar.id : 0L)) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void n0(jxb jxbVar, TLMethod tLMethod, elb elbVar, t8d t8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (jxbVar == null) {
            if (loa.d(flb.a, tLObject)) {
                this.x.b(false);
                loa.v(null, 2131743292, j41.b0(this), null);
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
        boolean z = tLMethod instanceof vyd;
        if (!z || (str = jxbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            j41.c0(jxbVar);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = rf6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131746386, null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            showDialog(bfVar);
        }
        if (z) {
            int i2 = t8dVar.flags;
            if (elbVar != null) {
                t8dVar.flags = i2 | 32;
            } else {
                t8dVar.flags = i2 & (-33);
            }
            t8dVar.birthday = elbVar;
            getMessagesStorage().r2(t8dVar, false);
        }
    }

    public final void o0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            dy0.H.a();
            cif cifVar = this.e;
            int i = -this.U;
            this.U = i;
            pm.F3(i, cifVar, null);
            return;
        }
        this.x.b(true);
        s8d f = getUserConfig().f();
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (f == null || c2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            hzd hzdVar = new hzd();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            hzdVar.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            hzdVar.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            hzdVar.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(hzdVar);
        }
        elb elbVar = c2.birthday;
        if (!l0(this.L, this.N)) {
            vyd vydVar = new vyd();
            elb elbVar2 = this.N;
            int i3 = c2.flags2;
            if (elbVar2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = elbVar2;
                vydVar.birthday = elbVar2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(vydVar);
            getMessagesController().n2();
            ws7.f(this.currentAccount).k(ws7.p5, new Object[0]);
        }
        long j = this.M;
        iqb iqbVar = this.O;
        if (j != (iqbVar != null ? iqbVar.id : 0L)) {
            gzd gzdVar = new gzd();
            gzdVar.channel = gg7.k1(this.O);
            iqb iqbVar2 = this.O;
            int i4 = c2.flags;
            if (iqbVar2 != null) {
                c2.flags = i4 | 64;
                long j2 = c2.personal_channel_id;
                long j3 = iqbVar2.id;
                if (j2 != j3) {
                    c2.personal_channel_message = 0;
                }
                c2.personal_channel_id = j3;
            } else {
                c2.flags = i4 & (-65);
                c2.personal_channel_message = 0;
                c2.personal_channel_id = 0L;
            }
            arrayList.add(gzdVar);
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
            this.getConnectionsManager().sendRequest(tLMethod, new bp0((Object) userInfoActivity, (Object) tLMethod, (Object) elbVar, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().r2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        ws7.f(userInfoActivity2.currentAccount).k(ws7.l0, new Object[0]);
        ws7 f2 = ws7.f(userInfoActivity2.currentAccount);
        int i6 = gg7.A5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.G0);
        getNotificationCenter().b(this, ws7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.h4);
        getContactsController().D(false);
        e51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, ws7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        o0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p39 p39Var = this.R;
        p39Var.a = false;
        ((ArrayList) p39Var.d).add(new aif(this, (byte) 1));
        if (!p39Var.a && !p39Var.b) {
            p39Var.b = true;
            p2e p2eVar = new p2e();
            p2eVar.for_personal = true;
            ConnectionsManager.getInstance(p39Var.c).sendRequest(p2eVar, new oka(p39Var, (byte) 20));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        kgf kgfVar;
        if (this.S) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        s8d s8dVar = c2.user;
        if (s8dVar == null) {
            s8dVar = getUserConfig().f();
        }
        if (s8dVar == null) {
            return;
        }
        cif cifVar = this.e;
        String str = s8dVar.first_name;
        this.I = str;
        cifVar.setText(str);
        cif cifVar2 = this.f;
        String str2 = s8dVar.last_name;
        this.J = str2;
        cifVar2.setText(str2);
        cif cifVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        cifVar3.setText(str3);
        elb elbVar = c2.birthday;
        this.L = elbVar;
        this.N = elbVar;
        if ((c2.flags2 & 64) != 0) {
            this.M = c2.personal_channel_id;
            this.O = getMessagesController().O0(Long.valueOf(this.M));
        } else {
            this.M = 0L;
            this.O = null;
        }
        this.P = c2.business_work_hours != null;
        this.Q = c2.business_location != null;
        m0(true);
        za zaVar = this.y;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(true);
        }
        this.S = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r11 == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q0() {
        int hash;
        za zaVar;
        int i = this.n;
        cif cifVar = this.h;
        byte b = 0;
        if (cifVar == null || TextUtils.isEmpty(cifVar.getText())) {
            this.r = rf6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = rf6.M0(2131748415, null);
                hash = Objects.hash(1);
                this.n = hash;
            } else {
                int i2 = 0;
                int i3 = 0;
                boolean z = false;
                char c = 65535;
                for (int i4 = 0; i4 < v.size(); i4++) {
                    ypc ypcVar = (ypc) v.get(i4);
                    if (ypcVar instanceof bqc) {
                        bqc bqcVar = (bqc) ypcVar;
                        int size = bqcVar.chats.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            iqb O0 = getMessagesController().O0(bqcVar.chats.get(i5));
                            if (O0 != null) {
                                i3 = Math.max(0, O0.participants_count - 1) + i3;
                            }
                        }
                    } else if (ypcVar instanceof iqc) {
                        iqc iqcVar = (iqc) ypcVar;
                        int size2 = iqcVar.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            iqb O02 = getMessagesController().O0(iqcVar.chats.get(i6));
                            if (O02 != null) {
                                i2 = Math.max(0, O02.participants_count - 1) + i2;
                            }
                        }
                    } else if (ypcVar instanceof fqc) {
                        i3 += ((fqc) ypcVar).users.size();
                    } else if (ypcVar instanceof kqc) {
                        i2 += ((kqc) ypcVar).users.size();
                    } else {
                        boolean z2 = ypcVar instanceof zpc;
                        if (!z2) {
                            boolean z3 = ypcVar instanceof gqc;
                            if (!z3 || z) {
                                if (ypcVar instanceof dqc) {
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
                        this.r = pm.I2(pm.S2(rf6.M0(2131751173, null), -1, 0, new aif(this, b), null), true);
                    } else {
                        this.r = pm.I2(pm.S2(rf6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new aif(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String k = i3 > 0 ? loa.k(i3, "+") : "";
                        if (i2 > 0) {
                            if (k.length() > 0) {
                                k = k.concat(", ");
                            }
                            k = k + "-" + i2;
                        }
                        this.r = pm.I2(pm.S2(rf6.a0(null, null, 2131751174, k), -1, 0, new aif(this, b), null), true);
                    } else {
                        this.r = pm.I2(pm.S2(rf6.M0(2131751175, null), -1, 0, new aif(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = pm.S2(rf6.M0(2131751169, null), -1, 0, new aif(this, b), null);
                } else if (i3 <= 0) {
                    this.r = pm.I2(pm.S2(rf6.M0(2131751171, null), -1, 0, new aif(this, b), null), true);
                } else {
                    this.r = pm.I2(pm.S2(rf6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new aif(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (zaVar = this.y) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
