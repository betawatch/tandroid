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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class b17 {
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
    public a17 k;
    public p27 l;

    public b17(Context context, String str) {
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

    public final a17 b() {
        a17 a17Var;
        synchronized (this.d) {
            a17Var = this.k;
        }
        return a17Var;
    }

    public p27 c() {
        p27 p27Var;
        synchronized (this.d) {
            p27Var = this.l;
        }
        return p27Var;
    }

    public final void d(a17 a17Var, Handler handler) {
        synchronized (this.d) {
            this.k = a17Var;
            this.a.setCallback(a17Var == null ? null : (z07) a17Var.e, handler);
            if (a17Var != null) {
                a17Var.c0(this, handler);
            }
        }
    }

    public void e(p27 p27Var) {
        synchronized (this.d) {
            this.l = p27Var;
        }
    }
}
