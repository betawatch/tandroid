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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends msc implements r18 {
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
    public cuc e;
    public cuc f;
    public int firstNameRow;
    public cuc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public c3b x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final duc R = new duc(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String k0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return on6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return on6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        cuc cucVar = new cuc(this, context, on6.M0(2131751187, null), this.resourceProvider, (byte) 0);
        this.e = cucVar;
        cucVar.setDivider(true);
        cuc cucVar2 = this.e;
        cucVar2.getClass();
        cucVar2.d(new ha2(cucVar2, (byte) 1));
        cuc cucVar3 = new cuc(this, context, on6.M0(2131751185, null), this.resourceProvider, (byte) 1);
        this.f = cucVar3;
        cucVar3.d(new ha2(cucVar3, (byte) 1));
        String M0 = on6.M0(2131751213, null);
        ep7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        hs hsVar = messagesController.q4;
        cuc cucVar4 = new cuc(this, context, M0, (p ? hsVar.v1 : hsVar.u1).f(), this.resourceProvider);
        this.h = cucVar4;
        cucVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = cm.Q2(on6.M0(2131751212, null), -1, 0, new auc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 27));
        this.x = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == v18.G0) {
            p0();
            return;
        }
        if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.k3.O(true);
                return;
            }
            return;
        }
        if (i == v18.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.k3.O(true);
                return;
            }
            return;
        }
        if (i == v18.d4) {
            TL_account.connectedBots connectedbots = y51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.k3.O(true);
            }
        }
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (ztc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new lfa((byte) 22));
        arrayList.add(zqc.v(on6.M0(2131751183, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(zqc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(zqc.k(this.f));
        arrayList.add(zqc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(zqc.k(this.h));
        arrayList.add(zqc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(zqc.v(on6.M0(2131751292, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(wsa.i(7, -11154873, -14175180, R.drawable.settings_calls, cyb.i(new StringBuilder("+"), f.phone, om8.g()), on6.M0(2131743780, null), null));
        }
        this.usernameRow = arrayList.size();
        if (muc.p(f) != null) {
            arrayList.add(wsa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + muc.p(f), on6.M0(2131743196, null), null));
        } else {
            arrayList.add(wsa.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, on6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(wsa.i(9, -14899731, -15431455, R.drawable.filled_birthday, k0(tL_birthday), on6.M0(2131751762, null), null));
        } else {
            arrayList.add(wsa.i(9, -14899731, -15431455, R.drawable.filled_birthday, on6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = on6.M0(2131751200, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = on6.M0(2131751200, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = on6.M0(2131751201, null);
                    }
                    i2++;
                }
            }
            this.s = cm.G2(cm.Q2(M0, -1, 0, new auc(this, b), null), true);
        }
        arrayList.add(zqc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(wsa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, on6.M0(2131751190, null), null, on6.M0(2131751195, null)));
        } else {
            arrayList.add(wsa.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, on6.M0(2131751190, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(wsa.i(4, -881871, -1940716, R.drawable.filled_premium_hours, on6.M0(2131751186, null), null, null));
        }
        if (this.Q) {
            arrayList.add(wsa.i(5, -765355, -2148011, R.drawable.filled_location, on6.M0(2131751184, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(wsa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, b3c.b(on6.M0(2131751189, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(muc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(wsa.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, on6.M0(2131751189, null), sb, null));
        }
        arrayList.add(zqc.D(-3, on6.M0(2131751188, null)));
        boolean z = ztc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = on6.M0(2131754477, null);
            int i4 = euc.b;
            zqc M = zqc.M(euc.class);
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
                arrayList.add(zqc.v(on6.M0(2131745090, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = usa.b;
                zqc M2 = zqc.M(usa.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (ztc.n()) {
                arrayList.add(zqc.E(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (ztc.n() ? 5 : 3) - ztc.c());
                arrayList.add(zqc.E(TextUtils.concat(max > 0 ? on6.H(',', "AddAccountInfo1", max).concat(" ") : "", cm.Q2(on6.H(',', "AddAccountInfo2", ztc.n() ? 5 : 3), -1, 0, new auc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = on6.M0(2131748425, null);
        int i7 = euc.b;
        zqc M3 = zqc.M(euc.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(zqc.D(-4, null));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131751293, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (zqcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!ztc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!ztc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new ut6(num.intValue()));
                return;
            } else {
                if (ztc.n()) {
                    return;
                }
                showDialog(new ig6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (zqcVar.J(usa.class)) {
            int i3 = zqcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = zqcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = on6.M0(2131751197, null);
            String M02 = on6.M0(2131751202, null);
            TL_account.TL_birthday tL_birthday = this.N;
            showDialog((jz0) ek.l(parentActivity, M0, M02, tL_birthday, new buc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.k3.O(true);
            }
            m0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.O;
            presentFragment(new pk2(this.R, chat == null ? 0L : chat.id, new buc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new uo6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new w88());
            return;
        }
        if (i4 == 6) {
            presentFragment(new zj2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new ch1(null));
        } else if (i4 == 11) {
            presentFragment(new xt6(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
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

    public final void n0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                cyb.v(null, 2131743401, d51.b0(this), null);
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
        boolean z = tLObject instanceof TL_account.updateBirthday;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            d51.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = on6.M0(2131746460, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131746461, null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            showDialog(eeVar);
        }
        if (z) {
            int i2 = userFull.flags;
            if (tL_birthday != null) {
                userFull.flags = i2 | 32;
            } else {
                userFull.flags = i2 & (-33);
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().p2(userFull, false);
        }
    }

    public final void o0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            uy0.H.a();
            cuc cucVar = this.e;
            int i = -this.U;
            this.U = i;
            cm.D3(i, cucVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (f == null || Y1 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
            updateprofile.flags |= 1;
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            updateprofile.first_name = charSequence;
            updateprofile.flags |= 2;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            updateprofile.last_name = charSequence2;
            updateprofile.flags |= 4;
            String charSequence3 = this.h.getText().toString();
            Y1.about = charSequence3;
            updateprofile.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = Y1.flags;
            Y1.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(updateprofile);
        }
        TL_account.TL_birthday tL_birthday = Y1.birthday;
        if (!l0(this.L, this.N)) {
            TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.N;
            int i3 = Y1.flags2;
            if (tL_birthday2 != null) {
                Y1.flags2 = i3 | 32;
                Y1.birthday = tL_birthday2;
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
            } else {
                Y1.flags2 = i3 & (-33);
                Y1.birthday = null;
            }
            arrayList.add(updatebirthday);
            getMessagesController().j2();
            v18.f(this.currentAccount).k(v18.l5, new Object[0]);
        }
        long j = this.M;
        TLRPC.Chat chat = this.O;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = ep7.i1(this.O);
            TLRPC.Chat chat2 = this.O;
            int i4 = Y1.flags;
            if (chat2 != null) {
                Y1.flags = i4 | 64;
                long j2 = Y1.personal_channel_id;
                long j3 = chat2.id;
                if (j2 != j3) {
                    Y1.personal_channel_message = 0;
                }
                Y1.personal_channel_id = j3;
            } else {
                Y1.flags = i4 & (-65);
                Y1.personal_channel_message = 0;
                Y1.personal_channel_id = 0L;
            }
            arrayList.add(updatepersonalchannel);
        }
        if (arrayList.isEmpty()) {
            finishFragment();
            return;
        }
        int[] iArr = {0};
        int i5 = 0;
        while (i5 < arrayList.size()) {
            TLObject tLObject = (TLObject) arrayList.get(i5);
            UserInfoActivity userInfoActivity = this;
            this.getConnectionsManager().sendRequest(tLObject, new lp0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Y1, (Object) iArr, (Object) arrayList, (byte) 7), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().p2(Y1, false);
        userInfoActivity2.getUserConfig().u(true);
        v18.f(userInfoActivity2.currentAccount).k(v18.l0, new Object[0]);
        v18 f2 = v18.f(userInfoActivity2.currentAccount);
        int i6 = ep7.z5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.G0);
        getNotificationCenter().b(this, v18.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.d4);
        getContactsController().D(false);
        y51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        getNotificationCenter().n(this, v18.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.d4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        o0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        duc ducVar = this.R;
        ducVar.b = false;
        ducVar.e.add(new auc(this, (byte) 1));
        if (!ducVar.b && !ducVar.c) {
            ducVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(ducVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new u2a(ducVar, (byte) 23));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.k3.O(true);
        }
    }

    public final void p0() {
        ksc kscVar;
        if (this.S) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.User user = Y1.user;
        if (user == null) {
            user = getUserConfig().f();
        }
        if (user == null) {
            return;
        }
        cuc cucVar = this.e;
        String str = user.first_name;
        this.I = str;
        cucVar.setText(str);
        cuc cucVar2 = this.f;
        String str2 = user.last_name;
        this.J = str2;
        cucVar2.setText(str2);
        cuc cucVar3 = this.h;
        String str3 = Y1.about;
        this.K = str3;
        cucVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = Y1.birthday;
        this.L = tL_birthday;
        this.N = tL_birthday;
        if ((Y1.flags2 & 64) != 0) {
            this.M = Y1.personal_channel_id;
            this.O = getMessagesController().M0(Long.valueOf(this.M));
        } else {
            this.M = 0L;
            this.O = null;
        }
        this.P = Y1.business_work_hours != null;
        this.Q = Y1.business_location != null;
        m0(true);
        za zaVar = this.y;
        if (zaVar != null && (kscVar = zaVar.k3) != null) {
            kscVar.O(true);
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
        cuc cucVar = this.h;
        byte b = 0;
        if (cucVar == null || TextUtils.isEmpty(cucVar.getText())) {
            this.r = on6.M0(2131751212, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = on6.M0(2131748461, null);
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
                            TLRPC.Chat M0 = getMessagesController().M0(tL_privacyValueAllowChatParticipants.chats.get(i5));
                            if (M0 != null) {
                                i3 = Math.max(0, M0.participants_count - 1) + i3;
                            }
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                        int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            TLRPC.Chat M02 = getMessagesController().M0(tL_privacyValueDisallowChatParticipants.chats.get(i6));
                            if (M02 != null) {
                                i2 = Math.max(0, M02.participants_count - 1) + i2;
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
                        this.r = cm.G2(cm.Q2(on6.M0(2131751209, null), -1, 0, new auc(this, b), null), true);
                    } else {
                        this.r = cm.G2(cm.Q2(on6.a0(null, null, 2131751208, Integer.valueOf(i2)), -1, 0, new auc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String l = i3 > 0 ? le9.l(i3, "+") : "";
                        if (i2 > 0) {
                            if (l.length() > 0) {
                                l = l.concat(", ");
                            }
                            l = l + "-" + i2;
                        }
                        this.r = cm.G2(cm.Q2(on6.a0(null, null, 2131751210, l), -1, 0, new auc(this, b), null), true);
                    } else {
                        this.r = cm.G2(cm.Q2(on6.M0(2131751211, null), -1, 0, new auc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = cm.Q2(on6.M0(2131751205, null), -1, 0, new auc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = cm.G2(cm.Q2(on6.M0(2131751207, null), -1, 0, new auc(this, b), null), true);
                } else {
                    this.r = cm.G2(cm.Q2(on6.a0(null, null, 2131751206, Integer.valueOf(i3)), -1, 0, new auc(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (zaVar = this.y) == null) {
            return;
        }
        zaVar.k3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
