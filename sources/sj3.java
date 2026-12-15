// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ sj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dl3 dl3Var;
        dl3 dl3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                om3 om3Var = this.b;
                om3Var.l5(true, false, true, false);
                om3Var.Z.b(true);
                bm.g3(new nj3(om3Var, (byte) 24), 100L);
                break;
            case 1:
                om3 om3Var2 = this.b;
                if (om3Var2.H0 && (dl3Var = om3Var2.F0) != null && !dl3Var.g()) {
                    om3Var2.S4(true, true);
                    break;
                } else {
                    om3Var2.m5();
                    break;
                }
                break;
            case 2:
                om3 om3Var3 = this.b;
                if (om3Var3.H0 && (dl3Var2 = om3Var3.F0) != null && !dl3Var2.g()) {
                    om3Var3.S4(true, true);
                    break;
                } else {
                    om3Var3.m5();
                    break;
                }
                break;
            case 3:
                om3 om3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", om3Var4.a3);
                om3Var4.presentFragment(new tq2(bundle));
                break;
            case 4:
                om3 om3Var5 = this.b;
                ArrayList arrayList2 = om3Var5.K2;
                if (om3Var5.E2 != null && !arrayList2.isEmpty()) {
                    om3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(bm7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    om3Var5.E2.r(om3Var5, arrayList3, om3Var5.D1.getFieldText(), false, om3Var5.L2, om3Var5.M2, om3Var5.N2, null);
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
                om3 om3Var6 = this.b;
                om3Var6.A0.setIsEditing(false);
                om3Var6.e5(false);
                break;
            case 8:
                om3 om3Var7 = this.b;
                om3Var7.showDialog(new ut8((e) om3Var7, 2, true));
                break;
            case 9:
                om3 om3Var8 = this.b;
                om3Var8.getContactsController().B();
                om3Var8.g5();
                break;
            case 10:
                this.b.F4(view);
                break;
            case 11:
                om3 om3Var9 = this.b;
                if (om3Var9.z3() && (arrayList = om3Var9.F2) != null && !arrayList.isEmpty() && om3Var9.getParentActivity() != null) {
                    wu6 wu6Var = (wu6) om3Var9.F2.get(0);
                    wk3 wk3Var = om3Var9.D1;
                    CharSequence fieldText = wk3Var != null ? wk3Var.getFieldText() : wu6Var.a;
                    ArrayList arrayList4 = om3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((wu6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, om3Var9, om3Var9.getResourceProvider());
                    PhotoViewer.r0().w7 = true;
                    PhotoViewer.r0().x7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(om3Var9.F2);
                    boolean[] zArr = new boolean[om3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new rl3(om3Var9, zArr), null);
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
                om3 om3Var10 = this.b;
                om3Var10.showDialog((vy0) dk.l(om3Var10.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), null, new oj3(om3Var10, (byte) 1), new nj3(om3Var10, (byte) 6), false, false, om3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.s4();
                break;
            case 17:
                this.b.t4();
                break;
            case 18:
                om3 om3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                om3Var11.presentFragment(premiumPreviewFragment);
                bm.g3(new nj3(om3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.H4();
                break;
            case 20:
                this.b.j4();
                break;
            case 21:
                om3 om3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                om3Var12.presentFragment(premiumPreviewFragment2);
                bm.g3(new nj3(om3Var12, (byte) 3), 250L);
                break;
            case 22:
                om3 om3Var13 = this.b;
                om3Var13.presentFragment(new l81());
                bm.g3(new nj3(om3Var13, b), 250L);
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
                om3 om3Var14 = this.b;
                v11.u(om3Var14.getParentActivity(), om3Var14.getMessagesController().n4.x2.f);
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
