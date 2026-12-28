// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ gk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ql3 ql3Var;
        ql3 ql3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                zm3 zm3Var = this.b;
                zm3Var.s5(true, false, true, false);
                zm3Var.c0.b(true);
                nm.i3(new bk3(zm3Var, (byte) 24), 100L);
                break;
            case 1:
                zm3 zm3Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", zm3Var2.d3);
                zm3Var2.presentFragment(new fq2(bundle));
                break;
            case 2:
                zm3 zm3Var3 = this.b;
                if (zm3Var3.K0 && (ql3Var = zm3Var3.I0) != null && !ql3Var.g()) {
                    zm3Var3.Z4(true, true);
                    break;
                } else {
                    zm3Var3.t5();
                    break;
                }
                break;
            case 3:
                zm3 zm3Var4 = this.b;
                if (zm3Var4.K0 && (ql3Var2 = zm3Var4.I0) != null && !ql3Var2.g()) {
                    zm3Var4.Z4(true, true);
                    break;
                } else {
                    zm3Var4.t5();
                    break;
                }
                break;
            case 4:
                zm3 zm3Var5 = this.b;
                ArrayList arrayList2 = zm3Var5.N2;
                if (zm3Var5.H2 != null && !arrayList2.isEmpty()) {
                    zm3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(wl7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    zm3Var5.H2.t(zm3Var5, arrayList3, zm3Var5.G1.getFieldText(), false, zm3Var5.O2, zm3Var5.P2, zm3Var5.Q2, null);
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
                zm3 zm3Var6 = this.b;
                zm3Var6.D0.setIsEditing(false);
                zm3Var6.l5(false);
                break;
            case 8:
                zm3 zm3Var7 = this.b;
                zm3Var7.showDialog(new lt8((e) zm3Var7, 2, true));
                break;
            case 9:
                zm3 zm3Var8 = this.b;
                zm3Var8.getContactsController().B();
                zm3Var8.n5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                zm3 zm3Var9 = this.b;
                if (zm3Var9.G3() && (arrayList = zm3Var9.I2) != null && !arrayList.isEmpty() && zm3Var9.getParentActivity() != null) {
                    uu6 uu6Var = (uu6) zm3Var9.I2.get(0);
                    jl3 jl3Var = zm3Var9.G1;
                    CharSequence fieldText = jl3Var != null ? jl3Var.getFieldText() : uu6Var.a;
                    ArrayList arrayList4 = zm3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((uu6) obj).a = fieldText;
                    }
                    PhotoViewer.s0().U1(null, zm3Var9, zm3Var9.getResourceProvider());
                    PhotoViewer.s0().z7 = true;
                    PhotoViewer.s0().A7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(zm3Var9.I2);
                    boolean[] zArr = new boolean[zm3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new dm3(zm3Var9, zArr), null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.i4 = true;
                    CheckBox checkBox = s0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = s0.S0;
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
                zm3 zm3Var10 = this.b;
                zm3Var10.showDialog((dz0) qk.l(zm3Var10.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), null, new ck3(zm3Var10, (byte) 1), new bk3(zm3Var10, (byte) 6), false, false, zm3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                zm3 zm3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                zm3Var11.presentFragment(premiumPreviewFragment);
                nm.i3(new bk3(zm3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                zm3 zm3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                zm3Var12.presentFragment(premiumPreviewFragment2);
                nm.i3(new bk3(zm3Var12, (byte) 3), 250L);
                break;
            case 22:
                zm3 zm3Var13 = this.b;
                zm3Var13.presentFragment(new s81());
                nm.i3(new bk3(zm3Var13, b), 250L);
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
                zm3 zm3Var14 = this.b;
                e21.u(zm3Var14.getParentActivity(), (String) zm3Var14.getMessagesController().r4.E2.g);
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
