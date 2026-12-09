// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ah0 implements q93 {
    private w93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<hbc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override // q93
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        if (this.listeners.contains(hbcVar)) {
            return;
        }
        this.listeners.add(hbcVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        w93 w93Var = this.dataSpec;
        String str = wkc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            hbc hbcVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            uc3 uc3Var = (uc3) hbcVar;
            synchronized (uc3Var) {
                if (z) {
                    if (w93Var != null) {
                    }
                    uc3Var.i += i;
                }
            }
        }
    }

    @Override // q93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        w93 w93Var = this.dataSpec;
        String str = wkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).g(w93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(w93 w93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(w93 w93Var) {
        this.dataSpec = w93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).h(w93Var, this.isNetwork);
        }
    }
}
