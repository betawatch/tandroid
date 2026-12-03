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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class c17 {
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
    public b17 k;
    public q27 l;

    public c17(Context context, String str) {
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

    public final b17 b() {
        b17 b17Var;
        synchronized (this.d) {
            b17Var = this.k;
        }
        return b17Var;
    }

    public q27 c() {
        q27 q27Var;
        synchronized (this.d) {
            q27Var = this.l;
        }
        return q27Var;
    }

    public final void d(b17 b17Var, Handler handler) {
        synchronized (this.d) {
            this.k = b17Var;
            this.a.setCallback(b17Var == null ? null : (a17) b17Var.e, handler);
            if (b17Var != null) {
                b17Var.c0(this, handler);
            }
        }
    }

    public void e(q27 q27Var) {
        synchronized (this.d) {
            this.l = q27Var;
        }
    }
}
