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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class m17 {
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
    public l17 k;
    public a37 l;

    public m17(Context context, String str) {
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

    public final l17 b() {
        l17 l17Var;
        synchronized (this.d) {
            l17Var = this.k;
        }
        return l17Var;
    }

    public a37 c() {
        a37 a37Var;
        synchronized (this.d) {
            a37Var = this.l;
        }
        return a37Var;
    }

    public final void d(l17 l17Var, Handler handler) {
        synchronized (this.d) {
            this.k = l17Var;
            this.a.setCallback(l17Var == null ? null : (k17) l17Var.e, handler);
            if (l17Var != null) {
                l17Var.c0(this, handler);
            }
        }
    }

    public void e(a37 a37Var) {
        synchronized (this.d) {
            this.l = a37Var;
        }
    }
}
