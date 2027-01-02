// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        String str;
        int i;
        byte b = 29;
        byte b2 = 18;
        byte b3 = 7;
        byte b4 = 12;
        byte b5 = 2;
        switch (this.a) {
            case 0:
                pm.h3(new qu2((gx3) this.b, (String) this.c, tLObject, (byte) 19));
                return;
            case 1:
                xg xgVar = (xg) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                if (bvbVar != null) {
                    str = bvbVar.text;
                    i = bvbVar.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean b6 = dja.b(xfb.b, tLObject);
                int i2 = -3;
                if (str == null) {
                    if (b6) {
                        i2 = -1;
                    }
                } else if (str.equals("ACCESS_DENIED")) {
                    i2 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i2 = Math.max(0, Integer.parseInt(str.substring(str.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str.contains("TIMEOUT") || str.equals("ENGINE_SWITCHED") || str.equals("TL_VERIFICATION_ERROR")) {
                        i2 = -4;
                    }
                }
                ab4.e.postRunnable(new ce7((Object) xgVar, i2, (Object) arrayList, (byte) 25), 0L);
                return;
            case 2:
                pm.h3(new yw3((ff4) this.b, (bf) this.c, b));
                return;
            case 3:
                pm.h3(new of4((fg4) this.b, (bf) this.c, (byte) 3));
                return;
            case 4:
                pm.h3(new pf4((vf4) this.b, bvbVar, (bg4) this.c, b5));
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) this.b;
                yfe yfeVar = (yfe) this.c;
                filtersSetupActivity.getClass();
                pm.h3(new of4(filtersSetupActivity, yfeVar, b3));
                return;
            case 6:
                pm.h3(new po1((bo4) this.b, bvbVar, tLObject, (xjf) this.c, (byte) 18));
                return;
            case 7:
                pm.h3(new of4((bo4) this.b, (Pair) this.c, b2));
                return;
            case 8:
                pm.h3(new pf4((su4) this.b, tLObject, (rd7) this.c));
                return;
            case 9:
                pm.h3(new pf4(this.b, this.c, (Object) tLObject, (byte) 11));
                return;
            case 10:
                pm.h3(new x95(this.b, (Object) bvbVar, (Object) tLObject, this.c, (byte) 2));
                return;
            case 11:
                jx4 jx4Var = (jx4) this.b;
                if (Objects.equals(((ef5) jx4Var.b).e, (String) this.c)) {
                    pm.h3(new f65(jx4Var, tLObject, (byte) 9));
                    return;
                }
                return;
            case 12:
                pm.h3(new x95(this.b, (Object) bvbVar, (Object) tLObject, this.c, (byte) 5));
                return;
            case 13:
                qt5 qt5Var = (qt5) this.b;
                String str2 = (String) this.c;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (vector.objects.isEmpty()) {
                        return;
                    }
                    g8c g8cVar = (g8c) vector.objects.get(0);
                    if (g8cVar instanceof h8c) {
                        pm.h3(new pf4(qt5Var, (h8c) g8cVar, str2, b));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                bf bfVar = (bf) this.b;
                x8 x8Var = (x8) this.c;
                String str3 = LaunchActivity.I1;
                pm.h3(new x95((Object) bfVar, (Object) tLObject, (Object) x8Var, (Object) bvbVar, (byte) 9));
                return;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                dve dveVar = (dve) this.c;
                String str4 = LaunchActivity.I1;
                pm.h3(new vt5(launchActivity, tLObject, dveVar, b4));
                return;
            case 16:
                pm.h3(new x95(this.b, this.c, (Object) bvbVar, (Object) tLObject, (byte) 10));
                return;
            case 17:
                pm.h3(new vt5((m76) this.b, tLObject, (String) this.c, (byte) 14));
                return;
            case 18:
                pm.h3(new vt5((k76) this.b, tLObject, (w8d) this.c, b2));
                return;
            case 19:
                pm.h3(new x95((k76) this.b, tLObject, (HashSet) this.c, bvbVar));
                return;
            case 20:
                pj6 pj6Var = (pj6) this.b;
                Bundle bundle = (Bundle) this.c;
                if (tLObject == null || (((qgd) tLObject).type instanceof vgd)) {
                    pm.h3(new eg6(pj6Var, b5));
                    return;
                } else {
                    pm.h3(new vt5(pj6Var, bundle, tLObject, (byte) 27));
                    return;
                }
            case 21:
                pm.h3(new x95((th6) this.b, tLObject, (String) this.c, bvbVar));
                return;
            case 22:
                pm.h3(new yh6((ui6) this.b, bvbVar, (zvd) this.c, b5));
                return;
            case 23:
                pm.h3(new yh6((oj6) this.b, tLObject, (HashMap) this.c, b3));
                return;
            case 24:
                pm.h3(new x95(this.b, (Object) bvbVar, (Object) tLObject, this.c, (byte) 21));
                return;
            case 25:
                fm6 fm6Var = (fm6) this.b;
                dm6 dm6Var = (dm6) this.c;
                synchronized (fm6Var) {
                    if (tLObject instanceof Vector) {
                        fm6Var.a(((Vector) tLObject).objects);
                    } else {
                        fm6Var.k = false;
                    }
                    fm6Var.h(dm6Var);
                }
                return;
            case 26:
                ut6 ut6Var = (ut6) this.b;
                pee peeVar = (pee) this.c;
                if (bvbVar == null || !ud4.r(bvbVar.text)) {
                    return;
                }
                ut6Var.getFileRefController().u(new Object[]{peeVar}, "gif");
                return;
            case 27:
                pm.h3(new yh6((ut6) this.b, tLObject, (dsb) this.c, b4));
                return;
            case 28:
                ut6 ut6Var2 = (ut6) this.b;
                xy4 xy4Var = (xy4) this.c;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof nfb) {
                    ut6Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof mfb) {
                    mfb mfbVar = (mfb) tLObject;
                    ut6Var2.y1(mfbVar, mfbVar.hash, currentTimeMillis, false);
                }
                if (xy4Var != null) {
                    pm.h3(xy4Var);
                    return;
                }
                return;
            default:
                pm.h3(new yh6((u27) this.b, (String) this.c, tLObject, (byte) 21));
                return;
        }
    }
}
