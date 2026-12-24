// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ucd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ied b;

    public /* synthetic */ ucd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                iedVar.M0.setClickable(!bool.booleanValue());
                iedVar.N0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    iedVar.n0 = 1;
                    iedVar.A0.setPosition(1);
                    iedVar.A0.post(new pcd(iedVar, b2));
                    break;
                }
                break;
            case 1:
                iedVar.t0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                yuc[] yucVarArr = iedVar.C0;
                yuc yucVar = yucVarArr[1];
                if (yucVar != null) {
                    ied.o1(yucVar, true);
                    yucVarArr[1].B0(0);
                    yucVarArr[1].post(new pcd(iedVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (iedVar.L0 != floatValue) {
                    iedVar.L0 = floatValue;
                    float v = ds1.v(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = iedVar.K0.getChildCount();
                        z8c z8cVar = iedVar.K0;
                        if (i >= childCount) {
                            z8cVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            iedVar.K0.requestLayout();
                            break;
                        } else {
                            View childAt = z8cVar.getChildAt(i);
                            childAt.setAlpha(v);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                iedVar.P0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!iedVar.isFinished) {
                    if (user != null) {
                        iedVar.presentFragment(new thd(user));
                        break;
                    } else {
                        cn.g3(new pcd(iedVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
