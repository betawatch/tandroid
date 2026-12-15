// default package

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt2 implements x59 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x59
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new ky5("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new ky5(go4.x("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new ky5(go4.x("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new ky5(o40.j("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new ky5(o40.j("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new ks5((gm4) obj);
        }
    }
}
