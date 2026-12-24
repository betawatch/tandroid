// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class mi0 implements mc3 {
    private sc3 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<snc> listeners = new ArrayList<>(1);

    public mi0(boolean z) {
        this.isNetwork = z;
    }

    @Override // mc3
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        if (this.listeners.contains(sncVar)) {
            return;
        }
        this.listeners.add(sncVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        sc3 sc3Var = this.dataSpec;
        String str = ayc.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            snc sncVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            yf3 yf3Var = (yf3) sncVar;
            synchronized (yf3Var) {
                if (z) {
                    if (sc3Var != null) {
                    }
                    yf3Var.i += i;
                }
            }
        }
    }

    @Override // mc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        sc3 sc3Var = this.dataSpec;
        String str = ayc.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((yf3) this.listeners.get(i)).g(sc3Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(sc3 sc3Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(sc3 sc3Var) {
        this.dataSpec = sc3Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((yf3) this.listeners.get(i)).h(sc3Var, this.isNetwork);
        }
    }
}
