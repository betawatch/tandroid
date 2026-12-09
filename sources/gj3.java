// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ gj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qk3 qk3Var;
        qk3 qk3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                bm3 bm3Var = this.b;
                bm3Var.k5(true, false, true, false);
                bm3Var.Z.b(true);
                bm.g3(new bj3(bm3Var, (byte) 24), 100L);
                break;
            case 1:
                bm3 bm3Var2 = this.b;
                if (bm3Var2.H0 && (qk3Var = bm3Var2.F0) != null && !qk3Var.g()) {
                    bm3Var2.R4(true, true);
                    break;
                } else {
                    bm3Var2.l5();
                    break;
                }
                break;
            case 2:
                bm3 bm3Var3 = this.b;
                if (bm3Var3.H0 && (qk3Var2 = bm3Var3.F0) != null && !qk3Var2.g()) {
                    bm3Var3.R4(true, true);
                    break;
                } else {
                    bm3Var3.l5();
                    break;
                }
                break;
            case 3:
                bm3 bm3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bm3Var4.a3);
                bm3Var4.presentFragment(new iq2(bundle));
                break;
            case 4:
                bm3 bm3Var5 = this.b;
                ArrayList arrayList2 = bm3Var5.K2;
                if (bm3Var5.E2 != null && !arrayList2.isEmpty()) {
                    bm3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(ll7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    bm3Var5.E2.r(bm3Var5, arrayList3, bm3Var5.D1.getFieldText(), false, bm3Var5.L2, bm3Var5.M2, bm3Var5.N2, null);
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
                bm3 bm3Var6 = this.b;
                bm3Var6.A0.setIsEditing(false);
                bm3Var6.d5(false);
                break;
            case 8:
                bm3 bm3Var7 = this.b;
                bm3Var7.showDialog(new ys8((e) bm3Var7, 2, true));
                break;
            case 9:
                bm3 bm3Var8 = this.b;
                bm3Var8.getContactsController().B();
                bm3Var8.f5();
                break;
            case 10:
                this.b.E4(view);
                break;
            case 11:
                bm3 bm3Var9 = this.b;
                if (bm3Var9.y3() && (arrayList = bm3Var9.F2) != null && !arrayList.isEmpty() && bm3Var9.getParentActivity() != null) {
                    hu6 hu6Var = (hu6) bm3Var9.F2.get(0);
                    jk3 jk3Var = bm3Var9.D1;
                    CharSequence fieldText = jk3Var != null ? jk3Var.getFieldText() : hu6Var.a;
                    ArrayList arrayList4 = bm3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((hu6) obj).a = fieldText;
                    }
                    PhotoViewer.r0().T1(null, bm3Var9, bm3Var9.getResourceProvider());
                    PhotoViewer.r0().w7 = true;
                    PhotoViewer.r0().x7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(bm3Var9.F2);
                    boolean[] zArr = new boolean[bm3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new el3(bm3Var9, zArr), null);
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
                this.b.h4();
                break;
            case 13:
                this.b.m4();
                break;
            case 14:
                this.b.o4();
                break;
            case 15:
                bm3 bm3Var10 = this.b;
                bm3Var10.showDialog((vy0) dk.l(bm3Var10.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), null, new cj3(bm3Var10, (byte) 1), new bj3(bm3Var10, (byte) 6), false, false, bm3Var10.getResourceProvider()).a);
                break;
            case 16:
                this.b.r4();
                break;
            case 17:
                this.b.s4();
                break;
            case 18:
                bm3 bm3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                bm3Var11.presentFragment(premiumPreviewFragment);
                bm.g3(new bj3(bm3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.G4();
                break;
            case 20:
                this.b.i4();
                break;
            case 21:
                bm3 bm3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                bm3Var12.presentFragment(premiumPreviewFragment2);
                bm.g3(new bj3(bm3Var12, (byte) 3), 250L);
                break;
            case 22:
                bm3 bm3Var13 = this.b;
                bm3Var13.presentFragment(new i81());
                bm.g3(new bj3(bm3Var13, b), 250L);
                break;
            case 23:
                this.b.F4();
                break;
            case 24:
                this.b.v4();
                break;
            case 25:
                this.b.j4();
                break;
            case 26:
                bm3 bm3Var14 = this.b;
                v11.u(bm3Var14.getParentActivity(), bm3Var14.getMessagesController().n4.z2.f);
                break;
            case 27:
                this.b.k4();
                break;
            default:
                this.b.P3();
                break;
        }
    }
}
