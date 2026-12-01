// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k70 implements yr6, vu4, a07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k70(Context context, wn8 wn8Var, final j70 j70Var, boolean z, int i, ysb ysbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, ysbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = j70Var;
        if (wn8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ve6.M0(2131753741, null), false, ysbVar).setOnClickListener(new h70(wn8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, ve6.M0(2131753866, null), false, ysbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
            public final /* synthetic */ k70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                j70 j70Var2 = j70Var;
                k70 k70Var = this.b;
                switch (b3) {
                    case 0:
                        k70Var.m();
                        j70Var2.E(86400, 70);
                        break;
                    case 1:
                        k70Var.m();
                        j70Var2.E(604800, 70);
                        break;
                    case 2:
                        k70Var.m();
                        j70Var2.E(2678400, 70);
                        break;
                    default:
                        k70Var.m();
                        j70Var2.E(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, ve6.M0(2131753863, null), false, ysbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
            public final /* synthetic */ k70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                j70 j70Var2 = j70Var;
                k70 k70Var = this.b;
                switch (b3) {
                    case 0:
                        k70Var.m();
                        j70Var2.E(86400, 70);
                        break;
                    case 1:
                        k70Var.m();
                        j70Var2.E(604800, 70);
                        break;
                    case 2:
                        k70Var.m();
                        j70Var2.E(2678400, 70);
                        break;
                    default:
                        k70Var.m();
                        j70Var2.E(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, ve6.M0(2131753865, null), false, ysbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
            public final /* synthetic */ k70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                j70 j70Var2 = j70Var;
                k70 k70Var = this.b;
                switch (b32) {
                    case 0:
                        k70Var.m();
                        j70Var2.E(86400, 70);
                        break;
                    case 1:
                        k70Var.m();
                        j70Var2.E(604800, 70);
                        break;
                    case 2:
                        k70Var.m();
                        j70Var2.E(2678400, 70);
                        break;
                    default:
                        k70Var.m();
                        j70Var2.E(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? ve6.M0(2131753848, null) : ve6.M0(2131753849, null), false, ysbVar).setOnClickListener(new bg(this, context, i, ysbVar, j70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, ve6.M0(2131753847, null), false, ysbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: i70
            public final /* synthetic */ k70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                j70 j70Var2 = j70Var;
                k70 k70Var = this.b;
                switch (b32) {
                    case 0:
                        k70Var.m();
                        j70Var2.E(86400, 70);
                        break;
                    case 1:
                        k70Var.m();
                        j70Var2.E(604800, 70);
                        break;
                    case 2:
                        k70Var.m();
                        j70Var2.E(2678400, 70);
                        break;
                    default:
                        k70Var.m();
                        j70Var2.E(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (ysbVar != null) {
                int i3 = ctb.q7;
                i00 i00Var = new i00(b5);
                i00 i00Var2 = new i00((byte) 9);
                int P = aub.P(i3, -1, 0, 0.0f, null);
                i00Var2.a(P, c);
                utb w = aub.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = i00Var;
                w.o = i00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, ysbVar);
                    aub.h(ctb.H8, ysbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, uxe.o(-1, 8));
                    t96 t96Var = new t96(context, null);
                    this.e = t96Var;
                    t96Var.setTag(R.id.fit_width_tag, 1);
                    t96Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), gl.M(8.0f));
                    t96Var.setTextSize(1, 13.0f);
                    aub.X(t96Var, ctb.E8, null);
                    t96Var.setMovementMethod(LinkMovementMethod.getInstance());
                    aub.G(t96Var, ctb.J6, null);
                    t96Var.setText(ve6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(t96Var, uxe.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = ctb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // a07
    public final void a(int i, eea eeaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = eeaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        u07 u07Var = ((u17) this.e).p;
        String str = eeaVar.b;
        u07Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ue6.j("event cannot be null or empty");
        } else {
            ((k07) u07Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // a07
    public final void f(int i, nk8 nk8Var) {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        byte b = cl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (u17Var.v != b) {
            u17Var.v = b;
            ((k07) u17Var.p.b).a.setFlags(b | 3);
        }
        u17Var.q0(cl8Var);
    }

    @Override // a07
    public final void i(int i, afa afaVar, boolean z, boolean z2, int i2) {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        u17Var.q0(c17Var.t);
    }

    public final boolean j() {
        return ((sjc) this.b).V;
    }

    @Override // vu4
    public final void k(Throwable th) {
        if (this != ((u17) ((k70) this.e).e).u) {
            return;
        }
        ald.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        sjc sjcVar = (sjc) this.b;
        if (sjcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (sjcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            xr6 xr6Var = (xr6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            sjc sjcVar2 = xr6Var.b;
            boolean z = sjcVar2.W;
            if (z) {
                sjcVar2.W = false;
            }
            gl.d3(new uq6(mediaController, false, false, xr6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((j70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        cl8Var.H().getClass();
        ((k07) u17Var.p.b).a.setPlaybackToLocal((cl8Var.m0(21) ? cl8Var.F() : a00.i).b());
    }

    public final void o(jw6 jw6Var) {
        v();
        u17 u17Var = (u17) this.e;
        u07 u07Var = u17Var.p;
        if (jw6Var == null) {
            ((k07) u07Var.b).a.setRatingType(0);
        } else {
            ((k07) u07Var.b).a.setRatingType(q56.e(jw6Var.d.i));
        }
        c17 c17Var = u17Var.j;
        c17Var.t();
        u17Var.q0(c17Var.t);
    }

    @Override // vu4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        u17 u17Var = (u17) ((k70) this.e).e;
        if (this != u17Var.u) {
            return;
        }
        u17Var.p.T(q56.b((rw6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        c17 c17Var = u17Var.j;
        jhc.X(c17Var.o, new w07(c17Var, (byte) 0));
    }

    public final void p(int i, cl8 cl8Var) {
        u17 u17Var = (u17) this.e;
        t(cl8Var.T0());
        q(cl8Var.m0(18) ? cl8Var.g0() : rw6.M);
        cl8Var.U0();
        v();
        s(cl8Var.F0());
        r(cl8Var.x0());
        cl8Var.H();
        n();
        byte b = cl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (u17Var.v != b) {
            u17Var.v = b;
            ((k07) u17Var.p.b).a.setFlags(b | 3);
        }
        o(cl8Var.S0());
    }

    public final void q(rw6 rw6Var) {
        u17 u17Var = (u17) this.e;
        u07 u07Var = u17Var.p;
        CharSequence queueTitle = ((cs6) ((uh4) u07Var.c).b).a.getQueueTitle();
        CharSequence charSequence = rw6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!u17Var.l0()) {
            charSequence = null;
        }
        ((k07) u07Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        u07 u07Var = ((u17) this.e).p;
        int i2 = q56.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                ald.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        k07 k07Var = (k07) u07Var.b;
        if (k07Var.j != b) {
            k07Var.j = b;
            synchronized (k07Var.d) {
                int beginBroadcast = k07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((kn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            ald.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void s(boolean z) {
        u07 u07Var = ((u17) this.e).p;
        int i = q56.a;
        k07 k07Var = (k07) u07Var.b;
        if (k07Var.k != z) {
            k07Var.k = z ? 1 : 0;
            synchronized (k07Var.d) {
                int beginBroadcast = k07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((kn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            ald.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(cxb cxbVar) {
        w(cxbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            gl.d3(new yd((Object) this, i, (byte) 7));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    public final void v() {
        long j;
        Uri uri;
        rw6 rw6Var;
        Uri uri2;
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        jw6 S0 = cl8Var.S0();
        rw6 U0 = cl8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!cl8Var.m0(16) || !cl8Var.P0()) && cl8Var.m0(16)) {
            j2 = cl8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((rw6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        bb6 G = c17Var.m.G(U0);
        if (G != null) {
            u17Var.u = null;
            if (!G.isDone()) {
                j = j2;
                uri = uri3;
                rw6Var = U0;
                k70 k70Var = new k70(this, rw6Var, str, uri, j);
                str = str;
                u17Var.u = k70Var;
                Handler handler = c17Var.l;
                Objects.requireNonNull(handler);
                G.b(new wu4((Object) G, (Object) k70Var, (byte) 0), new r40(handler, (byte) 1));
                u17Var.p.T(q56.b(rw6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) ete.a(G);
            } catch (CancellationException | ExecutionException e) {
                ald.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        rw6Var = U0;
        u17Var.p.T(q56.b(rw6Var, str, uri, j, bitmap));
    }

    public final void w(cxb cxbVar) {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        if (!u17Var.l0() || cxbVar.p()) {
            u17Var.p.W(null);
            return;
        }
        int i = q56.a;
        ArrayList arrayList = new ArrayList();
        bxb bxbVar = new bxb();
        for (int i2 = 0; i2 < cxbVar.o(); i2++) {
            arrayList.add(cxbVar.m(i2, bxbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        s17 s17Var = new s17(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((jw6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                s17Var.run();
            } else {
                bb6 O = c17Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = c17Var.l;
                Objects.requireNonNull(handler);
                O.b(s17Var, new r40(handler, (byte) 1));
            }
        }
    }

    @Override // a07
    public final void e() {
    }

    @Override // a07
    public final void b(int i) {
    }

    @Override // a07
    public final void d(int i, x56 x56Var) {
    }

    @Override // a07
    public final void g(int i, dfa dfaVar) {
    }

    @Override // a07
    public final void c(int i, int i2, int i3) {
    }

    @Override // a07
    public final void h(int i, yk8 yk8Var, nk8 nk8Var, boolean z, boolean z2) {
    }

    public k70(u17 u17Var) {
        this.e = u17Var;
        this.b = rw6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public k70(k70 k70Var, rw6 rw6Var, String str, Uri uri, long j) {
        this.e = k70Var;
        this.b = rw6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public k70(MediaController mediaController, sjc sjcVar, File file, xr6 xr6Var) {
        this.e = mediaController;
        this.b = sjcVar;
        this.c = file;
        this.d = xr6Var;
        this.a = 0L;
    }
}
