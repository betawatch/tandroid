// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v10 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(ayc aycVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = aycVar;
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i20 i20Var = (i20) obj2;
                i20Var.K2 = f;
                qoa titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(gl.M(-52.0f) * f2);
                backButton.setTranslationX(gl.M(-52.0f) * f2);
                r7 r7Var = i20Var.e2;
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
                i20Var.b.invalidate();
                break;
            case 1:
                cv1.Cd = f;
                cv1 cv1Var = (cv1) obj2;
                ColorMatrix colorMatrix = cv1Var.j7;
                colorMatrix.setSaturation(f);
                cv1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                ex2 ex2Var = (ex2) obj2;
                ex2Var.i0 = f;
                ex2Var.invalidate();
                break;
            case 3:
                ch4 ch4Var = (ch4) obj2;
                ch4Var.y0 = f;
                int i = ch4Var.W;
                kqb kqbVar = ch4Var.a;
                ch4Var.V.setColor(en2.f(f, pqb.v0(i, kqbVar), pqb.v0(ch4Var.e0, kqbVar)));
                fu fuVar = ch4Var.G;
                fuVar.k1();
                fuVar.invalidate();
                ((ch4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                ia8 ia8Var = ((PhotoViewer) obj2).D1;
                if (ia8Var != null) {
                    ia8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                ayc aycVar = (ayc) obj2;
                aycVar.y = f;
                aycVar.invalidate();
                break;
            default:
                o6d o6dVar = (o6d) obj2;
                o6dVar.F = f;
                n6d n6dVar = o6dVar.M;
                if (n6dVar != null) {
                    n6dVar.b(f);
                }
                o6dVar.invalidate();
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
                return Float.valueOf(cv1.Cd);
            case 2:
                return Float.valueOf(((ex2) obj2).i0);
            case 3:
                return Float.valueOf(((ch4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((ayc) obj2).y);
            default:
                return Float.valueOf(((o6d) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v10(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(o6d o6dVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = o6dVar;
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
