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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class a17 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        bkc bkcVar;
        e17 b = b();
        if (b == null) {
            return;
        }
        Bundle o = hic.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    n17 n17Var = b.c;
                    jo5 a = n17Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (n17Var.a) {
                        try {
                            bkcVar = n17Var.d;
                        } finally {
                        }
                    }
                    if (bkcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(bkcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((b17) this.b).c((lw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), lw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((b17) this.b).d((lw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), lw6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((b17) this.b).E((lw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), lw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    m17 m17Var = (i < 0 || i >= arrayList.size()) ? null : (m17) arrayList.get(i);
                    if (m17Var != null) {
                        ((b17) this.b).E(m17Var.a);
                    }
                }
            } else {
                ((b17) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            amd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(c17 c17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = c17Var.a;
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
        c17Var.e(new q27(str, -1, -1));
    }

    public static void e(e17 e17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = e17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                amd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        e17Var.d(new p27(str, -1, -1));
    }

    public final c17 a() {
        c17 c17Var;
        synchronized (((b17) this.b).b) {
            c17Var = (c17) ((b17) this.b).d.get();
        }
        if (c17Var == null || ((b17) this.b) != c17Var.b()) {
            return null;
        }
        return c17Var;
    }

    public final e17 b() {
        e17 e17Var;
        synchronized (((b17) this.b).b) {
            e17Var = (e17) ((b17) this.b).d.get();
        }
        if (e17Var == null || ((b17) this.b) != e17Var.b()) {
            return null;
        }
        return e17Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        bkc bkcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            ko5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    bkcVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (bkcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(bkcVar));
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
                b17 b17Var = (b17) obj;
                e17 b2 = b();
                if (b2 != null) {
                    Bundle o = hic.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                b17Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), hic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            b17Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                b17Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), hic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                b17Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), hic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                b17Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), hic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                b17Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                b17Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                e89 e89Var = (e89) yye.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), e89.CREATOR);
                                hic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                b17Var.L(e89Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            b17Var.g(str, o);
                        } else if (o != null) {
                            b17Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        amd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                b17 b17Var2 = (b17) obj;
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            p17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                p17.E(bundle2);
                                b17Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                p17.E(bundle3);
                                b17Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                p17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                b17Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                b17Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                p17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                b17Var2.f(str);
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
                e17 b = b();
                if (b != null) {
                    e(b);
                    ((b17) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((b17) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((b17) obj).i(intent);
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).k();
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).n();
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
                e17 b2 = b();
                if (b2 != null) {
                    Bundle o = hic.o(bundle);
                    e(b2);
                    ((b17) obj).q(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    ((b17) obj).q(str, bundle);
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
                e17 b2 = b();
                if (b2 != null) {
                    Bundle o = hic.o(bundle);
                    e(b2);
                    ((b17) obj).u(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    ((b17) obj).t(str);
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
                e17 b = b();
                if (b != null) {
                    Bundle o = hic.o(bundle);
                    e(b);
                    ((b17) this.b).v(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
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
                e17 b = b();
                if (b != null) {
                    e(b);
                    ((b17) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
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
                e17 b2 = b();
                if (b2 != null) {
                    Bundle o = hic.o(bundle);
                    e(b2);
                    ((b17) obj).x(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    ((b17) obj).x(str, bundle);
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
                e17 b2 = b();
                if (b2 != null) {
                    Bundle o = hic.o(bundle);
                    e(b2);
                    ((b17) obj).A(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
                    d(a);
                    ((b17) obj).A(str, bundle);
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
                e17 b = b();
                if (b != null) {
                    Bundle o = hic.o(bundle);
                    e(b);
                    ((b17) this.b).D(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    p17.E(bundle);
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
                e17 b = b();
                if (b != null) {
                    e(b);
                    ((b17) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).G(j);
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
                e17 b = b();
                if (b != null) {
                    e(b);
                    ((b17) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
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
        e89 e89Var;
        e89 e89Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                e17 b = b();
                if (b != null) {
                    e(b);
                    b17 b17Var = (b17) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    e89Var = new e89(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    e89Var.getClass();
                                    e89Var.c = rating;
                                    break;
                                case 2:
                                    e89Var2 = new e89(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    e89Var = e89Var2;
                                    e89Var.getClass();
                                    e89Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    e89Var = e89.d(rating.getStarRating(), ratingStyle);
                                    e89Var.getClass();
                                    e89Var.c = rating;
                                    break;
                                case 6:
                                    e89Var = e89.c(rating.getPercentRating());
                                    e89Var.getClass();
                                    e89Var.c = rating;
                                    break;
                            }
                            b17Var.K(e89Var);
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
                                    e89Var2 = new e89(ratingStyle, -1.0f);
                                    e89Var = e89Var2;
                                    break;
                                default:
                                    e89Var = null;
                                    break;
                            }
                            e89Var.getClass();
                            e89Var.c = rating;
                            b17Var.K(e89Var);
                            b.d(null);
                        }
                    }
                    e89Var = null;
                    b17Var.K(e89Var);
                    b.d(null);
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = d89.b(rating);
                        if (d89.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, d89.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, d89.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = d89.c(rating);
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
                                    float a2 = d89.a(rating);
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).S();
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).V();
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
                e17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b17) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    ((b17) obj).Y(j);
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
                e17 b = b();
                if (b != null) {
                    e(b);
                    ((b17) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                c17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
