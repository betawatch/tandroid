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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j80 implements wu6, sw4, w27 {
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
    public j80(Context context, xr8 xr8Var, final i80 i80Var, boolean z, int i, rxb rxbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, rxbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = i80Var;
        if (xr8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, fi6.M0(2131753742, null), false, rxbVar).setOnClickListener(new g80(xr8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, fi6.M0(2131753867, null), false, rxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        i80Var2.u(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.u(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.u(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.u(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, fi6.M0(2131753864, null), false, rxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        i80Var2.u(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.u(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.u(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.u(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, fi6.M0(2131753866, null), false, rxbVar).setOnClickListener(new View.OnClickListener(this) { // from class: h80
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
                        i80Var2.u(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.u(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.u(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.u(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? fi6.M0(2131753849, null) : fi6.M0(2131753850, null), false, rxbVar).setOnClickListener(new wg(this, context, i, rxbVar, i80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, fi6.M0(2131753848, null), false, rxbVar);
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
                        i80Var2.u(86400, 70);
                        break;
                    case 1:
                        j80Var.m();
                        i80Var2.u(604800, 70);
                        break;
                    case 2:
                        j80Var.m();
                        i80Var2.u(2678400, 70);
                        break;
                    default:
                        j80Var.m();
                        i80Var2.u(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (rxbVar != null) {
                int i3 = vxb.k7;
                g10 g10Var = new g10(b5);
                g10 g10Var2 = new g10((byte) 9);
                int P = xyb.P(i3, -1, 0, 0.0f, null);
                g10Var2.e(P, c);
                ryb w = xyb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = g10Var;
                w.o = g10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, rxbVar);
                    xyb.h(vxb.B8, rxbVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, x2f.o(-1, 8));
                    dd6 dd6Var = new dd6(context, null);
                    this.e = dd6Var;
                    dd6Var.setTag(R.id.fit_width_tag, 1);
                    dd6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
                    dd6Var.setTextSize(1, 13.0f);
                    xyb.X(dd6Var, vxb.y8, null);
                    dd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    xyb.G(dd6Var, vxb.D6, null);
                    dd6Var.setText(fi6.M0(2131753834, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(dd6Var, x2f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = vxb.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // w27
    public final void a(int i, jia jiaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = jiaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        r37 r37Var = ((r47) this.e).p;
        String str = jiaVar.b;
        r37Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ei6.j("event cannot be null or empty");
        } else {
            ((h37) r37Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // w27
    public final void f(int i, qo8 qo8Var) {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        byte b = fp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (r47Var.v != b) {
            r47Var.v = b;
            ((h37) r47Var.p.b).a.setFlags(b | 3);
        }
        r47Var.q0(fp8Var);
    }

    @Override // w27
    public final void i(int i, fja fjaVar, boolean z, boolean z2, int i2) {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        r47Var.q0(a47Var.t);
    }

    public final boolean j() {
        return ((qoc) this.b).V;
    }

    @Override // sw4
    public final void k(Throwable th) {
        if (this != ((r47) ((j80) this.e).e).u) {
            return;
        }
        zpd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        qoc qocVar = (qoc) this.b;
        if (qocVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (qocVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            vu6 vu6Var = (vu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.J1;
            qoc qocVar2 = vu6Var.b;
            boolean z = qocVar2.W;
            if (z) {
                qocVar2.W = false;
            }
            bm.f3(new wt6(mediaController, false, false, vu6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        fp8Var.H().getClass();
        ((h37) r47Var.p.b).a.setPlaybackToLocal((fp8Var.m0(21) ? fp8Var.F() : y00.i).b());
    }

    public final void o(hz6 hz6Var) {
        v();
        r47 r47Var = (r47) this.e;
        r37 r37Var = r47Var.p;
        if (hz6Var == null) {
            ((h37) r37Var.b).a.setRatingType(0);
        } else {
            ((h37) r37Var.b).a.setRatingType(a96.e(hz6Var.d.i));
        }
        a47 a47Var = r47Var.j;
        a47Var.t();
        r47Var.q0(a47Var.t);
    }

    @Override // sw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        r47 r47Var = (r47) ((j80) this.e).e;
        if (this != r47Var.u) {
            return;
        }
        r47Var.p.R(a96.b((pz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        a47 a47Var = r47Var.j;
        gmc.X(a47Var.o, new t37(a47Var, (byte) 0));
    }

    public final void p(int i, fp8 fp8Var) {
        r47 r47Var = (r47) this.e;
        t(fp8Var.T0());
        q(fp8Var.m0(18) ? fp8Var.g0() : pz6.M);
        fp8Var.U0();
        v();
        s(fp8Var.F0());
        r(fp8Var.x0());
        fp8Var.H();
        n();
        byte b = fp8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (r47Var.v != b) {
            r47Var.v = b;
            ((h37) r47Var.p.b).a.setFlags(b | 3);
        }
        o(fp8Var.S0());
    }

    public final void q(pz6 pz6Var) {
        r47 r47Var = (r47) this.e;
        r37 r37Var = r47Var.p;
        CharSequence queueTitle = ((av6) ((ul4) r37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = pz6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!r47Var.l0()) {
            charSequence = null;
        }
        ((h37) r37Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        r37 r37Var = ((r47) this.e).p;
        int i2 = a96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                zpd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        h37 h37Var = (h37) r37Var.b;
        if (h37Var.j != b) {
            h37Var.j = b;
            synchronized (h37Var.d) {
                int beginBroadcast = h37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = h37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            zpd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        r37 r37Var = ((r47) this.e).p;
        int i = a96.a;
        h37 h37Var = (h37) r37Var.b;
        if (h37Var.k != z) {
            h37Var.k = z ? 1 : 0;
            synchronized (h37Var.d) {
                int beginBroadcast = h37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = h37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            zpd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(a2c a2cVar) {
        w(a2cVar);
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
        pz6 pz6Var;
        Uri uri2;
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        hz6 S0 = fp8Var.S0();
        pz6 U0 = fp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!fp8Var.m0(16) || !fp8Var.P0()) && fp8Var.m0(16)) {
            j2 = fp8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((pz6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        le6 H = a47Var.m.H(U0);
        if (H != null) {
            r47Var.u = null;
            if (!H.isDone()) {
                j = j2;
                uri = uri3;
                pz6Var = U0;
                j80 j80Var = new j80(this, pz6Var, str, uri, j);
                str = str;
                r47Var.u = j80Var;
                Handler handler = a47Var.l;
                Objects.requireNonNull(handler);
                H.b(new tw4((Object) H, (Object) j80Var, (byte) 0), new q50(handler, (byte) 1));
                r47Var.p.R(a96.b(pz6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) dye.a(H);
            } catch (CancellationException | ExecutionException e) {
                zpd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        pz6Var = U0;
        r47Var.p.R(a96.b(pz6Var, str, uri, j, bitmap));
    }

    public final void w(a2c a2cVar) {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        if (!r47Var.l0() || a2cVar.p()) {
            r47Var.p.U(null);
            return;
        }
        int i = a96.a;
        ArrayList arrayList = new ArrayList();
        z1c z1cVar = new z1c();
        for (int i2 = 0; i2 < a2cVar.o(); i2++) {
            arrayList.add(a2cVar.m(i2, z1cVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        u37 u37Var = new u37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((hz6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                u37Var.run();
            } else {
                le6 N = a47Var.m.N(bArr);
                arrayList2.add(N);
                Handler handler = a47Var.l;
                Objects.requireNonNull(handler);
                N.b(u37Var, new q50(handler, (byte) 1));
            }
        }
    }

    @Override // w27
    public final void e() {
    }

    @Override // w27
    public final void b(int i) {
    }

    @Override // w27
    public final void d(int i, h96 h96Var) {
    }

    @Override // w27
    public final void g(int i, jja jjaVar) {
    }

    @Override // w27
    public final void c(int i, int i2, int i3) {
    }

    @Override // w27
    public final void h(int i, bp8 bp8Var, qo8 qo8Var, boolean z, boolean z2) {
    }

    public j80(r47 r47Var) {
        this.e = r47Var;
        this.b = pz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, pz6 pz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = pz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, qoc qocVar, File file, vu6 vu6Var) {
        this.e = mediaController;
        this.b = qocVar;
        this.c = file;
        this.d = vu6Var;
        this.a = 0L;
    }
}
