// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class p9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ p9(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        byte b = this.a;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    Handler handler = s9.g;
                    Method method = s9.f;
                    int i = Build.VERSION.SDK_INT;
                    if (i < 28) {
                        if (((i != 26 && i != 27) || method != null) && (s9.e != null || s9.d != null)) {
                            try {
                                Object obj2 = s9.c.get(activity);
                                if (obj2 != null && (obj = s9.b.get(activity)) != null) {
                                    Application application = activity.getApplication();
                                    r9 r9Var = new r9(activity);
                                    application.registerActivityLifecycleCallbacks(r9Var);
                                    handler.post(new mee(r9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new f25(application, r9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new f25(application, r9Var, (byte) 2));
                                        throw th;
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        activity.recreate();
                        break;
                    } else {
                        activity.recreate();
                        break;
                    }
                }
                break;
            case 1:
                float f = ChatActivityEnterView.s9;
                cn.O3(activity);
                break;
            case 2:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                m31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                m31.u(activity, xo6.M0(2131744416, null));
                break;
        }
    }
}
