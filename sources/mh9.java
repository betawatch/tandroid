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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mh9 extends e implements m28 {
    public static df f;
    public qce a;
    public final ArrayList b;
    public v3b c;
    public int d;
    public boolean e;

    public mh9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void p0(Activity activity, int i, String str, ph9 ph9Var, bqd bqdVar, ege egeVar) {
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof c5b) && ((c5b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        AlertDialog$Builder jfVar = z2 ? new jf(0, bqdVar, activity) : new AlertDialog$Builder(0, bqdVar, activity);
        String M0 = oo6.M0((ph9Var == null && str == null) ? 2131752602 : 2131752616, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        final j72 j72Var = new j72(activity, bqdVar);
        c57.e0(i).P(an.H0(), true);
        j72Var.setTextSize(1, 18.0f);
        j72Var.setText(ph9Var == null ? str == null ? "" : str : ph9Var.b);
        int i2 = fqd.d5;
        hrd.X(j72Var, i2, bqdVar);
        hrd.l(j72Var, 34, fqd.Gi, bqdVar);
        j72Var.setHintText(oo6.M0(2131752604, null));
        j72Var.setSingleLine(true);
        j72Var.setFocusable(true);
        hrd.F(j72Var, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        j72Var.setImeOptions(6);
        j72Var.setBackgroundDrawable(null);
        j72Var.setPadding(0, 0, an.M(42.0f), 0);
        j72Var.setFilters(new InputFilter[]{new kp6((byte) 1)});
        LinearLayout m = jl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0((ph9Var == null && str == null) ? 2131752603 : 2131752617, null));
        frameLayout.addView(textView, hyg.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        hrd.X(textView2, fqd.k7, bqdVar);
        rw2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, hyg.e(-1, -2, 83));
        Runnable[] runnableArr = {new e89(r15, (byte) 11)};
        bx0 bx0Var = new bx0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        j72Var.addTextChangedListener(new f10(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, hyg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(j72Var, hyg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.n(m);
        dfVar.a = an.M(292.0f);
        j72Var.setOnEditorActionListener(new jh9(j72Var, i, ph9Var, textView2, bx0Var, egeVar, dfVarArr, currentFocus));
        jfVar.j(oo6.M0(2131751277, null), new pc6(j72Var, bx0Var, i, ph9Var, textView2, egeVar));
        jfVar.g(oo6.M0(2131752532, null), new le8((byte) 25));
        if (z2) {
            f = dfVar;
            r10 = 0;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new b71(currentFocus, (byte) 2));
            df dfVar2 = f;
            final boolean z3 = false ? 1 : 0;
            dfVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ih9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    j72 j72Var2 = j72Var;
                    switch (b) {
                        case 0:
                            j72Var2.requestFocus();
                            an.J3(j72Var2);
                            break;
                        default:
                            j72Var2.requestFocus();
                            an.J3(j72Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            dfVar.S = new sh7(j72Var, (byte) 26);
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new aq8(j72Var, (byte) 4));
            final byte b = 1;
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: ih9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    j72 j72Var2 = j72Var;
                    switch (b2) {
                        case 0:
                            j72Var2.requestFocus();
                            an.J3(j72Var2);
                            break;
                        default:
                            j72Var2.requestFocus();
                            an.J3(j72Var2);
                            break;
                    }
                }
            });
            dfVarArr[0].show();
        }
        dfVarArr[r10].n0 = r10;
        j72Var.setSelection(j72Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(oo6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 6));
        u3b B = this.simpleActionBar.B();
        v3b a = B.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(oo6.M0(2131751258, null));
        B.a(2, R.drawable.msg_delete).setContentDescription(oo6.M0(2131751521, null));
        ff4 ff4Var = new ff4(context, null, (byte) 2);
        qce qceVar = new qce(this, new xfe(this) { // from class: gh9
            public final /* synthetic */ mh9 b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                mh9 mh9Var = this.b;
                switch (b3) {
                    case 0:
                        mh9Var.n0((ArrayList) obj, (kce) obj2);
                        break;
                    default:
                        mh9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new hh9(this), new hh9(this));
        this.a = qceVar;
        qceVar.z1();
        this.a.setSectionsDrawBackground(true);
        qce qceVar2 = this.a;
        qceVar2.j3.r = false;
        qceVar2.N1(new xfe(this) { // from class: gh9
            public final /* synthetic */ mh9 b;

            {
                this.b = this;
            }

            @Override // xfe
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                mh9 mh9Var = this.b;
                switch (b3) {
                    case 0:
                        mh9Var.n0((ArrayList) obj, (kce) obj2);
                        break;
                    default:
                        mh9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ff4Var.addView(this.a, hyg.c(-1.0f, -1));
        this.fragmentView = ff4Var;
        return ff4Var;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qce qceVar;
        kce kceVar;
        if (i != q28.H1 || (qceVar = this.a) == null || (kceVar = qceVar.j3) == null) {
            return;
        }
        kceVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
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

    public final void n0(ArrayList arrayList, kce kceVar) {
        String M0 = oo6.M0(2131752626, null);
        String M02 = oo6.M0(2131752613, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.p = M02;
        zaeVar.n = "RestrictedEmoji";
        zaeVar.o = "📝";
        arrayList.add(zaeVar);
        kceVar.V();
        qh9 f2 = qh9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((ph9) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((ph9) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < wp7.w1(f2.a).r4.q2.f()) {
            zae c = zae.c(1, R.drawable.msg_viewintopic, oo6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kceVar.M();
        ArrayList arrayList3 = qh9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ph9 ph9Var = (ph9) obj;
            zae zaeVar2 = new zae(16);
            zaeVar2.H = ph9Var;
            zaeVar2.N(this.b.contains(Integer.valueOf(ph9Var.a)));
            arrayList.add(zaeVar2);
        }
        kceVar.L();
        kceVar.U();
        arrayList.add(zae.E(oo6.M0(2131752624, null)));
    }

    public final void o0(zae zaeVar, View view) {
        if (zaeVar.d == 1) {
            p0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new sh7(this, (byte) 25));
            return;
        }
        if (zaeVar.a == 16 && (zaeVar.H instanceof ph9)) {
            if (!this.b.isEmpty()) {
                q0(zaeVar, view);
                return;
            }
            ph9 ph9Var = (ph9) zaeVar.H;
            if (ph9Var.g) {
                return;
            }
            Bundle i = dd9.i(5, "chatMode");
            i.putLong("user_id", getUserConfig().e());
            i.putString("quick_reply", ph9Var.b);
            qx1 qx1Var = new qx1(i);
            qx1Var.Zb(ph9Var.a);
            presentFragment(qx1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.H1);
        qh9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.H1);
        super.onFragmentDestroy();
    }

    public final void q0(zae zaeVar, View view) {
        ph9 ph9Var = (ph9) zaeVar.H;
        lh9 lh9Var = (lh9) view;
        Integer valueOf = Integer.valueOf(ph9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ph9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ph9Var.a));
        zaeVar.e = contains2;
        lh9Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            o3b o3bVar = this.simpleActionBar;
            if (isEmpty) {
                o3bVar.L();
            } else {
                o3bVar.h0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            ph9 c = qh9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !qh9.g(c.b)) {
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
                if (((zae) arrayList.get(i2)).H instanceof ph9) {
                    ((ph9) ((zae) arrayList.get(i2)).H).c = i2;
                }
            }
            qh9 f2 = qh9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = cz6.f(((ph9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new ev7((byte) 18));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ph9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    i8d i8dVar = new i8d();
                    i8dVar.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = cz6.f(((ph9) arrayList2.get(i5)).a, i5, 1, i8dVar.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(i8dVar, new bj2((byte) 5));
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
