// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hx7 extends e implements fq7 {
    public final /* synthetic */ byte a = 0;
    public ogf b;
    public boolean c;
    public String d;
    public String e;
    public boolean f;
    public View h;
    public Object n;
    public Serializable r;

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.util.ArrayList[]] */
    public hx7() {
        super(null);
        this.n = null;
        this.r = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] j0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            hib hibVar = (hib) arrayList.get(i3);
            int i4 = hibVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new gx7(i5, (hibVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                hib hibVar2 = (hib) arrayList.get(i11);
                if (hibVar2.start_minute <= i10 && (i = hibVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((gx7) b50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((gx7) b50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((gx7) arrayList2.get(0)).a < min - 1440) {
                    min = ((gx7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new gx7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    gx7 gx7Var = (gx7) b50.g(1, arrayListArr[i6]);
                    gx7 gx7Var2 = (gx7) arrayListArr[i13].get(0);
                    int i14 = gx7Var.b;
                    if (i14 > 1440 && i14 - 1439 == gx7Var2.a) {
                        gx7Var.b = 1439;
                        gx7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String k0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return md6.M0(2131752698, null);
        }
        if (m0(arrayList)) {
            return md6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            gx7 gx7Var = (gx7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + gx7.a(gx7Var.a) + " - " + gx7.a(gx7Var.b);
        }
        return str;
    }

    public static boolean m0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gx7 gx7Var = (gx7) arrayList.get(i2);
            if (i < gx7Var.a) {
                return false;
            }
            i = gx7Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String u0(int i, w8d w8dVar, iib iibVar) {
        if (iibVar == null) {
            return null;
        }
        ArrayList[] j0 = j0(iibVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (w8dVar != null) {
            sb.append(md6.a0(null, null, 2131752702, hif.r(w8dVar)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = j0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, md6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (m0(arrayList)) {
                sb.append(md6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(md6.M0(2131752688, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    gx7 gx7Var = (gx7) arrayList.get(i3);
                    sb.append(gx7.a(gx7Var.a));
                    sb.append(" - ");
                    sb.append(gx7.a(gx7Var.b));
                }
            }
            sb.append("\n");
        }
        p1d a = e0f.b(i).a(iibVar.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            e0f.b(i);
            sb.append(md6.a0(null, null, 2131752703, e0f.d(a, true)));
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(md6.M0(2131752707, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 17));
                this.h = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
                g0(false);
                FrameLayout frameLayout = new FrameLayout(context);
                ogf ogfVar = new ogf(this, new zu4((Object) this, (byte) 25), new ws7(this, (byte) 3), null);
                this.b = ogfVar;
                ogfVar.z1();
                ogf ogfVar2 = this.b;
                ogfVar2.j3.r = false;
                ogfVar2.setSectionsDrawBackground(true);
                frameLayout.addView(this.b, f2i.c(-1.0f, -1));
                t0();
                this.fragmentView = frameLayout;
                return frameLayout;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(md6.M0(2131743465, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, b));
                zja a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
                a.O();
                a.H0 = new m30(this, (byte) 24);
                a.setSearchFieldHint(md6.M0(2131745365, null));
                FrameLayout frameLayout2 = new FrameLayout(context);
                ogf ogfVar3 = new ogf(this, new kxa(this, (byte) 8), new d4b((Object) this, (byte) 10), null);
                this.b = ogfVar3;
                ogfVar3.z1();
                this.b.setSectionsDrawBackground(true);
                frameLayout2.addView(this.b, f2i.c(-1.0f, -1));
                this.b.setOnScrollListener(new uha(this, (byte) 12));
                LinearLayout linearLayout = new LinearLayout(context);
                this.h = linearLayout;
                linearLayout.setOrientation(1);
                ((LinearLayout) this.h).setMinimumHeight(pm.M(500.0f));
                vf0 vf0Var = new vf0(context);
                vf0Var.getImageReceiver().C1 = false;
                ut6.e0(this.currentAccount).g2(vf0Var, "RestrictedEmoji", "🌖", "130_130");
                ((LinearLayout) this.h).addView(vf0Var, f2i.t(jq7.N1, jq7.N1, 49, 0, 42, 0, 12));
                TextView textView = new TextView(context);
                textView.setText(md6.M0(2131743466, null));
                fwe.X(textView, eve.s6, this.resourceProvider);
                textView.setTextSize(1, 15.0f);
                ((LinearLayout) this.h).addView(textView, f2i.t(-2, -2, 49, 0, 0, 0, 0));
                this.fragmentView = frameLayout2;
                return frameLayout2;
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        ogf ogfVar;
        jgf jgfVar2;
        switch (this.a) {
            case 0:
                if (i != 70) {
                    if (i == 221) {
                        if (((ArrayList[]) this.n) == null) {
                            this.e = e0f.b(this.currentAccount).c();
                        }
                        ogf ogfVar2 = this.b;
                        if (ogfVar2 != null && (jgfVar = ogfVar2.j3) != null) {
                            jgfVar.O(true);
                            break;
                        }
                    }
                } else {
                    t0();
                    break;
                }
                break;
            default:
                if (i == 221 && (ogfVar = this.b) != null && (jgfVar2 = ogfVar.j3) != null) {
                    jgfVar2.O(true);
                    break;
                }
                break;
        }
    }

    public final void e0(int i) {
        if ((((ArrayList[]) this.r)[i].isEmpty() ? null : (gx7) b50.g(1, ((ArrayList[]) this.r)[i])) != null) {
            int i2 = (i + 6) % 7;
            gx7 gx7Var = ((ArrayList[]) this.r)[i2].isEmpty() ? null : (gx7) b50.g(1, ((ArrayList[]) this.r)[i2]);
            if (gx7Var == null || gx7Var.b <= 1439) {
                return;
            }
            gx7Var.b = 1439;
            if (gx7Var.a >= 1439) {
                ((ArrayList[]) this.r)[i2].remove(gx7Var);
            }
            View K1 = this.b.K1(i2);
            if (K1 instanceof vr7) {
                ((vr7) K1).setValue(k0(((ArrayList[]) this.r)[i2]));
            } else {
                this.b.j3.O(true);
            }
        }
    }

    public final void g0(boolean z) {
        if (((vja) this.h) == null) {
            return;
        }
        ((vja) this.h).a(l0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    public final void h0(ArrayList arrayList) {
        String M0 = md6.M0(2131752707, null);
        String M02 = md6.M0(2131752692, null);
        zef zefVar = new zef(2);
        zefVar.m = M0;
        zefVar.p = M02;
        zefVar.k = R.raw.biz_clock;
        arrayList.add(zefVar);
        zef i = zef.i(-1, md6.M0(2131752672, null));
        i.N(this.f);
        arrayList.add(i);
        arrayList.add(zef.D(-100, null));
        if (!this.f) {
            return;
        }
        arrayList.add(zef.v(md6.M0(2131752707, null)));
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = (ArrayList[]) this.r;
            if (i2 >= arrayListArr.length) {
                arrayList.add(zef.D(-101, null));
                arrayList.add(zef.f(md6.M0(2131752671, null), e0f.b(this.currentAccount).e(this.e, false), -2));
                arrayList.add(zef.D(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, md6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String k0 = k0(((ArrayList[]) this.r)[i2]);
            zef zefVar2 = new zef(5);
            zefVar2.d = i2;
            zefVar2.m = str;
            zefVar2.n = k0;
            zefVar2.N(!((ArrayList[]) this.r)[i2].isEmpty());
            arrayList.add(zefVar2);
            i2++;
        }
    }

    public final void i0(ArrayList arrayList, jgf jgfVar) {
        boolean z = this.c && !TextUtils.isEmpty(this.d);
        e0f b = e0f.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            jgfVar.V();
            String M0 = md6.M0(2131743469, null);
            zef zefVar = new zef(9);
            zefVar.d = -1;
            zefVar.m = M0;
            zefVar.N(this.f);
            arrayList.add(zefVar);
            jgfVar.U();
            arrayList.add(zef.E(md6.a0(null, null, 2131743468, b.e((String) this.r, true))));
        }
        jgfVar.V();
        if (!z) {
            arrayList.add(zef.v(md6.M0(2131743467, null)));
        }
        int i = 0;
        boolean z2 = true;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            p1d p1dVar = (p1d) arrayList2.get(i);
            CharSequence d = e0f.d(p1dVar, false);
            if (z) {
                String replace = pm.N3(p1dVar.name).toLowerCase().replace("/", " ");
                String lowerCase = pm.N3(this.d).toLowerCase();
                if (sr2.A(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = pm.y1(d, this.d, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = e0f.f(p1dVar);
            zef zefVar2 = new zef(10);
            zefVar2.d = i;
            zefVar2.m = d;
            zefVar2.o = f;
            zefVar2.N(TextUtils.equals(p1dVar.id, (String) this.r));
            zefVar2.g = !this.f || z;
            arrayList.add(zefVar2);
            z2 = false;
            i++;
        }
        jgfVar.U();
        if (z2) {
            arrayList.add(zef.m((LinearLayout) this.h));
        } else {
            arrayList.add(zef.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    public final boolean l0() {
        if ((((ArrayList[]) this.n) != null) != this.f || !TextUtils.equals(this.d, this.e)) {
            return true;
        }
        if (((ArrayList[]) this.n) != null && this.f) {
            if (((ArrayList[]) this.r) == null) {
                return true;
            }
            int i = 0;
            loop0: while (true) {
                ArrayList[] arrayListArr = (ArrayList[]) this.n;
                if (i >= arrayListArr.length) {
                    break;
                }
                if (arrayListArr[i].size() != ((ArrayList[]) this.r)[i].size()) {
                    return true;
                }
                for (int i2 = 0; i2 < ((ArrayList[]) this.r)[i].size(); i2++) {
                    gx7 gx7Var = (gx7) ((ArrayList[]) this.n)[i].get(i2);
                    gx7 gx7Var2 = (gx7) ((ArrayList[]) this.r)[i].get(i2);
                    if (gx7Var.a != gx7Var2.a || gx7Var.b != gx7Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void n0(View view, String str) {
        e0f b = e0f.b(this.currentAccount);
        this.e = str;
        ((wre) view).w(b.e(str, false), true);
        g0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        switch (this.a) {
            case 0:
                e0f.b(this.currentAccount).g();
                this.e = e0f.b(this.currentAccount).c();
                getNotificationCenter().b(this, 70);
                break;
            default:
                String c = e0f.b(this.currentAccount).c();
                this.e = c;
                this.f = TextUtils.equals(c, (String) this.r);
                getNotificationCenter().b(this, jq7.x3);
                break;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 0:
                getNotificationCenter().n(this, 70);
                super.onFragmentDestroy();
                s0();
                break;
            default:
                getNotificationCenter().n(this, jq7.x3);
                super.onFragmentDestroy();
                break;
        }
    }

    public final void p0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar != null) {
            ((vja) this.h).b(false);
            d41.c0(bvbVar);
        } else {
            if (dja.b(xfb.a, tLObject)) {
                if (getParentActivity() != null) {
                    ((vja) this.h).b(false);
                    dja.u(null, 2131743230, d41.b0(this), null);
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

    public final void r0(zef zefVar, View view) {
        if (zefVar.d == -1) {
            boolean z = this.f;
            this.f = !z;
            if (!z) {
                String str = this.e;
                this.r = str;
                m55 m55Var = (m55) this.n;
                if (m55Var != null) {
                    m55Var.a(str);
                }
            }
            ((ase) view).setChecked(this.f);
            this.b.j3.O(true);
            return;
        }
        if (view.isEnabled()) {
            e0f b = e0f.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = zefVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    p1d p1dVar = (p1d) arrayList.get(zefVar.d);
                    this.f = false;
                    String str2 = p1dVar.id;
                    this.r = str2;
                    m55 m55Var2 = (m55) this.n;
                    if (m55Var2 != null) {
                        m55Var2.a(str2);
                    }
                    if (this.c) {
                        this.simpleActionBar.y(true);
                    }
                    this.b.j3.O(true);
                }
            }
        }
    }

    public final void s0() {
        if (((vja) this.h).y.f) {
            return;
        }
        if (!l0()) {
            finishFragment();
            return;
        }
        ((vja) this.h).b(true);
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        fzd fzdVar = new fzd();
        ArrayList[] arrayListArr = (ArrayList[]) this.r;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        gx7 gx7Var = (gx7) arrayListArr[i].get(i2);
                        hib hibVar = new hib();
                        int i3 = i * 1440;
                        hibVar.start_minute = gx7Var.a + i3;
                        hibVar.end_minute = i3 + gx7Var.b;
                        arrayList.add(hibVar);
                    }
                }
            }
        }
        if (this.f && !arrayList.isEmpty()) {
            iib iibVar = new iib();
            iibVar.timezone_id = this.e;
            iibVar.weekly_open.addAll(arrayList);
            fzdVar.business_work_hours = iibVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = iibVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(fzdVar, new df5(this, (byte) 14));
        getMessagesStorage().r2(c2, false);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [java.io.Serializable, java.util.ArrayList[]] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Serializable, java.util.ArrayList[]] */
    public final void t0() {
        jgf jgfVar;
        if (this.c) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        iib iibVar = c2.business_work_hours;
        boolean z = iibVar != null;
        this.f = z;
        if (!z) {
            String c = e0f.b(this.currentAccount).c();
            this.e = c;
            this.d = c;
            this.n = null;
            this.r = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = (ArrayList[]) this.r;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    ((ArrayList[]) this.r)[i].add(new gx7(0, 1439));
                }
                i++;
            }
        } else {
            String str = iibVar.timezone_id;
            this.e = str;
            this.d = str;
            this.n = j0(iibVar.weekly_open);
            this.r = j0(c2.business_work_hours.weekly_open);
        }
        ogf ogfVar = this.b;
        if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
            jgfVar.O(true);
        }
        g0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }

    public /* synthetic */ hx7(Bundle bundle) {
        super(bundle);
    }
}
