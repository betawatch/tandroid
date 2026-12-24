// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c30 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(n9d n9dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = n9dVar;
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                p30 p30Var = (p30) obj2;
                p30Var.G2 = f;
                xxa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f2);
                backButton.setTranslationX(bm.M(-52.0f) * f2);
                t7 t7Var = p30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, bm.M(bm.S1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((bm.M(-52.0f) * f2) + bm.M(bm.S1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(bm.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(bm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(bm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(bm.V1(0.0f, 1.0f, f));
                p30Var.b.invalidate();
                break;
            case 1:
                zv1.Td = f;
                zv1 zv1Var = (zv1) obj2;
                ColorMatrix colorMatrix = zv1Var.k7;
                colorMatrix.setSaturation(f);
                zv1Var.j7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                jz2 jz2Var = (jz2) obj2;
                jz2Var.i0 = f;
                jz2Var.invalidate();
                break;
            case 3:
                ck4 ck4Var = (ck4) obj2;
                ck4Var.y0 = f;
                int i = ck4Var.W;
                k0c k0cVar = ck4Var.a;
                ck4Var.V.setColor(fp2.f(f, p0c.u0(i, k0cVar), p0c.u0(ck4Var.e0, k0cVar)));
                cv cvVar = ck4Var.G;
                cvVar.n1();
                cvVar.invalidate();
                ((ck4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                si8 si8Var = ((PhotoViewer) obj2).D1;
                if (si8Var != null) {
                    si8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                n9d n9dVar = (n9d) obj2;
                n9dVar.E = f;
                n9dVar.invalidate();
                break;
            default:
                eid eidVar = (eid) obj2;
                eidVar.F = f;
                did didVar = eidVar.M;
                if (didVar != null) {
                    didVar.b(f);
                }
                eidVar.invalidate();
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
                return Float.valueOf(zv1.Td);
            case 2:
                return Float.valueOf(((jz2) obj2).i0);
            case 3:
                return Float.valueOf(((ck4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((n9d) obj2).E);
            default:
                return Float.valueOf(((eid) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(eid eidVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = eidVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(zv1 zv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = zv1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(p30 p30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = p30Var;
    }
}
