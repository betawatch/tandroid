// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q30 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(g4g g4gVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = g4gVar;
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                d40 d40Var = (d40) obj2;
                d40Var.J2 = f;
                nka titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(pm.M(-52.0f) * f2);
                backButton.setTranslationX(pm.M(-52.0f) * f2);
                t7 t7Var = d40Var.d2;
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
                d40Var.b.invalidate();
                break;
            case 1:
                ku1.Zd = f;
                ku1 ku1Var = (ku1) obj2;
                ColorMatrix colorMatrix = ku1Var.o7;
                colorMatrix.setSaturation(f);
                ku1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                ew2 ew2Var = (ew2) obj2;
                ew2Var.l0 = f;
                ew2Var.invalidate();
                break;
            case 3:
                yg4 yg4Var = (yg4) obj2;
                yg4Var.B0 = f;
                int i = yg4Var.c0;
                ave aveVar = yg4Var.a;
                yg4Var.b0.setColor(im2.f(f, eve.u0(i, aveVar), eve.u0(yg4Var.h0, aveVar)));
                pv pvVar = yg4Var.J;
                pvVar.n1();
                pvVar.invalidate();
                ((yg4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                xa8 xa8Var = ((PhotoViewer) obj2).G1;
                if (xa8Var != null) {
                    xa8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                g4g g4gVar = (g4g) obj2;
                g4gVar.H = f;
                g4gVar.invalidate();
                break;
            default:
                qcg qcgVar = (qcg) obj2;
                qcgVar.I = f;
                pcg pcgVar = qcgVar.P;
                if (pcgVar != null) {
                    pcgVar.b(f);
                }
                qcgVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((d40) obj2).J2);
            case 1:
                return Float.valueOf(ku1.Zd);
            case 2:
                return Float.valueOf(((ew2) obj2).l0);
            case 3:
                return Float.valueOf(((yg4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((g4g) obj2).H);
            default:
                return Float.valueOf(((qcg) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(qcg qcgVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = qcgVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(ku1 ku1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = ku1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q30(d40 d40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = d40Var;
    }
}
