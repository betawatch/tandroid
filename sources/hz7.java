// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class hz7 {
    public static final Logger a = Logger.getLogger(hz7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(sc3.class);
        hashSet.add(y0a.class);
        hashSet.add(bh0.class);
        hashSet.add(ra4.class);
        hashSet.add(gz7.class);
        hashSet.add(x39.class);
        hashSet.add(h50.class);
        hashSet.add(sa4.class);
        hashSet.add(bw3.class);
        hashSet.add(jc3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            nh3 nh3Var = (nh3) cls.getAnnotation(nh3.class);
            int[] tags = nh3Var.tags();
            int objectTypeIndication = nh3Var.objectTypeIndication();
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

    public static bh0 a(int i, ByteBuffer byteBuffer) {
        bh0 bkcVar;
        int i2 = k1f.i(byteBuffer);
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
            bkcVar = new bkc();
        } else {
            try {
                bkcVar = (bh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                vrb.c(e);
                return null;
            }
        }
        bkcVar.a = i2;
        int a2 = k1f.a(byteBuffer.get());
        bkcVar.b = a2 & uv7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = k1f.a(byteBuffer.get());
            i3++;
            bkcVar.b = (bkcVar.b << 7) | (a2 & uv7.K1);
        }
        bkcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(bkcVar.b);
        bkcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + bkcVar.b);
        return bkcVar;
    }
}
