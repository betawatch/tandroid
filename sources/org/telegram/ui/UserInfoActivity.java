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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class UserInfoActivity extends i8f implements ax7 {
    public String I;
    public String J;
    public String K;
    public osb L;
    public long M;
    public osb N;
    public bxb O;
    public boolean P;
    public boolean Q;
    public boolean S;
    public int addAccountRow;
    public int bioRow;
    public int birthdayRow;
    public int channelRow;
    public w9f e;
    public w9f f;
    public int firstNameRow;
    public w9f h;
    public int lastNameRow;
    public int logoutRow;
    public int numberRow;
    public CharSequence r;
    public SpannableStringBuilder s;
    public int usernameRow;
    public jva x;
    public xa y;
    public int n = TLObject.FLAG_31;
    public ArrayList w = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final x9f R = new x9f(this.currentAccount);
    public boolean T = false;
    public int U = -4;

    public static String l0(osb osbVar) {
        if (osbVar == null) {
            return "—";
        }
        if ((osbVar.flags & 1) == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(2, osbVar.month - 1);
            calendar.set(5, osbVar.day);
            return fj6.D0().p0().format(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, osbVar.year);
        calendar2.set(2, osbVar.month - 1);
        calendar2.set(5, osbVar.day);
        return fj6.D0().n0().format(calendar2.getTimeInMillis());
    }

    public static boolean m0(osb osbVar, osb osbVar2) {
        return (osbVar == null) != (osbVar2 != null) && (osbVar == null || (osbVar.day == osbVar2.day && osbVar.month == osbVar2.month && osbVar.year == osbVar2.year));
    }

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        w9f w9fVar = new w9f(this, context, fj6.M0(2131751151, null), this.resourceProvider, (byte) 0);
        this.e = w9fVar;
        w9fVar.setDivider(true);
        w9f w9fVar2 = this.e;
        w9fVar2.getClass();
        w9fVar2.d(new y82(w9fVar2, (byte) 1));
        w9f w9fVar3 = new w9f(this, context, fj6.M0(2131751149, null), this.resourceProvider, (byte) 1);
        this.f = w9fVar3;
        w9fVar3.d(new y82(w9fVar3, (byte) 1));
        String M0 = fj6.M0(2131751177, null);
        mk7 messagesController = getMessagesController();
        boolean p = messagesController.getUserConfig().p();
        ss ssVar = messagesController.r4;
        w9f w9fVar4 = new w9f(this, context, M0, (p ? ssVar.D1 : ssVar.C1).f(), this.resourceProvider);
        this.h = w9fVar4;
        w9fVar4.setShowLimitWhenEmpty(true);
        r0();
        this.r = nm.S2(fj6.M0(2131751176, null), -1, 0, new u9f(this, (byte) 0), null);
        super.createView(context);
        xa xaVar = this.a;
        this.y = xaVar;
        xaVar.z1();
        this.y.setSectionsDrawBackground(true);
        this.y.setClipToPadding(false);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h8f(this, (byte) 2));
        this.x = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        n0(false);
        q0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList<xzb> arrayList;
        if (i == ex7.G0) {
            q0();
            return;
        }
        if (i == 2) {
            xa xaVar = this.y;
            if (xaVar != null) {
                xaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == ex7.m0) {
            r0();
            xa xaVar2 = this.y;
            if (xaVar2 != null) {
                xaVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == ex7.h4) {
            y5d y5dVar = q51.a(this.currentAccount).c;
            if (y5dVar == null || (arrayList = y5dVar.connected_bots) == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            xa xaVar3 = this.y;
            if (xaVar3 != null) {
                xaVar3.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.y;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        ArrayList arrayList2;
        ArrayList v;
        this.addAccountRow = -1;
        this.numberRow = -1;
        ArrayList arrayList3 = this.H;
        arrayList3.clear();
        for (int i = 0; i < 4; i++) {
            if (t9f.h(i).o() && this.currentAccount != i) {
                arrayList3.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList3, new k3a((byte) 28));
        arrayList.add(v6f.v(fj6.M0(2131751147, null)));
        this.firstNameRow = arrayList.size();
        arrayList.add(v6f.k(this.e));
        this.lastNameRow = arrayList.size();
        arrayList.add(v6f.k(this.f));
        arrayList.add(v6f.D(-1, null));
        this.bioRow = arrayList.size();
        arrayList.add(v6f.k(this.h));
        arrayList.add(v6f.E(this.r));
        k2d f = getUserConfig().f();
        arrayList.add(v6f.v(fj6.M0(2131751256, null)));
        if (f != null) {
            this.numberRow = arrayList.size();
            arrayList.add(qla.i(7, -11154873, -14175180, R.drawable.settings_calls, mob.l(new StringBuilder("+"), f.phone, kh8.g()), fj6.M0(2131743675, null), null));
        }
        this.usernameRow = arrayList.size();
        if (faf.p(f) != null) {
            arrayList.add(qla.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, "@" + faf.p(f), fj6.M0(2131743089, null), null));
        } else {
            arrayList.add(qla.i(8, -1007845, -1996271, R.drawable.filled_chatlist_mention, fj6.M0(2131754356, null), null, null));
        }
        this.birthdayRow = arrayList.size();
        osb osbVar = this.N;
        if (osbVar != null) {
            arrayList.add(qla.i(9, -14899731, -15431455, R.drawable.filled_birthday, l0(osbVar), fj6.M0(2131751726, null), null));
        } else {
            arrayList.add(qla.i(9, -14899731, -15431455, R.drawable.filled_birthday, fj6.M0(2131754457, null), null, null));
        }
        byte b = 2;
        if (!getContactsController().t(11) && (v = getContactsController().v(11)) != null && this.s == null) {
            String M0 = fj6.M0(2131751164, null);
            if (!v.isEmpty()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= v.size()) {
                        break;
                    }
                    if (v.get(i2) instanceof hnc) {
                        M0 = fj6.M0(2131751164, null);
                        break;
                    }
                    if ((v.get(i2) instanceof dnc) || (v.get(i2) instanceof knc)) {
                        M0 = fj6.M0(2131751165, null);
                    }
                    i2++;
                }
            }
            this.s = nm.I2(nm.S2(M0, -1, 0, new u9f(this, b), null), true);
        }
        arrayList.add(v6f.E(this.s));
        this.channelRow = arrayList.size();
        if (this.O == null) {
            arrayList.add(qla.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, fj6.M0(2131751154, null), null, fj6.M0(2131751159, null)));
        } else {
            arrayList.add(qla.i(3, -1007845, -1996271, R.drawable.msg_filled_menu_channels, fj6.M0(2131751154, null), this.O.title, null));
        }
        if (this.P) {
            arrayList.add(qla.i(4, -881871, -1940716, R.drawable.filled_premium_hours, fj6.M0(2131751150, null), null, null));
        }
        if (this.Q) {
            arrayList.add(qla.i(5, -765355, -2148011, R.drawable.filled_location, fj6.M0(2131751148, null), null, null));
        }
        ArrayList arrayList4 = this.w;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            arrayList2 = arrayList3;
            arrayList.add(qla.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, pie.b(fj6.M0(2131751153, null)), null, null));
        } else {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList5 = this.w;
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList5.get(i3);
                i3++;
                ArrayList arrayList6 = arrayList3;
                k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(((xzb) obj).bot_id));
                if (b2 != null) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(faf.r(b2));
                }
                arrayList3 = arrayList6;
            }
            arrayList2 = arrayList3;
            arrayList.add(qla.i(6, -3903756, -6335009, R.drawable.premium_ai_editor, fj6.M0(2131751153, null), sb, null));
        }
        arrayList.add(v6f.D(-3, fj6.M0(2131751152, null)));
        boolean z = t9f.c() < 4;
        if (z) {
            this.addAccountRow = arrayList.size();
            String M02 = fj6.M0(2131754477, null);
            int i4 = y9f.b;
            v6f M = v6f.M(y9f.class);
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
                arrayList.add(v6f.v(fj6.M0(2131745015, null)));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                int intValue = ((Integer) arrayList2.get(i5)).intValue();
                int i6 = ola.b;
                v6f M2 = v6f.M(ola.class);
                M2.d = i5;
                M2.A = intValue;
                arrayList.add(M2);
            }
            if (t9f.n()) {
                arrayList.add(v6f.E(null));
            } else {
                byte b3 = 3;
                int max = Math.max(0, (t9f.n() ? 5 : 3) - t9f.c());
                arrayList.add(v6f.E(TextUtils.concat(max > 0 ? fj6.H(',', "AddAccountInfo1", max).concat(" ") : "", nm.S2(fj6.H(',', "AddAccountInfo2", t9f.n() ? 5 : 3), -1, 0, new u9f(this, b3), null))));
            }
        }
        this.logoutRow = arrayList.size();
        String M03 = fj6.M0(2131748349, null);
        int i7 = y9f.b;
        v6f M3 = v6f.M(y9f.class);
        M3.d = 11;
        M3.k = R.drawable.msg_leave;
        M3.m = M03;
        M3.n = null;
        M3.A = 0;
        M3.s = true;
        arrayList.add(M3);
        arrayList.add(v6f.D(-4, null));
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(2131751257, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        int i = 0;
        Object[] objArr = 0;
        Integer num = null;
        if (v6fVar.d == 10) {
            for (int i2 = 3; i2 >= 0; i2--) {
                if (!t9f.h(i2).o()) {
                    i++;
                    if (num == null) {
                        num = Integer.valueOf(i2);
                    }
                }
            }
            if (!t9f.n()) {
                i--;
            }
            if (i > 0 && num != null) {
                presentFragment(new kp6(num.intValue()));
                return;
            } else {
                if (t9f.n()) {
                    return;
                }
                showDialog(new kb6(7, this.currentAccount, null, getParentActivity(), this));
                return;
            }
        }
        if (v6fVar.J(ola.class)) {
            int i3 = v6fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i3);
                return;
            }
            return;
        }
        int i4 = v6fVar.d;
        byte b = 1;
        if (i4 == 1 || i4 == 9) {
            Activity parentActivity = getParentActivity();
            String M0 = fj6.M0(2131751161, null);
            String M02 = fj6.M0(2131751166, null);
            osb osbVar = this.N;
            showDialog((dz0) qk.l(parentActivity, M0, M02, osbVar, new v9f(this, objArr == true ? 1 : 0), null, false, osbVar != null, getResourceProvider()).b);
            return;
        }
        if (i4 == 2) {
            this.N = null;
            xa xaVar = this.y;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
            n0(true);
            return;
        }
        if (i4 == 3) {
            bxb bxbVar = this.O;
            presentFragment(new xi2(this.R, bxbVar == null ? 0L : bxbVar.id, new v9f(this, b)));
            return;
        }
        if (i4 == 5) {
            presentFragment(new kk6());
            return;
        }
        if (i4 == 4) {
            presentFragment(new h48());
            return;
        }
        if (i4 == 6) {
            presentFragment(new ii2());
            return;
        }
        if (i4 == 7) {
            presentFragment(new v8(3));
        } else if (i4 == 8) {
            presentFragment(new ng1(null));
        } else if (i4 == 11) {
            presentFragment(new np6(null));
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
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
                    bxb bxbVar = this.O;
                    if (j == (bxbVar != null ? bxbVar.id : 0L)) {
                        z2 = false;
                        this.x.a(z2, z);
                    }
                }
            }
        }
        z2 = true;
        this.x.a(z2, z);
    }

    public final void o0(TLRPC.TL_error tL_error, TLMethod tLMethod, osb osbVar, l2d l2dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        String str;
        if (tL_error == null) {
            if (mob.d(psb.a, tLObject)) {
                this.x.b(false);
                mob.w(null, 2131743294, v41.b0(this), null);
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
        boolean z = tLMethod instanceof tpd;
        if (!z || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            v41.e0(tL_error);
        } else if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fj6.M0(2131746385, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131746386, null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            showDialog(zeVar);
        }
        if (z) {
            int i2 = l2dVar.flags;
            if (osbVar != null) {
                l2dVar.flags = i2 | 32;
            } else {
                l2dVar.flags = i2 & (-33);
            }
            l2dVar.birthday = osbVar;
            getMessagesStorage().r2(l2dVar, false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.G0);
        getNotificationCenter().b(this, ex7.m0);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.h4);
        getContactsController().D(false);
        q51.a(this.currentAccount).c(null);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.G0);
        getNotificationCenter().n(this, ex7.m0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.h4);
        super.onFragmentDestroy();
        if (this.T) {
            return;
        }
        p0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        x9f x9fVar = this.R;
        x9fVar.b = false;
        x9fVar.e.add(new u9f(this, (byte) 1));
        if (!x9fVar.b && !x9fVar.c) {
            x9fVar.c = true;
            ntd ntdVar = new ntd();
            ntdVar.for_personal = true;
            ConnectionsManager.getInstance(x9fVar.a).sendRequest(ntdVar, new dra(x9fVar, (byte) 20));
        }
        this.s = null;
        xa xaVar = this.y;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
    }

    public final void p0(boolean z) {
        if (this.x.y.f) {
            return;
        }
        if (z && TextUtils.isEmpty(this.e.getText())) {
            oy0.H.a();
            w9f w9fVar = this.e;
            int i = -this.U;
            this.U = i;
            nm.F3(i, w9fVar, null);
            return;
        }
        this.x.b(true);
        k2d f = getUserConfig().f();
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (f == null || c2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.e.getText()) && (!TextUtils.equals(this.I, this.e.getText().toString()) || !TextUtils.equals(this.J, this.f.getText().toString()) || !TextUtils.equals(this.K, this.h.getText().toString()))) {
            fqd fqdVar = new fqd();
            String charSequence = this.e.getText().toString();
            f.first_name = charSequence;
            fqdVar.first_name = charSequence;
            String charSequence2 = this.f.getText().toString();
            f.last_name = charSequence2;
            fqdVar.last_name = charSequence2;
            String charSequence3 = this.h.getText().toString();
            c2.about = charSequence3;
            fqdVar.about = charSequence3;
            boolean isEmpty = TextUtils.isEmpty(charSequence3);
            int i2 = c2.flags;
            c2.flags = isEmpty ? i2 & (-3) : i2 | 2;
            arrayList.add(fqdVar);
        }
        osb osbVar = c2.birthday;
        if (!m0(this.L, this.N)) {
            tpd tpdVar = new tpd();
            osb osbVar2 = this.N;
            int i3 = c2.flags2;
            if (osbVar2 != null) {
                c2.flags2 = i3 | 32;
                c2.birthday = osbVar2;
                tpdVar.birthday = osbVar2;
            } else {
                c2.flags2 = i3 & (-33);
                c2.birthday = null;
            }
            arrayList.add(tpdVar);
            getMessagesController().n2();
            ex7.f(this.currentAccount).k(ex7.p5, new Object[0]);
        }
        long j = this.M;
        bxb bxbVar = this.O;
        if (j != (bxbVar != null ? bxbVar.id : 0L)) {
            eqd eqdVar = new eqd();
            eqdVar.channel = mk7.k1(this.O);
            bxb bxbVar2 = this.O;
            int i4 = c2.flags;
            if (bxbVar2 != null) {
                c2.flags = i4 | 64;
                long j2 = c2.personal_channel_id;
                long j3 = bxbVar2.id;
                if (j2 != j3) {
                    c2.personal_channel_message = 0;
                }
                c2.personal_channel_id = j3;
            } else {
                c2.flags = i4 & (-65);
                c2.personal_channel_message = 0;
                c2.personal_channel_id = 0L;
            }
            arrayList.add(eqdVar);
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
            this.getConnectionsManager().sendRequest(tLMethod, new ip0((Object) userInfoActivity, (Object) tLMethod, (Object) osbVar, (Object) c2, (Object) iArr, (Object) arrayList, (byte) 8), 1024);
            i5++;
            this = userInfoActivity;
        }
        UserInfoActivity userInfoActivity2 = this;
        userInfoActivity2.getMessagesStorage().r2(c2, false);
        userInfoActivity2.getUserConfig().u(true);
        ex7.f(userInfoActivity2.currentAccount).k(ex7.l0, new Object[0]);
        ex7 f2 = ex7.f(userInfoActivity2.currentAccount);
        int i6 = mk7.A5;
        f2.k(2, 1);
    }

    public final void q0() {
        f8f f8fVar;
        if (this.S) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        k2d k2dVar = c2.user;
        if (k2dVar == null) {
            k2dVar = getUserConfig().f();
        }
        if (k2dVar == null) {
            return;
        }
        w9f w9fVar = this.e;
        String str = k2dVar.first_name;
        this.I = str;
        w9fVar.setText(str);
        w9f w9fVar2 = this.f;
        String str2 = k2dVar.last_name;
        this.J = str2;
        w9fVar2.setText(str2);
        w9f w9fVar3 = this.h;
        String str3 = c2.about;
        this.K = str3;
        w9fVar3.setText(str3);
        osb osbVar = c2.birthday;
        this.L = osbVar;
        this.N = osbVar;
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
        xa xaVar = this.y;
        if (xaVar != null && (f8fVar = xaVar.j3) != null) {
            f8fVar.O(true);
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
        xa xaVar;
        int i = this.n;
        w9f w9fVar = this.h;
        byte b = 0;
        if (w9fVar == null || TextUtils.isEmpty(w9fVar.getText())) {
            this.r = fj6.M0(2131751176, null);
            hash = Objects.hash(0);
            this.n = hash;
        } else {
            ArrayList v = getContactsController().v(9);
            if (v == null) {
                this.r = fj6.M0(2131748415, null);
                hash = Objects.hash(1);
                this.n = hash;
            } else {
                int i2 = 0;
                int i3 = 0;
                boolean z = false;
                char c = 65535;
                for (int i4 = 0; i4 < v.size(); i4++) {
                    cnc cncVar = (cnc) v.get(i4);
                    if (cncVar instanceof fnc) {
                        fnc fncVar = (fnc) cncVar;
                        int size = fncVar.chats.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            bxb O0 = getMessagesController().O0(fncVar.chats.get(i5));
                            if (O0 != null) {
                                i3 = Math.max(0, O0.participants_count - 1) + i3;
                            }
                        }
                    } else if (cncVar instanceof mnc) {
                        mnc mncVar = (mnc) cncVar;
                        int size2 = mncVar.chats.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            bxb O02 = getMessagesController().O0(mncVar.chats.get(i6));
                            if (O02 != null) {
                                i2 = Math.max(0, O02.participants_count - 1) + i2;
                            }
                        }
                    } else if (cncVar instanceof jnc) {
                        i3 += ((jnc) cncVar).users.size();
                    } else if (cncVar instanceof onc) {
                        i2 += ((onc) cncVar).users.size();
                    } else {
                        boolean z2 = cncVar instanceof dnc;
                        if (!z2) {
                            boolean z3 = cncVar instanceof knc;
                            if (!z3 || z) {
                                if (cncVar instanceof hnc) {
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
                        this.r = nm.I2(nm.S2(fj6.M0(2131751173, null), -1, 0, new u9f(this, b), null), true);
                    } else {
                        this.r = nm.I2(nm.S2(fj6.a0(null, null, 2131751172, Integer.valueOf(i2)), -1, 0, new u9f(this, b), null), true);
                    }
                } else if (i7 == 2) {
                    if (i2 > 0 || i3 > 0) {
                        String j = i3 > 0 ? mob.j(i3, "+") : "";
                        if (i2 > 0) {
                            if (j.length() > 0) {
                                j = j.concat(", ");
                            }
                            j = j + "-" + i2;
                        }
                        this.r = nm.I2(nm.S2(fj6.a0(null, null, 2131751174, j), -1, 0, new u9f(this, b), null), true);
                    } else {
                        this.r = nm.I2(nm.S2(fj6.M0(2131751175, null), -1, 0, new u9f(this, b), null), true);
                    }
                } else if (i7 != 0) {
                    this.r = nm.S2(fj6.M0(2131751169, null), -1, 0, new u9f(this, b), null);
                } else if (i3 <= 0) {
                    this.r = nm.I2(nm.S2(fj6.M0(2131751171, null), -1, 0, new u9f(this, b), null), true);
                } else {
                    this.r = nm.I2(nm.S2(fj6.a0(null, null, 2131751170, Integer.valueOf(i3)), -1, 0, new u9f(this, b), null), true);
                }
                hash = Objects.hash(Integer.valueOf(i7 + 10), Integer.valueOf(i3), Integer.valueOf(i2));
                this.n = hash;
            }
        }
        if (i == hash || (xaVar = this.y) == null) {
            return;
        }
        xaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
