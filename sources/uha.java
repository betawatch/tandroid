// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uha extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        k79 k79Var;
        l2g l2gVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                if (i == 0) {
                    ((oxe) obj).w0 = false;
                    break;
                }
                break;
            case 12:
                if (i == 1) {
                    pm.x1(((hx7) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 13:
                if (i == 1) {
                    pm.x1(((e4f) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 15:
                qaf qafVar = (qaf) obj;
                b78 b78Var = qafVar.F1;
                if (i == 0) {
                    qafVar.E1 = false;
                } else if (i != 2) {
                }
                if (qafVar.D0(false) > 0.0f && qafVar.D0(false) < pm.M(96.0f) && b78Var.canScrollVertically(1) && qafVar.G0()) {
                    int top = b78Var.getChildCount() <= 0 ? 0 : b78Var.getChildAt(b78Var.getChildCount() - 1).getTop() - b78Var.getPaddingTop();
                    if (top > 0) {
                        qafVar.E1 = true;
                        b78Var.C0(0, top, null);
                        break;
                    }
                }
                break;
            case 16:
                p89 p89Var = ((ddf) obj).H;
                if (p89Var != null) {
                    p89Var.a(recyclerView, i);
                    break;
                }
                break;
            case 18:
                if (i == 1) {
                    pm.x1(((pif) obj).T1.getEditText());
                    break;
                }
                break;
            case 19:
                zif zifVar = (zif) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!zifVar.V1) {
                            a89 a89Var = zifVar.m1;
                            z89 N = a89Var.N(0);
                            z89 N2 = a89Var.N(1);
                            if (N != null && N2 != null && !zifVar.L) {
                                int top2 = N.a.getTop() - a89Var.getPaddingTop();
                                int top3 = (N2.a.getTop() + ((int) a89Var.getY())) - pm.m;
                                if (top2 < 0 && top3 > 0) {
                                    if (top3 <= (-top2)) {
                                        top2 = top3;
                                    }
                                    if (a89Var.canScrollVertically(top2)) {
                                        zifVar.V1 = true;
                                        a89Var.C0(0, top2, q33.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            zifVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    zifVar.V1 = false;
                    break;
                }
                break;
            case 20:
                ejf ejfVar = (ejf) obj;
                b78 b78Var2 = ejfVar.m1;
                if (i == 0 && ejfVar.z1) {
                    if (pm.M(13.0f) + ejfVar.w1 + ejfVar.u0 < (pm.m << 1) && b78Var2.canScrollVertically(1) && (k79Var = (k79) b78Var2.N(0)) != null) {
                        View view = k79Var.a;
                        if (view.getTop() > 0) {
                            b78Var2.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                if (i == 1) {
                    pm.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 23:
                if (i == 1 && (l2gVar = ((szf) obj).r0) != null) {
                    l2gVar.a();
                    break;
                }
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    pm.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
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
    @Override // p89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        sja sjaVar;
        sja sjaVar2;
        nzf nzfVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wha) obj).A0();
                break;
            case 1:
                ria riaVar = (ria) obj;
                if (recyclerView == riaVar.K) {
                    riaVar.V += i2;
                }
                if (riaVar.T == null && riaVar.U == 0) {
                    riaVar.C();
                    break;
                }
                break;
            case 2:
                ((dpa) obj).R1.W();
                break;
            case 3:
                mpa mpaVar = (mpa) obj;
                View view = mpaVar.k2;
                FrameLayout frameLayout = mpaVar.f2;
                a89 a89Var = mpaVar.m1;
                for (int childCount = a89Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = a89Var.getChildAt(childCount);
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
                            if (mpaVar.p2 != z3) {
                                mpaVar.p2 = z3;
                                if (z3) {
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new hu7((Object) mpaVar, z3, (byte) 15)).start();
                            }
                            mpaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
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
                        if (mpaVar.p2 != z3) {
                        }
                        mpaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (mpaVar.p2 != z3) {
                }
                mpaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 4:
                ((bta) obj).S1.c();
                break;
            case 5:
                oxa oxaVar = (oxa) obj;
                wn0 wn0Var = oxaVar.b0;
                if (!oxaVar.c.canScrollVertically(-1)) {
                    sjaVar = ((e) oxaVar).simpleActionBar;
                    break;
                }
                z2 = true;
                wn0Var.a(z2, true);
                break;
            case 6:
                lxa lxaVar = (lxa) obj;
                ogf ogfVar = lxaVar.a;
                if (ogfVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < ogfVar.getChildCount(); i3++) {
                        if (!(ogfVar.getChildAt(i3) instanceof fl4)) {
                        }
                    }
                    break;
                }
                lxaVar.h.run();
                break;
            case 7:
                tza tzaVar = (tza) obj;
                if (tzaVar.y0.size() != tzaVar.z0.size() && !tzaVar.D0 && tzaVar.X.M0() > tzaVar.a0.g0 - 20) {
                    tzaVar.s0();
                    break;
                }
                break;
            case 8:
                ((i2b) obj).Q0();
                break;
            case 9:
                ((q6b) obj).b.invalidate();
                break;
            case 10:
                epe epeVar = (epe) obj;
                wn0 wn0Var2 = epeVar.b0;
                if (!epeVar.c.canScrollVertically(-1)) {
                    sjaVar2 = ((e) epeVar).simpleActionBar;
                    break;
                }
                z = true;
                wn0Var2.a(z, true);
                break;
            case 11:
                oxe oxeVar = (oxe) obj;
                oxeVar.z0.n1();
                oxeVar.w0 = true;
                break;
            case 14:
                k6f k6fVar = (k6f) obj;
                if (k6fVar.s0 && k6fVar.e0.M0() + 5 >= k6fVar.q0) {
                    k6fVar.L(k6fVar.h0);
                }
                n6f n6fVar = k6fVar.z0;
                if (n6fVar.w0) {
                    if (i != 0 || i2 != 0) {
                        pm.x1(n6fVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 15:
                qaf qafVar = (qaf) obj;
                qafVar.b.invalidate();
                boolean canScrollVertically = qafVar.F1.canScrollVertically(1);
                View view2 = qafVar.J1;
                Boolean bool = qafVar.c2;
                if (bool == null || bool.booleanValue() != canScrollVertically) {
                    qafVar.c2 = Boolean.valueOf(canScrollVertically);
                    view2.animate().cancel();
                    qm8.u(view2.animate().alpha(canScrollVertically ? 1.0f : 0.0f), q33.h, 320L);
                    break;
                }
                break;
            case 16:
                ddf ddfVar = (ddf) obj;
                cdf cdfVar = ddfVar.s;
                mx mxVar = ddfVar.n;
                p89 p89Var = ddfVar.H;
                if (p89Var != null) {
                    p89Var.b(mxVar, i, i2);
                }
                if (i2 > 0 && mxVar.getAdapter() == cdfVar && ddfVar.N && !cdfVar.r && !cdfVar.s) {
                    if (ddfVar.r.M0() >= ((cdfVar.x + 1) - ((cdfVar.w + 1) * 10)) - 1) {
                        ddf ddfVar2 = cdfVar.y;
                        if (ddfVar2.N && !cdfVar.r && !cdfVar.s) {
                            cdfVar.r = true;
                            ibe ibeVar = new ibe();
                            ibeVar.offset = cdfVar.n.size();
                            ibeVar.limit = 40;
                            ConnectionsManager.getInstance(ddfVar2.a).sendRequest(ibeVar, new xfa(cdfVar, (byte) 16));
                            break;
                        }
                    }
                }
                break;
            case 17:
                ((tgf) obj).U0();
                break;
            case 19:
                ((zif) obj).U0();
                break;
            case 20:
                ((ejf) obj).H0();
                break;
            case 22:
                ((rrf) obj).invalidate();
                break;
            case 23:
                szf szfVar = (szf) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (nzfVar = szfVar.B0) != null && nzfVar.f) {
                    nzfVar.d = true;
                }
                szfVar.m1();
                break;
            case 24:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 25:
                j3g j3gVar = (j3g) obj;
                if (j3gVar.a.M1) {
                    pm.x1(j3gVar.R);
                    break;
                }
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            d5g d5gVar = wallpapersListActivity.L;
                            if (!d5gVar.f && d5gVar.s == 0) {
                                d5gVar.F(d5gVar.h, d5gVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
