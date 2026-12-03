// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q6b extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        tzc tzcVar;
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
                    pl.v1(((syb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    pl.v1(((a3c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    pl.v1(((thc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 8:
                yhc yhcVar = (yhc) obj;
                s1a s1aVar = yhcVar.j1;
                if (i == 0 && yhcVar.w1) {
                    if (pl.M(13.0f) + yhcVar.t1 + yhcVar.r0 < (pl.m << 1) && s1aVar.canScrollVertically(1) && (wb9Var = (wb9) s1aVar.L(0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > 0) {
                            s1aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                if (i == 1) {
                    pl.v1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 11:
                if (i == 1 && (tzcVar = ((ywc) obj).o0) != null) {
                    tzcVar.a();
                    break;
                }
                break;
            case 14:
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
    @Override // fd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bra braVar;
        uwc uwcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                p7b p7bVar = (p7b) obj;
                if (p7bVar.v0.size() != p7bVar.w0.size() && !p7bVar.A0 && p7bVar.U.M0() > p7bVar.X.d0 - 20) {
                    p7bVar.k0();
                    break;
                }
                break;
            case 1:
                ((nab) obj).P0();
                break;
            case 2:
                pnb pnbVar = (pnb) obj;
                dn0 dn0Var = pnbVar.Y;
                if (!pnbVar.c.canScrollVertically(-1)) {
                    braVar = ((e) pnbVar).simpleActionBar;
                    break;
                }
                z = true;
                dn0Var.a(z, true);
                break;
            case 3:
                mwb mwbVar = (mwb) obj;
                mwbVar.w0.m1();
                mwbVar.t0 = true;
                break;
            case 6:
                n5c n5cVar = (n5c) obj;
                if (n5cVar.p0 && n5cVar.b0.M0() + 5 >= n5cVar.n0) {
                    n5cVar.K(n5cVar.e0);
                }
                r5c r5cVar = n5cVar.w0;
                if (r5cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        pl.v1(r5cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 8:
                ((yhc) obj).G0();
                break;
            case 10:
                ((voc) obj).invalidate();
                break;
            case 11:
                ywc ywcVar = (ywc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (uwcVar = ywcVar.y0) != null && uwcVar.f) {
                    uwcVar.d = true;
                }
                ywcVar.b1();
                break;
            case 12:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 13:
                s0d s0dVar = (s0d) obj;
                if (s0dVar.a.J1) {
                    pl.v1(s0dVar.O);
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
                            s2d s2dVar = wallpapersListActivity.I;
                            if (!s2dVar.f && s2dVar.s == 0) {
                                s2dVar.F(s2dVar.h, s2dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
