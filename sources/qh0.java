// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qh0 implements i93 {
    private o93 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<b1f> listeners = new ArrayList<>(1);

    public qh0(boolean z) {
        this.isNetwork = z;
    }

    @Override // i93
    public final void addTransferListener(b1f b1fVar) {
        b1fVar.getClass();
        if (this.listeners.contains(b1fVar)) {
            return;
        }
        this.listeners.add(b1fVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        o93 o93Var = this.dataSpec;
        String str = lbf.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            b1f b1fVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            uc3 uc3Var = (uc3) b1fVar;
            synchronized (uc3Var) {
                if (z) {
                    if (o93Var != null) {
                    }
                    uc3Var.i += i;
                }
            }
        }
    }

    @Override // i93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        o93 o93Var = this.dataSpec;
        String str = lbf.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).g(o93Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(o93 o93Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(o93 o93Var) {
        this.dataSpec = o93Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((uc3) this.listeners.get(i)).h(o93Var, this.isNetwork);
        }
    }
}
