// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class lh0 implements ib3 {
    private ob3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<olc> listeners = new ArrayList<>(1);

    public lh0(boolean z) {
        this.isNetwork = z;
    }

    @Override // ib3
    public final void addTransferListener(olc olcVar) {
        olcVar.getClass();
        if (this.listeners.contains(olcVar)) {
            return;
        }
        this.listeners.add(olcVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        ob3 ob3Var = this.dataSpec;
        String str = ovc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            olc olcVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            ve3 ve3Var = (ve3) olcVar;
            synchronized (ve3Var) {
                if (z) {
                    if (ob3Var != null) {
                    }
                    ve3Var.i += i;
                }
            }
        }
    }

    @Override // ib3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        ob3 ob3Var = this.dataSpec;
        String str = ovc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ve3) this.listeners.get(i)).g(ob3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(ob3 ob3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(ob3 ob3Var) {
        this.dataSpec = ob3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ve3) this.listeners.get(i)).h(ob3Var, this.isNetwork);
        }
    }
}
