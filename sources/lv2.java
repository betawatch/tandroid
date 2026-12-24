// default package

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lv2 implements ne9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ne9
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
                    throw new a56("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new a56(yz6.m("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new a56(yz6.m("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new a56(y50.i("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new a56(y50.i("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new oy5((hr4) obj);
        }
    }
}
