// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ji0 implements ec3 {
    private kc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<w6e> listeners = new ArrayList<>(1);

    public ji0(boolean z) {
        this.isNetwork = z;
    }

    @Override // ec3
    public final void addTransferListener(w6e w6eVar) {
        w6eVar.getClass();
        if (this.listeners.contains(w6eVar)) {
            return;
        }
        this.listeners.add(w6eVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        kc3 kc3Var = this.dataSpec;
        String str = ghe.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            w6e w6eVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            qf3 qf3Var = (qf3) w6eVar;
            synchronized (qf3Var) {
                if (z) {
                    if (kc3Var != null) {
                    }
                    qf3Var.i += i;
                }
            }
        }
    }

    @Override // ec3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        kc3 kc3Var = this.dataSpec;
        String str = ghe.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((qf3) this.listeners.get(i)).g(kc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(kc3 kc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(kc3 kc3Var) {
        this.dataSpec = kc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((qf3) this.listeners.get(i)).h(kc3Var, this.isNetwork);
        }
    }
}
