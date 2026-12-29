// default package

import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class iqf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    public /* synthetic */ iqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wrfVar.M0.setClickable(!bool.booleanValue());
                wrfVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wrfVar.n0 = 1;
                    wrfVar.A0.setPosition(1);
                    wrfVar.A0.post(new eqf(wrfVar, b2));
                    break;
                }
                break;
            case 1:
                wrfVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                l8f[] l8fVarArr = wrfVar.C0;
                l8f l8fVar = l8fVarArr[1];
                if (l8fVar != null) {
                    wrf.r1(l8fVar, true);
                    l8fVarArr[1].B0(0);
                    l8fVarArr[1].post(new eqf(wrfVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wrfVar.L0 != floatValue) {
                    wrfVar.L0 = floatValue;
                    float v = oq1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = wrfVar.K0.getChildCount();
                        mme mmeVar = wrfVar.K0;
                        if (i >= childCount) {
                            mmeVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            wrfVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = mmeVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                wrfVar.P0((String) obj);
                break;
            default:
                k2d k2dVar = (k2d) obj;
                if (!wrfVar.isFinished) {
                    if (k2dVar != null) {
                        wrfVar.presentFragment(new gvf(k2dVar));
                        break;
                    } else {
                        nm.h3(new eqf(wrfVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
