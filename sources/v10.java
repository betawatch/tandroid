// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v10 extends rn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(szc szcVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = szcVar;
    }

    @Override // rn
    public final void b(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i20 i20Var = (i20) obj2;
                i20Var.K2 = f;
                xpa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(hl.M(-52.0f) * f2);
                backButton.setTranslationX(hl.M(-52.0f) * f2);
                r7 r7Var = i20Var.e2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    r7Var.getSearchContainer().setPadding(0, 0, hl.M(hl.P1() ? 74.0f : 66.0f), 0);
                    r7Var.getSearchContainer().setTranslationX((hl.M(-52.0f) * f2) + hl.M(hl.P1() ? 74.0f : 66.0f));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(hl.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(hl.S1(0.6f, 1.0f, f));
                backButton.setScaleY(hl.S1(0.6f, 1.0f, f));
                backButton.setAlpha(hl.S1(0.0f, 1.0f, f));
                i20Var.b.invalidate();
                break;
            case 1:
                cv1.Fd = f;
                cv1 cv1Var = (cv1) obj2;
                ColorMatrix colorMatrix = cv1Var.j7;
                colorMatrix.setSaturation(f);
                cv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                gx2 gx2Var = (gx2) obj2;
                gx2Var.i0 = f;
                gx2Var.invalidate();
                break;
            case 3:
                ih4 ih4Var = (ih4) obj2;
                ih4Var.y0 = f;
                int i = ih4Var.W;
                trb trbVar = ih4Var.a;
                ih4Var.V.setColor(fn2.f(f, xrb.v0(i, trbVar), xrb.v0(ih4Var.e0, trbVar)));
                fu fuVar = ih4Var.G;
                fuVar.k1();
                fuVar.invalidate();
                ((ih4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                pb8 pb8Var = ((PhotoViewer) obj2).D1;
                if (pb8Var != null) {
                    pb8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                szc szcVar = (szc) obj2;
                szcVar.y = f;
                szcVar.invalidate();
                break;
            default:
                g8d g8dVar = (g8d) obj2;
                g8dVar.F = f;
                f8d f8dVar = g8dVar.M;
                if (f8dVar != null) {
                    f8dVar.b(f);
                }
                g8dVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((i20) obj2).K2);
            case 1:
                return Float.valueOf(cv1.Fd);
            case 2:
                return Float.valueOf(((gx2) obj2).i0);
            case 3:
                return Float.valueOf(((ih4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((szc) obj2).y);
            default:
                return Float.valueOf(((g8d) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v10(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(g8d g8dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = g8dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(cv1 cv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = cv1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(i20 i20Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = i20Var;
    }
}
