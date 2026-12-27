// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                                    handler.post(new dwf(r9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new y15(application, r9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new y15(application, r9Var, (byte) 2));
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
                an.P3(activity);
                break;
            case 2:
                f31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                f31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                f31.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                f31.u(activity, oo6.M0(2131744419, null));
                break;
        }
    }
}
