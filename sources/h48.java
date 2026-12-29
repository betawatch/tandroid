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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h48 extends e implements ax7 {
    public l8f a;
    public jva b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public h48() {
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
            jub jubVar = (jub) arrayList.get(i3);
            int i4 = jubVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new g48(i5, (jubVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                jub jubVar2 = (jub) arrayList.get(i11);
                if (jubVar2.start_minute <= i10 && (i = jubVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((g48) h50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((g48) h50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((g48) arrayList2.get(0)).a < min - 1440) {
                    min = ((g48) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new g48(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    g48 g48Var = (g48) h50.g(1, arrayListArr[i6]);
                    g48 g48Var2 = (g48) arrayListArr[i13].get(0);
                    int i14 = g48Var.b;
                    if (i14 > 1440 && i14 - 1439 == g48Var2.a) {
                        g48Var.b = 1439;
                        g48Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return fj6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return fj6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            g48 g48Var = (g48) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + g48.a(g48Var.a) + " - " + g48.a(g48Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g48 g48Var = (g48) arrayList.get(i2);
            if (i < g48Var.a) {
                return false;
            }
            i = g48Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String s0(int i, k2d k2dVar, kub kubVar) {
        if (kubVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(kubVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (k2dVar != null) {
            sb.append(fj6.a0(null, null, 2131752702, faf.r(k2dVar)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = k0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, fj6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(fj6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(fj6.M0(2131752688, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    g48 g48Var = (g48) arrayList.get(i3);
                    sb.append(g48.a(g48Var.a));
                    sb.append(" - ");
                    sb.append(g48.a(g48Var.b));
                }
            }
            sb.append("\n");
        }
        dvc a = dre.b(i).a(kubVar.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            dre.b(i);
            sb.append(fj6.a0(null, null, 2131752703, dre.d(a, true)));
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 15));
        this.b = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        l8f l8fVar = new l8f(this, new jz4((Object) this, (byte) 25), new c18(this, (byte) 1), null);
        this.a = l8fVar;
        l8fVar.z1();
        l8f l8fVar2 = this.a;
        l8fVar2.j3.r = false;
        l8fVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        r0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if (i == ex7.G0) {
            r0();
            return;
        }
        if (i == ex7.x3) {
            if (this.e == null) {
                this.n = dre.b(this.currentAccount).c();
            }
            l8f l8fVar = this.a;
            if (l8fVar == null || (f8fVar = l8fVar.j3) == null) {
                return;
            }
            f8fVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i) {
        if ((this.f[i].isEmpty() ? null : (g48) h50.g(1, this.f[i])) != null) {
            int i2 = (i + 6) % 7;
            g48 g48Var = this.f[i2].isEmpty() ? null : (g48) h50.g(1, this.f[i2]);
            if (g48Var == null || g48Var.b <= 1439) {
                return;
            }
            g48Var.b = 1439;
            if (g48Var.a >= 1439) {
                this.f[i2].remove(g48Var);
            }
            View K1 = this.a.K1(i2);
            if (K1 instanceof qy7) {
                ((qy7) K1).setValue(l0(this.f[i2]));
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
        String M0 = fj6.M0(2131752707, null);
        String M02 = fj6.M0(2131752692, null);
        v6f v6fVar = new v6f(2);
        v6fVar.m = M0;
        v6fVar.p = M02;
        v6fVar.k = R.raw.biz_clock;
        arrayList.add(v6fVar);
        v6f i = v6f.i(-1, fj6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(v6f.D(-100, null));
        if (!this.d) {
            return;
        }
        arrayList.add(v6f.v(fj6.M0(2131752707, null)));
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = this.f;
            if (i2 >= arrayListArr.length) {
                arrayList.add(v6f.D(-101, null));
                arrayList.add(v6f.f(fj6.M0(2131752671, null), dre.b(this.currentAccount).e(this.n, false), -2));
                arrayList.add(v6f.D(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, fj6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String l0 = l0(this.f[i2]);
            v6f v6fVar2 = new v6f(5);
            v6fVar2.d = i2;
            v6fVar2.m = str;
            v6fVar2.n = l0;
            v6fVar2.N(!this.f[i2].isEmpty());
            arrayList.add(v6fVar2);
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
                    g48 g48Var = (g48) this.e[i].get(i2);
                    g48 g48Var2 = (g48) this.f[i].get(i2);
                    if (g48Var.a != g48Var2.a || g48Var.b != g48Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
        }
        return false;
    }

    public final /* synthetic */ void o0(View view, String str) {
        dre b = dre.b(this.currentAccount);
        this.n = str;
        ((pie) view).w(b.e(str, false), true);
        i0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dre.b(this.currentAccount).g();
        this.n = dre.b(this.currentAccount).c();
        getNotificationCenter().b(this, ex7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.G0);
        super.onFragmentDestroy();
        q0();
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            v41.e0(tL_error);
        } else {
            if (mob.d(psb.a, tLObject)) {
                if (getParentActivity() != null) {
                    this.b.b(false);
                    mob.w(null, 2131743294, v41.b0(this), null);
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
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        ypd ypdVar = new ypd();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        g48 g48Var = (g48) arrayListArr[i].get(i2);
                        jub jubVar = new jub();
                        int i3 = i * 1440;
                        jubVar.start_minute = g48Var.a + i3;
                        jubVar.end_minute = i3 + g48Var.b;
                        arrayList.add(jubVar);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            kub kubVar = new kub();
            kubVar.timezone_id = this.n;
            kubVar.weekly_open.addAll(arrayList);
            ypdVar.business_work_hours = kubVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = kubVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(ypdVar, new yj5(this, (byte) 14));
        getMessagesStorage().r2(c2, false);
    }

    public final void r0() {
        f8f f8fVar;
        if (this.c) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        kub kubVar = c2.business_work_hours;
        boolean z = kubVar != null;
        this.d = z;
        if (!z) {
            String c = dre.b(this.currentAccount).c();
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
                    this.f[i].add(new g48(0, 1439));
                }
                i++;
            }
        } else {
            String str = kubVar.timezone_id;
            this.n = str;
            this.h = str;
            this.e = k0(kubVar.weekly_open);
            this.f = k0(c2.business_work_hours.weekly_open);
        }
        l8f l8fVar = this.a;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
        }
        i0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
