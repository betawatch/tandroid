// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class kab extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        m7d m7dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((k3c) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.x1(((x5c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.x1(((cac) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 10:
                if (i == 1) {
                    bm.x1(((toc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 12:
                jpc jpcVar = (jpc) obj;
                r6a r6aVar = jpcVar.j1;
                if (i == 0 && jpcVar.w1) {
                    if (bm.M(13.0f) + jpcVar.t1 + jpcVar.r0 < (bm.m << 1) && r6aVar.canScrollVertically(1) && (lh9Var = (lh9) r6aVar.N(0)) != null) {
                        View view = lh9Var.a;
                        if (view.getTop() > 0) {
                            r6aVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 13:
                if (i == 1) {
                    bm.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 15:
                if (i == 1 && (m7dVar = ((s4d) obj).o0) != null) {
                    m7dVar.a();
                    break;
                }
                break;
            case 18:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    bm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0144, code lost:
    
        if (r4.L() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
    
        if (r4.L() != false) goto L63;
     */
    @Override // si9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dxa dxaVar;
        dxa dxaVar2;
        o4d o4dVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                fbb fbbVar = (fbb) obj;
                mn0 mn0Var = fbbVar.Y;
                if (!fbbVar.c.canScrollVertically(-1)) {
                    dxaVar = ((e) fbbVar).simpleActionBar;
                    break;
                }
                z = true;
                mn0Var.a(z, true);
                break;
            case 1:
                cbb cbbVar = (cbb) obj;
                pmc pmcVar = cbbVar.a;
                if (pmcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < pmcVar.getChildCount(); i3++) {
                        if (!(pmcVar.getChildAt(i3) instanceof po4)) {
                        }
                    }
                    break;
                }
                cbbVar.h.run();
                break;
            case 2:
                pdb pdbVar = (pdb) obj;
                if (pdbVar.v0.size() != pdbVar.w0.size() && !pdbVar.A0 && pdbVar.U.M0() > pdbVar.X.d0 - 20) {
                    pdbVar.k0();
                    break;
                }
                break;
            case 3:
                ((ngb) obj).Q0();
                break;
            case 4:
                hub hubVar = (hub) obj;
                mn0 mn0Var2 = hubVar.Y;
                if (!hubVar.c.canScrollVertically(-1)) {
                    dxaVar2 = ((e) hubVar).simpleActionBar;
                    break;
                }
                z2 = true;
                mn0Var2.a(z2, true);
                break;
            case 5:
                k3c k3cVar = (k3c) obj;
                k3cVar.w0.n1();
                k3cVar.t0 = true;
                break;
            case 8:
                occ occVar = (occ) obj;
                if (occVar.p0 && occVar.b0.M0() + 5 >= occVar.n0) {
                    occVar.L(occVar.e0);
                }
                scc sccVar = occVar.w0;
                if (sccVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.x1(sccVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 9:
                ((wmc) obj).U0();
                break;
            case 11:
                ((dpc) obj).U0();
                break;
            case 12:
                ((jpc) obj).H0();
                break;
            case 14:
                ((nwc) obj).invalidate();
                break;
            case 15:
                s4d s4dVar = (s4d) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (o4dVar = s4dVar.y0) != null && o4dVar.f) {
                    o4dVar.d = true;
                }
                s4dVar.c1();
                break;
            case 16:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 17:
                m8d m8dVar = (m8d) obj;
                if (m8dVar.a.J1) {
                    bm.x1(m8dVar.O);
                    break;
                }
                break;
            case 18:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            nad nadVar = wallpapersListActivity.I;
                            if (!nadVar.f && nadVar.s == 0) {
                                nadVar.F(nadVar.h, nadVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
