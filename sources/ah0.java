// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ah0 implements x93 {
    private da3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<ufc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override // x93
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        if (this.listeners.contains(ufcVar)) {
            return;
        }
        this.listeners.add(ufcVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        da3 da3Var = this.dataSpec;
        String str = spc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            ufc ufcVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            bd3 bd3Var = (bd3) ufcVar;
            synchronized (bd3Var) {
                if (z) {
                    if (da3Var != null) {
                    }
                    bd3Var.i += i;
                }
            }
        }
    }

    @Override // x93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        da3 da3Var = this.dataSpec;
        String str = spc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((bd3) this.listeners.get(i)).g(da3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(da3 da3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(da3 da3Var) {
        this.dataSpec = da3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((bd3) this.listeners.get(i)).h(da3Var, this.isNetwork);
        }
    }
}
