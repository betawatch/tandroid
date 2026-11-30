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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f39 extends e implements ap7 {
    public static hd f;
    public hcc a;
    public final ArrayList b;
    public doa c;
    public int d;
    public boolean e;

    public f39() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void f0(Activity activity, int i, String str, i39 i39Var, kqb kqbVar, gfc gfcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof jpa) && ((jpa) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder mdVar = z2 ? new md(0, kqbVar, activity) : new AlertDialog$Builder(0, kqbVar, activity);
        String M0 = sc6.M0((i39Var == null && str == null) ? 2131752632 : 2131752646, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        final k42 k42Var = new k42(activity, kqbVar);
        ot6.d0(i).O(gl.G0(), true);
        k42Var.setTextSize(1, 18.0f);
        k42Var.setText(i39Var == null ? str == null ? "" : str : i39Var.b);
        int i2 = pqb.j5;
        nrb.X(k42Var, i2, kqbVar);
        nrb.l(k42Var, 34, pqb.Oi, kqbVar);
        k42Var.setHintText(sc6.M0(2131752634, null));
        k42Var.setSingleLine(true);
        k42Var.setFocusable(true);
        nrb.F(k42Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        k42Var.setImeOptions(6);
        k42Var.setBackgroundDrawable(null);
        k42Var.setPadding(0, 0, gl.M(42.0f), 0);
        k42Var.setFilters(new InputFilter[]{new nd6((byte) 1)});
        LinearLayout m = ks2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0((i39Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, que.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        nrb.X(textView2, pqb.q7, kqbVar);
        ks2.r(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, que.e(-1, -2, 83));
        Runnable[] runnableArr = {new om8(r15, (byte) 22)};
        ku0 ku0Var = new ku0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        k42Var.addTextChangedListener(new qy(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, que.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k42Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(m);
        hdVar.a = gl.M(292.0f);
        k42Var.setOnEditorActionListener(new c39(k42Var, i, i39Var, textView2, ku0Var, gfcVar, hdVarArr, currentFocus));
        mdVar.j(sc6.M0(2131751311, null), new b16(k42Var, ku0Var, i, i39Var, textView2, gfcVar));
        mdVar.g(sc6.M0(2131752562, null), new q09((byte) 5));
        if (z2) {
            f = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new j41(currentFocus, (byte) 2));
            hd hdVar2 = f;
            final boolean z3 = false ? 1 : 0;
            hdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: b39
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            break;
                        default:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            break;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            hdVar.P = new sj7(k42Var, (byte) 25);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new gn8(k42Var, (byte) 3));
            final byte b = 1;
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: b39
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    k42 k42Var2 = k42Var;
                    switch (b2) {
                        case 0:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            break;
                        default:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            break;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        k42Var.setSelection(k42Var.getText().length());
    }

    public final void c0() {
        this.b.clear();
        gl.e0(this.a, new bm0((byte) 23));
        this.simpleActionBar.y();
        this.a.C1(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(sc6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 7));
        coa r = this.simpleActionBar.r();
        doa a = r.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(sc6.M0(2131751292, null));
        r.a(2, R.drawable.msg_delete).setContentDescription(sc6.M0(2131751555, null));
        k84 k84Var = new k84(context, null, (byte) 2);
        hcc hccVar = new hcc(this, new zec(this) { // from class: z29
            public final /* synthetic */ f39 b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                f39 f39Var = this.b;
                switch (b3) {
                    case 0:
                        f39Var.d0((ArrayList) obj, (ccc) obj2);
                        break;
                    default:
                        f39Var.h0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new a39(this), new a39(this));
        this.a = hccVar;
        hccVar.u1();
        this.a.setSectionsDrawBackground(true);
        hcc hccVar2 = this.a;
        hccVar2.g3.r = false;
        hccVar2.H1(new zec(this) { // from class: z29
            public final /* synthetic */ f39 b;

            {
                this.b = this;
            }

            @Override // zec
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                f39 f39Var = this.b;
                switch (b3) {
                    case 0:
                        f39Var.d0((ArrayList) obj, (ccc) obj2);
                        break;
                    default:
                        f39Var.h0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        k84Var.addView(this.a, que.c(-1.0f, -1));
        this.fragmentView = k84Var;
        return k84Var;
    }

    public final void d0(ArrayList arrayList, ccc cccVar) {
        String M0 = sc6.M0(2131752656, null);
        String M02 = sc6.M0(2131752643, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.n = "RestrictedEmoji";
        tacVar.o = "📝";
        arrayList.add(tacVar);
        cccVar.V();
        j39 f2 = j39.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((i39) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((i39) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ce7.s1(f2.a).l4.i2.f()) {
            tac c = tac.c(1, R.drawable.msg_viewintopic, sc6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = cccVar.M();
        ArrayList arrayList3 = j39.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            i39 i39Var = (i39) obj;
            tac tacVar2 = new tac(16);
            tacVar2.H = i39Var;
            tacVar2.L(this.b.contains(Integer.valueOf(i39Var.a)));
            arrayList.add(tacVar2);
        }
        cccVar.L();
        cccVar.U();
        arrayList.add(tac.C(sc6.M0(2131752654, null)));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hcc hccVar;
        ccc cccVar;
        if (i != ep7.F1 || (hccVar = this.a) == null || (cccVar = hccVar.g3) == null) {
            return;
        }
        cccVar.O(true);
    }

    public final void e0(tac tacVar, View view) {
        if (tacVar.d == 1) {
            f0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new sj7(this, (byte) 24));
            return;
        }
        if (tacVar.a == 16 && (tacVar.H instanceof i39)) {
            if (!this.b.isEmpty()) {
                g0(tacVar, view);
                return;
            }
            i39 i39Var = (i39) tacVar.H;
            if (i39Var.g) {
                return;
            }
            Bundle j = uv6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", i39Var.b);
            cv1 cv1Var = new cv1(j);
            cv1Var.Lb(i39Var.a);
            presentFragment(cv1Var);
        }
    }

    public final void g0(tac tacVar, View view) {
        i39 i39Var = (i39) tacVar.H;
        e39 e39Var = (e39) view;
        Integer valueOf = Integer.valueOf(i39Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = i39Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.C1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(i39Var.a));
        tacVar.e = contains2;
        e39Var.d.a(contains2, true);
        if (this.simpleActionBar.z() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            vna vnaVar = this.simpleActionBar;
            if (isEmpty) {
                vnaVar.y();
            } else {
                vnaVar.L();
            }
        }
        this.simpleActionBar.H(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            i39 c = j39.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !j39.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((tac) arrayList.get(i2)).H instanceof i39) {
                    ((i39) ((tac) arrayList.get(i2)).H).c = i2;
                }
            }
            j39 f2 = j39.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = me4.g(((i39) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new sn7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((i39) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = me4.g(((i39) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new gf2((byte) 5));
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
        getNotificationCenter().b(this, ep7.F1);
        j39.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
