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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s90 implements z17, y15, y97 {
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
    public s90(Context context, d09 d09Var, final r90 r90Var, boolean z, int i, krd krdVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, krdVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = r90Var;
        if (d09Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, qo6.M0(2131753710, null), false, krdVar).setOnClickListener(new p90(d09Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, qo6.M0(2131753835, null), false, krdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
            public final /* synthetic */ s90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r90 r90Var2 = r90Var;
                s90 s90Var = this.b;
                switch (b3) {
                    case 0:
                        s90Var.m();
                        r90Var2.o(86400, 70);
                        break;
                    case 1:
                        s90Var.m();
                        r90Var2.o(604800, 70);
                        break;
                    case 2:
                        s90Var.m();
                        r90Var2.o(2678400, 70);
                        break;
                    default:
                        s90Var.m();
                        r90Var2.o(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, qo6.M0(2131753832, null), false, krdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
            public final /* synthetic */ s90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                r90 r90Var2 = r90Var;
                s90 s90Var = this.b;
                switch (b3) {
                    case 0:
                        s90Var.m();
                        r90Var2.o(86400, 70);
                        break;
                    case 1:
                        s90Var.m();
                        r90Var2.o(604800, 70);
                        break;
                    case 2:
                        s90Var.m();
                        r90Var2.o(2678400, 70);
                        break;
                    default:
                        s90Var.m();
                        r90Var2.o(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, qo6.M0(2131753834, null), false, krdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
            public final /* synthetic */ s90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                r90 r90Var2 = r90Var;
                s90 s90Var = this.b;
                switch (b32) {
                    case 0:
                        s90Var.m();
                        r90Var2.o(86400, 70);
                        break;
                    case 1:
                        s90Var.m();
                        r90Var2.o(604800, 70);
                        break;
                    case 2:
                        s90Var.m();
                        r90Var2.o(2678400, 70);
                        break;
                    default:
                        s90Var.m();
                        r90Var2.o(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? qo6.M0(2131753817, null) : qo6.M0(2131753818, null), false, krdVar).setOnClickListener(new wh(this, context, i, krdVar, r90Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, qo6.M0(2131753816, null), false, krdVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: q90
            public final /* synthetic */ s90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                r90 r90Var2 = r90Var;
                s90 s90Var = this.b;
                switch (b32) {
                    case 0:
                        s90Var.m();
                        r90Var2.o(86400, 70);
                        break;
                    case 1:
                        s90Var.m();
                        r90Var2.o(604800, 70);
                        break;
                    case 2:
                        s90Var.m();
                        r90Var2.o(2678400, 70);
                        break;
                    default:
                        s90Var.m();
                        r90Var2.o(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (krdVar != null) {
                int i3 = ord.k7;
                yz yzVar = new yz((byte) 10);
                yz yzVar2 = new yz((byte) 11);
                int P = qsd.P(i3, -1, 0, 0.0f, null);
                yzVar2.d(P, c);
                ksd w = qsd.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = yzVar;
                w.o = yzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, krdVar);
                    qsd.h(ord.B8, krdVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, tzg.o(-1, 8));
                    pj6 pj6Var = new pj6(context, null);
                    this.e = pj6Var;
                    pj6Var.setTag(R.id.fit_width_tag, 1);
                    pj6Var.setPadding(an.M(13.0f), 0, an.M(13.0f), an.M(8.0f));
                    pj6Var.setTextSize(1, 13.0f);
                    qsd.X(pj6Var, ord.y8, null);
                    pj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    qsd.G(pj6Var, ord.D6, null);
                    pj6Var.setText(qo6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(pj6Var, tzg.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = ord.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // y97
    public final void a(int i, vra vraVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = vraVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        sa7 sa7Var = ((sb7) this.e).p;
        String str = vraVar.b;
        sa7Var.getClass();
        if (TextUtils.isEmpty(str)) {
            po6.j("event cannot be null or empty");
        } else {
            ((ia7) sa7Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // y97
    public final void f(int i, vw8 vw8Var) {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        byte b = kx8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (sb7Var.v != b) {
            sb7Var.v = b;
            ((ia7) sb7Var.p.b).a.setFlags(b | 3);
        }
        sb7Var.q0(kx8Var);
    }

    @Override // y15
    public final void g(Throwable th) {
        if (this != ((sb7) ((s90) this.e).e).u) {
            return;
        }
        rmf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // y97
    public final void j(int i, rsa rsaVar, boolean z, boolean z2, int i2) {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        sb7Var.q0(ab7Var.t);
    }

    public final boolean k() {
        return ((sje) this.b).W;
    }

    public final void l(long j, float f) {
        if (((sje) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((sje) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            y17 y17Var = (y17) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            sje sjeVar = y17Var.b;
            boolean z = sjeVar.X;
            if (z) {
                sjeVar.X = false;
            }
            an.h3(new c17(mediaController, false, false, y17Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((r90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        kx8Var.H().getClass();
        ((ia7) sb7Var.p.b).a.setPlaybackToLocal((kx8Var.m0(21) ? kx8Var.F() : c20.i).b());
    }

    public final void o(l67 l67Var) {
        v();
        sb7 sb7Var = (sb7) this.e;
        sa7 sa7Var = sb7Var.p;
        if (l67Var == null) {
            ((ia7) sa7Var.b).a.setRatingType(0);
        } else {
            ((ia7) sa7Var.b).a.setRatingType(kf6.e(l67Var.d.i));
        }
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        sb7Var.q0(ab7Var.t);
    }

    @Override // y15
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        sb7 sb7Var = (sb7) ((s90) this.e).e;
        if (this != sb7Var.u) {
            return;
        }
        sb7Var.p.H(kf6.b((t67) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ab7 ab7Var = sb7Var.j;
        ghe.c0(ab7Var.o, new ua7(ab7Var, (byte) 0));
    }

    public final void p(int i, kx8 kx8Var) {
        sb7 sb7Var = (sb7) this.e;
        t(kx8Var.T0());
        q(kx8Var.m0(18) ? kx8Var.g0() : t67.M);
        kx8Var.U0();
        v();
        s(kx8Var.F0());
        r(kx8Var.x0());
        kx8Var.H();
        n();
        byte b = kx8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (sb7Var.v != b) {
            sb7Var.v = b;
            ((ia7) sb7Var.p.b).a.setFlags(b | 3);
        }
        o(kx8Var.S0());
    }

    public final void q(t67 t67Var) {
        sb7 sb7Var = (sb7) this.e;
        sa7 sa7Var = sb7Var.p;
        CharSequence queueTitle = ((d27) ((zo4) sa7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = t67Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!sb7Var.l0()) {
            charSequence = null;
        }
        ((ia7) sa7Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        sa7 sa7Var = ((sb7) this.e).p;
        int i2 = kf6.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                rmf.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        ia7 ia7Var = (ia7) sa7Var.b;
        if (ia7Var.j != b) {
            ia7Var.j = b;
            synchronized (ia7Var.d) {
                int beginBroadcast = ia7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ia7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((lw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rmf.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        sa7 sa7Var = ((sb7) this.e).p;
        int i = kf6.a;
        ia7 ia7Var = (ia7) sa7Var.b;
        if (ia7Var.k != z) {
            ia7Var.k = z ? 1 : 0;
            synchronized (ia7Var.d) {
                int beginBroadcast = ia7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ia7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((lw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rmf.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(awd awdVar) {
        w(awdVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            an.h3(new bf((Object) this, i, (byte) 8));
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
        t67 t67Var;
        Uri uri2;
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        l67 S0 = kx8Var.S0();
        t67 U0 = kx8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!kx8Var.m0(16) || !kx8Var.P0()) && kx8Var.m0(16)) {
            j2 = kx8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((t67) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        xk6 M = ab7Var.m.M(U0);
        if (M != null) {
            sb7Var.u = null;
            if (!M.isDone()) {
                j = j2;
                uri = uri3;
                t67Var = U0;
                s90 s90Var = new s90(this, t67Var, str, uri, j);
                str = str;
                sb7Var.u = s90Var;
                Handler handler = ab7Var.l;
                Objects.requireNonNull(handler);
                M.b(new z15((Object) M, (Object) s90Var, (byte) 0), new z60(handler, (byte) 1));
                sb7Var.p.H(kf6.b(t67Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) kvg.a(M);
            } catch (CancellationException | ExecutionException e) {
                rmf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        t67Var = U0;
        sb7Var.p.H(kf6.b(t67Var, str, uri, j, bitmap));
    }

    public final void w(awd awdVar) {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        if (!sb7Var.l0() || awdVar.p()) {
            sb7Var.p.J(null);
            return;
        }
        int i = kf6.a;
        ArrayList arrayList = new ArrayList();
        zvd zvdVar = new zvd();
        for (int i2 = 0; i2 < awdVar.o(); i2++) {
            arrayList.add(awdVar.m(i2, zvdVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        qb7 qb7Var = new qb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((l67) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                qb7Var.run();
            } else {
                xk6 S = ab7Var.m.S(bArr);
                arrayList2.add(S);
                Handler handler = ab7Var.l;
                Objects.requireNonNull(handler);
                S.b(qb7Var, new z60(handler, (byte) 1));
            }
        }
    }

    @Override // y97
    public final void e() {
    }

    @Override // y97
    public final void b(int i) {
    }

    @Override // y97
    public final void d(int i, rf6 rf6Var) {
    }

    @Override // y97
    public final void h(int i, usa usaVar) {
    }

    @Override // y97
    public final void c(int i, int i2, int i3) {
    }

    @Override // y97
    public final void i(int i, gx8 gx8Var, vw8 vw8Var, boolean z, boolean z2) {
    }

    public s90(sb7 sb7Var) {
        this.e = sb7Var;
        this.b = t67.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public s90(s90 s90Var, t67 t67Var, String str, Uri uri, long j) {
        this.e = s90Var;
        this.b = t67Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public s90(MediaController mediaController, sje sjeVar, File file, y17 y17Var) {
        this.e = mediaController;
        this.b = sjeVar;
        this.c = file;
        this.d = y17Var;
        this.a = 0L;
    }
}
