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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pr0 extends e {
    public qce a;
    public final ArrayList b;
    public final HashMap c;

    public pr0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131746429, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        hrd.h(fqd.U6, this.resourceProvider, frameLayout);
        qce qceVar = new qce(this, new d(this, (byte) 15), new tg0(this, (byte) 11), new lo0(this, (byte) 5));
        this.a = qceVar;
        qceVar.z1();
        frameLayout.addView(this.a, hyg.e(-1, -1, q28.D1));
        or0.c(getParentActivity(), this.currentAccount, new xi2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                arrayList.add(zae.E(oo6.M0(2131746427, null)));
                return;
            }
            nr0 nr0Var = (nr0) arrayList2.get(i);
            HashMap hashMap = this.c;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(nr0Var);
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "a   ");
                ye0 ye0Var = new ye0(24.0f, this.currentAccount, null);
                ye0Var.e(nr0Var.a);
                spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) nee.r(nr0Var.a));
                hashMap.put(nr0Var, spannableStringBuilder);
            }
            zae i2 = zae.i(i, spannableStringBuilder);
            i2.N(!nr0Var.b);
            arrayList.add(i2);
            i++;
        }
    }

    public final void i0(zae zaeVar) {
        int i;
        kce kceVar;
        if (zaeVar.a != 4 || (i = zaeVar.d) < 0) {
            return;
        }
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            nr0 nr0Var = (nr0) arrayList.get(zaeVar.d);
            nr0Var.b = !nr0Var.b;
            Activity parentActivity = getParentActivity();
            int i2 = this.currentAccount;
            long j = nr0Var.a.id;
            boolean z = nr0Var.b;
            WeakHashMap weakHashMap = or0.k;
            SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(j + "_disabled", z);
            if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                edit.putString(String.valueOf(j), "");
            }
            edit.apply();
            qce qceVar = this.a;
            if (qceVar == null || (kceVar = qceVar.j3) == null) {
                return;
            }
            kceVar.O(true);
        }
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
