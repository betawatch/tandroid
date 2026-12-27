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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends yde implements a38 {
    public String I;
    public String J;
    public String K;
    public TL_account.TL_birthday L;
    public long M;
    public TL_account.TL_birthday N;
    public TLRPC.Chat O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public pfe e;
    public pfe f;
    public int firstNameRow;
    public pfe h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public q4b x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final qfe R = new qfe(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String l0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return qo6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return qo6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean m0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        pfe pfeVar = new pfe(this, context, qo6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = pfeVar;
        pfeVar.setDivider(true);
        pfe pfeVar2 = this.e;
        pfeVar2.getClass();
        pfeVar2.d(new xa2(pfeVar2, (byte) 1));
        pfe pfeVar3 = new pfe(this, context, qo6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = pfeVar3;
        pfeVar3.d(new xa2(pfeVar3, (byte) 1));
        String M0 = qo6.M0(2131751177, null);
        kq7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ft ftVar = messagesController.r4;
        pfe pfeVar4 = new pfe(this, context, M0, (p ? ftVar.C1 : ftVar.B1).f(), this.resourceProvider);
        this.h = pfeVar4;
        pfeVar4.setShowLimitWhenEmpty(true);
        r0();
        this.r = an.S2(qo6.M0(2131751176, null), -1, 0, new nfe(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 27));
        this.x = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        n0(false);
        q0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == e38.G0) {
            q0();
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
        if (i == e38.m0) {
            r0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == e38.h4) {
            zgc zgcVar = s61.a(this.currentAccount).c;
            if (zgcVar == null || (arrayList = zgcVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (mfe.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new rfa((byte) 24));
        arrayList.add(lce.v(qo6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(lce.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(lce.k(this.f));
        arrayList.add(lce.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(lce.k(this.h));
        arrayList.add(lce.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(lce.v(qo6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(fua.i(7, -11154873, -14175180, R.drawable.settings_calls, ayb.k(new StringBuilder("+"), f.phone, wn8.g()), qo6.M0(2131743709, null), null));
        }
        this.usernameRow = arrayList.size();
        if (zfe.p(f) != null) {
            arrayList.add(fua.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + zfe.p(f), qo6.M0(2131743123, null), null));
        } else {
            arrayList.add(fua.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, qo6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(fua.i(9, -14899731, -15431455, R.drawable.filled_birthday, l0(tL_birthday), qo6.M0(2131751726, null), null));
        } else {
            arrayList.add(fua.i(9, -14899731, -15431455, R.drawable.filled_birthday, qo6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = qo6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = qo6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = qo6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = an.I2(an.S2(M0, -1, 0, new nfe(this, b), null), true);
        }
        arrayList.add(lce.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(fua.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, qo6.M0(2131751154, null), null, qo6.M0(2131751159, null)));
        } else {
            arrayList.add(fua.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, qo6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(fua.i(4, -881871, -1940716, R.drawable.filled_premium_hours, qo6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(fua.i(5, -765355, -2148011, R.drawable.filled_location, qo6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(fua.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, hod.b(qo6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(zfe.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(fua.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, qo6.M0(2131751153, null), sb, null));
        }
        arrayList.add(lce.D(-3, qo6.M0(2131751152, null)));
        boolean z = mfe.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = qo6.M0(2131754477, null);
            int i4 = rfe.b;
            lce M = lce.M(rfe.class);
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
                arrayList.add(lce.v(qo6.M0(2131745048, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = dua.b;
                lce M2 = lce.M(dua.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (mfe.n()) {
                arrayList.add(lce.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (mfe.n() ? 5 : 3) - mfe.c());
                arrayList.add(lce.E(TextUtils.concat(max > 0 ? qo6.H(',', "AddAccountInfo1", max).concat(" ") : "", an.S2(qo6.H(',', "AddAccountInfo2", mfe.n() ? 5 : 3), -1, 0, new nfe(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = qo6.M0(2131748382, null);
        int i7 = rfe.b;
        lce M3 = lce.M(rfe.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(lce.D(-4, null));
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131751257, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yde
    public final void j0(lce lceVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (lceVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!mfe.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!mfe.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new xu6(num.intValue()));
                return;
            } else {
                if (mfe.n()) {
                    return;
                }
                showDialog(new kh6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (lceVar.J(dua.class)) {
            int i3 = lceVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = lceVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = qo6.M0(2131751161, null);
            String M02 = qo6.M0(2131751166, null);
            TL_account.TL_birthday tL_birthday = this.N;
            showDialog((d01) dl.l(parentActivity, M0, M02, tL_birthday, new ofe(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
            n0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.O;
            presentFragment(new jl2(this.R, chat == null ? 0L : chat.id, new ofe(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new wp6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new ga8());
            return;
        }
        if (i4 == 6) {
            presentFragment(new uk2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new uh1(null));
        } else if (i4 == 11) {
            presentFragment(new av6(null));
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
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
                    TLRPC.Chat chat = this.O;
                    if (j == (chat != null ? chat.id : 0L)) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void o0(TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                ayb.v(null, 2131743328, x51.b0(this), null);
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
        boolean z = tLMethod instanceof tuc;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            x51.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = qo6.M0(2131746418, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131746419, null);
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            showDialog(dfVar);
        }
        if (z) {
            int i2 = userFull.flags;
            if (tL_birthday != null) {
                userFull.flags = i2 | 32;
            } else {
                userFull.flags = i2 & (-33);
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().q2(userFull, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.G0);
        getNotificationCenter().b(this, e38.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, e38.h4);
        getContactsController().D(false);
        s61.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.G0);
        getNotificationCenter().n(this, e38.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        p0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qfe qfeVar = this.R;
        qfeVar.b = false;
        qfeVar.e.add(new nfe(this, (byte) 1));
        if (!qfeVar.b && !qfeVar.c) {
            qfeVar.c = true;
            pyc pycVar = new pyc();
            pycVar.for_personal = true;
            ConnectionsManager.getInstance(qfeVar.a).sendRequest(pycVar, new sja(qfeVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            oz0.H.a();
            pfe pfeVar = this.e;
            int i = -this.U;
            this.U = i;
            an.F3(i, pfeVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (f == null || c2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            fvc fvcVar = new fvc();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            fvcVar.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            fvcVar.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            fvcVar.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(fvcVar);
        }
        TL_account.TL_birthday tL_birthday = c2.birthday;
        if (!m0(this.L, this.N)) {
            tuc tucVar = new tuc();
            TL_account.TL_birthday tL_birthday2 = this.N;
            int i3 = c2.flags2;
            if (tL_birthday2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = tL_birthday2;
                tucVar.birthday = tL_birthday2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(tucVar);
            getMessagesController().n2();
            e38.f(this.currentAccount).k(e38.p5, new Object[0]);
        }
        long j = this.M;
        TLRPC.Chat chat = this.O;
        if (j != (chat != null ? chat.id : 0L)) {
            evc evcVar = new evc();
            evcVar.channel = kq7.k1(this.O);
            TLRPC.Chat chat2 = this.O;
            int i4 = c2.flags;
            if (chat2 != null) {
                c2.flags = i4 | 64;
                long j2 = c2.personal_channel_id;
                long j3 = chat2.id;
                if (j2 != j3) {
                    c2.personal_channel_message = 0;
                }
                c2.personal_channel_id = j3;
            } else {
                c2.flags = i4 & (-65);
                c2.personal_channel_message = 0;
                c2.personal_channel_id = 0L;
            }
            arrayList.add(evcVar);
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
            this.getConnectionsManager().sendRequest(tLMethod, new hq0((Object) userInfoActivity, (Object) tLMethod, (Object) tL_birthday, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().q2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        e38.f(userInfoActivity2.currentAccount).k(e38.l0, new Object[0]);
        e38 f2 = e38.f(userInfoActivity2.currentAccount);
        int i6 = kq7.A5;
        f2.k(2, 1);
    }

    public final void q0() {
        wde wdeVar;
        if (this.S) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.User user = c2.user;
        if (user == null) {
            user = getUserConfig().f();
        }
        if (user == null) {
            return;
        }
        pfe pfeVar = this.e;
        String str = user.first_name;
        this.I = str;
        pfeVar.setText(str);
        pfe pfeVar2 = this.f;
        String str2 = user.last_name;
        this.J = str2;
        pfeVar2.setText(str2);
        pfe pfeVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        pfeVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = c2.birthday;
        this.L = tL_birthday;
        this.N = tL_birthday;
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
        za zaVar = this.y;
        if (zaVar != null && (wdeVar = zaVar.j3) != null) {
            wdeVar.O(true);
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
        pfe pfeVar = this.h;
        byte b = 0;
        if (pfeVar == null || TextUtils.isEmpty(pfeVar.getText())) {
            this.r = qo6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = qo6.M0(2131748418, null);
                hash = Objects.hash(1);
                this.n = hash;
            } else {
                int i2 = 0;
                int i3 = 0;
                boolean z = false;
                char c = 65535;
                for (int i4 = 0; i4 < v.size(); i4++) {
                    TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i4);
                    if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                        TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                        int size = tL_privacyValueAllowChatParticipants.chats.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLRPC.Chat O0 = getMessagesController().O0(tL_privacyValueAllowChatParticipants.chats.get(i5));
                            if (O0 != null) {
                                i3 = Math.max(0, O0.participants_count - 1) + i3;
                            }
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                        int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            TLRPC.Chat O02 = getMessagesController().O0(tL_privacyValueDisallowChatParticipants.chats.get(i6));
                            if (O02 != null) {
                                i2 = Math.max(0, O02.participants_count - 1) + i2;
                            }
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                        i3 += ((TLRPC.TL_privacyValueAllowUsers) privacyRule).users.size();
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                        i2 += ((TLRPC.TL_privacyValueDisallowUsers) privacyRule).users.size();
                    } else {
                        boolean z2 = privacyRule instanceof TLRPC.TL_privacyValueAllowAll;
                        if (!z2) {
                            boolean z3 = privacyRule instanceof TLRPC.TL_privacyValueDisallowAll;
                            if (!z3 || z) {
                                if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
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
                        this.r = an.I2(an.S2(qo6.M0(2131751173, null), -1, 0, new nfe(this, b), null), true);
                    } else {
                        this.r = an.I2(an.S2(qo6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new nfe(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String i8 = i3 > 0 ? ayb.i(i3, "+") : "";
                        if (i2 > 0) {
                            if (i8.length() > 0) {
                                i8 = i8.concat(", ");
                            }
                            i8 = i8 + "-" + i2;
                        }
                        this.r = an.I2(an.S2(qo6.a0(null, null, 2131751174, i8), -1, 0, new nfe(this, b), null), true);
                    } else {
                        this.r = an.I2(an.S2(qo6.M0(2131751175, null), -1, 0, new nfe(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = an.S2(qo6.M0(2131751169, null), -1, 0, new nfe(this, b), null);
                } else if (i3 <= 0) {
                    this.r = an.I2(an.S2(qo6.M0(2131751171, null), -1, 0, new nfe(this, b), null), true);
                } else {
                    this.r = an.I2(an.S2(qo6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new nfe(this, b), null), true);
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
