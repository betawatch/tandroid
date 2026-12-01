// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ ci3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nj3 nj3Var;
        nj3 nj3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                yk3 yk3Var = this.b;
                yk3Var.j5(true, false, true, false);
                yk3Var.Z.b(true);
                gl.e3(new wh3(yk3Var, (byte) 24), 100L);
                break;
            case 1:
                yk3 yk3Var2 = this.b;
                if (yk3Var2.H0 && (nj3Var = yk3Var2.F0) != null && !nj3Var.g()) {
                    yk3Var2.Q4(true, true);
                    break;
                } else {
                    yk3Var2.k5();
                    break;
                }
                break;
            case 2:
                yk3 yk3Var3 = this.b;
                if (yk3Var3.H0 && (nj3Var2 = yk3Var3.F0) != null && !nj3Var2.g()) {
                    yk3Var3.Q4(true, true);
                    break;
                } else {
                    yk3Var3.k5();
                    break;
                }
                break;
            case 3:
                yk3 yk3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", yk3Var4.a3);
                yk3Var4.presentFragment(new lp2(bundle));
                break;
            case 4:
                yk3 yk3Var5 = this.b;
                ArrayList arrayList2 = yk3Var5.K2;
                if (yk3Var5.E2 != null && !arrayList2.isEmpty()) {
                    yk3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(ui7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    yk3Var5.E2.q(yk3Var5, arrayList3, yk3Var5.D1.getFieldText(), false, yk3Var5.L2, yk3Var5.M2, yk3Var5.N2, null);
                    break;
                }
                break;
            case 5:
                this.b.z3(true);
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                yk3 yk3Var6 = this.b;
                yk3Var6.A0.setIsEditing(false);
                yk3Var6.c5(false);
                break;
            case 8:
                yk3 yk3Var7 = this.b;
                yk3Var7.showDialog(new np8((e) yk3Var7, 2, true));
                break;
            case 9:
                yk3 yk3Var8 = this.b;
                yk3Var8.getContactsController().B();
                yk3Var8.e5();
                break;
            case 10:
                this.b.D4(view);
                break;
            case 11:
                yk3 yk3Var9 = this.b;
                if (yk3Var9.y3() && (arrayList = yk3Var9.F2) != null && !arrayList.isEmpty() && yk3Var9.getParentActivity() != null) {
                    sr6 sr6Var = (sr6) yk3Var9.F2.get(0);
                    gj3 gj3Var = yk3Var9.D1;
                    CharSequence fieldText = gj3Var != null ? gj3Var.getFieldText() : sr6Var.a;
                    ArrayList arrayList4 = yk3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((sr6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, yk3Var9, yk3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(yk3Var9.F2);
                    boolean[] zArr = new boolean[yk3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new bk3(yk3Var9, zArr), null);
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
                this.b.g4();
                break;
            case 13:
                this.b.l4();
                break;
            case 14:
                this.b.n4();
                break;
            case 15:
                yk3 yk3Var10 = this.b;
                yk3Var10.showDialog((yx0) ij.l(yk3Var10.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), null, new xh3(yk3Var10, (byte) 1), new wh3(yk3Var10, (byte) 6), false, false, yk3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.q4();
                break;
            case 17:
                this.b.r4();
                break;
            case 18:
                yk3 yk3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                yk3Var11.presentFragment(premiumPreviewFragment);
                gl.e3(new wh3(yk3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.h4();
                break;
            case 20:
                this.b.F4();
                break;
            case 21:
                yk3 yk3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                yk3Var12.presentFragment(premiumPreviewFragment2);
                gl.e3(new wh3(yk3Var12, (byte) 3), 250L);
                break;
            case 22:
                yk3 yk3Var13 = this.b;
                yk3Var13.presentFragment(new l71());
                gl.e3(new wh3(yk3Var13, b), 250L);
                break;
            case 23:
                this.b.E4();
                break;
            case 24:
                this.b.u4();
                break;
            case 25:
                this.b.i4();
                break;
            case 26:
                yk3 yk3Var14 = this.b;
                y01.u(yk3Var14.getParentActivity(), yk3Var14.getMessagesController().l4.x2.f);
                break;
            case 27:
                this.b.j4();
                break;
            default:
                this.b.O3();
                break;
        }
    }
}
