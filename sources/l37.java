// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class l37 {
    public final MediaSession a;
    public final k37 b;
    public final u37 c;
    public final Bundle e;
    public do8 g;
    public ArrayList h;
    public xz6 i;
    public byte j;
    public int k;
    public i37 l;
    public w47 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public l37(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        k37 k37Var = new k37(this);
        this.b = k37Var;
        this.c = new u37(a.getSessionToken(), k37Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final i37 b() {
        i37 i37Var;
        synchronized (this.d) {
            i37Var = this.l;
        }
        return i37Var;
    }

    public w47 c() {
        w47 w47Var;
        synchronized (this.d) {
            w47Var = this.m;
        }
        return w47Var;
    }

    public void d(w47 w47Var) {
        synchronized (this.d) {
            this.m = w47Var;
        }
    }
}
