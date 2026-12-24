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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j80 implements dw6, cx4, f47 {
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
    public j80(Context context, tt8 tt8Var, final i80 i80Var, boolean z, int i, k0c k0cVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, k0cVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = i80Var;
        if (tt8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, wi6.M0(2131753742, null), false, k0cVar).setOnClickListener(new g80(tt8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, wi6.M0(2131753867, null), false, k0cVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        j80Var.l();
                        i80Var2.j(86400, 70);
                        break;
                    case 1:
                        j80Var.l();
                        i80Var2.j(604800, 70);
                        break;
                    case 2:
                        j80Var.l();
                        i80Var2.j(2678400, 70);
                        break;
                    default:
                        j80Var.l();
                        i80Var2.j(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, wi6.M0(2131753864, null), false, k0cVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        j80Var.l();
                        i80Var2.j(86400, 70);
                        break;
                    case 1:
                        j80Var.l();
                        i80Var2.j(604800, 70);
                        break;
                    case 2:
                        j80Var.l();
                        i80Var2.j(2678400, 70);
                        break;
                    default:
                        j80Var.l();
                        i80Var2.j(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, wi6.M0(2131753866, null), false, k0cVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        j80Var.l();
                        i80Var2.j(86400, 70);
                        break;
                    case 1:
                        j80Var.l();
                        i80Var2.j(604800, 70);
                        break;
                    case 2:
                        j80Var.l();
                        i80Var2.j(2678400, 70);
                        break;
                    default:
                        j80Var.l();
                        i80Var2.j(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? wi6.M0(2131753849, null) : wi6.M0(2131753850, null), false, k0cVar).setOnClickListener(new wg(this, context, i, k0cVar, i80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, wi6.M0(2131753848, null), false, k0cVar);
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
                        j80Var.l();
                        i80Var2.j(86400, 70);
                        break;
                    case 1:
                        j80Var.l();
                        i80Var2.j(604800, 70);
                        break;
                    case 2:
                        j80Var.l();
                        i80Var2.j(2678400, 70);
                        break;
                    default:
                        j80Var.l();
                        i80Var2.j(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (k0cVar != null) {
                int i3 = p0c.k7;
                sz szVar = new sz((byte) 9);
                sz szVar2 = new sz((byte) 10);
                int P = r1c.P(i3, -1, 0, 0.0f, null);
                szVar2.d(P, c);
                l1c w = r1c.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = szVar;
                w.o = szVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, k0cVar);
                    r1c.h(p0c.B8, k0cVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n6f.o(-1, 8));
                    ud6 ud6Var = new ud6(context, null);
                    this.e = ud6Var;
                    ud6Var.setTag(R.id.fit_width_tag, 1);
                    ud6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    ud6Var.setTextSize(1, 13.0f);
                    r1c.X(ud6Var, p0c.y8, null);
                    ud6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    r1c.G(ud6Var, p0c.D6, null);
                    ud6Var.setText(wi6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ud6Var, n6f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = p0c.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // f47
    public final void a(int i, lka lkaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = lkaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        a57 a57Var = ((z57) this.e).p;
        String str = lkaVar.b;
        a57Var.getClass();
        if (TextUtils.isEmpty(str)) {
            vi6.i("event cannot be null or empty");
        } else {
            ((q47) a57Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // f47
    public final void f(int i, mq8 mq8Var) {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        byte b = br8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (z57Var.v != b) {
            z57Var.v = b;
            ((q47) z57Var.p.b).a.setFlags(b | 3);
        }
        z57Var.q0(br8Var);
    }

    @Override // f47
    public final void i(int i, hla hlaVar, boolean z, boolean z2, int i2) {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        z57Var.q0(i57Var.t);
    }

    public final boolean j() {
        return ((fsc) this.b).V;
    }

    public final void k(long j, float f) {
        if (((fsc) this.b).V) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((fsc) this.b).X || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            cw6 cw6Var = (cw6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            fsc fscVar = cw6Var.b;
            boolean z = fscVar.W;
            if (z) {
                fscVar.W = false;
            }
            bm.g3(new ev6(mediaController, false, false, cw6Var, file, f, 0L, z, j2));
        }
    }

    public final void l() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    @Override // cx4
    public final void m(Throwable th) {
        if (this != ((z57) ((j80) this.e).e).u) {
            return;
        }
        rtd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void n() {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        br8Var.H().getClass();
        ((q47) z57Var.p.b).a.setPlaybackToLocal((br8Var.m0(21) ? br8Var.F() : z00.i).b());
    }

    public final void o(p07 p07Var) {
        v();
        z57 z57Var = (z57) this.e;
        a57 a57Var = z57Var.p;
        if (p07Var == null) {
            ((q47) a57Var.b).a.setRatingType(0);
        } else {
            ((q47) a57Var.b).a.setRatingType(r96.e(p07Var.d.i));
        }
        i57 i57Var = z57Var.j;
        i57Var.t();
        z57Var.q0(i57Var.t);
    }

    @Override // cx4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        z57 z57Var = (z57) ((j80) this.e).e;
        if (this != z57Var.u) {
            return;
        }
        z57Var.p.U(r96.b((x07) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        i57 i57Var = z57Var.j;
        spc.X(i57Var.o, new c57(i57Var, (byte) 0));
    }

    public final void p(int i, br8 br8Var) {
        z57 z57Var = (z57) this.e;
        t(br8Var.T0());
        q(br8Var.m0(18) ? br8Var.g0() : x07.M);
        br8Var.U0();
        v();
        s(br8Var.F0());
        r(br8Var.x0());
        br8Var.H();
        n();
        byte b = br8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (z57Var.v != b) {
            z57Var.v = b;
            ((q47) z57Var.p.b).a.setFlags(b | 3);
        }
        o(br8Var.S0());
    }

    public final void q(x07 x07Var) {
        z57 z57Var = (z57) this.e;
        a57 a57Var = z57Var.p;
        CharSequence queueTitle = ((hw6) ((pr4) a57Var.c).b).a.getQueueTitle();
        CharSequence charSequence = x07Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!z57Var.l0()) {
            charSequence = null;
        }
        ((q47) a57Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        a57 a57Var = ((z57) this.e).p;
        int i2 = r96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                rtd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        q47 q47Var = (q47) a57Var.b;
        if (q47Var.j != b) {
            q47Var.j = b;
            synchronized (q47Var.d) {
                int beginBroadcast = q47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = q47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((gr5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rtd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        a57 a57Var = ((z57) this.e).p;
        int i = r96.a;
        q47 q47Var = (q47) a57Var.b;
        if (q47Var.k != z) {
            q47Var.k = z ? 1 : 0;
            synchronized (q47Var.d) {
                int beginBroadcast = q47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = q47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((gr5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rtd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(y4c y4cVar) {
        w(y4cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            bm.g3(new be((Object) this, i, (byte) 8));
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
        x07 x07Var;
        Uri uri2;
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        p07 S0 = br8Var.S0();
        x07 U0 = br8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!br8Var.m0(16) || !br8Var.P0()) && br8Var.m0(16)) {
            j2 = br8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((x07) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        cf6 F = i57Var.m.F(U0);
        if (F != null) {
            z57Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                x07Var = U0;
                j80 j80Var = new j80(this, x07Var, str, uri, j);
                str = str;
                z57Var.u = j80Var;
                Handler handler = i57Var.l;
                Objects.requireNonNull(handler);
                F.b(new dx4((Object) F, (Object) j80Var, (byte) 0), new q50(handler, (byte) 1));
                z57Var.p.U(r96.b(x07Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) v1f.a(F);
            } catch (CancellationException | ExecutionException e) {
                rtd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        x07Var = U0;
        z57Var.p.U(r96.b(x07Var, str, uri, j, bitmap));
    }

    public final void w(y4c y4cVar) {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        if (!z57Var.l0() || y4cVar.p()) {
            z57Var.p.Z(null);
            return;
        }
        int i = r96.a;
        ArrayList arrayList = new ArrayList();
        x4c x4cVar = new x4c();
        for (int i2 = 0; i2 < y4cVar.o(); i2++) {
            arrayList.add(y4cVar.m(i2, x4cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        hd5 hd5Var = new hd5((Object) this, (Object) new AtomicInteger(0), (Object) arrayList, (Object) arrayList2, (byte) 29);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((p07) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                hd5Var.run();
            } else {
                cf6 O = i57Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = i57Var.l;
                Objects.requireNonNull(handler);
                O.b(hd5Var, new q50(handler, (byte) 1));
            }
        }
    }

    @Override // f47
    public final void e() {
    }

    @Override // f47
    public final void b(int i) {
    }

    @Override // f47
    public final void d(int i, y96 y96Var) {
    }

    @Override // f47
    public final void g(int i, mla mlaVar) {
    }

    @Override // f47
    public final void c(int i, int i2, int i3) {
    }

    @Override // f47
    public final void h(int i, xq8 xq8Var, mq8 mq8Var, boolean z, boolean z2) {
    }

    public j80(z57 z57Var) {
        this.e = z57Var;
        this.b = x07.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, x07 x07Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = x07Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, fsc fscVar, File file, cw6 cw6Var) {
        this.e = mediaController;
        this.b = fscVar;
        this.c = file;
        this.d = cw6Var;
        this.a = 0L;
    }
}
