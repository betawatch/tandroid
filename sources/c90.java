// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c90 implements lw0, iw6, zx4, i47 {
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
    public c90(Context context, lt8 lt8Var, final b90 b90Var, boolean z, int i, ule uleVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, uleVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = b90Var;
        if (lt8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, fj6.M0(2131753710, null), false, uleVar).setOnClickListener(new z80(lt8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, fj6.M0(2131753835, null), false, uleVar).setOnClickListener(new View.OnClickListener(this) { // from class: a90
            public final /* synthetic */ c90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b90 b90Var2 = b90Var;
                c90 c90Var = this.b;
                switch (b3) {
                    case 0:
                        c90Var.t();
                        b90Var2.x(86400, 70);
                        break;
                    case 1:
                        c90Var.t();
                        b90Var2.x(604800, 70);
                        break;
                    case 2:
                        c90Var.t();
                        b90Var2.x(2678400, 70);
                        break;
                    default:
                        c90Var.t();
                        b90Var2.x(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, fj6.M0(2131753832, null), false, uleVar).setOnClickListener(new View.OnClickListener(this) { // from class: a90
            public final /* synthetic */ c90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b90 b90Var2 = b90Var;
                c90 c90Var = this.b;
                switch (b3) {
                    case 0:
                        c90Var.t();
                        b90Var2.x(86400, 70);
                        break;
                    case 1:
                        c90Var.t();
                        b90Var2.x(604800, 70);
                        break;
                    case 2:
                        c90Var.t();
                        b90Var2.x(2678400, 70);
                        break;
                    default:
                        c90Var.t();
                        b90Var2.x(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, fj6.M0(2131753834, null), false, uleVar).setOnClickListener(new View.OnClickListener(this) { // from class: a90
            public final /* synthetic */ c90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                b90 b90Var2 = b90Var;
                c90 c90Var = this.b;
                switch (b32) {
                    case 0:
                        c90Var.t();
                        b90Var2.x(86400, 70);
                        break;
                    case 1:
                        c90Var.t();
                        b90Var2.x(604800, 70);
                        break;
                    case 2:
                        c90Var.t();
                        b90Var2.x(2678400, 70);
                        break;
                    default:
                        c90Var.t();
                        b90Var2.x(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? fj6.M0(2131753817, null) : fj6.M0(2131753818, null), false, uleVar).setOnClickListener(new th(this, context, i, uleVar, b90Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, fj6.M0(2131753816, null), false, uleVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: a90
            public final /* synthetic */ c90 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                b90 b90Var2 = b90Var;
                c90 c90Var = this.b;
                switch (b32) {
                    case 0:
                        c90Var.t();
                        b90Var2.x(86400, 70);
                        break;
                    case 1:
                        c90Var.t();
                        b90Var2.x(604800, 70);
                        break;
                    case 2:
                        c90Var.t();
                        b90Var2.x(2678400, 70);
                        break;
                    default:
                        c90Var.t();
                        b90Var2.x(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (uleVar != null) {
                int i3 = yle.k7;
                jz jzVar = new jz((byte) 10);
                jz jzVar2 = new jz((byte) 11);
                int P = ane.P(i3, -1, 0, 0.0f, null);
                jzVar2.a(P, c);
                ume w = ane.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = jzVar;
                w.o = jzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, uleVar);
                    ane.h(yle.B8, uleVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, euh.o(-1, 8));
                    od6 od6Var = new od6(context, null);
                    this.e = od6Var;
                    od6Var.setTag(R.id.fit_width_tag, 1);
                    od6Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), nm.M(8.0f));
                    od6Var.setTextSize(1, 13.0f);
                    ane.X(od6Var, yle.y8, null);
                    od6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    ane.G(od6Var, yle.D6, null);
                    od6Var.setText(fj6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(od6Var, euh.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = yle.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    public final void A(int i, sq8 sq8Var) {
        d67 d67Var = (d67) this.e;
        E(sq8Var.T0());
        B(sq8Var.m0(18) ? sq8Var.g0() : c17.M);
        sq8Var.U0();
        G();
        D(sq8Var.F0());
        C(sq8Var.x0());
        sq8Var.H();
        w();
        byte b = sq8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (d67Var.v != b) {
            d67Var.v = b;
            ((s47) d67Var.p.b).a.setFlags(b | 3);
        }
        y(sq8Var.S0());
    }

    public final void B(c17 c17Var) {
        d67 d67Var = (d67) this.e;
        c57 c57Var = d67Var.p;
        CharSequence queueTitle = ((mw6) ((cf3) c57Var.c).b).a.getQueueTitle();
        CharSequence charSequence = c17Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!d67Var.l0()) {
            charSequence = null;
        }
        ((s47) c57Var.b).a.setQueueTitle(charSequence);
    }

    public final void C(int i) {
        c57 c57Var = ((d67) this.e).p;
        int i2 = m96.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                tgg.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        s47 s47Var = (s47) c57Var.b;
        if (s47Var.j != b) {
            s47Var.j = b;
            synchronized (s47Var.d) {
                int beginBroadcast = s47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = s47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            tgg.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void D(boolean z) {
        c57 c57Var = ((d67) this.e).p;
        int i = m96.a;
        s47 s47Var = (s47) c57Var.b;
        if (s47Var.k != z) {
            s47Var.k = z ? 1 : 0;
            synchronized (s47Var.d) {
                int beginBroadcast = s47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = s47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            tgg.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void E(dqe dqeVar) {
        I(dqeVar);
        G();
    }

    public final void F(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            nm.h3(new xe((Object) this, i, (byte) 8));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    @Override // lw0
    public final qt0 F0() {
        return null;
    }

    public final void G() {
        long j;
        Uri uri;
        c17 c17Var;
        Uri uri2;
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        u07 S0 = sq8Var.S0();
        c17 U0 = sq8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!sq8Var.m0(16) || !sq8Var.P0()) && sq8Var.m0(16)) {
            j2 = sq8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((c17) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        we6 Z = l57Var.m.Z(U0);
        if (Z != null) {
            d67Var.u = null;
            if (!Z.isDone()) {
                j = j2;
                uri = uri3;
                c17Var = U0;
                c90 c90Var = new c90(this, c17Var, str, uri, j);
                str = str;
                d67Var.u = c90Var;
                Handler handler = l57Var.l;
                Objects.requireNonNull(handler);
                Z.b(new ay4((Object) Z, (Object) c90Var, (byte) 0), new k60(handler, (byte) 1));
                d67Var.p.I(m96.b(c17Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) uph.a(Z);
            } catch (CancellationException | ExecutionException e) {
                tgg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        c17Var = U0;
        d67Var.p.I(m96.b(c17Var, str, uri, j, bitmap));
    }

    @Override // lw0
    public final void H() {
        y0();
    }

    public final void I(dqe dqeVar) {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        if (!d67Var.l0() || dqeVar.p()) {
            d67Var.p.K(null);
            return;
        }
        int i = m96.a;
        ArrayList arrayList = new ArrayList();
        cqe cqeVar = new cqe();
        for (int i2 = 0; i2 < dqeVar.o(); i2++) {
            arrayList.add(dqeVar.m(i2, cqeVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        f57 f57Var = new f57(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((u07) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                f57Var.run();
            } else {
                we6 D0 = l57Var.m.D0(bArr);
                arrayList2.add(D0);
                Handler handler = l57Var.l;
                Objects.requireNonNull(handler);
                D0.b(f57Var, new k60(handler, (byte) 1));
            }
        }
    }

    @Override // lw0
    public final void N(boolean z) {
        ((q32) this.c).setNeedCloseConfirmation(z);
    }

    @Override // lw0
    public final void Q(int i) {
        ((q32) this.c).setCustomBackground(i);
    }

    @Override // i47
    public final void a(int i, hja hjaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = hjaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        c57 c57Var = ((d67) this.e).p;
        String str = hjaVar.b;
        c57Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ej6.j("event cannot be null or empty");
        } else {
            ((s47) c57Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // i47
    public final void f(int i, dq8 dq8Var) {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        byte b = sq8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (d67Var.v != b) {
            d67Var.v = b;
            ((s47) d67Var.p.b).a.setFlags(b | 3);
        }
        d67Var.q0(sq8Var);
    }

    @Override // zx4
    public final void h(Throwable th) {
        if (this != ((d67) ((c90) this.e).e).u) {
            return;
        }
        tgg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // lw0
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        w22 w22Var = (w22) this.e;
        RadialProgressView radialProgressView = w22Var.J2;
        vo voVar = w22Var.L2;
        k22 k22Var = w22Var.K1;
        q32 q32Var = (q32) this.c;
        if (k22Var == q32Var) {
            if (q32Var.f0 || ((String) this.d) != null) {
                voVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new nn(j, 1.4f, voVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    voVar.setText(spannableStringBuilder);
                } else {
                    voVar.setText(str);
                }
                voVar.setTextColor(i2);
                voVar.setEmojiColor(i2);
                boolean z5 = hx0.U0;
                voVar.setBackground(yle.e0(i, so2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (w22Var.K2 != z) {
                    w22Var.K2 = z;
                    ValueAnimator valueAnimator = (ValueAnimator) this.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f2 = 0.0f;
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                        f2 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
                    this.b = duration;
                    duration.addUpdateListener(new jt1(this, (byte) 3));
                    ((ValueAnimator) this.b).addListener(new o12(this, z, b2));
                    ((ValueAnimator) this.b).start();
                }
                radialProgressView.setProgressColor(i2);
                if (w22Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new o12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // lw0
    public final void j() {
        y0();
    }

    @Override // lw0
    public final void j0() {
        k22 k22Var = ((w22) this.e).K1;
        q32 q32Var = (q32) this.c;
        if (k22Var != q32Var || q32Var.a0.c) {
            return;
        }
        q32Var.W();
    }

    @Override // lw0
    public final void k(c7c c7cVar, String str, TLObject tLObject) {
        q32 q32Var = (q32) this.c;
        w22 w22Var = (w22) this.e;
        int i = w22Var.Q2;
        e eVar = w22Var.n1;
        m mVar = null;
        if (tLObject instanceof vhd) {
            ze zeVar = new ze(3, null, w22Var.getContext());
            zeVar.r(150L);
            h7b.v(i, false).X(null, c7cVar, (vhd) tLObject, new ce(zeVar, (byte) 5), new ox1(q32Var, str, (byte) 4));
            nm.x1(q32Var);
            return;
        }
        if (tLObject instanceof shd) {
            shd shdVar = (shd) tLObject;
            mk7.w1(i).o4(shdVar.users, false);
            mVar = new m(shdVar, null, str, eVar);
        } else if (tLObject instanceof whd) {
            mVar = new m((whd) tLObject);
        }
        if (mVar != null) {
            q32Var.W();
            nm.x1(q32Var);
            x48 x48Var = new x48(eVar.getParentActivity());
            x48Var.show();
            mVar.d1 = new ag((Object) x48Var, (Object) q32Var, (Object) str, (byte) 21);
            mVar.c1 = w22Var.a;
            x48Var.c(mVar);
        }
    }

    @Override // lw0
    public final void k0(boolean z) {
        a8 a8Var = ((q32) this.c).c0;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // lw0
    public final void l0(int i, int i2, boolean z) {
        w22 w22Var = (w22) this.e;
        ule uleVar = w22Var.a;
        q32 q32Var = (q32) this.c;
        if (z) {
            i = -1;
        }
        q32Var.setCustomActionBarColorKey(i);
        if (w22Var.K1 != q32Var && w22Var.L1 != q32Var) {
            q32Var.setCustomActionBarBackground(i2);
            q32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = w22Var.M4.b;
        ix0 ix0Var = new ix0();
        ix0Var.m((SparseIntArray) ix0Var.b, w22Var.e1 ? i3 : 0, uleVar);
        w22Var.e1 = z;
        ix0Var.m((SparseIntArray) ix0Var.c, z ? i2 : 0, uleVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(i63.f);
        duration.addUpdateListener(new n12(this, i3, i2, q32Var, z, ix0Var));
        duration.start();
    }

    @Override // i47
    public final void o(int i, dka dkaVar, boolean z, boolean z2, int i2) {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        d67Var.q0(l57Var.t);
    }

    @Override // zx4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        d67 d67Var = (d67) ((c90) this.e).e;
        if (this != d67Var.u) {
            return;
        }
        d67Var.p.I(m96.b((c17) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        l57 l57Var = d67Var.j;
        lbf.c0(l57Var.o, new e57(l57Var, (byte) 0));
    }

    public final boolean q() {
        return ((ydf) this.b).W;
    }

    public final void r(long j, float f) {
        if (((ydf) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((ydf) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            gw6 gw6Var = (gw6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            ydf ydfVar = gw6Var.b;
            boolean z = ydfVar.X;
            if (z) {
                ydfVar.X = false;
            }
            nm.h3(new kv6(mediaController, false, false, gw6Var, file, f, 0L, z, j2));
        }
    }

    public final void t() {
        ((b90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    @Override // lw0
    public final void u(k2d k2dVar, String str, ArrayList arrayList) {
        w22 w22Var = (w22) this.e;
        if (arrayList.isEmpty()) {
            e eVar = w22Var.n1;
            if (eVar instanceof yv1) {
                ((yv1) eVar).e0.setFieldText("@" + faf.p(k2dVar) + " " + str);
            }
            w22Var.W(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        an3 an3Var = new an3(bundle);
        x48 x48Var = new x48(w22Var.getContext());
        an3Var.H2 = new yu((Object) this, (Object) k2dVar, (Object) x48Var, str, (byte) 5);
        x48Var.show();
        x48Var.c(an3Var);
    }

    @Override // lw0
    public final String v(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    public final void w() {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        sq8Var.H().getClass();
        ((s47) d67Var.p.b).a.setPlaybackToLocal((sq8Var.m0(21) ? sq8Var.F() : n10.i).b());
    }

    @Override // lw0
    public final void w0(boolean z) {
        ((q32) this.c).setAllowSwipes(z);
    }

    @Override // lw0
    public final boolean x() {
        int i = ((w22) this.e).Q2;
        zz6 e0 = zz6.e0(i);
        long j = this.a;
        return e0.m(j) || mk7.w1(i).Y3.contains(Long.valueOf(j));
    }

    public final void y(u07 u07Var) {
        G();
        d67 d67Var = (d67) this.e;
        c57 c57Var = d67Var.p;
        if (u07Var == null) {
            ((s47) c57Var.b).a.setRatingType(0);
        } else {
            ((s47) c57Var.b).a.setRatingType(m96.e(u07Var.d.i));
        }
        l57 l57Var = d67Var.j;
        l57Var.t();
        d67Var.q0(l57Var.t);
    }

    @Override // lw0
    public final void y0() {
        w22 w22Var = (w22) this.e;
        if (w22Var.K1 != ((q32) this.c)) {
            return;
        }
        w22Var.u(false, false);
        w22Var.dismiss();
        nm.i3(new sd((byte) 10), 150L);
    }

    @Override // lw0
    public final void z(boolean z) {
        ImageView backButton = ((w22) this.e).j2.getBackButton();
        int i = R.drawable.ic_close_white;
        nm.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        q32 q32Var = (q32) this.c;
        if (z) {
            i = 0;
        }
        q32Var.setHeaderBackIcon(i);
    }

    @Override // i47
    public final void e() {
    }

    @Override // lw0
    public final void g() {
    }

    @Override // lw0
    public final void l() {
    }

    @Override // lw0
    public final void Z(boolean z) {
    }

    @Override // i47
    public final void b(int i) {
    }

    @Override // lw0
    public final void i0(int i) {
    }

    @Override // lw0
    public final void m(TLRPC.Document document) {
    }

    @Override // lw0
    public final void p(String str) {
    }

    @Override // lw0
    public final void s(ArrayList arrayList) {
    }

    @Override // lw0
    public final void u0(boolean z) {
    }

    @Override // lw0
    public final void v0(int i) {
    }

    @Override // lw0
    public final void X(int i, boolean z) {
    }

    @Override // i47
    public final void d(int i, t96 t96Var) {
    }

    @Override // i47
    public final void i(int i, gka gkaVar) {
    }

    @Override // i47
    public final void c(int i, int i2, int i3) {
    }

    @Override // i47
    public final void n(int i, oq8 oq8Var, dq8 dq8Var, boolean z, boolean z2) {
    }

    public c90(long j, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2) {
        this.a = j;
        this.b = g6cVar;
        this.c = b6cVar;
        this.d = bArr;
        this.e = bArr2;
    }

    public c90(w22 w22Var, q32 q32Var, String str, long j) {
        this.e = w22Var;
        this.c = q32Var;
        this.d = str;
        this.a = j;
    }

    public c90(d67 d67Var) {
        this.e = d67Var;
        this.b = c17.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public c90(c90 c90Var, c17 c17Var, String str, Uri uri, long j) {
        this.e = c90Var;
        this.b = c17Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public c90(MediaController mediaController, ydf ydfVar, File file, gw6 gw6Var) {
        this.e = mediaController;
        this.b = ydfVar;
        this.c = file;
        this.d = gw6Var;
        this.a = 0L;
    }

    @Override // lw0
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
