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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i80 implements bu6, fw4, c27 {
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
    public i80(Context context, xq8 xq8Var, final h80 h80Var, boolean z, int i, ewb ewbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, ewbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = h80Var;
        if (xq8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, jh6.M0(2131753742, null), false, ewbVar).setOnClickListener(new f80(xq8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, jh6.M0(2131753867, null), false, ewbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
            public final /* synthetic */ i80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                h80 h80Var2 = h80Var;
                i80 i80Var = this.b;
                switch (b3) {
                    case 0:
                        i80Var.m();
                        h80Var2.p(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.p(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.p(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.p(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, jh6.M0(2131753864, null), false, ewbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
            public final /* synthetic */ i80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                h80 h80Var2 = h80Var;
                i80 i80Var = this.b;
                switch (b3) {
                    case 0:
                        i80Var.m();
                        h80Var2.p(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.p(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.p(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.p(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, jh6.M0(2131753866, null), false, ewbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
            public final /* synthetic */ i80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                h80 h80Var2 = h80Var;
                i80 i80Var = this.b;
                switch (b32) {
                    case 0:
                        i80Var.m();
                        h80Var2.p(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.p(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.p(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.p(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? jh6.M0(2131753849, null) : jh6.M0(2131753850, null), false, ewbVar).setOnClickListener(new vg(this, context, i, ewbVar, h80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, jh6.M0(2131753848, null), false, ewbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: g80
            public final /* synthetic */ i80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                h80 h80Var2 = h80Var;
                i80 i80Var = this.b;
                switch (b32) {
                    case 0:
                        i80Var.m();
                        h80Var2.p(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.p(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.p(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.p(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (ewbVar != null) {
                int i3 = jwb.q7;
                f10 f10Var = new f10(b5);
                f10 f10Var2 = new f10((byte) 9);
                int P = hxb.P(i3, -1, 0, 0.0f, null);
                f10Var2.c(P, c);
                bxb w = hxb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = f10Var;
                w.o = f10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, ewbVar);
                    hxb.h(jwb.H8, ewbVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, b1f.o(-1, 8));
                    hc6 hc6Var = new hc6(context, null);
                    this.e = hc6Var;
                    hc6Var.setTag(R.id.fit_width_tag, 1);
                    hc6Var.setPadding(am.M(13.0f), 0, am.M(13.0f), am.M(8.0f));
                    hc6Var.setTextSize(1, 13.0f);
                    hxb.X(hc6Var, jwb.E8, null);
                    hc6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    hxb.G(hc6Var, jwb.J6, null);
                    hc6Var.setText(jh6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(hc6Var, b1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = jwb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // c27
    public final void a(int i, zga zgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = zgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        w27 w27Var = ((w37) this.e).p;
        String str = zgaVar.b;
        w27Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ih6.i("event cannot be null or empty");
        } else {
            ((m27) w27Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // c27
    public final void f(int i, qn8 qn8Var) {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        byte b = fo8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (w37Var.v != b) {
            w37Var.v = b;
            ((m27) w37Var.p.b).a.setFlags(b | 3);
        }
        w37Var.q0(fo8Var);
    }

    @Override // c27
    public final void i(int i, vha vhaVar, boolean z, boolean z2, int i2) {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        w37Var.q0(e37Var.t);
    }

    public final boolean j() {
        return ((wmc) this.b).V;
    }

    @Override // fw4
    public final void k(Throwable th) {
        if (this != ((w37) ((i80) this.e).e).u) {
            return;
        }
        hod.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        wmc wmcVar = (wmc) this.b;
        if (wmcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (wmcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            au6 au6Var = (au6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.J1;
            wmc wmcVar2 = au6Var.b;
            boolean z = wmcVar2.W;
            if (z) {
                wmcVar2.W = false;
            }
            am.f3(new bt6(mediaController, false, false, au6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((h80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        fo8Var.H().getClass();
        ((m27) w37Var.p.b).a.setPlaybackToLocal((fo8Var.m0(21) ? fo8Var.F() : x00.i).b());
    }

    public final void o(my6 my6Var) {
        v();
        w37 w37Var = (w37) this.e;
        w27 w27Var = w37Var.p;
        if (my6Var == null) {
            ((m27) w27Var.b).a.setRatingType(0);
        } else {
            ((m27) w27Var.b).a.setRatingType(e86.e(my6Var.d.i));
        }
        e37 e37Var = w37Var.j;
        e37Var.t();
        w37Var.q0(e37Var.t);
    }

    @Override // fw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        w37 w37Var = (w37) ((i80) this.e).e;
        if (this != w37Var.u) {
            return;
        }
        w37Var.p.Q(e86.b((uy6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        e37 e37Var = w37Var.j;
        nkc.X(e37Var.o, new y27(e37Var, (byte) 0));
    }

    public final void p(int i, fo8 fo8Var) {
        w37 w37Var = (w37) this.e;
        t(fo8Var.T0());
        q(fo8Var.m0(18) ? fo8Var.g0() : uy6.M);
        fo8Var.U0();
        v();
        s(fo8Var.F0());
        r(fo8Var.x0());
        fo8Var.H();
        n();
        byte b = fo8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (w37Var.v != b) {
            w37Var.v = b;
            ((m27) w37Var.p.b).a.setFlags(b | 3);
        }
        o(fo8Var.S0());
    }

    public final void q(uy6 uy6Var) {
        w37 w37Var = (w37) this.e;
        w27 w27Var = w37Var.p;
        CharSequence queueTitle = ((fu6) ((dd3) w27Var.c).b).a.getQueueTitle();
        CharSequence charSequence = uy6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!w37Var.l0()) {
            charSequence = null;
        }
        ((m27) w27Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        w27 w27Var = ((w37) this.e).p;
        int i2 = e86.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                hod.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        m27 m27Var = (m27) w27Var.b;
        if (m27Var.j != b) {
            m27Var.j = b;
            synchronized (m27Var.d) {
                int beginBroadcast = m27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = m27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            hod.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        w27 w27Var = ((w37) this.e).p;
        int i = e86.a;
        m27 m27Var = (m27) w27Var.b;
        if (m27Var.k != z) {
            m27Var.k = z ? 1 : 0;
            synchronized (m27Var.d) {
                int beginBroadcast = m27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = m27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            hod.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(j0c j0cVar) {
        w(j0cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            am.f3(new ae((Object) this, i, (byte) 8));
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
        uy6 uy6Var;
        Uri uri2;
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        my6 S0 = fo8Var.S0();
        uy6 U0 = fo8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!fo8Var.m0(16) || !fo8Var.P0()) && fo8Var.m0(16)) {
            j2 = fo8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((uy6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        pd6 F = e37Var.m.F(U0);
        if (F != null) {
            w37Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                uy6Var = U0;
                i80 i80Var = new i80(this, uy6Var, str, uri, j);
                str = str;
                w37Var.u = i80Var;
                Handler handler = e37Var.l;
                Objects.requireNonNull(handler);
                F.b(new gw4((Object) F, (Object) i80Var, (byte) 0), new p50(handler, (byte) 1));
                w37Var.p.Q(e86.b(uy6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) jwe.a(F);
            } catch (CancellationException | ExecutionException e) {
                hod.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        uy6Var = U0;
        w37Var.p.Q(e86.b(uy6Var, str, uri, j, bitmap));
    }

    public final void w(j0c j0cVar) {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        if (!w37Var.l0() || j0cVar.p()) {
            w37Var.p.U(null);
            return;
        }
        int i = e86.a;
        ArrayList arrayList = new ArrayList();
        i0c i0cVar = new i0c();
        for (int i2 = 0; i2 < j0cVar.o(); i2++) {
            arrayList.add(j0cVar.m(i2, i0cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        u37 u37Var = new u37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((my6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                u37Var.run();
            } else {
                pd6 O = e37Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = e37Var.l;
                Objects.requireNonNull(handler);
                O.b(u37Var, new p50(handler, (byte) 1));
            }
        }
    }

    @Override // c27
    public final void e() {
    }

    @Override // c27
    public final void b(int i) {
    }

    @Override // c27
    public final void d(int i, l86 l86Var) {
    }

    @Override // c27
    public final void g(int i, yha yhaVar) {
    }

    @Override // c27
    public final void c(int i, int i2, int i3) {
    }

    @Override // c27
    public final void h(int i, bo8 bo8Var, qn8 qn8Var, boolean z, boolean z2) {
    }

    public i80(w37 w37Var) {
        this.e = w37Var;
        this.b = uy6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public i80(i80 i80Var, uy6 uy6Var, String str, Uri uri, long j) {
        this.e = i80Var;
        this.b = uy6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public i80(MediaController mediaController, wmc wmcVar, File file, au6 au6Var) {
        this.e = mediaController;
        this.b = wmcVar;
        this.c = file;
        this.d = au6Var;
        this.a = 0L;
    }
}
