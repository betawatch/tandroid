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
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a70 implements xp6, tt4, ay6 {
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
    public a70(Context context, hl8 hl8Var, final z60 z60Var, boolean z, int i, kqb kqbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, kqbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = z60Var;
        if (hl8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, sc6.M0(2131753741, null), false, kqbVar).setOnClickListener(new x60(hl8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, sc6.M0(2131753866, null), false, kqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b3) {
                    case 0:
                        a70Var.m();
                        z60Var2.H(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.H(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.H(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.H(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, sc6.M0(2131753863, null), false, kqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b3) {
                    case 0:
                        a70Var.m();
                        z60Var2.H(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.H(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.H(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.H(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, sc6.M0(2131753865, null), false, kqbVar).setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b32) {
                    case 0:
                        a70Var.m();
                        z60Var2.H(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.H(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.H(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.H(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? sc6.M0(2131753848, null) : sc6.M0(2131753849, null), false, kqbVar).setOnClickListener(new bg(this, context, i, kqbVar, z60Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, sc6.M0(2131753847, null), false, kqbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: y60
            public final /* synthetic */ a70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                z60 z60Var2 = z60Var;
                a70 a70Var = this.b;
                switch (b32) {
                    case 0:
                        a70Var.m();
                        z60Var2.H(86400, 70);
                        break;
                    case 1:
                        a70Var.m();
                        z60Var2.H(604800, 70);
                        break;
                    case 2:
                        a70Var.m();
                        z60Var2.H(2678400, 70);
                        break;
                    default:
                        a70Var.m();
                        z60Var2.H(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (kqbVar != null) {
                int i3 = pqb.q7;
                wz wzVar = new wz(b5);
                wz wzVar2 = new wz((byte) 9);
                int P = nrb.P(i3, -1, 0, 0.0f, null);
                wzVar2.d(P, c);
                hrb w = nrb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = wzVar;
                w.o = wzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, kqbVar);
                    nrb.h(pqb.H8, kqbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, que.o(-1, 8));
                    s76 s76Var = new s76(context, null);
                    this.e = s76Var;
                    s76Var.setTag(R.id.fit_width_tag, 1);
                    s76Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), gl.M(8.0f));
                    s76Var.setTextSize(1, 13.0f);
                    nrb.X(s76Var, pqb.E8, null);
                    s76Var.setMovementMethod(LinkMovementMethod.getInstance());
                    nrb.G(s76Var, pqb.J6, null);
                    s76Var.setText(sc6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(s76Var, que.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = pqb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // ay6
    public final void a(int i, uba ubaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = ubaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        uy6 uy6Var = ((uz6) this.e).p;
        String str = ubaVar.b;
        uy6Var.getClass();
        if (TextUtils.isEmpty(str)) {
            kr5.i("event cannot be null or empty");
        } else {
            ((ky6) uy6Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // ay6
    public final void f(int i, bi8 bi8Var) {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        byte b = qi8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (uz6Var.v != b) {
            uz6Var.v = b;
            ((ky6) uz6Var.p.b).a.setFlags(b | 3);
        }
        uz6Var.q0(qi8Var);
    }

    @Override // ay6
    public final void i(int i, qca qcaVar, boolean z, boolean z2, int i2) {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        uz6Var.q0(cz6Var.t);
    }

    public final boolean j() {
        return ((fhc) this.b).V;
    }

    @Override // tt4
    public final void k(Throwable th) {
        if (this != ((uz6) ((a70) this.e).e).u) {
            return;
        }
        bid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        fhc fhcVar = (fhc) this.b;
        if (fhcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (fhcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            wp6 wp6Var = (wp6) this.d;
            String[] strArr = MediaController.W1;
            fhc fhcVar2 = wp6Var.b;
            boolean z = fhcVar2.W;
            if (z) {
                fhcVar2.W = false;
            }
            gl.d3(new so6(mediaController, false, false, wp6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((z60) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        qi8Var.H().getClass();
        ((ky6) uz6Var.p.b).a.setPlaybackToLocal((qi8Var.m0(21) ? qi8Var.F() : nz.i).b());
    }

    public final void o(ju6 ju6Var) {
        v();
        uz6 uz6Var = (uz6) this.e;
        uy6 uy6Var = uz6Var.p;
        if (ju6Var == null) {
            ((ky6) uy6Var.b).a.setRatingType(0);
        } else {
            ((ky6) uy6Var.b).a.setRatingType(p36.e(ju6Var.d.i));
        }
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        uz6Var.q0(cz6Var.t);
    }

    @Override // tt4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        uz6 uz6Var = (uz6) ((a70) this.e).e;
        if (this != uz6Var.u) {
            return;
        }
        uz6Var.p.M(p36.b((ru6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        cz6 cz6Var = uz6Var.j;
        xec.X(cz6Var.o, new wy6(cz6Var, (byte) 0));
    }

    public final void p(int i, qi8 qi8Var) {
        uz6 uz6Var = (uz6) this.e;
        t(qi8Var.T0());
        q(qi8Var.m0(18) ? qi8Var.g0() : ru6.M);
        qi8Var.U0();
        v();
        s(qi8Var.F0());
        r(qi8Var.x0());
        qi8Var.H();
        n();
        byte b = qi8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (uz6Var.v != b) {
            uz6Var.v = b;
            ((ky6) uz6Var.p.b).a.setFlags(b | 3);
        }
        o(qi8Var.S0());
    }

    public final void q(ru6 ru6Var) {
        uz6 uz6Var = (uz6) this.e;
        uy6 uy6Var = uz6Var.p;
        CharSequence queueTitle = ((bq6) ((hk4) uy6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = ru6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!uz6Var.l0()) {
            charSequence = null;
        }
        ((ky6) uy6Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        uy6 uy6Var = ((uz6) this.e).p;
        int i2 = p36.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                bid.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        ky6 ky6Var = (ky6) uy6Var.b;
        if (ky6Var.j != b) {
            ky6Var.j = b;
            synchronized (ky6Var.d) {
                int beginBroadcast = ky6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ky6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((il5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bid.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        uy6 uy6Var = ((uz6) this.e).p;
        int i = p36.a;
        ky6 ky6Var = (ky6) uy6Var.b;
        if (ky6Var.k != z) {
            ky6Var.k = z ? 1 : 0;
            synchronized (ky6Var.d) {
                int beginBroadcast = ky6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ky6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((il5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bid.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(qub qubVar) {
        w(qubVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            gl.d3(new yd((Object) this, i, (byte) 7));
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
        ru6 ru6Var;
        Uri uri2;
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        ju6 S0 = qi8Var.S0();
        ru6 U0 = qi8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!qi8Var.m0(16) || !qi8Var.P0()) && qi8Var.m0(16)) {
            j2 = qi8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((ru6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        a96 X = cz6Var.m.X(U0);
        if (X != null) {
            uz6Var.u = null;
            if (!X.isDone()) {
                j = j2;
                uri = uri3;
                ru6Var = U0;
                a70 a70Var = new a70(this, ru6Var, str, uri, j);
                str = str;
                uz6Var.u = a70Var;
                Handler handler = cz6Var.l;
                Objects.requireNonNull(handler);
                X.b(new ut4((Object) X, (Object) a70Var, (byte) 0), new h40(handler, (byte) 1));
                uz6Var.p.M(p36.b(ru6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) cqe.a(X);
            } catch (CancellationException | ExecutionException e) {
                bid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        ru6Var = U0;
        uz6Var.p.M(p36.b(ru6Var, str, uri, j, bitmap));
    }

    public final void w(qub qubVar) {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        if (!uz6Var.l0() || qubVar.p()) {
            uz6Var.p.P(null);
            return;
        }
        int i = p36.a;
        ArrayList arrayList = new ArrayList();
        pub pubVar = new pub();
        for (int i2 = 0; i2 < qubVar.o(); i2++) {
            arrayList.add(qubVar.m(i2, pubVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        sz6 sz6Var = new sz6(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((ju6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                sz6Var.run();
            } else {
                a96 b0 = cz6Var.m.b0(bArr);
                arrayList2.add(b0);
                Handler handler = cz6Var.l;
                Objects.requireNonNull(handler);
                b0.b(sz6Var, new h40(handler, (byte) 1));
            }
        }
    }

    @Override // ay6
    public final void e() {
    }

    @Override // ay6
    public final void b(int i) {
    }

    @Override // ay6
    public final void d(int i, w36 w36Var) {
    }

    @Override // ay6
    public final void g(int i, tca tcaVar) {
    }

    @Override // ay6
    public final void c(int i, int i2, int i3) {
    }

    @Override // ay6
    public final void h(int i, mi8 mi8Var, bi8 bi8Var, boolean z, boolean z2) {
    }

    public a70(uz6 uz6Var) {
        this.e = uz6Var;
        this.b = ru6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a70(a70 a70Var, ru6 ru6Var, String str, Uri uri, long j) {
        this.e = a70Var;
        this.b = ru6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a70(MediaController mediaController, fhc fhcVar, File file, wp6 wp6Var) {
        this.e = mediaController;
        this.b = fhcVar;
        this.c = file;
        this.d = wp6Var;
        this.a = 0L;
    }
}
