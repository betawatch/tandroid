// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class qg0 implements h93 {
    private n93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<t8c> listeners = new ArrayList<>(1);

    public qg0(boolean z) {
        this.isNetwork = z;
    }

    @Override // h93
    public final void addTransferListener(t8c t8cVar) {
        t8cVar.getClass();
        if (this.listeners.contains(t8cVar)) {
            return;
        }
        this.listeners.add(t8cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        n93 n93Var = this.dataSpec;
        String str = hic.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            t8c t8cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            lc3 lc3Var = (lc3) t8cVar;
            synchronized (lc3Var) {
                if (z) {
                    if (n93Var != null) {
                    }
                    lc3Var.i += i;
                }
            }
        }
    }

    @Override // h93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        n93 n93Var = this.dataSpec;
        String str = hic.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((lc3) this.listeners.get(i)).g(n93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(n93 n93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(n93 n93Var) {
        this.dataSpec = n93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((lc3) this.listeners.get(i)).h(n93Var, this.isNetwork);
        }
    }
}
