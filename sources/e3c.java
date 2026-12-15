// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e3c extends e implements nv7 {
    public wjc a;
    public LinearLayout b;
    public l85 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void a0(ArrayList arrayList, rjc rjcVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        f3c b = f3c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            rjcVar.V();
            String M0 = hi6.M0(2131743676, null);
            gic gicVar = new gic(9);
            gicVar.d = -1;
            gicVar.m = M0;
            gicVar.N(this.h);
            arrayList.add(gicVar);
            rjcVar.U();
            arrayList.add(gic.E(hi6.a0(null, null, 2131743675, b.d(this.n, true))));
        }
        rjcVar.V();
        if (!z) {
            arrayList.add(gic.v(hi6.M0(2131743674, null)));
        }
        boolean z2 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList2.get(i);
            CharSequence e = f3c.e(tL_timezone, false);
            if (z) {
                String replace = bm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.L3(this.e).toLowerCase();
                if (ps9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = f3c.f(tL_timezone);
            gic gicVar2 = new gic(10);
            gicVar2.d = i;
            gicVar2.m = e;
            gicVar2.o = f;
            gicVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            gicVar2.g = !this.h || z;
            arrayList.add(gicVar2);
            z2 = false;
            i++;
        }
        rjcVar.U();
        if (z2) {
            arrayList.add(gic.m(this.b));
        } else {
            arrayList.add(gic.E(null));
        }
    }

    public final void b0(gic gicVar, View view) {
        if (gicVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                l85 l85Var = this.c;
                if (l85Var != null) {
                    l85Var.a(str);
                }
            }
            ((avb) view).setChecked(this.h);
            this.a.h3.O(true);
            return;
        }
        if (view.isEnabled()) {
            f3c b = f3c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = gicVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList.get(gicVar.d);
                    this.h = false;
                    String str2 = tL_timezone.id;
                    this.n = str2;
                    l85 l85Var2 = this.c;
                    if (l85Var2 != null) {
                        l85Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.x(true);
                    }
                    this.a.h3.O(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131743672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 20));
        iva a = this.simpleActionBar.D().a(1, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        wjc wjcVar = new wjc(this, new f9b(this, (byte) 8), new d3c(this, (byte) 0), null);
        this.a = wjcVar;
        wjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, h3f.c(-1.0f, -1));
        this.a.setOnScrollListener(new n8b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.getImageReceiver().A1 = false;
        py6.d0(this.currentAccount).f2(mf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(mf0Var, h3f.t(rv7.N1, rv7.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131743673, null));
        ezb.X(textView, cyb.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, h3f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wjc wjcVar;
        rjc rjcVar;
        if (i != rv7.u3 || (wjcVar = this.a) == null || (rjcVar = wjcVar.h3) == null) {
            return;
        }
        rjcVar.O(true);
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
    public final boolean onFragmentCreate() {
        String c = f3c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, rv7.u3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.u3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
