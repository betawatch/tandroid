// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rxc implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    public /* synthetic */ rxc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                hzcVar.J0.setClickable(!bool.booleanValue());
                hzcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    hzcVar.k0 = 1;
                    hzcVar.x0.setPosition(1);
                    hzcVar.x0.post(new nxc(hzcVar, b2));
                    break;
                }
                break;
            case 1:
                hzcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                whc[] whcVarArr = hzcVar.z0;
                whc whcVar = whcVarArr[1];
                if (whcVar != null) {
                    hzc.h1(whcVar, true);
                    whcVarArr[1].z0(0);
                    whcVarArr[1].post(new nxc(hzcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (hzcVar.I0 != floatValue) {
                    hzcVar.I0 = floatValue;
                    float w = kq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = hzcVar.H0.getChildCount();
                        xwb xwbVar = hzcVar.H0;
                        if (i >= childCount) {
                            xwbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            hzcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = xwbVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                hzcVar.I0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!hzcVar.isFinished) {
                    if (user != null) {
                        hzcVar.presentFragment(new p2d(user));
                        break;
                    } else {
                        am.f3(new nxc(hzcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
