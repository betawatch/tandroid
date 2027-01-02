// default package

import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class iyf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ szf b;

    public /* synthetic */ iyf(szf szfVar, byte b) {
        this.a = b;
        this.b = szfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        szf szfVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                szfVar.M0.setClickable(!bool.booleanValue());
                szfVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    szfVar.n0 = 1;
                    szfVar.A0.setPosition(1);
                    szfVar.A0.post(new eyf(szfVar, b2));
                    break;
                }
                break;
            case 1:
                szfVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                ogf[] ogfVarArr = szfVar.C0;
                ogf ogfVar = ogfVarArr[1];
                if (ogfVar != null) {
                    szf.r1(ogfVar, true);
                    ogfVarArr[1].B0(0);
                    ogfVarArr[1].post(new eyf(szfVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (szfVar.L0 != floatValue) {
                    szfVar.L0 = floatValue;
                    float v = op1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = szfVar.K0.getChildCount();
                        rve rveVar = szfVar.K0;
                        if (i >= childCount) {
                            rveVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            szfVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = rveVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                szfVar.P0((String) obj);
                break;
            default:
                w8d w8dVar = (w8d) obj;
                if (!szfVar.isFinished) {
                    if (w8dVar != null) {
                        szfVar.presentFragment(new b3g(w8dVar));
                        break;
                    } else {
                        pm.h3(new eyf(szfVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
