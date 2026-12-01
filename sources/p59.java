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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p59 extends e implements kr7 {
    public static hd f;
    public vec a;
    public final ArrayList b;
    public sqa c;
    public int d;
    public boolean e;

    public p59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void h0(Activity activity, int i, String str, s59 s59Var, atb atbVar, vhc vhcVar) {
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof wra) && ((wra) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder mdVar = z2 ? new md(0, atbVar, activity) : new AlertDialog$Builder(0, atbVar, activity);
        String M0 = ue6.M0((s59Var == null && str == null) ? 2131752632 : 2131752646, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        final a52 a52Var = new a52(activity, atbVar);
        nv6.d0(i).O(gl.G0(), true);
        a52Var.setTextSize(1, 18.0f);
        a52Var.setText(s59Var == null ? str == null ? "" : str : s59Var.b);
        int i2 = etb.j5;
        cub.X(a52Var, i2, atbVar);
        cub.l(a52Var, 34, etb.Oi, atbVar);
        a52Var.setHintText(ue6.M0(2131752634, null));
        a52Var.setSingleLine(true);
        a52Var.setFocusable(true);
        cub.F(a52Var, etb.k6, etb.l6, etb.p7, atbVar);
        a52Var.setImeOptions(6);
        a52Var.setBackgroundDrawable(null);
        a52Var.setPadding(0, 0, gl.M(42.0f), 0);
        a52Var.setFilters(new InputFilter[]{new pf6((byte) 1)});
        LinearLayout l = nf4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0((s59Var == null && str == null) ? 2131752633 : 2131752647, null));
        frameLayout.addView(textView, vxe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        cub.X(textView2, etb.q7, atbVar);
        et2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, vxe.e(-1, -2, 83));
        Runnable[] runnableArr = {new bj8(r15, (byte) 26)};
        wu0 wu0Var = new wu0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 16);
        a52Var.addTextChangedListener(new cz(textView2, runnableArr, z, (byte) 10));
        l.addView(frameLayout, vxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(a52Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(l);
        hdVar.a = gl.M(292.0f);
        a52Var.setOnEditorActionListener(new m59(a52Var, i, s59Var, textView2, wu0Var, vhcVar, hdVarArr, currentFocus));
        mdVar.j(ue6.M0(2131751311, null), new b36(a52Var, wu0Var, i, s59Var, textView2, vhcVar));
        mdVar.g(ue6.M0(2131752562, null), new af8((byte) 16));
        if (z2) {
            f = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(currentFocus, (byte) 2));
            hd hdVar2 = f;
            final boolean z3 = false ? 1 : 0;
            hdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: l59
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
            hdVar.setOnDismissListener(new te8(a52Var, (byte) 4));
            final byte b = 1;
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: l59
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
        this.simpleActionBar.setTitle(ue6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 6));
        rqa A = this.simpleActionBar.A();
        sqa a = A.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(ue6.M0(2131751292, null));
        A.a(2, R.drawable.msg_delete).setContentDescription(ue6.M0(2131751555, null));
        h94 h94Var = new h94(context, null, (byte) 2);
        vec vecVar = new vec(this, new ohc(this) { // from class: j59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                p59 p59Var = this.b;
                switch (b3) {
                    case 0:
                        p59Var.f0((ArrayList) obj, (qec) obj2);
                        break;
                    default:
                        p59Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new k59(this), new k59(this));
        this.a = vecVar;
        vecVar.x1();
        this.a.setSectionsDrawBackground(true);
        vec vecVar2 = this.a;
        vecVar2.g3.r = false;
        vecVar2.K1(new ohc(this) { // from class: j59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // ohc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                p59 p59Var = this.b;
                switch (b3) {
                    case 0:
                        p59Var.f0((ArrayList) obj, (qec) obj2);
                        break;
                    default:
                        p59Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        h94Var.addView(this.a, vxe.c(-1.0f, -1));
        this.fragmentView = h94Var;
        return h94Var;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vec vecVar;
        qec qecVar;
        if (i != or7.F1 || (vecVar = this.a) == null || (qecVar = vecVar.g3) == null) {
            return;
        }
        qecVar.O(true);
    }

    public final void e0() {
        this.b.clear();
        gl.e0(this.a, new mm0((byte) 23));
        this.simpleActionBar.M();
        this.a.F1(false);
    }

    public final void f0(ArrayList arrayList, qec qecVar) {
        String M0 = ue6.M0(2131752656, null);
        String M02 = ue6.M0(2131752643, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.n = "RestrictedEmoji";
        hdcVar.o = "📝";
        arrayList.add(hdcVar);
        qecVar.V();
        t59 f2 = t59.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((s59) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((s59) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < fg7.s1(f2.a).l4.j2.f()) {
            hdc c = hdc.c(1, R.drawable.msg_viewintopic, ue6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = qecVar.M();
        ArrayList arrayList3 = t59.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            s59 s59Var = (s59) obj;
            hdc hdcVar2 = new hdc(16);
            hdcVar2.H = s59Var;
            hdcVar2.M(this.b.contains(Integer.valueOf(s59Var.a)));
            arrayList.add(hdcVar2);
        }
        qecVar.L();
        qecVar.U();
        arrayList.add(hdc.D(ue6.M0(2131752654, null)));
    }

    public final void g0(hdc hdcVar, View view) {
        if (hdcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new vl7(this, (byte) 24));
            return;
        }
        if (hdcVar.a == 16 && (hdcVar.H instanceof s59)) {
            if (!this.b.isEmpty()) {
                i0(hdcVar, view);
                return;
            }
            s59 s59Var = (s59) hdcVar.H;
            if (s59Var.g) {
                return;
            }
            Bundle j = rw6.j(5, "chatMode");
            j.putLong("user_id", getUserConfig().e());
            j.putString("quick_reply", s59Var.b);
            ov1 ov1Var = new ov1(j);
            ov1Var.Mb(s59Var.a);
            presentFragment(ov1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(hdc hdcVar, View view) {
        s59 s59Var = (s59) hdcVar.H;
        o59 o59Var = (o59) view;
        Integer valueOf = Integer.valueOf(s59Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = s59Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(s59Var.a));
        hdcVar.e = contains2;
        o59Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            lqa lqaVar = this.simpleActionBar;
            if (isEmpty) {
                lqaVar.M();
            } else {
                lqaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            s59 c = t59.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !t59.g(c.b)) {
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
                if (((hdc) arrayList.get(i2)).H instanceof s59) {
                    ((s59) ((hdc) arrayList.get(i2)).H).c = i2;
                }
            }
            t59 f2 = t59.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = nf4.g(((s59) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new zp7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((s59) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = nf4.g(((s59) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ag2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.F1);
        t59.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.F1);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
