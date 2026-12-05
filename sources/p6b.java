// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p6b extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        h1d h1dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((cyb) obj).t0 = false;
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    pl.v1(((i0c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    pl.v1(((o4c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    pl.v1(((ijc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 9:
                njc njcVar = (njc) obj;
                y2a y2aVar = njcVar.j1;
                if (i == 0 && njcVar.w1) {
                    if (pl.M(13.0f) + njcVar.t1 + njcVar.r0 < (pl.m << 1) && y2aVar.canScrollVertically(1) && (dd9Var = (dd9) y2aVar.L(0)) != null) {
                        View view = dd9Var.a;
                        if (view.getTop() > 0) {
                            y2aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                if (i == 1) {
                    pl.v1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 12:
                if (i == 1 && (h1dVar = ((pyc) obj).o0) != null) {
                    h1dVar.a();
                    break;
                }
                break;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    pl.v1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.M() != false) goto L59;
     */
    @Override // ke9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nsa nsaVar;
        lyc lycVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                q6b q6bVar = (q6b) obj;
                fhc fhcVar = q6bVar.a;
                if (fhcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < fhcVar.getChildCount(); i3++) {
                        if (!(fhcVar.getChildAt(i3) instanceof vn4)) {
                        }
                    }
                    break;
                }
                q6bVar.h.run();
                break;
            case 1:
                c9b c9bVar = (c9b) obj;
                if (c9bVar.v0.size() != c9bVar.w0.size() && !c9bVar.A0 && c9bVar.U.M0() > c9bVar.X.d0 - 20) {
                    c9bVar.k0();
                    break;
                }
                break;
            case 2:
                ((zbb) obj).P0();
                break;
            case 3:
                cpb cpbVar = (cpb) obj;
                dn0 dn0Var = cpbVar.Y;
                if (!cpbVar.c.canScrollVertically(-1)) {
                    nsaVar = ((e) cpbVar).simpleActionBar;
                    break;
                }
                z = true;
                dn0Var.a(z, true);
                break;
            case 4:
                cyb cybVar = (cyb) obj;
                cybVar.w0.l1();
                cybVar.t0 = true;
                break;
            case 7:
                b7c b7cVar = (b7c) obj;
                if (b7cVar.p0 && b7cVar.b0.M0() + 5 >= b7cVar.n0) {
                    b7cVar.K(b7cVar.e0);
                }
                f7c f7cVar = b7cVar.w0;
                if (f7cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        pl.v1(f7cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 9:
                ((njc) obj).G0();
                break;
            case 11:
                ((lqc) obj).invalidate();
                break;
            case 12:
                pyc pycVar = (pyc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (lycVar = pycVar.y0) != null && lycVar.f) {
                    lycVar.d = true;
                }
                pycVar.b1();
                break;
            case 13:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 14:
                f2d f2dVar = (f2d) obj;
                if (f2dVar.a.J1) {
                    pl.v1(f2dVar.O);
                    break;
                }
                break;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            h4d h4dVar = wallpapersListActivity.I;
                            if (!h4dVar.f && h4dVar.s == 0) {
                                h4dVar.F(h4dVar.h, h4dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
