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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class s17 {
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
    public r17 k;
    public g37 l;

    public s17(Context context, String str) {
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

    public final r17 b() {
        r17 r17Var;
        synchronized (this.d) {
            r17Var = this.k;
        }
        return r17Var;
    }

    public g37 c() {
        g37 g37Var;
        synchronized (this.d) {
            g37Var = this.l;
        }
        return g37Var;
    }

    public final void d(r17 r17Var, Handler handler) {
        synchronized (this.d) {
            this.k = r17Var;
            this.a.setCallback(r17Var == null ? null : (q17) r17Var.e, handler);
            if (r17Var != null) {
                r17Var.c0(this, handler);
            }
        }
    }

    public void e(g37 g37Var) {
        synchronized (this.d) {
            this.l = g37Var;
        }
    }
}
