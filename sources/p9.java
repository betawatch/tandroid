// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                                    handler.post(new vbe(r9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new a15(application, r9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new a15(application, r9Var, (byte) 2));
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
                float f = ChatActivityEnterView.j9;
                cm.N3(activity);
                break;
            case 2:
                l21.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                l21.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                l21.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                l21.u(activity, on6.M0(2131744490, null));
                break;
        }
    }
}
