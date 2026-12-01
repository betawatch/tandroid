// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class j07 {
    public final MediaSession a;
    public final i07 b;
    public final s07 c;
    public final Bundle e;
    public ik8 g;
    public ArrayList h;
    public tw6 i;
    public byte j;
    public int k;
    public g07 l;
    public u17 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public j07(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        i07 i07Var = new i07(this);
        this.b = i07Var;
        this.c = new s07(a.getSessionToken(), i07Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final g07 b() {
        g07 g07Var;
        synchronized (this.d) {
            g07Var = this.l;
        }
        return g07Var;
    }

    public u17 c() {
        u17 u17Var;
        synchronized (this.d) {
            u17Var = this.m;
        }
        return u17Var;
    }

    public void d(u17 u17Var) {
        synchronized (this.d) {
            this.m = u17Var;
        }
    }
}
