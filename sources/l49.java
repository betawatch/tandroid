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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l49 extends e implements hq7 {
    public static id f;
    public odc a;
    public final ArrayList b;
    public kpa c;
    public int d;
    public boolean e;

    public l49() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void g0(Activity activity, int i, String str, o49 o49Var, trb trbVar, ngc ngcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f);
        id[] idVarArr = new id[1];
        AlertDialog$Builder ndVar = z2 ? new nd(0, trbVar, activity) : new AlertDialog$Builder(0, trbVar, activity);
        String M0 = xd6.M0((o49Var == null && str == null) ? 2131752632 : 2131752646, null);
        id idVar = ndVar.a;
        idVar.S = M0;
        final k42 k42Var = new k42(activity, trbVar);
        qu6.d0(i).O(hl.G0(), true);
        k42Var.setTextSize(1, 18.0f);
        k42Var.setText(o49Var == null ? str == null ? "" : str : o49Var.b);
        int i2 = xrb.j5;
        vsb.X(k42Var, i2, trbVar);
        vsb.l(k42Var, 34, xrb.Oi, trbVar);
        k42Var.setHintText(xd6.M0(2131752634, null));
        k42Var.setSingleLine(true);
        k42Var.setFocusable(true);
        vsb.F(k42Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        k42Var.setImeOptions(6);
        k42Var.setBackgroundDrawable(null);
        k42Var.setPadding(0, 0, hl.M(42.0f), 0);
        k42Var.setFilters(new InputFilter[]{new se6((byte) 1)});
        LinearLayout l = se4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0((o49Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, rwe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        vsb.X(textView2, xrb.q7, trbVar);
        ls2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, rwe.e(-1, -2, 83));
        Runnable[] runnableArr = {new hk8(r15, (byte) 22)};
        ku0 ku0Var = new ku0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        k42Var.addTextChangedListener(new qy(textView2, runnableArr, z, (byte) 10));
        l.addView(frameLayout, rwe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(k42Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ndVar.n(l);
        idVar.a = hl.M(292.0f);
        k42Var.setOnEditorActionListener(new i49(k42Var, i, o49Var, textView2, ku0Var, ngcVar, idVarArr, currentFocus));
        ndVar.j(xd6.M0(2131751311, null), new e26(k42Var, ku0Var, i, o49Var, textView2, ngcVar));
        ndVar.g(xd6.M0(2131752562, null), new vd8((byte) 16));
        if (z2) {
            f = idVar;
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(currentFocus, (byte) 2));
            id idVar2 = f;
            final boolean z3 = false ? 1 : 0;
            idVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: h49
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            break;
                        default:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            break;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            idVar.P = new uk7(k42Var, (byte) 25);
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new oo8(k42Var, (byte) 3));
            final byte b = 1;
            idVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: h49
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    k42 k42Var2 = k42Var;
                    switch (b2) {
                        case 0:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            break;
                        default:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            break;
                    }
                }
            });
            idVarArr[0].show();
        }
        idVarArr[r10].k0 = r10;
        k42Var.setSelection(k42Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(xd6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 7));
        jpa r = this.simpleActionBar.r();
        kpa a = r.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(xd6.M0(2131751292, null));
        r.a(2, R.drawable.msg_delete).setContentDescription(xd6.M0(2131751555, null));
        m84 m84Var = new m84(context, null, (byte) 2);
        odc odcVar = new odc(this, new ggc(this) { // from class: f49
            public final /* synthetic */ l49 b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                l49 l49Var = this.b;
                switch (b3) {
                    case 0:
                        l49Var.e0((ArrayList) obj, (jdc) obj2);
                        break;
                    default:
                        l49Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new g49(this), new g49(this));
        this.a = odcVar;
        odcVar.u1();
        this.a.setSectionsDrawBackground(true);
        odc odcVar2 = this.a;
        odcVar2.g3.r = false;
        odcVar2.H1(new ggc(this) { // from class: f49
            public final /* synthetic */ l49 b;

            {
                this.b = this;
            }

            @Override // ggc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                l49 l49Var = this.b;
                switch (b3) {
                    case 0:
                        l49Var.e0((ArrayList) obj, (jdc) obj2);
                        break;
                    default:
                        l49Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        m84Var.addView(this.a, rwe.c(-1.0f, -1));
        this.fragmentView = m84Var;
        return m84Var;
    }

    public final void d0() {
        this.b.clear();
        hl.e0(this.a, new bm0((byte) 23));
        this.simpleActionBar.x();
        this.a.C1(false);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        odc odcVar;
        jdc jdcVar;
        if (i != lq7.F1 || (odcVar = this.a) == null || (jdcVar = odcVar.g3) == null) {
            return;
        }
        jdcVar.O(true);
    }

    public final void e0(ArrayList arrayList, jdc jdcVar) {
        String M0 = xd6.M0(2131752656, null);
        String M02 = xd6.M0(2131752643, null);
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.p = M02;
        accVar.n = "RestrictedEmoji";
        accVar.o = "📝";
        arrayList.add(accVar);
        jdcVar.V();
        p49 f2 = p49.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((o49) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((o49) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ef7.s1(f2.a).l4.j2.f()) {
            acc c = acc.c(1, R.drawable.msg_viewintopic, xd6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = jdcVar.M();
        ArrayList arrayList3 = p49.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            o49 o49Var = (o49) obj;
            acc accVar2 = new acc(16);
            accVar2.H = o49Var;
            accVar2.L(this.b.contains(Integer.valueOf(o49Var.a)));
            arrayList.add(accVar2);
        }
        jdcVar.L();
        jdcVar.U();
        arrayList.add(acc.C(xd6.M0(2131752654, null)));
    }

    public final void f0(acc accVar, View view) {
        if (accVar.d == 1) {
            g0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new uk7(this, (byte) 24));
            return;
        }
        if (accVar.a == 16 && (accVar.H instanceof o49)) {
            if (!this.b.isEmpty()) {
                h0(accVar, view);
                return;
            }
            o49 o49Var = (o49) accVar.H;
            if (o49Var.g) {
                return;
            }
            Bundle j = uv6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", o49Var.b);
            cv1 cv1Var = new cv1(j);
            cv1Var.Lb(o49Var.a);
            presentFragment(cv1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(acc accVar, View view) {
        o49 o49Var = (o49) accVar.H;
        k49 k49Var = (k49) view;
        Integer valueOf = Integer.valueOf(o49Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = o49Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.C1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(o49Var.a));
        accVar.e = contains2;
        k49Var.d.a(contains2, true);
        if (this.simpleActionBar.y() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            cpa cpaVar = this.simpleActionBar;
            if (isEmpty) {
                cpaVar.x();
            } else {
                cpaVar.L();
            }
        }
        this.simpleActionBar.H(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            o49 c = p49.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !p49.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    public final void i0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((acc) arrayList.get(i2)).H instanceof o49) {
                    ((o49) ((acc) arrayList.get(i2)).H).c = i2;
                }
            }
            p49 f2 = p49.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = se4.g(((o49) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new xo7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((o49) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = se4.g(((o49) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new hf2((byte) 5));
                    f2.l();
                    return;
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
        getNotificationCenter().b(this, lq7.F1);
        p49.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
