// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kh2 extends mgf {
    public final p39 e;
    public final long f;
    public final bif h;
    public String n;
    public woa r;
    public boolean s = false;

    public kh2(p39 p39Var, long j, bif bifVar) {
        this.e = p39Var;
        this.f = j;
        this.h = bifVar;
        jh2 jh2Var = new jh2(this, (byte) 0);
        if (p39Var.a) {
            jh2Var.run();
        } else {
            ((ArrayList) p39Var.d).add(jh2Var);
        }
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        voa E = this.simpleActionBar.E();
        getResourceProvider();
        woa a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.r.setContentDescription(rf6.M0(2131745365, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            aff c = aff.c(1, R.drawable.msg_archive_hide, rf6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(aff.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(aff.v(rf6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = (ArrayList) this.e.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            iqb iqbVar = (iqb) obj;
            if (iqbVar != null && !gd2.n0(iqbVar)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    String lowerCase2 = iqbVar.title.toLowerCase();
                    String N32 = pm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dd8.t(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = iqbVar.id;
                aff affVar = new aff(11);
                affVar.x = true;
                affVar.y = -j2;
                affVar.N(j == j2);
                arrayList.add(affVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            aff c2 = aff.c(2, R.drawable.msg_channel_create, rf6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(aff.E(null));
        woa woaVar = this.r;
        if (woaVar != null) {
            woaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131751154, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        bif bifVar = this.h;
        if (i == 1) {
            bifVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (affVar.a == 12) {
                finishFragment();
                bifVar.a(getMessagesController().O0(Long.valueOf(-affVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences g1 = gg7.g1();
        boolean z = n21.a;
        presentFragment(new x8(0));
        g1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            p39 p39Var = this.e;
            p39Var.a = false;
            ((ArrayList) p39Var.d).add(new jh2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
