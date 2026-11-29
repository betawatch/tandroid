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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends pcc implements kp7 {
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
    public dec e;
    public dec f;
    public int firstNameRow;
    public dec h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public hoa x;
    public wa y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final eec O = new eec(this.currentAccount);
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
            return nd6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return nd6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean e0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new bqa((byte) 13));
        arrayList.add(ebc.u(nd6.M0(2131751157, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(ebc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(ebc.k(this.f));
        arrayList.add(ebc.B(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(ebc.k(this.h));
        arrayList.add(ebc.C(this.r));
        TLRPC.User f = getUserConfig().f();
        bq1.o(2131751266, null, arrayList);
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(iea.i(7, -11154873, -14175180, R.drawable.settings_calls, yqb.k(new StringBuilder("+"), f.phone, o98.f()), nd6.M0(2131743881, null), null));
        }
        this.usernameRow = arrayList.size();
        if (nec.p(f) != null) {
            arrayList.add(iea.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + nec.p(f), nd6.M0(2131743297, null), null));
        } else {
            arrayList.add(iea.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, nd6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(iea.i(9, -14899731, -15431455, R.drawable.filled_birthday, d0(tL_birthday), nd6.M0(2131751736, null), null));
        } else {
            arrayList.add(iea.i(9, -14899731, -15431455, R.drawable.filled_birthday, nd6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = nd6.M0(2131751174, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = nd6.M0(2131751174, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = nd6.M0(2131751175, null);
                    }
                    i2++;
                }
            }
            this.s = hm.D2(hm.N2(M0, -1, 0, new bec(this, b), null), true);
        }
        arrayList.add(ebc.C(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(iea.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, nd6.M0(2131751164, null), null, nd6.M0(2131751169, null)));
        } else {
            arrayList.add(iea.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, nd6.M0(2131751164, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(iea.i(4, -881871, -1940716, R.drawable.filled_premium_hours, nd6.M0(2131751160, null), null, null));
        }
        if (this.N) {
            arrayList.add(iea.i(5, -765355, -2148011, R.drawable.filled_location, nd6.M0(2131751158, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(iea.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, tnb.b(nd6.M0(2131751163, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (Y1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(nec.r(Y1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(iea.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, nd6.M0(2131751163, null), sb, null));
        }
        arrayList.add(ebc.B(-3, nd6.M0(2131751162, null)));
        boolean z = aec.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = nd6.M0(2131754477, null);
            int i4 = fec.b;
            ebc K = ebc.K(fec.class);
            K.d = 10;
            K.k = R.drawable.outline_add_account;
            K.m = M02;
            K.n = null;
            K.A = 0;
            K.r = true;
            arrayList.add(K);
        }
        if (!arrayList2.isEmpty()) {
            if (!z) {
                bq1.o(2131745188, null, arrayList);
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = gea.b;
                ebc K2 = ebc.K(gea.class);
                K2.d = i5;
                K2.A = intValue;
                arrayList.add(K2);
            }
            if (aec.n()) {
                arrayList.add(ebc.C(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (aec.n() ? 5 : 3) - aec.c());
                arrayList.add(ebc.C(TextUtils.concat(max > 0 ? nd6.H(',', "AddAccountInfo1", max).concat(" ") : "", hm.N2(nd6.H(',', "AddAccountInfo2", aec.n() ? 5 : 3), -1, 0, new bec(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = nd6.M0(2131748465, null);
        int i7 = fec.b;
        ebc K3 = ebc.K(fec.class);
        K3.d = 11;
        K3.k = R.drawable.msg_leave;
        K3.m = M03;
        K3.n = null;
        K3.A = 0;
        K3.s = true;
        arrayList.add(K3);
        arrayList.add(ebc.B(-4, null));
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131751267, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (ebcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!aec.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!aec.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new rj6(num.intValue()));
                return;
            } else {
                if (aec.n()) {
                    return;
                }
                showDialog(new j66(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (ebcVar.H(gea.class)) {
            int i3 = ebcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = ebcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = nd6.M0(2131751171, null);
            String M02 = nd6.M0(2131751176, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((my0) jk.l(parentActivity, M0, M02, tL_birthday, new cec(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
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
            presentFragment(new ji2(this.O, chat == null ? 0L : chat.id, new cec(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new se6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new aw7());
            return;
        }
        if (i4 == 6) {
            presentFragment(new sh2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new u8(3));
        } else if (i4 == 8) {
            presentFragment(new vf1(null));
        } else if (i4 == 11) {
            presentFragment(new uj6(null));
        }
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        dec decVar = new dec(this, context, nd6.M0(2131751161, null), this.resourceProvider, (byte) 0);
        this.e = decVar;
        decVar.setDivider(true);
        dec decVar2 = this.e;
        decVar2.getClass();
        decVar2.d(new l82(decVar2, (byte) 1));
        dec decVar3 = new dec(this, context, nd6.M0(2131751159, null), this.resourceProvider, (byte) 1);
        this.f = decVar3;
        decVar3.d(new l82(decVar3, (byte) 1));
        String M0 = nd6.M0(2131751187, null);
        ye7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.m4;
        dec decVar4 = new dec(this, context, M0, (p ? gsVar.t1 : gsVar.s1).f(), this.resourceProvider);
        this.h = decVar4;
        decVar4.setShowLimitWhenEmpty(true);
        j0();
        this.r = hm.N2(nd6.M0(2131751186, null), -1, 0, new bec(this, (byte) 0), null);
        super.createView(context);
        wa waVar = this.a;
        this.y = waVar;
        waVar.t1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 26));
        this.x = this.simpleActionBar.u(nd6.M0(2131745642, null));
        f0(false);
        i0();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == op7.E0) {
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
        if (i == op7.k0) {
            j0();
            wa waVar2 = this.y;
            if (waVar2 != null) {
                waVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == op7.c4) {
            TL_account.connectedBots connectedbots = y41.a(this.currentAccount).c;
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
                yqb.x(null, 2131743502, d41.b0(this), null);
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
            d41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = nd6.M0(2131746549, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746550, null);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            showDialog(ieVar);
        }
        if (z) {
            int i2 = userFull.flags;
            if (tL_birthday != null) {
                userFull.flags = i2 | 32;
            } else {
                userFull.flags = i2 & (-33);
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().l2(userFull, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            xx0.E.a();
            dec decVar = this.e;
            int i = -this.R;
            this.R = i;
            hm.A3(i, decVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (f == null || Z1 == null) {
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
            Z1.about = charSequence3;
            updateprofile.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = Z1.flags;
            Z1.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(updateprofile);
        }
        TL_account.TL_birthday tL_birthday = Z1.birthday;
        if (!e0(this.I, this.K)) {
            TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.K;
            int i3 = Z1.flags2;
            if (tL_birthday2 != null) {
                Z1.flags2 = i3 | 32;
                Z1.birthday = tL_birthday2;
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
            } else {
                Z1.flags2 = i3 & (-33);
                Z1.birthday = null;
            }
            arrayList.add(updatebirthday);
            getMessagesController().k2();
            op7.f(this.currentAccount).k(op7.j5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = ye7.j1(this.L);
            TLRPC.Chat chat2 = this.L;
            int i4 = Z1.flags;
            if (chat2 != null) {
                Z1.flags = i4 | 64;
                long j2 = Z1.personal_channel_id;
                long j3 = chat2.id;
                if (j2 != j3) {
                    Z1.personal_channel_message = 0;
                }
                Z1.personal_channel_id = j3;
            } else {
                Z1.flags = i4 & (-65);
                Z1.personal_channel_message = 0;
                Z1.personal_channel_id = 0L;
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
            this.getConnectionsManager().sendRequest(tLObject, new mo0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Z1, (Object) iArr, (Object) arrayList, (byte) 6), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().l2(Z1, false);
        userInfoActivity2.getUserConfig().u(true);
        op7.f(userInfoActivity2.currentAccount).k(op7.j0, new Object[0]);
        op7 f2 = op7.f(userInfoActivity2.currentAccount);
        int i6 = ye7.t5;
        f2.k(2, 1);
    }

    public final void i0() {
        ncc nccVar;
        if (this.P) {
            return;
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 == null) {
            getMessagesController().p3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.User user = Z1.user;
        if (user == null) {
            user = getUserConfig().f();
        }
        if (user == null) {
            return;
        }
        dec decVar = this.e;
        String str = user.first_name;
        this.F = str;
        decVar.setText(str);
        dec decVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        decVar2.setText(str2);
        dec decVar3 = this.h;
        String str3 = Z1.about;
        this.H = str3;
        decVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = Z1.birthday;
        this.I = tL_birthday;
        this.K = tL_birthday;
        if ((Z1.flags2 & 64) != 0) {
            this.J = Z1.personal_channel_id;
            this.L = getMessagesController().N0(Long.valueOf(this.J));
        } else {
            this.J = 0L;
            this.L = null;
        }
        this.M = Z1.business_work_hours != null;
        this.N = Z1.business_location != null;
        f0(true);
        wa waVar = this.y;
        if (waVar != null && (nccVar = waVar.g3) != null) {
            nccVar.O(true);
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
        dec decVar = this.h;
        byte b = 0;
        if (decVar == null || TextUtils.isEmpty(decVar.getText())) {
            this.r = nd6.M0(2131751186, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = nd6.M0(2131748501, null);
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
                            TLRPC.Chat N0 = getMessagesController().N0(tL_privacyValueAllowChatParticipants.chats.get(i5));
                            if (N0 != null) {
                                i3 = Math.max(0, N0.participants_count - 1) + i3;
                            }
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                        int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            TLRPC.Chat N02 = getMessagesController().N0(tL_privacyValueDisallowChatParticipants.chats.get(i6));
                            if (N02 != null) {
                                i2 = Math.max(0, N02.participants_count - 1) + i2;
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
                        this.r = hm.D2(hm.N2(nd6.M0(2131751183, null), -1, 0, new bec(this, b), null), true);
                    } else {
                        this.r = hm.D2(hm.N2(nd6.a0(null, null, 2131751182, Integer.valueOf(i2)), -1, 0, new bec(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String k = i3 > 0 ? mk9.k(i3, "+") : "";
                        if (i2 > 0) {
                            if (k.length() > 0) {
                                k = k.concat(", ");
                            }
                            k = k + "-" + i2;
                        }
                        this.r = hm.D2(hm.N2(nd6.a0(null, null, 2131751184, k), -1, 0, new bec(this, b), null), true);
                    } else {
                        this.r = hm.D2(hm.N2(nd6.M0(2131751185, null), -1, 0, new bec(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = hm.N2(nd6.M0(2131751179, null), -1, 0, new bec(this, b), null);
                } else if (i3 <= 0) {
                    this.r = hm.D2(hm.N2(nd6.M0(2131751181, null), -1, 0, new bec(this, b), null), true);
                } else {
                    this.r = hm.D2(hm.N2(nd6.a0(null, null, 2131751180, Integer.valueOf(i3)), -1, 0, new bec(this, b), null), true);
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
        getNotificationCenter().b(this, op7.E0);
        getNotificationCenter().b(this, op7.k0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.c4);
        getContactsController().D(false);
        y41.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.E0);
        getNotificationCenter().n(this, op7.k0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.c4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        eec eecVar = this.O;
        eecVar.b = false;
        eecVar.e.add(new bec(this, (byte) 1));
        if (!eecVar.b && !eecVar.c) {
            eecVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(eecVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new qs9(eecVar, (byte) 21));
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
