// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class mi0 implements kc3 {
    private qc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<kmc> listeners = new ArrayList<>(1);

    public mi0(boolean z) {
        this.isNetwork = z;
    }

    @Override // kc3
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        if (this.listeners.contains(kmcVar)) {
            return;
        }
        this.listeners.add(kmcVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        qc3 qc3Var = this.dataSpec;
        String str = swc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            kmc kmcVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            wf3 wf3Var = (wf3) kmcVar;
            synchronized (wf3Var) {
                if (z) {
                    if (qc3Var != null) {
                    }
                    wf3Var.i += i;
                }
            }
        }
    }

    @Override // kc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        qc3 qc3Var = this.dataSpec;
        String str = swc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((wf3) this.listeners.get(i)).g(qc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(qc3 qc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(qc3 qc3Var) {
        this.dataSpec = qc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((wf3) this.listeners.get(i)).h(qc3Var, this.isNetwork);
        }
    }
}
