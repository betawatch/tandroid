// default package

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class m9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ m9(Activity activity, byte b) {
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
                    Handler handler = p9.g;
                    Method method = p9.f;
                    int i = Build.VERSION.SDK_INT;
                    if (i < 28) {
                        if (((i != 26 && i != 27) || method != null) && (p9.e != null || p9.d != null)) {
                            try {
                                Object obj2 = p9.c.get(activity);
                                if (obj2 != null && (obj = p9.b.get(activity)) != null) {
                                    Application application = activity.getApplication();
                                    o9 o9Var = new o9(activity);
                                    application.registerActivityLifecycleCallbacks(o9Var);
                                    handler.post(new ftd(o9Var, obj2, (byte) 1));
                                    try {
                                        if (i == 26 || i == 27) {
                                            Boolean bool = Boolean.FALSE;
                                            method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                        } else {
                                            activity.recreate();
                                        }
                                        handler.post(new ut4(application, o9Var, (byte) 2));
                                        break;
                                    } catch (Throwable th) {
                                        handler.post(new ut4(application, o9Var, (byte) 2));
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
                int i2 = ChatActivityEnterView.X7;
                gl.L3(activity);
                break;
            case 2:
                n01.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 3:
                n01.u(activity, "https://promote.telegram.org/guidelines");
                break;
            case 4:
                n01.u(activity, "https://promote.telegram.org/guidelines");
                break;
            default:
                n01.u(activity, sc6.M0(2131744615, null));
                break;
        }
    }
}
