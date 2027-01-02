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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ly6 {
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
    public ky6 k;
    public a07 l;

    public ly6(Context context, String str) {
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

    public final ky6 b() {
        ky6 ky6Var;
        synchronized (this.d) {
            ky6Var = this.k;
        }
        return ky6Var;
    }

    public a07 c() {
        a07 a07Var;
        synchronized (this.d) {
            a07Var = this.l;
        }
        return a07Var;
    }

    public final void d(ky6 ky6Var, Handler handler) {
        synchronized (this.d) {
            this.k = ky6Var;
            this.a.setCallback(ky6Var == null ? null : (jy6) ky6Var.e, handler);
            if (ky6Var != null) {
                ky6Var.c0(this, handler);
            }
        }
    }

    public void e(a07 a07Var) {
        synchronized (this.d) {
            this.l = a07Var;
        }
    }
}
