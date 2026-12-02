// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class cg0 implements n83 {
    private t83 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<a8c> listeners = new ArrayList<>(1);

    public cg0(boolean z) {
        this.isNetwork = z;
    }

    @Override // n83
    public final void addTransferListener(a8c a8cVar) {
        a8cVar.getClass();
        if (this.listeners.contains(a8cVar)) {
            return;
        }
        this.listeners.add(a8cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        t83 t83Var = this.dataSpec;
        String str = mhc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            a8c a8cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            rb3 rb3Var = (rb3) a8cVar;
            synchronized (rb3Var) {
                if (z) {
                    if (t83Var != null) {
                    }
                    rb3Var.i += i;
                }
            }
        }
    }

    @Override // n83
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        t83 t83Var = this.dataSpec;
        String str = mhc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((rb3) this.listeners.get(i)).g(t83Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(t83 t83Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(t83 t83Var) {
        this.dataSpec = t83Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((rb3) this.listeners.get(i)).h(t83Var, this.isNetwork);
        }
    }
}
