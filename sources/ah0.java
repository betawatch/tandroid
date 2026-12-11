// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ah0 implements o93 {
    private u93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<bbc> listeners = new ArrayList<>(1);

    public ah0(boolean z) {
        this.isNetwork = z;
    }

    @Override // o93
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        if (this.listeners.contains(bbcVar)) {
            return;
        }
        this.listeners.add(bbcVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        u93 u93Var = this.dataSpec;
        String str = nkc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            bbc bbcVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            sc3 sc3Var = (sc3) bbcVar;
            synchronized (sc3Var) {
                if (z) {
                    if (u93Var != null) {
                    }
                    sc3Var.i += i;
                }
            }
        }
    }

    @Override // o93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        u93 u93Var = this.dataSpec;
        String str = nkc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((sc3) this.listeners.get(i)).g(u93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(u93 u93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(u93 u93Var) {
        this.dataSpec = u93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((sc3) this.listeners.get(i)).h(u93Var, this.isNetwork);
        }
    }
}
