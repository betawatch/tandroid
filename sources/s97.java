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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class s97 {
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
    public r97 k;
    public gb7 l;

    public s97(Context context, String str) {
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

    public final r97 b() {
        r97 r97Var;
        synchronized (this.d) {
            r97Var = this.k;
        }
        return r97Var;
    }

    public gb7 c() {
        gb7 gb7Var;
        synchronized (this.d) {
            gb7Var = this.l;
        }
        return gb7Var;
    }

    public final void d(r97 r97Var, Handler handler) {
        synchronized (this.d) {
            this.k = r97Var;
            this.a.setCallback(r97Var == null ? null : (q97) r97Var.e, handler);
            if (r97Var != null) {
                r97Var.c0(this, handler);
            }
        }
    }

    public void e(gb7 gb7Var) {
        synchronized (this.d) {
            this.l = gb7Var;
        }
    }
}
