// default package

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mw8 {
    public final Context a;
    public final gpb b;
    public final int c;
    public final gpb d;
    public final gpb e;
    public boolean f;

    public mw8(Context context, mlc mlcVar) {
        context.getClass();
        mlcVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new gpb(new dv4(this) { // from class: lw8
            public final /* synthetic */ mw8 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke() {
                byte b2 = b;
                mw8 mw8Var = this.b;
                switch (b2) {
                    case 0:
                        return ((nw8) mw8Var.e.getValue()).a;
                    default:
                        return t4.g(mw8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new gpb(new gs2(mlcVar, (byte) 2));
        final byte b2 = 1;
        this.e = new gpb(new dv4(this) { // from class: lw8
            public final /* synthetic */ mw8 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke() {
                byte b22 = b2;
                mw8 mw8Var = this.b;
                switch (b22) {
                    case 0:
                        return ((nw8) mw8Var.e.getValue()).a;
                    default:
                        return t4.g(mw8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        gpb gpbVar = this.d;
        if (map == null) {
            Map singletonMap = Collections.singletonMap(a(), new kw8(Process.myPid(), (String) gpbVar.getValue()));
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(a(), new kw8(Process.myPid(), (String) gpbVar.getValue()));
        int size = linkedHashMap.size();
        if (size == 0) {
            return k54.a;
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
