// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c30 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(z3d z3dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = z3dVar;
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                p30 p30Var = (p30) obj2;
                p30Var.G2 = f;
                kua titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(am.M(-52.0f) * f2);
                backButton.setTranslationX(am.M(-52.0f) * f2);
                t7 t7Var = p30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, am.M(am.R1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((am.M(-52.0f) * f2) + am.M(am.R1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(am.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(am.U1(0.6f, 1.0f, f));
                backButton.setScaleY(am.U1(0.6f, 1.0f, f));
                backButton.setAlpha(am.U1(0.0f, 1.0f, f));
                p30Var.b.invalidate();
                break;
            case 1:
                hw1.Rd = f;
                hw1 hw1Var = (hw1) obj2;
                ColorMatrix colorMatrix = hw1Var.j7;
                colorMatrix.setSaturation(f);
                hw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                zy2 zy2Var = (zy2) obj2;
                zy2Var.i0 = f;
                zy2Var.invalidate();
                break;
            case 3:
                rj4 rj4Var = (rj4) obj2;
                rj4Var.y0 = f;
                int i = rj4Var.W;
                ewb ewbVar = rj4Var.a;
                rj4Var.V.setColor(vo2.f(f, jwb.w0(i, ewbVar), jwb.w0(rj4Var.e0, ewbVar)));
                bv bvVar = rj4Var.G;
                bvVar.m1();
                bvVar.invalidate();
                ((rj4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                wf8 wf8Var = ((PhotoViewer) obj2).D1;
                if (wf8Var != null) {
                    wf8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                z3d z3dVar = (z3d) obj2;
                z3dVar.y = f;
                z3dVar.invalidate();
                break;
            default:
                ocd ocdVar = (ocd) obj2;
                ocdVar.F = f;
                ncd ncdVar = ocdVar.M;
                if (ncdVar != null) {
                    ncdVar.b(f);
                }
                ocdVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((p30) obj2).G2);
            case 1:
                return Float.valueOf(hw1.Rd);
            case 2:
                return Float.valueOf(((zy2) obj2).i0);
            case 3:
                return Float.valueOf(((rj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((z3d) obj2).y);
            default:
                return Float.valueOf(((ocd) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(ocd ocdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = ocdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(hw1 hw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = hw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(p30 p30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = p30Var;
    }
}
