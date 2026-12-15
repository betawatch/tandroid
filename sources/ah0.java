// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ah0 implements ca3 {
    private ia3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<ucc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override // ca3
    public final void addTransferListener(ucc uccVar) {
        uccVar.getClass();
        if (this.listeners.contains(uccVar)) {
            return;
        }
        this.listeners.add(uccVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        ia3 ia3Var = this.dataSpec;
        String str = gmc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            ucc uccVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            gd3 gd3Var = (gd3) uccVar;
            synchronized (gd3Var) {
                if (z) {
                    if (ia3Var != null) {
                    }
                    gd3Var.i += i;
                }
            }
        }
    }

    @Override // ca3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        ia3 ia3Var = this.dataSpec;
        String str = gmc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gd3) this.listeners.get(i)).g(ia3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(ia3 ia3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(ia3 ia3Var) {
        this.dataSpec = ia3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gd3) this.listeners.get(i)).h(ia3Var, this.isNetwork);
        }
    }
}
