// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n8b extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        nf9 nf9Var;
        c4d c4dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((w0c) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    bm.w1(((e3c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    bm.w1(((j7c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    bm.w1(((ylc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                emc emcVar = (emc) obj;
                wc9 wc9Var = emcVar.j1;
                if (i == 0 && emcVar.w1) {
                    if (bm.M(13.0f) + emcVar.t1 + emcVar.r0 < (bm.m << 1) && wc9Var.canScrollVertically(1) && (nf9Var = (nf9) wc9Var.M(0)) != null) {
                        View view = nf9Var.a;
                        if (view.getTop() > 0) {
                            wc9Var.B0(0, view.getTop(), null);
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
                if (i == 1 && (c4dVar = ((i1d) obj).o0) != null) {
                    c4dVar.a();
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
    @Override // ug9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bva bvaVar;
        bva bvaVar2;
        e1d e1dVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                j9b j9bVar = (j9b) obj;
                on0 on0Var = j9bVar.Y;
                if (!j9bVar.c.canScrollVertically(-1)) {
                    bvaVar = ((e) j9bVar).simpleActionBar;
                    break;
                }
                z = true;
                on0Var.a(z, true);
                break;
            case 1:
                g9b g9bVar = (g9b) obj;
                wjc wjcVar = g9bVar.a;
                if (wjcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < wjcVar.getChildCount(); i3++) {
                        if (!(wjcVar.getChildAt(i3) instanceof qo4)) {
                        }
                    }
                    break;
                }
                g9bVar.h.run();
                break;
            case 2:
                sbb sbbVar = (sbb) obj;
                if (sbbVar.v0.size() != sbbVar.w0.size() && !sbbVar.A0 && sbbVar.U.M0() > sbbVar.X.d0 - 20) {
                    sbbVar.l0();
                    break;
                }
                break;
            case 3:
                ((peb) obj).P0();
                break;
            case 4:
                urb urbVar = (urb) obj;
                on0 on0Var2 = urbVar.Y;
                if (!urbVar.c.canScrollVertically(-1)) {
                    bvaVar2 = ((e) urbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                on0Var2.a(z2, true);
                break;
            case 5:
                w0c w0cVar = (w0c) obj;
                w0cVar.w0.m1();
                w0cVar.t0 = true;
                break;
            case 8:
                v9c v9cVar = (v9c) obj;
                if (v9cVar.p0 && v9cVar.b0.M0() + 5 >= v9cVar.n0) {
                    v9cVar.L(v9cVar.e0);
                }
                z9c z9cVar = v9cVar.w0;
                if (z9cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        bm.w1(z9cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((emc) obj).G0();
                break;
            case 12:
                ((ctc) obj).invalidate();
                break;
            case 13:
                i1d i1dVar = (i1d) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (e1dVar = i1dVar.y0) != null && e1dVar.f) {
                    e1dVar.d = true;
                }
                i1dVar.c1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                b5d b5dVar = (b5d) obj;
                if (b5dVar.a.J1) {
                    bm.w1(b5dVar.O);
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
                            c7d c7dVar = wallpapersListActivity.I;
                            if (!c7dVar.f && c7dVar.s == 0) {
                                c7dVar.F(c7dVar.h, c7dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
