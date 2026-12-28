// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hsa extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        xqf xqfVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (i == 0) {
                    ((ple) obj).w0 = false;
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    nm.x1(((boe) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 12:
                if (i == 1) {
                    nm.x1(((dse) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 14:
                yye yyeVar = (yye) obj;
                sc8 sc8Var = yyeVar.F1;
                if (i == 0) {
                    yyeVar.E1 = false;
                } else if (i != 2) {
                }
                if (yyeVar.C0(false) > 0.0f && yyeVar.C0(false) < nm.M(96.0f) && sc8Var.canScrollVertically(1) && yyeVar.F0()) {
                    yyeVar.E1 = true;
                    sc8Var.C0(0, (int) yyeVar.C0(false), null);
                    break;
                }
                break;
            case 15:
                ag9 ag9Var = ((g1f) obj).H;
                if (ag9Var != null) {
                    ag9Var.a(recyclerView, i);
                    break;
                }
                break;
            case 17:
                if (i == 1) {
                    nm.x1(((u6f) obj).T1.getEditText());
                    break;
                }
                break;
            case 18:
                e7f e7fVar = (e7f) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!e7fVar.V1) {
                            kf9 kf9Var = e7fVar.m1;
                            kg9 N = kf9Var.N(0);
                            kg9 N2 = kf9Var.N(1);
                            if (N != null && N2 != null && !e7fVar.L) {
                                int top = N.a.getTop() - kf9Var.getPaddingTop();
                                int top2 = (N2.a.getTop() + ((int) kf9Var.getY())) - nm.m;
                                if (top < 0 && top2 > 0) {
                                    if (top2 <= (-top)) {
                                        top = top2;
                                    }
                                    if (kf9Var.canScrollVertically(top)) {
                                        e7fVar.V1 = true;
                                        kf9Var.C0(0, top, h63.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            e7fVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    e7fVar.V1 = false;
                    break;
                }
                break;
            case 19:
                k7f k7fVar = (k7f) obj;
                sc8 sc8Var2 = k7fVar.m1;
                if (i == 0 && k7fVar.z1) {
                    if (nm.M(13.0f) + k7fVar.w1 + k7fVar.u0 < (nm.m << 1) && sc8Var2.canScrollVertically(1) && (ue9Var = (ue9) sc8Var2.N(0)) != null) {
                        View view = ue9Var.a;
                        if (view.getTop() > 0) {
                            sc8Var2.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                if (i == 1) {
                    nm.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 22:
                if (i == 1 && (xqfVar = ((cof) obj).r0) != null) {
                    xqfVar.a();
                    break;
                }
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    nm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.j0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x017d, code lost:
    
        if (r8.N() != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01ed, code lost:
    
        if (r8.N() != false) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0277  */
    @Override // ag9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        mta mtaVar;
        mta mtaVar2;
        xnf xnfVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                msa msaVar = (msa) obj;
                if (recyclerView == msaVar.K) {
                    msaVar.V += i2;
                }
                if (msaVar.T == null && msaVar.U == 0) {
                    msaVar.C();
                    break;
                }
                break;
            case 1:
                ((wya) obj).R1.W();
                break;
            case 2:
                gza gzaVar = (gza) obj;
                View view = gzaVar.k2;
                FrameLayout frameLayout = gzaVar.f2;
                kf9 kf9Var = gzaVar.m1;
                for (int childCount = kf9Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = kf9Var.getChildAt(childCount);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        if (U == 2) {
                            y = childAt.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (U == 1) {
                            f = childAt.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z3 = false;
                            }
                            if (gzaVar.p2 != z3) {
                                gzaVar.p2 = z3;
                                if (z3) {
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new dc8((Object) gzaVar, z3, (byte) 13)).start();
                            }
                            gzaVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (U == 0) {
                            y = childAt.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z3 = false;
                        }
                        if (gzaVar.p2 != z3) {
                        }
                        gzaVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (gzaVar.p2 != z3) {
                }
                gzaVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 3:
                ((c3b) obj).S1.c();
                break;
            case 4:
                s7b s7bVar = (s7b) obj;
                fo0 fo0Var = s7bVar.b0;
                if (!s7bVar.c.canScrollVertically(-1)) {
                    mtaVar = ((e) s7bVar).simpleActionBar;
                    break;
                }
                z2 = true;
                fo0Var.a(z2, true);
                break;
            case 5:
                p7b p7bVar = (p7b) obj;
                t4f t4fVar = p7bVar.a;
                if (t4fVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < t4fVar.getChildCount(); i3++) {
                        if (!(t4fVar.getChildAt(i3) instanceof kp4)) {
                        }
                    }
                    break;
                }
                p7bVar.h.run();
                break;
            case 6:
                z9b z9bVar = (z9b) obj;
                if (z9bVar.y0.size() != z9bVar.z0.size() && !z9bVar.D0 && z9bVar.X.M0() > z9bVar.a0.g0 - 20) {
                    z9bVar.s0();
                    break;
                }
                break;
            case 7:
                ((tcb) obj).Q0();
                break;
            case 8:
                ((jhb) obj).b.invalidate();
                break;
            case 9:
                ade adeVar = (ade) obj;
                fo0 fo0Var2 = adeVar.b0;
                if (!adeVar.c.canScrollVertically(-1)) {
                    mtaVar2 = ((e) adeVar).simpleActionBar;
                    break;
                }
                z = true;
                fo0Var2.a(z, true);
                break;
            case 10:
                ple pleVar = (ple) obj;
                pleVar.z0.n1();
                pleVar.w0 = true;
                break;
            case 13:
                que queVar = (que) obj;
                if (queVar.s0 && queVar.e0.M0() + 5 >= queVar.q0) {
                    queVar.L(queVar.h0);
                }
                uue uueVar = queVar.z0;
                if (uueVar.w0) {
                    if (i != 0 || i2 != 0) {
                        nm.x1(uueVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 14:
                yye yyeVar = (yye) obj;
                yyeVar.b.invalidate();
                boolean canScrollVertically = yyeVar.F1.canScrollVertically(1);
                View view2 = yyeVar.J1;
                Boolean bool = yyeVar.P1;
                if (bool == null || bool.booleanValue() != canScrollVertically) {
                    yyeVar.P1 = Boolean.valueOf(canScrollVertically);
                    view2.animate().cancel();
                    vs8.u(view2.animate().alpha(canScrollVertically ? 1.0f : 0.0f), h63.h, 320L);
                    break;
                }
                break;
            case 15:
                g1f g1fVar = (g1f) obj;
                f1f f1fVar = g1fVar.s;
                qx qxVar = g1fVar.n;
                ag9 ag9Var = g1fVar.H;
                if (ag9Var != null) {
                    ag9Var.b(qxVar, i, i2);
                }
                if (i2 > 0 && qxVar.getAdapter() == f1fVar && g1fVar.N && !f1fVar.r && !f1fVar.s) {
                    if (g1fVar.r.M0() >= ((f1fVar.x + 1) - ((f1fVar.w + 1) * 10)) - 1) {
                        g1f g1fVar2 = f1fVar.y;
                        if (g1fVar2.N && !f1fVar.r && !f1fVar.s) {
                            f1fVar.r = true;
                            fzd fzdVar = new fzd();
                            fzdVar.offset = f1fVar.n.size();
                            fzdVar.limit = 40;
                            ConnectionsManager.getInstance(g1fVar2.a).sendRequest(fzdVar, new kpa(f1fVar, (byte) 16));
                            break;
                        }
                    }
                }
                break;
            case 16:
                ((a5f) obj).U0();
                break;
            case 18:
                ((e7f) obj).U0();
                break;
            case 19:
                ((k7f) obj).H0();
                break;
            case 21:
                ((sff) obj).invalidate();
                break;
            case 22:
                cof cofVar = (cof) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (xnfVar = cofVar.B0) != null && xnfVar.f) {
                    xnfVar.d = true;
                }
                cofVar.m1();
                break;
            case 23:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 24:
                wrf wrfVar = (wrf) obj;
                if (wrfVar.a.M1) {
                    nm.x1(wrfVar.R);
                    break;
                }
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            ttf ttfVar = wallpapersListActivity.L;
                            if (!ttfVar.f && ttfVar.s == 0) {
                                ttfVar.F(ttfVar.h, ttfVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
