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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class f07 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        hjc hjcVar;
        j07 b = b();
        if (b == null) {
            return;
        }
        Bundle o = mhc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    s07 s07Var = b.c;
                    nn5 a = s07Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (s07Var.a) {
                        try {
                            hjcVar = s07Var.d;
                        } finally {
                        }
                    }
                    if (hjcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(hjcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((g07) this.b).c((qv6) bye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((g07) this.b).d((qv6) bye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((g07) this.b).E((qv6) bye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    r07 r07Var = (i < 0 || i >= arrayList.size()) ? null : (r07) arrayList.get(i);
                    if (r07Var != null) {
                        ((g07) this.b).E(r07Var.a);
                    }
                }
            } else {
                ((g07) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            bld.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(h07 h07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = h07Var.a;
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
        h07Var.e(new v17(str, -1, -1));
    }

    public static void e(j07 j07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = j07Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                bld.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        j07Var.d(new u17(str, -1, -1));
    }

    public final h07 a() {
        h07 h07Var;
        synchronized (((g07) this.b).b) {
            h07Var = (h07) ((g07) this.b).d.get();
        }
        if (h07Var == null || ((g07) this.b) != h07Var.b()) {
            return null;
        }
        return h07Var;
    }

    public final j07 b() {
        j07 j07Var;
        synchronized (((g07) this.b).b) {
            j07Var = (j07) ((g07) this.b).d.get();
        }
        if (j07Var == null || ((g07) this.b) != j07Var.b()) {
            return null;
        }
        return j07Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        hjc hjcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            on5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    hjcVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (hjcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(hjcVar));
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
                g07 g07Var = (g07) obj;
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = mhc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                g07Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), mhc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            g07Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                g07Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), mhc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                g07Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), mhc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                g07Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), mhc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                g07Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                g07Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                m79 m79Var = (m79) bye.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), m79.CREATOR);
                                mhc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                g07Var.L(m79Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            g07Var.g(str, o);
                        } else if (o != null) {
                            g07Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        bld.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                g07 g07Var2 = (g07) obj;
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                u07.E(bundle2);
                                g07Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                u07.E(bundle3);
                                g07Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                g07Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                g07Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                g07Var2.f(str);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((g07) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((g07) obj).i(intent);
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).k();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).n();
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = mhc.o(bundle);
                    e(b2);
                    ((g07) obj).q(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).q(str, bundle);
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = mhc.o(bundle);
                    e(b2);
                    ((g07) obj).u(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).t(str);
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
                j07 b = b();
                if (b != null) {
                    Bundle o = mhc.o(bundle);
                    e(b);
                    ((g07) this.b).v(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = mhc.o(bundle);
                    e(b2);
                    ((g07) obj).x(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).x(str, bundle);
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = mhc.o(bundle);
                    e(b2);
                    ((g07) obj).A(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).A(str, bundle);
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
                j07 b = b();
                if (b != null) {
                    Bundle o = mhc.o(bundle);
                    e(b);
                    ((g07) this.b).D(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).G(j);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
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
        m79 m79Var;
        m79 m79Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                j07 b = b();
                if (b != null) {
                    e(b);
                    g07 g07Var = (g07) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    m79Var = new m79(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    m79Var.getClass();
                                    m79Var.c = rating;
                                    break;
                                case 2:
                                    m79Var2 = new m79(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    m79Var = m79Var2;
                                    m79Var.getClass();
                                    m79Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    m79Var = m79.d(rating.getStarRating(), ratingStyle);
                                    m79Var.getClass();
                                    m79Var.c = rating;
                                    break;
                                case 6:
                                    m79Var = m79.c(rating.getPercentRating());
                                    m79Var.getClass();
                                    m79Var.c = rating;
                                    break;
                            }
                            g07Var.K(m79Var);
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
                                    m79Var2 = new m79(ratingStyle, -1.0f);
                                    m79Var = m79Var2;
                                    break;
                                default:
                                    m79Var = null;
                                    break;
                            }
                            m79Var.getClass();
                            m79Var.c = rating;
                            g07Var.K(m79Var);
                            b.d(null);
                        }
                    }
                    m79Var = null;
                    g07Var.K(m79Var);
                    b.d(null);
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = l79.b(rating);
                        if (l79.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, l79.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, l79.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = l79.c(rating);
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
                                    float a2 = l79.a(rating);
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).S();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).V();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).Y(j);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
