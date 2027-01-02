// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class icf extends lgf {
    public String e;
    public String f;
    public ArrayList r;
    public String[] h = new String[0];
    public gcf[] n = new gcf[0];
    public final t9f s = new t9f(this, (byte) 7);

    public icf(String str) {
        this.e = str;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Context context2;
        setHasOwnBackground(true);
        if (LocalTranslate.g()) {
            String[] k0 = yte.k0(context, this.currentAccount);
            this.h = k0;
            this.n = new gcf[k0.length];
            String i = LocalTranslate.i(qaf.E0());
            byte b = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = this.h;
                if (i2 >= strArr.length) {
                    break;
                }
                String str = strArr[i2];
                gcf[] gcfVarArr = this.n;
                Context context3 = context;
                gcf gcfVar = new gcf(context3, str, xc6.u(str), i2 < this.h.length - 1, true);
                gcfVarArr[i2] = gcfVar;
                gcfVar.setChecked(str.equals(i));
                gcfVar.f0 = new hcf(this, str, b);
                gcfVar.h0 = new qwe((Object) this, (Object) gcfVar, (byte) 19);
                gcfVar.setOnClickListener(new ppe(this, str, (byte) 7));
                i2++;
                context = context3;
            }
            context2 = context;
            xc6.a(this.s);
            xc6.q();
        } else {
            context2 = context;
            this.r = fcf.p();
        }
        this.fragmentView = super.createView(context2);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        jgfVar.V();
        int i = 0;
        if (this.n.length > 0) {
            while (true) {
                gcf[] gcfVarArr = this.n;
                if (i >= gcfVarArr.length) {
                    break;
                }
                arrayList.add(zef.j(i + 100, gcfVarArr[i]));
                i++;
            }
        } else if (this.r != null) {
            String E0 = qaf.E0();
            while (i < this.r.size()) {
                ybf ybfVar = (ybf) this.r.get(i);
                String str = ybfVar.b;
                String str2 = ybfVar.c;
                zef zefVar = new zef(10);
                zefVar.d = i + 100;
                zefVar.m = str;
                zefVar.o = str2;
                zefVar.N(TextUtils.equals(ybfVar.a, E0));
                arrayList.add(zefVar);
                i++;
            }
        }
        jgfVar.U();
        if (this.n.length > 0) {
            arrayList.add(zef.E(md6.M0(2131748368, null)));
        } else {
            arrayList.add(zef.E(null));
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131743304, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i;
        ArrayList arrayList = this.r;
        if (arrayList == null || (i = zefVar.d) < 100 || i - 100 >= arrayList.size()) {
            return;
        }
        qaf.P0(((ybf) this.r.get(zefVar.d - 100)).a);
        this.a.j3.O(true);
        finishFragment();
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        qaf.P0(str);
        String i = LocalTranslate.i(qaf.E0());
        for (gcf gcfVar : this.n) {
            gcfVar.setChecked(gcfVar.a.equals(i));
        }
        String[] u = xc6.u(str);
        if (xc6.b(u)) {
            this.f = null;
            finishFragment();
            return;
        }
        this.f = str;
        xc6.g(u, new qe9(this, str, (byte) 27));
        for (gcf gcfVar2 : this.n) {
            gcfVar2.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xc6.m.remove(this.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        int i;
        int J1;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2 || this.e == null || this.a == null) {
            return;
        }
        int i2 = -1;
        int i3 = 0;
        while (true) {
            String[] strArr = this.h;
            if (i3 >= strArr.length) {
                break;
            }
            if (strArr[i3].equals(this.e)) {
                i2 = i3;
            }
            i3++;
        }
        this.e = null;
        if (i2 < 0 || (J1 = this.a.J1((i = i2 + 100))) < 0) {
            return;
        }
        if (this.a.getLayoutManager() instanceof h66) {
            ((h66) this.a.getLayoutManager()).g1(J1, pm.M(120.0f));
        }
        pm.i3(new aaf(this, i, (byte) 2), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
