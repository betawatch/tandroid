// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s20 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(r1d r1dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = r1dVar;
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
                ura titleTextView = aVar.getTitleTextView();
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
                aj4 aj4Var = (aj4) obj2;
                aj4Var.y0 = f;
                int i = aj4Var.W;
                stb stbVar = aj4Var.a;
                aj4Var.V.setColor(lo2.f(f, xtb.v0(i, stbVar), xtb.v0(aj4Var.e0, stbVar)));
                ru ruVar = aj4Var.G;
                ruVar.m1();
                ruVar.invalidate();
                ((aj4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                kd8 kd8Var = ((PhotoViewer) obj2).D1;
                if (kd8Var != null) {
                    kd8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                r1d r1dVar = (r1d) obj2;
                r1dVar.y = f;
                r1dVar.invalidate();
                break;
            default:
                jad jadVar = (jad) obj2;
                jadVar.F = f;
                iad iadVar = jadVar.M;
                if (iadVar != null) {
                    iadVar.b(f);
                }
                jadVar.invalidate();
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
                return Float.valueOf(((aj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((r1d) obj2).y);
            default:
                return Float.valueOf(((jad) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(jad jadVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = jadVar;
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
