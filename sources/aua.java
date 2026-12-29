// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aua extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        quf qufVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                if (i == 0) {
                    ((ooe) obj).w0 = false;
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    nm.x1(((cre) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 12:
                if (i == 1) {
                    nm.x1(((eve) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 14:
                h2f h2fVar = (h2f) obj;
                le8 le8Var = h2fVar.F1;
                if (i == 0) {
                    h2fVar.E1 = false;
                } else if (i != 2) {
                }
                if (h2fVar.D0(false) > 0.0f && h2fVar.D0(false) < nm.M(96.0f) && le8Var.canScrollVertically(1) && h2fVar.G0()) {
                    int top = le8Var.getChildCount() <= 0 ? 0 : le8Var.getChildAt(le8Var.getChildCount() - 1).getTop() - le8Var.getPaddingTop();
                    if (top > 0) {
                        h2fVar.E1 = true;
                        le8Var.C0(0, top, null);
                        break;
                    }
                }
                break;
            case 15:
                sh9 sh9Var = ((y4f) obj).H;
                if (sh9Var != null) {
                    sh9Var.a(recyclerView, i);
                    break;
                }
                break;
            case 17:
                if (i == 1) {
                    nm.x1(((naf) obj).T1.getEditText());
                    break;
                }
                break;
            case 18:
                xaf xafVar = (xaf) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!xafVar.V1) {
                            ch9 ch9Var = xafVar.m1;
                            ci9 N = ch9Var.N(0);
                            ci9 N2 = ch9Var.N(1);
                            if (N != null && N2 != null && !xafVar.L) {
                                int top2 = N.a.getTop() - ch9Var.getPaddingTop();
                                int top3 = (N2.a.getTop() + ((int) ch9Var.getY())) - nm.m;
                                if (top2 < 0 && top3 > 0) {
                                    if (top3 <= (-top2)) {
                                        top2 = top3;
                                    }
                                    if (ch9Var.canScrollVertically(top2)) {
                                        xafVar.V1 = true;
                                        ch9Var.C0(0, top2, i63.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            xafVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    xafVar.V1 = false;
                    break;
                }
                break;
            case 19:
                cbf cbfVar = (cbf) obj;
                le8 le8Var2 = cbfVar.m1;
                if (i == 0 && cbfVar.z1) {
                    if (nm.M(13.0f) + cbfVar.w1 + cbfVar.u0 < (nm.m << 1) && le8Var2.canScrollVertically(1) && (mg9Var = (mg9) le8Var2.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > 0) {
                            le8Var2.C0(0, view.getTop(), null);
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
                if (i == 1 && (qufVar = ((wrf) obj).r0) != null) {
                    qufVar.a();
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
    @Override // sh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        gva gvaVar;
        gva gvaVar2;
        rrf rrfVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                fua fuaVar = (fua) obj;
                if (recyclerView == fuaVar.K) {
                    fuaVar.V += i2;
                }
                if (fuaVar.T == null && fuaVar.U == 0) {
                    fuaVar.C();
                    break;
                }
                break;
            case 1:
                ((r0b) obj).R1.W();
                break;
            case 2:
                a1b a1bVar = (a1b) obj;
                View view = a1bVar.k2;
                FrameLayout frameLayout = a1bVar.f2;
                ch9 ch9Var = a1bVar.m1;
                for (int childCount = ch9Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = ch9Var.getChildAt(childCount);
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
                            if (a1bVar.p2 != z3) {
                                a1bVar.p2 = z3;
                                if (z3) {
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new f18((Object) a1bVar, z3, (byte) 15)).start();
                            }
                            a1bVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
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
                        if (a1bVar.p2 != z3) {
                        }
                        a1bVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (a1bVar.p2 != z3) {
                }
                a1bVar.D1 = f <= 0.0f ? 0 : nm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 3:
                ((v4b) obj).S1.c();
                break;
            case 4:
                l9b l9bVar = (l9b) obj;
                fo0 fo0Var = l9bVar.b0;
                if (!l9bVar.c.canScrollVertically(-1)) {
                    gvaVar = ((e) l9bVar).simpleActionBar;
                    break;
                }
                z2 = true;
                fo0Var.a(z2, true);
                break;
            case 5:
                i9b i9bVar = (i9b) obj;
                l8f l8fVar = i9bVar.a;
                if (l8fVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < l8fVar.getChildCount(); i3++) {
                        if (!(l8fVar.getChildAt(i3) instanceof lp4)) {
                        }
                    }
                    break;
                }
                i9bVar.h.run();
                break;
            case 6:
                sbb sbbVar = (sbb) obj;
                if (sbbVar.y0.size() != sbbVar.z0.size() && !sbbVar.D0 && sbbVar.X.M0() > sbbVar.a0.g0 - 20) {
                    sbbVar.s0();
                    break;
                }
                break;
            case 7:
                ((meb) obj).Q0();
                break;
            case 8:
                ((ejb) obj).b.invalidate();
                break;
            case 9:
                wfe wfeVar = (wfe) obj;
                fo0 fo0Var2 = wfeVar.b0;
                if (!wfeVar.c.canScrollVertically(-1)) {
                    gvaVar2 = ((e) wfeVar).simpleActionBar;
                    break;
                }
                z = true;
                fo0Var2.a(z, true);
                break;
            case 10:
                ooe ooeVar = (ooe) obj;
                ooeVar.z0.n1();
                ooeVar.w0 = true;
                break;
            case 13:
                txe txeVar = (txe) obj;
                if (txeVar.s0 && txeVar.e0.M0() + 5 >= txeVar.q0) {
                    txeVar.L(txeVar.h0);
                }
                xxe xxeVar = txeVar.z0;
                if (xxeVar.w0) {
                    if (i != 0 || i2 != 0) {
                        nm.x1(xxeVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 14:
                h2f h2fVar = (h2f) obj;
                h2fVar.b.invalidate();
                boolean canScrollVertically = h2fVar.F1.canScrollVertically(1);
                View view2 = h2fVar.J1;
                Boolean bool = h2fVar.c2;
                if (bool == null || bool.booleanValue() != canScrollVertically) {
                    h2fVar.c2 = Boolean.valueOf(canScrollVertically);
                    view2.animate().cancel();
                    nu8.u(view2.animate().alpha(canScrollVertically ? 1.0f : 0.0f), i63.h, 320L);
                    break;
                }
                break;
            case 15:
                y4f y4fVar = (y4f) obj;
                x4f x4fVar = y4fVar.s;
                qx qxVar = y4fVar.n;
                sh9 sh9Var = y4fVar.H;
                if (sh9Var != null) {
                    sh9Var.b(qxVar, i, i2);
                }
                if (i2 > 0 && qxVar.getAdapter() == x4fVar && y4fVar.N && !x4fVar.r && !x4fVar.s) {
                    if (y4fVar.r.M0() >= ((x4fVar.x + 1) - ((x4fVar.w + 1) * 10)) - 1) {
                        y4f y4fVar2 = x4fVar.y;
                        if (y4fVar2.N && !x4fVar.r && !x4fVar.s) {
                            x4fVar.r = true;
                            c2e c2eVar = new c2e();
                            c2eVar.offset = x4fVar.n.size();
                            c2eVar.limit = 40;
                            ConnectionsManager.getInstance(y4fVar2.a).sendRequest(c2eVar, new dra(x4fVar, (byte) 16));
                            break;
                        }
                    }
                }
                break;
            case 16:
                ((r8f) obj).U0();
                break;
            case 18:
                ((xaf) obj).U0();
                break;
            case 19:
                ((cbf) obj).H0();
                break;
            case 21:
                ((pjf) obj).invalidate();
                break;
            case 22:
                wrf wrfVar = (wrf) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (rrfVar = wrfVar.B0) != null && rrfVar.f) {
                    rrfVar.d = true;
                }
                wrfVar.m1();
                break;
            case 23:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 24:
                pvf pvfVar = (pvf) obj;
                if (pvfVar.a.M1) {
                    nm.x1(pvfVar.R);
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
                            pxf pxfVar = wallpapersListActivity.L;
                            if (!pxfVar.f && pxfVar.s == 0) {
                                pxfVar.F(pxfVar.h, pxfVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
