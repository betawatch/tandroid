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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u90 implements g27, e25, ga7 {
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
    public u90(Context context, h09 h09Var, final t90 t90Var, boolean z, int i, h8c h8cVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, h8cVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = t90Var;
        if (h09Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, xo6.M0(2131753710, null), false, h8cVar).setOnClickListener(new r90(h09Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, xo6.M0(2131753835, null), false, h8cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
            public final /* synthetic */ u90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                t90 t90Var2 = t90Var;
                u90 u90Var = this.b;
                switch (b3) {
                    case 0:
                        u90Var.m();
                        t90Var2.f(86400, 70);
                        break;
                    case 1:
                        u90Var.m();
                        t90Var2.f(604800, 70);
                        break;
                    case 2:
                        u90Var.m();
                        t90Var2.f(2678400, 70);
                        break;
                    default:
                        u90Var.m();
                        t90Var2.f(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, xo6.M0(2131753832, null), false, h8cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
            public final /* synthetic */ u90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                t90 t90Var2 = t90Var;
                u90 u90Var = this.b;
                switch (b3) {
                    case 0:
                        u90Var.m();
                        t90Var2.f(86400, 70);
                        break;
                    case 1:
                        u90Var.m();
                        t90Var2.f(604800, 70);
                        break;
                    case 2:
                        u90Var.m();
                        t90Var2.f(2678400, 70);
                        break;
                    default:
                        u90Var.m();
                        t90Var2.f(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, xo6.M0(2131753834, null), false, h8cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
            public final /* synthetic */ u90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                t90 t90Var2 = t90Var;
                u90 u90Var = this.b;
                switch (b32) {
                    case 0:
                        u90Var.m();
                        t90Var2.f(86400, 70);
                        break;
                    case 1:
                        u90Var.m();
                        t90Var2.f(604800, 70);
                        break;
                    case 2:
                        u90Var.m();
                        t90Var2.f(2678400, 70);
                        break;
                    default:
                        u90Var.m();
                        t90Var2.f(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? xo6.M0(2131753817, null) : xo6.M0(2131753818, null), false, h8cVar).setOnClickListener(new xh(this, context, i, h8cVar, t90Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, xo6.M0(2131753816, null), false, h8cVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: s90
            public final /* synthetic */ u90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                t90 t90Var2 = t90Var;
                u90 u90Var = this.b;
                switch (b32) {
                    case 0:
                        u90Var.m();
                        t90Var2.f(86400, 70);
                        break;
                    case 1:
                        u90Var.m();
                        t90Var2.f(604800, 70);
                        break;
                    case 2:
                        u90Var.m();
                        t90Var2.f(2678400, 70);
                        break;
                    default:
                        u90Var.m();
                        t90Var2.f(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (h8cVar != null) {
                int i3 = l8c.k7;
                a00 a00Var = new a00((byte) 10);
                a00 a00Var2 = new a00((byte) 11);
                int P = n9c.P(i3, -1, 0, 0.0f, null);
                a00Var2.d(P, c);
                h9c w = n9c.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = a00Var;
                w.o = a00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, h8cVar);
                    n9c.h(l8c.B8, h8cVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, mgf.o(-1, 8));
                    vj6 vj6Var = new vj6(context, null);
                    this.e = vj6Var;
                    vj6Var.setTag(R.id.fit_width_tag, 1);
                    vj6Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), cn.M(8.0f));
                    vj6Var.setTextSize(1, 13.0f);
                    n9c.X(vj6Var, l8c.y8, null);
                    vj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    n9c.G(vj6Var, l8c.D6, null);
                    vj6Var.setText(xo6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(vj6Var, mgf.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = l8c.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // ga7
    public final void a(int i, dsa dsaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = dsaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        ab7 ab7Var = ((ac7) this.e).p;
        String str = dsaVar.b;
        ab7Var.getClass();
        if (TextUtils.isEmpty(str)) {
            wo6.j("event cannot be null or empty");
        } else {
            ((qa7) ab7Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // ga7
    public final void f(int i, ax8 ax8Var) {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        byte b = px8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (ac7Var.v != b) {
            ac7Var.v = b;
            ((qa7) ac7Var.p.b).a.setFlags(b | 3);
        }
        ac7Var.q0(px8Var);
    }

    @Override // e25
    public final void g(Throwable th) {
        if (this != ((ac7) ((u90) this.e).e).u) {
            return;
        }
        j3e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // ga7
    public final void j(int i, zsa zsaVar, boolean z, boolean z2, int i2) {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        ac7Var.q0(ib7Var.t);
    }

    public final boolean k() {
        return ((n0d) this.b).W;
    }

    public final void l(long j, float f) {
        if (((n0d) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((n0d) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            f27 f27Var = (f27) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            n0d n0dVar = f27Var.b;
            boolean z = n0dVar.X;
            if (z) {
                n0dVar.X = false;
            }
            cn.g3(new j17(mediaController, false, false, f27Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((t90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        px8Var.H().getClass();
        ((qa7) ac7Var.p.b).a.setPlaybackToLocal((px8Var.m0(21) ? px8Var.F() : e20.i).b());
    }

    public final void o(s67 s67Var) {
        v();
        ac7 ac7Var = (ac7) this.e;
        ab7 ab7Var = ac7Var.p;
        if (s67Var == null) {
            ((qa7) ab7Var.b).a.setRatingType(0);
        } else {
            ((qa7) ab7Var.b).a.setRatingType(sf6.e(s67Var.d.i));
        }
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        ac7Var.q0(ib7Var.t);
    }

    @Override // e25
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ac7 ac7Var = (ac7) ((u90) this.e).e;
        if (this != ac7Var.u) {
            return;
        }
        ac7Var.p.O(sf6.b((a77) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ib7 ib7Var = ac7Var.j;
        ayc.c0(ib7Var.o, new cb7(ib7Var, (byte) 0));
    }

    public final void p(int i, px8 px8Var) {
        ac7 ac7Var = (ac7) this.e;
        t(px8Var.T0());
        q(px8Var.m0(18) ? px8Var.g0() : a77.M);
        px8Var.U0();
        v();
        s(px8Var.F0());
        r(px8Var.x0());
        px8Var.H();
        n();
        byte b = px8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (ac7Var.v != b) {
            ac7Var.v = b;
            ((qa7) ac7Var.p.b).a.setFlags(b | 3);
        }
        o(px8Var.S0());
    }

    public final void q(a77 a77Var) {
        ac7 ac7Var = (ac7) this.e;
        ab7 ab7Var = ac7Var.p;
        CharSequence queueTitle = ((k27) ((up4) ab7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = a77Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!ac7Var.l0()) {
            charSequence = null;
        }
        ((qa7) ab7Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        ab7 ab7Var = ((ac7) this.e).p;
        int i2 = sf6.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                j3e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        qa7 qa7Var = (qa7) ab7Var.b;
        if (qa7Var.j != b) {
            qa7Var.j = b;
            synchronized (qa7Var.d) {
                int beginBroadcast = qa7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = qa7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((uw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            j3e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        ab7 ab7Var = ((ac7) this.e).p;
        int i = sf6.a;
        qa7 qa7Var = (qa7) ab7Var.b;
        if (qa7Var.k != z) {
            qa7Var.k = z ? 1 : 0;
            synchronized (qa7Var.d) {
                int beginBroadcast = qa7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = qa7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((uw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            j3e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(wcc wccVar) {
        w(wccVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            cn.g3(new cf((Object) this, i, (byte) 8));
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
        a77 a77Var;
        Uri uri2;
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        s67 S0 = px8Var.S0();
        a77 U0 = px8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!px8Var.m0(16) || !px8Var.P0()) && px8Var.m0(16)) {
            j2 = px8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((a77) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        dl6 J = ib7Var.m.J(U0);
        if (J != null) {
            ac7Var.u = null;
            if (!J.isDone()) {
                j = j2;
                uri = uri3;
                a77Var = U0;
                u90 u90Var = new u90(this, a77Var, str, uri, j);
                str = str;
                ac7Var.u = u90Var;
                Handler handler = ib7Var.l;
                Objects.requireNonNull(handler);
                J.b(new f25((Object) J, (Object) u90Var, (byte) 0), new b70(handler, (byte) 1));
                ac7Var.p.O(sf6.b(a77Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) ybf.a(J);
            } catch (CancellationException | ExecutionException e) {
                j3e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        a77Var = U0;
        ac7Var.p.O(sf6.b(a77Var, str, uri, j, bitmap));
    }

    public final void w(wcc wccVar) {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        if (!ac7Var.l0() || wccVar.p()) {
            ac7Var.p.Q(null);
            return;
        }
        int i = sf6.a;
        ArrayList arrayList = new ArrayList();
        vcc vccVar = new vcc();
        for (int i2 = 0; i2 < wccVar.o(); i2++) {
            arrayList.add(wccVar.m(i2, vccVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        yb7 yb7Var = new yb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((s67) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                yb7Var.run();
            } else {
                dl6 Z = ib7Var.m.Z(bArr);
                arrayList2.add(Z);
                Handler handler = ib7Var.l;
                Objects.requireNonNull(handler);
                Z.b(yb7Var, new b70(handler, (byte) 1));
            }
        }
    }

    @Override // ga7
    public final void e() {
    }

    @Override // ga7
    public final void b(int i) {
    }

    @Override // ga7
    public final void d(int i, zf6 zf6Var) {
    }

    @Override // ga7
    public final void h(int i, cta ctaVar) {
    }

    @Override // ga7
    public final void c(int i, int i2, int i3) {
    }

    @Override // ga7
    public final void i(int i, lx8 lx8Var, ax8 ax8Var, boolean z, boolean z2) {
    }

    public u90(ac7 ac7Var) {
        this.e = ac7Var;
        this.b = a77.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u90(u90 u90Var, a77 a77Var, String str, Uri uri, long j) {
        this.e = u90Var;
        this.b = a77Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u90(MediaController mediaController, n0d n0dVar, File file, f27 f27Var) {
        this.e = mediaController;
        this.b = n0dVar;
        this.c = file;
        this.d = f27Var;
        this.a = 0L;
    }
}
