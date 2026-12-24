// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                                    handler.post(new y4e(r9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new dx4(application, r9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new dx4(application, r9Var, (byte) 2));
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
                int i2 = ChatActivityEnterView.V7;
                bm.O3(activity);
                break;
            case 2:
                s11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                s11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                s11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                s11.u(activity, wi6.M0(2131744447, null));
                break;
        }
    }
}
