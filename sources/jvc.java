// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jvc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xwc b;

    public /* synthetic */ jvc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                xwcVar.J0.setClickable(!bool.booleanValue());
                xwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    xwcVar.k0 = 1;
                    xwcVar.x0.setPosition(1);
                    xwcVar.x0.post(new fvc(xwcVar, b2));
                    break;
                }
                break;
            case 1:
                xwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                pfc[] pfcVarArr = xwcVar.z0;
                pfc pfcVar = pfcVarArr[1];
                if (pfcVar != null) {
                    xwc.g1(pfcVar, true);
                    pfcVarArr[1].z0(0);
                    pfcVarArr[1].post(new fvc(xwcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (xwcVar.I0 != floatValue) {
                    xwcVar.I0 = floatValue;
                    float x = cq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = xwcVar.H0.getChildCount();
                        kub kubVar = xwcVar.H0;
                        if (i >= childCount) {
                            kubVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            xwcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = kubVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                xwcVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!xwcVar.isFinished) {
                    if (user != null) {
                        xwcVar.presentFragment(new j0d(user));
                        break;
                    } else {
                        ol.d3(new fvc(xwcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
