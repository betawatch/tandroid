// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bwe implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxe b;

    public /* synthetic */ bwe(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                pxeVar.M0.setClickable(!bool.booleanValue());
                pxeVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    pxeVar.n0 = 1;
                    pxeVar.A0.setPosition(1);
                    pxeVar.A0.post(new xve(pxeVar, b2));
                    break;
                }
                break;
            case 1:
                pxeVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                cee[] ceeVarArr = pxeVar.C0;
                cee ceeVar = ceeVarArr[1];
                if (ceeVar != null) {
                    pxe.r1(ceeVar, true);
                    ceeVarArr[1].B0(0);
                    ceeVarArr[1].post(new xve(pxeVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (pxeVar.L0 != floatValue) {
                    pxeVar.L0 = floatValue;
                    float v = xr1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = pxeVar.K0.getChildCount();
                        csd csdVar = pxeVar.K0;
                        if (i >= childCount) {
                            csdVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            pxeVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = csdVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                pxeVar.P0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!pxeVar.isFinished) {
                    if (user != null) {
                        pxeVar.presentFragment(new c1f(user));
                        break;
                    } else {
                        an.h3(new xve(pxeVar, (byte) 18));
                        break;
                    }
                }
                break;
        }
    }
}
