// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p6b extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        szc szcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((mwb) obj).t0 = false;
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ol.u1(((syb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    ol.u1(((z2c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    ol.u1(((shc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 8:
                xhc xhcVar = (xhc) obj;
                r1a r1aVar = xhcVar.j1;
                if (i == 0 && xhcVar.w1) {
                    if (ol.M(13.0f) + xhcVar.t1 + xhcVar.r0 < (ol.m << 1) && r1aVar.canScrollVertically(1) && (vb9Var = (vb9) r1aVar.L(0)) != null) {
                        View view = vb9Var.a;
                        if (view.getTop() > 0) {
                            r1aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                if (i == 1) {
                    ol.u1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 11:
                if (i == 1 && (szcVar = ((xwc) obj).o0) != null) {
                    szcVar.a();
                    break;
                }
                break;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    ol.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.N() != false) goto L59;
     */
    @Override // ed9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ara araVar;
        twc twcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                o7b o7bVar = (o7b) obj;
                if (o7bVar.v0.size() != o7bVar.w0.size() && !o7bVar.A0 && o7bVar.U.M0() > o7bVar.X.d0 - 20) {
                    o7bVar.k0();
                    break;
                }
                break;
            case 1:
                ((mab) obj).P0();
                break;
            case 2:
                onb onbVar = (onb) obj;
                cn0 cn0Var = onbVar.Y;
                if (!onbVar.c.canScrollVertically(-1)) {
                    araVar = ((e) onbVar).simpleActionBar;
                    break;
                }
                z = true;
                cn0Var.a(z, true);
                break;
            case 3:
                mwb mwbVar = (mwb) obj;
                mwbVar.w0.m1();
                mwbVar.t0 = true;
                break;
            case 6:
                m5c m5cVar = (m5c) obj;
                if (m5cVar.p0 && m5cVar.b0.M0() + 5 >= m5cVar.n0) {
                    m5cVar.K(m5cVar.e0);
                }
                q5c q5cVar = m5cVar.w0;
                if (q5cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        ol.u1(q5cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 8:
                ((xhc) obj).G0();
                break;
            case 10:
                ((uoc) obj).invalidate();
                break;
            case 11:
                xwc xwcVar = (xwc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (twcVar = xwcVar.y0) != null && twcVar.f) {
                    twcVar.d = true;
                }
                xwcVar.b1();
                break;
            case 12:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 13:
                r0d r0dVar = (r0d) obj;
                if (r0dVar.a.J1) {
                    ol.u1(r0dVar.O);
                    break;
                }
                break;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            r2d r2dVar = wallpapersListActivity.I;
                            if (!r2dVar.f && r2dVar.s == 0) {
                                r2dVar.F(r2dVar.h, r2dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
