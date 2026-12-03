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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sy7 extends e implements zr7 {
    public pfc a;
    public dra b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public sy7() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] c0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new ry7(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList.get(i11);
                if (tL_businessWeeklyOpen2.start_minute <= i10 && (i = tL_businessWeeklyOpen2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((ry7) z00.g(1, arrayListArr[i12])).b >= 1440) {
                    ((ry7) z00.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((ry7) arrayList2.get(0)).a < min - 1440) {
                    min = ((ry7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new ry7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    ry7 ry7Var = (ry7) z00.g(1, arrayListArr[i6]);
                    ry7 ry7Var2 = (ry7) arrayListArr[i13].get(0);
                    int i14 = ry7Var.b;
                    if (i14 > 1440 && i14 - 1439 == ry7Var2.a) {
                        ry7Var.b = 1439;
                        ry7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String d0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return of6.M0(2131752728, null);
        }
        if (f0(arrayList)) {
            return of6.M0(2131752727, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            ry7 ry7Var = (ry7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + ry7.a(ry7Var.a) + " - " + ry7.a(ry7Var.b);
        }
        return str;
    }

    public static boolean f0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ry7 ry7Var = (ry7) arrayList.get(i2);
            if (i < ry7Var.a) {
                return false;
            }
            i = ry7Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String k0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] c0 = c0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(of6.a0(null, null, 2131752732, lhc.r(user)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = c0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, of6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (f0(arrayList)) {
                sb.append(of6.M0(2131752714, null));
            } else if (arrayList.isEmpty()) {
                sb.append(of6.M0(2131752718, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    ry7 ry7Var = (ry7) arrayList.get(i3);
                    sb.append(ry7.a(ry7Var.a));
                    sb.append(" - ");
                    sb.append(ry7.a(ry7Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = uyb.b(i).a(tL_businessWorkHours.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            uyb.b(i);
            sb.append(of6.a0(null, null, 2131752733, uyb.e(a, true)));
        }
        return sb.toString();
    }

    public final void Z(int i) {
        if ((this.f[i].isEmpty() ? null : (ry7) z00.g(1, this.f[i])) != null) {
            int i2 = (i + 6) % 7;
            ry7 ry7Var = this.f[i2].isEmpty() ? null : (ry7) z00.g(1, this.f[i2]);
            if (ry7Var == null || ry7Var.b <= 1439) {
                return;
            }
            ry7Var.b = 1439;
            if (ry7Var.a >= 1439) {
                this.f[i2].remove(ry7Var);
            }
            View I1 = this.a.I1(i2);
            if (I1 instanceof pt7) {
                ((pt7) I1).setValue(d0(this.f[i2]));
            } else {
                this.a.g3.O(true);
            }
        }
    }

    public final void a0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(e0(), z);
    }

    public final void b0(ArrayList arrayList) {
        String M0 = of6.M0(2131752737, null);
        String M02 = of6.M0(2131752722, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.k = R.raw.biz_clock;
        arrayList.add(becVar);
        bec i = bec.i(-1, of6.M0(2131752702, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(bec.C(-100, null));
        if (!this.d) {
            return;
        }
        cq1.o(2131752737, null, arrayList);
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = this.f;
            if (i2 >= arrayListArr.length) {
                arrayList.add(bec.C(-101, null));
                arrayList.add(bec.f(of6.M0(2131752701, null), uyb.b(this.currentAccount).d(this.n, false), -2));
                arrayList.add(bec.C(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, of6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String d0 = d0(this.f[i2]);
            bec becVar2 = new bec(5);
            becVar2.d = i2;
            becVar2.m = str;
            becVar2.n = d0;
            becVar2.M(!this.f[i2].isEmpty());
            arrayList.add(becVar2);
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131752737, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 14));
        this.b = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        pfc pfcVar = new pfc(this, new yw4((Object) this, (byte) 24), new zp6(this, (byte) 23), null);
        this.a = pfcVar;
        pfcVar.y1();
        pfc pfcVar2 = this.a;
        pfcVar2.g3.r = false;
        pfcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i == ds7.E0) {
            j0();
            return;
        }
        if (i == ds7.s3) {
            if (this.e == null) {
                this.n = uyb.b(this.currentAccount).c();
            }
            pfc pfcVar = this.a;
            if (pfcVar == null || (kfcVar = pfcVar.g3) == null) {
                return;
            }
            kfcVar.O(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e0() {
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
                    ry7 ry7Var = (ry7) this.e[i].get(i2);
                    ry7 ry7Var2 = (ry7) this.f[i].get(i2);
                    if (ry7Var.a != ry7Var2.a || ry7Var.b != ry7Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
        }
        return false;
    }

    public final /* synthetic */ void g0(View view, String str) {
        uyb b = uyb.b(this.currentAccount);
        this.n = str;
        ((pqb) view).w(b.d(str, false), true);
        a0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            b41.e0(tL_error);
        } else {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                if (getParentActivity() != null) {
                    this.b.b(false);
                    ttb.x(null, 2131743520, b41.b0(this), null);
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

    public final void i0() {
        if (this.b.y.f) {
            return;
        }
        if (!e0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        ry7 ry7Var = (ry7) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = ry7Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + ry7Var.b;
                        arrayList.add(tL_businessWeeklyOpen);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            TL_account.TL_businessWorkHours tL_businessWorkHours = new TL_account.TL_businessWorkHours();
            tL_businessWorkHours.timezone_id = this.n;
            tL_businessWorkHours.weekly_open.addAll(arrayList);
            updatebusinessworkhours.flags |= 1;
            updatebusinessworkhours.business_work_hours = tL_businessWorkHours;
            if (Y1 != null) {
                Y1.flags2 |= 1;
                Y1.business_work_hours = tL_businessWorkHours;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -2;
            Y1.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(updatebusinessworkhours, new f55(this, (byte) 16));
        getMessagesStorage().l2(Y1, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        kfc kfcVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().n3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = Y1.business_work_hours;
        boolean z = tL_businessWorkHours != null;
        this.d = z;
        if (!z) {
            String c = uyb.b(this.currentAccount).c();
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
                    this.f[i].add(new ry7(0, 1439));
                }
                i++;
            }
        } else {
            String str = tL_businessWorkHours.timezone_id;
            this.n = str;
            this.h = str;
            this.e = c0(tL_businessWorkHours.weekly_open);
            this.f = c0(Y1.business_work_hours.weekly_open);
        }
        pfc pfcVar = this.a;
        if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
            kfcVar.O(true);
        }
        a0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        uyb.b(this.currentAccount).g();
        this.n = uyb.b(this.currentAccount).c();
        getNotificationCenter().b(this, ds7.E0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.E0);
        super.onFragmentDestroy();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
