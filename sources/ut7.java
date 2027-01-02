// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ut7 {
    public static final Logger a = Logger.getLogger(ut7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(i93.class);
        hashSet.add(qr9.class);
        hashSet.add(kh0.class);
        hashSet.add(r74.class);
        hashSet.add(tt7.class);
        hashSet.add(jw8.class);
        hashSet.add(v50.class);
        hashSet.add(s74.class);
        hashSet.add(qt3.class);
        hashSet.add(z83.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            jf3 jf3Var = (jf3) cls.getAnnotation(jf3.class);
            int[] tags = jf3Var.tags();
            int objectTypeIndication = jf3Var.objectTypeIndication();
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

    public static kh0 a(int i, ByteBuffer byteBuffer) {
        kh0 pgfVar;
        int i2 = l1i.i(byteBuffer);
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
            pgfVar = new pgf();
        } else {
            try {
                pgfVar = (kh0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                o7f.i(e);
                return null;
            }
        }
        pgfVar.a = i2;
        int a2 = l1i.a(byteBuffer.get());
        pgfVar.b = a2 & jq7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = l1i.a(byteBuffer.get());
            i3++;
            pgfVar.b = (pgfVar.b << 7) | (a2 & jq7.K1);
        }
        pgfVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(pgfVar.b);
        pgfVar.b(slice);
        byteBuffer.position(byteBuffer.position() + pgfVar.b);
        return pgfVar;
    }
}
