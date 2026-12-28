// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class lz7 {
    public static final Logger a = Logger.getLogger(lz7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(bc3.class);
        hashSet.add(d0a.class);
        hashSet.add(rh0.class);
        hashSet.add(jb4.class);
        hashSet.add(kz7.class);
        hashSet.add(f39.class);
        hashSet.add(b60.class);
        hashSet.add(kb4.class);
        hashSet.add(pw3.class);
        hashSet.add(sb3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            di3 di3Var = (di3) cls.getAnnotation(di3.class);
            int[] tags = di3Var.tags();
            int objectTypeIndication = di3Var.objectTypeIndication();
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

    public static rh0 a(int i, ByteBuffer byteBuffer) {
        rh0 u4fVar;
        int i2 = lph.i(byteBuffer);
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
            u4fVar = new u4f();
        } else {
            try {
                u4fVar = (rh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                wte.l(e);
                return null;
            }
        }
        u4fVar.a = i2;
        int a2 = lph.a(byteBuffer.get());
        u4fVar.b = a2 & yv7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = lph.a(byteBuffer.get());
            i3++;
            u4fVar.b = (u4fVar.b << 7) | (a2 & yv7.K1);
        }
        u4fVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(u4fVar.b);
        u4fVar.b(slice);
        byteBuffer.position(byteBuffer.position() + u4fVar.b);
        return u4fVar;
    }
}
