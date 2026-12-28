// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class qh0 implements h93 {
    private n93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<yxe> listeners = new ArrayList<>(1);

    public qh0(boolean z) {
        this.isNetwork = z;
    }

    @Override // h93
    public final void addTransferListener(yxe yxeVar) {
        yxeVar.getClass();
        if (this.listeners.contains(yxeVar)) {
            return;
        }
        this.listeners.add(yxeVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        n93 n93Var = this.dataSpec;
        String str = t7f.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            yxe yxeVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            tc3 tc3Var = (tc3) yxeVar;
            synchronized (tc3Var) {
                if (z) {
                    if (n93Var != null) {
                    }
                    tc3Var.i += i;
                }
            }
        }
    }

    @Override // h93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        n93 n93Var = this.dataSpec;
        String str = t7f.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tc3) this.listeners.get(i)).g(n93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(n93 n93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(n93 n93Var) {
        this.dataSpec = n93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((tc3) this.listeners.get(i)).h(n93Var, this.isNetwork);
        }
    }
}
