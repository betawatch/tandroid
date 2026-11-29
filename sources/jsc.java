// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jsc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytc b;

    public /* synthetic */ jsc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 3;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ytcVar.E0.setClickable(!bool.booleanValue());
                ytcVar.F0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    ytcVar.f0 = 1;
                    ytcVar.s0.setPosition(1);
                    ytcVar.s0.post(new gsc(ytcVar, b2));
                    break;
                }
                break;
            case 1:
                ytcVar.l0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                scc[] sccVarArr = ytcVar.u0;
                scc sccVar = sccVarArr[1];
                if (sccVar != null) {
                    ytc.c1(sccVar, true);
                    sccVarArr[1].x0(0);
                    sccVarArr[1].post(new gsc(ytcVar, b2));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (ytcVar.D0 != floatValue) {
                    ytcVar.D0 = floatValue;
                    float x = bq1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = ytcVar.C0.getChildCount();
                        qrb qrbVar = ytcVar.C0;
                        if (i >= childCount) {
                            qrbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            ytcVar.C0.requestLayout();
                            break;
                        } else {
                            View childAt = qrbVar.getChildAt(i);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                ytcVar.F0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!ytcVar.isFinished) {
                    if (user != null) {
                        ytcVar.presentFragment(new jxc(user));
                        break;
                    } else {
                        hm.c3(new gsc(ytcVar, (byte) 9));
                        break;
                    }
                }
                break;
        }
    }
}
