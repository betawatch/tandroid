// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pma extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pma(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        bb9 bb9Var;
        o2g o2gVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                if (i == 0) {
                    ((kxe) obj).w0 = false;
                    break;
                }
                break;
            case 12:
                if (i == 1) {
                    pm.x1(((xz7) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 13:
                if (i == 1) {
                    pm.x1(((a4f) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 15:
                paf pafVar = (paf) obj;
                u98 u98Var = pafVar.F1;
                if (i == 0) {
                    pafVar.E1 = false;
                } else if (i != 2) {
                }
                if (pafVar.C0(false) > 0.0f && pafVar.C0(false) < pm.M(96.0f) && u98Var.canScrollVertically(1) && pafVar.F0()) {
                    int top = u98Var.getChildCount() <= 0 ? 0 : u98Var.getChildAt(u98Var.getChildCount() - 1).getTop() - u98Var.getPaddingTop();
                    if (top > 0) {
                        pafVar.E1 = true;
                        u98Var.C0(0, top, null);
                        break;
                    }
                }
                break;
            case 16:
                hc9 hc9Var = ((edf) obj).H;
                if (hc9Var != null) {
                    hc9Var.a(recyclerView, i);
                    break;
                }
                break;
            case 18:
                if (i == 1) {
                    pm.x1(((qif) obj).T1.getEditText());
                    break;
                }
                break;
            case 19:
                ajf ajfVar = (ajf) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!ajfVar.V1) {
                            rb9 rb9Var = ajfVar.m1;
                            rc9 N = rb9Var.N(0);
                            rc9 N2 = rb9Var.N(1);
                            if (N != null && N2 != null && !ajfVar.L) {
                                int top2 = N.a.getTop() - rb9Var.getPaddingTop();
                                int top3 = (N2.a.getTop() + ((int) rb9Var.getY())) - pm.m;
                                if (top2 < 0 && top3 > 0) {
                                    if (top3 <= (-top2)) {
                                        top2 = top3;
                                    }
                                    if (rb9Var.canScrollVertically(top2)) {
                                        ajfVar.V1 = true;
                                        rb9Var.C0(0, top2, t43.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ajfVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    ajfVar.V1 = false;
                    break;
                }
                break;
            case 20:
                fjf fjfVar = (fjf) obj;
                u98 u98Var2 = fjfVar.m1;
                if (i == 0 && fjfVar.z1) {
                    if (pm.M(13.0f) + fjfVar.w1 + fjfVar.u0 < (pm.m << 1) && u98Var2.canScrollVertically(1) && (bb9Var = (bb9) u98Var2.N(0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > 0) {
                            u98Var2.C0(0, view.getTop(), null);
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
                if (i == 1 && (o2gVar = ((wzf) obj).r0) != null) {
                    o2gVar.a();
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
    
        if (r8.M() != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01ed, code lost:
    
        if (r8.M() != false) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0277  */
    @Override // hc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        poa poaVar;
        poa poaVar2;
        rzf rzfVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sma) obj).z0();
                break;
            case 1:
                ona onaVar = (ona) obj;
                if (recyclerView == onaVar.K) {
                    onaVar.V += i2;
                }
                if (onaVar.T == null && onaVar.U == 0) {
                    onaVar.C();
                    break;
                }
                break;
            case 2:
                ((zta) obj).R1.W();
                break;
            case 3:
                iua iuaVar = (iua) obj;
                View view = iuaVar.k2;
                FrameLayout frameLayout = iuaVar.f2;
                rb9 rb9Var = iuaVar.m1;
                for (int childCount = rb9Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = rb9Var.getChildAt(childCount);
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
                            if (iuaVar.p2 != z3) {
                                iuaVar.p2 = z3;
                                if (z3) {
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new xw7((Object) iuaVar, z3, (byte) 15)).start();
                            }
                            iuaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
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
                        if (iuaVar.p2 != z3) {
                        }
                        iuaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (iuaVar.p2 != z3) {
                }
                iuaVar.D1 = f <= 0.0f ? 0 : pm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 4:
                ((zxa) obj).S1.c();
                break;
            case 5:
                n2b n2bVar = (n2b) obj;
                zn0 zn0Var = n2bVar.b0;
                if (!n2bVar.c.canScrollVertically(-1)) {
                    poaVar = ((e) n2bVar).simpleActionBar;
                    break;
                }
                z2 = true;
                zn0Var.a(z2, true);
                break;
            case 6:
                k2b k2bVar = (k2b) obj;
                pgf pgfVar = k2bVar.a;
                if (pgfVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < pgfVar.getChildCount(); i3++) {
                        if (!(pgfVar.getChildAt(i3) instanceof zm4)) {
                        }
                    }
                    break;
                }
                k2bVar.h.run();
                break;
            case 7:
                t4b t4bVar = (t4b) obj;
                if (t4bVar.y0.size() != t4bVar.z0.size() && !t4bVar.D0 && t4bVar.X.M0() > t4bVar.a0.g0 - 20) {
                    t4bVar.r0();
                    break;
                }
                break;
            case 8:
                ((l7b) obj).Q0();
                break;
            case 9:
                ((zbb) obj).b.invalidate();
                break;
            case 10:
                zoe zoeVar = (zoe) obj;
                zn0 zn0Var2 = zoeVar.b0;
                if (!zoeVar.c.canScrollVertically(-1)) {
                    poaVar2 = ((e) zoeVar).simpleActionBar;
                    break;
                }
                z = true;
                zn0Var2.a(z, true);
                break;
            case 11:
                kxe kxeVar = (kxe) obj;
                kxeVar.z0.n1();
                kxeVar.w0 = true;
                break;
            case 14:
                i6f i6fVar = (i6f) obj;
                if (i6fVar.s0 && i6fVar.e0.M0() + 5 >= i6fVar.q0) {
                    i6fVar.K(i6fVar.h0);
                }
                l6f l6fVar = i6fVar.z0;
                if (l6fVar.w0) {
                    if (i != 0 || i2 != 0) {
                        pm.x1(l6fVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 15:
                paf pafVar = (paf) obj;
                pafVar.b.invalidate();
                boolean canScrollVertically = pafVar.F1.canScrollVertically(1);
                View view2 = pafVar.J1;
                Boolean bool = pafVar.c2;
                if (bool == null || bool.booleanValue() != canScrollVertically) {
                    pafVar.c2 = Boolean.valueOf(canScrollVertically);
                    view2.animate().cancel();
                    qp8.u(view2.animate().alpha(canScrollVertically ? 1.0f : 0.0f), t43.h, 320L);
                    break;
                }
                break;
            case 16:
                edf edfVar = (edf) obj;
                ddf ddfVar = edfVar.s;
                mx mxVar = edfVar.n;
                hc9 hc9Var = edfVar.H;
                if (hc9Var != null) {
                    hc9Var.b(mxVar, i, i2);
                }
                if (i2 > 0 && mxVar.getAdapter() == ddfVar && edfVar.N && !ddfVar.r && !ddfVar.s) {
                    if (edfVar.r.M0() >= ((ddfVar.x + 1) - ((ddfVar.w + 1) * 10)) - 1) {
                        edf edfVar2 = ddfVar.y;
                        if (edfVar2.N && !ddfVar.r && !ddfVar.s) {
                            ddfVar.r = true;
                            dbe dbeVar = new dbe();
                            dbeVar.offset = ddfVar.n.size();
                            dbeVar.limit = 40;
                            ConnectionsManager.getInstance(edfVar2.a).sendRequest(dbeVar, new oka(ddfVar, (byte) 16));
                            break;
                        }
                    }
                }
                break;
            case 17:
                ((ugf) obj).U0();
                break;
            case 19:
                ((ajf) obj).U0();
                break;
            case 20:
                ((fjf) obj).H0();
                break;
            case 22:
                ((trf) obj).invalidate();
                break;
            case 23:
                wzf wzfVar = (wzf) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (rzfVar = wzfVar.B0) != null && rzfVar.f) {
                    rzfVar.d = true;
                }
                wzfVar.m1();
                break;
            case 24:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 25:
                m3g m3gVar = (m3g) obj;
                if (m3gVar.a.M1) {
                    pm.x1(m3gVar.R);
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
                            i5g i5gVar = wallpapersListActivity.L;
                            if (!i5gVar.f && i5gVar.s == 0) {
                                i5gVar.F(i5gVar.h, i5gVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
