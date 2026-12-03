// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s20 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(q1d q1dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = q1dVar;
    }

    @Override // eo
    public final void b(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                f30 f30Var = (f30) obj2;
                f30Var.G2 = f;
                tra titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(ol.M(-52.0f) * f2);
                backButton.setTranslationX(ol.M(-52.0f) * f2);
                r7 r7Var = f30Var.a2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    r7Var.getSearchContainer().setPadding(0, 0, ol.M(ol.P1() ? 74.0f : 66.0f), 0);
                    r7Var.getSearchContainer().setTranslationX((ol.M(-52.0f) * f2) + ol.M(ol.P1() ? 74.0f : 66.0f));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(ol.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(ol.S1(0.6f, 1.0f, f));
                backButton.setScaleY(ol.S1(0.6f, 1.0f, f));
                backButton.setAlpha(ol.S1(0.0f, 1.0f, f));
                f30Var.b.invalidate();
                break;
            case 1:
                bw1.Fd = f;
                bw1 bw1Var = (bw1) obj2;
                ColorMatrix colorMatrix = bw1Var.j7;
                colorMatrix.setSaturation(f);
                bw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                sy2 sy2Var = (sy2) obj2;
                sy2Var.i0 = f;
                sy2Var.invalidate();
                break;
            case 3:
                zi4 zi4Var = (zi4) obj2;
                zi4Var.y0 = f;
                int i = zi4Var.W;
                rtb rtbVar = zi4Var.a;
                zi4Var.V.setColor(lo2.f(f, wtb.v0(i, rtbVar), wtb.v0(zi4Var.e0, rtbVar)));
                ru ruVar = zi4Var.G;
                ruVar.m1();
                ruVar.invalidate();
                ((zi4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                jd8 jd8Var = ((PhotoViewer) obj2).D1;
                if (jd8Var != null) {
                    jd8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                q1d q1dVar = (q1d) obj2;
                q1dVar.y = f;
                q1dVar.invalidate();
                break;
            default:
                iad iadVar = (iad) obj2;
                iadVar.F = f;
                had hadVar = iadVar.M;
                if (hadVar != null) {
                    hadVar.b(f);
                }
                iadVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((f30) obj2).G2);
            case 1:
                return Float.valueOf(bw1.Fd);
            case 2:
                return Float.valueOf(((sy2) obj2).i0);
            case 3:
                return Float.valueOf(((zi4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((q1d) obj2).y);
            default:
                return Float.valueOf(((iad) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(iad iadVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = iadVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(bw1 bw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = bw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(f30 f30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = f30Var;
    }
}
