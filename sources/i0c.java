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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i0c extends e implements nt7 {
    public fhc a;
    public LinearLayout b;
    public d75 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, ahc ahcVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        j0c b = j0c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            ahcVar.V();
            String M0 = ag6.M0(2131743714, null);
            rfc rfcVar = new rfc(9);
            rfcVar.d = -1;
            rfcVar.m = M0;
            rfcVar.M(this.h);
            arrayList.add(rfcVar);
            ahcVar.U();
            arrayList.add(rfc.D(ag6.a0(null, null, 2131743713, b.d(this.n, true))));
        }
        ahcVar.V();
        if (!z) {
            cq1.p(2131743712, null, arrayList);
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
            CharSequence e = j0c.e(tL_timezone, false);
            if (z) {
                String replace = pl.K3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = pl.K3(this.e).toLowerCase();
                if (io9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = pl.w1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = j0c.f(tL_timezone);
            rfc rfcVar2 = new rfc(10);
            rfcVar2.d = i;
            rfcVar2.m = e;
            rfcVar2.o = f;
            rfcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            rfcVar2.g = !this.h || z;
            arrayList.add(rfcVar2);
            z2 = false;
            i++;
        }
        ahcVar.U();
        if (z2) {
            arrayList.add(rfc.m(this.b));
        } else {
            arrayList.add(rfc.D(null));
        }
    }

    public final void a0(rfc rfcVar, View view) {
        if (rfcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                d75 d75Var = this.c;
                if (d75Var != null) {
                    d75Var.a(str);
                }
            }
            ((hsb) view).setChecked(this.h);
            this.a.g3.O(true);
            return;
        }
        if (view.isEnabled()) {
            j0c b = j0c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = rfcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList.get(rfcVar.d);
                    this.h = false;
                    String str2 = tL_timezone.id;
                    this.n = str2;
                    d75 d75Var2 = this.c;
                    if (d75Var2 != null) {
                        d75Var2.a(str2);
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
        this.simpleActionBar.setTitle(ag6.M0(2131743710, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 20));
        usa a = this.simpleActionBar.D().a(1, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, (byte) 24);
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        FrameLayout frameLayout = new FrameLayout(context);
        fhc fhcVar = new fhc(this, new o6b(this, (byte) 8), new eqa(this, (byte) 29), null);
        this.a = fhcVar;
        fhcVar.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        this.a.setOnScrollListener(new p6b(this, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(pl.M(500.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.getImageReceiver().A1 = false;
        sw6.d0(this.currentAccount).f2(bf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(bf0Var, j0f.t(rt7.N1, rt7.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131743711, null));
        jwb.X(textView, lvb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, j0f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fhc fhcVar;
        ahc ahcVar;
        if (i != rt7.u3 || (fhcVar = this.a) == null || (ahcVar = fhcVar.g3) == null) {
            return;
        }
        ahcVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String c = j0c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, rt7.u3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.u3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
