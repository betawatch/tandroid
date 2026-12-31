// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i98 extends qb9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o98 e;

    /* JADX WARN: Multi-variable type inference failed */
    public i98(o98 o98Var, Context context, int i) {
        this.e = o98Var;
        this.c = context;
        this.d = i;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // vb9
    public final int b() {
        return this.e.o0;
    }

    @Override // vb9
    public final int d(int i) {
        o98 o98Var = this.e;
        if (i == o98Var.V || i == o98Var.k0 || i == o98Var.a0 || i == o98Var.d0) {
            return 2;
        }
        if (i == o98Var.U) {
            return 1;
        }
        if (i == o98Var.W) {
            return 3;
        }
        if (i == o98Var.b0) {
            return 5;
        }
        if (i == o98Var.c0) {
            return 6;
        }
        if (i == o98Var.l0) {
            return 10;
        }
        if (i == o98Var.m0) {
            return 11;
        }
        if (i == o98Var.e0) {
            return 7;
        }
        if (i >= o98Var.f0 && i < o98Var.g0) {
            return o98Var.O == null ? 8 : 12;
        }
        if (i < o98Var.h0 || i >= o98Var.i0) {
            return (i == o98Var.o0 - 1 || i == o98Var.n0) ? 4 : 2;
        }
        return 9;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        String M0;
        gnc gncVar;
        int i2;
        gnc gncVar2;
        View view = rc9Var.a;
        o98 o98Var = this.e;
        HashMap hashMap = o98Var.Q;
        ArrayList arrayList = o98Var.p0;
        w98 w98Var = o98Var.t0;
        ArrayList arrayList2 = o98Var.P;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                bwe.h(ave.X5, w98Var.getResourceProvider(), view);
                ((r98) view).updateColors();
                break;
            case 2:
                hse hseVar = (hse) view;
                hseVar.setFixedSize(0);
                if (i != o98Var.V) {
                    if (i != o98Var.d0) {
                        if (i == o98Var.k0) {
                            hseVar.setText(rf6.M0(2131743153, null));
                            break;
                        }
                    } else {
                        hseVar.setText("");
                        hseVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = rf6.M0(w98Var.a ? 2131752367 : 2131743165, null);
                    } else {
                        M0 = rf6.M0(w98Var.a ? 2131752251 : 2131743147, null);
                    }
                    hseVar.setText(pm.I2(pm.S2(M0, -1, 0, new xw7(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((n98) view).updateColors();
                break;
            case 6:
                rre rreVar = (rre) view;
                rreVar.updateColors();
                bwe.h(ave.X5, w98Var.getResourceProvider(), rreVar);
                rreVar.updateColors();
                if (i == o98Var.c0) {
                    rreVar.k(rf6.M0(w98Var.a ? 2131752253 : 2131743150, null), false);
                    break;
                }
                break;
            case 7:
                xi5 xi5Var = (xi5) view;
                if (i == o98Var.e0) {
                    xi5Var.c(rf6.M0(2131743154, null), false);
                }
                bwe.h(ave.X5, w98Var.getResourceProvider(), xi5Var);
                break;
            case 8:
                e98 e98Var = (e98) view;
                int i4 = i - o98Var.f0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    nxc nxcVar = (nxc) arrayList.get(i4);
                    e98Var.a(i4, nxcVar);
                    twb twbVar = o98Var.r;
                    e98Var.b((twbVar != null && twbVar.collectible_id == nxcVar.id) || ((gncVar = o98Var.s) != null && gncVar.collectible_id == nxcVar.id), false);
                    e98Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                o98Var.J = view;
                v98 v98Var = o98Var.I;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) w98Var).currentAccount;
                ArrayList arrayList3 = l0b.v(i2, false).I;
                arrayList2.add(rf6.M0(2131749812, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    fwc fwcVar = (fwc) arrayList3.get(i5);
                    if ((!z || (z == i3 && fwcVar.peer_color_available)) && fwcVar.availability_resale > 0) {
                        if (o98Var.O == fwcVar) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), fwcVar);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(pm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        pn pnVar = new pn(roe.b(fwcVar), textPaint.getFontMetricsInt());
                        pnVar.size = pm.M(14.0f);
                        spannableStringBuilder.setSpan(pnVar, 0, 1, 33);
                        spannableStringBuilder.append(fwcVar.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                h98 h98Var = new h98(this, b);
                ArrayList arrayList4 = v98Var.f;
                boolean z3 = v98Var.O == 0;
                v98Var.O = 0;
                v98Var.h = h98Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                v98Var.c.f();
                v98Var.a(i6, z3);
                o98Var.l(v98Var);
                view.post(new g98(o98Var, (byte) 2));
                break;
            case 11:
                ((m98) view).updateColors();
                break;
            case 12:
                x15 x15Var = (x15) view;
                int i7 = i - o98Var.f0;
                if (o98Var.N != null && i7 >= 0 && i7 < arrayList.size()) {
                    nxc nxcVar2 = (nxc) arrayList.get(i7);
                    x15Var.h(nxcVar2, false, false, false, true, false);
                    twb twbVar2 = o98Var.r;
                    if ((twbVar2 == null || twbVar2.collectible_id != nxcVar2.id) && ((gncVar2 = o98Var.s) == null || gncVar2.collectible_id != nxcVar2.id)) {
                        z2 = false;
                    }
                    x15Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        wue wueVar;
        View view;
        wue wueVar2;
        wue wueVar3;
        wue wueVar4;
        int i3;
        wue wueVar5;
        o98 o98Var = this.e;
        w98 w98Var = o98Var.t0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = o98Var.getContext();
                i2 = ((e) w98Var).currentAccount;
                wueVar = ((e) w98Var).resourceProvider;
                r98 r98Var = new r98(this.d ? 1 : 0, i2, wueVar, context);
                o98Var.f = r98Var;
                bwe.h(ave.X5, w98Var.getResourceProvider(), r98Var);
                r98Var.a(o98Var.h, false);
                r98Var.setOnColorClick(new h98(this, b));
                view = r98Var;
                break;
            case 2:
            default:
                view = new hse(o98Var.getContext(), w98Var.getResourceProvider());
                break;
            case 3:
                n98 n98Var = new n98(o98Var, o98Var.getContext());
                o98Var.H = n98Var;
                n98Var.b(false);
                view = n98Var;
                break;
            case 4:
                View b72Var = new b72(o98Var.getContext(), (byte) 19);
                b72Var.setTag(-33024);
                view = b72Var;
                break;
            case 5:
                View view2 = new View(o98Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View rreVar = new rre(o98Var.getContext(), w98Var.getResourceProvider());
                bwe.h(ave.X5, w98Var.getResourceProvider(), rreVar);
                view = rreVar;
                break;
            case 7:
                Context context2 = o98Var.getContext();
                wueVar2 = ((e) w98Var).resourceProvider;
                View xi5Var = new xi5(context2, wueVar2);
                bwe.h(ave.X5, w98Var.getResourceProvider(), xi5Var);
                view = xi5Var;
                break;
            case 8:
                Context context3 = o98Var.getContext();
                wueVar3 = ((e) w98Var).resourceProvider;
                View e98Var = new e98(wueVar3, context3, false);
                e98Var.setTag(-33024);
                view = e98Var;
                break;
            case 9:
                Context context4 = this.c;
                wueVar4 = ((e) w98Var).resourceProvider;
                zm4 zm4Var = new zm4(context4, wueVar4);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(35);
                zm4Var.setTag(-33024);
                view = zm4Var;
                break;
            case 10:
                View b72Var2 = new b72(o98Var.getContext(), (byte) 20);
                b72Var2.setTag(-33024);
                view = b72Var2;
                break;
            case 11:
                view = new m98(o98Var, o98Var.getContext());
                break;
            case 12:
                Context context5 = o98Var.getContext();
                i3 = ((e) w98Var).currentAccount;
                wueVar5 = ((e) w98Var).resourceProvider;
                View x15Var = new x15(i3, wueVar5, context5);
                x15Var.setTag(-33024);
                view = x15Var;
                break;
        }
        return new bb9(view);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        gnc gncVar;
        gnc gncVar2;
        o98 o98Var = this.e;
        ArrayList arrayList = o98Var.p0;
        int i = rc9Var.f;
        View view = rc9Var.a;
        if (i == 10) {
            o98Var.J = view;
            view.post(new g98(o98Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            e98 e98Var = (e98) view;
            int b = rc9Var.b() - o98Var.f0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            nxc nxcVar = (nxc) arrayList.get(b);
            e98Var.a(b, nxcVar);
            twb twbVar = o98Var.r;
            if ((twbVar == null || twbVar.collectible_id != nxcVar.id) && ((gncVar2 = o98Var.s) == null || gncVar2.collectible_id != nxcVar.id)) {
                z = false;
            }
            e98Var.b(z, false);
            return;
        }
        if (i == 12) {
            x15 x15Var = (x15) view;
            int b2 = rc9Var.b() - o98Var.f0;
            if (o98Var.N == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            nxc nxcVar2 = (nxc) arrayList.get(b2);
            x15Var.h(nxcVar2, false, false, false, true, false);
            twb twbVar2 = o98Var.r;
            if ((twbVar2 == null || twbVar2.collectible_id != nxcVar2.id) && ((gncVar = o98Var.s) == null || gncVar.collectible_id != nxcVar2.id)) {
                z = false;
            }
            x15Var.f(z, false);
        }
    }
}
