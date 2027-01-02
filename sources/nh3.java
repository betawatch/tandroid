// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ nh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xi3 xi3Var;
        xi3 xi3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                dk3 dk3Var = this.b;
                dk3Var.u5(true, false, true, false);
                dk3Var.c0.b(true);
                pm.i3(new ih3(dk3Var, (byte) 24), 100L);
                break;
            case 1:
                dk3 dk3Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", dk3Var2.d3);
                dk3Var2.presentFragment(new vn2(bundle));
                break;
            case 2:
                dk3 dk3Var3 = this.b;
                if (dk3Var3.K0 && (xi3Var = dk3Var3.I0) != null && !xi3Var.g()) {
                    dk3Var3.Z4(true, true);
                    break;
                } else {
                    dk3Var3.v5();
                    break;
                }
                break;
            case 3:
                dk3 dk3Var4 = this.b;
                if (dk3Var4.K0 && (xi3Var2 = dk3Var4.I0) != null && !xi3Var2.g()) {
                    dk3Var4.Z4(true, true);
                    break;
                } else {
                    dk3Var4.v5();
                    break;
                }
                break;
            case 4:
                dk3 dk3Var5 = this.b;
                ArrayList arrayList2 = dk3Var5.N2;
                if (dk3Var5.H2 != null && !arrayList2.isEmpty()) {
                    dk3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(gg7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    dk3Var5.H2.s(dk3Var5, arrayList3, dk3Var5.G1.getFieldText(), false, dk3Var5.O2, dk3Var5.P2, dk3Var5.Q2, null);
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
                dk3 dk3Var6 = this.b;
                dk3Var6.D0.setIsEditing(false);
                dk3Var6.m5(false);
                break;
            case 8:
                dk3 dk3Var7 = this.b;
                dk3Var7.showDialog(new gn8((e) dk3Var7, 2, true));
                break;
            case 9:
                dk3 dk3Var8 = this.b;
                dk3Var8.getContactsController().B();
                dk3Var8.o5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                dk3 dk3Var9 = this.b;
                if (dk3Var9.G3() && (arrayList = dk3Var9.I2) != null && !arrayList.isEmpty() && dk3Var9.getParentActivity() != null) {
                    vp6 vp6Var = (vp6) dk3Var9.I2.get(0);
                    qi3 qi3Var = dk3Var9.G1;
                    CharSequence fieldText = qi3Var != null ? qi3Var.getFieldText() : vp6Var.a;
                    ArrayList arrayList4 = dk3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((vp6) obj).a = fieldText;
                    }
                    PhotoViewer.s0().U1(null, dk3Var9, dk3Var9.getResourceProvider());
                    PhotoViewer.s0().D7 = true;
                    PhotoViewer.s0().E7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(dk3Var9.I2);
                    boolean[] zArr = new boolean[dk3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new ij3(dk3Var9, zArr), null);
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
                dk3 dk3Var10 = this.b;
                dk3Var10.showDialog((ny0) sk.l(dk3Var10.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), null, new jh3(dk3Var10, (byte) 1), new ih3(dk3Var10, (byte) 6), false, false, dk3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                dk3 dk3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                dk3Var11.presentFragment(premiumPreviewFragment);
                pm.i3(new ih3(dk3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                dk3 dk3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                dk3Var12.presentFragment(premiumPreviewFragment2);
                pm.i3(new ih3(dk3Var12, (byte) 3), 250L);
                break;
            case 22:
                dk3 dk3Var13 = this.b;
                dk3Var13.presentFragment(new b81());
                pm.i3(new ih3(dk3Var13, b), 250L);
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
                dk3 dk3Var14 = this.b;
                i4h.u(dk3Var14.getParentActivity(), (String) dk3Var14.getMessagesController().r4.G2.g);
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
