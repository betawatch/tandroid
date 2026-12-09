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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e99 extends e implements zu7 {
    public static de f;
    public gic a;
    public final ArrayList b;
    public eua c;
    public int d;
    public boolean e;

    public e99() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void h0(Activity activity, int i, String str, h99 h99Var, iwb iwbVar, glc glcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof hva) && ((hva) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        AlertDialog$Builder ieVar = z2 ? new ie(0, iwbVar, activity) : new AlertDialog$Builder(0, iwbVar, activity);
        String M0 = kh6.M0((h99Var == null && str == null) ? 2131752633 : 2131752647, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        final w52 w52Var = new w52(activity, iwbVar);
        dy6.d0(i).O(bm.G0(), true);
        w52Var.setTextSize(1, 18.0f);
        w52Var.setText(h99Var == null ? str == null ? "" : str : h99Var.b);
        int i2 = nwb.j5;
        lxb.X(w52Var, i2, iwbVar);
        lxb.l(w52Var, 34, nwb.Mi, iwbVar);
        w52Var.setHintText(kh6.M0(2131752635, null));
        w52Var.setSingleLine(true);
        w52Var.setFocusable(true);
        lxb.F(w52Var, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        w52Var.setImeOptions(6);
        w52Var.setBackgroundDrawable(null);
        w52Var.setPadding(0, 0, bm.M(42.0f), 0);
        w52Var.setFilters(new InputFilter[]{new fi6((byte) 1)});
        LinearLayout l = lu2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0((h99Var == null && str == null) ? 2131752634 : 2131752648, null));
        frameLayout.addView(textView, k1f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        lxb.X(textView2, nwb.q7, iwbVar);
        lu2.q(16.0f, 1, 2131752636, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, k1f.e(-1, -2, 83));
        Runnable[] runnableArr = {new o39(r15, (byte) 5)};
        tv0 tv0Var = new tv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        w52Var.addTextChangedListener(new b00(textView2, runnableArr, z, (byte) 10));
        l.addView(frameLayout, k1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(w52Var, k1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(l);
        deVar.a = bm.M(292.0f);
        w52Var.setOnEditorActionListener(new b99(w52Var, i, h99Var, textView2, tv0Var, glcVar, deVarArr, currentFocus));
        ieVar.j(kh6.M0(2131751312, null), new r56(w52Var, tv0Var, i, h99Var, textView2, glcVar));
        ieVar.g(kh6.M0(2131752563, null), new mc8((byte) 19));
        if (z2) {
            f = deVar;
            r10 = 0;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, (byte) 2));
            de deVar2 = f;
            final boolean z3 = false ? 1 : 0;
            deVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: a99
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    w52 w52Var2 = w52Var;
                    switch (b) {
                        case 0:
                            w52Var2.requestFocus();
                            bm.H3(w52Var2);
                            break;
                        default:
                            w52Var2.requestFocus();
                            bm.H3(w52Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            deVar.P = new io7(w52Var, (byte) 24);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new di8(w52Var, (byte) 4));
            final byte b = 1;
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: a99
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    w52 w52Var2 = w52Var;
                    switch (b2) {
                        case 0:
                            w52Var2.requestFocus();
                            bm.H3(w52Var2);
                            break;
                        default:
                            w52Var2.requestFocus();
                            bm.H3(w52Var2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[r10].k0 = r10;
        w52Var.setSelection(w52Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(kh6.M0(2131752657, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 6));
        dua A = this.simpleActionBar.A();
        eua a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(kh6.M0(2131751293, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(kh6.M0(2131751556, null));
        ja4 ja4Var = new ja4(context, null, (byte) 2);
        gic gicVar = new gic(this, new zkc(this) { // from class: y89
            public final /* synthetic */ e99 b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                e99 e99Var = this.b;
                switch (b3) {
                    case 0:
                        e99Var.f0((ArrayList) obj, (bic) obj2);
                        break;
                    default:
                        e99Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new z89(this), new z89(this));
        this.a = gicVar;
        gicVar.y1();
        this.a.setSectionsDrawBackground(true);
        gic gicVar2 = this.a;
        gicVar2.h3.r = false;
        gicVar2.L1(new zkc(this) { // from class: y89
            public final /* synthetic */ e99 b;

            {
                this.b = this;
            }

            @Override // zkc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                e99 e99Var = this.b;
                switch (b3) {
                    case 0:
                        e99Var.f0((ArrayList) obj, (bic) obj2);
                        break;
                    default:
                        e99Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        ja4Var.addView(this.a, k1f.c(-1.0f, -1));
        this.fragmentView = ja4Var;
        return ja4Var;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gic gicVar;
        bic bicVar;
        if (i != dv7.H1 || (gicVar = this.a) == null || (bicVar = gicVar.h3) == null) {
            return;
        }
        bicVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        bm.e0(this.a, new jn0((byte) 23));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, bic bicVar) {
        String M0 = kh6.M0(2131752657, null);
        String M02 = kh6.M0(2131752644, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.n = "RestrictedEmoji";
        sgcVar.o = "📝";
        arrayList.add(sgcVar);
        bicVar.V();
        i99 f2 = i99.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((h99) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((h99) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < xi7.s1(f2.a).n4.l2.f()) {
            sgc c = sgc.c(1, R.drawable.msg_viewintopic, kh6.M0(2131752656, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = bicVar.M();
        ArrayList arrayList3 = i99.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            h99 h99Var = (h99) obj;
            sgc sgcVar2 = new sgc(16);
            sgcVar2.H = h99Var;
            sgcVar2.M(this.b.contains(Integer.valueOf(h99Var.a)));
            arrayList.add(sgcVar2);
        }
        bicVar.L();
        bicVar.U();
        arrayList.add(sgc.D(kh6.M0(2131752655, null)));
    }

    public final void g0(sgc sgcVar, View view) {
        if (sgcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new io7(this, (byte) 23));
            return;
        }
        if (sgcVar.a == 16 && (sgcVar.H instanceof h99)) {
            if (!this.b.isEmpty()) {
                i0(sgcVar, view);
                return;
            }
            h99 h99Var = (h99) sgcVar.H;
            if (h99Var.g) {
                return;
            }
            Bundle j = j07.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", h99Var.b);
            kw1 kw1Var = new kw1(j);
            kw1Var.Nb(h99Var.a);
            presentFragment(kw1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(sgc sgcVar, View view) {
        h99 h99Var = (h99) sgcVar.H;
        d99 d99Var = (d99) view;
        Integer valueOf = Integer.valueOf(h99Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = h99Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(h99Var.a));
        sgcVar.e = contains2;
        d99Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            xta xtaVar = this.simpleActionBar;
            if (isEmpty) {
                xtaVar.L();
            } else {
                xtaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            h99 c = i99.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !i99.g(c.b)) {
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
                if (((sgc) arrayList.get(i2)).H instanceof h99) {
                    ((h99) ((sgc) arrayList.get(i2)).H).c = i2;
                }
            }
            i99 f2 = i99.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = bh4.g(((h99) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new bs7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((h99) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = bh4.g(((h99) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new wg2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.H1);
        i99.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.H1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
