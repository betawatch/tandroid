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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q28 extends e implements uv7 {
    public t4f a;
    public pta b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public q28() {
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
            bsb bsbVar = (bsb) arrayList.get(i3);
            int i4 = bsbVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new p28(i5, (bsbVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                bsb bsbVar2 = (bsb) arrayList.get(i11);
                if (bsbVar2.start_minute <= i10 && (i = bsbVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((p28) h50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((p28) h50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((p28) arrayList2.get(0)).a < min - 1440) {
                    min = ((p28) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new p28(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    p28 p28Var = (p28) h50.g(1, arrayListArr[i6]);
                    p28 p28Var2 = (p28) arrayListArr[i13].get(0);
                    int i14 = p28Var.b;
                    if (i14 > 1440 && i14 - 1439 == p28Var2.a) {
                        p28Var.b = 1439;
                        p28Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return ki6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return ki6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            p28 p28Var = (p28) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + p28.a(p28Var.a) + " - " + p28.a(p28Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            p28 p28Var = (p28) arrayList.get(i2);
            if (i < p28Var.a) {
                return false;
            }
            i = p28Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String s0(int i, qzc qzcVar, csb csbVar) {
        if (csbVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(csbVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (qzcVar != null) {
            sb.append(ki6.a0(null, null, 2131752702, n6f.r(qzcVar)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = k0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ki6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(ki6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(ki6.M0(2131752688, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    p28 p28Var = (p28) arrayList.get(i3);
                    sb.append(p28.a(p28Var.a));
                    sb.append(" - ");
                    sb.append(p28.a(p28Var.b));
                }
            }
            sb.append("\n");
        }
        ksc a = coe.b(i).a(csbVar.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            coe.b(i);
            sb.append(ki6.a0(null, null, 2131752703, coe.d(a, true)));
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 14));
        this.b = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t4f t4fVar = new t4f(this, new iz4((Object) this, (byte) 25), new vl6(this, (byte) 27), null);
        this.a = t4fVar;
        t4fVar.z1();
        t4f t4fVar2 = this.a;
        t4fVar2.j3.r = false;
        t4fVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        r0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i == yv7.G0) {
            r0();
            return;
        }
        if (i == yv7.x3) {
            if (this.e == null) {
                this.n = coe.b(this.currentAccount).c();
            }
            t4f t4fVar = this.a;
            if (t4fVar == null || (o4fVar = t4fVar.j3) == null) {
                return;
            }
            o4fVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i) {
        if ((this.f[i].isEmpty() ? null : (p28) h50.g(1, this.f[i])) != null) {
            int i2 = (i + 6) % 7;
            p28 p28Var = this.f[i2].isEmpty() ? null : (p28) h50.g(1, this.f[i2]);
            if (p28Var == null || p28Var.b <= 1439) {
                return;
            }
            p28Var.b = 1439;
            if (p28Var.a >= 1439) {
                this.f[i2].remove(p28Var);
            }
            View K1 = this.a.K1(i2);
            if (K1 instanceof kx7) {
                ((kx7) K1).setValue(l0(this.f[i2]));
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
        String M0 = ki6.M0(2131752707, null);
        String M02 = ki6.M0(2131752692, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.k = R.raw.biz_clock;
        arrayList.add(d3fVar);
        d3f i = d3f.i(-1, ki6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(d3f.D(-100, null));
        if (!this.d) {
            return;
        }
        arrayList.add(d3f.v(ki6.M0(2131752707, null)));
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = this.f;
            if (i2 >= arrayListArr.length) {
                arrayList.add(d3f.D(-101, null));
                arrayList.add(d3f.f(ki6.M0(2131752671, null), coe.b(this.currentAccount).e(this.n, false), -2));
                arrayList.add(d3f.D(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ki6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String l0 = l0(this.f[i2]);
            d3f d3fVar2 = new d3f(5);
            d3fVar2.d = i2;
            d3fVar2.m = str;
            d3fVar2.n = l0;
            d3fVar2.N(!this.f[i2].isEmpty());
            arrayList.add(d3fVar2);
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
                    p28 p28Var = (p28) this.e[i].get(i2);
                    p28 p28Var2 = (p28) this.f[i].get(i2);
                    if (p28Var.a != p28Var2.a || p28Var.b != p28Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
        }
        return false;
    }

    public final /* synthetic */ void o0(View view, String str) {
        coe b = coe.b(this.currentAccount);
        this.n = str;
        ((tfe) view).w(b.e(str, false), true);
        i0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        coe.b(this.currentAccount).g();
        this.n = coe.b(this.currentAccount).c();
        getNotificationCenter().b(this, yv7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        super.onFragmentDestroy();
        q0();
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            u41.e0(tL_error);
        } else {
            if (emb.d(hqb.a, tLObject)) {
                if (getParentActivity() != null) {
                    this.b.b(false);
                    emb.w(null, 2131743328, u41.b0(this), null);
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
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        dnd dndVar = new dnd();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        p28 p28Var = (p28) arrayListArr[i].get(i2);
                        bsb bsbVar = new bsb();
                        int i3 = i * 1440;
                        bsbVar.start_minute = p28Var.a + i3;
                        bsbVar.end_minute = i3 + p28Var.b;
                        arrayList.add(bsbVar);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            csb csbVar = new csb();
            csbVar.timezone_id = this.n;
            csbVar.weekly_open.addAll(arrayList);
            dndVar.business_work_hours = csbVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = csbVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(dndVar, new wj5(this, (byte) 14));
        getMessagesStorage().q2(c2, false);
    }

    public final void r0() {
        o4f o4fVar;
        if (this.c) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        csb csbVar = c2.business_work_hours;
        boolean z = csbVar != null;
        this.d = z;
        if (!z) {
            String c = coe.b(this.currentAccount).c();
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
                    this.f[i].add(new p28(0, 1439));
                }
                i++;
            }
        } else {
            String str = csbVar.timezone_id;
            this.n = str;
            this.h = str;
            this.e = k0(csbVar.weekly_open);
            this.f = k0(c2.business_work_hours.weekly_open);
        }
        t4f t4fVar = this.a;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
        i0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
