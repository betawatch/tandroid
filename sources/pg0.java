// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class pg0 implements g93 {
    private m93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<s8c> listeners = new ArrayList<>(1);

    public pg0(boolean z) {
        this.isNetwork = z;
    }

    @Override // g93
    public final void addTransferListener(s8c s8cVar) {
        s8cVar.getClass();
        if (this.listeners.contains(s8cVar)) {
            return;
        }
        this.listeners.add(s8cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        m93 m93Var = this.dataSpec;
        String str = gic.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            s8c s8cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            kc3 kc3Var = (kc3) s8cVar;
            synchronized (kc3Var) {
                if (z) {
                    if (m93Var != null) {
                    }
                    kc3Var.i += i;
                }
            }
        }
    }

    @Override // g93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        m93 m93Var = this.dataSpec;
        String str = gic.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((kc3) this.listeners.get(i)).g(m93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(m93 m93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(m93 m93Var) {
        this.dataSpec = m93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((kc3) this.listeners.get(i)).h(m93Var, this.isNetwork);
        }
    }
}
