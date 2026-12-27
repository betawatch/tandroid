// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class obb extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ obb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        zm9 zm9Var;
        wye wyeVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((atd) obj).w0 = false;
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    an.x1(((nvd) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    an.x1(((rzd) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    an.x1(((uee) obj).T1.getEditText());
                    break;
                }
                break;
            case 12:
                ffe ffeVar = (ffe) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!ffeVar.V1) {
                            pn9 pn9Var = ffeVar.m1;
                            qo9 N = pn9Var.N(0);
                            qo9 N2 = pn9Var.N(1);
                            if (N != null && N2 != null && !ffeVar.L) {
                                int top = N.a.getTop() - pn9Var.getPaddingTop();
                                int top2 = (N2.a.getTop() + ((int) pn9Var.getY())) - an.m;
                                if (top < 0 && top2 > 0) {
                                    if (top2 <= (-top)) {
                                        top = top2;
                                    }
                                    if (pn9Var.canScrollVertically(top)) {
                                        ffeVar.V1 = true;
                                        pn9Var.C0(0, top, c93.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ffeVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    ffeVar.V1 = false;
                    break;
                }
                break;
            case 13:
                lfe lfeVar = (lfe) obj;
                uca ucaVar = lfeVar.m1;
                if (i == 0 && lfeVar.z1) {
                    if (an.M(13.0f) + lfeVar.w1 + lfeVar.u0 < (an.m << 1) && ucaVar.canScrollVertically(1) && (zm9Var = (zm9) ucaVar.N(0)) != null) {
                        View view = zm9Var.a;
                        if (view.getTop() > 0) {
                            ucaVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                if (i == 1) {
                    an.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 16:
                if (i == 1 && (wyeVar = ((bwe) obj).r0) != null) {
                    wyeVar.a();
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    an.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.j0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0144, code lost:
    
        if (r4.M() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
    
        if (r4.M() != false) goto L63;
     */
    @Override // go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o3b o3bVar;
        o3b o3bVar2;
        wve wveVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hdb) obj).S1.c();
                break;
            case 1:
                xhb xhbVar = (xhb) obj;
                bp0 bp0Var = xhbVar.b0;
                if (!xhbVar.c.canScrollVertically(-1)) {
                    o3bVar = ((e) xhbVar).simpleActionBar;
                    break;
                }
                z = true;
                bp0Var.a(z, true);
                break;
            case 2:
                uhb uhbVar = (uhb) obj;
                qce qceVar = uhbVar.a;
                if (qceVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < qceVar.getChildCount(); i3++) {
                        if (!(qceVar.getChildAt(i3) instanceof ht4)) {
                        }
                    }
                    break;
                }
                uhbVar.h.run();
                break;
            case 3:
                fkb fkbVar = (fkb) obj;
                if (fkbVar.y0.size() != fkbVar.z0.size() && !fkbVar.D0 && fkbVar.X.M0() > fkbVar.a0.g0 - 20) {
                    fkbVar.s0();
                    break;
                }
                break;
            case 4:
                ((cnb) obj).Q0();
                break;
            case 5:
                zjd zjdVar = (zjd) obj;
                bp0 bp0Var2 = zjdVar.b0;
                if (!zjdVar.c.canScrollVertically(-1)) {
                    o3bVar2 = ((e) zjdVar).simpleActionBar;
                    break;
                }
                z2 = true;
                bp0Var2.a(z2, true);
                break;
            case 6:
                atd atdVar = (atd) obj;
                atdVar.z0.n1();
                atdVar.w0 = true;
                break;
            case 9:
                d2e d2eVar = (d2e) obj;
                if (d2eVar.s0 && d2eVar.e0.M0() + 5 >= d2eVar.q0) {
                    d2eVar.L(d2eVar.h0);
                }
                h2e h2eVar = d2eVar.z0;
                if (h2eVar.w0) {
                    if (i != 0 || i2 != 0) {
                        an.x1(h2eVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((wce) obj).U0();
                break;
            case 12:
                ((ffe) obj).U0();
                break;
            case 13:
                ((lfe) obj).H0();
                break;
            case 15:
                ((pne) obj).invalidate();
                break;
            case 16:
                bwe bweVar = (bwe) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (wveVar = bweVar.B0) != null && wveVar.f) {
                    wveVar.d = true;
                }
                bweVar.m1();
                break;
            case 17:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 18:
                vze vzeVar = (vze) obj;
                if (vzeVar.a.M1) {
                    an.x1(vzeVar.R);
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            u1f u1fVar = wallpapersListActivity.L;
                            if (!u1fVar.f && u1fVar.s == 0) {
                                u1fVar.F(u1fVar.h, u1fVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
