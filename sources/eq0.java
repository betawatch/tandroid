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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eq0 extends e {
    public wjc a;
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
                arrayList.add(gic.E(hi6.M0(2131746505, null)));
                return;
            }
            cq0 cq0Var = (cq0) arrayList2.get(i);
            HashMap hashMap = this.c;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(cq0Var);
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "a   ");
                pd0 pd0Var = new pd0(24.0f, this.currentAccount, null);
                pd0Var.e(cq0Var.a);
                spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) rlc.r(cq0Var.a));
                hashMap.put(cq0Var, spannableStringBuilder);
            }
            gic i2 = gic.i(i, spannableStringBuilder);
            i2.N(!cq0Var.b);
            arrayList.add(i2);
            i++;
        }
    }

    public final void b0(gic gicVar) {
        int i;
        rjc rjcVar;
        if (gicVar.a != 4 || (i = gicVar.d) < 0) {
            return;
        }
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            cq0 cq0Var = (cq0) arrayList.get(gicVar.d);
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
            wjc wjcVar = this.a;
            if (wjcVar == null || (rjcVar = wjcVar.h3) == null) {
                return;
            }
            rjcVar.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131746507, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        ezb.h(cyb.U6, this.resourceProvider, frameLayout);
        wjc wjcVar = new wjc(this, new c(this, (byte) 15), new mh0(this, (byte) 9), new ao0(this, (byte) 3));
        this.a = wjcVar;
        wjcVar.y1();
        frameLayout.addView(this.a, h3f.e(-1, -1, rv7.D1));
        dq0.c(getParentActivity(), this.currentAccount, new ah2(this, (byte) 7));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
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
