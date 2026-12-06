// default package

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class dba implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dba(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        e1b e1bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kba kbaVar = (kba) obj;
                kbaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kbaVar.e.setTranslationY(((-kbaVar.d) + kbaVar.getMeasuredHeight()) - kbaVar.w);
                break;
            case 1:
                hfa hfaVar = (hfa) obj;
                hfaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hfaVar.invalidate();
                break;
            case 2:
                ((yia) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                uka ukaVar = (uka) obj;
                qla qlaVar = ukaVar.b;
                qlaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qlaVar.i1.invalidate();
                ukaVar.invalidate();
                break;
            case 4:
                ((fw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                oqa oqaVar = (oqa) obj;
                oqaVar.X0(oqaVar.getTabProgress());
                break;
            case 6:
                ((jpa) obj).h.invalidate();
                break;
            case 7:
                sqa sqaVar = (sqa) obj;
                sqaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sqaVar.invalidate();
                break;
            case 8:
                lta ltaVar = (lta) obj;
                ltaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ltaVar.invalidate();
                break;
            case 9:
                pua puaVar = (pua) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                puaVar.w = floatValue;
                colorMatrix.setSaturation(floatValue);
                if (svb.I.o()) {
                    ul.h(colorMatrix, (1.0f - puaVar.w) * (-0.3f));
                }
                puaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 10:
                m2b m2bVar = (m2b) obj;
                m2bVar.S2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m2bVar.J1();
                break;
            case 11:
                ((l1b) obj).h.invalidate();
                break;
            case 12:
                f1b f1bVar = (f1b) obj;
                f1bVar.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f1bVar.F = floatValue2;
                if (floatValue2 >= 0.8f && (e1bVar = f1bVar.I) != null && (z = e1bVar.l) && z) {
                    e1bVar.l = false;
                    e1bVar.b();
                }
                f1bVar.invalidate();
                break;
            case 13:
                ((t2b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 14:
                a3b a3bVar = (a3b) obj;
                a3bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a3bVar.invalidate();
                break;
            case 15:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                li2 li2Var = ((p6b) obj).c;
                li2Var.setScaleX(floatValue3);
                li2Var.setScaleY(floatValue3);
                break;
            case 16:
                q7b q7bVar = (q7b) obj;
                q7bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                break;
            case 17:
                v8b v8bVar = (v8b) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v8bVar.e.setAlpha(1.0f - floatValue4);
                sg0 sg0Var = v8bVar.b;
                sg0Var.A0.f = floatValue4;
                v8bVar.c.invalidate();
                sg0Var.invalidate();
                break;
            case 18:
                ((jab) obj).K1(valueAnimator);
                break;
            case 19:
                pab pabVar = (pab) obj;
                pabVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pabVar.a();
                break;
            case 20:
                bbb bbbVar = (bbb) obj;
                bbbVar.getClass();
                bbbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 21:
                ucb ucbVar = (ucb) obj;
                ucbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucbVar.invalidate();
                break;
            case 22:
                tl9 tl9Var = (tl9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) tl9Var.d;
                ydb ydbVar = (ydb) arrayList.get(tl9Var.c);
                ydbVar.n = floatValue5;
                ydbVar.invalidate();
                int i = tl9Var.b;
                if (i != -1) {
                    ydb ydbVar2 = (ydb) arrayList.get(i);
                    ydbVar2.n = 1.0f - floatValue5;
                    ydbVar2.invalidate();
                    break;
                }
                break;
            case 23:
                yeb yebVar = (yeb) obj;
                yebVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yebVar.invalidate();
                yebVar.requestLayout();
                yebVar.L.requestLayout();
                break;
            case 24:
                dgb dgbVar = (dgb) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dgbVar.E = floatValue6;
                u1 u1Var = dgbVar.c;
                u1Var.setAlpha(floatValue6);
                u1Var.setScaleX(ul.T1(0.9f, 1.0f, dgbVar.E));
                u1Var.setScaleY(ul.T1(0.9f, 1.0f, dgbVar.E));
                dgbVar.b.invalidate();
                break;
            case 25:
                pgb pgbVar = (pgb) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pgbVar.r = floatValue7;
                mkc mkcVar = pgbVar.y;
                if (mkcVar != null) {
                    mkcVar.a(Float.valueOf(Utilities.i(floatValue7, 1.0f, -1.0f)));
                }
                pgbVar.a.invalidate();
                break;
            case 26:
                ((jhb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 27:
                ((lhb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                ylb ylbVar = (ylb) obj;
                ylbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ylbVar.a.invalidate();
                break;
            default:
                fub fubVar = (fub) obj;
                fubVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fubVar.C.invalidate();
                break;
        }
    }
}
