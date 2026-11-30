// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qq8 {
    public final Context a;
    public final jjb b;
    public final int c;
    public final jjb d;
    public final jjb e;
    public boolean f;

    public qq8(Context context, mfc mfcVar) {
        context.getClass();
        mfcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new jjb(new ps4(this) { // from class: pq8
            public final /* synthetic */ qq8 b;

            {
                this.b = this;
            }

            @Override // ps4
            public final Object invoke() {
                byte b2 = b;
                qq8 qq8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((sq8) qq8Var.e.getValue()).a;
                    default:
                        return t4.f(qq8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new jjb(new pq2(mfcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new jjb(new ps4(this) { // from class: pq8
            public final /* synthetic */ qq8 b;

            {
                this.b = this;
            }

            @Override // ps4
            public final Object invoke() {
                byte b22 = b2;
                qq8 qq8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((sq8) qq8Var.e.getValue()).a;
                    default:
                        return t4.f(qq8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        jjb jjbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new oq8(Process.myPid(), (String) jjbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new oq8(Process.myPid(), (String) jjbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return h34.a;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap2 = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap2.getClass();
        return singletonMap2;
    }
}
