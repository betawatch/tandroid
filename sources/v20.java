// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v20 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(kyc kycVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = kycVar;
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i30 i30Var = (i30) obj2;
                i30Var.K2 = f;
                yoa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(hm.L(-52.0f) * f2);
                backButton.setTranslationX(hm.L(-52.0f) * f2);
                r7 r7Var = i30Var.e2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    r7Var.getSearchContainer().setPadding(0, 0, hm.L(hm.O1() ? 74.0f : 66.0f), 0);
                    r7Var.getSearchContainer().setTranslationX((hm.L(-52.0f) * f2) + hm.L(hm.O1() ? 74.0f : 66.0f));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(hm.L(52.0f) * f2);
                    }
                }
                backButton.setScaleX(hm.R1(0.6f, 1.0f, f));
                backButton.setScaleY(hm.R1(0.6f, 1.0f, f));
                backButton.setAlpha(hm.R1(0.0f, 1.0f, f));
                i30Var.b.invalidate();
                break;
            case 1:
                zv1.Ed = f;
                zv1 zv1Var = (zv1) obj2;
                ColorMatrix colorMatrix = zv1Var.j7;
                colorMatrix.setSaturation(f);
                zv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                by2 by2Var = (by2) obj2;
                by2Var.i0 = f;
                by2Var.invalidate();
                break;
            case 3:
                kh4 kh4Var = (kh4) obj2;
                kh4Var.y0 = f;
                int i = kh4Var.W;
                wqb wqbVar = kh4Var.a;
                kh4Var.V.setColor(co2.f(f, brb.v0(i, wqbVar), brb.v0(kh4Var.e0, wqbVar)));
                fv fvVar = kh4Var.G;
                fvVar.j1();
                fvVar.invalidate();
                ((kh4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                ta8 ta8Var = ((PhotoViewer) obj2).D1;
                if (ta8Var != null) {
                    ta8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                kyc kycVar = (kyc) obj2;
                kycVar.y = f;
                kycVar.invalidate();
                break;
            default:
                a7d a7dVar = (a7d) obj2;
                a7dVar.F = f;
                z6d z6dVar = a7dVar.M;
                if (z6dVar != null) {
                    z6dVar.b(f);
                }
                a7dVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((i30) obj2).K2);
            case 1:
                return Float.valueOf(zv1.Ed);
            case 2:
                return Float.valueOf(((by2) obj2).i0);
            case 3:
                return Float.valueOf(((kh4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((kyc) obj2).y);
            default:
                return Float.valueOf(((a7d) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(a7d a7dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = a7dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(zv1 zv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = zv1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(i30 i30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = i30Var;
    }
}
