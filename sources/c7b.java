// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c7b extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        i2d i2dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((dzb) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.w1(((k1c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.w1(((p5c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    bm.w1(((ikc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                nkc nkcVar = (nkc) obj;
                t3a t3aVar = nkcVar.j1;
                if (i == 0 && nkcVar.w1) {
                    if (bm.M(13.0f) + nkcVar.t1 + nkcVar.r0 < (bm.m << 1) && t3aVar.canScrollVertically(1) && (re9Var = (re9) t3aVar.L(0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > 0) {
                            t3aVar.A0(0, view.getTop(), null);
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
                if (i == 1 && (i2dVar = ((ozc) obj).o0) != null) {
                    i2dVar.a();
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
    @Override // yf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xta xtaVar;
        xta xtaVar2;
        kzc kzcVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                y7b y7bVar = (y7b) obj;
                nn0 nn0Var = y7bVar.Y;
                if (!y7bVar.c.canScrollVertically(-1)) {
                    xtaVar = ((e) y7bVar).simpleActionBar;
                    break;
                }
                z = true;
                nn0Var.a(z, true);
                break;
            case 1:
                v7b v7bVar = (v7b) obj;
                gic gicVar = v7bVar.a;
                if (gicVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < gicVar.getChildCount(); i3++) {
                        if (!(gicVar.getChildAt(i3) instanceof bo4)) {
                        }
                    }
                    break;
                }
                v7bVar.h.run();
                break;
            case 2:
                hab habVar = (hab) obj;
                if (habVar.v0.size() != habVar.w0.size() && !habVar.A0 && habVar.U.M0() > habVar.X.d0 - 20) {
                    habVar.k0();
                    break;
                }
                break;
            case 3:
                ((fdb) obj).P0();
                break;
            case 4:
                gqb gqbVar = (gqb) obj;
                nn0 nn0Var2 = gqbVar.Y;
                if (!gqbVar.c.canScrollVertically(-1)) {
                    xtaVar2 = ((e) gqbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                nn0Var2.a(z2, true);
                break;
            case 5:
                dzb dzbVar = (dzb) obj;
                dzbVar.w0.m1();
                dzbVar.t0 = true;
                break;
            case 8:
                b8c b8cVar = (b8c) obj;
                if (b8cVar.p0 && b8cVar.b0.M0() + 5 >= b8cVar.n0) {
                    b8cVar.L(b8cVar.e0);
                }
                f8c f8cVar = b8cVar.w0;
                if (f8cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.w1(f8cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((nkc) obj).G0();
                break;
            case 12:
                ((lrc) obj).invalidate();
                break;
            case 13:
                ozc ozcVar = (ozc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (kzcVar = ozcVar.y0) != null && kzcVar.f) {
                    kzcVar.d = true;
                }
                ozcVar.b1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                i3d i3dVar = (i3d) obj;
                if (i3dVar.a.J1) {
                    bm.w1(i3dVar.O);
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
                            j5d j5dVar = wallpapersListActivity.I;
                            if (!j5dVar.f && j5dVar.s == 0) {
                                j5dVar.F(j5dVar.h, j5dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
