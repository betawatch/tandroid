// default package

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jy6 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jy6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        klf klfVar;
        ny6 b = b();
        if (b == null) {
            return;
        }
        Bundle p = ojf.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    wy6 wy6Var = b.c;
                    yl5 a = wy6Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (wy6Var.a) {
                        try {
                            klfVar = wy6Var.d;
                        } finally {
                        }
                    }
                    if (klfVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(klfVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((ky6) this.b).c((xt6) j2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xt6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((ky6) this.b).d((xt6) j2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xt6.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((ky6) this.b).E((xt6) j2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xt6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    vy6 vy6Var = (i < 0 || i >= arrayList.size()) ? null : (vy6) arrayList.get(i);
                    if (vy6Var != null) {
                        ((ky6) this.b).E(vy6Var.a);
                    }
                }
            } else {
                ((ky6) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            dog.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(ly6 ly6Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = ly6Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        ly6Var.e(new a07(str, -1, -1));
    }

    public static void e(ny6 ny6Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = ny6Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                dog.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        ny6Var.d(new zz6(str, -1, -1));
    }

    public final ly6 a() {
        ly6 ly6Var;
        synchronized (((ky6) this.b).b) {
            ly6Var = (ly6) ((ky6) this.b).d.get();
        }
        if (ly6Var == null || ((ky6) this.b) != ly6Var.b()) {
            return null;
        }
        return ly6Var;
    }

    public final ny6 b() {
        ny6 ny6Var;
        synchronized (((ky6) this.b).b) {
            ny6Var = (ny6) ((ky6) this.b).d.get();
        }
        if (ny6Var == null || ((ky6) this.b) != ny6Var.b()) {
            return null;
        }
        return ny6Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        klf klfVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            zl5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    klfVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (klfVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(klfVar));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                            bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT") && a.g != null && (i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1)) >= 0 && i < a.g.size()) {
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ky6 ky6Var = (ky6) obj;
                ny6 b2 = b();
                if (b2 != null) {
                    Bundle p = ojf.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                ky6Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ojf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            ky6Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                ky6Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ojf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                ky6Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ojf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                ky6Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ojf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                ky6Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                ky6Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                g49 g49Var = (g49) j2i.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), g49.CREATOR);
                                ojf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                ky6Var.L(g49Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            ky6Var.g(str, p);
                        } else if (p != null) {
                            ky6Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        dog.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                ky6 ky6Var2 = (ky6) obj;
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            yy6.F(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                yy6.F(bundle2);
                                ky6Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                yy6.F(bundle3);
                                ky6Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                yy6.F(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                ky6Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                ky6Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                yy6.F(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                ky6Var2.f(str);
                            }
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ((ky6) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((ky6) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((ky6) obj).i(intent);
                    a.e(null);
                    if (i2 || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).k();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).n();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    Bundle p = ojf.p(bundle);
                    e(b2);
                    ((ky6) obj).q(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    ((ky6) obj).q(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    Bundle p = ojf.p(bundle);
                    e(b2);
                    ((ky6) obj).u(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    ((ky6) obj).t(str);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    Bundle p = ojf.p(bundle);
                    e(b);
                    ((ky6) this.b).v(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ((ky6) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    Bundle p = ojf.p(bundle);
                    e(b2);
                    ((ky6) obj).x(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    ((ky6) obj).x(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    Bundle p = ojf.p(bundle);
                    e(b2);
                    ((ky6) obj).A(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    ((ky6) obj).A(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    Bundle p = ojf.p(bundle);
                    e(b);
                    ((ky6) this.b).D(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    yy6.F(bundle);
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ((ky6) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).G(j);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ((ky6) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        g49 g49Var;
        g49 g49Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ky6 ky6Var = (ky6) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    g49Var = new g49(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    g49Var.getClass();
                                    g49Var.c = rating;
                                    break;
                                case 2:
                                    g49Var2 = new g49(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    g49Var = g49Var2;
                                    g49Var.getClass();
                                    g49Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    g49Var = g49.d(rating.getStarRating(), ratingStyle);
                                    g49Var.getClass();
                                    g49Var.c = rating;
                                    break;
                                case 6:
                                    g49Var = g49.c(rating.getPercentRating());
                                    g49Var.getClass();
                                    g49Var.c = rating;
                                    break;
                            }
                            ky6Var.K(g49Var);
                            b.d(null);
                            break;
                        } else {
                            switch (ratingStyle) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    g49Var2 = new g49(ratingStyle, -1.0f);
                                    g49Var = g49Var2;
                                    break;
                                default:
                                    g49Var = null;
                                    break;
                            }
                            g49Var.getClass();
                            g49Var.c = rating;
                            ky6Var.K(g49Var);
                            b.d(null);
                        }
                    }
                    g49Var = null;
                    ky6Var.K(g49Var);
                    b.d(null);
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = f49.b(rating);
                        if (f49.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, f49.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, f49.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = f49.c(rating);
                                    if (b2 == 3) {
                                        f = 3.0f;
                                    } else if (b2 == 4) {
                                        f = 4.0f;
                                    } else if (b2 != 5) {
                                        Log.e("Rating", "Invalid rating style (" + b2 + ") for a star rating");
                                        break;
                                    } else {
                                        f = 5.0f;
                                    }
                                    if (c >= 0.0f && c <= f) {
                                        ratingCompat = new RatingCompat(b2, c);
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        break;
                                    }
                                case 6:
                                    float a2 = f49.a(rating);
                                    if (a2 >= 0.0f && a2 <= 100.0f) {
                                        ratingCompat = new RatingCompat(6, a2);
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        break;
                                    }
                                    break;
                            }
                            ratingCompat = null;
                            ratingCompat.getClass();
                        } else {
                            switch (b2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(b2, -1.0f);
                                    break;
                                default:
                                    ratingCompat = null;
                                    break;
                            }
                            ratingCompat.getClass();
                        }
                    }
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).S();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).V();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ny6 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((ky6) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    ((ky6) obj).Y(j);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        switch (this.a) {
            case 0:
                ny6 b = b();
                if (b != null) {
                    e(b);
                    ((ky6) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                ly6 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
