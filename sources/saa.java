// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class saa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ saa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v0b v0bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zaa zaaVar = (zaa) obj;
                zaaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zaaVar.e.setTranslationY(((-zaaVar.d) + zaaVar.getMeasuredHeight()) - zaaVar.w);
                break;
            case 1:
                wea weaVar = (wea) obj;
                weaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                weaVar.invalidate();
                break;
            case 2:
                ((nia) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                jka jkaVar = (jka) obj;
                fla flaVar = jkaVar.b;
                flaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flaVar.i1.invalidate();
                jkaVar.invalidate();
                break;
            case 4:
                ((bw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                bqa bqaVar = (bqa) obj;
                bqaVar.X0(bqaVar.getTabProgress());
                break;
            case 6:
                ((xoa) obj).h.invalidate();
                break;
            case 7:
                fqa fqaVar = (fqa) obj;
                fqaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fqaVar.invalidate();
                break;
            case 8:
                ysa ysaVar = (ysa) obj;
                ysaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ysaVar.invalidate();
                break;
            case 9:
                gua guaVar = (gua) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                guaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (lvb.I.o()) {
                    pl.h(colorMatrix, (1.0f - guaVar.w) * (-0.3f));
                }
                guaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                d2b d2bVar = (d2b) obj;
                d2bVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2bVar.J1();
                break;
            case 11:
                ((c1b) obj).h.invalidate();
                break;
            case 12:
                w0b w0bVar = (w0b) obj;
                w0bVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w0bVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (v0bVar = w0bVar.I) != null && (z = v0bVar.l) && z) {
                    v0bVar.l = false;
                    v0bVar.b();
                }
                w0bVar.invalidate();
                break;
            case 13:
                ((k2b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 14:
                r2b r2bVar = (r2b) obj;
                r2bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r2bVar.invalidate();
                break;
            case 15:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi2 gi2Var = ((g6b) obj).c;
                gi2Var.setScaleX(floatValue3);
                gi2Var.setScaleY(floatValue3);
                break;
            case 16:
                h7b h7bVar = (h7b) obj;
                h7bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7bVar.invalidate();
                break;
            case 17:
                m8b m8bVar = (m8b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m8bVar.e.setAlpha(1.0f - floatValue4);
                ng0 ng0Var = m8bVar.b;
                ng0Var.A0.f = floatValue4;
                m8bVar.c.invalidate();
                ng0Var.invalidate();
                break;
            case 18:
                ((aab) obj).J1(valueAnimator);
                break;
            case 19:
                gab gabVar = (gab) obj;
                gabVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gabVar.a();
                break;
            case 20:
                sab sabVar = (sab) obj;
                sabVar.getClass();
                sabVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 21:
                lcb lcbVar = (lcb) obj;
                lcbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lcbVar.invalidate();
                break;
            case 22:
                il9 il9Var = (il9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) il9Var.d;
                pdb pdbVar = (pdb) arrayList.get(il9Var.c);
                pdbVar.n = floatValue5;
                pdbVar.invalidate();
                int i = il9Var.b;
                if (i != -1) {
                    pdb pdbVar2 = (pdb) arrayList.get(i);
                    pdbVar2.n = 1.0f - floatValue5;
                    pdbVar2.invalidate();
                    break;
                }
                break;
            case 23:
                peb pebVar = (peb) obj;
                pebVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pebVar.invalidate();
                pebVar.requestLayout();
                pebVar.L.requestLayout();
                break;
            case 24:
                ufb ufbVar = (ufb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ufbVar.E = floatValue6;
                u1 u1Var = ufbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(pl.T1(0.9f, 1.0f, ufbVar.E));
                u1Var.setScaleY(pl.T1(0.9f, 1.0f, ufbVar.E));
                ufbVar.b.invalidate();
                break;
            case 25:
                ggb ggbVar = (ggb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ggbVar.r = floatValue7;
                fkc fkcVar = ggbVar.y;
                if (fkcVar != null) {
                    fkcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                ggbVar.a.invalidate();
                break;
            case 26:
                ((ahb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 27:
                ((chb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                qlb qlbVar = (qlb) obj;
                qlbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qlbVar.a.invalidate();
                break;
            default:
                ytb ytbVar = (ytb) obj;
                ytbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ytbVar.C.invalidate();
                break;
        }
    }
}
