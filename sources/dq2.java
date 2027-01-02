// default package

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dq2 implements oy8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oy8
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
                    throw new ut5("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new ut5(tm6.p("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new ut5(tm6.p("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new ut5(b50.i("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new ut5(b50.i("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new nn5((xi4) obj);
        }
    }
}
