// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ji0 implements dc3 {
    private jc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<k5e> listeners = new ArrayList<>(1);

    public ji0(boolean z) {
        this.isNetwork = z;
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        k5eVar.getClass();
        if (this.listeners.contains(k5eVar)) {
            return;
        }
        this.listeners.add(k5eVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        jc3 jc3Var = this.dataSpec;
        String str = ufe.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            k5e k5eVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            pf3 pf3Var = (pf3) k5eVar;
            synchronized (pf3Var) {
                if (z) {
                    if (jc3Var != null) {
                    }
                    pf3Var.i += i;
                }
            }
        }
    }

    @Override // dc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        jc3 jc3Var = this.dataSpec;
        String str = ufe.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pf3) this.listeners.get(i)).g(jc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(jc3 jc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(jc3 jc3Var) {
        this.dataSpec = jc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((pf3) this.listeners.get(i)).h(jc3Var, this.isNetwork);
        }
    }
}
