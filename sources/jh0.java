// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jh0 implements p63 {
    private v63 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<m9f> listeners = new ArrayList<>(1);

    public jh0(boolean z) {
        this.isNetwork = z;
    }

    @Override // p63
    public final void addTransferListener(m9f m9fVar) {
        m9fVar.getClass();
        if (this.listeners.contains(m9fVar)) {
            return;
        }
        this.listeners.add(m9fVar);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        v63 v63Var = this.dataSpec;
        String str = ojf.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            m9f m9fVar = this.listeners.get(i2);
            boolean z = this.isNetwork;
            aa3 aa3Var = (aa3) m9fVar;
            synchronized (aa3Var) {
                if (z) {
                    if (v63Var != null) {
                    }
                    aa3Var.i += i;
                }
            }
        }
    }

    @Override // p63
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        v63 v63Var = this.dataSpec;
        String str = ojf.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((aa3) this.listeners.get(i)).g(v63Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(v63 v63Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(v63 v63Var) {
        this.dataSpec = v63Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((aa3) this.listeners.get(i)).h(v63Var, this.isNetwork);
        }
    }
}
