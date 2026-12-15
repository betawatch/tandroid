// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tzc implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;

    public /* synthetic */ tzc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                i1dVar.J0.setClickable(!bool.booleanValue());
                i1dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    i1dVar.k0 = 1;
                    i1dVar.x0.setPosition(1);
                    i1dVar.x0.post(new pzc(i1dVar, (byte) 9));
                    break;
                }
                break;
            case 1:
                i1dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                wjc[] wjcVarArr = i1dVar.z0;
                wjc wjcVar = wjcVarArr[1];
                if (wjcVar != null) {
                    i1d.h1(wjcVar, true);
                    wjcVarArr[1].A0(0);
                    wjcVarArr[1].post(new pzc(i1dVar, (byte) 9));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (i1dVar.I0 != floatValue) {
                    i1dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = i1dVar.H0.getChildCount();
                        qyb qybVar = i1dVar.H0;
                        if (i >= childCount) {
                            qybVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            i1dVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = qybVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                i1dVar.I0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!i1dVar.isFinished) {
                    if (user != null) {
                        i1dVar.presentFragment(new t4d(user));
                        break;
                    } else {
                        bm.f3(new pzc(i1dVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
