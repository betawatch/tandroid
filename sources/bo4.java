// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bo4 extends nz0 {
    public static final /* synthetic */ int z2 = 0;
    public String R1;
    public int S1;
    public thd T1;
    public xhd U1;
    public final boolean V1;
    public String W1;
    public ArrayList X1;
    public boolean Y1;
    public CharSequence Z1;
    public ArrayList a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public FrameLayout e2;
    public xn4 f2;
    public View g2;
    public ao4 h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public yn4 s2;
    public int t2;
    public boolean u2;
    public xjf v2;
    public int w2;
    public long x2;
    public long y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        xc7 xc7Var;
        jlb O0;
        this.S1 = -1;
        this.W1 = "";
        this.X1 = new ArrayList();
        this.Z1 = "";
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.t2 = -1;
        this.w2 = -5;
        this.S1 = i;
        this.V1 = true;
        this.a2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().L0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((xc7) arrayList3.get(i2)).a == i) {
                    xc7Var = (xc7) arrayList3.get(i2);
                    break;
                }
            }
        }
        xc7Var = null;
        if (xc7Var != null) {
            this.W1 = xc7Var.b;
            this.X1 = xc7Var.c;
            this.Y1 = xc7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                ylc C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof smc) || (C1 instanceof qmc)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < xc7Var.h.size(); i4++) {
                Long l = (Long) xc7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    ylc C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof smc) || (C12 instanceof qmc)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !lc2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, xjf xjfVar) {
        xc7 xc7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((xc7) arrayList.get(i2)).a == i) {
                    xc7Var = (xc7) arrayList.get(i2);
                    break;
                }
            }
        }
        xc7Var = null;
        ce7 ce7Var = new ce7(i, (Object) eVar, (Object) xjfVar, (byte) 28);
        if (xc7Var == null || !xc7Var.e()) {
            ce7Var.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
        String M0 = md6.M0(2131750713, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131750711, null);
        alertDialog$Builder.g(md6.M0(2131752532, null), new b62(xjfVar, (byte) 1));
        alertDialog$Builder.j(md6.M0(2131751521, null), new ur3(ce7Var, (byte) 26));
        eVar.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 12);
    }

    @Override // nz0
    public final CharSequence F0() {
        if (this.V1) {
            return md6.M0(2131750551, null);
        }
        if (this.T1 instanceof uhd) {
            return md6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        return (arrayList == null || arrayList.isEmpty()) ? md6.M0(2131750552, null) : md6.M0(2131750553, null);
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        a89 a89Var = this.m1;
        a89Var.setOverScrollMode(2);
        a89Var.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(this.f2 != null ? 68.0f : 0.0f));
        a89Var.setOnItemClickListener(new ah4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = md6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (!z || this.s2 == null) {
            str = "";
        } else {
            str = ", " + ((Object) this.s2.b.getText());
        }
        pm.k2(G.concat(str));
    }

    public final void V0(yn4 yn4Var, boolean z) {
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i = 0;
        if (!z) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                long n = pth.n((ylc) arrayList.get(i2));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        yn4Var.a(md6.M0(z ? 2131745193 : 2131751380, null), new xa7((Object) this, (Object) yn4Var, z, (byte) 21));
        U0(true);
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                return;
            }
            View childAt = a89Var.getChildAt(i);
            if (childAt instanceof xe5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((xe5) childAt).c(arrayList2.contains((Long) tag), true);
                }
            }
            i++;
        }
    }

    public final void W0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.d2;
        this.Z1 = pm.L2(this.W1, "✱", "*");
        ArrayList arrayList2 = this.a2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                ylc ylcVar = (ylc) arrayList2.get(i);
                if (ylcVar != null) {
                    if (ylcVar instanceof umc) {
                        j = ylcVar.user_id;
                        z = false;
                    } else {
                        boolean z3 = ylcVar instanceof smc;
                        e eVar = this.q1;
                        if (z3) {
                            j = -ylcVar.chat_id;
                            r0 = lc2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (ylcVar instanceof qmc) {
                            j = -ylcVar.channel_id;
                            r0 = lc2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.V1) {
                        if (z) {
                            this.b2.add(Long.valueOf(j));
                        }
                        this.c2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.i2 = 1;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.j2 = -1;
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
        } else {
            int i2 = this.i2;
            int i3 = i2 + 1;
            this.j2 = i2;
            int i4 = i2 + 2;
            this.i2 = i4;
            this.k2 = i3;
            this.l2 = i4;
            int size = arrayList2.size() + i4;
            this.i2 = size;
            this.m2 = size;
        }
        int i5 = this.i2;
        this.i2 = i5 + 1;
        this.n2 = i5;
        if (arrayList == null || arrayList.isEmpty()) {
            this.o2 = -1;
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
        } else {
            int i6 = this.i2;
            int i7 = i6 + 1;
            this.i2 = i7;
            this.o2 = i6;
            this.p2 = i7;
            int size2 = arrayList.size() + i7;
            this.q2 = size2;
            this.i2 = size2 + 1;
            this.r2 = size2;
        }
        Context context = getContext();
        xn4 xn4Var = new xn4(context);
        q33 q33Var = q33.h;
        xn4Var.e = new un(350L, q33Var);
        xn4Var.n = 0.0f;
        xn4Var.w = 1.0f;
        xn4Var.H = 1.0f;
        xn4Var.I = true;
        xn4Var.M = eve.I.o();
        View view = new View(context);
        xn4Var.f = view;
        int i8 = eve.xi;
        view.setBackground(wue.d(0, wue.b(eve.v0(null, i8, false)), 8.0f));
        xn4Var.addView(view, f2i.c(-1.0f, -1));
        ShapeDrawable Z = eve.Z(pm.M(8.0f), eve.v0(null, i8, false));
        xn4Var.h = Z;
        xn4Var.setBackground(Z);
        Paint paint = new Paint(1);
        xn4Var.a = paint;
        int i9 = eve.Bi;
        paint.setColor(eve.v0(null, i9, false));
        wo woVar = new wo(true, true, false);
        xn4Var.b = woVar;
        woVar.n(0.3f, 250L, q33Var);
        woVar.setCallback(xn4Var);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.u(eve.v0(null, i9, false));
        woVar.t("", true, true);
        woVar.b = 1;
        wo woVar2 = new wo(false, false, true);
        xn4Var.c = woVar2;
        woVar2.n(0.3f, 250L, q33Var);
        woVar2.setCallback(xn4Var);
        woVar2.w(pm.M(12.0f));
        woVar2.x(pm.o());
        woVar2.u(eve.v0(null, i8, false));
        woVar2.t("", true, true);
        woVar2.b = 1;
        xn4Var.setWillNotDraw(false);
        this.f2 = xn4Var;
        xn4Var.setOnClickListener(new af3(this, (byte) 21));
        this.b.addView(this.f2, f2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        fwe.h(eve.U6, null, view2);
        this.b.addView(this.g2, f2i.d(-1, 1.0f / pm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        this.m1.setPadding(pm.M(6.0f), 0, pm.M(6.0f), pm.M(this.f2 != null ? 68.0f : 0.0f));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e2 = frameLayout;
        this.b.addView(frameLayout, f2i.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(eve.v0(null, eve.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        thd thdVar = this.T1;
        int size = this.c2.size();
        xn4 xn4Var = this.f2;
        if (xn4Var != null) {
            if (this.V1) {
                xn4Var.b(md6.M0(size > 0 ? 2131750587 : 2131750588, null), z);
            } else {
                ArrayList arrayList = this.a2;
                if (arrayList == null || arrayList.isEmpty()) {
                    this.f2.b(md6.M0(2131747363, null), z);
                } else {
                    if (thdVar instanceof uhd) {
                        this.f2.b(md6.V(null, null, 2131750593, n57.Q5(lw3.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        this.f2.b.p = this.Y1 ? 26 : 0;
                    } else {
                        this.f2.b(size > 0 ? md6.G(size, "FolderLinkButtonJoinPlural", new Object[0]) : md6.M0(2131750589, null), z);
                    }
                }
            }
            xn4 xn4Var2 = this.f2;
            wo woVar = xn4Var2.c;
            if (z) {
                woVar.a();
                int i = xn4Var2.y;
                if (size != i && size > 0 && i > 0) {
                    ValueAnimator valueAnimator = xn4Var2.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        xn4Var2.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xn4Var2.x = ofFloat;
                    ofFloat.addUpdateListener(new vn4(xn4Var2, (byte) 1));
                    xn4Var2.x.addListener(new xe4((Object) xn4Var2, (byte) 2));
                    b50.p(2.0f, xn4Var2.x);
                    xn4Var2.x.setDuration(200L);
                    xn4Var2.x.start();
                }
            }
            xn4Var2.y = size;
            xn4Var2.d = size != 0 ? 1.0f : 0.0f;
            woVar.t(String.valueOf(size), z, true);
            xn4Var2.invalidate();
            if (thdVar instanceof uhd) {
                this.f2.setEnabled(!r1.isEmpty());
            }
        }
        ao4 ao4Var = this.h2;
        if (ao4Var != null) {
            ao4Var.a();
        }
    }

    public final void Z0() {
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        yn4 yn4Var = this.s2;
        if (yn4Var == null) {
            return;
        }
        if (this.V1) {
            yn4Var.b(md6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            yn4Var.b(md6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 == null || arrayList2.size() - arrayList.size() <= 1) {
            this.s2.a("", null);
        } else {
            boolean z = this.c2.size() >= arrayList2.size() - arrayList.size();
            this.s2.a(md6.M0(z ? 2131751380 : 2131745193, null), new xhf(this, z, (byte) 20));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        xjf xjfVar = this.v2;
        if (xjfVar != null) {
            xjfVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int v0 = eve.v0(null, eve.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
