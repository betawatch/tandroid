// default package

import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class omf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cof b;

    public /* synthetic */ omf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                cofVar.M0.setClickable(!bool.booleanValue());
                cofVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    cofVar.n0 = 1;
                    cofVar.A0.setPosition(1);
                    cofVar.A0.post(new kmf(cofVar, b2));
                    break;
                }
                break;
            case 1:
                cofVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                t4f[] t4fVarArr = cofVar.C0;
                t4f t4fVar = t4fVarArr[1];
                if (t4fVar != null) {
                    cof.r1(t4fVar, true);
                    t4fVarArr[1].B0(0);
                    t4fVarArr[1].post(new kmf(cofVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (cofVar.L0 != floatValue) {
                    cofVar.L0 = floatValue;
                    float v = mq1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = cofVar.K0.getChildCount();
                        oje ojeVar = cofVar.K0;
                        if (i >= childCount) {
                            ojeVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            cofVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = ojeVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                cofVar.P0((String) obj);
                break;
            default:
                qzc qzcVar = (qzc) obj;
                if (!cofVar.isFinished) {
                    if (qzcVar != null) {
                        cofVar.presentFragment(new nrf(qzcVar));
                        break;
                    } else {
                        nm.h3(new kmf(cofVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
