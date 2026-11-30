// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c8b extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        sxc sxcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((nub) obj).t0 = false;
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    hl.u1(((swb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    hl.u1(((y0c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    hl.u1(((qfc) obj).U1.getEditText());
                    break;
                }
                break;
            case 7:
                vfc vfcVar = (vfc) obj;
                yz9 yz9Var = vfcVar.n1;
                if (i == 0 && vfcVar.A1) {
                    if (hl.M(13.0f) + vfcVar.x1 + vfcVar.t0 < (hl.m << 1) && yz9Var.canScrollVertically(1) && (ba9Var = (ba9) yz9Var.L(0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > 0) {
                            yz9Var.z0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                if (i == 1) {
                    hl.u1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 10:
                if (i == 1 && (sxcVar = ((zuc) obj).o0) != null) {
                    sxcVar.a();
                    break;
                }
                break;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    hl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.y() != false) goto L59;
     */
    @Override // kb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cpa cpaVar;
        vuc vucVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p8b) obj).V0();
                break;
            case 1:
                qlb qlbVar = (qlb) obj;
                fm0 fm0Var = qlbVar.Y;
                if (!qlbVar.c.canScrollVertically(-1)) {
                    cpaVar = ((e) qlbVar).simpleActionBar;
                    break;
                }
                z = true;
                fm0Var.a(z, true);
                break;
            case 2:
                nub nubVar = (nub) obj;
                nubVar.w0.k1();
                nubVar.t0 = true;
                break;
            case 5:
                m3c m3cVar = (m3c) obj;
                if (m3cVar.p0 && m3cVar.b0.M0() + 5 >= m3cVar.n0) {
                    m3cVar.M(m3cVar.e0);
                }
                r3c r3cVar = m3cVar.w0;
                if (r3cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        hl.u1(r3cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 7:
                ((vfc) obj).M0();
                break;
            case 9:
                ((tmc) obj).invalidate();
                break;
            case 10:
                zuc zucVar = (zuc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (vucVar = zucVar.y0) != null && vucVar.f) {
                    vucVar.d = true;
                }
                zucVar.a1();
                break;
            case 11:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 12:
                syc sycVar = (syc) obj;
                if (sycVar.a.J1) {
                    hl.u1(sycVar.O);
                    break;
                }
                break;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            p0d p0dVar = wallpapersListActivity.I;
                            if (!p0dVar.f && p0dVar.s == 0) {
                                p0dVar.F(p0dVar.h, p0dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
