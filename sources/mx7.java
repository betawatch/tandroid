// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class mx7 {
    public static final Logger a = Logger.getLogger(mx7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(bc3.class);
        hashSet.add(bz9.class);
        hashSet.add(wg0.class);
        hashSet.add(x94.class);
        hashSet.add(lx7.class);
        hashSet.add(q19.class);
        hashSet.add(b50.class);
        hashSet.add(y94.class);
        hashSet.add(iv3.class);
        hashSet.add(sb3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            xg3 xg3Var = (xg3) cls.getAnnotation(xg3.class);
            int[] tags = xg3Var.tags();
            int objectTypeIndication = xg3Var.objectTypeIndication();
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

    public static wg0 a(int i, ByteBuffer byteBuffer) {
        wg0 nhcVar;
        int i2 = pye.i(byteBuffer);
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
            nhcVar = new nhc();
        } else {
            try {
                nhcVar = (wg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                fpb.d(e);
                return null;
            }
        }
        nhcVar.a = i2;
        int a2 = pye.a(byteBuffer.get());
        nhcVar.b = a2 & yt7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = pye.a(byteBuffer.get());
            i3++;
            nhcVar.b = (nhcVar.b << 7) | (a2 & yt7.K1);
        }
        nhcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(nhcVar.b);
        nhcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + nhcVar.b);
        return nhcVar;
    }
}
