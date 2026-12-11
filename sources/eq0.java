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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eq0 extends e {
    public whc a;
    public final ArrayList b;
    public final HashMap c;

    public eq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    public final void a0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                arrayList.add(ggc.D(jh6.M0(2131746521, null)));
                return;
            }
            cq0 cq0Var = (cq0) arrayList2.get(i);
            HashMap hashMap = this.c;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(cq0Var);
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "a   ");
                od0 od0Var = new od0(24.0f, this.currentAccount, null);
                od0Var.e(cq0Var.a);
                spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) rjc.r(cq0Var.a));
                hashMap.put(cq0Var, spannableStringBuilder);
            }
            ggc i2 = ggc.i(i, spannableStringBuilder);
            i2.M(!cq0Var.b);
            arrayList.add(i2);
            i++;
        }
    }

    public final void b0(ggc ggcVar) {
        int i;
        rhc rhcVar;
        if (ggcVar.a != 4 || (i = ggcVar.d) < 0) {
            return;
        }
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            cq0 cq0Var = (cq0) arrayList.get(ggcVar.d);
            cq0Var.b = !cq0Var.b;
            Activity parentActivity = getParentActivity();
            int i2 = this.currentAccount;
            long j = cq0Var.a.id;
            boolean z = cq0Var.b;
            WeakHashMap weakHashMap = dq0.k;
            SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(j + "_disabled", z);
            if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                edit.putString(String.valueOf(j), "");
            }
            edit.apply();
            whc whcVar = this.a;
            if (whcVar == null || (rhcVar = whcVar.h3) == null) {
                return;
            }
            rhcVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131746523, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        hxb.h(jwb.a7, this.resourceProvider, frameLayout);
        whc whcVar = new whc(this, new c(this, (byte) 15), new mh0(this, (byte) 9), new ao0(this, (byte) 3));
        this.a = whcVar;
        whcVar.y1();
        frameLayout.addView(this.a, b1f.e(-1, -1, ru7.D1));
        dq0.c(getParentActivity(), this.currentAccount, new rg2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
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
