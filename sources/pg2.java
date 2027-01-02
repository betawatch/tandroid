// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pg2 extends lgf {
    public final g09 e;
    public final long f;
    public final aif h;
    public String n;
    public zja r;
    public boolean s = false;

    public pg2(g09 g09Var, long j, aif aifVar) {
        this.e = g09Var;
        this.f = j;
        this.h = aifVar;
        og2 og2Var = new og2(this, (byte) 0);
        if (g09Var.a) {
            og2Var.run();
        } else {
            ((ArrayList) g09Var.d).add(og2Var);
        }
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        yja E = this.simpleActionBar.E();
        getResourceProvider();
        zja a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.r.setContentDescription(md6.M0(2131745365, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zef c = zef.c(1, R.drawable.msg_archive_hide, md6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zef.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zef.v(md6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = (ArrayList) this.e.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            jlb jlbVar = (jlb) obj;
            if (jlbVar != null && !lc2.n0(jlbVar)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    String lowerCase2 = jlbVar.title.toLowerCase();
                    String N32 = pm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !sr2.A(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = jlbVar.id;
                zef zefVar = new zef(11);
                zefVar.x = true;
                zefVar.y = -j2;
                zefVar.N(j == j2);
                arrayList.add(zefVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            zef c2 = zef.c(2, R.drawable.msg_channel_create, md6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zef.E(null));
        zja zjaVar = this.r;
        if (zjaVar != null) {
            zjaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131751154, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        aif aifVar = this.h;
        if (i == 1) {
            aifVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (zefVar.a == 12) {
                finishFragment();
                aifVar.a(getMessagesController().O0(Long.valueOf(-zefVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences g1 = rd7.g1();
        boolean z = i21.a;
        presentFragment(new x8(0));
        g1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            g09 g09Var = this.e;
            g09Var.a = false;
            ((ArrayList) g09Var.d).add(new og2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
