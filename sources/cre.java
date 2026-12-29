// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cre extends e implements ax7 {
    public l8f a;
    public LinearLayout b;
    public ca5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131743529, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 25));
        nva a = this.simpleActionBar.E().a(1, R.drawable.outline_header_search);
        a.O();
        a.H0 = new s30(this, (byte) 24);
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        FrameLayout frameLayout = new FrameLayout(context);
        l8f l8fVar = new l8f(this, new h9b(this, (byte) 8), new tlb((Object) this, (byte) 9), null);
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        this.a.setOnScrollListener(new aua(this, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(nm.M(500.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.getImageReceiver().C1 = false;
        zz6.e0(this.currentAccount).g2(cg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(cg0Var, euh.t(ex7.N1, ex7.N1, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131743530, null));
        ane.X(textView, yle.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, euh.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l8f l8fVar;
        f8f f8fVar;
        if (i != ex7.x3 || (l8fVar = this.a) == null || (f8fVar = l8fVar.j3) == null) {
            return;
        }
        f8fVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean z = this.d && !TextUtils.isEmpty(this.e);
        dre b = dre.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            f8fVar.V();
            String M0 = fj6.M0(2131743533, null);
            v6f v6fVar = new v6f(9);
            v6fVar.d = -1;
            v6fVar.m = M0;
            v6fVar.N(this.h);
            arrayList.add(v6fVar);
            f8fVar.U();
            arrayList.add(v6f.E(fj6.a0(null, null, 2131743532, b.e(this.n, true))));
        }
        f8fVar.V();
        if (!z) {
            arrayList.add(v6f.v(fj6.M0(2131743531, null)));
        }
        int i = 0;
        boolean z2 = true;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            dvc dvcVar = (dvc) arrayList2.get(i);
            CharSequence d = dre.d(dvcVar, false);
            if (z) {
                String replace = nm.N3(dvcVar.name).toLowerCase().replace("/", " ");
                String lowerCase = nm.N3(this.e).toLowerCase();
                if (y69.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = nm.y1(d, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = dre.f(dvcVar);
            v6f v6fVar2 = new v6f(10);
            v6fVar2.d = i;
            v6fVar2.m = d;
            v6fVar2.o = f;
            v6fVar2.N(TextUtils.equals(dvcVar.id, this.n));
            v6fVar2.g = !this.h || z;
            arrayList.add(v6fVar2);
            z2 = false;
            i++;
        }
        f8fVar.U();
        if (z2) {
            arrayList.add(v6f.m(this.b));
        } else {
            arrayList.add(v6f.E(null));
        }
    }

    public final void i0(v6f v6fVar, View view) {
        if (v6fVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                ca5 ca5Var = this.c;
                if (ca5Var != null) {
                    ca5Var.a(str);
                }
            }
            ((tie) view).setChecked(this.h);
            this.a.j3.O(true);
            return;
        }
        if (view.isEnabled()) {
            dre b = dre.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = v6fVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    dvc dvcVar = (dvc) arrayList.get(v6fVar.d);
                    this.h = false;
                    String str2 = dvcVar.id;
                    this.n = str2;
                    ca5 ca5Var2 = this.c;
                    if (ca5Var2 != null) {
                        ca5Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.y(true);
                    }
                    this.a.j3.O(true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        String c = dre.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, ex7.x3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.x3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
