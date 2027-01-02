// default package

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw0 b;

    public /* synthetic */ dv0(sw0 sw0Var, byte b) {
        this.a = b;
        this.b = sw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        sw0 sw0Var = this.b;
        switch (b) {
            case 0:
                wv0 wv0Var = sw0Var.c;
                if (wv0Var != null) {
                    wv0Var.h();
                }
                LaunchActivity.L();
                break;
            case 1:
                if (sw0Var.W) {
                    sw0Var.W = false;
                    wv0 wv0Var2 = sw0Var.c;
                    if (wv0Var2 != null) {
                        wv0Var2.a1(false);
                    }
                }
                sw0Var.a();
                sw0Var.R = false;
                sw0Var.T = 0L;
                sw0Var.a0 = false;
                ow0 ow0Var = sw0Var.a;
                if (ow0Var != null) {
                    ow0Var.onResume();
                    sw0Var.a.reload();
                    break;
                }
                break;
            default:
                qw0 qw0Var = sw0Var.N0;
                ds0 ds0Var = sw0Var.o0;
                ds0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", ds0Var.c());
                    if (ds0Var.c()) {
                        jSONObject.put("access_requested", ds0Var.d);
                        if (ds0Var.d) {
                            if (ds0Var.e && ds0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                sw0Var.u(qw0Var, "location_checked", jSONObject);
                break;
        }
    }
}
