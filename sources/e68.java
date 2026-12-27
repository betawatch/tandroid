// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class e68 {
    public static final Logger a = Logger.getLogger(e68.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(xe3.class);
        hashSet.add(t8a.class);
        hashSet.add(ki0.class);
        hashSet.add(xe4.class);
        hashSet.add(d68.class);
        hashSet.add(bb9.class);
        hashSet.add(q60.class);
        hashSet.add(ye4.class);
        hashSet.add(pz3.class);
        hashSet.add(oe3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            yk3 yk3Var = (yk3) cls.getAnnotation(yk3.class);
            int[] tags = yk3Var.tags();
            int objectTypeIndication = yk3Var.objectTypeIndication();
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

    public static ki0 a(int i, ByteBuffer byteBuffer) {
        ki0 rceVar;
        int i2 = owg.i(byteBuffer);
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
            rceVar = new rce();
        } else {
            try {
                rceVar = (ki0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                mvd.j(e);
                return null;
            }
        }
        rceVar.a = i2;
        int a2 = owg.a(byteBuffer.get());
        rceVar.b = a2 & q28.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = owg.a(byteBuffer.get());
            i3++;
            rceVar.b = (rceVar.b << 7) | (a2 & q28.K1);
        }
        rceVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(rceVar.b);
        rceVar.b(slice);
        byteBuffer.position(byteBuffer.position() + rceVar.b);
        return rceVar;
    }
}
