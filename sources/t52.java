// default package

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t52 extends da9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public t52(ktc ktcVar) {
        this.a = (byte) 1;
        this.c = ktcVar;
        this.b = false;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                o52 o52Var = chatAttachAlertPhotoLayout.F;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    int M2 = M + (r7Var != null ? gl.M(r7Var.getAlpha() * 26.0f) : 0);
                    int i2 = s12Var.t0;
                    if (((s12Var.Y3[0] - i2) - M2) + i2 < (s12Var.L2.getAlpha() * s12Var.L2.getMeasuredHeight()) + a.getCurrentActionBarHeight() && (v89Var = (v89) o52Var.L(0)) != null) {
                        View view = v89Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            o52Var.z0(0, top2 - topScrollOffset2, null);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((ktc) obj).f();
                    break;
                }
                break;
            default:
                jcb jcbVar = (jcb) obj;
                l99 l99Var = jcbVar.f;
                if (i == 1) {
                    ocb ocbVar = jcbVar.a0;
                    int i3 = ocb.X1;
                    if (ocbVar.d && jcbVar.y != null) {
                        ocbVar.G0();
                    }
                }
                if (i == 0) {
                    jcbVar.T = !l99Var.canScrollVertically(-1);
                    l99Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                jcbVar.N = z;
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                o52 o52Var = chatAttachAlertPhotoLayout.F;
                if (o52Var.getChildCount() > 0) {
                    s12Var.I1(chatAttachAlertPhotoLayout, i2);
                    if (chatAttachAlertPhotoLayout.H.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = s12Var.L1;
                        if (z != z2) {
                            this.b = z2;
                            km8.s(o52Var.getFastScroll().animate(), this.b ? 1.0f : 0.0f, 100L);
                        }
                    } else {
                        o52Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.V();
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
                jcb jcbVar = (jcb) obj;
                ocb ocbVar = jcbVar.a0;
                l99 l99Var = jcbVar.f;
                boolean canScrollVertically = l99Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    jcbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                jcbVar.e.invalidate();
                int i3 = ocb.X1;
                ocbVar.b.invalidate();
                if (jcbVar.a == 6 && l99Var.getChildCount() > 0 && RecyclerView.S(l99Var.getChildAt(0)) >= ce7.s1(ocbVar.a).O1().L.size()) {
                    ce7.s1(ocbVar.a).O1().R();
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
