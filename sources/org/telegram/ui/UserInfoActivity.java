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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class UserInfoActivity extends lgf implements fq7 {
    public String I;
    public String J;
    public String K;
    public wfb L;
    public long M;
    public wfb N;
    public jlb O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public bif e;
    public bif f;
    public int firstNameRow;
    public bif h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public vja x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final g09 R = new g09(this.currentAccount, (byte) 2);
    public boolean T = false;
    public int U = -4;

    public static String j0(wfb wfbVar) {
        if (wfbVar == null) {
            return "—";
        }
        if ((wfbVar.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, wfbVar.month - 1);
            calendar.set(5, wfbVar.day);
            return md6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, wfbVar.year);
        calendar2.set(2, wfbVar.month - 1);
        calendar2.set(5, wfbVar.day);
        return md6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean k0(wfb wfbVar, wfb wfbVar2) {
        return (wfbVar == null) != (wfbVar2 != null) && (wfbVar == null || (wfbVar.day == wfbVar2.day && wfbVar.month == wfbVar2.month && wfbVar.year == wfbVar2.year));
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        bif bifVar = new bif(this, context, md6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = bifVar;
        bifVar.setDivider(true);
        bif bifVar2 = this.e;
        bifVar2.getClass();
        bifVar2.d(new b72(bifVar2, (byte) 1));
        bif bifVar3 = new bif(this, context, md6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = bifVar3;
        bifVar3.d(new b72(bifVar3, (byte) 1));
        String M0 = md6.M0(2131751177, null);
        rd7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        us usVar = messagesController.r4;
        bif bifVar4 = new bif(this, context, M0, (p ? usVar.D1 : usVar.C1).f(), this.resourceProvider);
        this.h = bifVar4;
        bifVar4.setShowLimitWhenEmpty(true);
        r0();
        this.r = pm.S2(md6.M0(2131751176, null), -1, 0, new zhf(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 8));
        this.x = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        l0(false);
        p0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<npb> arrayList;
        if (i == jq7.G0) {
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
        if (i == jq7.m0) {
            r0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == jq7.h4) {
            ded dedVar = y41.a(this.currentAccount).c;
            if (dedVar == null || (arrayList = dedVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.j3.O(true);
            }
        }
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (yhf.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new et9((byte) 28));
        arrayList.add(zef.v(md6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(zef.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(zef.k(this.f));
        arrayList.add(zef.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(zef.k(this.h));
        arrayList.add(zef.E(this.r));
        w8d f = getUserConfig().f();
        arrayList.add(zef.v(md6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(taa.i(7, -11154873, -14175180, R.drawable.settings_calls, dja.l(new StringBuilder("+"), f.phone, x98.g()), md6.M0(2131743611, null), null));
        }
        this.usernameRow = arrayList.size();
        if (hif.p(f) != null) {
            arrayList.add(taa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + hif.p(f), md6.M0(2131743025, null), null));
        } else {
            arrayList.add(taa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, md6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        wfb wfbVar = this.N;
        if (wfbVar != null) {
            arrayList.add(taa.i(9, -14899731, -15431455, R.drawable.filled_birthday, j0(wfbVar), md6.M0(2131751726, null), null));
        } else {
            arrayList.add(taa.i(9, -14899731, -15431455, R.drawable.filled_birthday, md6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = md6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof mpc) {
                        M0 = md6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof ipc) || (v.get(i2) instanceof ppc)) {
                        M0 = md6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = pm.I2(pm.S2(M0, -1, 0, new zhf(this, b), null), true);
        }
        arrayList.add(zef.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(taa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, md6.M0(2131751154, null), null, md6.M0(2131751159, null)));
        } else {
            arrayList.add(taa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, md6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(taa.i(4, -881871, -1940716, R.drawable.filled_premium_hours, md6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(taa.i(5, -765355, -2148011, R.drawable.filled_location, md6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(taa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, wre.b(md6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(((npb) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(hif.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(taa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, md6.M0(2131751153, null), sb, null));
        }
        arrayList.add(zef.D(-3, md6.M0(2131751152, null)));
        boolean z = yhf.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = md6.M0(2131754477, null);
            int i4 = cif.b;
            zef M = zef.M(cif.class);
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
                arrayList.add(zef.v(md6.M0(2131745015, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = raa.b;
                zef M2 = zef.M(raa.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (yhf.n()) {
                arrayList.add(zef.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (yhf.n() ? 5 : 3) - yhf.c());
                arrayList.add(zef.E(TextUtils.concat(max > 0 ? md6.H(',', "AddAccountInfo1", max).concat(" ") : "", pm.S2(md6.H(',', "AddAccountInfo2", yhf.n() ? 5 : 3), -1, 0, new zhf(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = md6.M0(2131748349, null);
        int i7 = cif.b;
        zef M3 = zef.M(cif.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(zef.D(-4, null));
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131751257, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (zefVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!yhf.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!yhf.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new pj6(num.intValue()));
                return;
            } else {
                if (yhf.n()) {
                    return;
                }
                showDialog(new u56(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (zefVar.J(raa.class)) {
            int i3 = zefVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = zefVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = md6.M0(2131751161, null);
            String M02 = md6.M0(2131751166, null);
            wfb wfbVar = this.N;
            showDialog((ny0) sk.l(parentActivity, M0, M02, wfbVar, new aif(this, objArr == true ? 1 : 0), null, false, wfbVar != null, getResourceProvider()).a);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
            l0(true);
            return;
        }
        if (i4 == 3) {
            jlb jlbVar = this.O;
            presentFragment(new pg2(this.R, jlbVar == null ? 0L : jlbVar.id, new aif(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new pe6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new hx7());
            return;
        }
        if (i4 == 6) {
            presentFragment(new ag2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new sf1(null));
        } else if (i4 == 11) {
            presentFragment(new sj6(null));
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(boolean z) {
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
                if (TextUtils.equals(str3 != null ? str3 : "", this.h.getText().toString()) && k0(this.L, this.N)) {
                    long j = this.M;
                    jlb jlbVar = this.O;
                    if (j == (jlbVar != null ? jlbVar.id : 0L)) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void m0(bvb bvbVar, TLMethod tLMethod, wfb wfbVar, x8d x8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (bvbVar == null) {
            if (dja.b(xfb.a, tLObject)) {
                this.x.b(false);
                dja.u(null, 2131743230, d41.b0(this), null);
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
        boolean z = tLMethod instanceof azd;
        if (!z || (str = bvbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            d41.c0(bvbVar);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = md6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131746386, null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            showDialog(bfVar);
        }
        if (z) {
            int i2 = x8dVar.flags;
            if (wfbVar != null) {
                x8dVar.flags = i2 | 32;
            } else {
                x8dVar.flags = i2 & (-33);
            }
            x8dVar.birthday = wfbVar;
            getMessagesStorage().r2(x8dVar, false);
        }
    }

    public final void n0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            yx0.H.a();
            bif bifVar = this.e;
            int i = -this.U;
            this.U = i;
            pm.F3(i, bifVar, null);
            return;
        }
        this.x.b(true);
        w8d f = getUserConfig().f();
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (f == null || c2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            mzd mzdVar = new mzd();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            mzdVar.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            mzdVar.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            mzdVar.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(mzdVar);
        }
        wfb wfbVar = c2.birthday;
        if (!k0(this.L, this.N)) {
            azd azdVar = new azd();
            wfb wfbVar2 = this.N;
            int i3 = c2.flags2;
            if (wfbVar2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = wfbVar2;
                azdVar.birthday = wfbVar2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(azdVar);
            getMessagesController().n2();
            jq7.f(this.currentAccount).k(jq7.p5, new Object[0]);
        }
        long j = this.M;
        jlb jlbVar = this.O;
        if (j != (jlbVar != null ? jlbVar.id : 0L)) {
            lzd lzdVar = new lzd();
            lzdVar.channel = rd7.k1(this.O);
            jlb jlbVar2 = this.O;
            int i4 = c2.flags;
            if (jlbVar2 != null) {
                c2.flags = i4 | 64;
                long j2 = c2.personal_channel_id;
                long j3 = jlbVar2.id;
                if (j2 != j3) {
                    c2.personal_channel_message = 0;
                }
                c2.personal_channel_id = j3;
            } else {
                c2.flags = i4 & (-65);
                c2.personal_channel_message = 0;
                c2.personal_channel_id = 0L;
            }
            arrayList.add(lzdVar);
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
            this.getConnectionsManager().sendRequest(tLMethod, new yo0((Object) userInfoActivity, (Object) tLMethod, (Object) wfbVar, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().r2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        jq7.f(userInfoActivity2.currentAccount).k(jq7.l0, new Object[0]);
        jq7 f2 = jq7.f(userInfoActivity2.currentAccount);
        int i6 = rd7.A5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.G0);
        getNotificationCenter().b(this, jq7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, jq7.h4);
        getContactsController().D(false);
        y41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.G0);
        getNotificationCenter().n(this, jq7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        n0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        g09 g09Var = this.R;
        g09Var.a = false;
        ((ArrayList) g09Var.d).add(new zhf(this, (byte) 1));
        if (!g09Var.a && !g09Var.b) {
            g09Var.b = true;
            u2e u2eVar = new u2e();
            u2eVar.for_personal = true;
            ConnectionsManager.getInstance(g09Var.c).sendRequest(u2eVar, new xfa(g09Var, (byte) 20));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        jgf jgfVar;
        if (this.S) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        w8d w8dVar = c2.user;
        if (w8dVar == null) {
            w8dVar = getUserConfig().f();
        }
        if (w8dVar == null) {
            return;
        }
        bif bifVar = this.e;
        String str = w8dVar.first_name;
        this.I = str;
        bifVar.setText(str);
        bif bifVar2 = this.f;
        String str2 = w8dVar.last_name;
        this.J = str2;
        bifVar2.setText(str2);
        bif bifVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        bifVar3.setText(str3);
        wfb wfbVar = c2.birthday;
        this.L = wfbVar;
        this.N = wfbVar;
        if ((c2.flags2 & 64) != 0) {
            this.M = c2.personal_channel_id;
            this.O = getMessagesController().O0(Long.valueOf(this.M));
        } else {
            this.M = 0L;
            this.O = null;
        }
        this.P = c2.business_work_hours != null;
        this.Q = c2.business_location != null;
        l0(true);
        za zaVar = this.y;
        if (zaVar != null && (jgfVar = zaVar.j3) != null) {
            jgfVar.O(true);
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
        za zaVar;
        int i = this.n;
        bif bifVar = this.h;
        byte b = 0;
        if (bifVar == null || TextUtils.isEmpty(bifVar.getText())) {
            this.r = md6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = md6.M0(2131748415, null);
                hash = Objects.hash(1);
                this.n = hash;
            } else {
                int i2 = 0;
                int i3 = 0;
                boolean z = false;
                char c = 65535;
                for (int i4 = 0; i4 < v.size(); i4++) {
                    hpc hpcVar = (hpc) v.get(i4);
                    if (hpcVar instanceof kpc) {
                        kpc kpcVar = (kpc) hpcVar;
                        int size = kpcVar.chats.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            jlb O0 = getMessagesController().O0(kpcVar.chats.get(i5));
                            if (O0 != null) {
                                i3 = Math.max(0, O0.participants_count - 1) + i3;
                            }
                        }
                    } else if (hpcVar instanceof rpc) {
                        rpc rpcVar = (rpc) hpcVar;
                        int size2 = rpcVar.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            jlb O02 = getMessagesController().O0(rpcVar.chats.get(i6));
                            if (O02 != null) {
                                i2 = Math.max(0, O02.participants_count - 1) + i2;
                            }
                        }
                    } else if (hpcVar instanceof opc) {
                        i3 += ((opc) hpcVar).users.size();
                    } else if (hpcVar instanceof tpc) {
                        i2 += ((tpc) hpcVar).users.size();
                    } else {
                        boolean z2 = hpcVar instanceof ipc;
                        if (!z2) {
                            boolean z3 = hpcVar instanceof ppc;
                            if (!z3 || z) {
                                if (hpcVar instanceof mpc) {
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
                        this.r = pm.I2(pm.S2(md6.M0(2131751173, null), -1, 0, new zhf(this, b), null), true);
                    } else {
                        this.r = pm.I2(pm.S2(md6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new zhf(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String j = i3 > 0 ? dja.j(i3, "+") : "";
                        if (i2 > 0) {
                            if (j.length() > 0) {
                                j = j.concat(", ");
                            }
                            j = j + "-" + i2;
                        }
                        this.r = pm.I2(pm.S2(md6.a0(null, null, 2131751174, j), -1, 0, new zhf(this, b), null), true);
                    } else {
                        this.r = pm.I2(pm.S2(md6.M0(2131751175, null), -1, 0, new zhf(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = pm.S2(md6.M0(2131751169, null), -1, 0, new zhf(this, b), null);
                } else if (i3 <= 0) {
                    this.r = pm.I2(pm.S2(md6.M0(2131751171, null), -1, 0, new zhf(this, b), null), true);
                } else {
                    this.r = pm.I2(pm.S2(md6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new zhf(this, b), null), true);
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
