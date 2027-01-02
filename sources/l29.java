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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l29 extends e implements fq7 {
    public static bf f;
    public ogf a;
    public final ArrayList b;
    public zja c;
    public int d;
    public boolean e;

    public l29() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static void n0(Activity activity, int i, String str, o29 o29Var, ave aveVar, xjf xjfVar) {
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z = false;
        boolean z2 = R != null && (R.getFragmentView() instanceof gla) && ((gla) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder gfVar = z2 ? new gf(0, aveVar, activity) : new AlertDialog$Builder(0, aveVar, activity);
        String M0 = md6.M0((o29Var == null && str == null) ? 2131752602 : 2131752616, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        final k51 k51Var = new k51(activity, aveVar, (byte) 1);
        ut6.e0(i).P(pm.H0(), true);
        k51Var.setTextSize(1, 18.0f);
        k51Var.setText(o29Var == null ? str == null ? "" : str : o29Var.b);
        int i2 = eve.d5;
        fwe.X(k51Var, i2, aveVar);
        fwe.l(k51Var, 34, eve.Gi, aveVar);
        k51Var.setHintText(md6.M0(2131752604, null));
        k51Var.setSingleLine(true);
        k51Var.setFocusable(true);
        fwe.F(k51Var, eve.e6, eve.f6, eve.j7, aveVar);
        k51Var.setImeOptions(6);
        k51Var.setBackgroundDrawable(null);
        k51Var.setPadding(0, 0, pm.M(42.0f), 0);
        k51Var.setFilters(new InputFilter[]{new he6((byte) 1)});
        LinearLayout n = vd4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0((o29Var == null && str == null) ? 2131752603 : 2131752617, null));
        frameLayout.addView(textView, f2i.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        fwe.X(textView2, eve.k7, aveVar);
        s98.l(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, f2i.e(-1, -2, 83));
        Runnable[] runnableArr = {new xs8(r15, (byte) 12)};
        mv0 mv0Var = new mv0((Object) runnableArr, (Object) new ValueAnimator[1], (Object) textView2, (Object) textView, (byte) 17);
        k51Var.addTextChangedListener(new l00(textView2, runnableArr, z, (byte) 11));
        n.addView(frameLayout, f2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        n.addView(k51Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(n);
        bfVar.a = pm.M(292.0f);
        k51Var.setOnEditorActionListener(new i29(k51Var, i, o29Var, textView2, mv0Var, xjfVar, bfVarArr, currentFocus));
        gfVar.j(md6.M0(2131751277, null), new k16(k51Var, mv0Var, i, o29Var, textView2, xjfVar));
        gfVar.g(md6.M0(2131752532, null), new r28((byte) 24));
        if (z2) {
            f = bfVar;
            r10 = 0;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new i51(currentFocus, (byte) 2));
            bf bfVar2 = f;
            final boolean z3 = false ? 1 : 0;
            bfVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: h29
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = z3;
                    k51 k51Var2 = k51Var;
                    switch (b) {
                        case 0:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                        default:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            bfVar.S = new w57(k51Var, (byte) 26);
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new vc8(k51Var, (byte) 4));
            final byte b = 1;
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: h29
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = b;
                    k51 k51Var2 = k51Var;
                    switch (b2) {
                        case 0:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                        default:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[r10].n0 = r10;
        k51Var.setSelection(k51Var.getText().length());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setTitle(md6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 13));
        yja B = this.simpleActionBar.B();
        zja a = B.a(1, R.drawable.msg_edit);
        this.c = a;
        a.setContentDescription(md6.M0(2131751258, null));
        B.a(2, R.drawable.msg_delete).setContentDescription(md6.M0(2131751521, null));
        mt0 mt0Var = new mt0(context, null, (byte) 3);
        ogf ogfVar = new ogf(this, new qjf(this) { // from class: f29
            public final /* synthetic */ l29 b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                l29 l29Var = this.b;
                switch (b3) {
                    case 0:
                        l29Var.l0((ArrayList) obj, (jgf) obj2);
                        break;
                    default:
                        l29Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, new g29(this), new g29(this));
        this.a = ogfVar;
        ogfVar.z1();
        this.a.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.a;
        ogfVar2.j3.r = false;
        ogfVar2.N1(new qjf(this) { // from class: f29
            public final /* synthetic */ l29 b;

            {
                this.b = this;
            }

            @Override // qjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                l29 l29Var = this.b;
                switch (b3) {
                    case 0:
                        l29Var.l0((ArrayList) obj, (jgf) obj2);
                        break;
                    default:
                        l29Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        break;
                }
            }
        }, false);
        mt0Var.addView(this.a, f2i.c(-1.0f, -1));
        this.fragmentView = mt0Var;
        return mt0Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ogf ogfVar;
        jgf jgfVar;
        if (i != jq7.H1 || (ogfVar = this.a) == null || (jgfVar = ogfVar.j3) == null) {
            return;
        }
        jgfVar.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        this.b.clear();
        pm.e0(this.a, new rn0((byte) 23));
        this.simpleActionBar.M();
        this.a.I1(false);
    }

    public final void l0(ArrayList arrayList, jgf jgfVar) {
        String M0 = md6.M0(2131752626, null);
        String M02 = md6.M0(2131752613, null);
        zef zefVar = new zef(2);
        zefVar.m = M0;
        zefVar.p = M02;
        zefVar.n = "RestrictedEmoji";
        zefVar.o = "📝";
        arrayList.add(zefVar);
        jgfVar.V();
        p29 f2 = p29.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            i2 = (i2 != 0 || "hello".equalsIgnoreCase(((o29) arrayList2.get(i4)).b)) ? 1 : 0;
            i3 = (i3 != 0 || "away".equalsIgnoreCase(((o29) arrayList2.get(i4)).b)) ? 1 : 0;
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < rd7.w1(f2.a).r4.s2.f()) {
            zef c = zef.c(1, R.drawable.msg_viewintopic, md6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = jgfVar.M();
        ArrayList arrayList3 = p29.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            o29 o29Var = (o29) obj;
            zef zefVar2 = new zef(16);
            zefVar2.H = o29Var;
            zefVar2.N(this.b.contains(Integer.valueOf(o29Var.a)));
            arrayList.add(zefVar2);
        }
        jgfVar.L();
        jgfVar.U();
        arrayList.add(zef.E(md6.M0(2131752624, null)));
    }

    public final void m0(zef zefVar, View view) {
        if (zefVar.d == 1) {
            n0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new w57(this, (byte) 25));
            return;
        }
        if (zefVar.a == 16 && (zefVar.H instanceof o29)) {
            if (!this.b.isEmpty()) {
                p0(zefVar, view);
                return;
            }
            o29 o29Var = (o29) zefVar.H;
            if (o29Var.g) {
                return;
            }
            Bundle h = s98.h(5, "chatMode");
            h.putLong("user_id", getUserConfig().e());
            h.putString("quick_reply", o29Var.b);
            ku1 ku1Var = new ku1(h);
            ku1Var.Zb(o29Var.a);
            presentFragment(ku1Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.H1);
        p29.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.H1);
        super.onFragmentDestroy();
    }

    public final void p0(zef zefVar, View view) {
        o29 o29Var = (o29) zefVar.H;
        k29 k29Var = (k29) view;
        Integer valueOf = Integer.valueOf(o29Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = o29Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(o29Var.a));
        zefVar.e = contains2;
        k29Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            sja sjaVar = this.simpleActionBar;
            if (isEmpty) {
                sjaVar.M();
            } else {
                sjaVar.h0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z = false;
        boolean z2 = arrayList.size() == 1;
        if (z2) {
            o29 c = p29.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !p29.g(c.b)) {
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
                if (((zef) arrayList.get(i2)).H instanceof o29) {
                    ((o29) ((zef) arrayList.get(i2)).H).c = i2;
                }
            }
            p29 f2 = p29.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = tm6.i(((o29) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new pe7((byte) 22));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((o29) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    ude udeVar = new ude();
                    udeVar.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = tm6.i(((o29) arrayList2.get(i5)).a, i5, 1, udeVar.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(udeVar, new gf1((byte) 7));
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
