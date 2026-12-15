// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c30 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(c6d c6dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = c6dVar;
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
                vva titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(bm.M(-52.0f) * f2);
                backButton.setTranslationX(bm.M(-52.0f) * f2);
                t7 t7Var = p30Var.a2;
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
                p30Var.b.invalidate();
                break;
            case 1:
                gw1.Qd = f;
                gw1 gw1Var = (gw1) obj2;
                ColorMatrix colorMatrix = gw1Var.j7;
                colorMatrix.setSaturation(f);
                gw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                mz2 mz2Var = (mz2) obj2;
                mz2Var.i0 = f;
                mz2Var.invalidate();
                break;
            case 3:
                fk4 fk4Var = (fk4) obj2;
                fk4Var.y0 = f;
                int i = fk4Var.W;
                yxb yxbVar = fk4Var.a;
                fk4Var.V.setColor(hp2.f(f, cyb.u0(i, yxbVar), cyb.u0(fk4Var.e0, yxbVar)));
                cv cvVar = fk4Var.G;
                cvVar.m1();
                cvVar.invalidate();
                ((fk4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                ah8 ah8Var = ((PhotoViewer) obj2).D1;
                if (ah8Var != null) {
                    ah8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                c6d c6dVar = (c6d) obj2;
                c6dVar.E = f;
                c6dVar.invalidate();
                break;
            default:
                qed qedVar = (qed) obj2;
                qedVar.F = f;
                ped pedVar = qedVar.M;
                if (pedVar != null) {
                    pedVar.b(f);
                }
                qedVar.invalidate();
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
                return Float.valueOf(gw1.Qd);
            case 2:
                return Float.valueOf(((mz2) obj2).i0);
            case 3:
                return Float.valueOf(((fk4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((c6d) obj2).E);
            default:
                return Float.valueOf(((qed) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(qed qedVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = qedVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(gw1 gw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = gw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c30(p30 p30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = p30Var;
    }
}
