// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j98 extends e implements m28 {
    public qce a;
    public r3b b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public j98() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] k0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            q0c q0cVar = (q0c) arrayList.get(i3);
            int i4 = q0cVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new i98(i5, (q0cVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                q0c q0cVar2 = (q0c) arrayList.get(i11);
                if (q0cVar2.start_minute <= i10 && (i = q0cVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((i98) w50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((i98) w50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((i98) arrayList2.get(0)).a < min - 1440) {
                    min = ((i98) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new i98(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    i98 i98Var = (i98) w50.g(1, arrayListArr[i6]);
                    i98 i98Var2 = (i98) arrayListArr[i13].get(0);
                    int i14 = i98Var.b;
                    if (i14 > 1440 && i14 - 1439 == i98Var2.a) {
                        i98Var.b = 1439;
                        i98Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return oo6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return oo6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            i98 i98Var = (i98) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + i98.a(i98Var.a) + " - " + i98.a(i98Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i98 i98Var = (i98) arrayList.get(i2);
            if (i < i98Var.a) {
                return false;
            }
            i = i98Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String s0(int i, TLRPC.User user, r0c r0cVar) {
        if (r0cVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(r0cVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(oo6.a0(null, null, 2131752702, nee.r(user)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = k0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, oo6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(oo6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(oo6.M0(2131752688, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    i98 i98Var = (i98) arrayList.get(i3);
                    sb.append(i98.a(i98Var.a));
                    sb.append(" - ");
                    sb.append(i98.a(i98Var.b));
                }
            }
            sb.append("\n");
        }
        h8c a = ovd.b(i).a(r0cVar.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            ovd.b(i);
            sb.append(oo6.a0(null, null, 2131752703, ovd.d(a, true)));
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 14));
        this.b = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        qce qceVar = new qce(this, new i35((Object) this, (byte) 25), new as6(this, (byte) 27), null);
        this.a = qceVar;
        qceVar.z1();
        qce qceVar2 = this.a;
        qceVar2.j3.r = false;
        qceVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        r0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i == q28.G0) {
            r0();
            return;
        }
        if (i == q28.x3) {
            if (this.e == null) {
                this.n = ovd.b(this.currentAccount).c();
            }
            qce qceVar = this.a;
            if (qceVar == null || (kceVar = qceVar.j3) == null) {
                return;
            }
            kceVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i) {
        if ((this.f[i].isEmpty() ? null : (i98) w50.g(1, this.f[i])) != null) {
            int i2 = (i + 6) % 7;
            i98 i98Var = this.f[i2].isEmpty() ? null : (i98) w50.g(1, this.f[i2]);
            if (i98Var == null || i98Var.b <= 1439) {
                return;
            }
            i98Var.b = 1439;
            if (i98Var.a >= 1439) {
                this.f[i2].remove(i98Var);
            }
            View K1 = this.a.K1(i2);
            if (K1 instanceof b48) {
                ((b48) K1).setValue(l0(this.f[i2]));
            } else {
                this.a.j3.O(true);
            }
        }
    }

    public final void i0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(m0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ArrayList arrayList) {
        String M0 = oo6.M0(2131752707, null);
        String M02 = oo6.M0(2131752692, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.p = M02;
        zaeVar.k = R.raw.biz_clock;
        arrayList.add(zaeVar);
        zae i = zae.i(-1, oo6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(zae.D(-100, null));
        if (!this.d) {
            return;
        }
        arrayList.add(zae.v(oo6.M0(2131752707, null)));
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = this.f;
            if (i2 >= arrayListArr.length) {
                arrayList.add(zae.D(-101, null));
                arrayList.add(zae.f(oo6.M0(2131752671, null), ovd.b(this.currentAccount).e(this.n, false), -2));
                arrayList.add(zae.D(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, oo6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String l0 = l0(this.f[i2]);
            zae zaeVar2 = new zae(5);
            zaeVar2.d = i2;
            zaeVar2.m = str;
            zaeVar2.n = l0;
            zaeVar2.N(!this.f[i2].isEmpty());
            arrayList.add(zaeVar2);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m0() {
        if ((this.e != null) != this.d || !TextUtils.equals(this.h, this.n)) {
            return true;
        }
        if (this.e != null && this.d) {
            if (this.f == null) {
                return true;
            }
            int i = 0;
            loop0: while (true) {
                ArrayList[] arrayListArr = this.e;
                if (i >= arrayListArr.length) {
                    break;
                }
                if (arrayListArr[i].size() != this.f[i].size()) {
                    return true;
                }
                for (int i2 = 0; i2 < this.f[i].size(); i2++) {
                    i98 i98Var = (i98) this.e[i].get(i2);
                    i98 i98Var2 = (i98) this.f[i].get(i2);
                    if (i98Var.a != i98Var2.a || i98Var.b != i98Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
        }
        return false;
    }

    public final /* synthetic */ void o0(View view, String str) {
        ovd b = ovd.b(this.currentAccount);
        this.n = str;
        ((ymd) view).w(b.e(str, false), true);
        i0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ovd.b(this.currentAccount).g();
        this.n = ovd.b(this.currentAccount).c();
        getNotificationCenter().b(this, q28.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.G0);
        super.onFragmentDestroy();
        q0();
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            w51.e0(tL_error);
        } else {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                if (getParentActivity() != null) {
                    this.b.b(false);
                    uwb.v(null, 2131743328, w51.b0(this), null);
                    return;
                }
                return;
            }
            if (this.isFinished || this.finishing) {
                return;
            }
            finishFragment();
        }
    }

    public final void q0() {
        if (this.b.y.f) {
            return;
        }
        if (!m0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        qtc qtcVar = new qtc();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        i98 i98Var = (i98) arrayListArr[i].get(i2);
                        q0c q0cVar = new q0c();
                        int i3 = i * 1440;
                        q0cVar.start_minute = i98Var.a + i3;
                        q0cVar.end_minute = i3 + i98Var.b;
                        arrayList.add(q0cVar);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            r0c r0cVar = new r0c();
            r0cVar.timezone_id = this.n;
            r0cVar.weekly_open.addAll(arrayList);
            qtcVar.business_work_hours = r0cVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = r0cVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(qtcVar, new jk5(this, (byte) 15));
        getMessagesStorage().q2(c2, false);
    }

    public final void r0() {
        kce kceVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        r0c r0cVar = c2.business_work_hours;
        boolean z = r0cVar != null;
        this.d = z;
        if (!z) {
            String c = ovd.b(this.currentAccount).c();
            this.n = c;
            this.h = c;
            this.e = null;
            this.f = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    this.f[i].add(new i98(0, 1439));
                }
                i++;
            }
        } else {
            String str = r0cVar.timezone_id;
            this.n = str;
            this.h = str;
            this.e = k0(r0cVar.weekly_open);
            this.f = k0(c2.business_work_hours.weekly_open);
        }
        qce qceVar = this.a;
        if (qceVar != null && (kceVar = qceVar.j3) != null) {
            kceVar.O(true);
        }
        i0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
