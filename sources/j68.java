// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class j68 {
    public static final Logger a = Logger.getLogger(j68.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(ef3.class);
        hashSet.add(z8a.class);
        hashSet.add(ni0.class);
        hashSet.add(df4.class);
        hashSet.add(i68.class);
        hashSet.add(fb9.class);
        hashSet.add(s60.class);
        hashSet.add(ef4.class);
        hashSet.add(uz3.class);
        hashSet.add(ve3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            fl3 fl3Var = (fl3) cls.getAnnotation(fl3.class);
            int[] tags = fl3Var.tags();
            int objectTypeIndication = fl3Var.objectTypeIndication();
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

    public static ni0 a(int i, ByteBuffer byteBuffer) {
        ni0 qtcVar;
        int i2 = ldf.i(byteBuffer);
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
            qtcVar = new qtc();
        } else {
            try {
                qtcVar = (ni0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                qac.k(e);
                return null;
            }
        }
        qtcVar.a = i2;
        int a2 = ldf.a(byteBuffer.get());
        qtcVar.b = a2 & v28.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = ldf.a(byteBuffer.get());
            i3++;
            qtcVar.b = (qtcVar.b << 7) | (a2 & v28.K1);
        }
        qtcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(qtcVar.b);
        qtcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + qtcVar.b);
        return qtcVar;
    }
}
