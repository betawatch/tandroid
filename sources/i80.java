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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i80 implements nu6, hw4, o27 {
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
    public i80(Context context, hr8 hr8Var, final h80 h80Var, boolean z, int i, iwb iwbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, iwbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = h80Var;
        if (hr8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, kh6.M0(2131753741, null), false, iwbVar).setOnClickListener(new f80(hr8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, kh6.M0(2131753866, null), false, iwbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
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
                        h80Var2.l(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.l(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.l(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.l(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, kh6.M0(2131753863, null), false, iwbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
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
                        h80Var2.l(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.l(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.l(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.l(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, kh6.M0(2131753865, null), false, iwbVar).setOnClickListener(new View.OnClickListener(this) { // from class: g80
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
                        h80Var2.l(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.l(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.l(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.l(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? kh6.M0(2131753848, null) : kh6.M0(2131753849, null), false, iwbVar).setOnClickListener(new wg(this, context, i, iwbVar, h80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, kh6.M0(2131753847, null), false, iwbVar);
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
                        h80Var2.l(86400, 70);
                        break;
                    case 1:
                        i80Var.m();
                        h80Var2.l(604800, 70);
                        break;
                    case 2:
                        i80Var.m();
                        h80Var2.l(2678400, 70);
                        break;
                    default:
                        i80Var.m();
                        h80Var2.l(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (iwbVar != null) {
                int i3 = nwb.q7;
                g10 g10Var = new g10(b5);
                g10 g10Var2 = new g10((byte) 9);
                int P = lxb.P(i3, -1, 0, 0.0f, null);
                g10Var2.c(P, c);
                fxb w = lxb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = g10Var;
                w.o = g10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, iwbVar);
                    lxb.h(nwb.H8, iwbVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, k1f.o(-1, 8));
                    ic6 ic6Var = new ic6(context, null);
                    this.e = ic6Var;
                    ic6Var.setTag(R.id.fit_width_tag, 1);
                    ic6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    ic6Var.setTextSize(1, 13.0f);
                    lxb.X(ic6Var, nwb.E8, null);
                    ic6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    lxb.G(ic6Var, nwb.J6, null);
                    ic6Var.setText(kh6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ic6Var, k1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = nwb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // o27
    public final void a(int i, hha hhaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = hhaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        i37 i37Var = ((i47) this.e).p;
        String str = hhaVar.b;
        i37Var.getClass();
        if (TextUtils.isEmpty(str)) {
            jh6.j("event cannot be null or empty");
        } else {
            ((y27) i37Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // o27
    public final void f(int i, ao8 ao8Var) {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        byte b = po8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (i47Var.v != b) {
            i47Var.v = b;
            ((y27) i47Var.p.b).a.setFlags(b | 3);
        }
        i47Var.q0(po8Var);
    }

    @Override // o27
    public final void i(int i, dia diaVar, boolean z, boolean z2, int i2) {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        i47Var.q0(q37Var.t);
    }

    public final boolean j() {
        return ((gnc) this.b).V;
    }

    @Override // hw4
    public final void k(Throwable th) {
        if (this != ((i47) ((i80) this.e).e).u) {
            return;
        }
        ood.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        gnc gncVar = (gnc) this.b;
        if (gncVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (gncVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            mu6 mu6Var = (mu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            gnc gncVar2 = mu6Var.b;
            boolean z = gncVar2.W;
            if (z) {
                gncVar2.W = false;
            }
            bm.f3(new jt6(mediaController, false, false, mu6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((h80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        po8Var.H().getClass();
        ((y27) i47Var.p.b).a.setPlaybackToLocal((po8Var.m0(21) ? po8Var.F() : y00.i).b());
    }

    public final void o(yy6 yy6Var) {
        v();
        i47 i47Var = (i47) this.e;
        i37 i37Var = i47Var.p;
        if (yy6Var == null) {
            ((y27) i37Var.b).a.setRatingType(0);
        } else {
            ((y27) i37Var.b).a.setRatingType(g86.e(yy6Var.d.i));
        }
        q37 q37Var = i47Var.j;
        q37Var.t();
        i47Var.q0(q37Var.t);
    }

    @Override // hw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        i47 i47Var = (i47) ((i80) this.e).e;
        if (this != i47Var.u) {
            return;
        }
        i47Var.p.R(g86.b((gz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        q37 q37Var = i47Var.j;
        wkc.X(q37Var.o, new k37(q37Var, (byte) 0));
    }

    public final void p(int i, po8 po8Var) {
        i47 i47Var = (i47) this.e;
        t(po8Var.T0());
        q(po8Var.m0(18) ? po8Var.g0() : gz6.M);
        po8Var.U0();
        v();
        s(po8Var.F0());
        r(po8Var.x0());
        po8Var.H();
        n();
        byte b = po8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (i47Var.v != b) {
            i47Var.v = b;
            ((y27) i47Var.p.b).a.setFlags(b | 3);
        }
        o(po8Var.S0());
    }

    public final void q(gz6 gz6Var) {
        i47 i47Var = (i47) this.e;
        i37 i37Var = i47Var.p;
        CharSequence queueTitle = ((ru6) ((wr3) i37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = gz6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!i47Var.l0()) {
            charSequence = null;
        }
        ((y27) i37Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        i37 i37Var = ((i47) this.e).p;
        int i2 = g86.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                ood.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        y27 y27Var = (y27) i37Var.b;
        if (y27Var.j != b) {
            y27Var.j = b;
            synchronized (y27Var.d) {
                int beginBroadcast = y27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            ood.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        i37 i37Var = ((i47) this.e).p;
        int i = g86.a;
        y27 y27Var = (y27) i37Var.b;
        if (y27Var.k != z) {
            y27Var.k = z ? 1 : 0;
            synchronized (y27Var.d) {
                int beginBroadcast = y27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            ood.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(o0c o0cVar) {
        w(o0cVar);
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
        gz6 gz6Var;
        Uri uri2;
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        yy6 S0 = po8Var.S0();
        gz6 U0 = po8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!po8Var.m0(16) || !po8Var.P0()) && po8Var.m0(16)) {
            j2 = po8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((gz6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        qd6 F = q37Var.m.F(U0);
        if (F != null) {
            i47Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                gz6Var = U0;
                i80 i80Var = new i80(this, gz6Var, str, uri, j);
                str = str;
                i47Var.u = i80Var;
                Handler handler = q37Var.l;
                Objects.requireNonNull(handler);
                F.b(new iw4((Object) F, (Object) i80Var, (byte) 0), new p50(handler, (byte) 1));
                i47Var.p.R(g86.b(gz6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) rwe.a(F);
            } catch (CancellationException | ExecutionException e) {
                ood.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        gz6Var = U0;
        i47Var.p.R(g86.b(gz6Var, str, uri, j, bitmap));
    }

    public final void w(o0c o0cVar) {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        if (!i47Var.l0() || o0cVar.p()) {
            i47Var.p.U(null);
            return;
        }
        int i = g86.a;
        ArrayList arrayList = new ArrayList();
        n0c n0cVar = new n0c();
        for (int i2 = 0; i2 < o0cVar.o(); i2++) {
            arrayList.add(o0cVar.m(i2, n0cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        g47 g47Var = new g47(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((yy6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                g47Var.run();
            } else {
                qd6 Q = q37Var.m.Q(bArr);
                arrayList2.add(Q);
                Handler handler = q37Var.l;
                Objects.requireNonNull(handler);
                Q.b(g47Var, new p50(handler, (byte) 1));
            }
        }
    }

    @Override // o27
    public final void e() {
    }

    @Override // o27
    public final void b(int i) {
    }

    @Override // o27
    public final void d(int i, n86 n86Var) {
    }

    @Override // o27
    public final void g(int i, gia giaVar) {
    }

    @Override // o27
    public final void c(int i, int i2, int i3) {
    }

    @Override // o27
    public final void h(int i, lo8 lo8Var, ao8 ao8Var, boolean z, boolean z2) {
    }

    public i80(i47 i47Var) {
        this.e = i47Var;
        this.b = gz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public i80(i80 i80Var, gz6 gz6Var, String str, Uri uri, long j) {
        this.e = i80Var;
        this.b = gz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public i80(MediaController mediaController, gnc gncVar, File file, mu6 mu6Var) {
        this.e = mediaController;
        this.b = gncVar;
        this.c = file;
        this.d = mu6Var;
        this.a = 0L;
    }
}
