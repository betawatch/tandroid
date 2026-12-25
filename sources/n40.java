// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n40 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(thd thdVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = thdVar;
    }

    @Override // tp
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                a50 a50Var = (a50) obj2;
                a50Var.J2 = f;
                q4b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(cn.M(-52.0f) * f2);
                backButton.setTranslationX(cn.M(-52.0f) * f2);
                t7 t7Var = a50Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, cn.M(cn.S1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((cn.M(-52.0f) * f2) + cn.M(cn.S1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(cn.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(cn.V1(0.6f, 1.0f, f));
                backButton.setScaleY(cn.V1(0.6f, 1.0f, f));
                backButton.setAlpha(cn.V1(0.0f, 1.0f, f));
                a50Var.b.invalidate();
                break;
            case 1:
                wx1.Yd = f;
                wx1 wx1Var = (wx1) obj2;
                ColorMatrix colorMatrix = wx1Var.n7;
                colorMatrix.setSaturation(f);
                wx1Var.m7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                r13 r13Var = (r13) obj2;
                r13Var.l0 = f;
                r13Var.invalidate();
                break;
            case 3:
                ap4 ap4Var = (ap4) obj2;
                ap4Var.B0 = f;
                int i = ap4Var.c0;
                z6c z6cVar = ap4Var.a;
                ap4Var.b0.setColor(mr2.f(f, d7c.u0(i, z6cVar), d7c.u0(ap4Var.h0, z6cVar)));
                ew ewVar = ap4Var.J;
                ewVar.n1();
                ewVar.invalidate();
                ((ap4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                fo8 fo8Var = ((PhotoViewer) obj2).G1;
                if (fo8Var != null) {
                    fo8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                thd thdVar = (thd) obj2;
                thdVar.H = f;
                thdVar.invalidate();
                break;
            default:
                lqd lqdVar = (lqd) obj2;
                lqdVar.I = f;
                kqd kqdVar = lqdVar.P;
                if (kqdVar != null) {
                    kqdVar.b(f);
                }
                lqdVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((a50) obj2).J2);
            case 1:
                return Float.valueOf(wx1.Yd);
            case 2:
                return Float.valueOf(((r13) obj2).l0);
            case 3:
                return Float.valueOf(((ap4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((thd) obj2).H);
            default:
                return Float.valueOf(((lqd) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(lqd lqdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = lqdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(wx1 wx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = wx1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(a50 a50Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = a50Var;
    }
}
