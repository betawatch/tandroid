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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h69 extends e implements as7 {
    public static pd f;
    public qfc a;
    public final ArrayList b;
    public ira c;
    public int d;
    public boolean e;

    public h69() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public static void h0(Activity activity, int i, String str, k69 k69Var, stb stbVar, qic qicVar) {
        ?? r11;
        e Q = LaunchActivity.Q();
        Activity X = ol.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > ol.M(20.0f);
        pd[] pdVarArr = new pd[1];
        AlertDialog$Builder udVar = z2 ? new ud(0, stbVar, activity) : new AlertDialog$Builder(0, stbVar, activity);
        String M0 = pf6.M0((k69Var == null && str == null) ? 2131752632 : 2131752646, null);
        pd pdVar = udVar.a;
        pdVar.S = M0;
        final n52 n52Var = new n52(activity, stbVar);
        hw6.d0(i).O(ol.G0(), true);
        n52Var.setTextSize(1, 18.0f);
        n52Var.setText(k69Var == null ? str == null ? "" : str : k69Var.b);
        int i2 = xtb.j5;
        vub.X(n52Var, i2, stbVar);
        vub.l(n52Var, 34, xtb.Oi, stbVar);
        n52Var.setHintText(pf6.M0(2131752634, null));
        n52Var.setSingleLine(true);
        n52Var.setFocusable(true);
        vub.F(n52Var, xtb.k6, xtb.l6, xtb.p7, stbVar);
        n52Var.setImeOptions(6);
        n52Var.setBackgroundDrawable(null);
        n52Var.setPadding(0, 0, ol.M(42.0f), 0);
        n52Var.setFilters(new InputFilter[]{new kg6((byte) 1)});
        LinearLayout m = wt2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        vub.X(textView, i2, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(pf6.M0((k69Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, tye.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        vub.X(textView2, xtb.q7, stbVar);
        wt2.r(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, tye.e(-1, -2, 83));
        Runnable[] runnableArr = {new rj8(r15, r9)};
        iv0 iv0Var = new iv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        byte b = 25;
        n52Var.addTextChangedListener(new pz(textView2, runnableArr, z, (byte) 10));
        m.addView(frameLayout, tye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(n52Var, tye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        udVar.n(m);
        pdVar.a = ol.M(292.0f);
        n52Var.setOnEditorActionListener(new e69(n52Var, i, k69Var, textView2, iv0Var, qicVar, pdVarArr, currentFocus));
        udVar.j(pf6.M0(2131751311, null), new w36(n52Var, iv0Var, i, k69Var, textView2, qicVar));
        udVar.g(pf6.M0(2131752562, null), new zf8((byte) 15));
        if (z2) {
            f = pdVar;
            r11 = 0;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(currentFocus, (byte) 2));
            pd pdVar2 = f;
            final boolean z3 = false ? 1 : 0;
            pdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: d69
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
            pdVar.P = new lm7(n52Var, b);
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new jf8(n52Var, (byte) 4));
            final byte b2 = 1;
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: d69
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
        this.simpleActionBar.setTitle(pf6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 6));
        hra z = this.simpleActionBar.z();
        ira a = z.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(pf6.M0(2131751292, null));
        z.a(2, R.drawable.msg_delete).setContentDescription(pf6.M0(2131751555, null));
        ca4 ca4Var = new ca4(context, null, (byte) 2);
        qfc qfcVar = new qfc(this, new jic(this) { // from class: b69
            public final /* synthetic */ h69 b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                h69 h69Var = this.b;
                switch (b3) {
                    case 0:
                        h69Var.f0((ArrayList) obj, (lfc) obj2);
                        break;
                    default:
                        h69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new c69(this), new c69(this));
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        qfcVar2.L1(new jic(this) { // from class: b69
            public final /* synthetic */ h69 b;

            {
                this.b = this;
            }

            @Override // jic
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                h69 h69Var = this.b;
                switch (b3) {
                    case 0:
                        h69Var.f0((ArrayList) obj, (lfc) obj2);
                        break;
                    default:
                        h69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ca4Var.addView(this.a, tye.c(-1.0f, -1));
        this.fragmentView = ca4Var;
        return ca4Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        lfc lfcVar;
        if (i != es7.F1 || (qfcVar = this.a) == null || (lfcVar = qfcVar.g3) == null) {
            return;
        }
        lfcVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        ol.e0(this.a, new ym0((byte) 23));
        this.simpleActionBar.M();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, lfc lfcVar) {
        String M0 = pf6.M0(2131752656, null);
        String M02 = pf6.M0(2131752643, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.n = "RestrictedEmoji";
        cecVar.o = "📝";
        arrayList.add(cecVar);
        lfcVar.V();
        l69 f2 = l69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((k69) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((k69) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < zg7.s1(f2.a).l4.j2.f()) {
            cec c = cec.c(1, R.drawable.msg_viewintopic, pf6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = lfcVar.M();
        ArrayList arrayList3 = l69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            k69 k69Var = (k69) obj;
            cec cecVar2 = new cec(16);
            cecVar2.H = k69Var;
            cecVar2.M(this.b.contains(Integer.valueOf(k69Var.a)));
            arrayList.add(cecVar2);
        }
        lfcVar.L();
        lfcVar.U();
        arrayList.add(cec.D(pf6.M0(2131752654, null)));
    }

    public final void g0(cec cecVar, View view) {
        if (cecVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new lm7(this, (byte) 24));
            return;
        }
        if (cecVar.a == 16 && (cecVar.H instanceof k69)) {
            if (!this.b.isEmpty()) {
                i0(cecVar, view);
                return;
            }
            k69 k69Var = (k69) cecVar.H;
            if (k69Var.g) {
                return;
            }
            Bundle j = ny6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", k69Var.b);
            bw1 bw1Var = new bw1(j);
            bw1Var.Mb(k69Var.a);
            presentFragment(bw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(cec cecVar, View view) {
        k69 k69Var = (k69) cecVar.H;
        g69 g69Var = (g69) view;
        Integer valueOf = Integer.valueOf(k69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = k69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(k69Var.a));
        cecVar.e = contains2;
        g69Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            bra braVar = this.simpleActionBar;
            if (isEmpty) {
                braVar.M();
            } else {
                braVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            k69 c = l69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !l69.g(c.b)) {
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
                if (((cec) arrayList.get(i2)).H instanceof k69) {
                    ((k69) ((cec) arrayList.get(i2)).H).c = i2;
                }
            }
            l69 f2 = l69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = jg4.g(((k69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new pq7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((k69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = jg4.g(((k69) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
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
        getNotificationCenter().b(this, es7.F1);
        l69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
