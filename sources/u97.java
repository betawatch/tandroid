// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class u97 {
    public final MediaSession a;
    public final t97 b;
    public final da7 c;
    public final Bundle e;
    public nv8 g;
    public ArrayList h;
    public g67 i;
    public byte j;
    public int k;
    public r97 l;
    public fb7 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public u97(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        t97 t97Var = new t97(this);
        this.b = t97Var;
        this.c = new da7(a.getSessionToken(), t97Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final r97 b() {
        r97 r97Var;
        synchronized (this.d) {
            r97Var = this.l;
        }
        return r97Var;
    }

    public fb7 c() {
        fb7 fb7Var;
        synchronized (this.d) {
            fb7Var = this.m;
        }
        return fb7Var;
    }

    public void d(fb7 fb7Var) {
        synchronized (this.d) {
            this.m = fb7Var;
        }
    }
}
