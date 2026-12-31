// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r30 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(j4g j4gVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = j4gVar;
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                e40 e40Var = (e40) obj2;
                e40Var.J2 = f;
                kpa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(pm.M(-52.0f) * f2);
                backButton.setTranslationX(pm.M(-52.0f) * f2);
                t7 t7Var = e40Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, pm.M(pm.S1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((pm.M(-52.0f) * f2) + pm.M(pm.S1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(pm.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(pm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(pm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(pm.V1(0.0f, 1.0f, f));
                e40Var.b.invalidate();
                break;
            case 1:
                wu1.Zd = f;
                wu1 wu1Var = (wu1) obj2;
                ColorMatrix colorMatrix = wu1Var.o7;
                colorMatrix.setSaturation(f);
                wu1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                dx2 dx2Var = (dx2) obj2;
                dx2Var.l0 = f;
                dx2Var.invalidate();
                break;
            case 3:
                qi4 qi4Var = (qi4) obj2;
                qi4Var.B0 = f;
                int i = qi4Var.c0;
                wue wueVar = qi4Var.a;
                qi4Var.b0.setColor(en2.f(f, ave.u0(i, wueVar), ave.u0(qi4Var.h0, wueVar)));
                pv pvVar = qi4Var.J;
                pvVar.n1();
                pvVar.invalidate();
                ((qi4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                pd8 pd8Var = ((PhotoViewer) obj2).G1;
                if (pd8Var != null) {
                    pd8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                j4g j4gVar = (j4g) obj2;
                j4gVar.H = f;
                j4gVar.invalidate();
                break;
            default:
                ucg ucgVar = (ucg) obj2;
                ucgVar.I = f;
                tcg tcgVar = ucgVar.P;
                if (tcgVar != null) {
                    tcgVar.b(f);
                }
                ucgVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((e40) obj2).J2);
            case 1:
                return Float.valueOf(wu1.Zd);
            case 2:
                return Float.valueOf(((dx2) obj2).l0);
            case 3:
                return Float.valueOf(((qi4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((j4g) obj2).H);
            default:
                return Float.valueOf(((ucg) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(ucg ucgVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = ucgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(wu1 wu1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = wu1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(e40 e40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = e40Var;
    }
}
