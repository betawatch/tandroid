// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class sf0 implements q73 {
    private w73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<m5c> listeners = new ArrayList<>(1);

    public sf0(boolean z) {
        this.isNetwork = z;
    }

    @Override // q73
    public final void addTransferListener(m5c m5cVar) {
        m5cVar.getClass();
        if (this.listeners.contains(m5cVar)) {
            return;
        }
        this.listeners.add(m5cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        w73 w73Var = this.dataSpec;
        String str = xec.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            m5c m5cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            ua3 ua3Var = (ua3) m5cVar;
            synchronized (ua3Var) {
                if (z) {
                    if (w73Var != null) {
                    }
                    ua3Var.i += i;
                }
            }
        }
    }

    @Override // q73
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        w73 w73Var = this.dataSpec;
        String str = xec.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ua3) this.listeners.get(i)).g(w73Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(w73 w73Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(w73 w73Var) {
        this.dataSpec = w73Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((ua3) this.listeners.get(i)).h(w73Var, this.isNetwork);
        }
    }
}
