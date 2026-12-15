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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class UserInfoActivity extends tjc implements nv7 {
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
    public glc e;
    public glc f;
    public int firstNameRow;
    public glc h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public eva x;
    public za y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final ilc O = new ilc(this.currentAccount);
    public boolean Q = false;
    public int R = -4;

    public static String e0(TL_account.TL_birthday tL_birthday) {
        if (tL_birthday == null) {
            return "—";
        }
        if ((tL_birthday.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, tL_birthday.month - 1);
            calendar.set(5, tL_birthday.day);
            return hi6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, tL_birthday.year);
        calendar2.set(2, tL_birthday.month - 1);
        calendar2.set(5, tL_birthday.day);
        return hi6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean f0(TL_account.TL_birthday tL_birthday, TL_account.TL_birthday tL_birthday2) {
        return (tL_birthday == null) != (tL_birthday2 != null) && (tL_birthday == null || (tL_birthday.day == tL_birthday2.day && tL_birthday.month == tL_birthday2.month && tL_birthday.year == tL_birthday2.year));
    }

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.E;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (dlc.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new nna((byte) 16));
        arrayList.add(gic.v(hi6.M0(2131751183, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(gic.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(gic.k(this.f));
        arrayList.add(gic.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(gic.k(this.h));
        arrayList.add(gic.E(this.r));
        TLRPC.User f = getUserConfig().f();
        arrayList.add(gic.v(hi6.M0(2131751292, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(vka.i(7, -11154873, -14175180, R.drawable.settings_calls, j4c.k(new StringBuilder("+"), f.phone, vf8.g()), hi6.M0(2131743816, null), null));
        }
        this.usernameRow = arrayList.size();
        if (rlc.p(f) != null) {
            arrayList.add(vka.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + rlc.p(f), hi6.M0(2131743232, null), null));
        } else {
            arrayList.add(vka.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, hi6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        TL_account.TL_birthday tL_birthday = this.K;
        if (tL_birthday != null) {
            arrayList.add(vka.i(9, -14899731, -15431455, R.drawable.filled_birthday, e0(tL_birthday), hi6.M0(2131751762, null), null));
        } else {
            arrayList.add(vka.i(9, -14899731, -15431455, R.drawable.filled_birthday, hi6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = hi6.M0(2131751200, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof TLRPC.TL_privacyValueAllowContacts) {
                        M0 = hi6.M0(2131751200, null);
                        break;
                    }
                    if ((v.get(i2) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i2) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                        M0 = hi6.M0(2131751201, null);
                    }
                    i2++;
                }
            }
            this.s = bm.G2(bm.Q2(M0, -1, 0, new elc(this, b), null), true);
        }
        arrayList.add(gic.E(this.s));
        this.channelRow = arrayList.size();
        if (this.L == null) {
            arrayList.add(vka.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, hi6.M0(2131751190, null), null, hi6.M0(2131751195, null)));
        } else {
            arrayList.add(vka.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, hi6.M0(2131751190, null), this.L.title, null));
        }
        if (this.M) {
            arrayList.add(vka.i(4, -881871, -1940716, R.drawable.filled_premium_hours, hi6.M0(2131751186, null), null, null));
        }
        if (this.N) {
            arrayList.add(vka.i(5, -765355, -2148011, R.drawable.filled_location, hi6.M0(2131751184, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(vka.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, wub.b(hi6.M0(2131751189, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                if (X1 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(rlc.r(X1));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(vka.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, hi6.M0(2131751189, null), sb, null));
        }
        arrayList.add(gic.D(-3, hi6.M0(2131751188, null)));
        boolean z = dlc.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = hi6.M0(2131754477, null);
            int i4 = jlc.b;
            gic M = gic.M(jlc.class);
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
                arrayList.add(gic.v(hi6.M0(2131745126, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = tka.b;
                gic M2 = gic.M(tka.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (dlc.n()) {
                arrayList.add(gic.E(null));
            } else {
                byte b2 = 3;
                int max = Math.max(0, (dlc.n() ? 5 : 3) - dlc.c());
                arrayList.add(gic.E(TextUtils.concat(max > 0 ? hi6.H(',', "AddAccountInfo1", max).concat(" ") : "", bm.Q2(hi6.H(',', "AddAccountInfo2", dlc.n() ? 5 : 3), -1, 0, new elc(this, b2), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = hi6.M0(2131748461, null);
        int i7 = jlc.b;
        gic M3 = gic.M(jlc.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(gic.D(-4, null));
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131751293, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tjc
    public final void c0(gic gicVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (gicVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!dlc.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!dlc.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new ko6(num.intValue()));
                return;
            } else {
                if (dlc.n()) {
                    return;
                }
                showDialog(new bb6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (gicVar.J(tka.class)) {
            int i3 = gicVar.A;
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i3);
                return;
            }
            return;
        }
        int i4 = gicVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = hi6.M0(2131751197, null);
            String M02 = hi6.M0(2131751202, null);
            TL_account.TL_birthday tL_birthday = this.K;
            showDialog((vy0) dk.l(parentActivity, M0, M02, tL_birthday, new flc(this, objArr == true ? 1 : 0), null, false, tL_birthday != null, getResourceProvider()).a);
            return;
        }
        if (i4 == 2) {
            this.K = null;
            za zaVar = this.y;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
            g0(true);
            return;
        }
        if (i4 == 3) {
            TLRPC.Chat chat = this.L;
            presentFragment(new mj2(this.O, chat == null ? 0L : chat.id, new flc(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new mj6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new i28());
            return;
        }
        if (i4 == 6) {
            presentFragment(new wi2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new x8(3));
        } else if (i4 == 8) {
            presentFragment(new ig1(null));
        } else if (i4 == 11) {
            presentFragment(new oo6(null));
        }
    }

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        glc glcVar = new glc(this, context, hi6.M0(2131751187, null), this.resourceProvider, (byte) 0);
        this.e = glcVar;
        glcVar.setDivider(true);
        glc glcVar2 = this.e;
        glcVar2.getClass();
        glcVar2.d(new e92(glcVar2, (byte) 1));
        glc glcVar3 = new glc(this, context, hi6.M0(2131751185, null), this.resourceProvider, (byte) 1);
        this.f = glcVar3;
        glcVar3.d(new e92(glcVar3, (byte) 1));
        String M0 = hi6.M0(2131751213, null);
        lj7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        gs gsVar = messagesController.n4;
        glc glcVar4 = new glc(this, context, M0, (p ? gsVar.u1 : gsVar.t1).f(), this.resourceProvider);
        this.h = glcVar4;
        glcVar4.setShowLimitWhenEmpty(true);
        k0();
        this.r = bm.Q2(hi6.M0(2131751212, null), -1, 0, new elc(this, (byte) 0), null);
        super.createView(context);
        za zaVar = this.a;
        this.y = zaVar;
        zaVar.y1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 25));
        this.x = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        g0(false);
        j0();
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<TL_account.TL_connectedBot> arrayList;
        if (i == rv7.G0) {
            j0();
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
        if (i == rv7.m0) {
            k0();
            za zaVar2 = this.y;
            if (zaVar2 != null) {
                zaVar2.h3.O(true);
                return;
            }
            return;
        }
        if (i == rv7.d4) {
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

    public final void g0(boolean z) {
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
                if (TextUtils.equals(str3 != null ? str3 : "", this.h.getText().toString()) && f0(this.I, this.K)) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.y;
    }

    public final void h0(TLRPC.TL_error tL_error, TLObject tLObject, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject2, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                this.x.b(false);
                j4c.x(null, 2131743437, m41.b0(this), null);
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
            String M0 = hi6.M0(2131746496, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131746497, null);
            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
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

    public final void i0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            gy0.E.a();
            glc glcVar = this.e;
            int i = -this.R;
            this.R = i;
            bm.D3(i, glcVar, null);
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
        if (!f0(this.I, this.K)) {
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
            rv7.f(this.currentAccount).k(rv7.l5, new Object[0]);
        }
        long j = this.J;
        TLRPC.Chat chat = this.L;
        if (j != (chat != null ? chat.id : 0L)) {
            TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
            updatepersonalchannel.channel = lj7.i1(this.L);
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
            this.getConnectionsManager().sendRequest(tLObject, new vo0((Object) userInfoActivity, (Object) tLObject, (Object) tL_birthday, (Object) Y1, (Object) iArr, (Object) arrayList, (byte) 7), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().p2(Y1, false);
        userInfoActivity2.getUserConfig().u(true);
        rv7.f(userInfoActivity2.currentAccount).k(rv7.l0, new Object[0]);
        rv7 f2 = rv7.f(userInfoActivity2.currentAccount);
        int i6 = lj7.w5;
        f2.k(2, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        rjc rjcVar;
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
        glc glcVar = this.e;
        String str = user.first_name;
        this.F = str;
        glcVar.setText(str);
        glc glcVar2 = this.f;
        String str2 = user.last_name;
        this.G = str2;
        glcVar2.setText(str2);
        glc glcVar3 = this.h;
        String str3 = Y1.about;
        this.H = str3;
        glcVar3.setText(str3);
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
        g0(true);
        za zaVar = this.y;
        if (zaVar != null && (rjcVar = zaVar.h3) != null) {
            rjcVar.O(true);
        }
        this.P = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dc, code lost:
    
        if (r11 == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        int hash;
        za zaVar;
        int i = this.n;
        glc glcVar = this.h;
        byte b = 0;
        if (glcVar == null || TextUtils.isEmpty(glcVar.getText())) {
            this.r = hi6.M0(2131751212, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = hi6.M0(2131748497, null);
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
                        this.r = bm.G2(bm.Q2(hi6.M0(2131751209, null), -1, 0, new elc(this, b), null), true);
                    } else {
                        this.r = bm.G2(bm.Q2(hi6.a0(null, null, 2131751208, Integer.valueOf(i2)), -1, 0, new elc(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String j = i3 > 0 ? ps9.j(i3, "+") : "";
                        if (i2 > 0) {
                            if (j.length() > 0) {
                                j = j.concat(", ");
                            }
                            j = j + "-" + i2;
                        }
                        this.r = bm.G2(bm.Q2(hi6.a0(null, null, 2131751210, j), -1, 0, new elc(this, b), null), true);
                    } else {
                        this.r = bm.G2(bm.Q2(hi6.M0(2131751211, null), -1, 0, new elc(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = bm.Q2(hi6.M0(2131751205, null), -1, 0, new elc(this, b), null);
                } else if (i3 <= 0) {
                    this.r = bm.G2(bm.Q2(hi6.M0(2131751207, null), -1, 0, new elc(this, b), null), true);
                } else {
                    this.r = bm.G2(bm.Q2(hi6.a0(null, null, 2131751206, Integer.valueOf(i3)), -1, 0, new elc(this, b), null), true);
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
        getNotificationCenter().b(this, rv7.G0);
        getNotificationCenter().b(this, rv7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, rv7.d4);
        getContactsController().D(false);
        h51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.G0);
        getNotificationCenter().n(this, rv7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rv7.d4);
        super.onFragmentDestroy();
        if (this.Q) {
            return;
        }
        i0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ilc ilcVar = this.O;
        ilcVar.b = false;
        ilcVar.e.add(new elc(this, (byte) 1));
        if (!ilcVar.b && !ilcVar.c) {
            ilcVar.c = true;
            TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
            tL_channels_getAdminedPublicChannels.for_personal = true;
            ConnectionsManager.getInstance(ilcVar.a).sendRequest(tL_channels_getAdminedPublicChannels, new uv9(ilcVar, (byte) 22));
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
