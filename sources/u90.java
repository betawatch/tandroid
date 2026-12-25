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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u90 implements s17, c25, r97 {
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
    public u90(Context context, iz8 iz8Var, final t90 t90Var, boolean z, int i, z6c z6cVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, z6cVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = t90Var;
        if (iz8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, uo6.M0(2131753710, null), false, z6cVar).setOnClickListener(new r90(iz8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, uo6.M0(2131753835, null), false, z6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, uo6.M0(2131753832, null), false, z6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, uo6.M0(2131753834, null), false, z6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: s90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? uo6.M0(2131753817, null) : uo6.M0(2131753818, null), false, z6cVar).setOnClickListener(new xh(this, context, i, z6cVar, t90Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, uo6.M0(2131753816, null), false, z6cVar);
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
            if (z6cVar != null) {
                int i3 = d7c.k7;
                a00 a00Var = new a00((byte) 10);
                a00 a00Var2 = new a00((byte) 11);
                int P = f8c.P(i3, -1, 0, 0.0f, null);
                a00Var2.a(P, c);
                z7c w = f8c.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = a00Var;
                w.o = a00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, z6cVar);
                    f8c.h(d7c.B8, z6cVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, eff.o(-1, 8));
                    tj6 tj6Var = new tj6(context, null);
                    this.e = tj6Var;
                    tj6Var.setTag(R.id.fit_width_tag, 1);
                    tj6Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), cn.M(8.0f));
                    tj6Var.setTextSize(1, 13.0f);
                    f8c.X(tj6Var, d7c.y8, null);
                    tj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    f8c.G(tj6Var, d7c.D6, null);
                    tj6Var.setText(uo6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(tj6Var, eff.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = d7c.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // r97
    public final void a(int i, dra draVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = draVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        la7 la7Var = ((lb7) this.e).p;
        String str = draVar.b;
        la7Var.getClass();
        if (TextUtils.isEmpty(str)) {
            to6.k("event cannot be null or empty");
        } else {
            ((ba7) la7Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // r97
    public final void f(int i, aw8 aw8Var) {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        byte b = pw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (lb7Var.v != b) {
            lb7Var.v = b;
            ((ba7) lb7Var.p.b).a.setFlags(b | 3);
        }
        lb7Var.q0(pw8Var);
    }

    @Override // c25
    public final void g(Throwable th) {
        if (this != ((lb7) ((u90) this.e).e).u) {
            return;
        }
        b2e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // r97
    public final void j(int i, zra zraVar, boolean z, boolean z2, int i2) {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        lb7Var.q0(ta7Var.t);
    }

    public final boolean k() {
        return ((bzc) this.b).W;
    }

    public final void l(long j, float f) {
        if (((bzc) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((bzc) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            q17 q17Var = (q17) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            bzc bzcVar = q17Var.b;
            boolean z = bzcVar.X;
            if (z) {
                bzcVar.X = false;
            }
            cn.g3(new u07(mediaController, false, false, q17Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((t90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        pw8Var.H().getClass();
        ((ba7) lb7Var.p.b).a.setPlaybackToLocal((pw8Var.m0(21) ? pw8Var.F() : e20.i).b());
    }

    public final void o(d67 d67Var) {
        v();
        lb7 lb7Var = (lb7) this.e;
        la7 la7Var = lb7Var.p;
        if (d67Var == null) {
            ((ba7) la7Var.b).a.setRatingType(0);
        } else {
            ((ba7) la7Var.b).a.setRatingType(pf6.e(d67Var.d.i));
        }
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        lb7Var.q0(ta7Var.t);
    }

    @Override // c25
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        lb7 lb7Var = (lb7) ((u90) this.e).e;
        if (this != lb7Var.u) {
            return;
        }
        lb7Var.p.O(pf6.b((l67) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ta7 ta7Var = lb7Var.j;
        swc.c0(ta7Var.o, new na7(ta7Var, (byte) 0));
    }

    public final void p(int i, pw8 pw8Var) {
        lb7 lb7Var = (lb7) this.e;
        t(pw8Var.T0());
        q(pw8Var.m0(18) ? pw8Var.g0() : l67.M);
        pw8Var.U0();
        v();
        s(pw8Var.F0());
        r(pw8Var.x0());
        pw8Var.H();
        n();
        byte b = pw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (lb7Var.v != b) {
            lb7Var.v = b;
            ((ba7) lb7Var.p.b).a.setFlags(b | 3);
        }
        o(pw8Var.S0());
    }

    public final void q(l67 l67Var) {
        lb7 lb7Var = (lb7) this.e;
        la7 la7Var = lb7Var.p;
        CharSequence queueTitle = ((w17) ((sp4) la7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = l67Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!lb7Var.l0()) {
            charSequence = null;
        }
        ((ba7) la7Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        la7 la7Var = ((lb7) this.e).p;
        int i2 = pf6.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                b2e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        ba7 ba7Var = (ba7) la7Var.b;
        if (ba7Var.j != b) {
            ba7Var.j = b;
            synchronized (ba7Var.d) {
                int beginBroadcast = ba7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ba7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            b2e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        la7 la7Var = ((lb7) this.e).p;
        int i = pf6.a;
        ba7 ba7Var = (ba7) la7Var.b;
        if (ba7Var.k != z) {
            ba7Var.k = z ? 1 : 0;
            synchronized (ba7Var.d) {
                int beginBroadcast = ba7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ba7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            b2e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(lbc lbcVar) {
        w(lbcVar);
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
        l67 l67Var;
        Uri uri2;
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        d67 S0 = pw8Var.S0();
        l67 U0 = pw8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!pw8Var.m0(16) || !pw8Var.P0()) && pw8Var.m0(16)) {
            j2 = pw8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((l67) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        bl6 J = ta7Var.m.J(U0);
        if (J != null) {
            lb7Var.u = null;
            if (!J.isDone()) {
                j = j2;
                uri = uri3;
                l67Var = U0;
                u90 u90Var = new u90(this, l67Var, str, uri, j);
                str = str;
                lb7Var.u = u90Var;
                Handler handler = ta7Var.l;
                Objects.requireNonNull(handler);
                J.b(new d25((Object) J, (Object) u90Var, (byte) 0), new b70(handler, (byte) 1));
                lb7Var.p.O(pf6.b(l67Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) vaf.a(J);
            } catch (CancellationException | ExecutionException e) {
                b2e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        l67Var = U0;
        lb7Var.p.O(pf6.b(l67Var, str, uri, j, bitmap));
    }

    public final void w(lbc lbcVar) {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        if (!lb7Var.l0() || lbcVar.p()) {
            lb7Var.p.Q(null);
            return;
        }
        int i = pf6.a;
        ArrayList arrayList = new ArrayList();
        kbc kbcVar = new kbc();
        for (int i2 = 0; i2 < lbcVar.o(); i2++) {
            arrayList.add(lbcVar.m(i2, kbcVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        jb7 jb7Var = new jb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((d67) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                jb7Var.run();
            } else {
                bl6 Y = ta7Var.m.Y(bArr);
                arrayList2.add(Y);
                Handler handler = ta7Var.l;
                Objects.requireNonNull(handler);
                Y.b(jb7Var, new b70(handler, (byte) 1));
            }
        }
    }

    @Override // r97
    public final void e() {
    }

    @Override // r97
    public final void b(int i) {
    }

    @Override // r97
    public final void d(int i, wf6 wf6Var) {
    }

    @Override // r97
    public final void h(int i, csa csaVar) {
    }

    @Override // r97
    public final void c(int i, int i2, int i3) {
    }

    @Override // r97
    public final void i(int i, lw8 lw8Var, aw8 aw8Var, boolean z, boolean z2) {
    }

    public u90(lb7 lb7Var) {
        this.e = lb7Var;
        this.b = l67.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u90(u90 u90Var, l67 l67Var, String str, Uri uri, long j) {
        this.e = u90Var;
        this.b = l67Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u90(MediaController mediaController, bzc bzcVar, File file, q17 q17Var) {
        this.e = mediaController;
        this.b = bzcVar;
        this.c = file;
        this.d = q17Var;
        this.a = 0L;
    }
}
