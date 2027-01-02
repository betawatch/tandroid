// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ny6 {
    public final MediaSession a;
    public final my6 b;
    public final wy6 c;
    public final Bundle e;
    public hi8 g;
    public ArrayList h;
    public zu6 i;
    public byte j;
    public int k;
    public ky6 l;
    public zz6 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public ny6(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        my6 my6Var = new my6(this);
        this.b = my6Var;
        this.c = new wy6(a.getSessionToken(), my6Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final ky6 b() {
        ky6 ky6Var;
        synchronized (this.d) {
            ky6Var = this.l;
        }
        return ky6Var;
    }

    public zz6 c() {
        zz6 zz6Var;
        synchronized (this.d) {
            zz6Var = this.m;
        }
        return zz6Var;
    }

    public void d(zz6 zz6Var) {
        synchronized (this.d) {
            this.m = zz6Var;
        }
    }
}
