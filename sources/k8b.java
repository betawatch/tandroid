// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k8b extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        kf9 kf9Var;
        s3d s3dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((p0c) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.w1(((w2c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.w1(((c7c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    bm.w1(((rlc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                xlc xlcVar = (xlc) obj;
                tc9 tc9Var = xlcVar.j1;
                if (i == 0 && xlcVar.w1) {
                    if (bm.M(13.0f) + xlcVar.t1 + xlcVar.r0 < (bm.m << 1) && tc9Var.canScrollVertically(1) && (kf9Var = (kf9) tc9Var.M(0)) != null) {
                        View view = kf9Var.a;
                        if (view.getTop() > 0) {
                            tc9Var.B0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 1) {
                    bm.w1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 13:
                if (i == 1 && (s3dVar = ((z0d) obj).o0) != null) {
                    s3dVar.a();
                    break;
                }
                break;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    bm.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.M() != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0138, code lost:
    
        if (r4.M() != false) goto L85;
     */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yua yuaVar;
        yua yuaVar2;
        v0d v0dVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                g9b g9bVar = (g9b) obj;
                on0 on0Var = g9bVar.Y;
                if (!g9bVar.c.canScrollVertically(-1)) {
                    yuaVar = ((e) g9bVar).simpleActionBar;
                    break;
                }
                z = true;
                on0Var.a(z, true);
                break;
            case 1:
                d9b d9bVar = (d9b) obj;
                pjc pjcVar = d9bVar.a;
                if (pjcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < pjcVar.getChildCount(); i3++) {
                        if (!(pjcVar.getChildAt(i3) instanceof oo4)) {
                        }
                    }
                    break;
                }
                d9bVar.h.run();
                break;
            case 2:
                pbb pbbVar = (pbb) obj;
                if (pbbVar.v0.size() != pbbVar.w0.size() && !pbbVar.A0 && pbbVar.U.M0() > pbbVar.X.d0 - 20) {
                    pbbVar.l0();
                    break;
                }
                break;
            case 3:
                ((meb) obj).P0();
                break;
            case 4:
                nrb nrbVar = (nrb) obj;
                on0 on0Var2 = nrbVar.Y;
                if (!nrbVar.c.canScrollVertically(-1)) {
                    yuaVar2 = ((e) nrbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                on0Var2.a(z2, true);
                break;
            case 5:
                p0c p0cVar = (p0c) obj;
                p0cVar.w0.m1();
                p0cVar.t0 = true;
                break;
            case 8:
                o9c o9cVar = (o9c) obj;
                if (o9cVar.p0 && o9cVar.b0.M0() + 5 >= o9cVar.n0) {
                    o9cVar.L(o9cVar.e0);
                }
                s9c s9cVar = o9cVar.w0;
                if (s9cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.w1(s9cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((xlc) obj).G0();
                break;
            case 12:
                ((usc) obj).invalidate();
                break;
            case 13:
                z0d z0dVar = (z0d) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (v0dVar = z0dVar.y0) != null && v0dVar.f) {
                    v0dVar.d = true;
                }
                z0dVar.c1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                r4d r4dVar = (r4d) obj;
                if (r4dVar.a.J1) {
                    bm.w1(r4dVar.O);
                    break;
                }
                break;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            s6d s6dVar = wallpapersListActivity.I;
                            if (!s6dVar.f && s6dVar.s == 0) {
                                s6dVar.F(s6dVar.h, s6dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
