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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aa9 extends e implements ov7 {
    public static de f;
    public yjc a;
    public final ArrayList b;
    public jva c;
    public int d;
    public boolean e;

    public aa9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void i0(Activity activity, int i, String str, da9 da9Var, ayb aybVar, zmc zmcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof nwa) && ((nwa) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        AlertDialog$Builder ieVar = z2 ? new ie(0, aybVar, activity) : new AlertDialog$Builder(0, aybVar, activity);
        String M0 = ii6.M0((da9Var == null && str == null) ? 2131752634 : 2131752648, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        final s52 s52Var = new s52(activity, aybVar);
        qy6.d0(i).O(bm.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        s52Var.setText(da9Var == null ? str == null ? "" : str : da9Var.b);
        int i2 = eyb.d5;
        gzb.X(s52Var, i2, aybVar);
        gzb.l(s52Var, 34, eyb.Gi, aybVar);
        s52Var.setHintText(ii6.M0(2131752636, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        gzb.F(s52Var, eyb.e6, eyb.f6, eyb.j7, aybVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, bm.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new dj6((byte) 1)});
        LinearLayout k = zu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        gzb.X(textView, i2, aybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0((da9Var == null && str == null) ? 2131752635 : 2131752649, null));
        frameLayout.addView(textView, j3f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        gzb.X(textView2, eyb.k7, aybVar);
        zu2.p(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, j3f.e(-1, -2, 83));
        Runnable[] runnableArr = {new j49(r15, (byte) 5)};
        tv0 tv0Var = new tv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        s52Var.addTextChangedListener(new b00(textView2, runnableArr, z, (byte) 10));
        k.addView(frameLayout, j3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(s52Var, j3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(k);
        deVar.a = bm.M(292.0f);
        s52Var.setOnEditorActionListener(new x99(s52Var, i, da9Var, textView2, tv0Var, zmcVar, deVarArr, currentFocus));
        ieVar.j(ii6.M0(2131751313, null), new i66(s52Var, tv0Var, i, da9Var, textView2, zmcVar));
        ieVar.g(ii6.M0(2131752564, null), new jd8((byte) 20));
        if (z2) {
            f = deVar;
            r10 = 0;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, (byte) 2));
            de deVar2 = f;
            final boolean z3 = false ? 1 : 0;
            deVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: w99
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            deVar.P = new mb7(s52Var, (byte) 26);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new zi8(s52Var, (byte) 4));
            final byte b = 1;
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: w99
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    s52 s52Var2 = s52Var;
                    switch (b2) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            break;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[r10].k0 = r10;
        s52Var.setSelection(s52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(ii6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 6));
        iva A = this.simpleActionBar.A();
        jva a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(ii6.M0(2131751294, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(ii6.M0(2131751557, null));
        za4 za4Var = new za4(context, null, (byte) 2);
        yjc yjcVar = new yjc(this, new smc(this) { // from class: u99
            public final /* synthetic */ aa9 b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                aa9 aa9Var = this.b;
                switch (b3) {
                    case 0:
                        aa9Var.g0((ArrayList) obj, (tjc) obj2);
                        break;
                    default:
                        aa9Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new v99(this), new v99(this));
        this.a = yjcVar;
        yjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        yjc yjcVar2 = this.a;
        yjcVar2.h3.r = false;
        yjcVar2.L1(new smc(this) { // from class: u99
            public final /* synthetic */ aa9 b;

            {
                this.b = this;
            }

            @Override // smc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                aa9 aa9Var = this.b;
                switch (b3) {
                    case 0:
                        aa9Var.g0((ArrayList) obj, (tjc) obj2);
                        break;
                    default:
                        aa9Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        za4Var.addView(this.a, j3f.c(-1.0f, -1));
        this.fragmentView = za4Var;
        return za4Var;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yjc yjcVar;
        tjc tjcVar;
        if (i != sv7.H1 || (yjcVar = this.a) == null || (tjcVar = yjcVar.h3) == null) {
            return;
        }
        tjcVar.O(true);
    }

    public final void f0() {
        this.b.clear();
        bm.e0(this.a, new jn0((byte) 22));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void g0(ArrayList arrayList, tjc tjcVar) {
        String M0 = ii6.M0(2131752658, null);
        String M02 = ii6.M0(2131752645, null);
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.p = M02;
        iicVar.n = "RestrictedEmoji";
        iicVar.o = "📝";
        arrayList.add(iicVar);
        tjcVar.V();
        ea9 f2 = ea9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((da9) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((da9) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < mj7.s1(f2.a).n4.j2.f()) {
            iic c = iic.c(1, R.drawable.msg_viewintopic, ii6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = tjcVar.M();
        ArrayList arrayList3 = ea9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            da9 da9Var = (da9) obj;
            iic iicVar2 = new iic(16);
            iicVar2.H = da9Var;
            iicVar2.N(this.b.contains(Integer.valueOf(da9Var.a)));
            arrayList.add(iicVar2);
        }
        tjcVar.L();
        tjcVar.U();
        arrayList.add(iic.E(ii6.M0(2131752656, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(iic iicVar, View view) {
        if (iicVar.d == 1) {
            i0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new mb7(this, (byte) 25));
            return;
        }
        if (iicVar.a == 16 && (iicVar.H instanceof da9)) {
            if (!this.b.isEmpty()) {
                j0(iicVar, view);
                return;
            }
            da9 da9Var = (da9) iicVar.H;
            if (da9Var.g) {
                return;
            }
            Bundle j = e37.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", da9Var.b);
            gw1 gw1Var = new gw1(j);
            gw1Var.Kb(da9Var.a);
            presentFragment(gw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(iic iicVar, View view) {
        da9 da9Var = (da9) iicVar.H;
        z99 z99Var = (z99) view;
        Integer valueOf = Integer.valueOf(da9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = da9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(da9Var.a));
        iicVar.e = contains2;
        z99Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            cva cvaVar = this.simpleActionBar;
            if (isEmpty) {
                cvaVar.L();
            } else {
                cvaVar.f0();
            }
        }
        this.simpleActionBar.Y(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            da9 c = ea9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !ea9.g(c.b)) {
                z = true;
            }
            z2 = z;
        }
        if (this.e != z2) {
            this.e = z2;
            this.c.Y(z2, true);
        }
    }

    public final void k0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((iic) arrayList.get(i2)).H instanceof da9) {
                    ((da9) ((iic) arrayList.get(i2)).H).c = i2;
                }
            }
            ea9 f2 = ea9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = jo4.g(((da9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new os7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((da9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = jo4.g(((da9) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new eh2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.H1);
        ea9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
