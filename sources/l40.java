// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l40 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(v0f v0fVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = v0fVar;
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
                j4b titleTextView = aVar.getTitleTextView();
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
                qx1.Zd = f;
                qx1 qx1Var = (qx1) obj2;
                ColorMatrix colorMatrix = qx1Var.o7;
                colorMatrix.setSaturation(f);
                qx1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                k13 k13Var = (k13) obj2;
                k13Var.l0 = f;
                k13Var.invalidate();
                break;
            case 3:
                ro4 ro4Var = (ro4) obj2;
                ro4Var.B0 = f;
                int i = ro4Var.c0;
                bqd bqdVar = ro4Var.a;
                ro4Var.b0.setColor(fr2.f(f, fqd.u0(i, bqdVar), fqd.u0(ro4Var.h0, bqdVar)));
                cw cwVar = ro4Var.J;
                cwVar.n1();
                cwVar.invalidate();
                ((ro4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                bo8 bo8Var = ((PhotoViewer) obj2).G1;
                if (bo8Var != null) {
                    bo8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                v0f v0fVar = (v0f) obj2;
                v0fVar.H = f;
                v0fVar.invalidate();
                break;
            default:
                l9f l9fVar = (l9f) obj2;
                l9fVar.I = f;
                k9f k9fVar = l9fVar.P;
                if (k9fVar != null) {
                    k9fVar.b(f);
                }
                l9fVar.invalidate();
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
                return Float.valueOf(qx1.Zd);
            case 2:
                return Float.valueOf(((k13) obj2).l0);
            case 3:
                return Float.valueOf(((ro4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((v0f) obj2).H);
            default:
                return Float.valueOf(((l9f) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l40(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(l9f l9fVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = l9fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(qx1 qx1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = qx1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l40(y40 y40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = y40Var;
    }
}
