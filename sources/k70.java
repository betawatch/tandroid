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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k70 implements xr6, uu4, zz6 {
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
    public k70(Context context, xn8 xn8Var, final j70 j70Var, boolean z, int i, atb atbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, atbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = j70Var;
        if (xn8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ue6.M0(2131753741, null), false, atbVar).setOnClickListener(new h70(xn8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, ue6.M0(2131753866, null), false, atbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, ue6.M0(2131753863, null), false, atbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, ue6.M0(2131753865, null), false, atbVar).setOnClickListener(new View.OnClickListener(this) { // from class: i70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? ue6.M0(2131753848, null) : ue6.M0(2131753849, null), false, atbVar).setOnClickListener(new bg(this, context, i, atbVar, j70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, ue6.M0(2131753847, null), false, atbVar);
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
            if (atbVar != null) {
                int i3 = etb.q7;
                i00 i00Var = new i00(b5);
                i00 i00Var2 = new i00((byte) 9);
                int P = cub.P(i3, -1, 0, 0.0f, null);
                i00Var2.a(P, c);
                wtb w = cub.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = i00Var;
                w.o = i00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, atbVar);
                    cub.h(etb.H8, atbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, vxe.o(-1, 8));
                    t96 t96Var = new t96(context, null);
                    this.e = t96Var;
                    t96Var.setTag(R.id.fit_width_tag, 1);
                    t96Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), gl.M(8.0f));
                    t96Var.setTextSize(1, 13.0f);
                    cub.X(t96Var, etb.E8, null);
                    t96Var.setMovementMethod(LinkMovementMethod.getInstance());
                    cub.G(t96Var, etb.J6, null);
                    t96Var.setText(ue6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(t96Var, vxe.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = etb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // zz6
    public final void a(int i, fea feaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = feaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        t07 t07Var = ((t17) this.e).p;
        String str = feaVar.b;
        t07Var.getClass();
        if (TextUtils.isEmpty(str)) {
            te6.i("event cannot be null or empty");
        } else {
            ((j07) t07Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // zz6
    public final void f(int i, pk8 pk8Var) {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        byte b = el8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (t17Var.v != b) {
            t17Var.v = b;
            ((j07) t17Var.p.b).a.setFlags(b | 3);
        }
        t17Var.q0(el8Var);
    }

    @Override // zz6
    public final void i(int i, bfa bfaVar, boolean z, boolean z2, int i2) {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        t17Var.q0(b17Var.t);
    }

    @Override // uu4
    public final void j(Throwable th) {
        if (this != ((t17) ((k70) this.e).e).u) {
            return;
        }
        bld.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((vjc) this.b).V;
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        vjc vjcVar = (vjc) this.b;
        if (vjcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (vjcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            wr6 wr6Var = (wr6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            vjc vjcVar2 = wr6Var.b;
            boolean z = vjcVar2.W;
            if (z) {
                vjcVar2.W = false;
            }
            gl.d3(new tq6(mediaController, false, false, wr6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((j70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        el8Var.H().getClass();
        ((j07) t17Var.p.b).a.setPlaybackToLocal((el8Var.m0(21) ? el8Var.F() : a00.i).b());
    }

    public final void o(iw6 iw6Var) {
        v();
        t17 t17Var = (t17) this.e;
        t07 t07Var = t17Var.p;
        if (iw6Var == null) {
            ((j07) t07Var.b).a.setRatingType(0);
        } else {
            ((j07) t07Var.b).a.setRatingType(p56.e(iw6Var.d.i));
        }
        b17 b17Var = t17Var.j;
        b17Var.t();
        t17Var.q0(b17Var.t);
    }

    @Override // uu4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        t17 t17Var = (t17) ((k70) this.e).e;
        if (this != t17Var.u) {
            return;
        }
        t17Var.p.T(p56.b((qw6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        b17 b17Var = t17Var.j;
        mhc.X(b17Var.o, new v07(b17Var, (byte) 0));
    }

    public final void p(int i, el8 el8Var) {
        t17 t17Var = (t17) this.e;
        t(el8Var.T0());
        q(el8Var.m0(18) ? el8Var.g0() : qw6.M);
        el8Var.U0();
        v();
        s(el8Var.F0());
        r(el8Var.x0());
        el8Var.H();
        n();
        byte b = el8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (t17Var.v != b) {
            t17Var.v = b;
            ((j07) t17Var.p.b).a.setFlags(b | 3);
        }
        o(el8Var.S0());
    }

    public final void q(qw6 qw6Var) {
        t17 t17Var = (t17) this.e;
        t07 t07Var = t17Var.p;
        CharSequence queueTitle = ((bs6) ((th4) t07Var.c).b).a.getQueueTitle();
        CharSequence charSequence = qw6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!t17Var.l0()) {
            charSequence = null;
        }
        ((j07) t07Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        t07 t07Var = ((t17) this.e).p;
        int i2 = p56.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                bld.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        j07 j07Var = (j07) t07Var.b;
        if (j07Var.j != b) {
            j07Var.j = b;
            synchronized (j07Var.d) {
                int beginBroadcast = j07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = j07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bld.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        t07 t07Var = ((t17) this.e).p;
        int i = p56.a;
        j07 j07Var = (j07) t07Var.b;
        if (j07Var.k != z) {
            j07Var.k = z ? 1 : 0;
            synchronized (j07Var.d) {
                int beginBroadcast = j07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = j07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bld.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(exb exbVar) {
        w(exbVar);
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
        qw6 qw6Var;
        Uri uri2;
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        iw6 S0 = el8Var.S0();
        qw6 U0 = el8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!el8Var.m0(16) || !el8Var.P0()) && el8Var.m0(16)) {
            j2 = el8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((qw6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        bb6 G = b17Var.m.G(U0);
        if (G != null) {
            t17Var.u = null;
            if (!G.isDone()) {
                j = j2;
                uri = uri3;
                qw6Var = U0;
                k70 k70Var = new k70(this, qw6Var, str, uri, j);
                str = str;
                t17Var.u = k70Var;
                Handler handler = b17Var.l;
                Objects.requireNonNull(handler);
                G.b(new vu4((Object) G, (Object) k70Var, (byte) 0), new r40(handler, (byte) 1));
                t17Var.p.T(p56.b(qw6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) fte.a(G);
            } catch (CancellationException | ExecutionException e) {
                bld.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        qw6Var = U0;
        t17Var.p.T(p56.b(qw6Var, str, uri, j, bitmap));
    }

    public final void w(exb exbVar) {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        if (!t17Var.l0() || exbVar.p()) {
            t17Var.p.W(null);
            return;
        }
        int i = p56.a;
        ArrayList arrayList = new ArrayList();
        dxb dxbVar = new dxb();
        for (int i2 = 0; i2 < exbVar.o(); i2++) {
            arrayList.add(exbVar.m(i2, dxbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        r17 r17Var = new r17(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((iw6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                r17Var.run();
            } else {
                bb6 O = b17Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = b17Var.l;
                Objects.requireNonNull(handler);
                O.b(r17Var, new r40(handler, (byte) 1));
            }
        }
    }

    @Override // zz6
    public final void e() {
    }

    @Override // zz6
    public final void b(int i) {
    }

    @Override // zz6
    public final void d(int i, w56 w56Var) {
    }

    @Override // zz6
    public final void g(int i, efa efaVar) {
    }

    @Override // zz6
    public final void c(int i, int i2, int i3) {
    }

    @Override // zz6
    public final void h(int i, al8 al8Var, pk8 pk8Var, boolean z, boolean z2) {
    }

    public k70(t17 t17Var) {
        this.e = t17Var;
        this.b = qw6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public k70(k70 k70Var, qw6 qw6Var, String str, Uri uri, long j) {
        this.e = k70Var;
        this.b = qw6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public k70(MediaController mediaController, vjc vjcVar, File file, wr6 wr6Var) {
        this.e = mediaController;
        this.b = vjcVar;
        this.c = file;
        this.d = wr6Var;
        this.a = 0L;
    }
}
