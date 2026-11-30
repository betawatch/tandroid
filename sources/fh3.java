// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ fh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ri3 ri3Var;
        ri3 ri3Var2;
        ArrayList arrayList;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                dk3 dk3Var = this.b;
                dk3Var.j5(true, false, true, false);
                dk3Var.Z.b(true);
                gl.e3(new ah3(dk3Var, (byte) 24), 100L);
                break;
            case 1:
                dk3 dk3Var2 = this.b;
                if (dk3Var2.H0 && (ri3Var = dk3Var2.F0) != null && !ri3Var.g()) {
                    dk3Var2.Q4(true, true);
                    break;
                } else {
                    dk3Var2.k5();
                    break;
                }
                break;
            case 2:
                dk3 dk3Var3 = this.b;
                if (dk3Var3.H0 && (ri3Var2 = dk3Var3.F0) != null && !ri3Var2.g()) {
                    dk3Var3.Q4(true, true);
                    break;
                } else {
                    dk3Var3.k5();
                    break;
                }
                break;
            case 3:
                dk3 dk3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", dk3Var4.a3);
                dk3Var4.presentFragment(new ro2(bundle));
                break;
            case 4:
                dk3 dk3Var5 = this.b;
                ArrayList arrayList2 = dk3Var5.K2;
                if (dk3Var5.E2 != null && !arrayList2.isEmpty()) {
                    dk3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(qg7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    dk3Var5.E2.q(dk3Var5, arrayList3, dk3Var5.D1.getFieldText(), false, dk3Var5.L2, dk3Var5.M2, dk3Var5.N2, null);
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
                dk3 dk3Var6 = this.b;
                dk3Var6.A0.setIsEditing(false);
                dk3Var6.c5(false);
                break;
            case 8:
                dk3 dk3Var7 = this.b;
                dk3Var7.showDialog(new an8((e) dk3Var7, 2, true));
                break;
            case 9:
                dk3 dk3Var8 = this.b;
                dk3Var8.getContactsController().B();
                dk3Var8.e5();
                break;
            case 10:
                this.b.D4(view);
                break;
            case 11:
                dk3 dk3Var9 = this.b;
                if (dk3Var9.y3() && (arrayList = dk3Var9.F2) != null && !arrayList.isEmpty() && dk3Var9.getParentActivity() != null) {
                    rp6 rp6Var = (rp6) dk3Var9.F2.get(0);
                    ki3 ki3Var = dk3Var9.D1;
                    CharSequence fieldText = ki3Var != null ? ki3Var.getFieldText() : rp6Var.a;
                    ArrayList arrayList4 = dk3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((rp6) obj).a = fieldText;
                    }
                    PhotoViewer.q0().T1(null, dk3Var9, dk3Var9.getResourceProvider());
                    PhotoViewer.q0().u7 = true;
                    PhotoViewer.q0().v7 = fieldText;
                    ArrayList arrayList5 = new ArrayList(dk3Var9.F2);
                    boolean[] zArr = new boolean[dk3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.q0().o1(arrayList5, 0, 0, false, new fj3(dk3Var9, zArr), null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.f4 = true;
                    CheckBox checkBox = q0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = q0.P0;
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
                dk3 dk3Var10 = this.b;
                dk3Var10.showDialog((nx0) ij.l(dk3Var10.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), null, new bh3(dk3Var10, (byte) 1), new ah3(dk3Var10, (byte) 6), false, false, dk3Var10.getResourceProvider()).b);
                break;
            case 16:
                this.b.q4();
                break;
            case 17:
                this.b.r4();
                break;
            case 18:
                dk3 dk3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                dk3Var11.presentFragment(premiumPreviewFragment);
                gl.e3(new ah3(dk3Var11, (byte) 20), 250L);
                break;
            case 19:
                this.b.h4();
                break;
            case 20:
                this.b.F4();
                break;
            case 21:
                dk3 dk3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                dk3Var12.presentFragment(premiumPreviewFragment2);
                gl.e3(new ah3(dk3Var12, (byte) 3), 250L);
                break;
            case 22:
                dk3 dk3Var13 = this.b;
                dk3Var13.presentFragment(new a71());
                gl.e3(new ah3(dk3Var13, b), 250L);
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
                dk3 dk3Var14 = this.b;
                n01.u(dk3Var14.getParentActivity(), dk3Var14.getMessagesController().l4.w2.f);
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
