// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm3 b;

    public /* synthetic */ rj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cl3 cl3Var;
        cl3 cl3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                nm3 nm3Var = this.b;
                nm3Var.l5(true, false, true, false);
                nm3Var.Z.b(true);
                bm.g3(new mj3(nm3Var, (byte) 24), 100L);
                break;
            case 1:
                nm3 nm3Var2 = this.b;
                if (nm3Var2.H0 && (cl3Var = nm3Var2.F0) != null && !cl3Var.g()) {
                    nm3Var2.S4(true, true);
                    break;
                } else {
                    nm3Var2.m5();
                    break;
                }
                break;
            case 2:
                nm3 nm3Var3 = this.b;
                if (nm3Var3.H0 && (cl3Var2 = nm3Var3.F0) != null && !cl3Var2.g()) {
                    nm3Var3.S4(true, true);
                    break;
                } else {
                    nm3Var3.m5();
                    break;
                }
                break;
            case 3:
                nm3 nm3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", nm3Var4.a3);
                nm3Var4.presentFragment(new tq2(bundle));
                break;
            case 4:
                nm3 nm3Var5 = this.b;
                ArrayList arrayList2 = nm3Var5.K2;
                if (nm3Var5.E2 != null && !arrayList2.isEmpty()) {
                    nm3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(vl7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    nm3Var5.E2.r(nm3Var5, arrayList3, nm3Var5.D1.getFieldText(), false, nm3Var5.L2, nm3Var5.M2, nm3Var5.N2, null);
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
                nm3 nm3Var6 = this.b;
                nm3Var6.A0.setIsEditing(false);
                nm3Var6.e5(false);
                break;
            case 8:
                nm3 nm3Var7 = this.b;
                nm3Var7.showDialog(new ot8((e) nm3Var7, 2, true));
                break;
            case 9:
                nm3 nm3Var8 = this.b;
                nm3Var8.getContactsController().B();
                nm3Var8.g5();
                break;
            case 10:
                this.b.F4(view);
                break;
            case 11:
                nm3 nm3Var9 = this.b;
                if (nm3Var9.z3() && (arrayList = nm3Var9.F2) != null && !arrayList.isEmpty() && nm3Var9.getParentActivity() != null) {
                    qu6 qu6Var = (qu6) nm3Var9.F2.get(0);
                    vk3 vk3Var = nm3Var9.D1;
                    CharSequence fieldText = vk3Var != null ? vk3Var.getFieldText() : qu6Var.a;
                    ArrayList arrayList4 = nm3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((qu6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, nm3Var9, nm3Var9.getResourceProvider());
                    PhotoViewer.r0().w7 = true;
                    PhotoViewer.r0().x7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(nm3Var9.F2);
                    boolean[] zArr = new boolean[nm3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new ql3(nm3Var9, zArr), null);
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
                nm3 nm3Var10 = this.b;
                nm3Var10.showDialog((vy0) dk.l(nm3Var10.getParentActivity(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), null, new nj3(nm3Var10, (byte) 1), new mj3(nm3Var10, (byte) 6), false, false, nm3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.s4();
                break;
            case 17:
                this.b.t4();
                break;
            case 18:
                nm3 nm3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                nm3Var11.presentFragment(premiumPreviewFragment);
                bm.g3(new mj3(nm3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.H4();
                break;
            case 20:
                this.b.j4();
                break;
            case 21:
                nm3 nm3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                nm3Var12.presentFragment(premiumPreviewFragment2);
                bm.g3(new mj3(nm3Var12, (byte) 3), 250L);
                break;
            case 22:
                nm3 nm3Var13 = this.b;
                nm3Var13.presentFragment(new l81());
                bm.g3(new mj3(nm3Var13, b), 250L);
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
                nm3 nm3Var14 = this.b;
                v11.u(nm3Var14.getParentActivity(), nm3Var14.getMessagesController().n4.x2.f);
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
