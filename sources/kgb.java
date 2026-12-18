// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class kgb extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kgb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        ped pedVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((f9c) obj).w0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    cm.w1(((qbc) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    cm.w1(((ufc) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 10:
                if (i == 1) {
                    cm.w1(((tuc) obj).T1.getEditText());
                    break;
                }
                break;
            case 11:
                fvc fvcVar = (fvc) obj;
                mca mcaVar = fvcVar.m1;
                if (i == 0 && fvcVar.z1) {
                    if (cm.M(13.0f) + fvcVar.w1 + fvcVar.u0 < (cm.m << 1) && mcaVar.canScrollVertically(1) && (lm9Var = (lm9) mcaVar.N(0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > 0) {
                            mcaVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 12:
                if (i == 1) {
                    cm.w1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 14:
                if (i == 1 && (pedVar = ((vbd) obj).r0) != null) {
                    pedVar.a();
                    break;
                }
                break;
            case 17:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cm.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.j0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x013e, code lost:
    
        if (r4.K() != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d6, code lost:
    
        if (r4.K() != false) goto L61;
     */
    @Override // sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z2b z2bVar;
        z2b z2bVar2;
        rbd rbdVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                fhb fhbVar = (fhb) obj;
                fo0 fo0Var = fhbVar.b0;
                if (!fhbVar.c.canScrollVertically(-1)) {
                    z2bVar = ((e) fhbVar).simpleActionBar;
                    break;
                }
                z = true;
                fo0Var.a(z, true);
                break;
            case 1:
                chb chbVar = (chb) obj;
                qsc qscVar = chbVar.a;
                if (qscVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < qscVar.getChildCount(); i3++) {
                        if (!(qscVar.getChildAt(i3) instanceof js4)) {
                        }
                    }
                    break;
                }
                chbVar.h.run();
                break;
            case 2:
                njb njbVar = (njb) obj;
                if (njbVar.y0.size() != njbVar.z0.size() && !njbVar.D0 && njbVar.X.M0() > njbVar.a0.g0 - 20) {
                    njbVar.r0();
                    break;
                }
                break;
            case 3:
                ((lmb) obj).P0();
                break;
            case 4:
                c0c c0cVar = (c0c) obj;
                fo0 fo0Var2 = c0cVar.b0;
                if (!c0cVar.c.canScrollVertically(-1)) {
                    z2bVar2 = ((e) c0cVar).simpleActionBar;
                    break;
                }
                z2 = true;
                fo0Var2.a(z2, true);
                break;
            case 5:
                f9c f9cVar = (f9c) obj;
                f9cVar.z0.m1();
                f9cVar.w0 = true;
                break;
            case 8:
                hic hicVar = (hic) obj;
                if (hicVar.s0 && hicVar.e0.M0() + 5 >= hicVar.q0) {
                    hicVar.L(hicVar.h0);
                }
                lic licVar = hicVar.z0;
                if (licVar.w0) {
                    if (i != 0 || i2 != 0) {
                        cm.w1(licVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 9:
                ((wsc) obj).T0();
                break;
            case 11:
                ((fvc) obj).G0();
                break;
            case 13:
                ((o3d) obj).invalidate();
                break;
            case 14:
                vbd vbdVar = (vbd) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (rbdVar = vbdVar.B0) != null && rbdVar.f) {
                    rbdVar.d = true;
                }
                vbdVar.j1();
                break;
            case 15:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 16:
                nfd nfdVar = (nfd) obj;
                if (nfdVar.a.M1) {
                    cm.w1(nfdVar.R);
                    break;
                }
                break;
            case 17:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            ohd ohdVar = wallpapersListActivity.L;
                            if (!ohdVar.f && ohdVar.s == 0) {
                                ohdVar.F(ohdVar.h, ohdVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
