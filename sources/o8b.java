// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o8b extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        of9 of9Var;
        e4d e4dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((y0c) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.w1(((g3c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.w1(((l7c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    bm.w1(((amc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                gmc gmcVar = (gmc) obj;
                xc9 xc9Var = gmcVar.j1;
                if (i == 0 && gmcVar.w1) {
                    if (bm.M(13.0f) + gmcVar.t1 + gmcVar.r0 < (bm.m << 1) && xc9Var.canScrollVertically(1) && (of9Var = (of9) xc9Var.M(0)) != null) {
                        View view = of9Var.a;
                        if (view.getTop() > 0) {
                            xc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (e4dVar = ((k1d) obj).o0) != null) {
                    e4dVar.a();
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
    @Override // vg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cva cvaVar;
        cva cvaVar2;
        g1d g1dVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                k9b k9bVar = (k9b) obj;
                on0 on0Var = k9bVar.Y;
                if (!k9bVar.c.canScrollVertically(-1)) {
                    cvaVar = ((e) k9bVar).simpleActionBar;
                    break;
                }
                z = true;
                on0Var.a(z, true);
                break;
            case 1:
                h9b h9bVar = (h9b) obj;
                yjc yjcVar = h9bVar.a;
                if (yjcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < yjcVar.getChildCount(); i3++) {
                        if (!(yjcVar.getChildAt(i3) instanceof ro4)) {
                        }
                    }
                    break;
                }
                h9bVar.h.run();
                break;
            case 2:
                tbb tbbVar = (tbb) obj;
                if (tbbVar.v0.size() != tbbVar.w0.size() && !tbbVar.A0 && tbbVar.U.M0() > tbbVar.X.d0 - 20) {
                    tbbVar.l0();
                    break;
                }
                break;
            case 3:
                ((qeb) obj).P0();
                break;
            case 4:
                yrb yrbVar = (yrb) obj;
                on0 on0Var2 = yrbVar.Y;
                if (!yrbVar.c.canScrollVertically(-1)) {
                    cvaVar2 = ((e) yrbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                on0Var2.a(z2, true);
                break;
            case 5:
                y0c y0cVar = (y0c) obj;
                y0cVar.w0.m1();
                y0cVar.t0 = true;
                break;
            case 8:
                x9c x9cVar = (x9c) obj;
                if (x9cVar.p0 && x9cVar.b0.M0() + 5 >= x9cVar.n0) {
                    x9cVar.L(x9cVar.e0);
                }
                bac bacVar = x9cVar.w0;
                if (bacVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.w1(bacVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((gmc) obj).G0();
                break;
            case 12:
                ((etc) obj).invalidate();
                break;
            case 13:
                k1d k1dVar = (k1d) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (g1dVar = k1dVar.y0) != null && g1dVar.f) {
                    g1dVar.d = true;
                }
                k1dVar.c1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                d5d d5dVar = (d5d) obj;
                if (d5dVar.a.J1) {
                    bm.w1(d5dVar.O);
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
                            e7d e7dVar = wallpapersListActivity.I;
                            if (!e7dVar.f && e7dVar.s == 0) {
                                e7dVar.F(e7dVar.h, e7dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
