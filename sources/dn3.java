// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ dn3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        no3 no3Var;
        no3 no3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                yp3 yp3Var = this.b;
                yp3Var.s5(true, false, true, false);
                yp3Var.c0.b(true);
                an.i3(new ym3(yp3Var, (byte) 24), 100L);
                break;
            case 1:
                yp3 yp3Var2 = this.b;
                if (yp3Var2.K0 && (no3Var = yp3Var2.I0) != null && !no3Var.g()) {
                    yp3Var2.Z4(true, true);
                    break;
                } else {
                    yp3Var2.t5();
                    break;
                }
                break;
            case 2:
                yp3 yp3Var3 = this.b;
                if (yp3Var3.K0 && (no3Var2 = yp3Var3.I0) != null && !no3Var2.g()) {
                    yp3Var3.Z4(true, true);
                    break;
                } else {
                    yp3Var3.t5();
                    break;
                }
                break;
            case 3:
                yp3 yp3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", yp3Var4.d3);
                yp3Var4.presentFragment(new ts2(bundle));
                break;
            case 4:
                yp3 yp3Var5 = this.b;
                ArrayList arrayList2 = yp3Var5.N2;
                if (yp3Var5.H2 != null && !arrayList2.isEmpty()) {
                    yp3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(ls7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    yp3Var5.H2.s(yp3Var5, arrayList3, yp3Var5.G1.getFieldText(), false, yp3Var5.O2, yp3Var5.P2, yp3Var5.Q2, null);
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
                yp3 yp3Var6 = this.b;
                yp3Var6.D0.setIsEditing(false);
                yp3Var6.l5(false);
                break;
            case 8:
                yp3 yp3Var7 = this.b;
                yp3Var7.showDialog(new w09((e) yp3Var7, 2, true));
                break;
            case 9:
                yp3 yp3Var8 = this.b;
                yp3Var8.getContactsController().B();
                yp3Var8.n5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                yp3 yp3Var9 = this.b;
                if (yp3Var9.G3() && (arrayList = yp3Var9.I2) != null && !arrayList.isEmpty() && yp3Var9.getParentActivity() != null) {
                    f17 f17Var = (f17) yp3Var9.I2.get(0);
                    go3 go3Var = yp3Var9.G1;
                    CharSequence fieldText = go3Var != null ? go3Var.getFieldText() : f17Var.a;
                    ArrayList arrayList4 = yp3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((f17) obj).a = fieldText;
                    }
                    PhotoViewer.s0().U1(null, yp3Var9, yp3Var9.getResourceProvider());
                    PhotoViewer.s0().z7 = true;
                    PhotoViewer.s0().A7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(yp3Var9.I2);
                    boolean[] zArr = new boolean[yp3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new bp3(yp3Var9, zArr), null);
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
                yp3 yp3Var10 = this.b;
                yp3Var10.showDialog((d01) dl.l(yp3Var10.getParentActivity(), oo6.M0(2131751161, null), oo6.M0(2131751166, null), null, new zm3(yp3Var10, (byte) 1), new ym3(yp3Var10, (byte) 6), false, false, yp3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                yp3 yp3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                yp3Var11.presentFragment(premiumPreviewFragment);
                an.i3(new ym3(yp3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                yp3 yp3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                yp3Var12.presentFragment(premiumPreviewFragment2);
                an.i3(new ym3(yp3Var12, (byte) 3), 250L);
                break;
            case 22:
                yp3 yp3Var13 = this.b;
                yp3Var13.presentFragment(new w91());
                an.i3(new ym3(yp3Var13, b), 250L);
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
                yp3 yp3Var14 = this.b;
                f31.u(yp3Var14.getParentActivity(), yp3Var14.getMessagesController().r4.E2.f);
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
