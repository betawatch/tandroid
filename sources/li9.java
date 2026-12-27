// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class li9 extends e implements a38 {
    public static df f;
    public cee a;
    public final ArrayList b;
    public u4b c;
    public int d;
    public boolean e;

    public li9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void p0(Activity activity, int i, String str, oi9 oi9Var, krd krdVar, qhe qheVar) {
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        AlertDialog$Builder jfVar = z2 ? new jf(0, krdVar, activity) : new AlertDialog$Builder(0, krdVar, activity);
        String M0 = qo6.M0((oi9Var == null && str == null) ? 2131752602 : 2131752616, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        final k72 k72Var = new k72(activity, krdVar);
        q57.e0(i).P(an.H0(), true);
        k72Var.setTextSize(1, 18.0f);
        k72Var.setText(oi9Var == null ? str == null ? "" : str : oi9Var.b);
        int i2 = ord.d5;
        qsd.X(k72Var, i2, krdVar);
        qsd.l(k72Var, 34, ord.Gi, krdVar);
        k72Var.setHintText(qo6.M0(2131752604, null));
        k72Var.setSingleLine(true);
        k72Var.setFocusable(true);
        qsd.F(k72Var, ord.e6, ord.f6, ord.j7, krdVar);
        k72Var.setImeOptions(6);
        k72Var.setBackgroundDrawable(null);
        k72Var.setPadding(0, 0, an.M(42.0f), 0);
        k72Var.setFilters(new InputFilter[]{new mp6((byte) 1)});
        LinearLayout m = kl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0((oi9Var == null && str == null) ? 2131752603 : 2131752617, null));
        frameLayout.addView(textView, tzg.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        qsd.X(textView2, ord.k7, krdVar);
        sw2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, tzg.e(-1, -2, 83));
        Runnable[] runnableArr = {new d99(r15, (byte) 11)};
        bx0 bx0Var = new bx0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        k72Var.addTextChangedListener(new f10(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, tzg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k72Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.n(m);
        dfVar.a = an.M(292.0f);
        k72Var.setOnEditorActionListener(new ii9(k72Var, i, oi9Var, textView2, bx0Var, qheVar, dfVarArr, currentFocus));
        jfVar.j(qo6.M0(2131751277, null), new rc6(k72Var, bx0Var, i, oi9Var, textView2, qheVar));
        jfVar.g(qo6.M0(2131752532, null), new lf8((byte) 25));
        if (z2) {
            f = dfVar;
            r10 = 0;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(currentFocus, (byte) 2));
            df dfVar2 = f;
            final boolean z3 = false ? 1 : 0;
            dfVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: hi9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    k72 k72Var2 = k72Var;
                    switch (b) {
                        case 0:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            break;
                        default:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            dfVar.S = new gi7(k72Var, (byte) 26);
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new ar8(k72Var, (byte) 4));
            final byte b = 1;
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: hi9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    k72 k72Var2 = k72Var;
                    switch (b2) {
                        case 0:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            break;
                        default:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            break;
                    }
                }
            });
            dfVarArr[0].show();
        }
        dfVarArr[r10].n0 = r10;
        k72Var.setSelection(k72Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 7));
        t4b B = this.simpleActionBar.B();
        u4b a = B.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(qo6.M0(2131751258, null));
        B.a(2, R.drawable.msg_delete).setContentDescription(qo6.M0(2131751521, null));
        gf4 gf4Var = new gf4(context, null, (byte) 2);
        cee ceeVar = new cee(this, new jhe(this) { // from class: fi9
            public final /* synthetic */ li9 b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                li9 li9Var = this.b;
                switch (b3) {
                    case 0:
                        li9Var.n0((ArrayList) obj, (wde) obj2);
                        break;
                    default:
                        li9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new gi9(this), new gi9(this));
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        cee ceeVar2 = this.a;
        ceeVar2.j3.r = false;
        ceeVar2.N1(new jhe(this) { // from class: fi9
            public final /* synthetic */ li9 b;

            {
                this.b = this;
            }

            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                li9 li9Var = this.b;
                switch (b3) {
                    case 0:
                        li9Var.n0((ArrayList) obj, (wde) obj2);
                        break;
                    default:
                        li9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        gf4Var.addView(this.a, tzg.c(-1.0f, -1));
        this.fragmentView = gf4Var;
        return gf4Var;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        wde wdeVar;
        if (i != e38.H1 || (ceeVar = this.a) == null || (wdeVar = ceeVar.j3) == null) {
            return;
        }
        wdeVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        this.b.clear();
        an.e0(this.a, new wo0((byte) 22));
        this.simpleActionBar.L();
        this.a.I1(false);
    }

    public final void n0(ArrayList arrayList, wde wdeVar) {
        String M0 = qo6.M0(2131752626, null);
        String M02 = qo6.M0(2131752613, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.n = "RestrictedEmoji";
        lceVar.o = "📝";
        arrayList.add(lceVar);
        wdeVar.V();
        pi9 f2 = pi9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((oi9) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((oi9) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < kq7.w1(f2.a).r4.r2.f()) {
            lce c = lce.c(1, R.drawable.msg_viewintopic, qo6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = wdeVar.M();
        ArrayList arrayList3 = pi9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            lce lceVar2 = new lce(16);
            lceVar2.H = oi9Var;
            lceVar2.N(this.b.contains(Integer.valueOf(oi9Var.a)));
            arrayList.add(lceVar2);
        }
        wdeVar.L();
        wdeVar.U();
        arrayList.add(lce.E(qo6.M0(2131752624, null)));
    }

    public final void o0(lce lceVar, View view) {
        if (lceVar.d == 1) {
            p0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new gi7(this, (byte) 25));
            return;
        }
        if (lceVar.a == 16 && (lceVar.H instanceof oi9)) {
            if (!this.b.isEmpty()) {
                q0(lceVar, view);
                return;
            }
            oi9 oi9Var = (oi9) lceVar.H;
            if (oi9Var.g) {
                return;
            }
            Bundle i = de9.i(5, "chatMode");
            i.putLong("user_id", getUserConfig().e());
            i.putString("quick_reply", oi9Var.b);
            rx1 rx1Var = new rx1(i);
            rx1Var.Zb(oi9Var.a);
            presentFragment(rx1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.H1);
        pi9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.H1);
        super.onFragmentDestroy();
    }

    public final void q0(lce lceVar, View view) {
        oi9 oi9Var = (oi9) lceVar.H;
        ki9 ki9Var = (ki9) view;
        Integer valueOf = Integer.valueOf(oi9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = oi9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(oi9Var.a));
        lceVar.e = contains2;
        ki9Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            n4b n4bVar = this.simpleActionBar;
            if (isEmpty) {
                n4bVar.L();
            } else {
                n4bVar.h0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            oi9 c = pi9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !pi9.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    public final void r0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((lce) arrayList.get(i2)).H instanceof oi9) {
                    ((oi9) ((lce) arrayList.get(i2)).H).c = i2;
                }
            }
            pi9 f2 = pi9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = qz6.f(((oi9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new sv7((byte) 18));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((oi9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    s9d s9dVar = new s9d();
                    s9dVar.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = qz6.f(((oi9) arrayList2.get(i5)).a, i5, 1, s9dVar.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(s9dVar, new cj2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
