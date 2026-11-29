// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class sg0 implements p83 {
    private v83 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<w5c> listeners = new ArrayList<>(1);

    public sg0(boolean z) {
        this.isNetwork = z;
    }

    @Override // p83
    public final void addTransferListener(w5c w5cVar) {
        w5cVar.getClass();
        if (this.listeners.contains(w5cVar)) {
            return;
        }
        this.listeners.add(w5cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        v83 v83Var = this.dataSpec;
        String str = ifc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            w5c w5cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            tb3 tb3Var = (tb3) w5cVar;
            synchronized (tb3Var) {
                if (z) {
                    if (v83Var != null) {
                    }
                    tb3Var.i += i;
                }
            }
        }
    }

    @Override // p83
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        v83 v83Var = this.dataSpec;
        String str = ifc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tb3) this.listeners.get(i)).g(v83Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(v83 v83Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(v83 v83Var) {
        this.dataSpec = v83Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tb3) this.listeners.get(i)).h(v83Var, this.isNetwork);
        }
    }
}
