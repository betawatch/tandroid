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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends nfc implements as7 {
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
    public bhc e;
    public bhc f;
    public int firstNameRow;
    public bhc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public era x;
    public wa y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final chc O = new chc(this.currentAccount);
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
            return qf6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return qf6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // nfc
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new ysa((byte) 13));
        arrayList.add(cec.v(qf6.M0(2131751181, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(cec.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(cec.k(this.f));
        arrayList.add(cec.C(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(cec.k(this.h));
        arrayList.add(cec.D(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(cec.v(qf6.M0(2131751290, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(cha.i(7, -11154873, -14175180, R.drawable.settings_calls, zzb.k(new StringBuilder("+"), f.phone, fc8.g()), qf6.M0(2131743896, null), null));
        }
        this.usernameRow = arrayList.size();
        if (mhc.p(f) != null) {
            arrayList.add(cha.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + mhc.p(f), qf6.M0(2131743312, null), null));
        } else {
            arrayList.add(cha.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, qf6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(cha.i(9, -14899731, -15431455, R.drawable.filled_birthday, d0(tL_birthday), qf6.M0(2131751760, null), null));
        } else {
            arrayList.add(cha.i(9, -14899731, -15431455, R.drawable.filled_birthday, qf6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = qf6.M0(2131751198, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = qf6.M0(2131751198, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = qf6.M0(2131751199, null);
                    }
                    i2++;
                }
            }
            this.s = pl.F2(pl.P2(M0, -1, 0, new zgc(this, b), null), true);
        }
        arrayList.add(cec.D(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(cha.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, qf6.M0(2131751188, null), null, qf6.M0(2131751193, null)));
        } else {
            arrayList.add(cha.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, qf6.M0(2131751188, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(cha.i(4, -881871, -1940716, R.drawable.filled_premium_hours, qf6.M0(2131751184, null), null, null));
        }
        if (this.N) {
            arrayList.add(cha.i(5, -765355, -2148011, R.drawable.filled_location, qf6.M0(2131751182, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(cha.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, qqb.b(qf6.M0(2131751187, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(mhc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(cha.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, qf6.M0(2131751187, null), sb, null));
        }
        arrayList.add(cec.C(-3, qf6.M0(2131751186, null)));
        boolean z = ygc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = qf6.M0(2131754477, null);
            int i4 = dhc.b;
            cec L = cec.L(dhc.class);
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
                arrayList.add(cec.v(qf6.M0(2131745204, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = aha.b;
                cec L2 = cec.L(aha.class);
                L2.d = i5;
                L2.A = intValue;
                arrayList.add(L2);
            }
            if (ygc.n()) {
                arrayList.add(cec.D(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (ygc.n() ? 5 : 3) - ygc.c());
                arrayList.add(cec.D(TextUtils.concat(max > 0 ? qf6.H(',', "AddAccountInfo1", max).concat(" ") : "", pl.P2(qf6.H(',', "AddAccountInfo2", ygc.n() ? 5 : 3), -1, 0, new zgc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = qf6.M0(2131748486, null);
        int i7 = dhc.b;
        cec L3 = cec.L(dhc.class);
        L3.d = 11;
        L3.k = R.drawable.msg_leave;
        L3.m = M03;
        L3.n = null;
        L3.A = 0;
        L3.s = true;
        arrayList.add(L3);
        arrayList.add(cec.C(-4, null));
    }

    @Override // nfc
    public final CharSequence a0() {
        return qf6.M0(2131751291, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nfc
    public final void b0(cec cecVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (cecVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!ygc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!ygc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new tl6(num.intValue()));
                return;
            } else {
                if (ygc.n()) {
                    return;
                }
                showDialog(new k86(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (cecVar.I(aha.class)) {
            int i3 = cecVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = cecVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = qf6.M0(2131751195, null);
            String M02 = qf6.M0(2131751200, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((ly0) rj.l(parentActivity, M0, M02, tL_birthday, new ahc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).a);
            return;
        }
        if (i4 == 2) {
            this.K = null;
            wa waVar = this.y;
            if (waVar != null) {
                waVar.g3.O(true);
            }
            f0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.L;
            presentFragment(new si2(this.O, chat == null ? 0L : chat.id, new ahc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new vg6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new ty7());
            return;
        }
        if (i4 == 6) {
            presentFragment(new ci2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new u8(3));
        } else if (i4 == 8) {
            presentFragment(new xf1(null));
        } else if (i4 == 11) {
            presentFragment(new wl6(null));
        }
    }

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        bhc bhcVar = new bhc(this, context, qf6.M0(2131751185, null), this.resourceProvider, (byte) 0);
        this.e = bhcVar;
        bhcVar.setDivider(true);
        bhc bhcVar2 = this.e;
        bhcVar2.getClass();
        y82 y82Var = new y82(bhcVar2, (byte) 1);
        bw3 bw3Var = bhcVar2.d;
        bw3Var.setImeOptions(6);
        bw3Var.setOnEditorActionListener(new yy1(y82Var, (byte) 2));
        bhc bhcVar3 = new bhc(this, context, qf6.M0(2131751183, null), this.resourceProvider, (byte) 1);
        this.f = bhcVar3;
        y82 y82Var2 = new y82(bhcVar3, (byte) 1);
        bw3 bw3Var2 = bhcVar3.d;
        bw3Var2.setImeOptions(6);
        bw3Var2.setOnEditorActionListener(new yy1(y82Var2, (byte) 2));
        String M0 = qf6.M0(2131751211, null);
        ah7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        tr trVar = messagesController.n4;
        bhc bhcVar4 = new bhc(this, context, M0, (p ? trVar.v1 : trVar.u1).f(), this.resourceProvider);
        this.h = bhcVar4;
        bhcVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = pl.P2(qf6.M0(2131751210, null), -1, 0, new zgc(this, (byte) 0), null);
        super.createView(context);
        wa waVar = this.a;
        this.y = waVar;
        waVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 25));
        this.x = this.simpleActionBar.B(1, qf6.M0(2131745658, null), null, null);
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == es7.E0) {
            i0();
            return;
        }
        if (i == 2) {
            wa waVar = this.y;
            if (waVar != null) {
                waVar.g3.O(true);
                return;
            }
            return;
        }
        if (i == es7.k0) {
            j0();
            wa waVar2 = this.y;
            if (waVar2 != null) {
                waVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == es7.b4) {
            TL_account.connectedBots connectedbots = x41.a(this.currentAccount).c;
            if (connectedbots == null || (arrayList = connectedbots.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            wa waVar3 = this.y;
            if (waVar3 != null) {
                waVar3.g3.O(true);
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
                zzb.x(null, 2131743517, c41.b0(this), null);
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
            c41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = qf6.M0(2131746568, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131746569, null);
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            showDialog(qdVar);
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
    public final mc9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            wx0.E.a();
            bhc bhcVar = this.e;
            int i = -this.R;
            this.R = i;
            pl.C3(i, bhcVar, null);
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
            es7.f(this.currentAccount).k(es7.j5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = ah7.i1(this.L);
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
            this.getConnectionsManager().sendRequest(tLObject, new ko0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Y1, (Object) iArr, (Object) arrayList, (byte) 7), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().m2(Y1, false);
        userInfoActivity2.getUserConfig().u(true);
        es7.f(userInfoActivity2.currentAccount).k(es7.j0, new Object[0]);
        es7 f2 = es7.f(userInfoActivity2.currentAccount);
        int i6 = ah7.u5;
        f2.k(2, 1);
    }

    public final void i0() {
        lfc lfcVar;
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
        bhc bhcVar = this.e;
        String str = user.first_name;
        this.F = str;
        bhcVar.setText(str);
        bhc bhcVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        bhcVar2.setText(str2);
        bhc bhcVar3 = this.h;
        String str3 = Y1.about;
        this.H = str3;
        bhcVar3.setText(str3);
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
        wa waVar = this.y;
        if (waVar != null && (lfcVar = waVar.g3) != null) {
            lfcVar.O(true);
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
        wa waVar;
        int i = this.n;
        bhc bhcVar = this.h;
        byte b = 0;
        if (bhcVar == null || TextUtils.isEmpty(bhcVar.getText())) {
            this.r = qf6.M0(2131751210, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = qf6.M0(2131748522, null);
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
                        this.r = pl.F2(pl.P2(qf6.M0(2131751207, null), -1, 0, new zgc(this, b), null), true);
                    } else {
                        this.r = pl.F2(pl.P2(qf6.a0(null, null, 2131751206, Integer.valueOf(i2)), -1, 0, new zgc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String j = i3 > 0 ? ep9.j(i3, "+") : "";
                        if (i2 > 0) {
                            if (j.length() > 0) {
                                j = j.concat(", ");
                            }
                            j = j + "-" + i2;
                        }
                        this.r = pl.F2(pl.P2(qf6.a0(null, null, 2131751208, j), -1, 0, new zgc(this, b), null), true);
                    } else {
                        this.r = pl.F2(pl.P2(qf6.M0(2131751209, null), -1, 0, new zgc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = pl.P2(qf6.M0(2131751203, null), -1, 0, new zgc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = pl.F2(pl.P2(qf6.M0(2131751205, null), -1, 0, new zgc(this, b), null), true);
                } else {
                    this.r = pl.F2(pl.P2(qf6.a0(null, null, 2131751204, Integer.valueOf(i3)), -1, 0, new zgc(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (waVar = this.y) == null) {
            return;
        }
        waVar.g3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.E0);
        getNotificationCenter().b(this, es7.k0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.b4);
        getContactsController().D(false);
        x41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.E0);
        getNotificationCenter().n(this, es7.k0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.b4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        chc chcVar = this.O;
        chcVar.b = false;
        chcVar.e.add(new zgc(this, (byte) 1));
        if (!chcVar.b && !chcVar.c) {
            chcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(chcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new iv9(chcVar, (byte) 21));
        }
        this.s = null;
        wa waVar = this.y;
        if (waVar != null) {
            waVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
