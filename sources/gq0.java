// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gq0 extends e {
    public ogf a;
    public final ArrayList b;
    public final HashMap c;

    public gq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131746396, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        fwe.h(eve.U6, this.resourceProvider, frameLayout);
        ogf ogfVar = new ogf(this, new d(this, (byte) 15), new tf0(this, (byte) 11), new gn0(this, (byte) 5));
        this.a = ogfVar;
        ogfVar.z1();
        frameLayout.addView(this.a, f2i.e(-1, -1, jq7.D1));
        fq0.c(getParentActivity(), this.currentAccount, new fe2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                arrayList.add(zef.E(md6.M0(2131746394, null)));
                return;
            }
            eq0 eq0Var = (eq0) arrayList2.get(i);
            HashMap hashMap = this.c;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(eq0Var);
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "a   ");
                zd0 zd0Var = new zd0(24.0f, this.currentAccount, null);
                zd0Var.e(eq0Var.a);
                spannableStringBuilder.setSpan(zd0Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) hif.r(eq0Var.a));
                hashMap.put(eq0Var, spannableStringBuilder);
            }
            zef i2 = zef.i(i, spannableStringBuilder);
            i2.N(!eq0Var.b);
            arrayList.add(i2);
            i++;
        }
    }

    public final void g0(zef zefVar) {
        int i;
        jgf jgfVar;
        if (zefVar.a != 4 || (i = zefVar.d) < 0) {
            return;
        }
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            eq0 eq0Var = (eq0) arrayList.get(zefVar.d);
            eq0Var.b = !eq0Var.b;
            Activity parentActivity = getParentActivity();
            int i2 = this.currentAccount;
            long j = eq0Var.a.id;
            boolean z = eq0Var.b;
            WeakHashMap weakHashMap = fq0.k;
            SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(j + "_disabled", z);
            if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                edit.putString(String.valueOf(j), "");
            }
            edit.apply();
            ogf ogfVar = this.a;
            if (ogfVar == null || (jgfVar = ogfVar.j3) == null) {
                return;
            }
            jgfVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
