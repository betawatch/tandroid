// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class r8b extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        g4d g4dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((a1c) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.w1(((i3c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.w1(((n7c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    bm.w1(((dmc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                jmc jmcVar = (jmc) obj;
                zc9 zc9Var = jmcVar.j1;
                if (i == 0 && jmcVar.w1) {
                    if (bm.M(13.0f) + jmcVar.t1 + jmcVar.r0 < (bm.m << 1) && zc9Var.canScrollVertically(1) && (qf9Var = (qf9) zc9Var.M(0)) != null) {
                        View view = qf9Var.a;
                        if (view.getTop() > 0) {
                            zc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (g4dVar = ((m1d) obj).o0) != null) {
                    g4dVar.a();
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
    @Override // xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        eva evaVar;
        eva evaVar2;
        i1d i1dVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                m9b m9bVar = (m9b) obj;
                on0 on0Var = m9bVar.Y;
                if (!m9bVar.c.canScrollVertically(-1)) {
                    evaVar = ((e) m9bVar).simpleActionBar;
                    break;
                }
                z = true;
                on0Var.a(z, true);
                break;
            case 1:
                j9b j9bVar = (j9b) obj;
                akc akcVar = j9bVar.a;
                if (akcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < akcVar.getChildCount(); i3++) {
                        if (!(akcVar.getChildAt(i3) instanceof ro4)) {
                        }
                    }
                    break;
                }
                j9bVar.h.run();
                break;
            case 2:
                vbb vbbVar = (vbb) obj;
                if (vbbVar.v0.size() != vbbVar.w0.size() && !vbbVar.A0 && vbbVar.U.M0() > vbbVar.X.d0 - 20) {
                    vbbVar.l0();
                    break;
                }
                break;
            case 3:
                ((seb) obj).P0();
                break;
            case 4:
                bsb bsbVar = (bsb) obj;
                on0 on0Var2 = bsbVar.Y;
                if (!bsbVar.c.canScrollVertically(-1)) {
                    evaVar2 = ((e) bsbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                on0Var2.a(z2, true);
                break;
            case 5:
                a1c a1cVar = (a1c) obj;
                a1cVar.w0.m1();
                a1cVar.t0 = true;
                break;
            case 8:
                z9c z9cVar = (z9c) obj;
                if (z9cVar.p0 && z9cVar.b0.M0() + 5 >= z9cVar.n0) {
                    z9cVar.L(z9cVar.e0);
                }
                dac dacVar = z9cVar.w0;
                if (dacVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.w1(dacVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((jmc) obj).G0();
                break;
            case 12:
                ((gtc) obj).invalidate();
                break;
            case 13:
                m1d m1dVar = (m1d) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (i1dVar = m1dVar.y0) != null && i1dVar.f) {
                    i1dVar.d = true;
                }
                m1dVar.c1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                f5d f5dVar = (f5d) obj;
                if (f5dVar.a.J1) {
                    bm.w1(f5dVar.O);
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
                            g7d g7dVar = wallpapersListActivity.I;
                            if (!g7dVar.f && g7dVar.s == 0) {
                                g7dVar.F(g7dVar.h, g7dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
