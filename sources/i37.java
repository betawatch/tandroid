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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class i37 {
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
    public h37 k;
    public w47 l;

    public i37(Context context, String str) {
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

    public final h37 b() {
        h37 h37Var;
        synchronized (this.d) {
            h37Var = this.k;
        }
        return h37Var;
    }

    public w47 c() {
        w47 w47Var;
        synchronized (this.d) {
            w47Var = this.l;
        }
        return w47Var;
    }

    public final void d(h37 h37Var, Handler handler) {
        synchronized (this.d) {
            this.k = h37Var;
            this.a.setCallback(h37Var == null ? null : (g37) h37Var.e, handler);
            if (h37Var != null) {
                h37Var.c0(this, handler);
            }
        }
    }

    public void e(w47 w47Var) {
        synchronized (this.d) {
            this.l = w47Var;
        }
    }
}
