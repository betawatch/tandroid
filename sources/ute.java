// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ute extends mgf {
    public String h;
    public byte n;
    public boolean r;
    public String s;
    public String[] e = new String[0];
    public fcf[] f = new fcf[0];
    public final tte w = new tte(this, 1);

    public static String[] l0(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = dp3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        dp3.d(linkedHashMap, i);
        dp3.b(linkedHashMap);
        dp3.e(linkedHashMap);
        if (context != null) {
            dp3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String i3 = LocalTranslate.i((String) obj);
            if (i3 != null && !arrayList.contains(i3)) {
                arrayList.add(i3);
            }
        }
        String[] strArr = cf6.a;
        for (int i4 = 0; i4 < 82; i4++) {
            String str = strArr[i4];
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String m0() {
        String i;
        String D0 = paf.D0();
        String A0 = paf.A0(paf.H0(D0, null, null));
        if (!LocalTranslate.g() || (i = LocalTranslate.i(D0)) == null) {
            return A0;
        }
        if (cf6.x(i) != null) {
            A0 = cf6.w(cf6.v(i), i);
        }
        if (!cf6.d(cf6.u(i))) {
            long m = cf6.m(cf6.u(i));
            return m > 0 ? rf6.a0(null, null, 2131748366, A0, pm.j0(m, false, false)) : A0;
        }
        long j = cf6.p(cf6.u(i))[1];
        return rf6.a0(null, null, 2131748367, A0, Integer.valueOf(j > 0 ? Math.round((r0[0] * 100.0f) / j) : 0));
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        String[] l0 = l0(context, this.currentAccount);
        this.e = l0;
        this.f = new fcf[l0.length];
        int i = 0;
        while (true) {
            String[] strArr = this.e;
            if (i >= strArr.length) {
                n0(false);
                this.fragmentView = super.createView(context);
                this.a.z1();
                this.a.setSectionsDrawBackground(true);
                cf6.a(this.w);
                cf6.q();
                return this.fragmentView;
            }
            String str = strArr[i];
            fcf[] fcfVarArr = this.f;
            Context context2 = context;
            fcf fcfVar = new fcf(context2, str, cf6.s(str), true, false);
            fcfVarArr[i] = fcfVar;
            fcfVar.setChecked(true);
            fcfVar.f0 = new av2(str, (byte) 9);
            fcfVar.setOnClickListener(new nea(fcfVar, (byte) 25));
            i++;
            context = context2;
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        String format;
        boolean g = LocalTranslate.g();
        if (LocalTranslate.h()) {
            kgfVar.V();
            arrayList.add(aff.v(rf6.M0(2131748391, null)));
            aff y = aff.y(1, rf6.M0(2131744694, null));
            y.N(g);
            arrayList.add(y);
            aff y2 = aff.y(2, rf6.M0(2131744698, null));
            y2.N(!g);
            arrayList.add(y2);
            kgfVar.U();
            arrayList.add(aff.E(rf6.M0(2131748390, null)));
        }
        boolean equals = "disabled".equals((String) getMessagesController().r4.b3.g);
        boolean z = !"disabled".equals((String) getMessagesController().r4.c3.g) && (g || !getMessagesController().R3());
        if (!equals || z) {
            kgfVar.V();
        }
        if (!equals) {
            aff i = aff.i(4, rf6.M0(2131744850, null));
            i.N(getMessagesController().o4.w());
            arrayList.add(i);
        }
        if (z) {
            aff i2 = aff.i(5, rf6.M0(2131744849, null));
            i2.N(getMessagesController().o4.y());
            i2.u = (g || getUserConfig().p()) ? false : true;
            arrayList.add(i2);
        }
        if (!equals || z) {
            kgfVar.U();
            arrayList.add(aff.E(null));
        }
        kgfVar.V();
        String M0 = rf6.M0(2131743366, null);
        String valueOf = String.valueOf(m0());
        this.s = valueOf;
        arrayList.add(aff.f(M0, valueOf, 3));
        if (getMessagesController().o4.w() || getMessagesController().o4.y()) {
            String M02 = rf6.M0(2131751281, null);
            HashSet j0 = mi9.j0();
            if (j0.isEmpty()) {
                format = "";
            } else if (j0.size() == 1) {
                format = paf.A0(paf.H0((String) j0.iterator().next(), new boolean[1], null));
            } else if (j0.size() <= 2) {
                StringBuilder sb = new StringBuilder();
                Iterator it = j0.iterator();
                while (it.hasNext()) {
                    String A0 = paf.A0(paf.H0((String) it.next(), new boolean[1], null));
                    if (A0 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(A0);
                    }
                }
                format = sb.toString();
            } else {
                format = String.format(rf6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
            }
            arrayList.add(aff.f(M02, format, 6));
        }
        kgfVar.U();
        arrayList.add(aff.E(rf6.M0(2131743367, null)));
        this.r = cf6.c();
        if (g) {
            kgfVar.V();
            arrayList.add(aff.u(7, rf6.M0(2131748392, null)));
            int i3 = 0;
            while (true) {
                fcf[] fcfVarArr = this.f;
                if (i3 >= fcfVarArr.length) {
                    break;
                }
                fcfVarArr[i3].setDivider(i3 < fcfVarArr.length - 1 || this.r);
                arrayList.add(aff.j(i3 + 100, this.f[i3]));
                i3++;
            }
            if (this.r) {
                aff e = aff.e(8, rf6.M0(2131748395, null));
                e.s = true;
                arrayList.add(e);
            }
            kgfVar.U();
            arrayList.add(aff.E(null));
        }
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131748686, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        int i2 = ws7.F1;
        switch (i) {
            case 1:
            case 2:
                boolean z = i == 1;
                if (z != LocalTranslate.g()) {
                    gg7.g1().edit().putBoolean("translate_on_device", z).apply();
                    cf6.n();
                    if (!z) {
                        LocalTranslate.j();
                    }
                    getMessagesController().o4.K();
                    break;
                } else {
                    return;
                }
            case 3:
                presentFragment(new hcf(null));
                return;
            case 4:
                getMessagesController().o4.R(!getMessagesController().o4.w());
                ws7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 5:
                boolean y = getMessagesController().o4.y();
                boolean z2 = !y;
                if (!y && !LocalTranslate.g() && !getUserConfig().p()) {
                    showDialog(new gq8((e) this, 13, false));
                    return;
                } else {
                    getMessagesController().o4.Q(z2);
                    ws7.f(this.currentAccount).k(i2, new Object[0]);
                    break;
                }
            case 6:
                presentFragment(new mi9());
                return;
            case 7:
            default:
                return;
            case 8:
                String[] strArr = cf6.a;
                LocalTranslate.j();
                File[] listFiles = cf6.f().listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        file.delete();
                    }
                }
                SharedPreferences.Editor edit = gg7.g1().edit();
                for (String str : gg7.g1().getAll().keySet()) {
                    if (str.startsWith("ltr_stamp_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                cf6.n();
                os2.v(null, 2131748394, j41.b0(this), R.raw.ic_delete, 36);
                for (fcf fcfVar : this.f) {
                    fcfVar.e();
                }
                break;
        }
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0029, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0027, code lost:
    
        if (r0 == 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        int i;
        int J1;
        if (this.a == null || !isLastFragment()) {
            return;
        }
        if (this.h != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.e;
                if (i2 >= strArr.length) {
                    break;
                }
                if (strArr[i2].equals(this.h)) {
                    i = i2 + 100;
                    break;
                }
                i2++;
            }
        } else {
            i = this.n;
        }
        if (i == 0 || (J1 = this.a.J1(i)) < 0) {
            return;
        }
        this.h = null;
        this.n = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof l86;
        za zaVar = this.a;
        if (z) {
            ((l86) zaVar.getLayoutManager()).g1(J1, pm.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        pm.i3(new uh7((Object) this, i, (byte) 29), 200L);
    }

    public final void n0(boolean z) {
        HashSet hashSet = new HashSet();
        Iterator it = mi9.j0().iterator();
        while (it.hasNext()) {
            String i = LocalTranslate.i((String) it.next());
            if (i != null) {
                hashSet.add(i);
            }
        }
        for (int i2 = 0; i2 < this.f.length; i2++) {
            String[] strArr = this.e;
            if (i2 >= strArr.length) {
                return;
            }
            float f = hashSet.contains(strArr[i2]) ? 0.65f : 1.0f;
            fcf[] fcfVarArr = this.f;
            if (z) {
                fcfVarArr[i2].animate().alpha(f).setDuration(220L).start();
            } else {
                fcfVarArr[i2].setAlpha(f);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        cf6.m.remove(this.w);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        kgf kgfVar;
        super.onResume();
        za zaVar = this.a;
        byte b = 0;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(false);
        }
        n0(true);
        pm.i3(new tte(this, b), 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            k0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
