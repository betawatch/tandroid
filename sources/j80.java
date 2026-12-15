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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j80 implements zu6, uw4, z27 {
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
    public j80(Context context, as8 as8Var, final i80 i80Var, boolean z, int i, yxb yxbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, yxbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = i80Var;
        if (as8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, hi6.M0(2131753742, null), false, yxbVar).setOnClickListener(new g80(as8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, hi6.M0(2131753867, null), false, yxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, hi6.M0(2131753864, null), false, yxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, hi6.M0(2131753866, null), false, yxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? hi6.M0(2131753849, null) : hi6.M0(2131753850, null), false, yxbVar).setOnClickListener(new wg(this, context, i, yxbVar, i80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, hi6.M0(2131753848, null), false, yxbVar);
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
            if (yxbVar != null) {
                int i3 = cyb.k7;
                g10 g10Var = new g10(b5);
                g10 g10Var2 = new g10((byte) 9);
                int P = ezb.P(i3, -1, 0, 0.0f, null);
                g10Var2.e(P, c);
                yyb w = ezb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = g10Var;
                w.o = g10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, yxbVar);
                    ezb.h(cyb.B8, yxbVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, h3f.o(-1, 8));
                    fd6 fd6Var = new fd6(context, null);
                    this.e = fd6Var;
                    fd6Var.setTag(R.id.fit_width_tag, 1);
                    fd6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    fd6Var.setTextSize(1, 13.0f);
                    ezb.X(fd6Var, cyb.y8, null);
                    fd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    ezb.G(fd6Var, cyb.D6, null);
                    fd6Var.setText(hi6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(fd6Var, h3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = cyb.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // z27
    public final void a(int i, mia miaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = miaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        u37 u37Var = ((u47) this.e).p;
        String str = miaVar.b;
        u37Var.getClass();
        if (TextUtils.isEmpty(str)) {
            gi6.j("event cannot be null or empty");
        } else {
            ((k37) u37Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // z27
    public final void f(int i, to8 to8Var) {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        byte b = ip8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (u47Var.v != b) {
            u47Var.v = b;
            ((k37) u47Var.p.b).a.setFlags(b | 3);
        }
        u47Var.q0(ip8Var);
    }

    @Override // z27
    public final void i(int i, ija ijaVar, boolean z, boolean z2, int i2) {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        u47Var.q0(d47Var.t);
    }

    public final boolean j() {
        return ((xoc) this.b).V;
    }

    public final void k(long j, float f) {
        File file = (File) this.c;
        xoc xocVar = (xoc) this.b;
        if (xocVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (xocVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            yu6 yu6Var = (yu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            xoc xocVar2 = yu6Var.b;
            boolean z = xocVar2.W;
            if (z) {
                xocVar2.W = false;
            }
            bm.f3(new au6(mediaController, false, false, yu6Var, file, f, 0L, z, length));
        }
    }

    @Override // uw4
    public final void l(Throwable th) {
        if (this != ((u47) ((j80) this.e).e).u) {
            return;
        }
        jqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        ip8Var.H().getClass();
        ((k37) u47Var.p.b).a.setPlaybackToLocal((ip8Var.m0(21) ? ip8Var.F() : y00.i).b());
    }

    public final void o(kz6 kz6Var) {
        v();
        u47 u47Var = (u47) this.e;
        u37 u37Var = u47Var.p;
        if (kz6Var == null) {
            ((k37) u37Var.b).a.setRatingType(0);
        } else {
            ((k37) u37Var.b).a.setRatingType(c96.e(kz6Var.d.i));
        }
        d47 d47Var = u47Var.j;
        d47Var.t();
        u47Var.q0(d47Var.t);
    }

    @Override // uw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        u47 u47Var = (u47) ((j80) this.e).e;
        if (this != u47Var.u) {
            return;
        }
        u47Var.p.R(c96.b((sz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        d47 d47Var = u47Var.j;
        nmc.X(d47Var.o, new w37(d47Var, (byte) 0));
    }

    public final void p(int i, ip8 ip8Var) {
        u47 u47Var = (u47) this.e;
        t(ip8Var.T0());
        q(ip8Var.m0(18) ? ip8Var.g0() : sz6.M);
        ip8Var.U0();
        v();
        s(ip8Var.F0());
        r(ip8Var.x0());
        ip8Var.H();
        n();
        byte b = ip8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (u47Var.v != b) {
            u47Var.v = b;
            ((k37) u47Var.p.b).a.setFlags(b | 3);
        }
        o(ip8Var.S0());
    }

    public final void q(sz6 sz6Var) {
        u47 u47Var = (u47) this.e;
        u37 u37Var = u47Var.p;
        CharSequence queueTitle = ((dv6) ((wl4) u37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = sz6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!u47Var.l0()) {
            charSequence = null;
        }
        ((k37) u37Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        u37 u37Var = ((u47) this.e).p;
        int i2 = c96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                jqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        k37 k37Var = (k37) u37Var.b;
        if (k37Var.j != b) {
            k37Var.j = b;
            synchronized (k37Var.d) {
                int beginBroadcast = k37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            jqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        u37 u37Var = ((u47) this.e).p;
        int i = c96.a;
        k37 k37Var = (k37) u37Var.b;
        if (k37Var.k != z) {
            k37Var.k = z ? 1 : 0;
            synchronized (k37Var.d) {
                int beginBroadcast = k37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            jqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(h2c h2cVar) {
        w(h2cVar);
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
        sz6 sz6Var;
        Uri uri2;
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        kz6 S0 = ip8Var.S0();
        sz6 U0 = ip8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ip8Var.m0(16) || !ip8Var.P0()) && ip8Var.m0(16)) {
            j2 = ip8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((sz6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        ne6 H = d47Var.m.H(U0);
        if (H != null) {
            u47Var.u = null;
            if (!H.isDone()) {
                j = j2;
                uri = uri3;
                sz6Var = U0;
                j80 j80Var = new j80(this, sz6Var, str, uri, j);
                str = str;
                u47Var.u = j80Var;
                Handler handler = d47Var.l;
                Objects.requireNonNull(handler);
                H.b(new vw4((Object) H, (Object) j80Var, (byte) 0), new q50(handler, (byte) 1));
                u47Var.p.R(c96.b(sz6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) nye.a(H);
            } catch (CancellationException | ExecutionException e) {
                jqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        sz6Var = U0;
        u47Var.p.R(c96.b(sz6Var, str, uri, j, bitmap));
    }

    public final void w(h2c h2cVar) {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        if (!u47Var.l0() || h2cVar.p()) {
            u47Var.p.U(null);
            return;
        }
        int i = c96.a;
        ArrayList arrayList = new ArrayList();
        g2c g2cVar = new g2c();
        for (int i2 = 0; i2 < h2cVar.o(); i2++) {
            arrayList.add(h2cVar.m(i2, g2cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        x37 x37Var = new x37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((kz6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                x37Var.run();
            } else {
                ne6 N = d47Var.m.N(bArr);
                arrayList2.add(N);
                Handler handler = d47Var.l;
                Objects.requireNonNull(handler);
                N.b(x37Var, new q50(handler, (byte) 1));
            }
        }
    }

    @Override // z27
    public final void e() {
    }

    @Override // z27
    public final void b(int i) {
    }

    @Override // z27
    public final void d(int i, j96 j96Var) {
    }

    @Override // z27
    public final void g(int i, mja mjaVar) {
    }

    @Override // z27
    public final void c(int i, int i2, int i3) {
    }

    @Override // z27
    public final void h(int i, ep8 ep8Var, to8 to8Var, boolean z, boolean z2) {
    }

    public j80(u47 u47Var) {
        this.e = u47Var;
        this.b = sz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, sz6 sz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = sz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, xoc xocVar, File file, yu6 yu6Var) {
        this.e = mediaController;
        this.b = xocVar;
        this.c = file;
        this.d = yu6Var;
        this.a = 0L;
    }
}
