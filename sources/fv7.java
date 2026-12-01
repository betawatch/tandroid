// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fv7 {
    public static final Logger a = Logger.getLogger(fv7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(db3.class);
        hashSet.add(sw9.class);
        hashSet.add(dg0.class);
        hashSet.add(z84.class);
        hashSet.add(ev7.class);
        hashSet.add(hz8.class);
        hashSet.add(i40.class);
        hashSet.add(a94.class);
        hashSet.add(ju3.class);
        hashSet.add(ua3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            yf3 yf3Var = (yf3) cls.getAnnotation(yf3.class);
            int[] tags = yf3Var.tags();
            int objectTypeIndication = yf3Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static dg0 a(int i, ByteBuffer byteBuffer) {
        dg0 uecVar;
        int i2 = wve.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls == null || cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            uecVar = new uec();
        } else {
            try {
                uecVar = (dg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                qmb.h(e);
                return null;
            }
        }
        uecVar.a = i2;
        int a2 = wve.a(byteBuffer.get());
        uecVar.b = a2 & nr7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = wve.a(byteBuffer.get());
            i3++;
            uecVar.b = (uecVar.b << 7) | (a2 & nr7.K1);
        }
        uecVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(uecVar.b);
        uecVar.b(slice);
        byteBuffer.position(byteBuffer.position() + uecVar.b);
        return uecVar;
    }
}
