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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d80 implements it6, cw4, k17 {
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
    public d80(Context context, cq8 cq8Var, final c80 c80Var, boolean z, int i, nvb nvbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, nvbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = c80Var;
        if (cq8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, fg6.M0(2131753741, null), false, nvbVar).setOnClickListener(new a80(cq8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, fg6.M0(2131753866, null), false, nvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: b80
            public final /* synthetic */ d80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                c80 c80Var2 = c80Var;
                d80 d80Var = this.b;
                switch (b3) {
                    case 0:
                        d80Var.m();
                        c80Var2.p(86400, 70);
                        break;
                    case 1:
                        d80Var.m();
                        c80Var2.p(604800, 70);
                        break;
                    case 2:
                        d80Var.m();
                        c80Var2.p(2678400, 70);
                        break;
                    default:
                        d80Var.m();
                        c80Var2.p(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, fg6.M0(2131753863, null), false, nvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: b80
            public final /* synthetic */ d80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                c80 c80Var2 = c80Var;
                d80 d80Var = this.b;
                switch (b3) {
                    case 0:
                        d80Var.m();
                        c80Var2.p(86400, 70);
                        break;
                    case 1:
                        d80Var.m();
                        c80Var2.p(604800, 70);
                        break;
                    case 2:
                        d80Var.m();
                        c80Var2.p(2678400, 70);
                        break;
                    default:
                        d80Var.m();
                        c80Var2.p(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, fg6.M0(2131753865, null), false, nvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: b80
            public final /* synthetic */ d80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                c80 c80Var2 = c80Var;
                d80 d80Var = this.b;
                switch (b32) {
                    case 0:
                        d80Var.m();
                        c80Var2.p(86400, 70);
                        break;
                    case 1:
                        d80Var.m();
                        c80Var2.p(604800, 70);
                        break;
                    case 2:
                        d80Var.m();
                        c80Var2.p(2678400, 70);
                        break;
                    default:
                        d80Var.m();
                        c80Var2.p(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? fg6.M0(2131753848, null) : fg6.M0(2131753849, null), false, nvbVar).setOnClickListener(new qg(this, context, i, nvbVar, c80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, fg6.M0(2131753847, null), false, nvbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: b80
            public final /* synthetic */ d80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                c80 c80Var2 = c80Var;
                d80 d80Var = this.b;
                switch (b32) {
                    case 0:
                        d80Var.m();
                        c80Var2.p(86400, 70);
                        break;
                    case 1:
                        d80Var.m();
                        c80Var2.p(604800, 70);
                        break;
                    case 2:
                        d80Var.m();
                        c80Var2.p(2678400, 70);
                        break;
                    default:
                        d80Var.m();
                        c80Var2.p(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (nvbVar != null) {
                int i3 = svb.q7;
                b10 b10Var = new b10(b5);
                b10 b10Var2 = new b10((byte) 9);
                int P = qwb.P(i3, -1, 0, 0.0f, null);
                b10Var2.e(P, c);
                kwb w = qwb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = b10Var;
                w.o = b10Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, nvbVar);
                    qwb.h(svb.H8, nvbVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n0f.o(-1, 8));
                    db6 db6Var = new db6(context, null);
                    this.e = db6Var;
                    db6Var.setTag(R.id.fit_width_tag, 1);
                    db6Var.setPadding(ul.M(13.0f), 0, ul.M(13.0f), ul.M(8.0f));
                    db6Var.setTextSize(1, 13.0f);
                    qwb.X(db6Var, svb.E8, null);
                    db6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    qwb.G(db6Var, svb.J6, null);
                    db6Var.setText(fg6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(db6Var, n0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = svb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // k17
    public final void a(int i, mga mgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = mgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        e27 e27Var = ((e37) this.e).p;
        String str = mgaVar.b;
        e27Var.getClass();
        if (TextUtils.isEmpty(str)) {
            eg6.i("event cannot be null or empty");
        } else {
            ((u17) e27Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // k17
    public final void f(int i, tm8 tm8Var) {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        byte b = in8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (e37Var.v != b) {
            e37Var.v = b;
            ((u17) e37Var.p.b).a.setFlags(b | 3);
        }
        e37Var.q0(in8Var);
    }

    @Override // k17
    public final void i(int i, iha ihaVar, boolean z, boolean z2, int i2) {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        e37Var.q0(m27Var.t);
    }

    public final boolean j() {
        return ((lmc) this.b).V;
    }

    @Override // cw4
    public final void k(Throwable th) {
        if (this != ((e37) ((d80) this.e).e).u) {
            return;
        }
        vnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        lmc lmcVar = (lmc) this.b;
        if (lmcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (lmcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            ht6 ht6Var = (ht6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            lmc lmcVar2 = ht6Var.b;
            boolean z = lmcVar2.W;
            if (z) {
                lmcVar2.W = false;
            }
            ul.e3(new es6(mediaController, false, false, ht6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((c80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        in8Var.H().getClass();
        ((u17) e37Var.p.b).a.setPlaybackToLocal((in8Var.m0(21) ? in8Var.F() : t00.i).b());
    }

    public final void o(tx6 tx6Var) {
        v();
        e37 e37Var = (e37) this.e;
        e27 e27Var = e37Var.p;
        if (tx6Var == null) {
            ((u17) e27Var.b).a.setRatingType(0);
        } else {
            ((u17) e27Var.b).a.setRatingType(z66.e(tx6Var.d.i));
        }
        m27 m27Var = e37Var.j;
        m27Var.t();
        e37Var.q0(m27Var.t);
    }

    @Override // cw4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        e37 e37Var = (e37) ((d80) this.e).e;
        if (this != e37Var.u) {
            return;
        }
        e37Var.p.R(z66.b((by6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        m27 m27Var = e37Var.j;
        dkc.X(m27Var.o, new g27(m27Var, (byte) 0));
    }

    public final void p(int i, in8 in8Var) {
        e37 e37Var = (e37) this.e;
        t(in8Var.T0());
        q(in8Var.m0(18) ? in8Var.g0() : by6.M);
        in8Var.U0();
        v();
        s(in8Var.F0());
        r(in8Var.x0());
        in8Var.H();
        n();
        byte b = in8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (e37Var.v != b) {
            e37Var.v = b;
            ((u17) e37Var.p.b).a.setFlags(b | 3);
        }
        o(in8Var.S0());
    }

    public final void q(by6 by6Var) {
        e37 e37Var = (e37) this.e;
        e27 e27Var = e37Var.p;
        CharSequence queueTitle = ((mt6) ((kt4) e27Var.c).b).a.getQueueTitle();
        CharSequence charSequence = by6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!e37Var.l0()) {
            charSequence = null;
        }
        ((u17) e27Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        e27 e27Var = ((e37) this.e).p;
        int i2 = z66.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                vnd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        u17 u17Var = (u17) e27Var.b;
        if (u17Var.j != b) {
            u17Var.j = b;
            synchronized (u17Var.d) {
                int beginBroadcast = u17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((so5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            vnd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        e27 e27Var = ((e37) this.e).p;
        int i = z66.a;
        u17 u17Var = (u17) e27Var.b;
        if (u17Var.k != z) {
            u17Var.k = z ? 1 : 0;
            synchronized (u17Var.d) {
                int beginBroadcast = u17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((so5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            vnd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(uzb uzbVar) {
        w(uzbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            ul.e3(new ne((Object) this, i, (byte) 7));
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
        by6 by6Var;
        Uri uri2;
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        tx6 S0 = in8Var.S0();
        by6 U0 = in8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!in8Var.m0(16) || !in8Var.P0()) && in8Var.m0(16)) {
            j2 = in8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((by6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        lc6 F = m27Var.m.F(U0);
        if (F != null) {
            e37Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                by6Var = U0;
                d80 d80Var = new d80(this, by6Var, str, uri, j);
                str = str;
                e37Var.u = d80Var;
                Handler handler = m27Var.l;
                Objects.requireNonNull(handler);
                F.b(new dw4((Object) F, (Object) d80Var, (byte) 0), new k50(handler, (byte) 1));
                e37Var.p.R(z66.b(by6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) yve.a(F);
            } catch (CancellationException | ExecutionException e) {
                vnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        by6Var = U0;
        e37Var.p.R(z66.b(by6Var, str, uri, j, bitmap));
    }

    public final void w(uzb uzbVar) {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        if (!e37Var.l0() || uzbVar.p()) {
            e37Var.p.U(null);
            return;
        }
        int i = z66.a;
        ArrayList arrayList = new ArrayList();
        tzb tzbVar = new tzb();
        for (int i2 = 0; i2 < uzbVar.o(); i2++) {
            arrayList.add(uzbVar.m(i2, tzbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        c37 c37Var = new c37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((tx6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                c37Var.run();
            } else {
                lc6 O = m27Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = m27Var.l;
                Objects.requireNonNull(handler);
                O.b(c37Var, new k50(handler, (byte) 1));
            }
        }
    }

    @Override // k17
    public final void e() {
    }

    @Override // k17
    public final void b(int i) {
    }

    @Override // k17
    public final void d(int i, g76 g76Var) {
    }

    @Override // k17
    public final void g(int i, lha lhaVar) {
    }

    @Override // k17
    public final void c(int i, int i2, int i3) {
    }

    @Override // k17
    public final void h(int i, en8 en8Var, tm8 tm8Var, boolean z, boolean z2) {
    }

    public d80(e37 e37Var) {
        this.e = e37Var;
        this.b = by6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public d80(d80 d80Var, by6 by6Var, String str, Uri uri, long j) {
        this.e = d80Var;
        this.b = by6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public d80(MediaController mediaController, lmc lmcVar, File file, ht6 ht6Var) {
        this.e = mediaController;
        this.b = lmcVar;
        this.c = file;
        this.d = ht6Var;
        this.a = 0L;
    }
}
