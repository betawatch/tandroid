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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s90 implements l17, x15, k97 {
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
    public s90(Context context, dz8 dz8Var, final r90 r90Var, boolean z, int i, bqd bqdVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, bqdVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = r90Var;
        if (dz8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, oo6.M0(2131753710, null), false, bqdVar).setOnClickListener(new p90(dz8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, oo6.M0(2131753835, null), false, bqdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, oo6.M0(2131753832, null), false, bqdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, oo6.M0(2131753834, null), false, bqdVar).setOnClickListener(new View.OnClickListener(this) { // from class: q90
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
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? oo6.M0(2131753817, null) : oo6.M0(2131753818, null), false, bqdVar).setOnClickListener(new wh(this, context, i, bqdVar, r90Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, oo6.M0(2131753816, null), false, bqdVar);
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
            if (bqdVar != null) {
                int i3 = fqd.k7;
                yz yzVar = new yz((byte) 10);
                yz yzVar2 = new yz((byte) 11);
                int P = hrd.P(i3, -1, 0, 0.0f, null);
                yzVar2.d(P, c);
                brd w = hrd.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = yzVar;
                w.o = yzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, bqdVar);
                    hrd.h(fqd.B8, bqdVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, hyg.o(-1, 8));
                    nj6 nj6Var = new nj6(context, null);
                    this.e = nj6Var;
                    nj6Var.setTag(R.id.fit_width_tag, 1);
                    nj6Var.setPadding(an.M(13.0f), 0, an.M(13.0f), an.M(8.0f));
                    nj6Var.setTextSize(1, 13.0f);
                    hrd.X(nj6Var, fqd.y8, null);
                    nj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    hrd.G(nj6Var, fqd.D6, null);
                    nj6Var.setText(oo6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(nj6Var, hyg.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = fqd.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // k97
    public final void a(int i, wqa wqaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = wqaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        ea7 ea7Var = ((eb7) this.e).p;
        String str = wqaVar.b;
        ea7Var.getClass();
        if (TextUtils.isEmpty(str)) {
            no6.j("event cannot be null or empty");
        } else {
            ((u97) ea7Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // k97
    public final void f(int i, vv8 vv8Var) {
        eb7 eb7Var = (eb7) this.e;
        ma7 ma7Var = eb7Var.j;
        ma7Var.t();
        kw8 kw8Var = ma7Var.t;
        byte b = kw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (eb7Var.v != b) {
            eb7Var.v = b;
            ((u97) eb7Var.p.b).a.setFlags(b | 3);
        }
        eb7Var.q0(kw8Var);
    }

    @Override // x15
    public final void g(Throwable th) {
        if (this != ((eb7) ((s90) this.e).e).u) {
            return;
        }
        flf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // k97
    public final void j(int i, sra sraVar, boolean z, boolean z2, int i2) {
        eb7 eb7Var = (eb7) this.e;
        ma7 ma7Var = eb7Var.j;
        ma7Var.t();
        eb7Var.q0(ma7Var.t);
    }

    public final boolean k() {
        return ((die) this.b).W;
    }

    public final void l(long j, float f) {
        if (((die) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((die) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            k17 k17Var = (k17) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            die dieVar = k17Var.b;
            boolean z = dieVar.X;
            if (z) {
                dieVar.X = false;
            }
            an.h3(new o07(mediaController, false, false, k17Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((r90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        eb7 eb7Var = (eb7) this.e;
        ma7 ma7Var = eb7Var.j;
        ma7Var.t();
        kw8 kw8Var = ma7Var.t;
        kw8Var.H().getClass();
        ((u97) eb7Var.p.b).a.setPlaybackToLocal((kw8Var.m0(21) ? kw8Var.F() : c20.i).b());
    }

    public final void o(x57 x57Var) {
        v();
        eb7 eb7Var = (eb7) this.e;
        ea7 ea7Var = eb7Var.p;
        if (x57Var == null) {
            ((u97) ea7Var.b).a.setRatingType(0);
        } else {
            ((u97) ea7Var.b).a.setRatingType(if6.e(x57Var.d.i));
        }
        ma7 ma7Var = eb7Var.j;
        ma7Var.t();
        eb7Var.q0(ma7Var.t);
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        eb7 eb7Var = (eb7) ((s90) this.e).e;
        if (this != eb7Var.u) {
            return;
        }
        eb7Var.p.H(if6.b((f67) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ma7 ma7Var = eb7Var.j;
        ufe.c0(ma7Var.o, new ga7(ma7Var, (byte) 0));
    }

    public final void p(int i, kw8 kw8Var) {
        eb7 eb7Var = (eb7) this.e;
        t(kw8Var.T0());
        q(kw8Var.m0(18) ? kw8Var.g0() : f67.M);
        kw8Var.U0();
        v();
        s(kw8Var.F0());
        r(kw8Var.x0());
        kw8Var.H();
        n();
        byte b = kw8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (eb7Var.v != b) {
            eb7Var.v = b;
            ((u97) eb7Var.p.b).a.setFlags(b | 3);
        }
        o(kw8Var.S0());
    }

    public final void q(f67 f67Var) {
        eb7 eb7Var = (eb7) this.e;
        ea7 ea7Var = eb7Var.p;
        CharSequence queueTitle = ((p17) ((yo4) ea7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = f67Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!eb7Var.l0()) {
            charSequence = null;
        }
        ((u97) ea7Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        ea7 ea7Var = ((eb7) this.e).p;
        int i2 = if6.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                flf.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        u97 u97Var = (u97) ea7Var.b;
        if (u97Var.j != b) {
            u97Var.j = b;
            synchronized (u97Var.d) {
                int beginBroadcast = u97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            flf.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        ea7 ea7Var = ((eb7) this.e).p;
        int i = if6.a;
        u97 u97Var = (u97) ea7Var.b;
        if (u97Var.k != z) {
            u97Var.k = z ? 1 : 0;
            synchronized (u97Var.d) {
                int beginBroadcast = u97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            flf.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(nud nudVar) {
        w(nudVar);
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
        f67 f67Var;
        Uri uri2;
        eb7 eb7Var = (eb7) this.e;
        ma7 ma7Var = eb7Var.j;
        ma7Var.t();
        kw8 kw8Var = ma7Var.t;
        x57 S0 = kw8Var.S0();
        f67 U0 = kw8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!kw8Var.m0(16) || !kw8Var.P0()) && kw8Var.m0(16)) {
            j2 = kw8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((f67) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        vk6 M = ma7Var.m.M(U0);
        if (M != null) {
            eb7Var.u = null;
            if (!M.isDone()) {
                j = j2;
                uri = uri3;
                f67Var = U0;
                s90 s90Var = new s90(this, f67Var, str, uri, j);
                str = str;
                eb7Var.u = s90Var;
                Handler handler = ma7Var.l;
                Objects.requireNonNull(handler);
                M.b(new y15((Object) M, (Object) s90Var, (byte) 0), new z60(handler, (byte) 1));
                eb7Var.p.H(if6.b(f67Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) wtg.a(M);
            } catch (CancellationException | ExecutionException e) {
                flf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        f67Var = U0;
        eb7Var.p.H(if6.b(f67Var, str, uri, j, bitmap));
    }

    public final void w(nud nudVar) {
        eb7 eb7Var = (eb7) this.e;
        ma7 ma7Var = eb7Var.j;
        if (!eb7Var.l0() || nudVar.p()) {
            eb7Var.p.J(null);
            return;
        }
        int i = if6.a;
        ArrayList arrayList = new ArrayList();
        mud mudVar = new mud();
        for (int i2 = 0; i2 < nudVar.o(); i2++) {
            arrayList.add(nudVar.m(i2, mudVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        cb7 cb7Var = new cb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((x57) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                cb7Var.run();
            } else {
                vk6 S = ma7Var.m.S(bArr);
                arrayList2.add(S);
                Handler handler = ma7Var.l;
                Objects.requireNonNull(handler);
                S.b(cb7Var, new z60(handler, (byte) 1));
            }
        }
    }

    @Override // k97
    public final void e() {
    }

    @Override // k97
    public final void b(int i) {
    }

    @Override // k97
    public final void d(int i, pf6 pf6Var) {
    }

    @Override // k97
    public final void h(int i, vra vraVar) {
    }

    @Override // k97
    public final void c(int i, int i2, int i3) {
    }

    @Override // k97
    public final void i(int i, gw8 gw8Var, vv8 vv8Var, boolean z, boolean z2) {
    }

    public s90(eb7 eb7Var) {
        this.e = eb7Var;
        this.b = f67.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public s90(s90 s90Var, f67 f67Var, String str, Uri uri, long j) {
        this.e = s90Var;
        this.b = f67Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public s90(MediaController mediaController, die dieVar, File file, k17 k17Var) {
        this.e = mediaController;
        this.b = dieVar;
        this.c = file;
        this.d = k17Var;
        this.a = 0L;
    }
}
