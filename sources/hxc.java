// default package

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hxc implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wyc b;

    public /* synthetic */ hxc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                wycVar.J0.setClickable(!bool.booleanValue());
                wycVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    wycVar.k0 = 1;
                    wycVar.x0.setPosition(1);
                    wycVar.x0.post(new dxc(wycVar, (byte) 9));
                    break;
                }
                break;
            case 1:
                wycVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                mhc[] mhcVarArr = wycVar.z0;
                mhc mhcVar = mhcVarArr[1];
                if (mhcVar != null) {
                    wyc.g1(mhcVar, true);
                    mhcVarArr[1].z0(0);
                    mhcVarArr[1].post(new dxc(wycVar, (byte) 9));
                    break;
                }
                break;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (wycVar.I0 != floatValue) {
                    wycVar.I0 = floatValue;
                    float w = iq1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i = 0;
                    while (true) {
                        int childCount = wycVar.H0.getChildCount();
                        gwb gwbVar = wycVar.H0;
                        if (i >= childCount) {
                            gwbVar.setImportantForAccessibility(floatValue != 0.0f ? 4 : 0);
                            wycVar.H0.requestLayout();
                            break;
                        } else {
                            View childAt = gwbVar.getChildAt(i);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i++;
                        }
                    }
                }
                break;
            case 3:
                wycVar.H0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!wycVar.isFinished) {
                    if (user != null) {
                        wycVar.presentFragment(new e2d(user));
                        break;
                    } else {
                        ul.e3(new dxc(wycVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }
}
