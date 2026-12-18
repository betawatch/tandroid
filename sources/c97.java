// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.d;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class c97 {
    public final MediaSession a;
    public final d b;
    public final MediaSessionCompat$Token c;
    public final Object d = new Object();
    public final RemoteCallbackList e = new RemoteCallbackList();
    public PlaybackStateCompat f;
    public ArrayList g;
    public MediaMetadataCompat h;
    public byte i;
    public int j;
    public b97 k;
    public pa7 l;

    public c97(Context context, String str) {
        MediaSession a = a(context, str);
        this.a = a;
        d dVar = new d(this);
        this.b = dVar;
        this.c = new MediaSessionCompat$Token(a.getSessionToken(), dVar);
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str) {
        return new MediaSession(context, str);
    }

    public final b97 b() {
        b97 b97Var;
        synchronized (this.d) {
            b97Var = this.k;
        }
        return b97Var;
    }

    public pa7 c() {
        pa7 pa7Var;
        synchronized (this.d) {
            pa7Var = this.l;
        }
        return pa7Var;
    }

    public final void d(b97 b97Var, Handler handler) {
        synchronized (this.d) {
            this.k = b97Var;
            this.a.setCallback(b97Var == null ? null : (a97) b97Var.e, handler);
            if (b97Var != null) {
                b97Var.c0(this, handler);
            }
        }
    }

    public void e(pa7 pa7Var) {
        synchronized (this.d) {
            this.l = pa7Var;
        }
    }
}
