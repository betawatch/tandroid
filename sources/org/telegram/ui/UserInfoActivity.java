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
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_account_updatePersonalChannel;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends lmc implements tw7 {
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
    public coc e;
    public coc f;
    public int firstNameRow;
    public coc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public gxa x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final doc O = new doc(this.currentAccount);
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
            return wi6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return wi6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (znc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new jla((byte) 20));
        arrayList.add(ykc.v(wi6.M0(2131751180, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(ykc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(ykc.k(this.f));
        arrayList.add(ykc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(ykc.k(this.h));
        arrayList.add(ykc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(ykc.v(wi6.M0(2131751289, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(xma.i(7, -11154873, -14175180, R.drawable.settings_calls, m0c.k(new StringBuilder("+"), f.phone, mh8.g()), wi6.M0(2131743737, null), null));
        }
        this.usernameRow = arrayList.size();
        if (moc.p(f) != null) {
            arrayList.add(xma.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + moc.p(f), wi6.M0(2131743151, null), null));
        } else {
            arrayList.add(xma.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, wi6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(xma.i(9, -14899731, -15431455, R.drawable.filled_birthday, d0(tL_birthday), wi6.M0(2131751759, null), null));
        } else {
            arrayList.add(xma.i(9, -14899731, -15431455, R.drawable.filled_birthday, wi6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = wi6.M0(2131751197, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = wi6.M0(2131751197, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = wi6.M0(2131751198, null);
                    }
                    i2++;
                }
            }
            this.s = bm.H2(bm.R2(M0, -1, 0, new aoc(this, b), null), true);
        }
        arrayList.add(ykc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(xma.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, wi6.M0(2131751187, null), null, wi6.M0(2131751192, null)));
        } else {
            arrayList.add(xma.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, wi6.M0(2131751187, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(xma.i(4, -881871, -1940716, R.drawable.filled_premium_hours, wi6.M0(2131751183, null), null, null));
        }
        if (this.N) {
            arrayList.add(xma.i(5, -765355, -2148011, R.drawable.filled_location, wi6.M0(2131751181, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(xma.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, gxb.b(wi6.M0(2131751186, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (Z1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(moc.r(Z1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(xma.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, wi6.M0(2131751186, null), sb, null));
        }
        arrayList.add(ykc.D(-3, wi6.M0(2131751185, null)));
        boolean z = znc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = wi6.M0(2131754477, null);
            int i4 = eoc.b;
            ykc M = ykc.M(eoc.class);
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
                arrayList.add(ykc.v(wi6.M0(2131745076, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = vma.b;
                ykc M2 = ykc.M(vma.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (znc.n()) {
                arrayList.add(ykc.E(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (znc.n() ? 5 : 3) - znc.c());
                arrayList.add(ykc.E(TextUtils.concat(max > 0 ? wi6.H(',', "AddAccountInfo1", max).concat(" ") : "", bm.R2(wi6.H(',', "AddAccountInfo2", znc.n() ? 5 : 3), -1, 0, new aoc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = wi6.M0(2131748412, null);
        int i7 = eoc.b;
        ykc M3 = ykc.M(eoc.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(ykc.D(-4, null));
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131751290, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (ykcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!znc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!znc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new cp6(num.intValue()));
                return;
            } else {
                if (znc.n()) {
                    return;
                }
                showDialog(new qb6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (ykcVar.J(vma.class)) {
            int i3 = ykcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = ykcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = wi6.M0(2131751194, null);
            String M02 = wi6.M0(2131751199, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((ry0) dk.l(parentActivity, M0, M02, tL_birthday, new boc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.K = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.g3.O(true);
            }
            f0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.L;
            presentFragment(new mj2(this.O, chat == null ? 0L : chat.id, new boc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new bk6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new y38());
            return;
        }
        if (i4 == 6) {
            presentFragment(new wi2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new fg1(null));
        } else if (i4 == 11) {
            presentFragment(new fp6(null));
        }
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        coc cocVar = new coc(this, context, wi6.M0(2131751184, null), this.resourceProvider, (byte) 0);
        this.e = cocVar;
        cocVar.setDivider(true);
        coc cocVar2 = this.e;
        cocVar2.getClass();
        cocVar2.d(new z82(cocVar2, (byte) 1));
        coc cocVar3 = new coc(this, context, wi6.M0(2131751182, null), this.resourceProvider, (byte) 1);
        this.f = cocVar3;
        cocVar3.d(new z82(cocVar3, (byte) 1));
        String M0 = wi6.M0(2131751210, null);
        pk7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.n4;
        coc cocVar4 = new coc(this, context, M0, (p ? gsVar.A1 : gsVar.z1).f(), this.resourceProvider);
        this.h = cocVar4;
        cocVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = bm.R2(wi6.M0(2131751209, null), -1, 0, new aoc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 27));
        this.x = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == xw7.G0) {
            i0();
            return;
        }
        if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.g3.O(true);
                return;
            }
            return;
        }
        if (i == xw7.m0) {
            j0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == xw7.g4) {
            TL_account.connectedBots connectedbots = e51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.g3.O(true);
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

    public final void g0(TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                m0c.x(null, 2131743356, j41.b0(this), null);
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
        boolean z = tLMethod instanceof TLMethod_account_updateBirthday;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            j41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = wi6.M0(2131746446, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131746447, null);
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            showDialog(deVar);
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

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            cy0.E.a();
            coc cocVar = this.e;
            int i = -this.R;
            this.R = i;
            bm.E3(i, cocVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (f == null || a2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.F, this.e.getText().toString()) || !TextUtils.equals(this.G, this.f.getText().toString()) || !TextUtils.equals(this.H, this.h.getText().toString()))) {
            TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            tLMethod_account_updateProfile.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            tLMethod_account_updateProfile.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            a2.about = charSequence3;
            tLMethod_account_updateProfile.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = a2.flags;
            a2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(tLMethod_account_updateProfile);
        }
        TL_account.TL_birthday tL_birthday = a2.birthday;
        if (!e0(this.I, this.K)) {
            TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.K;
            int i3 = a2.flags2;
            if (tL_birthday2 != null) {
                a2.flags2 = i3 | 32;
                a2.birthday = tL_birthday2;
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
            } else {
                a2.flags2 = i3 & (-33);
                a2.birthday = null;
            }
            arrayList.add(tLMethod_account_updateBirthday);
            getMessagesController().l2();
            xw7.f(this.currentAccount).k(xw7.o5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
            tLMethod_account_updatePersonalChannel.channel = pk7.i1(this.L);
            TLRPC.Chat chat2 = this.L;
            int i4 = a2.flags;
            if (chat2 != null) {
                a2.flags = i4 | 64;
                long j2 = a2.personal_channel_id;
                long j3 = chat2.id;
                if (j2 != j3) {
                    a2.personal_channel_message = 0;
                }
                a2.personal_channel_id = j3;
            } else {
                a2.flags = i4 & (-65);
                a2.personal_channel_message = 0;
                a2.personal_channel_id = 0L;
            }
            arrayList.add(tLMethod_account_updatePersonalChannel);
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
            this.getConnectionsManager().sendRequest(tLMethod, new to0((Object) userInfoActivity, (Object) tLMethod, (Object) tL_birthday, (Object) a2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().p2(a2, false);
        userInfoActivity2.getUserConfig().u(true);
        xw7.f(userInfoActivity2.currentAccount).k(xw7.l0, new Object[0]);
        xw7 f2 = xw7.f(userInfoActivity2.currentAccount);
        int i6 = pk7.w5;
        f2.k(2, 1);
    }

    public final void i0() {
        jmc jmcVar;
        if (this.P) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.User user = a2.user;
        if (user == null) {
            user = getUserConfig().f();
        }
        if (user == null) {
            return;
        }
        coc cocVar = this.e;
        String str = user.first_name;
        this.F = str;
        cocVar.setText(str);
        coc cocVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        cocVar2.setText(str2);
        coc cocVar3 = this.h;
        String str3 = a2.about;
        this.H = str3;
        cocVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = a2.birthday;
        this.I = tL_birthday;
        this.K = tL_birthday;
        if ((a2.flags2 & 64) != 0) {
            this.J = a2.personal_channel_id;
            this.L = getMessagesController().M0(Long.valueOf(this.J));
        } else {
            this.J = 0L;
            this.L = null;
        }
        this.M = a2.business_work_hours != null;
        this.N = a2.business_location != null;
        f0(true);
        za zaVar = this.y;
        if (zaVar != null && (jmcVar = zaVar.g3) != null) {
            jmcVar.O(true);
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
        za zaVar;
        int i = this.n;
        coc cocVar = this.h;
        byte b = 0;
        if (cocVar == null || TextUtils.isEmpty(cocVar.getText())) {
            this.r = wi6.M0(2131751209, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = wi6.M0(2131748448, null);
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
                        this.r = bm.H2(bm.R2(wi6.M0(2131751206, null), -1, 0, new aoc(this, b), null), true);
                    } else {
                        this.r = bm.H2(bm.R2(wi6.a0(null, null, 2131751205, Integer.valueOf(i2)), -1, 0, new aoc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String k = i3 > 0 ? nu9.k(i3, "+") : "";
                        if (i2 > 0) {
                            if (k.length() > 0) {
                                k = k.concat(", ");
                            }
                            k = k + "-" + i2;
                        }
                        this.r = bm.H2(bm.R2(wi6.a0(null, null, 2131751207, k), -1, 0, new aoc(this, b), null), true);
                    } else {
                        this.r = bm.H2(bm.R2(wi6.M0(2131751208, null), -1, 0, new aoc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = bm.R2(wi6.M0(2131751202, null), -1, 0, new aoc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = bm.H2(bm.R2(wi6.M0(2131751204, null), -1, 0, new aoc(this, b), null), true);
                } else {
                    this.r = bm.H2(bm.R2(wi6.a0(null, null, 2131751203, Integer.valueOf(i3)), -1, 0, new aoc(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (zaVar = this.y) == null) {
            return;
        }
        zaVar.g3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.G0);
        getNotificationCenter().b(this, xw7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.g4);
        getContactsController().D(false);
        e51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        getNotificationCenter().n(this, xw7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.g4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        doc docVar = this.O;
        docVar.b = false;
        docVar.e.add(new aoc(this, (byte) 1));
        if (!docVar.b && !docVar.c) {
            docVar.c = true;
            TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
            tLMethod_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(docVar.a).sendRequest(tLMethod_channels_getAdminedPublicChannels, new mca(docVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
