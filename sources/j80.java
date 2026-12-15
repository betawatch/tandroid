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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j80 implements cv6, xw4, c37 {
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
    public j80(Context context, ds8 ds8Var, final i80 i80Var, boolean z, int i, cyb cybVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, cybVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = i80Var;
        if (ds8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ki6.M0(2131753742, null), false, cybVar).setOnClickListener(new g80(ds8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, ki6.M0(2131753867, null), false, cybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, ki6.M0(2131753864, null), false, cybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, ki6.M0(2131753866, null), false, cybVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? ki6.M0(2131753849, null) : ki6.M0(2131753850, null), false, cybVar).setOnClickListener(new wg(this, context, i, cybVar, i80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, ki6.M0(2131753848, null), false, cybVar);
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
            if (cybVar != null) {
                int i3 = gyb.k7;
                g10 g10Var = new g10(b5);
                g10 g10Var2 = new g10((byte) 9);
                int P = izb.P(i3, -1, 0, 0.0f, null);
                g10Var2.e(P, c);
                czb w = izb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = g10Var;
                w.o = g10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, cybVar);
                    izb.h(gyb.B8, cybVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, l3f.o(-1, 8));
                    id6 id6Var = new id6(context, null);
                    this.e = id6Var;
                    id6Var.setTag(R.id.fit_width_tag, 1);
                    id6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    id6Var.setTextSize(1, 13.0f);
                    izb.X(id6Var, gyb.y8, null);
                    id6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    izb.G(id6Var, gyb.D6, null);
                    id6Var.setText(ki6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(id6Var, l3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = gyb.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // c37
    public final void a(int i, pia piaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = piaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        x37 x37Var = ((x47) this.e).p;
        String str = piaVar.b;
        x37Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ji6.j("event cannot be null or empty");
        } else {
            ((n37) x37Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // c37
    public final void f(int i, wo8 wo8Var) {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        byte b = lp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (x47Var.v != b) {
            x47Var.v = b;
            ((n37) x47Var.p.b).a.setFlags(b | 3);
        }
        x47Var.q0(lp8Var);
    }

    @Override // c37
    public final void i(int i, lja ljaVar, boolean z, boolean z2, int i2) {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        x47Var.q0(g47Var.t);
    }

    public final boolean j() {
        return ((bpc) this.b).V;
    }

    public final void k(long j, float f) {
        File file = (File) this.c;
        bpc bpcVar = (bpc) this.b;
        if (bpcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (bpcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            bv6 bv6Var = (bv6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            bpc bpcVar2 = bv6Var.b;
            boolean z = bpcVar2.W;
            if (z) {
                bpcVar2.W = false;
            }
            bm.f3(new du6(mediaController, false, false, bv6Var, file, f, 0L, z, length));
        }
    }

    @Override // xw4
    public final void l(Throwable th) {
        if (this != ((x47) ((j80) this.e).e).u) {
            return;
        }
        nqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        lp8Var.H().getClass();
        ((n37) x47Var.p.b).a.setPlaybackToLocal((lp8Var.m0(21) ? lp8Var.F() : y00.i).b());
    }

    public final void o(nz6 nz6Var) {
        v();
        x47 x47Var = (x47) this.e;
        x37 x37Var = x47Var.p;
        if (nz6Var == null) {
            ((n37) x37Var.b).a.setRatingType(0);
        } else {
            ((n37) x37Var.b).a.setRatingType(f96.e(nz6Var.d.i));
        }
        g47 g47Var = x47Var.j;
        g47Var.t();
        x47Var.q0(g47Var.t);
    }

    @Override // xw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        x47 x47Var = (x47) ((j80) this.e).e;
        if (this != x47Var.u) {
            return;
        }
        x47Var.p.R(f96.b((vz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        g47 g47Var = x47Var.j;
        smc.X(g47Var.o, new z37(g47Var, (byte) 0));
    }

    public final void p(int i, lp8 lp8Var) {
        x47 x47Var = (x47) this.e;
        t(lp8Var.T0());
        q(lp8Var.m0(18) ? lp8Var.g0() : vz6.M);
        lp8Var.U0();
        v();
        s(lp8Var.F0());
        r(lp8Var.x0());
        lp8Var.H();
        n();
        byte b = lp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (x47Var.v != b) {
            x47Var.v = b;
            ((n37) x47Var.p.b).a.setFlags(b | 3);
        }
        o(lp8Var.S0());
    }

    public final void q(vz6 vz6Var) {
        x47 x47Var = (x47) this.e;
        x37 x37Var = x47Var.p;
        CharSequence queueTitle = ((gv6) ((xl4) x37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = vz6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!x47Var.l0()) {
            charSequence = null;
        }
        ((n37) x37Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        x37 x37Var = ((x47) this.e).p;
        int i2 = f96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                nqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        n37 n37Var = (n37) x37Var.b;
        if (n37Var.j != b) {
            n37Var.j = b;
            synchronized (n37Var.d) {
                int beginBroadcast = n37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = n37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            nqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        x37 x37Var = ((x47) this.e).p;
        int i = f96.a;
        n37 n37Var = (n37) x37Var.b;
        if (n37Var.k != z) {
            n37Var.k = z ? 1 : 0;
            synchronized (n37Var.d) {
                int beginBroadcast = n37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = n37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            nqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(l2c l2cVar) {
        w(l2cVar);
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
        vz6 vz6Var;
        Uri uri2;
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        nz6 S0 = lp8Var.S0();
        vz6 U0 = lp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!lp8Var.m0(16) || !lp8Var.P0()) && lp8Var.m0(16)) {
            j2 = lp8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((vz6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        qe6 H = g47Var.m.H(U0);
        if (H != null) {
            x47Var.u = null;
            if (!H.isDone()) {
                j = j2;
                uri = uri3;
                vz6Var = U0;
                j80 j80Var = new j80(this, vz6Var, str, uri, j);
                str = str;
                x47Var.u = j80Var;
                Handler handler = g47Var.l;
                Objects.requireNonNull(handler);
                H.b(new yw4((Object) H, (Object) j80Var, (byte) 0), new q50(handler, (byte) 1));
                x47Var.p.R(f96.b(vz6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) rye.a(H);
            } catch (CancellationException | ExecutionException e) {
                nqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        vz6Var = U0;
        x47Var.p.R(f96.b(vz6Var, str, uri, j, bitmap));
    }

    public final void w(l2c l2cVar) {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        if (!x47Var.l0() || l2cVar.p()) {
            x47Var.p.U(null);
            return;
        }
        int i = f96.a;
        ArrayList arrayList = new ArrayList();
        k2c k2cVar = new k2c();
        for (int i2 = 0; i2 < l2cVar.o(); i2++) {
            arrayList.add(l2cVar.m(i2, k2cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        a47 a47Var = new a47(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((nz6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                a47Var.run();
            } else {
                qe6 N = g47Var.m.N(bArr);
                arrayList2.add(N);
                Handler handler = g47Var.l;
                Objects.requireNonNull(handler);
                N.b(a47Var, new q50(handler, (byte) 1));
            }
        }
    }

    @Override // c37
    public final void e() {
    }

    @Override // c37
    public final void b(int i) {
    }

    @Override // c37
    public final void d(int i, m96 m96Var) {
    }

    @Override // c37
    public final void g(int i, pja pjaVar) {
    }

    @Override // c37
    public final void c(int i, int i2, int i3) {
    }

    @Override // c37
    public final void h(int i, hp8 hp8Var, wo8 wo8Var, boolean z, boolean z2) {
    }

    public j80(x47 x47Var) {
        this.e = x47Var;
        this.b = vz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, vz6 vz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = vz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, bpc bpcVar, File file, bv6 bv6Var) {
        this.e = mediaController;
        this.b = bpcVar;
        this.c = file;
        this.d = bv6Var;
        this.a = 0L;
    }
}
