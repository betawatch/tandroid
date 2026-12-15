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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class f37 {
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
    public e37 k;
    public t47 l;

    public f37(Context context, String str) {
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

    public final e37 b() {
        e37 e37Var;
        synchronized (this.d) {
            e37Var = this.k;
        }
        return e37Var;
    }

    public t47 c() {
        t47 t47Var;
        synchronized (this.d) {
            t47Var = this.l;
        }
        return t47Var;
    }

    public final void d(e37 e37Var, Handler handler) {
        synchronized (this.d) {
            this.k = e37Var;
            this.a.setCallback(e37Var == null ? null : (d37) e37Var.e, handler);
            if (e37Var != null) {
                e37Var.c0(this, handler);
            }
        }
    }

    public void e(t47 t47Var) {
        synchronized (this.d) {
            this.l = t47Var;
        }
    }
}
