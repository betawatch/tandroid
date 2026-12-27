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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ga7 {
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
    public fa7 k;
    public ub7 l;

    public ga7(Context context, String str) {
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

    public final fa7 b() {
        fa7 fa7Var;
        synchronized (this.d) {
            fa7Var = this.k;
        }
        return fa7Var;
    }

    public ub7 c() {
        ub7 ub7Var;
        synchronized (this.d) {
            ub7Var = this.l;
        }
        return ub7Var;
    }

    public final void d(fa7 fa7Var, Handler handler) {
        synchronized (this.d) {
            this.k = fa7Var;
            this.a.setCallback(fa7Var == null ? null : (ea7) fa7Var.e, handler);
            if (fa7Var != null) {
                fa7Var.c0(this, handler);
            }
        }
    }

    public void e(ub7 ub7Var) {
        synchronized (this.d) {
            this.l = ub7Var;
        }
    }
}
