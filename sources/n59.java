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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n59 extends e implements jr7 {
    public static hd f;
    public tec a;
    public final ArrayList b;
    public rqa c;
    public int d;
    public boolean e;

    public n59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void g0(Activity activity, int i, String str, q59 q59Var, ysb ysbVar, shc shcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof vra) && ((vra) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder mdVar = z2 ? new md(0, ysbVar, activity) : new AlertDialog$Builder(0, ysbVar, activity);
        String M0 = ve6.M0((q59Var == null && str == null) ? 2131752632 : 2131752646, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        final a52 a52Var = new a52(activity, ysbVar);
        ov6.d0(i).O(gl.G0(), true);
        a52Var.setTextSize(1, 18.0f);
        a52Var.setText(q59Var == null ? str == null ? "" : str : q59Var.b);
        int i2 = ctb.j5;
        aub.X(a52Var, i2, ysbVar);
        aub.l(a52Var, 34, ctb.Oi, ysbVar);
        a52Var.setHintText(ve6.M0(2131752634, null));
        a52Var.setSingleLine(true);
        a52Var.setFocusable(true);
        aub.F(a52Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        a52Var.setImeOptions(6);
        a52Var.setBackgroundDrawable(null);
        a52Var.setPadding(0, 0, gl.M(42.0f), 0);
        a52Var.setFilters(new InputFilter[]{new qf6((byte) 1)});
        LinearLayout l = of4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        aub.X(textView, i2, ysbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ve6.M0((q59Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, uxe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        aub.X(textView2, ctb.q7, ysbVar);
        et2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, uxe.e(-1, -2, 83));
        Runnable[] runnableArr = {new dl8(r15, (byte) 24)};
        wu0 wu0Var = new wu0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        a52Var.addTextChangedListener(new cz(textView2, runnableArr, z, (byte) 10));
        l.addView(frameLayout, uxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(a52Var, uxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(l);
        hdVar.a = gl.M(292.0f);
        a52Var.setOnEditorActionListener(new k59(a52Var, i, q59Var, textView2, wu0Var, shcVar, hdVarArr, currentFocus));
        mdVar.j(ve6.M0(2131751311, null), new c36(a52Var, wu0Var, i, q59Var, textView2, shcVar));
        mdVar.g(ve6.M0(2131752562, null), new ze8((byte) 16));
        if (z2) {
            f = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(currentFocus, (byte) 2));
            hd hdVar2 = f;
            final boolean z3 = false ? 1 : 0;
            hdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: j59
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    a52 a52Var2 = a52Var;
                    switch (b) {
                        case 0:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            break;
                        default:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            break;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            hdVar.P = new vl7(a52Var, (byte) 25);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new se8(a52Var, (byte) 4));
            final byte b = 1;
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: j59
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    a52 a52Var2 = a52Var;
                    switch (b2) {
                        case 0:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            break;
                        default:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            break;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        a52Var.setSelection(a52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ve6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 6));
        qqa A = this.simpleActionBar.A();
        rqa a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(ve6.M0(2131751292, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(ve6.M0(2131751555, null));
        i94 i94Var = new i94(context, null, (byte) 2);
        tec tecVar = new tec(this, new lhc(this) { // from class: h59
            public final /* synthetic */ n59 b;

            {
                this.b = this;
            }

            @Override // lhc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                n59 n59Var = this.b;
                switch (b3) {
                    case 0:
                        n59Var.e0((ArrayList) obj, (oec) obj2);
                        break;
                    default:
                        n59Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new i59(this), new i59(this));
        this.a = tecVar;
        tecVar.x1();
        this.a.setSectionsDrawBackground(true);
        tec tecVar2 = this.a;
        tecVar2.g3.r = false;
        tecVar2.K1(new lhc(this) { // from class: h59
            public final /* synthetic */ n59 b;

            {
                this.b = this;
            }

            @Override // lhc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                n59 n59Var = this.b;
                switch (b3) {
                    case 0:
                        n59Var.e0((ArrayList) obj, (oec) obj2);
                        break;
                    default:
                        n59Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        i94Var.addView(this.a, uxe.c(-1.0f, -1));
        this.fragmentView = i94Var;
        return i94Var;
    }

    public final void d0() {
        this.b.clear();
        gl.e0(this.a, new mm0((byte) 23));
        this.simpleActionBar.M();
        this.a.F1(false);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tec tecVar;
        oec oecVar;
        if (i != nr7.F1 || (tecVar = this.a) == null || (oecVar = tecVar.g3) == null) {
            return;
        }
        oecVar.O(true);
    }

    public final void e0(ArrayList arrayList, oec oecVar) {
        String M0 = ve6.M0(2131752656, null);
        String M02 = ve6.M0(2131752643, null);
        fdc fdcVar = new fdc(2);
        fdcVar.m = M0;
        fdcVar.p = M02;
        fdcVar.n = "RestrictedEmoji";
        fdcVar.o = "📝";
        arrayList.add(fdcVar);
        oecVar.V();
        r59 f2 = r59.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((q59) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((q59) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < fg7.s1(f2.a).l4.j2.f()) {
            fdc c = fdc.c(1, R.drawable.msg_viewintopic, ve6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = oecVar.M();
        ArrayList arrayList3 = r59.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            q59 q59Var = (q59) obj;
            fdc fdcVar2 = new fdc(16);
            fdcVar2.H = q59Var;
            fdcVar2.M(this.b.contains(Integer.valueOf(q59Var.a)));
            arrayList.add(fdcVar2);
        }
        oecVar.L();
        oecVar.U();
        arrayList.add(fdc.D(ve6.M0(2131752654, null)));
    }

    public final void f0(fdc fdcVar, View view) {
        if (fdcVar.d == 1) {
            g0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new vl7(this, (byte) 24));
            return;
        }
        if (fdcVar.a == 16 && (fdcVar.H instanceof q59)) {
            if (!this.b.isEmpty()) {
                h0(fdcVar, view);
                return;
            }
            q59 q59Var = (q59) fdcVar.H;
            if (q59Var.g) {
                return;
            }
            Bundle j = sw6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", q59Var.b);
            ov1 ov1Var = new ov1(j);
            ov1Var.Lb(q59Var.a);
            presentFragment(ov1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(fdc fdcVar, View view) {
        q59 q59Var = (q59) fdcVar.H;
        m59 m59Var = (m59) view;
        Integer valueOf = Integer.valueOf(q59Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = q59Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(q59Var.a));
        fdcVar.e = contains2;
        m59Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            kqa kqaVar = this.simpleActionBar;
            if (isEmpty) {
                kqaVar.M();
            } else {
                kqaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            q59 c = r59.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !r59.g(c.b)) {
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
                if (((fdc) arrayList.get(i2)).H instanceof q59) {
                    ((q59) ((fdc) arrayList.get(i2)).H).c = i2;
                }
            }
            r59 f2 = r59.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = of4.g(((q59) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new yp7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((q59) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = of4.g(((q59) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ag2((byte) 5));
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
        getNotificationCenter().b(this, nr7.F1);
        r59.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
