// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nt8 {
    public final Context a;
    public final vjb b;
    public final int c;
    public final vjb d;
    public final vjb e;
    public boolean f;

    public nt8(Context context, ekf ekfVar) {
        context.getClass();
        ekfVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new vjb(new fu4(this) { // from class: mt8
            public final /* synthetic */ nt8 b;

            {
                this.b = this;
            }

            @Override // fu4
            public final Object invoke() {
                byte b2 = b;
                nt8 nt8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((pt8) nt8Var.e.getValue()).a;
                    default:
                        return v4.g(nt8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new vjb(new nq2(ekfVar, (byte) 2));
        final byte b2 = 1;
        this.e = new vjb(new fu4(this) { // from class: mt8
            public final /* synthetic */ nt8 b;

            {
                this.b = this;
            }

            @Override // fu4
            public final Object invoke() {
                byte b22 = b2;
                nt8 nt8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((pt8) nt8Var.e.getValue()).a;
                    default:
                        return v4.g(nt8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        vjb vjbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new lt8(Process.myPid(), (String) vjbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new lt8(Process.myPid(), (String) vjbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return g44.a;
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
