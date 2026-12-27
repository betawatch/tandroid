// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ncb extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ncb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        k0f k0fVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((jud) obj).w0 = false;
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    an.x1(((axd) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    an.x1(((d1e) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    an.x1(((gge) obj).T1.getEditText());
                    break;
                }
                break;
            case 12:
                sge sgeVar = (sge) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!sgeVar.V1) {
                            oo9 oo9Var = sgeVar.m1;
                            pp9 N = oo9Var.N(0);
                            pp9 N2 = oo9Var.N(1);
                            if (N != null && N2 != null && !sgeVar.L) {
                                int top = N.a.getTop() - oo9Var.getPaddingTop();
                                int top2 = (N2.a.getTop() + ((int) oo9Var.getY())) - an.m;
                                if (top < 0 && top2 > 0) {
                                    if (top2 <= (-top)) {
                                        top = top2;
                                    }
                                    if (oo9Var.canScrollVertically(top)) {
                                        sgeVar.V1 = true;
                                        oo9Var.C0(0, top, d93.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            sgeVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    sgeVar.V1 = false;
                    break;
                }
                break;
            case 13:
                xge xgeVar = (xge) obj;
                tda tdaVar = xgeVar.m1;
                if (i == 0 && xgeVar.z1) {
                    if (an.M(13.0f) + xgeVar.w1 + xgeVar.u0 < (an.m << 1) && tdaVar.canScrollVertically(1) && (yn9Var = (yn9) tdaVar.N(0)) != null) {
                        View view = yn9Var.a;
                        if (view.getTop() > 0) {
                            tdaVar.C0(0, view.getTop(), null);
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
                if (i == 1 && (k0fVar = ((pxe) obj).r0) != null) {
                    k0fVar.a();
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
    @Override // fp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        n4b n4bVar;
        n4b n4bVar2;
        kxe kxeVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((geb) obj).S1.c();
                break;
            case 1:
                wib wibVar = (wib) obj;
                bp0 bp0Var = wibVar.b0;
                if (!wibVar.c.canScrollVertically(-1)) {
                    n4bVar = ((e) wibVar).simpleActionBar;
                    break;
                }
                z = true;
                bp0Var.a(z, true);
                break;
            case 2:
                tib tibVar = (tib) obj;
                cee ceeVar = tibVar.a;
                if (ceeVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < ceeVar.getChildCount(); i3++) {
                        if (!(ceeVar.getChildAt(i3) instanceof it4)) {
                        }
                    }
                    break;
                }
                tibVar.h.run();
                break;
            case 3:
                elb elbVar = (elb) obj;
                if (elbVar.y0.size() != elbVar.z0.size() && !elbVar.D0 && elbVar.X.M0() > elbVar.a0.g0 - 20) {
                    elbVar.s0();
                    break;
                }
                break;
            case 4:
                ((bob) obj).Q0();
                break;
            case 5:
                ild ildVar = (ild) obj;
                bp0 bp0Var2 = ildVar.b0;
                if (!ildVar.c.canScrollVertically(-1)) {
                    n4bVar2 = ((e) ildVar).simpleActionBar;
                    break;
                }
                z2 = true;
                bp0Var2.a(z2, true);
                break;
            case 6:
                jud judVar = (jud) obj;
                judVar.z0.n1();
                judVar.w0 = true;
                break;
            case 9:
                q3e q3eVar = (q3e) obj;
                if (q3eVar.s0 && q3eVar.e0.M0() + 5 >= q3eVar.q0) {
                    q3eVar.L(q3eVar.h0);
                }
                u3e u3eVar = q3eVar.z0;
                if (u3eVar.w0) {
                    if (i != 0 || i2 != 0) {
                        an.x1(u3eVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((iee) obj).U0();
                break;
            case 12:
                ((sge) obj).U0();
                break;
            case 13:
                ((xge) obj).H0();
                break;
            case 15:
                ((epe) obj).invalidate();
                break;
            case 16:
                pxe pxeVar = (pxe) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (kxeVar = pxeVar.B0) != null && kxeVar.f) {
                    kxeVar.d = true;
                }
                pxeVar.m1();
                break;
            case 17:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 18:
                k1f k1fVar = (k1f) obj;
                if (k1fVar.a.M1) {
                    an.x1(k1fVar.R);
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
                            j3f j3fVar = wallpapersListActivity.L;
                            if (!j3fVar.f && j3fVar.s == 0) {
                                j3fVar.F(j3fVar.h, j3fVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
