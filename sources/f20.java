// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f20 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(w0d w0dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = w0dVar;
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
                era titleTextView = aVar.getTitleTextView();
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
                fi4 fi4Var = (fi4) obj2;
                fi4Var.y0 = f;
                int i = fi4Var.W;
                atb atbVar = fi4Var.a;
                fi4Var.V.setColor(yn2.f(f, etb.v0(i, atbVar), etb.v0(fi4Var.e0, atbVar)));
                eu euVar = fi4Var.G;
                euVar.l1();
                euVar.invalidate();
                ((fi4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                uc8 uc8Var = ((PhotoViewer) obj2).D1;
                if (uc8Var != null) {
                    uc8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                w0d w0dVar = (w0d) obj2;
                w0dVar.y = f;
                w0dVar.invalidate();
                break;
            default:
                k9d k9dVar = (k9d) obj2;
                k9dVar.F = f;
                j9d j9dVar = k9dVar.M;
                if (j9dVar != null) {
                    j9dVar.b(f);
                }
                k9dVar.invalidate();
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
                return Float.valueOf(((fi4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((w0d) obj2).y);
            default:
                return Float.valueOf(((k9d) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f20(k9d k9dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = k9dVar;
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
