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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends dic implements zu7 {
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
    public qjc e;
    public qjc f;
    public int firstNameRow;
    public qjc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public aua x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final sjc O = new sjc(this.currentAccount);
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
            return kh6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return kh6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (njc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new hma((byte) 16));
        arrayList.add(sgc.v(kh6.M0(2131751182, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(sgc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(sgc.k(this.f));
        arrayList.add(sgc.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(sgc.k(this.h));
        arrayList.add(sgc.D(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(sgc.v(kh6.M0(2131751291, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(pja.i(7, -11154873, -14175180, R.drawable.settings_calls, kwb.k(new StringBuilder("+"), f.phone, ze8.g()), kh6.M0(2131743846, null), null));
        }
        this.usernameRow = arrayList.size();
        if (bkc.p(f) != null) {
            arrayList.add(pja.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + bkc.p(f), kh6.M0(2131743262, null), null));
        } else {
            arrayList.add(pja.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, kh6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(pja.i(9, -14899731, -15431455, R.drawable.filled_birthday, d0(tL_birthday), kh6.M0(2131751761, null), null));
        } else {
            arrayList.add(pja.i(9, -14899731, -15431455, R.drawable.filled_birthday, kh6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = kh6.M0(2131751199, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = kh6.M0(2131751199, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = kh6.M0(2131751200, null);
                    }
                    i2++;
                }
            }
            this.s = bm.G2(bm.Q2(M0, -1, 0, new ojc(this, b), null), true);
        }
        arrayList.add(sgc.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(pja.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, kh6.M0(2131751189, null), null, kh6.M0(2131751194, null)));
        } else {
            arrayList.add(pja.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, kh6.M0(2131751189, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(pja.i(4, -881871, -1940716, R.drawable.filled_premium_hours, kh6.M0(2131751185, null), null, null));
        }
        if (this.N) {
            arrayList.add(pja.i(5, -765355, -2148011, R.drawable.filled_location, kh6.M0(2131751183, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(pja.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, gtb.b(kh6.M0(2131751188, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(bkc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(pja.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, kh6.M0(2131751188, null), sb, null));
        }
        arrayList.add(sgc.C(-3, kh6.M0(2131751187, null)));
        boolean z = njc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = kh6.M0(2131754477, null);
            int i4 = tjc.b;
            sgc L = sgc.L(tjc.class);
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
                arrayList.add(sgc.v(kh6.M0(2131745156, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = nja.b;
                sgc L2 = sgc.L(nja.class);
                L2.d = i5;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (njc.n()) {
                arrayList.add(sgc.D(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (njc.n() ? 5 : 3) - njc.c());
                arrayList.add(sgc.D(TextUtils.concat(max > 0 ? kh6.H(',', "AddAccountInfo1", max).concat(" ") : "", bm.Q2(kh6.H(',', "AddAccountInfo2", njc.n() ? 5 : 3), -1, 0, new ojc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = kh6.M0(2131748478, null);
        int i7 = tjc.b;
        sgc L3 = sgc.L(tjc.class);
        L3.d = 11;
        L3.k = R.drawable.msg_leave;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(sgc.C(-4, null));
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131751292, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dic
    public final void b0(sgc sgcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (sgcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!njc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!njc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new nn6(num.intValue()));
                return;
            } else {
                if (njc.n()) {
                    return;
                }
                showDialog(new fa6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (sgcVar.I(nja.class)) {
            int i3 = sgcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = sgcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = kh6.M0(2131751196, null);
            String M02 = kh6.M0(2131751201, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((vy0) dk.l(parentActivity, M0, M02, tL_birthday, new pjc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).a);
            return;
        }
        if (i4 == 2) {
            this.K = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
            f0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.L;
            presentFragment(new aj2(this.O, chat == null ? 0L : chat.id, new pjc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new pi6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new n18());
            return;
        }
        if (i4 == 6) {
            presentFragment(new ki2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new w8(3));
        } else if (i4 == 8) {
            presentFragment(new gg1(null));
        } else if (i4 == 11) {
            presentFragment(new rn6(null));
        }
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        qjc qjcVar = new qjc(this, context, kh6.M0(2131751186, null), this.resourceProvider, (byte) 0);
        this.e = qjcVar;
        qjcVar.setDivider(true);
        qjc qjcVar2 = this.e;
        qjcVar2.getClass();
        g92 g92Var = new g92(qjcVar2, (byte) 1);
        kw3 kw3Var = qjcVar2.d;
        kw3Var.setImeOptions(6);
        kw3Var.setOnEditorActionListener(new gz1(g92Var, (byte) 2));
        qjc qjcVar3 = new qjc(this, context, kh6.M0(2131751184, null), this.resourceProvider, (byte) 1);
        this.f = qjcVar3;
        g92 g92Var2 = new g92(qjcVar3, (byte) 1);
        kw3 kw3Var2 = qjcVar3.d;
        kw3Var2.setImeOptions(6);
        kw3Var2.setOnEditorActionListener(new gz1(g92Var2, (byte) 2));
        String M0 = kh6.M0(2131751212, null);
        xi7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        fs fsVar = messagesController.n4;
        qjc qjcVar4 = new qjc(this, context, M0, (p ? fsVar.w1 : fsVar.v1).f(), this.resourceProvider);
        this.h = qjcVar4;
        qjcVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = bm.Q2(kh6.M0(2131751211, null), -1, 0, new ojc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == dv7.G0) {
            i0();
            return;
        }
        if (i == 2) {
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.h3.O(true);
                return;
            }
            return;
        }
        if (i == dv7.m0) {
            j0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.h3.O(true);
                return;
            }
            return;
        }
        if (i == dv7.d4) {
            TL_account.connectedBots connectedbots = h51.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            za zaVar3 = this.y;
            if (zaVar3 != null) {
                zaVar3.h3.O(true);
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
                kwb.x(null, 2131743467, m41.b0(this), null);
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
            m41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = kh6.M0(2131746520, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131746521, null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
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
            getMessagesStorage().m2(userFull, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            gy0.E.a();
            qjc qjcVar = this.e;
            int i = -this.R;
            this.R = i;
            bm.D3(i, qjcVar, null);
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
            dv7.f(this.currentAccount).k(dv7.l5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = xi7.i1(this.L);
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
            this.getConnectionsManager().sendRequest(tLObject, new uo0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Y1, (Object) iArr, (Object) arrayList, (byte) 7), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().m2(Y1, false);
        userInfoActivity2.getUserConfig().u(true);
        dv7.f(userInfoActivity2.currentAccount).k(dv7.l0, new Object[0]);
        dv7 f2 = dv7.f(userInfoActivity2.currentAccount);
        int i6 = xi7.w5;
        f2.k(2, 1);
    }

    public final void i0() {
        bic bicVar;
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
        qjc qjcVar = this.e;
        String str = user.first_name;
        this.F = str;
        qjcVar.setText(str);
        qjc qjcVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        qjcVar2.setText(str2);
        qjc qjcVar3 = this.h;
        String str3 = Y1.about;
        this.H = str3;
        qjcVar3.setText(str3);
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
        za zaVar = this.y;
        if (zaVar != null && (bicVar = zaVar.h3) != null) {
            bicVar.O(true);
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
        qjc qjcVar = this.h;
        byte b = 0;
        if (qjcVar == null || TextUtils.isEmpty(qjcVar.getText())) {
            this.r = kh6.M0(2131751211, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = kh6.M0(2131748514, null);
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
                        this.r = bm.G2(bm.Q2(kh6.M0(2131751208, null), -1, 0, new ojc(this, b), null), true);
                    } else {
                        this.r = bm.G2(bm.Q2(kh6.a0(null, null, 2131751207, Integer.valueOf(i2)), -1, 0, new ojc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String k = i3 > 0 ? op9.k(i3, "+") : "";
                        if (i2 > 0) {
                            if (k.length() > 0) {
                                k = k.concat(", ");
                            }
                            k = k + "-" + i2;
                        }
                        this.r = bm.G2(bm.Q2(kh6.a0(null, null, 2131751209, k), -1, 0, new ojc(this, b), null), true);
                    } else {
                        this.r = bm.G2(bm.Q2(kh6.M0(2131751210, null), -1, 0, new ojc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = bm.Q2(kh6.M0(2131751204, null), -1, 0, new ojc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = bm.G2(bm.Q2(kh6.M0(2131751206, null), -1, 0, new ojc(this, b), null), true);
                } else {
                    this.r = bm.G2(bm.Q2(kh6.a0(null, null, 2131751205, Integer.valueOf(i3)), -1, 0, new ojc(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (zaVar = this.y) == null) {
            return;
        }
        zaVar.h3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.G0);
        getNotificationCenter().b(this, dv7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.d4);
        getContactsController().D(false);
        h51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        getNotificationCenter().n(this, dv7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.d4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sjc sjcVar = this.O;
        sjcVar.b = false;
        sjcVar.e.add(new ojc(this, (byte) 1));
        if (!sjcVar.b && !sjcVar.c) {
            sjcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(sjcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new uu9(sjcVar, (byte) 22));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
