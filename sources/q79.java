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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q79 extends e implements nt7 {
    public static qd f;
    public fhc a;
    public final ArrayList b;
    public usa c;
    public int d;
    public boolean e;

    public q79() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static void h0(Activity activity, int i, String str, t79 t79Var, hvb hvbVar, fkc fkcVar) {
        ?? r9;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = Q != null && (Q.getFragmentView() instanceof bua) && ((bua) Q.getFragmentView()).R() > pl.M(20.0f);
        qd[] qdVarArr = new qd[1];
        AlertDialog$Builder vdVar = z ? new vd(0, hvbVar, activity) : new AlertDialog$Builder(0, hvbVar, activity);
        String M0 = ag6.M0((t79Var == null && str == null) ? 2131752632 : 2131752646, null);
        qd qdVar = vdVar.a;
        qdVar.S = M0;
        final n52 n52Var = new n52(activity, hvbVar);
        sw6.d0(i).O(pl.G0(), true);
        n52Var.setTextSize(1, 18.0f);
        n52Var.setText(t79Var == null ? str == null ? "" : str : t79Var.b);
        int i2 = lvb.j5;
        jwb.X(n52Var, i2, hvbVar);
        jwb.l(n52Var, 34, lvb.Oi, hvbVar);
        n52Var.setHintText(ag6.M0(2131752634, null));
        n52Var.setSingleLine(true);
        n52Var.setFocusable(true);
        jwb.F(n52Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        n52Var.setImeOptions(6);
        n52Var.setBackgroundDrawable(null);
        n52Var.setPadding(0, 0, pl.M(42.0f), 0);
        n52Var.setFilters(new InputFilter[]{new vg6((byte) 1)});
        LinearLayout l = tg4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0((t79Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, j0f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        jwb.X(textView2, lvb.q7, hvbVar);
        zt2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, j0f.e(-1, -2, 83));
        Runnable[] runnableArr = {new l79(r15, (byte) 0)};
        jv0 jv0Var = new jv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        n52Var.addTextChangedListener(new qz(textView2, runnableArr, false ? 1 : 0, (byte) 10));
        l.addView(frameLayout, j0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(n52Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        vdVar.n(l);
        qdVar.a = pl.M(292.0f);
        n52Var.setOnEditorActionListener(new n79(n52Var, i, t79Var, textView2, jv0Var, fkcVar, qdVarArr, currentFocus));
        vdVar.j(ag6.M0(2131751311, null), new g46(n52Var, jv0Var, i, t79Var, textView2, fkcVar));
        vdVar.g(ag6.M0(2131752562, null), new ab8((byte) 20));
        if (z) {
            f = qdVar;
            r9 = 0;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(currentFocus, (byte) 2));
            qd qdVar2 = f;
            final boolean z2 = false ? 1 : 0;
            qdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: m79
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z2;
                    n52 n52Var2 = n52Var;
                    switch (b) {
                        case 0:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            break;
                        default:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            break;
                    }
                }
            });
            f.q(250L);
        } else {
            r9 = 0;
            qdVar.P = new wm7(n52Var, (byte) 24);
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new rg8(n52Var, (byte) 4));
            final byte b = 1;
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: m79
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    n52 n52Var2 = n52Var;
                    switch (b2) {
                        case 0:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            break;
                        default:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            break;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qdVarArr[r9].k0 = r9;
        n52Var.setSelection(n52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setTitle(ag6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 6));
        tsa z = this.simpleActionBar.z();
        usa a = z.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(ag6.M0(2131751292, null));
        z.a(2, R.drawable.msg_delete).setContentDescription(ag6.M0(2131751555, null));
        ba4 ba4Var = new ba4(context, null, (byte) 2);
        fhc fhcVar = new fhc(this, new yjc(this) { // from class: j79
            public final /* synthetic */ q79 b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                q79 q79Var = this.b;
                switch (b3) {
                    case 0:
                        q79Var.f0((ArrayList) obj, (ahc) obj2);
                        break;
                    default:
                        q79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new k79(this), new k79(this));
        this.a = fhcVar;
        fhcVar.x1();
        this.a.setSectionsDrawBackground(true);
        fhc fhcVar2 = this.a;
        fhcVar2.g3.r = false;
        fhcVar2.K1(new yjc(this) { // from class: j79
            public final /* synthetic */ q79 b;

            {
                this.b = this;
            }

            @Override // yjc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                q79 q79Var = this.b;
                switch (b3) {
                    case 0:
                        q79Var.f0((ArrayList) obj, (ahc) obj2);
                        break;
                    default:
                        q79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ba4Var.addView(this.a, j0f.c(-1.0f, -1));
        this.fragmentView = ba4Var;
        return ba4Var;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fhc fhcVar;
        ahc ahcVar;
        if (i != rt7.H1 || (fhcVar = this.a) == null || (ahcVar = fhcVar.g3) == null) {
            return;
        }
        ahcVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        pl.e0(this.a, new zm0((byte) 23));
        this.simpleActionBar.L();
        this.a.F1(false);
    }

    public final void f0(ArrayList arrayList, ahc ahcVar) {
        String M0 = ag6.M0(2131752656, null);
        String M02 = ag6.M0(2131752643, null);
        rfc rfcVar = new rfc(2);
        rfcVar.m = M0;
        rfcVar.p = M02;
        rfcVar.n = "RestrictedEmoji";
        rfcVar.o = "📝";
        arrayList.add(rfcVar);
        ahcVar.V();
        u79 f2 = u79.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((t79) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((t79) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < kh7.s1(f2.a).n4.l2.f()) {
            rfc c = rfc.c(1, R.drawable.msg_viewintopic, ag6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = ahcVar.M();
        ArrayList arrayList3 = u79.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            t79 t79Var = (t79) obj;
            rfc rfcVar2 = new rfc(16);
            rfcVar2.H = t79Var;
            rfcVar2.M(this.b.contains(Integer.valueOf(t79Var.a)));
            arrayList.add(rfcVar2);
        }
        ahcVar.L();
        ahcVar.U();
        arrayList.add(rfc.D(ag6.M0(2131752654, null)));
    }

    public final void g0(rfc rfcVar, View view) {
        if (rfcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new wm7(this, (byte) 23));
            return;
        }
        if (rfcVar.a == 16 && (rfcVar.H instanceof t79)) {
            if (!this.b.isEmpty()) {
                i0(rfcVar, view);
                return;
            }
            t79 t79Var = (t79) rfcVar.H;
            if (t79Var.g) {
                return;
            }
            Bundle j = wx6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", t79Var.b);
            bw1 bw1Var = new bw1(j);
            bw1Var.Nb(t79Var.a);
            presentFragment(bw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(rfc rfcVar, View view) {
        t79 t79Var = (t79) rfcVar.H;
        p79 p79Var = (p79) view;
        Integer valueOf = Integer.valueOf(t79Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = t79Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(t79Var.a));
        rfcVar.e = contains2;
        p79Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            nsa nsaVar = this.simpleActionBar;
            if (isEmpty) {
                nsaVar.L();
            } else {
                nsaVar.f0();
            }
        }
        this.simpleActionBar.Y(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            t79 c = u79.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !u79.g(c.b)) {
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((rfc) arrayList.get(i2)).H instanceof t79) {
                    ((t79) ((rfc) arrayList.get(i2)).H).c = i2;
                }
            }
            u79 f2 = u79.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = tg4.g(((t79) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new cr7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((t79) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = tg4.g(((t79) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ng2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.H1);
        u79.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
