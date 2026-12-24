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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends uuc implements f38 {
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
    public kwc e;
    public kwc f;
    public int firstNameRow;
    public kwc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public y4b x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final lwc R = new lwc(this.currentAccount);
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
            return xo6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return xo6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean l0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // uuc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        kwc kwcVar = new kwc(this, context, xo6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = kwcVar;
        kwcVar.setDivider(true);
        kwc kwcVar2 = this.e;
        kwcVar2.getClass();
        kwcVar2.d(new eb2(kwcVar2, (byte) 1));
        kwc kwcVar3 = new kwc(this, context, xo6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = kwcVar3;
        kwcVar3.d(new eb2(kwcVar3, (byte) 1));
        String M0 = xo6.M0(2131751177, null);
        pq7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ht htVar = messagesController.r4;
        kwc kwcVar4 = new kwc(this, context, M0, (p ? htVar.A1 : htVar.z1).f(), this.resourceProvider);
        this.h = kwcVar4;
        kwcVar4.setShowLimitWhenEmpty(true);
        q0();
        this.r = cn.R2(xo6.M0(2131751176, null), -1, 0, new iwc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 27));
        this.x = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        m0(false);
        p0();
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == j38.G0) {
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
        if (i == j38.m0) {
            q0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == j38.h4) {
            TL_account.connectedBots connectedbots = y61.a(this.currentAccount).c;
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

    @Override // uuc
    public final void g0(ArrayList arrayList, suc sucVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (hwc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new zfa((byte) 24));
        arrayList.add(htc.v(xo6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(htc.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(htc.k(this.f));
        arrayList.add(htc.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(htc.k(this.h));
        arrayList.add(htc.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(htc.v(xo6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(nua.i(7, -11154873, -14175180, R.drawable.settings_calls, xyb.j(new StringBuilder("+"), f.phone, ao8.g()), xo6.M0(2131743706, null), null));
        }
        this.usernameRow = arrayList.size();
        if (uwc.p(f) != null) {
            arrayList.add(nua.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + uwc.p(f), xo6.M0(2131743120, null), null));
        } else {
            arrayList.add(nua.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, xo6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.N;
        if (tL_birthday != null) {
            arrayList.add(nua.i(9, -14899731, -15431455, R.drawable.filled_birthday, k0(tL_birthday), xo6.M0(2131751726, null), null));
        } else {
            arrayList.add(nua.i(9, -14899731, -15431455, R.drawable.filled_birthday, xo6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = xo6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = xo6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = xo6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = cn.H2(cn.R2(M0, -1, 0, new iwc(this, b), null), true);
        }
        arrayList.add(htc.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(nua.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, xo6.M0(2131751154, null), null, xo6.M0(2131751159, null)));
        } else {
            arrayList.add(nua.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, xo6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(nua.i(4, -881871, -1940716, R.drawable.filled_premium_hours, xo6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(nua.i(5, -765355, -2148011, R.drawable.filled_location, xo6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(nua.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, c5c.b(xo6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (a2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(uwc.r(a2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(nua.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, xo6.M0(2131751153, null), sb, null));
        }
        arrayList.add(htc.D(-3, xo6.M0(2131751152, null)));
        boolean z = hwc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = xo6.M0(2131754477, null);
            int i4 = mwc.b;
            htc M = htc.M(mwc.class);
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
                arrayList.add(htc.v(xo6.M0(2131745045, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = lua.b;
                htc M2 = htc.M(lua.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (hwc.n()) {
                arrayList.add(htc.E(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (hwc.n() ? 5 : 3) - hwc.c());
                arrayList.add(htc.E(TextUtils.concat(max > 0 ? xo6.H(',', "AddAccountInfo1", max).concat(" ") : "", cn.R2(xo6.H(',', "AddAccountInfo2", hwc.n() ? 5 : 3), -1, 0, new iwc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = xo6.M0(2131748379, null);
        int i7 = mwc.b;
        htc M3 = htc.M(mwc.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(htc.D(-4, null));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // uuc
    public final CharSequence h0() {
        return xo6.M0(2131751257, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uuc
    public final void i0(htc htcVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (htcVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!hwc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!hwc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new ev6(num.intValue()));
                return;
            } else {
                if (hwc.n()) {
                    return;
                }
                showDialog(new rh6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (htcVar.J(lua.class)) {
            int i3 = htcVar.A;
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = htcVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = xo6.M0(2131751161, null);
            String M02 = xo6.M0(2131751166, null);
            TL_account.TL_birthday tL_birthday = this.N;
            showDialog((i01) el.l(parentActivity, M0, M02, tL_birthday, new jwc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).b);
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
            presentFragment(new sl2(this.R, chat == null ? 0L : chat.id, new jwc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new dq6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new la8());
            return;
        }
        if (i4 == 6) {
            presentFragment(new dl2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new ai1(null));
        } else if (i4 == 11) {
            presentFragment(new hv6(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // uuc
    public final boolean j0(htc htcVar, View view) {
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
                xyb.v(null, 2131743325, d61.b0(this), null);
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
            d61.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xo6.M0(2131746415, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131746416, null);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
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
            tz0.H.a();
            kwc kwcVar = this.e;
            int i = -this.U;
            this.U = i;
            cn.E3(i, kwcVar, null);
            return;
        }
        this.x.b(true);
        TLRPC.User f = getUserConfig().f();
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (f == null || b2 == null) {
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
            b2.about = charSequence3;
            tLMethod_account_updateProfile.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = b2.flags;
            b2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(tLMethod_account_updateProfile);
        }
        TL_account.TL_birthday tL_birthday = b2.birthday;
        if (!l0(this.L, this.N)) {
            TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
            TL_account.TL_birthday tL_birthday2 = this.N;
            int i3 = b2.flags2;
            if (tL_birthday2 != null) {
                b2.flags2 = i3 | 32;
                b2.birthday = tL_birthday2;
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
            } else {
                b2.flags2 = i3 & (-33);
                b2.birthday = null;
            }
            arrayList.add(tLMethod_account_updateBirthday);
            getMessagesController().m2();
            j38.f(this.currentAccount).k(j38.p5, new Object[0]);
        }
        long j = this.M;
        TLRPC.Chat chat = this.O;
        if (j != (chat != null ? chat.id : 0L)) {
            TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
            tLMethod_account_updatePersonalChannel.channel = pq7.j1(this.O);
            TLRPC.Chat chat2 = this.O;
            int i4 = b2.flags;
            if (chat2 != null) {
                b2.flags = i4 | 64;
                long j2 = b2.personal_channel_id;
                long j3 = chat2.id;
                if (j2 != j3) {
                    b2.personal_channel_message = 0;
                }
                b2.personal_channel_id = j3;
            } else {
                b2.flags = i4 & (-65);
                b2.personal_channel_message = 0;
                b2.personal_channel_id = 0L;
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
            this.getConnectionsManager().sendRequest(tLMethod, new lq0((Object) userInfoActivity, (Object) tLMethod, (Object) tL_birthday, (Object) b2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().p2(b2, false);
        userInfoActivity2.getUserConfig().u(true);
        j38.f(userInfoActivity2.currentAccount).k(j38.l0, new Object[0]);
        j38 f2 = j38.f(userInfoActivity2.currentAccount);
        int i6 = pq7.A5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.G0);
        getNotificationCenter().b(this, j38.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, j38.h4);
        getContactsController().D(false);
        y61.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.G0);
        getNotificationCenter().n(this, j38.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        o0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        lwc lwcVar = this.R;
        lwcVar.b = false;
        lwcVar.e.add(new iwc(this, (byte) 1));
        if (!lwcVar.b && !lwcVar.c) {
            lwcVar.c = true;
            TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
            tLMethod_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(lwcVar.a).sendRequest(tLMethod_channels_getAdminedPublicChannels, new aka(lwcVar, (byte) 21));
        }
        this.s = null;
        za zaVar = this.y;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
    }

    public final void p0() {
        suc sucVar;
        if (this.S) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.User user = b2.user;
        if (user == null) {
            user = getUserConfig().f();
        }
        if (user == null) {
            return;
        }
        kwc kwcVar = this.e;
        String str = user.first_name;
        this.I = str;
        kwcVar.setText(str);
        kwc kwcVar2 = this.f;
        String str2 = user.last_name;
        this.J = str2;
        kwcVar2.setText(str2);
        kwc kwcVar3 = this.h;
        String str3 = b2.about;
        this.K = str3;
        kwcVar3.setText(str3);
        TL_account.TL_birthday tL_birthday = b2.birthday;
        this.L = tL_birthday;
        this.N = tL_birthday;
        if ((b2.flags2 & 64) != 0) {
            this.M = b2.personal_channel_id;
            this.O = getMessagesController().N0(Long.valueOf(this.M));
        } else {
            this.M = 0L;
            this.O = null;
        }
        this.P = b2.business_work_hours != null;
        this.Q = b2.business_location != null;
        m0(true);
        za zaVar = this.y;
        if (zaVar != null && (sucVar = zaVar.j3) != null) {
            sucVar.O(true);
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
        kwc kwcVar = this.h;
        byte b = 0;
        if (kwcVar == null || TextUtils.isEmpty(kwcVar.getText())) {
            this.r = xo6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = xo6.M0(2131748415, null);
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
                        this.r = cn.H2(cn.R2(xo6.M0(2131751173, null), -1, 0, new iwc(this, b), null), true);
                    } else {
                        this.r = cn.H2(cn.R2(xo6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new iwc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String m = i3 > 0 ? dg9.m(i3, "+") : "";
                        if (i2 > 0) {
                            if (m.length() > 0) {
                                m = m.concat(", ");
                            }
                            m = m + "-" + i2;
                        }
                        this.r = cn.H2(cn.R2(xo6.a0(null, null, 2131751174, m), -1, 0, new iwc(this, b), null), true);
                    } else {
                        this.r = cn.H2(cn.R2(xo6.M0(2131751175, null), -1, 0, new iwc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = cn.R2(xo6.M0(2131751169, null), -1, 0, new iwc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = cn.H2(cn.R2(xo6.M0(2131751171, null), -1, 0, new iwc(this, b), null), true);
                } else {
                    this.r = cn.H2(cn.R2(xo6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new iwc(this, b), null), true);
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
