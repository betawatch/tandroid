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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q97 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        phe pheVar;
        u97 b = b();
        if (b == null) {
            return;
        }
        Bundle p = ufe.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    da7 da7Var = b.c;
                    nw5 a = da7Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (da7Var.a) {
                        try {
                            pheVar = da7Var.d;
                        } finally {
                        }
                    }
                    if (pheVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(pheVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((r97) this.b).c((f57) nyg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), f57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((r97) this.b).d((f57) nyg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), f57.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((r97) this.b).E((f57) nyg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), f57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    ca7 ca7Var = (i < 0 || i >= arrayList.size()) ? null : (ca7) arrayList.get(i);
                    if (ca7Var != null) {
                        ((r97) this.b).E(ca7Var.a);
                    }
                }
            } else {
                ((r97) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            flf.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(s97 s97Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = s97Var.a;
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
        s97Var.e(new gb7(str, -1, -1));
    }

    public static void e(u97 u97Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = u97Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                flf.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        u97Var.d(new fb7(str, -1, -1));
    }

    public final s97 a() {
        s97 s97Var;
        synchronized (((r97) this.b).b) {
            s97Var = (s97) ((r97) this.b).d.get();
        }
        if (s97Var == null || ((r97) this.b) != s97Var.b()) {
            return null;
        }
        return s97Var;
    }

    public final u97 b() {
        u97 u97Var;
        synchronized (((r97) this.b).b) {
            u97Var = (u97) ((r97) this.b).d.get();
        }
        if (u97Var == null || ((r97) this.b) != u97Var.b()) {
            return null;
        }
        return u97Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        phe pheVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            ow5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    pheVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (pheVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(pheVar));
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
                r97 r97Var = (r97) obj;
                u97 b2 = b();
                if (b2 != null) {
                    Bundle p = ufe.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                r97Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ufe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            r97Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                r97Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ufe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                r97Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ufe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                r97Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ufe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                r97Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                r97Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                kj9 kj9Var = (kj9) nyg.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), kj9.CREATOR);
                                ufe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                r97Var.L(kj9Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            r97Var.g(str, p);
                        } else if (p != null) {
                            r97Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        flf.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                r97 r97Var2 = (r97) obj;
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            fa7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                fa7.B(bundle2);
                                r97Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                fa7.B(bundle3);
                                r97Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                fa7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                r97Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                r97Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                fa7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                r97Var2.f(str);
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
                u97 b = b();
                if (b != null) {
                    e(b);
                    ((r97) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((r97) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((r97) obj).i(intent);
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).k();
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).n();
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
                u97 b2 = b();
                if (b2 != null) {
                    Bundle p = ufe.p(bundle);
                    e(b2);
                    ((r97) obj).q(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    ((r97) obj).q(str, bundle);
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
                u97 b2 = b();
                if (b2 != null) {
                    Bundle p = ufe.p(bundle);
                    e(b2);
                    ((r97) obj).u(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    ((r97) obj).t(str);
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
                u97 b = b();
                if (b != null) {
                    Bundle p = ufe.p(bundle);
                    e(b);
                    ((r97) this.b).v(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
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
                u97 b = b();
                if (b != null) {
                    e(b);
                    ((r97) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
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
                u97 b2 = b();
                if (b2 != null) {
                    Bundle p = ufe.p(bundle);
                    e(b2);
                    ((r97) obj).x(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    ((r97) obj).x(str, bundle);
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
                u97 b2 = b();
                if (b2 != null) {
                    Bundle p = ufe.p(bundle);
                    e(b2);
                    ((r97) obj).A(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
                    d(a);
                    ((r97) obj).A(str, bundle);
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
                u97 b = b();
                if (b != null) {
                    Bundle p = ufe.p(bundle);
                    e(b);
                    ((r97) this.b).D(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    fa7.B(bundle);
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
                u97 b = b();
                if (b != null) {
                    e(b);
                    ((r97) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).G(j);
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
                u97 b = b();
                if (b != null) {
                    e(b);
                    ((r97) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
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
        kj9 kj9Var;
        kj9 kj9Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                u97 b = b();
                if (b != null) {
                    e(b);
                    r97 r97Var = (r97) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    kj9Var = new kj9(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    kj9Var.getClass();
                                    kj9Var.c = rating;
                                    break;
                                case 2:
                                    kj9Var2 = new kj9(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    kj9Var = kj9Var2;
                                    kj9Var.getClass();
                                    kj9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    kj9Var = kj9.d(rating.getStarRating(), ratingStyle);
                                    kj9Var.getClass();
                                    kj9Var.c = rating;
                                    break;
                                case 6:
                                    kj9Var = kj9.c(rating.getPercentRating());
                                    kj9Var.getClass();
                                    kj9Var.c = rating;
                                    break;
                            }
                            r97Var.K(kj9Var);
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
                                    kj9Var2 = new kj9(ratingStyle, -1.0f);
                                    kj9Var = kj9Var2;
                                    break;
                                default:
                                    kj9Var = null;
                                    break;
                            }
                            kj9Var.getClass();
                            kj9Var.c = rating;
                            r97Var.K(kj9Var);
                            b.d(null);
                        }
                    }
                    kj9Var = null;
                    r97Var.K(kj9Var);
                    b.d(null);
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = jj9.b(rating);
                        if (jj9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, jj9.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, jj9.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = jj9.c(rating);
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
                                    float a2 = jj9.a(rating);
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).S();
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).V();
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
                u97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r97) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    ((r97) obj).Y(j);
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
                u97 b = b();
                if (b != null) {
                    e(b);
                    ((r97) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                s97 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
