// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l40 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(k2f k2fVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = k2fVar;
    }

    @Override // rp
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                y40 y40Var = (y40) obj2;
                y40Var.J2 = f;
                i5b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(an.M(-52.0f) * f2);
                backButton.setTranslationX(an.M(-52.0f) * f2);
                t7 t7Var = y40Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, an.M(an.S1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((an.M(-52.0f) * f2) + an.M(an.S1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(an.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(an.V1(0.6f, 1.0f, f));
                backButton.setScaleY(an.V1(0.6f, 1.0f, f));
                backButton.setAlpha(an.V1(0.0f, 1.0f, f));
                y40Var.b.invalidate();
                break;
            case 1:
                rx1.Zd = f;
                rx1 rx1Var = (rx1) obj2;
                ColorMatrix colorMatrix = rx1Var.o7;
                colorMatrix.setSaturation(f);
                rx1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                l13 l13Var = (l13) obj2;
                l13Var.l0 = f;
                l13Var.invalidate();
                break;
            case 3:
                so4 so4Var = (so4) obj2;
                so4Var.B0 = f;
                int i = so4Var.c0;
                krd krdVar = so4Var.a;
                so4Var.b0.setColor(gr2.f(f, ord.u0(i, krdVar), ord.u0(so4Var.h0, krdVar)));
                cw cwVar = so4Var.J;
                cwVar.n1();
                cwVar.invalidate();
                ((so4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                bp8 bp8Var = ((PhotoViewer) obj2).G1;
                if (bp8Var != null) {
                    bp8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                k2f k2fVar = (k2f) obj2;
                k2fVar.H = f;
                k2fVar.invalidate();
                break;
            default:
                abf abfVar = (abf) obj2;
                abfVar.I = f;
                zaf zafVar = abfVar.P;
                if (zafVar != null) {
                    zafVar.b(f);
                }
                abfVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((y40) obj2).J2);
            case 1:
                return Float.valueOf(rx1.Zd);
            case 2:
                return Float.valueOf(((l13) obj2).l0);
            case 3:
                return Float.valueOf(((so4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((k2f) obj2).H);
            default:
                return Float.valueOf(((abf) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(abf abfVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = abfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(rx1 rx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = rx1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(y40 y40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = y40Var;
    }
}
