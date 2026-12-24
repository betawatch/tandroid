// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ucb extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ucb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        chd chdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((hbc) obj).w0 = false;
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    cn.x1(((vdc) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    cn.x1(((aic) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    cn.x1(((bxc) obj).T1.getEditText());
                    break;
                }
                break;
            case 13:
                rxc rxcVar = (rxc) obj;
                bea beaVar = rxcVar.m1;
                if (i == 0 && rxcVar.z1) {
                    if (cn.M(13.0f) + rxcVar.w1 + rxcVar.u0 < (cn.m << 1) && beaVar.canScrollVertically(1) && (eo9Var = (eo9) beaVar.N(0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > 0) {
                            beaVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                if (i == 1) {
                    cn.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 16:
                if (i == 1 && (chdVar = ((ied) obj).r0) != null) {
                    chdVar.a();
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cn.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.j0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0144, code lost:
    
        if (r4.M() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
    
        if (r4.M() != false) goto L63;
     */
    @Override // lp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v4b v4bVar;
        v4b v4bVar2;
        eed eedVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((meb) obj).S1.c();
                break;
            case 1:
                djb djbVar = (djb) obj;
                fp0 fp0Var = djbVar.b0;
                if (!djbVar.c.canScrollVertically(-1)) {
                    v4bVar = ((e) djbVar).simpleActionBar;
                    break;
                }
                z = true;
                fp0Var.a(z, true);
                break;
            case 2:
                ajb ajbVar = (ajb) obj;
                yuc yucVar = ajbVar.a;
                if (yucVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < yucVar.getChildCount(); i3++) {
                        if (!(yucVar.getChildAt(i3) instanceof pt4)) {
                        }
                    }
                    break;
                }
                ajbVar.h.run();
                break;
            case 3:
                llb llbVar = (llb) obj;
                if (llbVar.y0.size() != llbVar.z0.size() && !llbVar.D0 && llbVar.X.M0() > llbVar.a0.g0 - 20) {
                    llbVar.r0();
                    break;
                }
                break;
            case 4:
                ((iob) obj).Q0();
                break;
            case 5:
                d2c d2cVar = (d2c) obj;
                fp0 fp0Var2 = d2cVar.b0;
                if (!d2cVar.c.canScrollVertically(-1)) {
                    v4bVar2 = ((e) d2cVar).simpleActionBar;
                    break;
                }
                z2 = true;
                fp0Var2.a(z2, true);
                break;
            case 6:
                hbc hbcVar = (hbc) obj;
                hbcVar.z0.n1();
                hbcVar.w0 = true;
                break;
            case 9:
                mkc mkcVar = (mkc) obj;
                if (mkcVar.s0 && mkcVar.e0.M0() + 5 >= mkcVar.q0) {
                    mkcVar.L(mkcVar.h0);
                }
                qkc qkcVar = mkcVar.z0;
                if (qkcVar.w0) {
                    if (i != 0 || i2 != 0) {
                        cn.x1(qkcVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((evc) obj).U0();
                break;
            case 12:
                ((mxc) obj).U0();
                break;
            case 13:
                ((rxc) obj).H0();
                break;
            case 15:
                ((y5d) obj).invalidate();
                break;
            case 16:
                ied iedVar = (ied) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (eedVar = iedVar.B0) != null && eedVar.f) {
                    eedVar.d = true;
                }
                iedVar.j1();
                break;
            case 17:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 18:
                cid cidVar = (cid) obj;
                if (cidVar.a.M1) {
                    cn.x1(cidVar.R);
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            ckd ckdVar = wallpapersListActivity.L;
                            if (!ckdVar.f && ckdVar.s == 0) {
                                ckdVar.F(ckdVar.h, ckdVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
