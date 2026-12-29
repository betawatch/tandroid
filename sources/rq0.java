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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rq0 extends e {
    public l8f a;
    public final ArrayList b;
    public final HashMap c;

    public rq0() {
        super(null);
        this.b = new ArrayList();
        this.c = new HashMap();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131746396, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        ane.h(yle.U6, this.resourceProvider, frameLayout);
        l8f l8fVar = new l8f(this, new d(this, (byte) 15), new ag0(this, (byte) 11), new pn0(this, (byte) 5));
        this.a = l8fVar;
        l8fVar.z1();
        frameLayout.addView(this.a, euh.e(-1, -1, ex7.D1));
        qq0.c(getParentActivity(), this.currentAccount, new ng2(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                arrayList.add(v6f.E(fj6.M0(2131746394, null)));
                return;
            }
            pq0 pq0Var = (pq0) arrayList2.get(i);
            HashMap hashMap = this.c;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) hashMap.get(pq0Var);
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "a   ");
                fe0 fe0Var = new fe0(24.0f, this.currentAccount, null);
                fe0Var.e(pq0Var.a);
                spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) faf.r(pq0Var.a));
                hashMap.put(pq0Var, spannableStringBuilder);
            }
            v6f i2 = v6f.i(i, spannableStringBuilder);
            i2.N(!pq0Var.b);
            arrayList.add(i2);
            i++;
        }
    }

    public final void i0(v6f v6fVar) {
        int i;
        f8f f8fVar;
        if (v6fVar.a != 4 || (i = v6fVar.d) < 0) {
            return;
        }
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            pq0 pq0Var = (pq0) arrayList.get(v6fVar.d);
            pq0Var.b = !pq0Var.b;
            Activity parentActivity = getParentActivity();
            int i2 = this.currentAccount;
            long j = pq0Var.a.id;
            boolean z = pq0Var.b;
            WeakHashMap weakHashMap = qq0.k;
            SharedPreferences sharedPreferences = parentActivity.getSharedPreferences("2botbiometry_" + i2, 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(j + "_disabled", z);
            if (!z && sharedPreferences.getString(String.valueOf(j), null) == null) {
                edit.putString(String.valueOf(j), "");
            }
            edit.apply();
            l8f l8fVar = this.a;
            if (l8fVar == null || (f8fVar = l8fVar.j3) == null) {
                return;
            }
            f8fVar.O(true);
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
