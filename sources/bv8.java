// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bv8 {
    public final Context a;
    public final cob b;
    public final int c;
    public final cob d;
    public final cob e;
    public boolean f;

    public bv8(Context context, lkc lkcVar) {
        context.getClass();
        lkcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new cob(new tu4(this) { // from class: av8
            public final /* synthetic */ bv8 b;

            {
                this.b = this;
            }

            @Override // tu4
            public final Object invoke() {
                byte b2 = b;
                bv8 bv8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((dv8) bv8Var.e.getValue()).a;
                    default:
                        return t4.f(bv8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new cob(new xr2(lkcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new cob(new tu4(this) { // from class: av8
            public final /* synthetic */ bv8 b;

            {
                this.b = this;
            }

            @Override // tu4
            public final Object invoke() {
                byte b22 = b2;
                bv8 bv8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((dv8) bv8Var.e.getValue()).a;
                    default:
                        return t4.f(bv8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        cob cobVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new zu8(Process.myPid(), (String) cobVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new zu8(Process.myPid(), (String) cobVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return c54.a;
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
