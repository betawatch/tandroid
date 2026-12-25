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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class UserInfoActivity extends ltc implements r28 {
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
    public bvc e;
    public bvc f;
    public int firstNameRow;
    public bvc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public y3b x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final cvc R = new cvc(this.currentAccount);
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
            return uo6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return uo6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        bvc bvcVar = new bvc(this, context, uo6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = bvcVar;
        bvcVar.setDivider(true);
        bvc bvcVar2 = this.e;
        bvcVar2.getClass();
        bvcVar2.d(new cb2(bvcVar2, (byte) 1));
        bvc bvcVar3 = new bvc(this, context, uo6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = bvcVar3;
        bvcVar3.d(new cb2(bvcVar3, (byte) 1));
        String M0 = uo6.M0(2131751177, null);
        cq7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ht htVar = messagesController.r4;
        bvc bvcVar4 = new bvc(this, context, M0, (p ? htVar.A1 : htVar.z1).f(), this.resourceProvider);
        this.h = bvcVar4;
        bvcVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = cn.R2(uo6.M0(2131751176, null), -1, 0, new zuc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 26));
        this.x = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == v28.G0) {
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
        if (i == v28.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == v28.h4) {
            TL_account.connectedBots connectedbots = w61.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.j3.O(true);
            }
        }
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (yuc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new zea((byte) 22));
        arrayList.add(yrc.v(uo6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(yrc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(yrc.k(this.f));
        arrayList.add(yrc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(yrc.k(this.h));
        arrayList.add(yrc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(yrc.v(uo6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(nta.i(7, -11154873, -14175180, R.drawable.settings_calls, bxb.k(new StringBuilder("+"), f.phone, an8.g()), uo6.M0(2131743709, null), null));
        }
        this.usernameRow = arrayList.size();
        if (lvc.p(f) != null) {
            arrayList.add(nta.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + lvc.p(f), uo6.M0(2131743123, null), null));
        } else {
            arrayList.add(nta.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, uo6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(nta.i(9, -14899731, -15431455, R.drawable.filled_birthday, k0(tL_birthday), uo6.M0(2131751726, null), null));
        } else {
            arrayList.add(nta.i(9, -14899731, -15431455, R.drawable.filled_birthday, uo6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = uo6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = uo6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = uo6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = cn.H2(cn.R2(M0, -1, 0, new zuc(this, b), null), true);
        }
        arrayList.add(yrc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(nta.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, uo6.M0(2131751154, null), null, uo6.M0(2131751159, null)));
        } else {
            arrayList.add(nta.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, uo6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(nta.i(4, -881871, -1940716, R.drawable.filled_premium_hours, uo6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(nta.i(5, -765355, -2148011, R.drawable.filled_location, uo6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(nta.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, w3c.b(uo6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(lvc.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(nta.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, uo6.M0(2131751153, null), sb, null));
        }
        arrayList.add(yrc.D(-3, uo6.M0(2131751152, null)));
        boolean z = yuc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = uo6.M0(2131754477, null);
            int i4 = dvc.b;
            yrc M = yrc.M(dvc.class);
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
                arrayList.add(yrc.v(uo6.M0(2131745048, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = lta.b;
                yrc M2 = yrc.M(lta.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (yuc.n()) {
                arrayList.add(yrc.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (yuc.n() ? 5 : 3) - yuc.c());
                arrayList.add(yrc.E(TextUtils.concat(max > 0 ? uo6.H(',', "AddAccountInfo1", max).concat(" ") : "", cn.R2(uo6.H(',', "AddAccountInfo2", yuc.n() ? 5 : 3), -1, 0, new zuc(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = uo6.M0(2131748382, null);
        int i7 = dvc.b;
        yrc M3 = yrc.M(dvc.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(yrc.D(-4, null));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131751257, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (yrcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!yuc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!yuc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new bv6(num.intValue()));
                return;
            } else {
                if (yuc.n()) {
                    return;
                }
                showDialog(new ph6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (yrcVar.J(lta.class)) {
            int i3 = yrcVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = yrcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = uo6.M0(2131751161, null);
            String M02 = uo6.M0(2131751166, null);
            TL_account.TL_birthday tL_birthday = this.N;
            showDialog((h01) el.l(parentActivity, M0, M02, tL_birthday, new avc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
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
            TLRPC.Chat chat = this.O;
            presentFragment(new ql2(this.R, chat == null ? 0L : chat.id, new avc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new aq6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new o98());
            return;
        }
        if (i4 == 6) {
            presentFragment(new bl2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new yh1(null));
        } else if (i4 == 11) {
            presentFragment(new ev6(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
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

    public final void n0(TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                bxb.v(null, 2131743328, b61.b0(this), null);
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
        boolean z = tLMethod instanceof TLMethod_account_updateBirthday;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            b61.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = uo6.M0(2131746418, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131746419, null);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            showDialog(efVar);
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
            sz0.H.a();
            bvc bvcVar = this.e;
            int i = -this.U;
            this.U = i;
            cn.E3(i, bvcVar, null);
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
            TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            tLMethod_account_updateProfile.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            tLMethod_account_updateProfile.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            tLMethod_account_updateProfile.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(tLMethod_account_updateProfile);
        }
        TL_account.TL_birthday tL_birthday = c2.birthday;
        if (!l0(this.L, this.N)) {
            TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.N;
            int i3 = c2.flags2;
            if (tL_birthday2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = tL_birthday2;
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(tLMethod_account_updateBirthday);
            getMessagesController().n2();
            v28.f(this.currentAccount).k(v28.p5, new Object[0]);
        }
        long j = this.M;
        TLRPC.Chat chat = this.O;
        if (j != (chat != null ? chat.id : 0L)) {
            TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
            tLMethod_account_updatePersonalChannel.channel = cq7.k1(this.O);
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
            this.getConnectionsManager().sendRequest(tLMethod, new kq0((Object) userInfoActivity, (Object) tLMethod, (Object) tL_birthday, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().p2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        v28.f(userInfoActivity2.currentAccount).k(v28.l0, new Object[0]);
        v28 f2 = v28.f(userInfoActivity2.currentAccount);
        int i6 = cq7.A5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.G0);
        getNotificationCenter().b(this, v28.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.h4);
        getContactsController().D(false);
        w61.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        getNotificationCenter().n(this, v28.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        o0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cvc cvcVar = this.R;
        cvcVar.b = false;
        cvcVar.e.add(new zuc(this, (byte) 1));
        if (!cvcVar.b && !cvcVar.c) {
            cvcVar.c = true;
            TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
            tLMethod_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(cvcVar.a).sendRequest(tLMethod_channels_getAdminedPublicChannels, new aja(cvcVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        jtc jtcVar;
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
        bvc bvcVar = this.e;
        String str = user.first_name;
        this.I = str;
        bvcVar.setText(str);
        bvc bvcVar2 = this.f;
        String str2 = user.last_name;
        this.J = str2;
        bvcVar2.setText(str2);
        bvc bvcVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        bvcVar3.setText(str3);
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
        m0(true);
        za zaVar = this.y;
        if (zaVar != null && (jtcVar = zaVar.j3) != null) {
            jtcVar.O(true);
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
        bvc bvcVar = this.h;
        byte b = 0;
        if (bvcVar == null || TextUtils.isEmpty(bvcVar.getText())) {
            this.r = uo6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = uo6.M0(2131748418, null);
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
                        this.r = cn.H2(cn.R2(uo6.M0(2131751173, null), -1, 0, new zuc(this, b), null), true);
                    } else {
                        this.r = cn.H2(cn.R2(uo6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new zuc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String i8 = i3 > 0 ? bxb.i(i3, "+") : "";
                        if (i2 > 0) {
                            if (i8.length() > 0) {
                                i8 = i8.concat(", ");
                            }
                            i8 = i8 + "-" + i2;
                        }
                        this.r = cn.H2(cn.R2(uo6.a0(null, null, 2131751174, i8), -1, 0, new zuc(this, b), null), true);
                    } else {
                        this.r = cn.H2(cn.R2(uo6.M0(2131751175, null), -1, 0, new zuc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = cn.R2(uo6.M0(2131751169, null), -1, 0, new zuc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = cn.H2(cn.R2(uo6.M0(2131751171, null), -1, 0, new zuc(this, b), null), true);
                } else {
                    this.r = cn.H2(cn.R2(uo6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new zuc(this, b), null), true);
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
