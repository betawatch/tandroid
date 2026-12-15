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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j80 implements av6, vw4, a37 {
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
    public j80(Context context, bs8 bs8Var, final i80 i80Var, boolean z, int i, ayb aybVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, aybVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = i80Var;
        if (bs8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ii6.M0(2131753742, null), false, aybVar).setOnClickListener(new g80(bs8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, ii6.M0(2131753867, null), false, aybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
            public final /* synthetic */ j80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                i80 i80Var2 = i80Var;
                j80 j80Var = this.b;
                switch (b3) {
                    case 0:
                        j80Var.m();
                        i80Var2.v(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.v(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.v(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.v(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, ii6.M0(2131753864, null), false, aybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
            public final /* synthetic */ j80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                i80 i80Var2 = i80Var;
                j80 j80Var = this.b;
                switch (b3) {
                    case 0:
                        j80Var.m();
                        i80Var2.v(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.v(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.v(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.v(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, ii6.M0(2131753866, null), false, aybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
            public final /* synthetic */ j80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                i80 i80Var2 = i80Var;
                j80 j80Var = this.b;
                switch (b32) {
                    case 0:
                        j80Var.m();
                        i80Var2.v(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.v(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.v(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.v(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? ii6.M0(2131753849, null) : ii6.M0(2131753850, null), false, aybVar).setOnClickListener(new wg(this, context, i, aybVar, i80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, ii6.M0(2131753848, null), false, aybVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: h80
            public final /* synthetic */ j80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                i80 i80Var2 = i80Var;
                j80 j80Var = this.b;
                switch (b32) {
                    case 0:
                        j80Var.m();
                        i80Var2.v(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.v(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.v(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.v(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (aybVar != null) {
                int i3 = eyb.k7;
                g10 g10Var = new g10(b5);
                g10 g10Var2 = new g10((byte) 9);
                int P = gzb.P(i3, -1, 0, 0.0f, null);
                g10Var2.e(P, c);
                azb w = gzb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = g10Var;
                w.o = g10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, aybVar);
                    gzb.h(eyb.B8, aybVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, j3f.o(-1, 8));
                    gd6 gd6Var = new gd6(context, null);
                    this.e = gd6Var;
                    gd6Var.setTag(R.id.fit_width_tag, 1);
                    gd6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    gd6Var.setTextSize(1, 13.0f);
                    gzb.X(gd6Var, eyb.y8, null);
                    gd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    gzb.G(gd6Var, eyb.D6, null);
                    gd6Var.setText(ii6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(gd6Var, j3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = eyb.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // a37
    public final void a(int i, nia niaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = niaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        v37 v37Var = ((v47) this.e).p;
        String str = niaVar.b;
        v37Var.getClass();
        if (TextUtils.isEmpty(str)) {
            hi6.j("event cannot be null or empty");
        } else {
            ((l37) v37Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // a37
    public final void f(int i, uo8 uo8Var) {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        byte b = jp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        v47Var.q0(jp8Var);
    }

    @Override // a37
    public final void i(int i, jja jjaVar, boolean z, boolean z2, int i2) {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        v47Var.q0(e47Var.t);
    }

    public final boolean j() {
        return ((zoc) this.b).V;
    }

    public final void k(long j, float f) {
        File file = (File) this.c;
        zoc zocVar = (zoc) this.b;
        if (zocVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (zocVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            zu6 zu6Var = (zu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            zoc zocVar2 = zu6Var.b;
            boolean z = zocVar2.W;
            if (z) {
                zocVar2.W = false;
            }
            bm.f3(new bu6(mediaController, false, false, zu6Var, file, f, 0L, z, length));
        }
    }

    @Override // vw4
    public final void l(Throwable th) {
        if (this != ((v47) ((j80) this.e).e).u) {
            return;
        }
        lqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        jp8Var.H().getClass();
        ((l37) v47Var.p.b).a.setPlaybackToLocal((jp8Var.m0(21) ? jp8Var.F() : y00.i).b());
    }

    public final void o(lz6 lz6Var) {
        v();
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        if (lz6Var == null) {
            ((l37) v37Var.b).a.setRatingType(0);
        } else {
            ((l37) v37Var.b).a.setRatingType(d96.e(lz6Var.d.i));
        }
        e47 e47Var = v47Var.j;
        e47Var.t();
        v47Var.q0(e47Var.t);
    }

    @Override // vw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v47 v47Var = (v47) ((j80) this.e).e;
        if (this != v47Var.u) {
            return;
        }
        v47Var.p.R(d96.b((tz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        e47 e47Var = v47Var.j;
        pmc.X(e47Var.o, new x37(e47Var, (byte) 0));
    }

    public final void p(int i, jp8 jp8Var) {
        v47 v47Var = (v47) this.e;
        t(jp8Var.T0());
        q(jp8Var.m0(18) ? jp8Var.g0() : tz6.M);
        jp8Var.U0();
        v();
        s(jp8Var.F0());
        r(jp8Var.x0());
        jp8Var.H();
        n();
        byte b = jp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        o(jp8Var.S0());
    }

    public final void q(tz6 tz6Var) {
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        CharSequence queueTitle = ((ev6) ((xl4) v37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = tz6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!v47Var.l0()) {
            charSequence = null;
        }
        ((l37) v37Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        v37 v37Var = ((v47) this.e).p;
        int i2 = d96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                lqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.j != b) {
            l37Var.j = b;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((tq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            lqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        v37 v37Var = ((v47) this.e).p;
        int i = d96.a;
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.k != z) {
            l37Var.k = z ? 1 : 0;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((tq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            lqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(j2c j2cVar) {
        w(j2cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            bm.f3(new be((Object) this, i, (byte) 8));
            return;
        }
        c8 c8Var = (c8) this.c;
        if (i == 0) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
    }

    public final void v() {
        long j;
        Uri uri;
        tz6 tz6Var;
        Uri uri2;
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        lz6 S0 = jp8Var.S0();
        tz6 U0 = jp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!jp8Var.m0(16) || !jp8Var.P0()) && jp8Var.m0(16)) {
            j2 = jp8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((tz6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        oe6 H = e47Var.m.H(U0);
        if (H != null) {
            v47Var.u = null;
            if (!H.isDone()) {
                j = j2;
                uri = uri3;
                tz6Var = U0;
                j80 j80Var = new j80(this, tz6Var, str, uri, j);
                str = str;
                v47Var.u = j80Var;
                Handler handler = e47Var.l;
                Objects.requireNonNull(handler);
                H.b(new ww4((Object) H, (Object) j80Var, (byte) 0), new q50(handler, (byte) 1));
                v47Var.p.R(d96.b(tz6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) pye.a(H);
            } catch (CancellationException | ExecutionException e) {
                lqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        tz6Var = U0;
        v47Var.p.R(d96.b(tz6Var, str, uri, j, bitmap));
    }

    public final void w(j2c j2cVar) {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        if (!v47Var.l0() || j2cVar.p()) {
            v47Var.p.U(null);
            return;
        }
        int i = d96.a;
        ArrayList arrayList = new ArrayList();
        i2c i2cVar = new i2c();
        for (int i2 = 0; i2 < j2cVar.o(); i2++) {
            arrayList.add(j2cVar.m(i2, i2cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        y37 y37Var = new y37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((lz6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                y37Var.run();
            } else {
                oe6 N = e47Var.m.N(bArr);
                arrayList2.add(N);
                Handler handler = e47Var.l;
                Objects.requireNonNull(handler);
                N.b(y37Var, new q50(handler, (byte) 1));
            }
        }
    }

    @Override // a37
    public final void e() {
    }

    @Override // a37
    public final void b(int i) {
    }

    @Override // a37
    public final void d(int i, k96 k96Var) {
    }

    @Override // a37
    public final void g(int i, nja njaVar) {
    }

    @Override // a37
    public final void c(int i, int i2, int i3) {
    }

    @Override // a37
    public final void h(int i, fp8 fp8Var, uo8 uo8Var, boolean z, boolean z2) {
    }

    public j80(v47 v47Var) {
        this.e = v47Var;
        this.b = tz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, tz6 tz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = tz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, zoc zocVar, File file, zu6 zu6Var) {
        this.e = mediaController;
        this.b = zocVar;
        this.c = file;
        this.d = zu6Var;
        this.a = 0L;
    }
}
