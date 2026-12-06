// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class o9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ o9(Activity activity, byte b) {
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
                    Handler handler = r9.g;
                    Method method = r9.f;
                    int i = Build.VERSION.SDK_INT;
                    if (i < 28) {
                        if (((i != 26 && i != 27) || method != null) && (r9.e != null || r9.d != null)) {
                            try {
                                Object obj2 = r9.c.get(activity);
                                if (obj2 != null && (obj = r9.b.get(activity)) != null) {
                                    Application application = activity.getApplication();
                                    q9 q9Var = new q9(activity);
                                    application.registerActivityLifecycleCallbacks(q9Var);
                                    handler.post(new xyd(q9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new dw4(application, q9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new dw4(application, q9Var, (byte) 2));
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
                int i2 = ChatActivityEnterView.W7;
                ul.M3(activity);
                break;
            case 2:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                q11.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                q11.u(activity, fg6.M0(2131744565, null));
                break;
        }
    }
}
