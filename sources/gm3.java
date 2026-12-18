// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ gm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qn3 qn3Var;
        qn3 qn3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                bp3 bp3Var = this.b;
                bp3Var.t5(true, false, true, false);
                bp3Var.c0.b(true);
                cm.g3(new bm3(bp3Var, (byte) 24), 100L);
                break;
            case 1:
                bp3 bp3Var2 = this.b;
                if (bp3Var2.K0 && (qn3Var = bp3Var2.I0) != null && !qn3Var.g()) {
                    bp3Var2.Z4(true, true);
                    break;
                } else {
                    bp3Var2.u5();
                    break;
                }
                break;
            case 2:
                bp3 bp3Var3 = this.b;
                if (bp3Var3.K0 && (qn3Var2 = bp3Var3.I0) != null && !qn3Var2.g()) {
                    bp3Var3.Z4(true, true);
                    break;
                } else {
                    bp3Var3.u5();
                    break;
                }
                break;
            case 3:
                bp3 bp3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bp3Var4.d3);
                bp3Var4.presentFragment(new yr2(bundle));
                break;
            case 4:
                bp3 bp3Var5 = this.b;
                ArrayList arrayList2 = bp3Var5.N2;
                if (bp3Var5.H2 != null && !arrayList2.isEmpty()) {
                    bp3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(rr7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    bp3Var5.H2.t(bp3Var5, arrayList3, bp3Var5.G1.getFieldText(), false, bp3Var5.O2, bp3Var5.P2, bp3Var5.Q2, null);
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
                bp3 bp3Var6 = this.b;
                bp3Var6.D0.setIsEditing(false);
                bp3Var6.l5(false);
                break;
            case 8:
                bp3 bp3Var7 = this.b;
                bp3Var7.showDialog(new m09((e) bp3Var7, 2, true));
                break;
            case 9:
                bp3 bp3Var8 = this.b;
                bp3Var8.getContactsController().B();
                bp3Var8.n5();
                break;
            case 10:
                this.b.M4(view);
                break;
            case 11:
                bp3 bp3Var9 = this.b;
                if (bp3Var9.G3() && (arrayList = bp3Var9.I2) != null && !arrayList.isEmpty() && bp3Var9.getParentActivity() != null) {
                    p07 p07Var = (p07) bp3Var9.I2.get(0);
                    jn3 jn3Var = bp3Var9.G1;
                    CharSequence fieldText = jn3Var != null ? jn3Var.getFieldText() : p07Var.a;
                    ArrayList arrayList4 = bp3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((p07) obj).a = fieldText;
                    }
                    PhotoViewer.q0().T1(null, bp3Var9, bp3Var9.getResourceProvider());
                    PhotoViewer.q0().z7 = true;
                    PhotoViewer.q0().A7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(bp3Var9.I2);
                    boolean[] zArr = new boolean[bp3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.q0().o1(arrayList5, 0, 0, false, new eo3(bp3Var9, zArr), null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.i4 = true;
                    CheckBox checkBox = q0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = q0.S0;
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
                bp3 bp3Var10 = this.b;
                bp3Var10.showDialog((jz0) ek.l(bp3Var10.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), null, new cm3(bp3Var10, (byte) 1), new bm3(bp3Var10, (byte) 6), false, false, bp3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.z4();
                break;
            case 17:
                this.b.A4();
                break;
            case 18:
                bp3 bp3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                bp3Var11.presentFragment(premiumPreviewFragment);
                cm.g3(new bm3(bp3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.O4();
                break;
            case 20:
                this.b.q4();
                break;
            case 21:
                bp3 bp3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                bp3Var12.presentFragment(premiumPreviewFragment2);
                cm.g3(new bm3(bp3Var12, (byte) 3), 250L);
                break;
            case 22:
                bp3 bp3Var13 = this.b;
                bp3Var13.presentFragment(new c91());
                cm.g3(new bm3(bp3Var13, b), 250L);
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
                bp3 bp3Var14 = this.b;
                l21.u(bp3Var14.getParentActivity(), bp3Var14.getMessagesController().q4.y2.f);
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
