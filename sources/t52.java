// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t52 extends kb9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public t52(vuc vucVar) {
        this.a = (byte) 1;
        this.c = vucVar;
        this.b = false;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                n52 n52Var = chatAttachAlertPhotoLayout.F;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (i == 0) {
                    int M = hl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    int M2 = M + (r7Var != null ? hl.M(r7Var.getAlpha() * 26.0f) : 0);
                    int i2 = s12Var.t0;
                    if (((s12Var.Y3[0] - i2) - M2) + i2 < (s12Var.L2.getAlpha() * s12Var.L2.getMeasuredHeight()) + a.getCurrentActionBarHeight() && (ba9Var = (ba9) n52Var.L(0)) != null) {
                        View view = ba9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            n52Var.z0(0, top2 - topScrollOffset2, null);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((vuc) obj).g();
                    break;
                }
                break;
            default:
                pdb pdbVar = (pdb) obj;
                ra9 ra9Var = pdbVar.f;
                if (i == 1) {
                    udb udbVar = pdbVar.a0;
                    int i3 = udb.X1;
                    if (udbVar.d && pdbVar.y != null) {
                        udbVar.G0();
                    }
                }
                if (i == 0) {
                    pdbVar.T = !ra9Var.canScrollVertically(-1);
                    ra9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                pdbVar.N = z;
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                n52 n52Var = chatAttachAlertPhotoLayout.F;
                if (n52Var.getChildCount() > 0) {
                    s12Var.I1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.H.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = s12Var.L1;
                        if (z != z2) {
                            this.b = z2;
                            tn8.s(n52Var.getFastScroll().animate(), this.b ? 1.0f : 0.0f, 100L);
                        }
                    } else {
                        n52Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.W();
                        break;
                    }
                }
                break;
            case 1:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    break;
                }
            default:
                pdb pdbVar = (pdb) obj;
                udb udbVar = pdbVar.a0;
                ra9 ra9Var = pdbVar.f;
                boolean canScrollVertically = ra9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    pdbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                pdbVar.e.invalidate();
                int i3 = udb.X1;
                udbVar.b.invalidate();
                if (pdbVar.a == 6 && ra9Var.getChildCount() > 0 && RecyclerView.S(ra9Var.getChildAt(0)) >= ef7.s1(udbVar.a).O1().L.size()) {
                    ef7.s1(udbVar.a).O1().R();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t52(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
