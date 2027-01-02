// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kq8 {
    public final Context a;
    public final neb b;
    public final int c;
    public final neb d;
    public final neb e;
    public boolean f;

    public kq8(Context context, dkf dkfVar) {
        context.getClass();
        dkfVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new neb(new ls4(this) { // from class: jq8
            public final /* synthetic */ kq8 b;

            {
                this.b = this;
            }

            @Override // ls4
            public final Object invoke() {
                byte b2 = b;
                kq8 kq8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((mq8) kq8Var.e.getValue()).a;
                    default:
                        return v4.g(kq8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new neb(new rp2(dkfVar, (byte) 2));
        final byte b2 = 1;
        this.e = new neb(new ls4(this) { // from class: jq8
            public final /* synthetic */ kq8 b;

            {
                this.b = this;
            }

            @Override // ls4
            public final Object invoke() {
                byte b22 = b2;
                kq8 kq8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((mq8) kq8Var.e.getValue()).a;
                    default:
                        return v4.g(kq8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        neb nebVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new iq8(Process.myPid(), (String) nebVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new iq8(Process.myPid(), (String) nebVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return n24.a;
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
