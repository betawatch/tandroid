// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f20 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(v0d v0dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = v0dVar;
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                s20 s20Var = (s20) obj2;
                s20Var.G2 = f;
                dra titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(gl.M(-52.0f) * f2);
                backButton.setTranslationX(gl.M(-52.0f) * f2);
                r7 r7Var = s20Var.a2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    r7Var.getSearchContainer().setPadding(0, 0, gl.M(gl.P1() ? 74.0f : 66.0f), 0);
                    r7Var.getSearchContainer().setTranslationX((gl.M(-52.0f) * f2) + gl.M(gl.P1() ? 74.0f : 66.0f));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(gl.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(gl.S1(0.6f, 1.0f, f));
                backButton.setScaleY(gl.S1(0.6f, 1.0f, f));
                backButton.setAlpha(gl.S1(0.0f, 1.0f, f));
                s20Var.b.invalidate();
                break;
            case 1:
                ov1.Fd = f;
                ov1 ov1Var = (ov1) obj2;
                ColorMatrix colorMatrix = ov1Var.j7;
                colorMatrix.setSaturation(f);
                ov1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                zx2 zx2Var = (zx2) obj2;
                zx2Var.i0 = f;
                zx2Var.invalidate();
                break;
            case 3:
                gi4 gi4Var = (gi4) obj2;
                gi4Var.y0 = f;
                int i = gi4Var.W;
                ysb ysbVar = gi4Var.a;
                gi4Var.V.setColor(yn2.f(f, ctb.v0(i, ysbVar), ctb.v0(gi4Var.e0, ysbVar)));
                eu euVar = gi4Var.G;
                euVar.l1();
                euVar.invalidate();
                ((gi4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                tc8 tc8Var = ((PhotoViewer) obj2).D1;
                if (tc8Var != null) {
                    tc8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                v0d v0dVar = (v0d) obj2;
                v0dVar.y = f;
                v0dVar.invalidate();
                break;
            default:
                j9d j9dVar = (j9d) obj2;
                j9dVar.F = f;
                i9d i9dVar = j9dVar.M;
                if (i9dVar != null) {
                    i9dVar.b(f);
                }
                j9dVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((s20) obj2).G2);
            case 1:
                return Float.valueOf(ov1.Fd);
            case 2:
                return Float.valueOf(((zx2) obj2).i0);
            case 3:
                return Float.valueOf(((gi4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((v0d) obj2).y);
            default:
                return Float.valueOf(((j9d) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(j9d j9dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = j9dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(ov1 ov1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = ov1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(s20 s20Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = s20Var;
    }
}
