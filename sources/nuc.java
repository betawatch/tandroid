// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nuc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;

    public /* synthetic */ nuc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 9;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                cwcVar.J0.setClickable(!bool.booleanValue());
                cwcVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    cwcVar.k0 = 1;
                    cwcVar.x0.setPosition(1);
                    cwcVar.x0.post(new juc(cwcVar, b2));
                    break;
                }
                break;
            case 1:
                cwcVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                tec[] tecVarArr = cwcVar.z0;
                tec tecVar = tecVarArr[1];
                if (tecVar != null) {
                    cwc.f1(tecVar, true);
                    tecVarArr[1].z0(0);
                    tecVarArr[1].post(new juc(cwcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (cwcVar.I0 != floatValue) {
                    cwcVar.I0 = floatValue;
                    float x = pp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = cwcVar.H0.getChildCount();
                        qtb qtbVar = cwcVar.H0;
                        if (i >= childCount) {
                            qtbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            cwcVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = qtbVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                cwcVar.G0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!cwcVar.isFinished) {
                    if (user != null) {
                        cwcVar.presentFragment(new nzc(user));
                        break;
                    } else {
                        gl.d3(new juc(cwcVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
