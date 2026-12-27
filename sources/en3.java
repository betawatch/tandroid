// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ en3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oo3 oo3Var;
        oo3 oo3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                zp3 zp3Var = this.b;
                zp3Var.s5(true, false, true, false);
                zp3Var.c0.b(true);
                an.i3(new zm3(zp3Var, (byte) 24), 100L);
                break;
            case 1:
                zp3 zp3Var2 = this.b;
                if (zp3Var2.K0 && (oo3Var = zp3Var2.I0) != null && !oo3Var.g()) {
                    zp3Var2.Z4(true, true);
                    break;
                } else {
                    zp3Var2.t5();
                    break;
                }
                break;
            case 2:
                zp3 zp3Var3 = this.b;
                if (zp3Var3.K0 && (oo3Var2 = zp3Var3.I0) != null && !oo3Var2.g()) {
                    zp3Var3.Z4(true, true);
                    break;
                } else {
                    zp3Var3.t5();
                    break;
                }
                break;
            case 3:
                zp3 zp3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", zp3Var4.d3);
                zp3Var4.presentFragment(new us2(bundle));
                break;
            case 4:
                zp3 zp3Var5 = this.b;
                ArrayList arrayList2 = zp3Var5.N2;
                if (zp3Var5.H2 != null && !arrayList2.isEmpty()) {
                    zp3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(zs7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    zp3Var5.H2.s(zp3Var5, arrayList3, zp3Var5.G1.getFieldText(), false, zp3Var5.O2, zp3Var5.P2, zp3Var5.Q2, null);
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
                zp3 zp3Var6 = this.b;
                zp3Var6.D0.setIsEditing(false);
                zp3Var6.l5(false);
                break;
            case 8:
                zp3 zp3Var7 = this.b;
                zp3Var7.showDialog(new w19((e) zp3Var7, 2, true));
                break;
            case 9:
                zp3 zp3Var8 = this.b;
                zp3Var8.getContactsController().B();
                zp3Var8.n5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                zp3 zp3Var9 = this.b;
                if (zp3Var9.G3() && (arrayList = zp3Var9.I2) != null && !arrayList.isEmpty() && zp3Var9.getParentActivity() != null) {
                    t17 t17Var = (t17) zp3Var9.I2.get(0);
                    ho3 ho3Var = zp3Var9.G1;
                    CharSequence fieldText = ho3Var != null ? ho3Var.getFieldText() : t17Var.a;
                    ArrayList arrayList4 = zp3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((t17) obj).a = fieldText;
                    }
                    PhotoViewer.s0().U1(null, zp3Var9, zp3Var9.getResourceProvider());
                    PhotoViewer.s0().z7 = true;
                    PhotoViewer.s0().A7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(zp3Var9.I2);
                    boolean[] zArr = new boolean[zp3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new cp3(zp3Var9, zArr), null);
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
                zp3 zp3Var10 = this.b;
                zp3Var10.showDialog((d01) dl.l(zp3Var10.getParentActivity(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), null, new an3(zp3Var10, (byte) 1), new zm3(zp3Var10, (byte) 6), false, false, zp3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                zp3 zp3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                zp3Var11.presentFragment(premiumPreviewFragment);
                an.i3(new zm3(zp3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                zp3 zp3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                zp3Var12.presentFragment(premiumPreviewFragment2);
                an.i3(new zm3(zp3Var12, (byte) 3), 250L);
                break;
            case 22:
                zp3 zp3Var13 = this.b;
                zp3Var13.presentFragment(new x91());
                an.i3(new zm3(zp3Var13, b), 250L);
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
                zp3 zp3Var14 = this.b;
                g31.u(zp3Var14.getParentActivity(), zp3Var14.getMessagesController().r4.F2.f);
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
