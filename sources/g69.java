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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g69 extends e implements zr7 {
    public static pd f;
    public pfc a;
    public final ArrayList b;
    public hra c;
    public int d;
    public boolean e;

    public g69() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public static void h0(Activity activity, int i, String str, j69 j69Var, rtb rtbVar, pic picVar) {
        ?? r11;
        e Q = LaunchActivity.Q();
        Activity X = ol.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof osa) && ((osa) Q.getFragmentView()).R() > ol.M(20.0f);
        pd[] pdVarArr = new pd[1];
        AlertDialog$Builder udVar = z2 ? new ud(0, rtbVar, activity) : new AlertDialog$Builder(0, rtbVar, activity);
        String M0 = of6.M0((j69Var == null && str == null) ? 2131752632 : 2131752646, null);
        pd pdVar = udVar.a;
        pdVar.S = M0;
        final n52 n52Var = new n52(activity, rtbVar);
        gw6.d0(i).O(ol.G0(), true);
        n52Var.setTextSize(1, 18.0f);
        n52Var.setText(j69Var == null ? str == null ? "" : str : j69Var.b);
        int i2 = wtb.j5;
        uub.X(n52Var, i2, rtbVar);
        uub.l(n52Var, 34, wtb.Oi, rtbVar);
        n52Var.setHintText(of6.M0(2131752634, null));
        n52Var.setSingleLine(true);
        n52Var.setFocusable(true);
        uub.F(n52Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        n52Var.setImeOptions(6);
        n52Var.setBackgroundDrawable(null);
        n52Var.setPadding(0, 0, ol.M(42.0f), 0);
        n52Var.setFilters(new InputFilter[]{new jg6((byte) 1)});
        LinearLayout m = wt2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0((j69Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, sye.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        uub.X(textView2, wtb.q7, rtbVar);
        wt2.r(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, sye.e(-1, -2, 83));
        Runnable[] runnableArr = {new qj8(r15, r9)};
        iv0 iv0Var = new iv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        byte b = 25;
        n52Var.addTextChangedListener(new pz(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(n52Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        udVar.n(m);
        pdVar.a = ol.M(292.0f);
        n52Var.setOnEditorActionListener(new d69(n52Var, i, j69Var, textView2, iv0Var, picVar, pdVarArr, currentFocus));
        udVar.j(of6.M0(2131751311, null), new v36(n52Var, iv0Var, i, j69Var, textView2, picVar));
        udVar.g(of6.M0(2131752562, null), new yf8((byte) 15));
        if (z2) {
            f = pdVar;
            r11 = 0;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(currentFocus, (byte) 2));
            pd pdVar2 = f;
            final boolean z3 = false ? 1 : 0;
            pdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: c69
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = z3;
                    n52 n52Var2 = n52Var;
                    switch (b2) {
                        case 0:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            break;
                        default:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            break;
                    }
                }
            });
            f.q(250L);
        } else {
            r11 = 0;
            pdVar.P = new km7(n52Var, b);
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new if8(n52Var, (byte) 4));
            final byte b2 = 1;
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: c69
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b22 = b2;
                    n52 n52Var2 = n52Var;
                    switch (b22) {
                        case 0:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            break;
                        default:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            break;
                    }
                }
            });
            pdVarArr[0].show();
        }
        pdVarArr[r11].k0 = r11;
        n52Var.setSelection(n52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setTitle(of6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 6));
        gra z = this.simpleActionBar.z();
        hra a = z.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(of6.M0(2131751292, null));
        z.a(2, R.drawable.msg_delete).setContentDescription(of6.M0(2131751555, null));
        ba4 ba4Var = new ba4(context, null, (byte) 2);
        pfc pfcVar = new pfc(this, new iic(this) { // from class: a69
            public final /* synthetic */ g69 b;

            {
                this.b = this;
            }

            @Override // iic
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                g69 g69Var = this.b;
                switch (b3) {
                    case 0:
                        g69Var.f0((ArrayList) obj, (kfc) obj2);
                        break;
                    default:
                        g69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new b69(this), new b69(this));
        this.a = pfcVar;
        pfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        pfc pfcVar2 = this.a;
        pfcVar2.g3.r = false;
        pfcVar2.L1(new iic(this) { // from class: a69
            public final /* synthetic */ g69 b;

            {
                this.b = this;
            }

            @Override // iic
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                g69 g69Var = this.b;
                switch (b3) {
                    case 0:
                        g69Var.f0((ArrayList) obj, (kfc) obj2);
                        break;
                    default:
                        g69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ba4Var.addView(this.a, sye.c(-1.0f, -1));
        this.fragmentView = ba4Var;
        return ba4Var;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pfc pfcVar;
        kfc kfcVar;
        if (i != ds7.F1 || (pfcVar = this.a) == null || (kfcVar = pfcVar.g3) == null) {
            return;
        }
        kfcVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        ol.e0(this.a, new ym0((byte) 23));
        this.simpleActionBar.M();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, kfc kfcVar) {
        String M0 = of6.M0(2131752656, null);
        String M02 = of6.M0(2131752643, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.n = "RestrictedEmoji";
        becVar.o = "📝";
        arrayList.add(becVar);
        kfcVar.V();
        k69 f2 = k69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((j69) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((j69) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < yg7.s1(f2.a).l4.k2.f()) {
            bec c = bec.c(1, R.drawable.msg_viewintopic, of6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kfcVar.M();
        ArrayList arrayList3 = k69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            j69 j69Var = (j69) obj;
            bec becVar2 = new bec(16);
            becVar2.H = j69Var;
            becVar2.M(this.b.contains(Integer.valueOf(j69Var.a)));
            arrayList.add(becVar2);
        }
        kfcVar.L();
        kfcVar.U();
        arrayList.add(bec.D(of6.M0(2131752654, null)));
    }

    public final void g0(bec becVar, View view) {
        if (becVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new km7(this, (byte) 24));
            return;
        }
        if (becVar.a == 16 && (becVar.H instanceof j69)) {
            if (!this.b.isEmpty()) {
                i0(becVar, view);
                return;
            }
            j69 j69Var = (j69) becVar.H;
            if (j69Var.g) {
                return;
            }
            Bundle j = my6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", j69Var.b);
            bw1 bw1Var = new bw1(j);
            bw1Var.Mb(j69Var.a);
            presentFragment(bw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(bec becVar, View view) {
        j69 j69Var = (j69) becVar.H;
        f69 f69Var = (f69) view;
        Integer valueOf = Integer.valueOf(j69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = j69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(j69Var.a));
        becVar.e = contains2;
        f69Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            ara araVar = this.simpleActionBar;
            if (isEmpty) {
                araVar.M();
            } else {
                araVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            j69 c = k69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !k69.g(c.b)) {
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
                if (((bec) arrayList.get(i2)).H instanceof j69) {
                    ((j69) ((bec) arrayList.get(i2)).H).c = i2;
                }
            }
            k69 f2 = k69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ig4.g(((j69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new oq7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((j69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ig4.g(((j69) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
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
        getNotificationCenter().b(this, ds7.F1);
        k69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
