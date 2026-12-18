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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u80 implements v07, z05, u87 {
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
    public u80(Context context, uy8 uy8Var, final t80 t80Var, boolean z, int i, f6c f6cVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, f6cVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = t80Var;
        if (uy8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, on6.M0(2131753742, null), false, f6cVar).setOnClickListener(new r80(uy8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, on6.M0(2131753867, null), false, f6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s80
            public final /* synthetic */ u80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                t80 t80Var2 = t80Var;
                u80 u80Var = this.b;
                switch (b3) {
                    case 0:
                        u80Var.m();
                        t80Var2.e(86400, 70);
                        break;
                    case 1:
                        u80Var.m();
                        t80Var2.e(604800, 70);
                        break;
                    case 2:
                        u80Var.m();
                        t80Var2.e(2678400, 70);
                        break;
                    default:
                        u80Var.m();
                        t80Var2.e(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, on6.M0(2131753864, null), false, f6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s80
            public final /* synthetic */ u80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                t80 t80Var2 = t80Var;
                u80 u80Var = this.b;
                switch (b3) {
                    case 0:
                        u80Var.m();
                        t80Var2.e(86400, 70);
                        break;
                    case 1:
                        u80Var.m();
                        t80Var2.e(604800, 70);
                        break;
                    case 2:
                        u80Var.m();
                        t80Var2.e(2678400, 70);
                        break;
                    default:
                        u80Var.m();
                        t80Var2.e(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, on6.M0(2131753866, null), false, f6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s80
            public final /* synthetic */ u80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                t80 t80Var2 = t80Var;
                u80 u80Var = this.b;
                switch (b32) {
                    case 0:
                        u80Var.m();
                        t80Var2.e(86400, 70);
                        break;
                    case 1:
                        u80Var.m();
                        t80Var2.e(604800, 70);
                        break;
                    case 2:
                        u80Var.m();
                        t80Var2.e(2678400, 70);
                        break;
                    default:
                        u80Var.m();
                        t80Var2.e(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? on6.M0(2131753849, null) : on6.M0(2131753850, null), false, f6cVar).setOnClickListener(new xg(this, context, i, f6cVar, t80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, on6.M0(2131753848, null), false, f6cVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: s80
            public final /* synthetic */ u80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                t80 t80Var2 = t80Var;
                u80 u80Var = this.b;
                switch (b32) {
                    case 0:
                        u80Var.m();
                        t80Var2.e(86400, 70);
                        break;
                    case 1:
                        u80Var.m();
                        t80Var2.e(604800, 70);
                        break;
                    case 2:
                        u80Var.m();
                        t80Var2.e(2678400, 70);
                        break;
                    default:
                        u80Var.m();
                        t80Var2.e(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (f6cVar != null) {
                int i3 = j6c.k7;
                xz xzVar = new xz((byte) 9);
                xz xzVar2 = new xz((byte) 10);
                int P = m7c.P(i3, -1, 0, 0.0f, null);
                xzVar2.d(P, c);
                g7c w = m7c.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = xzVar;
                w.o = xzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, f6cVar);
                    m7c.h(j6c.B8, f6cVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, zdf.o(-1, 8));
                    mi6 mi6Var = new mi6(context, null);
                    this.e = mi6Var;
                    mi6Var.setTag(R.id.fit_width_tag, 1);
                    mi6Var.setPadding(cm.M(13.0f), 0, cm.M(13.0f), cm.M(8.0f));
                    mi6Var.setTextSize(1, 13.0f);
                    m7c.X(mi6Var, j6c.y8, null);
                    mi6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    m7c.G(mi6Var, j6c.D6, null);
                    mi6Var.setText(on6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(mi6Var, zdf.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = j6c.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // u87
    public final void a(int i, mqa mqaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = mqaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        o97 o97Var = ((na7) this.e).p;
        String str = mqaVar.b;
        o97Var.getClass();
        if (TextUtils.isEmpty(str)) {
            nn6.k("event cannot be null or empty");
        } else {
            ((e97) o97Var.a).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // u87
    public final void f(int i, nv8 nv8Var) {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        byte b = cw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (na7Var.v != b) {
            na7Var.v = b;
            ((e97) na7Var.p.a).a.setFlags(b | 3);
        }
        na7Var.q0(cw8Var);
    }

    @Override // z05
    public final void g(Throwable th) {
        if (this != ((na7) ((u80) this.e).e).u) {
            return;
        }
        v0e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // u87
    public final void j(int i, ira iraVar, boolean z, boolean z2, int i2) {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        na7Var.q0(w97Var.t);
    }

    public final boolean k() {
        return ((byc) this.b).W;
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        byc bycVar = (byc) this.b;
        if (bycVar.W) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (bycVar.Y || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            u07 u07Var = (u07) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            byc bycVar2 = u07Var.b;
            boolean z = bycVar2.X;
            if (z) {
                bycVar2.X = false;
            }
            cm.f3(new yz6(mediaController, false, false, u07Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((t80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        cw8Var.H().getClass();
        ((e97) na7Var.p.a).a.setPlaybackToLocal((cw8Var.m0(21) ? cw8Var.F() : e10.i).b());
    }

    public final void o(g57 g57Var) {
        v();
        na7 na7Var = (na7) this.e;
        o97 o97Var = na7Var.p;
        if (g57Var == null) {
            ((e97) o97Var.a).a.setRatingType(0);
        } else {
            ((e97) o97Var.a).a.setRatingType(je6.e(g57Var.d.i));
        }
        w97 w97Var = na7Var.j;
        w97Var.t();
        na7Var.q0(w97Var.t);
    }

    @Override // z05
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        na7 na7Var = (na7) ((u80) this.e).e;
        if (this != na7Var.u) {
            return;
        }
        na7Var.p.U(je6.b((o57) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        w97 w97Var = na7Var.j;
        ovc.c0(w97Var.o, new q97(w97Var, (byte) 0));
    }

    public final void p(int i, cw8 cw8Var) {
        na7 na7Var = (na7) this.e;
        t(cw8Var.T0());
        q(cw8Var.m0(18) ? cw8Var.g0() : o57.M);
        cw8Var.U0();
        v();
        s(cw8Var.F0());
        r(cw8Var.x0());
        cw8Var.H();
        n();
        byte b = cw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (na7Var.v != b) {
            na7Var.v = b;
            ((e97) na7Var.p.a).a.setFlags(b | 3);
        }
        o(cw8Var.S0());
    }

    public final void q(o57 o57Var) {
        na7 na7Var = (na7) this.e;
        o97 o97Var = na7Var.p;
        CharSequence queueTitle = ((z07) ((br4) o97Var.b).b).a.getQueueTitle();
        CharSequence charSequence = o57Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!na7Var.l0()) {
            charSequence = null;
        }
        ((e97) o97Var.a).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        o97 o97Var = ((na7) this.e).p;
        int i2 = je6.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                v0e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        e97 e97Var = (e97) o97Var.a;
        if (e97Var.j != b) {
            e97Var.j = b;
            synchronized (e97Var.d) {
                int beginBroadcast = e97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((nv5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            v0e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        o97 o97Var = ((na7) this.e).p;
        int i = je6.a;
        e97 e97Var = (e97) o97Var.a;
        if (e97Var.k != z) {
            e97Var.k = z ? 1 : 0;
            synchronized (e97Var.d) {
                int beginBroadcast = e97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((nv5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            v0e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(uac uacVar) {
        w(uacVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            cm.f3(new ce((Object) this, i, (byte) 8));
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
        o57 o57Var;
        Uri uri2;
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        g57 S0 = cw8Var.S0();
        o57 U0 = cw8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!cw8Var.m0(16) || !cw8Var.P0()) && cw8Var.m0(16)) {
            j2 = cw8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((o57) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        uj6 L = w97Var.m.L(U0);
        if (L != null) {
            na7Var.u = null;
            if (!L.isDone()) {
                j = j2;
                uri = uri3;
                o57Var = U0;
                u80 u80Var = new u80(this, o57Var, str, uri, j);
                str = str;
                na7Var.u = u80Var;
                Handler handler = w97Var.l;
                Objects.requireNonNull(handler);
                L.b(new a15((Object) L, (Object) u80Var, (byte) 0), new b60(handler, (byte) 1));
                na7Var.p.U(je6.b(o57Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) l9f.a(L);
            } catch (CancellationException | ExecutionException e) {
                v0e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        o57Var = U0;
        na7Var.p.U(je6.b(o57Var, str, uri, j, bitmap));
    }

    public final void w(uac uacVar) {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        if (!na7Var.l0() || uacVar.p()) {
            na7Var.p.X(null);
            return;
        }
        int i = je6.a;
        ArrayList arrayList = new ArrayList();
        tac tacVar = new tac();
        for (int i2 = 0; i2 < uacVar.o(); i2++) {
            arrayList.add(uacVar.m(i2, tacVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        j37 j37Var = new j37(this, new AtomicInteger(0), arrayList, arrayList2);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((g57) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                j37Var.run();
            } else {
                uj6 b0 = w97Var.m.b0(bArr);
                arrayList2.add(b0);
                Handler handler = w97Var.l;
                Objects.requireNonNull(handler);
                b0.b(j37Var, new b60(handler, (byte) 1));
            }
        }
    }

    @Override // u87
    public final void e() {
    }

    @Override // u87
    public final void b(int i) {
    }

    @Override // u87
    public final void d(int i, qe6 qe6Var) {
    }

    @Override // u87
    public final void h(int i, lra lraVar) {
    }

    @Override // u87
    public final void c(int i, int i2, int i3) {
    }

    @Override // u87
    public final void i(int i, yv8 yv8Var, nv8 nv8Var, boolean z, boolean z2) {
    }

    public u80(na7 na7Var) {
        this.e = na7Var;
        this.b = o57.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u80(u80 u80Var, o57 o57Var, String str, Uri uri, long j) {
        this.e = u80Var;
        this.b = o57Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u80(MediaController mediaController, byc bycVar, File file, u07 u07Var) {
        this.e = mediaController;
        this.b = bycVar;
        this.c = file;
        this.d = u07Var;
        this.a = 0L;
    }
}
