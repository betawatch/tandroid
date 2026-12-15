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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h37 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        koc kocVar;
        l37 b = b();
        if (b == null) {
            return;
        }
        Bundle o = pmc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    u37 u37Var = b.c;
                    xq5 a = u37Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (u37Var.a) {
                        try {
                            kocVar = u37Var.d;
                        } finally {
                        }
                    }
                    if (kocVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(kocVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((i37) this.b).c((ty6) l3f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), ty6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((i37) this.b).d((ty6) l3f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), ty6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((i37) this.b).E((ty6) l3f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), ty6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    t37 t37Var = (i < 0 || i >= arrayList.size()) ? null : (t37) arrayList.get(i);
                    if (t37Var != null) {
                        ((i37) this.b).E(t37Var.a);
                    }
                }
            } else {
                ((i37) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            lqd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(j37 j37Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = j37Var.a;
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
        j37Var.e(new x47(str, -1, -1));
    }

    public static void e(l37 l37Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = l37Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                lqd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        l37Var.d(new w47(str, -1, -1));
    }

    public final j37 a() {
        j37 j37Var;
        synchronized (((i37) this.b).b) {
            j37Var = (j37) ((i37) this.b).d.get();
        }
        if (j37Var == null || ((i37) this.b) != j37Var.b()) {
            return null;
        }
        return j37Var;
    }

    public final l37 b() {
        l37 l37Var;
        synchronized (((i37) this.b).b) {
            l37Var = (l37) ((i37) this.b).d.get();
        }
        if (l37Var == null || ((i37) this.b) != l37Var.b()) {
            return null;
        }
        return l37Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        koc kocVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            yq5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    kocVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (kocVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(kocVar));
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
                i37 i37Var = (i37) obj;
                l37 b2 = b();
                if (b2 != null) {
                    Bundle o = pmc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                i37Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), pmc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            i37Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                i37Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), pmc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                i37Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), pmc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                i37Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), pmc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                i37Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                i37Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                xb9 xb9Var = (xb9) l3f.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), xb9.CREATOR);
                                pmc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                i37Var.L(xb9Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            i37Var.g(str, o);
                        } else if (o != null) {
                            i37Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        lqd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                i37 i37Var2 = (i37) obj;
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            w37.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                w37.D(bundle2);
                                i37Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                w37.D(bundle3);
                                i37Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                w37.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                i37Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                i37Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                w37.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                i37Var2.f(str);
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
                l37 b = b();
                if (b != null) {
                    e(b);
                    ((i37) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((i37) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((i37) obj).i(intent);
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).k();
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).n();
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
                l37 b2 = b();
                if (b2 != null) {
                    Bundle o = pmc.o(bundle);
                    e(b2);
                    ((i37) obj).q(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    ((i37) obj).q(str, bundle);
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
                l37 b2 = b();
                if (b2 != null) {
                    Bundle o = pmc.o(bundle);
                    e(b2);
                    ((i37) obj).u(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    ((i37) obj).t(str);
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
                l37 b = b();
                if (b != null) {
                    Bundle o = pmc.o(bundle);
                    e(b);
                    ((i37) this.b).v(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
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
                l37 b = b();
                if (b != null) {
                    e(b);
                    ((i37) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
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
                l37 b2 = b();
                if (b2 != null) {
                    Bundle o = pmc.o(bundle);
                    e(b2);
                    ((i37) obj).x(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    ((i37) obj).x(str, bundle);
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
                l37 b2 = b();
                if (b2 != null) {
                    Bundle o = pmc.o(bundle);
                    e(b2);
                    ((i37) obj).A(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
                    d(a);
                    ((i37) obj).A(str, bundle);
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
                l37 b = b();
                if (b != null) {
                    Bundle o = pmc.o(bundle);
                    e(b);
                    ((i37) this.b).D(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    w37.D(bundle);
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
                l37 b = b();
                if (b != null) {
                    e(b);
                    ((i37) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).G(j);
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
                l37 b = b();
                if (b != null) {
                    e(b);
                    ((i37) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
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
        xb9 xb9Var;
        xb9 xb9Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                l37 b = b();
                if (b != null) {
                    e(b);
                    i37 i37Var = (i37) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    xb9Var = new xb9(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    xb9Var.getClass();
                                    xb9Var.c = rating;
                                    break;
                                case 2:
                                    xb9Var2 = new xb9(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    xb9Var = xb9Var2;
                                    xb9Var.getClass();
                                    xb9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    xb9Var = xb9.d(rating.getStarRating(), ratingStyle);
                                    xb9Var.getClass();
                                    xb9Var.c = rating;
                                    break;
                                case 6:
                                    xb9Var = xb9.c(rating.getPercentRating());
                                    xb9Var.getClass();
                                    xb9Var.c = rating;
                                    break;
                            }
                            i37Var.K(xb9Var);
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
                                    xb9Var2 = new xb9(ratingStyle, -1.0f);
                                    xb9Var = xb9Var2;
                                    break;
                                default:
                                    xb9Var = null;
                                    break;
                            }
                            xb9Var.getClass();
                            xb9Var.c = rating;
                            i37Var.K(xb9Var);
                            b.d(null);
                        }
                    }
                    xb9Var = null;
                    i37Var.K(xb9Var);
                    b.d(null);
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = wb9.b(rating);
                        if (wb9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, wb9.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, wb9.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = wb9.c(rating);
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
                                    float a2 = wb9.a(rating);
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).S();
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).V();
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
                l37 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((i37) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    ((i37) obj).Y(j);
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
                l37 b = b();
                if (b != null) {
                    e(b);
                    ((i37) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                j37 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
