// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d30 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(j4d j4dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = j4dVar;
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                q30 q30Var = (q30) obj2;
                q30Var.G2 = f;
                qua titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f2);
                backButton.setTranslationX(bm.M(-52.0f) * f2);
                t7 t7Var = q30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, bm.M(bm.R1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((bm.M(-52.0f) * f2) + bm.M(bm.R1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(bm.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(bm.U1(0.6f, 1.0f, f));
                backButton.setScaleY(bm.U1(0.6f, 1.0f, f));
                backButton.setAlpha(bm.U1(0.0f, 1.0f, f));
                q30Var.b.invalidate();
                break;
            case 1:
                kw1.Nd = f;
                kw1 kw1Var = (kw1) obj2;
                ColorMatrix colorMatrix = kw1Var.j7;
                colorMatrix.setSaturation(f);
                kw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                cz2 cz2Var = (cz2) obj2;
                cz2Var.i0 = f;
                cz2Var.invalidate();
                break;
            case 3:
                rj4 rj4Var = (rj4) obj2;
                rj4Var.y0 = f;
                int i = rj4Var.W;
                iwb iwbVar = rj4Var.a;
                rj4Var.V.setColor(vo2.f(f, nwb.w0(i, iwbVar), nwb.w0(rj4Var.e0, iwbVar)));
                cv cvVar = rj4Var.G;
                cvVar.m1();
                cvVar.invalidate();
                ((rj4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                eg8 eg8Var = ((PhotoViewer) obj2).D1;
                if (eg8Var != null) {
                    eg8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                j4d j4dVar = (j4d) obj2;
                j4dVar.y = f;
                j4dVar.invalidate();
                break;
            default:
                wcd wcdVar = (wcd) obj2;
                wcdVar.F = f;
                vcd vcdVar = wcdVar.M;
                if (vcdVar != null) {
                    vcdVar.b(f);
                }
                wcdVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((q30) obj2).G2);
            case 1:
                return Float.valueOf(kw1.Nd);
            case 2:
                return Float.valueOf(((cz2) obj2).i0);
            case 3:
                return Float.valueOf(((rj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((j4d) obj2).y);
            default:
                return Float.valueOf(((wcd) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(wcd wcdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = wcdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(kw1 kw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = kw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(q30 q30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = q30Var;
    }
}
