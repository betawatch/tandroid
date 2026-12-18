// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m30 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(ogd ogdVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = ogdVar;
    }

    @Override // to
    public final void b(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                z30 z30Var = (z30) obj2;
                z30Var.J2 = f;
                t3b titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(cm.M(-52.0f) * f2);
                backButton.setTranslationX(cm.M(-52.0f) * f2);
                t7 t7Var = z30Var.d2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, cm.M(cm.R1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((cm.M(-52.0f) * f2) + cm.M(cm.R1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(cm.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(cm.U1(0.6f, 1.0f, f));
                backButton.setScaleY(cm.U1(0.6f, 1.0f, f));
                backButton.setAlpha(cm.U1(0.0f, 1.0f, f));
                z30Var.b.invalidate();
                break;
            case 1:
                zw1.Ud = f;
                zw1 zw1Var = (zw1) obj2;
                ColorMatrix colorMatrix = zw1Var.m7;
                colorMatrix.setSaturation(f);
                zw1Var.l7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                r03 r03Var = (r03) obj2;
                r03Var.l0 = f;
                r03Var.invalidate();
                break;
            case 3:
                wn4 wn4Var = (wn4) obj2;
                wn4Var.B0 = f;
                int i = wn4Var.c0;
                f6c f6cVar = wn4Var.a;
                wn4Var.b0.setColor(lq2.f(f, j6c.u0(i, f6cVar), j6c.u0(wn4Var.h0, f6cVar)));
                ev evVar = wn4Var.J;
                evVar.m1();
                evVar.invalidate();
                ((wn4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                tn8 tn8Var = ((PhotoViewer) obj2).G1;
                if (tn8Var != null) {
                    tn8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                ogd ogdVar = (ogd) obj2;
                ogdVar.H = f;
                ogdVar.invalidate();
                break;
            default:
                fpd fpdVar = (fpd) obj2;
                fpdVar.I = f;
                epd epdVar = fpdVar.P;
                if (epdVar != null) {
                    epdVar.b(f);
                }
                fpdVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((z30) obj2).J2);
            case 1:
                return Float.valueOf(zw1.Ud);
            case 2:
                return Float.valueOf(((r03) obj2).l0);
            case 3:
                return Float.valueOf(((wn4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((ogd) obj2).H);
            default:
                return Float.valueOf(((fpd) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(fpd fpdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = fpdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(zw1 zw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = zw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(z30 z30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = z30Var;
    }
}
