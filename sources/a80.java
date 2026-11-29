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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a80 implements rq6, yt4, ty6 {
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
    public a80(Context context, rl8 rl8Var, final z70 z70Var, boolean z, int i, wqb wqbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, wqbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = z70Var;
        if (rl8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, nd6.M0(2131753717, null), false, wqbVar).setOnClickListener(new x70(rl8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, nd6.M0(2131753842, null), false, wqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y70
            public final /* synthetic */ a80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                z70 z70Var2 = z70Var;
                a80 a80Var = this.b;
                switch (b3) {
                    case 0:
                        a80Var.m();
                        z70Var2.D(86400, 70);
                        break;
                    case 1:
                        a80Var.m();
                        z70Var2.D(604800, 70);
                        break;
                    case 2:
                        a80Var.m();
                        z70Var2.D(2678400, 70);
                        break;
                    default:
                        a80Var.m();
                        z70Var2.D(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, nd6.M0(2131753839, null), false, wqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y70
            public final /* synthetic */ a80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z70 z70Var2 = z70Var;
                a80 a80Var = this.b;
                switch (b3) {
                    case 0:
                        a80Var.m();
                        z70Var2.D(86400, 70);
                        break;
                    case 1:
                        a80Var.m();
                        z70Var2.D(604800, 70);
                        break;
                    case 2:
                        a80Var.m();
                        z70Var2.D(2678400, 70);
                        break;
                    default:
                        a80Var.m();
                        z70Var2.D(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, nd6.M0(2131753841, null), false, wqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y70
            public final /* synthetic */ a80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                z70 z70Var2 = z70Var;
                a80 a80Var = this.b;
                switch (b32) {
                    case 0:
                        a80Var.m();
                        z70Var2.D(86400, 70);
                        break;
                    case 1:
                        a80Var.m();
                        z70Var2.D(604800, 70);
                        break;
                    case 2:
                        a80Var.m();
                        z70Var2.D(2678400, 70);
                        break;
                    default:
                        a80Var.m();
                        z70Var2.D(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? nd6.M0(2131753824, null) : nd6.M0(2131753825, null), false, wqbVar).setOnClickListener(new ch(this, context, i, wqbVar, z70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, nd6.M0(2131753823, null), false, wqbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: y70
            public final /* synthetic */ a80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                z70 z70Var2 = z70Var;
                a80 a80Var = this.b;
                switch (b32) {
                    case 0:
                        a80Var.m();
                        z70Var2.D(86400, 70);
                        break;
                    case 1:
                        a80Var.m();
                        z70Var2.D(604800, 70);
                        break;
                    case 2:
                        a80Var.m();
                        z70Var2.D(2678400, 70);
                        break;
                    default:
                        a80Var.m();
                        z70Var2.D(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (wqbVar != null) {
                int i3 = brb.q7;
                w00 w00Var = new w00(b5);
                w00 w00Var2 = new w00((byte) 9);
                int P = asb.P(i3, -1, 0, 0.0f, null);
                w00Var2.a(P, c);
                urb w = asb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = w00Var;
                w.o = w00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, wqbVar);
                    asb.h(brb.H8, wqbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, dve.o(-1, 8));
                    n86 n86Var = new n86(context, null);
                    this.e = n86Var;
                    n86Var.setTag(R.id.fit_width_tag, 1);
                    n86Var.setPadding(hm.L(13.0f), 0, hm.L(13.0f), hm.L(8.0f));
                    n86Var.setTextSize(1, 13.0f);
                    asb.X(n86Var, brb.E8, null);
                    n86Var.setMovementMethod(LinkMovementMethod.getInstance());
                    asb.G(n86Var, brb.J6, null);
                    n86Var.setText(nd6.M0(2131753809, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(n86Var, dve.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = brb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // ty6
    public final void a(int i, aca acaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = acaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        nz6 nz6Var = ((n07) this.e).p;
        String str = acaVar.b;
        nz6Var.getClass();
        if (TextUtils.isEmpty(str)) {
            no5.i("event cannot be null or empty");
        } else {
            ((dz6) nz6Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // ty6
    public final void f(int i, ki8 ki8Var) {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        byte b = zi8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (n07Var.v != b) {
            n07Var.v = b;
            ((dz6) n07Var.p.b).a.setFlags(b | 3);
        }
        n07Var.q0(zi8Var);
    }

    @Override // ty6
    public final void i(int i, wca wcaVar, boolean z, boolean z2, int i2) {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        n07Var.q0(vz6Var.t);
    }

    @Override // yt4
    public final void j(Throwable th) {
        if (this != ((n07) ((a80) this.e).e).u) {
            return;
        }
        rid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((qhc) this.b).V;
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        qhc qhcVar = (qhc) this.b;
        if (qhcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (qhcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            qq6 qq6Var = (qq6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            qhc qhcVar2 = qq6Var.b;
            boolean z = qhcVar2.W;
            if (z) {
                qhcVar2.W = false;
            }
            hm.c3(new np6(mediaController, false, false, qq6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((z70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        zi8Var.H().getClass();
        ((dz6) n07Var.p.b).a.setPlaybackToLocal((zi8Var.m0(21) ? zi8Var.F() : o00.i).b());
    }

    public final void o(dv6 dv6Var) {
        v();
        n07 n07Var = (n07) this.e;
        nz6 nz6Var = n07Var.p;
        if (dv6Var == null) {
            ((dz6) nz6Var.b).a.setRatingType(0);
        } else {
            ((dz6) nz6Var.b).a.setRatingType(k46.e(dv6Var.d.i));
        }
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        n07Var.q0(vz6Var.t);
    }

    @Override // yt4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        n07 n07Var = (n07) ((a80) this.e).e;
        if (this != n07Var.u) {
            return;
        }
        n07Var.p.K(k46.b((lv6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        vz6 vz6Var = n07Var.j;
        ifc.X(vz6Var.o, new pz6(vz6Var, (byte) 0));
    }

    public final void p(int i, zi8 zi8Var) {
        n07 n07Var = (n07) this.e;
        t(zi8Var.T0());
        q(zi8Var.m0(18) ? zi8Var.g0() : lv6.M);
        zi8Var.U0();
        v();
        s(zi8Var.F0());
        r(zi8Var.x0());
        zi8Var.H();
        n();
        byte b = zi8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (n07Var.v != b) {
            n07Var.v = b;
            ((dz6) n07Var.p.b).a.setFlags(b | 3);
        }
        o(zi8Var.S0());
    }

    public final void q(lv6 lv6Var) {
        n07 n07Var = (n07) this.e;
        nz6 nz6Var = n07Var.p;
        CharSequence queueTitle = ((vq6) ((dj4) nz6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = lv6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!n07Var.l0()) {
            charSequence = null;
        }
        ((dz6) nz6Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        nz6 nz6Var = ((n07) this.e).p;
        int i2 = k46.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                rid.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        dz6 dz6Var = (dz6) nz6Var.b;
        if (dz6Var.j != b) {
            dz6Var.j = b;
            synchronized (dz6Var.d) {
                int beginBroadcast = dz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = dz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((dm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rid.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        nz6 nz6Var = ((n07) this.e).p;
        int i = k46.a;
        dz6 dz6Var = (dz6) nz6Var.b;
        if (dz6Var.k != z) {
            dz6Var.k = z ? 1 : 0;
            synchronized (dz6Var.d) {
                int beginBroadcast = dz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = dz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((dm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rid.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(cvb cvbVar) {
        w(cvbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            hm.c3(new ze((Object) this, i, (byte) 7));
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
        lv6 lv6Var;
        Uri uri2;
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        dv6 S0 = zi8Var.S0();
        lv6 U0 = zi8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!zi8Var.m0(16) || !zi8Var.P0()) && zi8Var.m0(16)) {
            j2 = zi8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((lv6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        v96 G = vz6Var.m.G(U0);
        if (G != null) {
            n07Var.u = null;
            if (!G.isDone()) {
                j = j2;
                uri = uri3;
                lv6Var = U0;
                a80 a80Var = new a80(this, lv6Var, str, uri, j);
                str = str;
                n07Var.u = a80Var;
                Handler handler = vz6Var.l;
                Objects.requireNonNull(handler);
                G.b(new zt4((Object) G, (Object) a80Var, (byte) 0), new h50(handler, (byte) 1));
                n07Var.p.K(k46.b(lv6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) pqe.a(G);
            } catch (CancellationException | ExecutionException e) {
                rid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        lv6Var = U0;
        n07Var.p.K(k46.b(lv6Var, str, uri, j, bitmap));
    }

    public final void w(cvb cvbVar) {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        if (!n07Var.l0() || cvbVar.p()) {
            n07Var.p.P(null);
            return;
        }
        int i = k46.a;
        ArrayList arrayList = new ArrayList();
        bvb bvbVar = new bvb();
        for (int i2 = 0; i2 < cvbVar.o(); i2++) {
            arrayList.add(cvbVar.m(i2, bvbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        l07 l07Var = new l07(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((dv6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                l07Var.run();
            } else {
                v96 O = vz6Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = vz6Var.l;
                Objects.requireNonNull(handler);
                O.b(l07Var, new h50(handler, (byte) 1));
            }
        }
    }

    @Override // ty6
    public final void e() {
    }

    @Override // ty6
    public final void b(int i) {
    }

    @Override // ty6
    public final void d(int i, r46 r46Var) {
    }

    @Override // ty6
    public final void g(int i, zca zcaVar) {
    }

    @Override // ty6
    public final void c(int i, int i2, int i3) {
    }

    @Override // ty6
    public final void h(int i, vi8 vi8Var, ki8 ki8Var, boolean z, boolean z2) {
    }

    public a80(n07 n07Var) {
        this.e = n07Var;
        this.b = lv6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a80(a80 a80Var, lv6 lv6Var, String str, Uri uri, long j) {
        this.e = a80Var;
        this.b = lv6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a80(MediaController mediaController, qhc qhcVar, File file, qq6 qq6Var) {
        this.e = mediaController;
        this.b = qhcVar;
        this.c = file;
        this.d = qq6Var;
        this.a = 0L;
    }
}
