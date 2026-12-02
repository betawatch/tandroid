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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tyb extends e implements as7 {
    public qfc a;
    public LinearLayout b;
    public u65 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, lfc lfcVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        vyb b = vyb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            lfcVar.V();
            String M0 = pf6.M0(2131743759, null);
            cec cecVar = new cec(9);
            cecVar.d = -1;
            cecVar.m = M0;
            cecVar.M(this.h);
            arrayList.add(cecVar);
            lfcVar.U();
            arrayList.add(cec.D(pf6.a0(null, null, 2131743758, b.d(this.n, true))));
        }
        lfcVar.V();
        if (!z) {
            cq1.o(2131743757, null, arrayList);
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
            CharSequence e = vyb.e(tL_timezone, false);
            if (z) {
                String replace = ol.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = ol.J3(this.e).toLowerCase();
                if (dn9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = ol.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = vyb.f(tL_timezone);
            cec cecVar2 = new cec(10);
            cecVar2.d = i;
            cecVar2.m = e;
            cecVar2.o = f;
            cecVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            cecVar2.g = !this.h || z;
            arrayList.add(cecVar2);
            z2 = false;
            i++;
        }
        lfcVar.U();
        if (z2) {
            arrayList.add(cec.m(this.b));
        } else {
            arrayList.add(cec.D(null));
        }
    }

    public final void a0(cec cecVar, View view) {
        if (cecVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                u65 u65Var = this.c;
                if (u65Var != null) {
                    u65Var.a(str);
                }
            }
            ((uqb) view).setChecked(this.h);
            this.a.g3.O(true);
            return;
        }
        if (view.isEnabled()) {
            vyb b = vyb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = cecVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList.get(cecVar.d);
                    this.h = false;
                    String str2 = tL_timezone.id;
                    this.n = str2;
                    u65 u65Var2 = this.c;
                    if (u65Var2 != null) {
                        u65Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.w(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(pf6.M0(2131743755, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 20));
        ira a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 23);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        FrameLayout frameLayout = new FrameLayout(context);
        qfc qfcVar = new qfc(this, new aab(this, (byte) 7), new xoa(this, (byte) 29), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        this.a.setOnScrollListener(new q6b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(ol.M(500.0f));
        af0 af0Var = new af0(context);
        af0Var.getImageReceiver().A1 = false;
        hw6.d0(this.currentAccount).f2(af0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(af0Var, tye.t(es7.N1, es7.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131743756, null));
        vub.X(textView, xtb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, tye.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        lfc lfcVar;
        if (i != es7.s3 || (qfcVar = this.a) == null || (lfcVar = qfcVar.g3) == null) {
            return;
        }
        lfcVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String c = vyb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, es7.s3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.s3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
