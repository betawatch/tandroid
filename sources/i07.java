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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class i07 {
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
    public h07 k;
    public w17 l;

    public i07(Context context, String str) {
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

    public final h07 b() {
        h07 h07Var;
        synchronized (this.d) {
            h07Var = this.k;
        }
        return h07Var;
    }

    public w17 c() {
        w17 w17Var;
        synchronized (this.d) {
            w17Var = this.l;
        }
        return w17Var;
    }

    public final void d(h07 h07Var, Handler handler) {
        synchronized (this.d) {
            this.k = h07Var;
            this.a.setCallback(h07Var == null ? null : (g07) h07Var.e, handler);
            if (h07Var != null) {
                h07Var.c0(this, handler);
            }
        }
    }

    public void e(w17 w17Var) {
        synchronized (this.d) {
            this.l = w17Var;
        }
    }
}
