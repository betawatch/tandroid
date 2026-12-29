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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fb9 extends e implements ax7 {
    public static ze f;
    public l8f a;
    public final ArrayList b;
    public nva c;
    public int d;
    public boolean e;

    public fb9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void p0(Activity activity, int i, String str, ib9 ib9Var, ule uleVar, ubf ubfVar) {
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof uwa) && ((uwa) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        AlertDialog$Builder efVar = z2 ? new ef(0, uleVar, activity) : new AlertDialog$Builder(0, uleVar, activity);
        String M0 = fj6.M0((ib9Var == null && str == null) ? 2131752602 : 2131752616, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        final c61 c61Var = new c61(activity, uleVar, (byte) 1);
        zz6.e0(i).P(nm.H0(), true);
        c61Var.setTextSize(1, 18.0f);
        c61Var.setText(ib9Var == null ? str == null ? "" : str : ib9Var.b);
        int i2 = yle.d5;
        ane.X(c61Var, i2, uleVar);
        ane.l(c61Var, 34, yle.Gi, uleVar);
        c61Var.setHintText(fj6.M0(2131752604, null));
        c61Var.setSingleLine(true);
        c61Var.setFocusable(true);
        ane.F(c61Var, yle.e6, yle.f6, yle.j7, uleVar);
        c61Var.setImeOptions(6);
        c61Var.setBackgroundDrawable(null);
        c61Var.setPadding(0, 0, nm.M(42.0f), 0);
        c61Var.setFilters(new InputFilter[]{new bk6((byte) 1)});
        LinearLayout m = sh4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0((ib9Var == null && str == null) ? 2131752603 : 2131752617, null));
        frameLayout.addView(textView, euh.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        ane.X(textView2, yle.k7, uleVar);
        eu2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, euh.e(-1, -2, 83));
        Runnable[] runnableArr = {new gz8(r15, (byte) 16)};
        bw0 bw0Var = new bw0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        c61Var.addTextChangedListener(new q00(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, euh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(c61Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.n(m);
        zeVar.a = nm.M(292.0f);
        c61Var.setOnEditorActionListener(new cb9(c61Var, i, ib9Var, textView2, bw0Var, ubfVar, zeVarArr, currentFocus));
        efVar.j(fj6.M0(2131751277, null), new x66(c61Var, bw0Var, i, ib9Var, textView2, ubfVar));
        efVar.g(fj6.M0(2131752532, null), new s98((byte) 24));
        if (z2) {
            f = zeVar;
            r10 = 0;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new a61(currentFocus, (byte) 2));
            ze zeVar2 = f;
            final boolean z3 = false ? 1 : 0;
            zeVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: bb9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    c61 c61Var2 = c61Var;
                    switch (b) {
                        case 0:
                            c61Var2.requestFocus();
                            nm.J3(c61Var2);
                            break;
                        default:
                            c61Var2.requestFocus();
                            nm.J3(c61Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            zeVar.S = new mc7(c61Var, (byte) 26);
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new jk8(c61Var, (byte) 4));
            final byte b = 1;
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: bb9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    c61 c61Var2 = c61Var;
                    switch (b2) {
                        case 0:
                            c61Var2.requestFocus();
                            nm.J3(c61Var2);
                            break;
                        default:
                            c61Var2.requestFocus();
                            nm.J3(c61Var2);
                            break;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[r10].n0 = r10;
        c61Var.setSelection(c61Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(fj6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 9));
        mva B = this.simpleActionBar.B();
        nva a = B.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(fj6.M0(2131751258, null));
        B.a(2, R.drawable.msg_delete).setContentDescription(fj6.M0(2131751521, null));
        au0 au0Var = new au0(context, null, (byte) 3);
        l8f l8fVar = new l8f(this, new nbf(this) { // from class: za9
            public final /* synthetic */ fb9 b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                fb9 fb9Var = this.b;
                switch (b3) {
                    case 0:
                        fb9Var.n0((ArrayList) obj, (f8f) obj2);
                        break;
                    default:
                        fb9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new ab9(this), new ab9(this));
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.a;
        l8fVar2.j3.r = false;
        l8fVar2.N1(new nbf(this) { // from class: za9
            public final /* synthetic */ fb9 b;

            {
                this.b = this;
            }

            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                fb9 fb9Var = this.b;
                switch (b3) {
                    case 0:
                        fb9Var.n0((ArrayList) obj, (f8f) obj2);
                        break;
                    default:
                        fb9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        au0Var.addView(this.a, euh.c(-1.0f, -1));
        this.fragmentView = au0Var;
        return au0Var;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l8f l8fVar;
        f8f f8fVar;
        if (i != ex7.H1 || (l8fVar = this.a) == null || (f8fVar = l8fVar.j3) == null) {
            return;
        }
        f8fVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        this.b.clear();
        nm.e0(this.a, new ao0((byte) 23));
        this.simpleActionBar.M();
        this.a.I1(false);
    }

    public final void n0(ArrayList arrayList, f8f f8fVar) {
        String M0 = fj6.M0(2131752626, null);
        String M02 = fj6.M0(2131752613, null);
        v6f v6fVar = new v6f(2);
        v6fVar.m = M0;
        v6fVar.p = M02;
        v6fVar.n = "RestrictedEmoji";
        v6fVar.o = "📝";
        arrayList.add(v6fVar);
        f8fVar.V();
        jb9 f2 = jb9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((ib9) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((ib9) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < mk7.w1(f2.a).r4.s2.f()) {
            v6f c = v6f.c(1, R.drawable.msg_viewintopic, fj6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = f8fVar.M();
        ArrayList arrayList3 = jb9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ib9 ib9Var = (ib9) obj;
            v6f v6fVar2 = new v6f(16);
            v6fVar2.H = ib9Var;
            v6fVar2.N(this.b.contains(Integer.valueOf(ib9Var.a)));
            arrayList.add(v6fVar2);
        }
        f8fVar.L();
        f8fVar.U();
        arrayList.add(v6f.E(fj6.M0(2131752624, null)));
    }

    public final void o0(v6f v6fVar, View view) {
        if (v6fVar.d == 1) {
            p0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new mc7(this, (byte) 25));
            return;
        }
        if (v6fVar.a == 16 && (v6fVar.H instanceof ib9)) {
            if (!this.b.isEmpty()) {
                q0(v6fVar, view);
                return;
            }
            ib9 ib9Var = (ib9) v6fVar.H;
            if (ib9Var.g) {
                return;
            }
            Bundle i = y69.i(5, "chatMode");
            i.putLong("user_id", getUserConfig().e());
            i.putString("quick_reply", ib9Var.b);
            yv1 yv1Var = new yv1(i);
            yv1Var.Zb(ib9Var.a);
            presentFragment(yv1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.H1);
        jb9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.H1);
        super.onFragmentDestroy();
    }

    public final void q0(v6f v6fVar, View view) {
        ib9 ib9Var = (ib9) v6fVar.H;
        eb9 eb9Var = (eb9) view;
        Integer valueOf = Integer.valueOf(ib9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ib9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ib9Var.a));
        v6fVar.e = contains2;
        eb9Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            gva gvaVar = this.simpleActionBar;
            if (isEmpty) {
                gvaVar.M();
            } else {
                gvaVar.h0();
            }
        }
        this.simpleActionBar.a0(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            ib9 c = jb9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !jb9.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Z(z2, true);
        }
    }

    public final void r0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((v6f) arrayList.get(i2)).H instanceof ib9) {
                    ((ib9) ((v6f) arrayList.get(i2)).H).c = i2;
                }
            }
            jb9 f2 = jb9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = zt6.g(((ib9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new il7((byte) 22));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ib9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    n4e n4eVar = new n4e();
                    n4eVar.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = zt6.g(((ib9) arrayList2.get(i5)).a, i5, 1, n4eVar.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(n4eVar, new bg1((byte) 7));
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
