// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class bu7 {
    public static final Logger a = Logger.getLogger(bu7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(ja3.class);
        hashSet.add(qv9.class);
        hashSet.add(tf0.class);
        hashSet.add(d84.class);
        hashSet.add(au7.class);
        hashSet.add(ey8.class);
        hashSet.add(y30.class);
        hashSet.add(e84.class);
        hashSet.add(ot3.class);
        hashSet.add(aa3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            ef3 ef3Var = (ef3) cls.getAnnotation(ef3.class);
            int[] tags = ef3Var.tags();
            int objectTypeIndication = ef3Var.objectTypeIndication();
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

    public static tf0 a(int i, ByteBuffer byteBuffer) {
        tf0 pdcVar;
        int i2 = tue.i(byteBuffer);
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
            pdcVar = new pdc();
        } else {
            try {
                pdcVar = (tf0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                llb.h(e);
                return null;
            }
        }
        pdcVar.a = i2;
        int a2 = tue.a(byteBuffer.get());
        pdcVar.b = a2 & lq7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = tue.a(byteBuffer.get());
            i3++;
            pdcVar.b = (pdcVar.b << 7) | (a2 & lq7.K1);
        }
        pdcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(pdcVar.b);
        pdcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + pdcVar.b);
        return pdcVar;
    }
}
