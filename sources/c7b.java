// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c7b extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        twc twcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((stb) obj).t0 = false;
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    hm.t1(((xvb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    hm.t1(((b0c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    hm.t1(((uec) obj).U1.getEditText());
                    break;
                }
                break;
            case 7:
                zec zecVar = (zec) obj;
                az9 az9Var = zecVar.n1;
                if (i == 0 && zecVar.A1) {
                    if (hm.L(13.0f) + zecVar.x1 + zecVar.t0 < (hm.m << 1) && az9Var.canScrollVertically(1) && (e99Var = (e99) az9Var.L(0)) != null) {
                        View view = e99Var.a;
                        if (view.getTop() > 0) {
                            az9Var.y0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                if (i == 1) {
                    hm.t1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 10:
                if (i == 1 && (twcVar = ((ytc) obj).j0) != null) {
                    twcVar.a();
                    break;
                }
                break;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    hm.t1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.z() != false) goto L59;
     */
    @Override // na9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        eoa eoaVar;
        utc utcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p7b) obj).V0();
                break;
            case 1:
                tkb tkbVar = (tkb) obj;
                fn0 fn0Var = tkbVar.Y;
                if (!tkbVar.c.canScrollVertically(-1)) {
                    eoaVar = ((e) tkbVar).simpleActionBar;
                    break;
                }
                z = true;
                fn0Var.a(z, true);
                break;
            case 2:
                stb stbVar = (stb) obj;
                stbVar.w0.j1();
                stbVar.t0 = true;
                break;
            case 5:
                q2c q2cVar = (q2c) obj;
                if (q2cVar.p0 && q2cVar.b0.M0() + 5 >= q2cVar.n0) {
                    q2cVar.M(q2cVar.e0);
                }
                u2c u2cVar = q2cVar.w0;
                if (u2cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        hm.t1(u2cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 7:
                ((zec) obj).M0();
                break;
            case 9:
                ((wlc) obj).invalidate();
                break;
            case 10:
                ytc ytcVar = (ytc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (utcVar = ytcVar.t0) != null && utcVar.f) {
                    utcVar.d = true;
                }
                ytcVar.X0();
                break;
            case 11:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 12:
                rxc rxcVar = (rxc) obj;
                if (rxcVar.a.J1) {
                    hm.t1(rxcVar.O);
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
                            izc izcVar = wallpapersListActivity.I;
                            if (!izcVar.f && izcVar.s == 0) {
                                izcVar.F(izcVar.h, izcVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
