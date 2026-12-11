// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ fj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pk3 pk3Var;
        pk3 pk3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                am3 am3Var = this.b;
                am3Var.l5(true, false, true, false);
                am3Var.Z.b(true);
                am.g3(new aj3(am3Var, (byte) 24), 100L);
                break;
            case 1:
                am3 am3Var2 = this.b;
                if (am3Var2.H0 && (pk3Var = am3Var2.F0) != null && !pk3Var.g()) {
                    am3Var2.S4(true, true);
                    break;
                } else {
                    am3Var2.m5();
                    break;
                }
                break;
            case 2:
                am3 am3Var3 = this.b;
                if (am3Var3.H0 && (pk3Var2 = am3Var3.F0) != null && !pk3Var2.g()) {
                    am3Var3.S4(true, true);
                    break;
                } else {
                    am3Var3.m5();
                    break;
                }
                break;
            case 3:
                am3 am3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", am3Var4.a3);
                am3Var4.presentFragment(new hq2(bundle));
                break;
            case 4:
                am3 am3Var5 = this.b;
                ArrayList arrayList2 = am3Var5.K2;
                if (am3Var5.E2 != null && !arrayList2.isEmpty()) {
                    am3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(yk7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    am3Var5.E2.t(am3Var5, arrayList3, am3Var5.D1.getFieldText(), false, am3Var5.L2, am3Var5.M2, am3Var5.N2, null);
                    break;
                }
                break;
            case 5:
                this.b.A3(true);
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                am3 am3Var6 = this.b;
                am3Var6.A0.setIsEditing(false);
                am3Var6.e5(false);
                break;
            case 8:
                am3 am3Var7 = this.b;
                am3Var7.showDialog(new os8((e) am3Var7, 2, true));
                break;
            case 9:
                am3 am3Var8 = this.b;
                am3Var8.getContactsController().B();
                am3Var8.g5();
                break;
            case 10:
                this.b.F4(view);
                break;
            case 11:
                am3 am3Var9 = this.b;
                if (am3Var9.z3() && (arrayList = am3Var9.F2) != null && !arrayList.isEmpty() && am3Var9.getParentActivity() != null) {
                    vt6 vt6Var = (vt6) am3Var9.F2.get(0);
                    ik3 ik3Var = am3Var9.D1;
                    CharSequence fieldText = ik3Var != null ? ik3Var.getFieldText() : vt6Var.a;
                    ArrayList arrayList4 = am3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((vt6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, am3Var9, am3Var9.getResourceProvider());
                    PhotoViewer.r0().w7 = true;
                    PhotoViewer.r0().x7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(am3Var9.F2);
                    boolean[] zArr = new boolean[am3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new dl3(am3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.f4 = true;
                    CheckBox checkBox = r0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.P0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        break;
                    }
                }
                break;
            case 12:
                this.b.i4();
                break;
            case 13:
                this.b.n4();
                break;
            case 14:
                this.b.p4();
                break;
            case 15:
                am3 am3Var10 = this.b;
                am3Var10.showDialog((vy0) ck.l(am3Var10.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), null, new bj3(am3Var10, (byte) 1), new aj3(am3Var10, (byte) 6), false, false, am3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.s4();
                break;
            case 17:
                this.b.t4();
                break;
            case 18:
                am3 am3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                am3Var11.presentFragment(premiumPreviewFragment);
                am.g3(new aj3(am3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.H4();
                break;
            case 20:
                this.b.j4();
                break;
            case 21:
                am3 am3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                am3Var12.presentFragment(premiumPreviewFragment2);
                am.g3(new aj3(am3Var12, (byte) 3), 250L);
                break;
            case 22:
                am3 am3Var13 = this.b;
                am3Var13.presentFragment(new i81());
                am.g3(new aj3(am3Var13, b), 250L);
                break;
            case 23:
                this.b.G4();
                break;
            case 24:
                this.b.w4();
                break;
            case 25:
                this.b.k4();
                break;
            case 26:
                am3 am3Var14 = this.b;
                v11.u(am3Var14.getParentActivity(), am3Var14.getMessagesController().n4.y2.f);
                break;
            case 27:
                this.b.l4();
                break;
            default:
                this.b.Q3();
                break;
        }
    }
}
