// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class kh0 implements t73 {
    private z73 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<l9f> listeners = new ArrayList<>(1);

    public kh0(boolean z) {
        this.isNetwork = z;
    }

    @Override // t73
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
        if (this.listeners.contains(l9fVar)) {
            return;
        }
        this.listeners.add(l9fVar);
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
        String str = pjf.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            l9f l9fVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            fb3 fb3Var = (fb3) l9fVar;
            synchronized (fb3Var) {
                if (z) {
                    if (z73Var != null) {
                    }
                    fb3Var.i += i;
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
        String str = pjf.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((fb3) this.listeners.get(i)).g(z73Var, this.isNetwork);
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
            ((fb3) this.listeners.get(i)).h(z73Var, this.isNetwork);
        }
    }
}
