// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class sf0 implements t73 {
    private z73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<t6c> listeners = new ArrayList<>(1);

    public sf0(boolean z) {
        this.isNetwork = z;
    }

    @Override // t73
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        if (this.listeners.contains(t6cVar)) {
            return;
        }
        this.listeners.add(t6cVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        z73 z73Var = this.dataSpec;
        String str = egc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            t6c t6cVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            xa3 xa3Var = (xa3) t6cVar;
            synchronized (xa3Var) {
                if (z) {
                    if (z73Var != null) {
                    }
                    xa3Var.i += i;
                }
            }
        }
    }

    @Override // t73
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        z73 z73Var = this.dataSpec;
        String str = egc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((xa3) this.listeners.get(i)).g(z73Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(z73 z73Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(z73 z73Var) {
        this.dataSpec = z73Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((xa3) this.listeners.get(i)).h(z73Var, this.isNetwork);
        }
    }
}
