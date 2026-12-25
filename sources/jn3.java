// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ jn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        to3 to3Var;
        to3 to3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                eq3 eq3Var = this.b;
                eq3Var.s5(true, false, true, false);
                eq3Var.c0.b(true);
                cn.h3(new en3(eq3Var, (byte) 24), 100L);
                break;
            case 1:
                eq3 eq3Var2 = this.b;
                if (eq3Var2.K0 && (to3Var = eq3Var2.I0) != null && !to3Var.g()) {
                    eq3Var2.Z4(true, true);
                    break;
                } else {
                    eq3Var2.t5();
                    break;
                }
                break;
            case 2:
                eq3 eq3Var3 = this.b;
                if (eq3Var3.K0 && (to3Var2 = eq3Var3.I0) != null && !to3Var2.g()) {
                    eq3Var3.Z4(true, true);
                    break;
                } else {
                    eq3Var3.t5();
                    break;
                }
                break;
            case 3:
                eq3 eq3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", eq3Var4.d3);
                eq3Var4.presentFragment(new at2(bundle));
                break;
            case 4:
                eq3 eq3Var5 = this.b;
                ArrayList arrayList2 = eq3Var5.N2;
                if (eq3Var5.H2 != null && !arrayList2.isEmpty()) {
                    eq3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(ps7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    eq3Var5.H2.t(eq3Var5, arrayList3, eq3Var5.G1.getFieldText(), false, eq3Var5.O2, eq3Var5.P2, eq3Var5.Q2, null);
                    break;
                }
                break;
            case 5:
                this.b.H3(true);
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                eq3 eq3Var6 = this.b;
                eq3Var6.D0.setIsEditing(false);
                eq3Var6.l5(false);
                break;
            case 8:
                eq3 eq3Var7 = this.b;
                eq3Var7.showDialog(new a19((e) eq3Var7, 2, true));
                break;
            case 9:
                eq3 eq3Var8 = this.b;
                eq3Var8.getContactsController().B();
                eq3Var8.n5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                eq3 eq3Var9 = this.b;
                if (eq3Var9.G3() && (arrayList = eq3Var9.I2) != null && !arrayList.isEmpty() && eq3Var9.getParentActivity() != null) {
                    l17 l17Var = (l17) eq3Var9.I2.get(0);
                    mo3 mo3Var = eq3Var9.G1;
                    CharSequence fieldText = mo3Var != null ? mo3Var.getFieldText() : l17Var.a;
                    ArrayList arrayList4 = eq3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((l17) obj).a = fieldText;
                    }
                    PhotoViewer.r0().U1(null, eq3Var9, eq3Var9.getResourceProvider());
                    PhotoViewer.r0().z7 = true;
                    PhotoViewer.r0().A7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(eq3Var9.I2);
                    boolean[] zArr = new boolean[eq3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().p1(arrayList5, 0, 0, false, new hp3(eq3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.i4 = true;
                    CheckBox checkBox = r0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.S0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        break;
                    }
                }
                break;
            case 12:
                this.b.p4();
                break;
            case 13:
                this.b.u4();
                break;
            case 14:
                this.b.w4();
                break;
            case 15:
                eq3 eq3Var10 = this.b;
                eq3Var10.showDialog((h01) el.l(eq3Var10.getParentActivity(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), null, new fn3(eq3Var10, (byte) 1), new en3(eq3Var10, (byte) 6), false, false, eq3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                eq3 eq3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                eq3Var11.presentFragment(premiumPreviewFragment);
                cn.h3(new en3(eq3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                eq3 eq3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                eq3Var12.presentFragment(premiumPreviewFragment2);
                cn.h3(new en3(eq3Var12, (byte) 3), 250L);
                break;
            case 22:
                eq3 eq3Var13 = this.b;
                eq3Var13.presentFragment(new ba1());
                cn.h3(new en3(eq3Var13, b), 250L);
                break;
            case 23:
                this.b.N4();
                break;
            case 24:
                this.b.D4();
                break;
            case 25:
                this.b.r4();
                break;
            case 26:
                eq3 eq3Var14 = this.b;
                k31.u(eq3Var14.getParentActivity(), eq3Var14.getMessagesController().r4.D2.f);
                break;
            case 27:
                this.b.s4();
                break;
            default:
                this.b.X3();
                break;
        }
    }
}
