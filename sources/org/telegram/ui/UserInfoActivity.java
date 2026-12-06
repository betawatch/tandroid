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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class UserInfoActivity extends jhc implements ut7 {
    public String F;
    public String G;
    public String H;
    public TL_account.TL_birthday I;
    public long J;
    public TL_account.TL_birthday K;
    public TLRPC.Chat L;
    public boolean M;
    public boolean N;
    public boolean P;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public xic e;
    public xic f;
    public int firstNameRow;
    public xic h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public dta x;
    public ya y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final yic O = new yic(this.currentAccount);
    public boolean Q = false;
    public int R = -4;

    public static String d0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return fg6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return fg6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (uic.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new ena((byte) 14));
        arrayList.add(yfc.v(fg6.M0(2131751182, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(yfc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(yfc.k(this.f));
        arrayList.add(yfc.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(yfc.k(this.h));
        arrayList.add(yfc.D(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(yfc.v(fg6.M0(2131751291, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(uia.i(7, -11154873, -14175180, R.drawable.settings_calls, pvb.k(new StringBuilder("+"), f.phone, ud8.g()), fg6.M0(2131743855, null), null));
        }
        this.usernameRow = arrayList.size();
        if (ijc.p(f) != null) {
            arrayList.add(uia.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + ijc.p(f), fg6.M0(2131743271, null), null));
        } else {
            arrayList.add(uia.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, fg6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(uia.i(9, -14899731, -15431455, R.drawable.filled_birthday, d0(tL_birthday), fg6.M0(2131751761, null), null));
        } else {
            arrayList.add(uia.i(9, -14899731, -15431455, R.drawable.filled_birthday, fg6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = fg6.M0(2131751199, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = fg6.M0(2131751199, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = fg6.M0(2131751200, null);
                    }
                    i2++;
                }
            }
            this.s = ul.F2(ul.P2(M0, -1, 0, new vic(this, b), null), true);
        }
        arrayList.add(yfc.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(uia.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, fg6.M0(2131751189, null), null, fg6.M0(2131751194, null)));
        } else {
            arrayList.add(uia.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, fg6.M0(2131751189, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(uia.i(4, -881871, -1940716, R.drawable.filled_premium_hours, fg6.M0(2131751185, null), null, null));
        }
        if (this.N) {
            arrayList.add(uia.i(5, -765355, -2148011, R.drawable.filled_location, fg6.M0(2131751183, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(uia.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, ksb.b(fg6.M0(2131751188, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(ijc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(uia.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, fg6.M0(2131751188, null), sb, null));
        }
        arrayList.add(yfc.C(-3, fg6.M0(2131751187, null)));
        boolean z = uic.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = fg6.M0(2131754477, null);
            int i4 = zic.b;
            yfc L = yfc.L(zic.class);
            L.d = 10;
            L.k = R.drawable.outline_add_account;
            L.m = M02;
            L.n = null;
            L.A = 0;
            L.r = true;
            arrayList.add(L);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                arrayList.add(yfc.v(fg6.M0(2131745165, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = sia.b;
                yfc L2 = yfc.L(sia.class);
                L2.d = i5;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (uic.n()) {
                arrayList.add(yfc.D(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (uic.n() ? 5 : 3) - uic.c());
                arrayList.add(yfc.D(TextUtils.concat(max > 0 ? fg6.H(',', "AddAccountInfo1", max).concat(" ") : "", ul.P2(fg6.H(',', "AddAccountInfo2", uic.n() ? 5 : 3), -1, 0, new vic(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = fg6.M0(2131748487, null);
        int i7 = zic.b;
        yfc L3 = yfc.L(zic.class);
        L3.d = 11;
        L3.k = R.drawable.msg_leave;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(yfc.C(-4, null));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131751292, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (yfcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!uic.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!uic.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new im6(num.intValue()));
                return;
            } else {
                if (uic.n()) {
                    return;
                }
                showDialog(new z86(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (yfcVar.I(sia.class)) {
            int i3 = yfcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = yfcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = fg6.M0(2131751196, null);
            String M02 = fg6.M0(2131751201, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((qy0) xj.l(parentActivity, M0, M02, tL_birthday, new wic(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).a);
            return;
        }
        if (i4 == 2) {
            this.K = null;
            ya yaVar = this.y;
            if (yaVar != null) {
                yaVar.h3.O(true);
            }
            f0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.L;
            presentFragment(new wi2(this.O, chat == null ? 0L : chat.id, new wic(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new kh6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new i08());
            return;
        }
        if (i4 == 6) {
            presentFragment(new gi2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new w8(3));
        } else if (i4 == 8) {
            presentFragment(new cg1(null));
        } else if (i4 == 11) {
            presentFragment(new lm6(null));
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        xic xicVar = new xic(this, context, fg6.M0(2131751186, null), this.resourceProvider, (byte) 0);
        this.e = xicVar;
        xicVar.setDivider(true);
        xic xicVar2 = this.e;
        xicVar2.getClass();
        c92 c92Var = new c92(xicVar2, (byte) 1);
        gw3 gw3Var = xicVar2.d;
        gw3Var.setImeOptions(6);
        gw3Var.setOnEditorActionListener(new cz1(c92Var, (byte) 2));
        xic xicVar3 = new xic(this, context, fg6.M0(2131751184, null), this.resourceProvider, (byte) 1);
        this.f = xicVar3;
        c92 c92Var2 = new c92(xicVar3, (byte) 1);
        gw3 gw3Var2 = xicVar3.d;
        gw3Var2.setImeOptions(6);
        gw3Var2.setOnEditorActionListener(new cz1(c92Var2, (byte) 2));
        String M0 = fg6.M0(2131751212, null);
        qh7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        yr yrVar = messagesController.n4;
        xic xicVar4 = new xic(this, context, M0, (p ? yrVar.w1 : yrVar.v1).f(), this.resourceProvider);
        this.h = xicVar4;
        xicVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = ul.P2(fg6.M0(2131751211, null), -1, 0, new vic(this, (byte) 0), null);
        super.createView(context);
        ya yaVar = this.a;
        this.y = yaVar;
        yaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == yt7.G0) {
            i0();
            return;
        }
        if (i == 2) {
            ya yaVar = this.y;
            if (yaVar != null) {
                yaVar.h3.O(true);
                return;
            }
            return;
        }
        if (i == yt7.m0) {
            j0();
            ya yaVar2 = this.y;
            if (yaVar2 != null) {
                yaVar2.h3.O(true);
                return;
            }
            return;
        }
        if (i == yt7.d4) {
            TL_account.connectedBots connectedbots = c51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            ya yaVar3 = this.y;
            if (yaVar3 != null) {
                yaVar3.h3.O(true);
            }
        }
    }

    public final void f0(boolean z) {
        boolean z2;
        if (this.x == null) {
            return;
        }
        String str = this.F;
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(str, this.e.getText().toString())) {
            String str2 = this.G;
            if (str2 == null) {
                str2 = "";
            }
            if (TextUtils.equals(str2, this.f.getText().toString())) {
                String str3 = this.H;
                if (TextUtils.equals(str3 != null ? str3 : "", this.h.getText().toString()) && e0(this.I, this.K)) {
                    long j = this.J;
                    TLRPC.Chat chat = this.L;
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

    public final void g0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                pvb.x(null, 2131743476, h41.b0(this), null);
                return;
            }
            this.Q = true;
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
            h41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fg6.M0(2131746529, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131746530, null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            showDialog(wdVar);
        }
        if (z) {
            int i2 = userFull.flags;
            if (tL_birthday != null) {
                userFull.flags = i2 | 32;
            } else {
                userFull.flags = i2 & (-33);
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().m2(userFull, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            by0.E.a();
            xic xicVar = this.e;
            int i = -this.R;
            this.R = i;
            ul.C3(i, xicVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (f == null || Y1 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.F, this.e.getText().toString()) || !TextUtils.equals(this.G, this.f.getText().toString()) || !TextUtils.equals(this.H, this.h.getText().toString()))) {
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
        if (!e0(this.I, this.K)) {
            TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.K;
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
            yt7.f(this.currentAccount).k(yt7.l5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = qh7.i1(this.L);
            TLRPC.Chat chat2 = this.L;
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
            this.getConnectionsManager().sendRequest(tLObject, new po0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Y1, (Object) iArr, (Object) arrayList, (byte) 7), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().m2(Y1, false);
        userInfoActivity2.getUserConfig().u(true);
        yt7.f(userInfoActivity2.currentAccount).k(yt7.l0, new Object[0]);
        yt7 f2 = yt7.f(userInfoActivity2.currentAccount);
        int i6 = qh7.w5;
        f2.k(2, 1);
    }

    public final void i0() {
        hhc hhcVar;
        if (this.P) {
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
        xic xicVar = this.e;
        String str = user.first_name;
        this.F = str;
        xicVar.setText(str);
        xic xicVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        xicVar2.setText(str2);
        xic xicVar3 = this.h;
        String str3 = Y1.about;
        this.H = str3;
        xicVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = Y1.birthday;
        this.I = tL_birthday;
        this.K = tL_birthday;
        if ((Y1.flags2 & 64) != 0) {
            this.J = Y1.personal_channel_id;
            this.L = getMessagesController().M0(Long.valueOf(this.J));
        } else {
            this.J = 0L;
            this.L = null;
        }
        this.M = Y1.business_work_hours != null;
        this.N = Y1.business_location != null;
        f0(true);
        ya yaVar = this.y;
        if (yaVar != null && (hhcVar = yaVar.h3) != null) {
            hhcVar.O(true);
        }
        this.P = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r11 == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        int hash;
        ya yaVar;
        int i = this.n;
        xic xicVar = this.h;
        byte b = 0;
        if (xicVar == null || TextUtils.isEmpty(xicVar.getText())) {
            this.r = fg6.M0(2131751211, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = fg6.M0(2131748523, null);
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
                        this.r = ul.F2(ul.P2(fg6.M0(2131751208, null), -1, 0, new vic(this, b), null), true);
                    } else {
                        this.r = ul.F2(ul.P2(fg6.a0(null, null, 2131751207, Integer.valueOf(i2)), -1, 0, new vic(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String k = i3 > 0 ? to9.k(i3, "+") : "";
                        if (i2 > 0) {
                            if (k.length() > 0) {
                                k = k.concat(", ");
                            }
                            k = k + "-" + i2;
                        }
                        this.r = ul.F2(ul.P2(fg6.a0(null, null, 2131751209, k), -1, 0, new vic(this, b), null), true);
                    } else {
                        this.r = ul.F2(ul.P2(fg6.M0(2131751210, null), -1, 0, new vic(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = ul.P2(fg6.M0(2131751204, null), -1, 0, new vic(this, b), null);
                } else if (i3 <= 0) {
                    this.r = ul.F2(ul.P2(fg6.M0(2131751206, null), -1, 0, new vic(this, b), null), true);
                } else {
                    this.r = ul.F2(ul.P2(fg6.a0(null, null, 2131751205, Integer.valueOf(i3)), -1, 0, new vic(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (yaVar = this.y) == null) {
            return;
        }
        yaVar.h3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.G0);
        getNotificationCenter().b(this, yt7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.d4);
        getContactsController().D(false);
        c51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.G0);
        getNotificationCenter().n(this, yt7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.d4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yic yicVar = this.O;
        yicVar.b = false;
        yicVar.e.add(new vic(this, (byte) 1));
        if (!yicVar.b && !yicVar.c) {
            yicVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(yicVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new yt9(yicVar, (byte) 22));
        }
        this.s = null;
        ya yaVar = this.y;
        if (yaVar != null) {
            yaVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
