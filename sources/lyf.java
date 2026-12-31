// default package

import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lyf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wzf b;

    public /* synthetic */ lyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wzfVar.M0.setClickable(!bool.booleanValue());
                wzfVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wzfVar.n0 = 1;
                    wzfVar.A0.setPosition(1);
                    wzfVar.A0.post(new hyf(wzfVar, b2));
                    break;
                }
                break;
            case 1:
                wzfVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pgf[] pgfVarArr = wzfVar.C0;
                pgf pgfVar = pgfVarArr[1];
                if (pgfVar != null) {
                    wzf.r1(pgfVar, true);
                    pgfVarArr[1].B0(0);
                    pgfVarArr[1].post(new hyf(wzfVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wzfVar.L0 != floatValue) {
                    wzfVar.L0 = floatValue;
                    float v = vp1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = wzfVar.K0.getChildCount();
                        nve nveVar = wzfVar.K0;
                        if (i >= childCount) {
                            nveVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            wzfVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = nveVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                wzfVar.P0((String) obj);
                break;
            default:
                s8d s8dVar = (s8d) obj;
                if (!wzfVar.isFinished) {
                    if (s8dVar != null) {
                        wzfVar.presentFragment(new e3g(s8dVar));
                        break;
                    } else {
                        pm.h3(new hyf(wzfVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
