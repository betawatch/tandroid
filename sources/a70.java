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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a70 implements ar6, yt4, bz6 {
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
    public a70(Context context, rm8 rm8Var, final z60 z60Var, boolean z, int i, trb trbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, trbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = z60Var;
        if (rm8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, xd6.M0(2131753741, null), false, trbVar).setOnClickListener(new x60(rm8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, xd6.M0(2131753866, null), false, trbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b3) {
                    case 0:
                        a70Var.m();
                        z60Var2.A(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.A(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.A(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.A(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, xd6.M0(2131753863, null), false, trbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b3) {
                    case 0:
                        a70Var.m();
                        z60Var2.A(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.A(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.A(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.A(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, xd6.M0(2131753865, null), false, trbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b32) {
                    case 0:
                        a70Var.m();
                        z60Var2.A(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.A(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.A(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.A(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? xd6.M0(2131753848, null) : xd6.M0(2131753849, null), false, trbVar).setOnClickListener(new cg(this, context, i, trbVar, z60Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, xd6.M0(2131753847, null), false, trbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b32) {
                    case 0:
                        a70Var.m();
                        z60Var2.A(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.A(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.A(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.A(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (trbVar != null) {
                int i3 = xrb.q7;
                wz wzVar = new wz(b5);
                wz wzVar2 = new wz((byte) 9);
                int P = vsb.P(i3, -1, 0, 0.0f, null);
                wzVar2.a(P, c);
                psb w = vsb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = wzVar;
                w.o = wzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, trbVar);
                    vsb.h(xrb.H8, trbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, rwe.o(-1, 8));
                    v86 v86Var = new v86(context, null);
                    this.e = v86Var;
                    v86Var.setTag(R.id.fit_width_tag, 1);
                    v86Var.setPadding(hl.M(13.0f), 0, hl.M(13.0f), hl.M(8.0f));
                    v86Var.setTextSize(1, 13.0f);
                    vsb.X(v86Var, xrb.E8, null);
                    v86Var.setMovementMethod(LinkMovementMethod.getInstance());
                    vsb.G(v86Var, xrb.J6, null);
                    v86Var.setText(xd6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(v86Var, rwe.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = xrb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // bz6
    public final void a(int i, ada adaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = adaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        vz6 vz6Var = ((v07) this.e).p;
        String str = adaVar.b;
        vz6Var.getClass();
        if (TextUtils.isEmpty(str)) {
            wd6.i("event cannot be null or empty");
        } else {
            ((lz6) vz6Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // bz6
    public final void f(int i, jj8 jj8Var) {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        byte b = yj8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (v07Var.v != b) {
            v07Var.v = b;
            ((lz6) v07Var.p.b).a.setFlags(b | 3);
        }
        v07Var.q0(yj8Var);
    }

    @Override // bz6
    public final void i(int i, wda wdaVar, boolean z, boolean z2, int i2) {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        v07Var.q0(d07Var.t);
    }

    @Override // yt4
    public final void j(Throwable th) {
        if (this != ((v07) ((a70) this.e).e).u) {
            return;
        }
        xjd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((nic) this.b).V;
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        nic nicVar = (nic) this.b;
        if (nicVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (nicVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            zq6 zq6Var = (zq6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            nic nicVar2 = zq6Var.b;
            boolean z = nicVar2.W;
            if (z) {
                nicVar2.W = false;
            }
            hl.d3(new wp6(mediaController, false, false, zq6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((z60) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        yj8Var.H().getClass();
        ((lz6) v07Var.p.b).a.setPlaybackToLocal((yj8Var.m0(21) ? yj8Var.F() : nz.i).b());
    }

    public final void o(lv6 lv6Var) {
        v();
        v07 v07Var = (v07) this.e;
        vz6 vz6Var = v07Var.p;
        if (lv6Var == null) {
            ((lz6) vz6Var.b).a.setRatingType(0);
        } else {
            ((lz6) vz6Var.b).a.setRatingType(s46.e(lv6Var.d.i));
        }
        d07 d07Var = v07Var.j;
        d07Var.t();
        v07Var.q0(d07Var.t);
    }

    @Override // yt4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v07 v07Var = (v07) ((a70) this.e).e;
        if (this != v07Var.u) {
            return;
        }
        v07Var.p.M(s46.b((tv6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        d07 d07Var = v07Var.j;
        egc.X(d07Var.o, new xz6(d07Var, (byte) 0));
    }

    public final void p(int i, yj8 yj8Var) {
        v07 v07Var = (v07) this.e;
        t(yj8Var.T0());
        q(yj8Var.m0(18) ? yj8Var.g0() : tv6.M);
        yj8Var.U0();
        v();
        s(yj8Var.F0());
        r(yj8Var.x0());
        yj8Var.H();
        n();
        byte b = yj8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (v07Var.v != b) {
            v07Var.v = b;
            ((lz6) v07Var.p.b).a.setFlags(b | 3);
        }
        o(yj8Var.S0());
    }

    public final void q(tv6 tv6Var) {
        v07 v07Var = (v07) this.e;
        vz6 vz6Var = v07Var.p;
        CharSequence queueTitle = ((er6) ((bj4) vz6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = tv6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!v07Var.l0()) {
            charSequence = null;
        }
        ((lz6) vz6Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        vz6 vz6Var = ((v07) this.e).p;
        int i2 = s46.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                xjd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        lz6 lz6Var = (lz6) vz6Var.b;
        if (lz6Var.j != b) {
            lz6Var.j = b;
            synchronized (lz6Var.d) {
                int beginBroadcast = lz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = lz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            xjd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        vz6 vz6Var = ((v07) this.e).p;
        int i = s46.a;
        lz6 lz6Var = (lz6) vz6Var.b;
        if (lz6Var.k != z) {
            lz6Var.k = z ? 1 : 0;
            synchronized (lz6Var.d) {
                int beginBroadcast = lz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = lz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            xjd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(xvb xvbVar) {
        w(xvbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            hl.d3(new zd((Object) this, i, (byte) 7));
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
        tv6 tv6Var;
        Uri uri2;
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        lv6 S0 = yj8Var.S0();
        tv6 U0 = yj8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!yj8Var.m0(16) || !yj8Var.P0()) && yj8Var.m0(16)) {
            j2 = yj8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((tv6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        da6 I = d07Var.m.I(U0);
        if (I != null) {
            v07Var.u = null;
            if (!I.isDone()) {
                j = j2;
                uri = uri3;
                tv6Var = U0;
                a70 a70Var = new a70(this, tv6Var, str, uri, j);
                str = str;
                v07Var.u = a70Var;
                Handler handler = d07Var.l;
                Objects.requireNonNull(handler);
                I.b(new zt4((Object) I, (Object) a70Var, (byte) 0), new h40(handler, (byte) 1));
                v07Var.p.M(s46.b(tv6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) zre.a(I);
            } catch (CancellationException | ExecutionException e) {
                xjd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        tv6Var = U0;
        v07Var.p.M(s46.b(tv6Var, str, uri, j, bitmap));
    }

    public final void w(xvb xvbVar) {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        if (!v07Var.l0() || xvbVar.p()) {
            v07Var.p.P(null);
            return;
        }
        int i = s46.a;
        ArrayList arrayList = new ArrayList();
        wvb wvbVar = new wvb();
        for (int i2 = 0; i2 < xvbVar.o(); i2++) {
            arrayList.add(xvbVar.m(i2, wvbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        t07 t07Var = new t07(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((lv6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                t07Var.run();
            } else {
                da6 R = d07Var.m.R(bArr);
                arrayList2.add(R);
                Handler handler = d07Var.l;
                Objects.requireNonNull(handler);
                R.b(t07Var, new h40(handler, (byte) 1));
            }
        }
    }

    @Override // bz6
    public final void e() {
    }

    @Override // bz6
    public final void b(int i) {
    }

    @Override // bz6
    public final void d(int i, z46 z46Var) {
    }

    @Override // bz6
    public final void g(int i, zda zdaVar) {
    }

    @Override // bz6
    public final void c(int i, int i2, int i3) {
    }

    @Override // bz6
    public final void h(int i, uj8 uj8Var, jj8 jj8Var, boolean z, boolean z2) {
    }

    public a70(v07 v07Var) {
        this.e = v07Var;
        this.b = tv6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a70(a70 a70Var, tv6 tv6Var, String str, Uri uri, long j) {
        this.e = a70Var;
        this.b = tv6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a70(MediaController mediaController, nic nicVar, File file, zq6 zq6Var) {
        this.e = mediaController;
        this.b = nicVar;
        this.c = file;
        this.d = zq6Var;
        this.a = 0L;
    }
}
