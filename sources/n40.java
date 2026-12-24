// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n40 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(djd djdVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = djdVar;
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
                p5b titleTextView = aVar.getTitleTextView();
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
                yx1.Yd = f;
                yx1 yx1Var = (yx1) obj2;
                ColorMatrix colorMatrix = yx1Var.n7;
                colorMatrix.setSaturation(f);
                yx1Var.m7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                t13 t13Var = (t13) obj2;
                t13Var.l0 = f;
                t13Var.invalidate();
                break;
            case 3:
                bp4 bp4Var = (bp4) obj2;
                bp4Var.B0 = f;
                int i = bp4Var.c0;
                h8c h8cVar = bp4Var.a;
                bp4Var.b0.setColor(or2.f(f, l8c.u0(i, h8cVar), l8c.u0(bp4Var.h0, h8cVar)));
                ew ewVar = bp4Var.J;
                ewVar.n1();
                ewVar.invalidate();
                ((bp4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                fp8 fp8Var = ((PhotoViewer) obj2).G1;
                if (fp8Var != null) {
                    fp8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                djd djdVar = (djd) obj2;
                djdVar.H = f;
                djdVar.invalidate();
                break;
            default:
                urd urdVar = (urd) obj2;
                urdVar.I = f;
                trd trdVar = urdVar.P;
                if (trdVar != null) {
                    trdVar.b(f);
                }
                urdVar.invalidate();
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
                return Float.valueOf(yx1.Yd);
            case 2:
                return Float.valueOf(((t13) obj2).l0);
            case 3:
                return Float.valueOf(((bp4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((djd) obj2).H);
            default:
                return Float.valueOf(((urd) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(urd urdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = urdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(yx1 yx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = yx1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(a50 a50Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = a50Var;
    }
}
