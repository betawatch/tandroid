// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class puc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ puc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                dwcVar.J0.setClickable(!bool.booleanValue());
                dwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    dwcVar.k0 = 1;
                    dwcVar.x0.setPosition(1);
                    dwcVar.x0.post(new luc(dwcVar, b2));
                    break;
                }
                break;
            case 1:
                dwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                vec[] vecVarArr = dwcVar.z0;
                vec vecVar = vecVarArr[1];
                if (vecVar != null) {
                    dwc.g1(vecVar, true);
                    vecVarArr[1].z0(0);
                    vecVarArr[1].post(new luc(dwcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (dwcVar.I0 != floatValue) {
                    dwcVar.I0 = floatValue;
                    float x = pp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = dwcVar.H0.getChildCount();
                        stb stbVar = dwcVar.H0;
                        if (i >= childCount) {
                            stbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            dwcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = stbVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                dwcVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!dwcVar.isFinished) {
                    if (user != null) {
                        dwcVar.presentFragment(new pzc(user));
                        break;
                    } else {
                        gl.d3(new luc(dwcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
