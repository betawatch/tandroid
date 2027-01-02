// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaExtractor;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lq8 implements my8, z09, f86, jg9, ynf, q79, SuccessContinuation, ll0, g5b, cc2, zx9, ro3, OnCompleteListener, ma9, tlg {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public lq8(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 15;
        this.c = attributes;
        String k = beb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new zdb(k));
            return;
        }
        String k2 = beb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                zdb zdbVar = (zdb) hashMap.get(str.trim());
                if (zdbVar != null) {
                    ((ArrayList) this.b).add(zdbVar);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A(String str) {
        String x = x(str);
        if (x == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(x.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = beb.a;
            String lowerCase = x.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    @Override // g5b
    public final String B() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override // jg9
    public final void C(final kg9 kg9Var, final int i, final int i2) {
        fte u0;
        yh9 yh9Var;
        final fte textSelectionHelper;
        final int l;
        switch (this.a) {
            case 5:
                sf9 sf9Var = (sf9) this.b;
                if (!((mi4) this.c).b && i != i2 && (u0 = sf9Var.u0()) != null) {
                    if (!u0.w() || u0.W != sf9Var.K0()) {
                        kg9Var.post(new k01(this, kg9Var, i2, u0, sf9Var, i, (byte) 3));
                        break;
                    }
                }
                break;
            default:
                nl9 nl9Var = (nl9) this.c;
                if (!nl9Var.K && i != i2 && (yh9Var = nl9Var.I) != null && (textSelectionHelper = yh9Var.a.getTextSelectionHelper()) != null) {
                    if ((!textSelectionHelper.w() || textSelectionHelper.W != nl9Var) && (l = nl9Var.l(((ql9) this.b).b)) >= 0) {
                        nl9Var.post(new Runnable() { // from class: il9
                            @Override // java.lang.Runnable
                            public final void run() {
                                nl9 nl9Var2 = (nl9) lq8.this.c;
                                kg9 kg9Var2 = kg9Var;
                                int length = kg9Var2.length();
                                int i3 = i2;
                                if (length < i3 || kg9Var2.getSelectionStart() == kg9Var2.getSelectionEnd() || !textSelectionHelper.i0(nl9Var2, l, i, i3)) {
                                    return;
                                }
                                nl9Var2.K = true;
                                kg9Var2.setSelection(i3);
                                nl9Var2.K = false;
                            }
                        });
                        break;
                    }
                }
                break;
        }
    }

    @Override // cc2
    public final void D() {
        int i;
        n6f n6fVar = (n6f) this.c;
        i = ((e) n6fVar).currentAccount;
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = n6fVar.a;
        xvb xvbVar = (xvb) this.b;
        sb.append(is7.r(-j, xvbVar.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + is7.r(-j, xvbVar.id, false), z2).apply();
        n6fVar.finishPreviewFragment();
        if (d41.a(n6fVar)) {
            d41.S(z ? 1 : 0, n6fVar.getResourceProvider(), n6fVar).j();
        }
    }

    @Override // g5b
    public final Closeable E(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // jg9
    public final void E1(kg9 kg9Var) {
        switch (this.a) {
            case 5:
                ((sf9) this.b).r();
                break;
        }
    }

    @Override // cc2
    public final void F(int i) {
        xvb xvbVar = (xvb) this.b;
        n6f n6fVar = (n6f) this.c;
        long j = n6fVar.a;
        n6fVar.finishPreviewFragment();
        if (i != 0) {
            n6fVar.getNotificationsController().M(-j, i, xvbVar.id);
            if (d41.a(n6fVar)) {
                d41.z(n6fVar, 5, i, n6fVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (n6fVar.getMessagesController().t2(-j, xvbVar.id, null)) {
            n6fVar.getNotificationsController().L(-j, xvbVar.id, false);
        }
        if (d41.a(n6fVar)) {
            d41.z(n6fVar, 4, i, n6fVar.getResourceProvider()).j();
        }
    }

    public final int G() {
        return ((ddf) this.c).s.w;
    }

    public final boolean H() {
        szf szfVar = (szf) this.c;
        return szfVar.U0 > 0.0f || szfVar.C0();
    }

    @Override // f86
    public final void I() {
        ((rb9) this.b).h((sb9) this.c);
    }

    @Override // jg9
    public final boolean J1(boolean z) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ((nl9) this.c).u((ql9) this.b, z);
        }
    }

    @Override // jg9
    public final boolean K(kg9 kg9Var) {
        byte b = this.a;
        return false;
    }

    @Override // ll0
    public final f96 L(xu6 xu6Var) {
        f96 L = ((pe) this.b).L(xu6Var);
        if (L == null) {
            return null;
        }
        return g4.p(L, new ur4(this, (byte) 3));
    }

    public final a29 O(z89 z89Var, int i) {
        iqf iqfVar;
        a29 a29Var;
        cu cuVar = (cu) this.b;
        int d = cuVar.d(z89Var);
        if (d >= 0 && (iqfVar = (iqf) cuVar.i(d)) != null) {
            int i2 = iqfVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                iqfVar.a = i3;
                if (i == 4) {
                    a29Var = iqfVar.b;
                } else if (i == 8) {
                    a29Var = iqfVar.c;
                } else {
                    ld6.l("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    cuVar.g(d);
                    iqfVar.a = 0;
                    iqfVar.b = null;
                    iqfVar.c = null;
                    iqf.d.U0(iqfVar);
                }
                return a29Var;
            }
        }
        return null;
    }

    public final void P(z89 z89Var) {
        iqf iqfVar = (iqf) ((cu) this.b).get(z89Var);
        if (iqfVar == null) {
            return;
        }
        iqfVar.a &= -2;
    }

    public final void Q(z89 z89Var) {
        cu cuVar = (cu) this.b;
        xj6 xj6Var = (xj6) this.c;
        int m = xj6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (z89Var == xj6Var.n(m)) {
                Object[] objArr = xj6Var.c;
                Object obj = objArr[m];
                Object obj2 = gog.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    xj6Var.a = true;
                }
            } else {
                m--;
            }
        }
        iqf iqfVar = (iqf) cuVar.get(z89Var);
        if (iqfVar != null) {
            cuVar.remove(z89Var);
            iqfVar.a = 0;
            iqfVar.b = null;
            iqfVar.c = null;
            iqf.d.U0(iqfVar);
        }
    }

    @Override // jg9
    public final void Q0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                ((sf9) this.b).B0(charSequence);
                break;
            default:
                yh9 yh9Var = ((nl9) this.c).I;
                if (yh9Var != null && charSequence != null && charSequence.length() > 0) {
                    yh9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    public final void R(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new ft9((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 20));
        }
    }

    public final void S(boolean z) {
        ddf ddfVar = (ddf) this.c;
        mx mxVar = ddfVar.n;
        if (z) {
            d89 adapter = mxVar.getAdapter();
            k2b k2bVar = ddfVar.w;
            if (adapter == k2bVar) {
                return;
            } else {
                mxVar.setAdapter(k2bVar);
            }
        } else {
            d89 adapter2 = mxVar.getAdapter();
            cdf cdfVar = ddfVar.s;
            if (adapter2 == cdfVar) {
                return;
            } else {
                mxVar.setAdapter(cdfVar);
            }
        }
        if (mxVar.getAdapter().b() > 0) {
            ddfVar.r.h1(0, pm.M(58.0f) + (-mxVar.getPaddingTop()) + ddfVar.I, false);
        }
    }

    public final void T(bpf bpfVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mif(this, bpfVar, (byte) 21));
        }
    }

    @Override // ll0
    public final f96 V(byte[] bArr) {
        return g4.p(((pe) this.b).V(bArr), new ur4(this, (byte) 3));
    }

    @Override // jg9
    public final boolean Y(kg9 kg9Var) {
        byte b = this.a;
        return false;
    }

    @Override // zx9
    public final void a(r18 r18Var) {
        jdf jdfVar = (jdf) this.c;
        SparseArray sparseArray = jdfVar.h;
        ue1 ue1Var = (ue1) this.b;
        if (r18Var.A() != 0 || (r18Var.A() & 128) == 0) {
            return;
        }
        r18Var.O(6);
        int a = r18Var.a() / 4;
        for (int i = 0; i < a; i++) {
            r18Var.k(0, 4, ue1Var.b);
            ue1Var.l(0);
            int f = ue1Var.f(16);
            ue1Var.n(3);
            if (f == 0) {
                ue1Var.n(13);
            } else {
                int f2 = ue1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new ay9(new hm6(jdfVar, f2)));
                    jdfVar.n++;
                }
            }
        }
        if (jdfVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        pgg pggVar = new pgg((mb4) this.b, (TaskCompletionSource) obj2, (byte) 1);
        ggg gggVar = (ggg) ((dhg) obj).k();
        tp tpVar = (tp) this.c;
        Parcel c = gggVar.c();
        ufg.c(c, pggVar);
        ufg.b(c, tpVar);
        c.writeStrongBinder(null);
        gggVar.d(c, 2);
    }

    @Override // ro3
    public final void b(String str, String str2) {
        twf twfVar = (twf) this.c;
        so3 so3Var = (so3) this.b;
        if (so3Var != null && so3Var == twfVar.K) {
            if (!str.isEmpty()) {
                twfVar.z(so3Var, str);
            }
            xc4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            twfVar.f(false);
            return;
        }
        if (!twfVar.Q) {
            if (so3Var == twfVar.f) {
                twfVar.b(str, str2);
                return;
            }
            return;
        }
        if (so3Var == twfVar.b0) {
            twfVar.b0 = null;
            if (!str.isEmpty()) {
                twfVar.z(so3Var, str);
            }
            twfVar.d();
            xc4.b("VoiceLive: field: final words in (" + twfVar.S.size() + " words)");
            twfVar.r();
            return;
        }
        if (so3Var != twfVar.f) {
            return;
        }
        xc4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            twfVar.z(so3Var, str);
        }
        twfVar.f = null;
        if (hfi.a == twfVar) {
            hfi.a = null;
        }
        twfVar.d = null;
        twfVar.e = null;
        twfVar.d();
        twfVar.r();
    }

    @Override // f86
    public final void c() {
        ((rb9) this.b).c();
    }

    @Override // z09
    public final void c0(a19 a19Var) {
        pm.F2(a19Var);
        ((Runnable) this.c).run();
    }

    @Override // jg9
    public final void d(kg9 kg9Var) {
        switch (this.a) {
            case 5:
                ((sf9) this.b).d(kg9Var);
                break;
            default:
                yh9 yh9Var = ((nl9) this.c).I;
                if (yh9Var != null) {
                    ni9 ni9Var = yh9Var.a;
                    ni9Var.r4(kg9Var);
                    ni9Var.s3.q(kg9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // cc2
    public final void dismiss() {
        ((n6f) this.c).finishPreviewFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    @Override // q79
    public final boolean f(int i, View view) {
        final x0d x0dVar;
        final rd7 w1;
        final w8d b2;
        ?? r2;
        boolean z;
        a5c c;
        v9b v9bVar = (v9b) this.b;
        i3a i3aVar = (i3a) this.c;
        e53 e53Var = i3aVar.s;
        int i2 = i3aVar.w;
        if (!(view instanceof p49)) {
            return false;
        }
        final p49 p49Var = (p49) view;
        if (v9bVar.w == null || (x0dVar = ((c3a) ((ArrayList) i3aVar.x.d).get(i)).b) == null || (b2 = (w1 = rd7.w1(i2)).b2(Long.valueOf(x0dVar.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || wu2.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = i3aVar.b(x0dVar);
        boolean M = w1.S1().M(x0dVar);
        boolean D = hif.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        uv5 I = uv5.I(v9bVar.w, e53Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(eve.u0(eve.b5, e53Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        boolean z5 = z2;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, md6.a0(null, null, 2131744041, str), new Runnable(this) { // from class: u2a
            public final /* synthetic */ lq8 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                x0d x0dVar2 = x0dVar;
                p49 p49Var2 = p49Var;
                String str3 = str2;
                w8d w8dVar = b2;
                rd7 rd7Var = w1;
                lq8 lq8Var = this.b;
                switch (b4) {
                    case 0:
                        rd7Var.S1().m0(w8dVar.id, true, true);
                        i3a i3aVar2 = (i3a) lq8Var.c;
                        new d41(i3aVar2, i3aVar2.s).Q(R.raw.ic_ban, 36, md6.a0(null, null, 2131744042, str3)).j();
                        p49Var2.a(true, i3aVar2.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        rd7Var.S1().m0(w8dVar.id, false, true);
                        i3a i3aVar3 = (i3a) lq8Var.c;
                        new d41(i3aVar3, i3aVar3.s).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131743822, str3)).j();
                        p49Var2.a(true, i3aVar3.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, md6.a0(null, null, 2131743823, str2), new Runnable(this) { // from class: u2a
            public final /* synthetic */ lq8 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                x0d x0dVar2 = x0dVar;
                p49 p49Var2 = p49Var;
                String str3 = str2;
                w8d w8dVar = b2;
                rd7 rd7Var = w1;
                lq8 lq8Var = this.b;
                switch (b42) {
                    case 0:
                        rd7Var.S1().m0(w8dVar.id, true, true);
                        i3a i3aVar2 = (i3a) lq8Var.c;
                        new d41(i3aVar2, i3aVar2.s).Q(R.raw.ic_ban, 36, md6.a0(null, null, 2131744042, str3)).j();
                        p49Var2.a(true, i3aVar2.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        rd7Var.S1().m0(w8dVar.id, false, true);
                        i3a i3aVar3 = (i3a) lq8Var.c;
                        new d41(i3aVar3, i3aVar3.s).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131743822, str3)).j();
                        p49Var2.a(true, i3aVar3.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z5 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: v2a
            public final /* synthetic */ lq8 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                x0d x0dVar2 = x0dVar;
                p49 p49Var2 = p49Var;
                w8d w8dVar = b2;
                rd7 rd7Var = w1;
                lq8 lq8Var = this.b;
                switch (b6) {
                    case 0:
                        rd7Var.u(w8dVar.id);
                        i3a i3aVar2 = (i3a) lq8Var.c;
                        new d41(i3aVar2, i3aVar2.s).e(true).j();
                        p49Var2.a(true, i3aVar2.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        rd7Var.S1().m0(w8dVar.id, false, true);
                        rd7Var.y5(null, w8dVar.id);
                        i3a i3aVar3 = (i3a) lq8Var.c;
                        new d41(i3aVar3, i3aVar3.s).e(false).j();
                        p49Var2.a(true, i3aVar3.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, md6.M0(2131753646, null), (z3 || z5 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, md6.M0(2131743262, null), new Runnable(this) { // from class: v2a
            public final /* synthetic */ lq8 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                x0d x0dVar2 = x0dVar;
                p49 p49Var2 = p49Var;
                w8d w8dVar = b2;
                rd7 rd7Var = w1;
                lq8 lq8Var = this.b;
                switch (b62) {
                    case 0:
                        rd7Var.u(w8dVar.id);
                        i3a i3aVar2 = (i3a) lq8Var.c;
                        new d41(i3aVar2, i3aVar2.s).e(true).j();
                        p49Var2.a(true, i3aVar2.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                    default:
                        rd7Var.S1().m0(w8dVar.id, false, true);
                        rd7Var.y5(null, w8dVar.id);
                        i3a i3aVar3 = (i3a) lq8Var.c;
                        new d41(i3aVar3, i3aVar3.s).e(false).j();
                        p49Var2.a(true, i3aVar3.b(x0dVar2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z5 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new wf7(this, b2, str2, p49Var, x0dVar, (byte) 22), md6.M0(2131744066, null), z3 && !D, true);
        zpc zpcVar = x0dVar.reaction;
        if (!(zpcVar instanceof dqc) || (c = en.g(i2).c(((dqc) zpcVar).document_id)) == null) {
            r2 = 1;
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            r2 = 1;
            n47 n47Var = new n47(i3aVar.w, 3, e53Var, i3aVar.getContext(), arrayList);
            n47Var.setOnClickListener(new zy4(this, arrayList, I, (byte) 21));
            I.q(n47Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            i3aVar.performHapticFeedback(0, r2);
        } catch (Exception unused) {
        }
        return r2;
    }

    @Override // jg9
    public final void f0() {
        byte b = this.a;
    }

    @Override // ro3
    public final void g(String[] strArr, float[] fArr, int i) {
        so3 so3Var = (so3) this.b;
        twf twfVar = (twf) this.c;
        if (so3Var == twfVar.f) {
            String[] e = on3.e(strArr, fArr, i);
            twfVar.P = e;
            wwf wwfVar = twfVar.h;
            if (wwfVar != null) {
                wwfVar.setDetected(e);
            }
            jwf jwfVar = twfVar.R;
            if (jwfVar != null) {
                jwfVar.setDetected(twfVar.P);
            }
        }
    }

    @Override // ny8
    public final Object get() {
        switch (this.a) {
            case 0:
                return new kq8((Context) ((v9) this.b).a, (dkf) ((my8) this.c).get());
            default:
                return new e9a((uye) ((my8) this.c).get(), (dkf) ((my8) this.b).get());
        }
    }

    @Override // ro3
    public final void h(float f) {
        so3 so3Var = (so3) this.b;
        twf twfVar = (twf) this.c;
        if (so3Var == twfVar.f) {
            twfVar.h(f);
        }
    }

    @Override // f86
    public final boolean j() {
        return false;
    }

    @Override // f86
    public final boolean k(float f) {
        return false;
    }

    @Override // ro3
    public final void l(String str) {
        ((twf) this.c).q((so3) this.b, str, -1);
    }

    @Override // ro3
    public final void m(int i, String str) {
        ((twf) this.c).q((so3) this.b, str, i);
    }

    @Override // jg9
    public final void m1(Editable editable) {
        switch (this.a) {
            case 5:
                ((mi4) this.c).c0();
                ((sf9) this.b).f1();
                break;
            default:
                nl9 nl9Var = (nl9) this.c;
                dlc dlcVar = ((ql9) this.b).b;
                if (dlcVar != null) {
                    lqe.d(dlcVar, editable);
                }
                nl9Var.w.requestLayout();
                yh9 yh9Var = nl9Var.I;
                if (yh9Var != null && nl9Var.a != null) {
                    yh9Var.a();
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final boolean o() {
        switch (this.a) {
            case 5:
                return ((sf9) this.b).W0();
            default:
                nl9 nl9Var = (nl9) this.c;
                yh9 yh9Var = nl9Var.I;
                if (yh9Var == null || nl9Var.a == null) {
                    return false;
                }
                return yh9Var.a.e5();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 25:
                xcg xcgVar = (xcg) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (xcgVar.f) {
                    xcgVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((ubg) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            xc4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            pm.i3(new hf9(this, (File) this.b, (byte) 29), 100L);
        }
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        kx9 kx9Var = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        pm.r(kx9Var);
        pm.h3(kx9Var);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
            secretMediaViewer.x.setVisibility(0);
        }
        if (secretMediaViewer.H.c0() && i != 4) {
            if (secretMediaViewer.I) {
                return;
            }
            secretMediaViewer.I = true;
        } else if (secretMediaViewer.I) {
            secretMediaViewer.I = false;
            if (i == 4) {
                secretMediaViewer.L = true;
                if (secretMediaViewer.M) {
                    secretMediaViewer.c(true, !secretMediaViewer.s1);
                } else {
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        my myVar = ((SecretMediaViewer) this.c).x;
        if (myVar != null) {
            myVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // ro3
    public final void p(String str) {
        so3 so3Var = (so3) this.b;
        twf twfVar = (twf) this.c;
        if (so3Var == twfVar.f) {
            twfVar.p(str);
        }
    }

    public final void q(z89 z89Var, a29 a29Var) {
        cu cuVar = (cu) this.b;
        iqf iqfVar = (iqf) cuVar.get(z89Var);
        if (iqfVar == null) {
            iqfVar = iqf.a();
            cuVar.put(z89Var, iqfVar);
        }
        iqfVar.c = a29Var;
        iqfVar.a |= 8;
    }

    @Override // g5b
    public final boolean r() {
        return false;
    }

    public final void s(a93 a93Var) {
        synchronized (a93Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new lof(this, a93Var, (byte) 1));
        }
    }

    public final void t(int[] iArr, int i) {
        int i2;
        uv4 uv4Var = (uv4) this.b;
        if (i <= 0) {
            ld6.l("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            ld6.l("No data bytes provided");
            return;
        }
        int length2 = iArr.length;
        short s = uv4Var.e;
        short s2 = uv4Var.e;
        if (length2 >= s) {
            ld6.l("Block length exceeds field size");
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= s2) {
                ig7.h(iArr[i3], "Invalid data value: ");
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            vv4 vv4Var = (vv4) b50.g(1, arrayList);
            int i5 = (uv4Var.g ? 1 : 0) % (s2 - 1);
            for (int size = arrayList.size(); size <= i; size++) {
                int i6 = (size - 1) + i5;
                int[] iArr2 = uv4Var.a;
                if (i6 < 0 || i6 >= iArr2.length) {
                    int i7 = s2 - 1;
                    int i8 = i6 % i7;
                    if (i8 < 0) {
                        i8 += i7;
                    }
                    i2 = iArr2[i8];
                } else {
                    i2 = iArr2[i6];
                }
                vv4Var = vv4Var.f(new vv4(uv4Var, new int[]{1, i2}));
                arrayList.add(vv4Var);
            }
        }
        vv4 vv4Var2 = (vv4) arrayList.get(i);
        int[] iArr3 = new int[length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        if (length == 0) {
            r28.d();
            return;
        }
        if (length > 1 && iArr3[0] == 0) {
            int i9 = 1;
            while (i9 < length && iArr3[i9] == 0) {
                i9++;
            }
            if (i9 == length) {
                iArr3 = new int[]{0};
            } else {
                int i10 = length - i9;
                int[] iArr4 = new int[i10];
                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                iArr3 = iArr4;
            }
        }
        if (i < 0) {
            r28.d();
            return;
        }
        int d = uv4Var.d(1);
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3 + i];
        for (int i11 = 0; i11 < length3; i11++) {
            iArr5[i11] = uv4Var.f(iArr3[i11], d);
        }
        vv4 vv4Var3 = new vv4(uv4Var, iArr5);
        if (!uv4Var.equals(vv4Var2.a)) {
            ld6.l("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (vv4Var2.d()) {
            ld6.l("Divide by 0");
            return;
        }
        vv4 vv4Var4 = uv4Var.c;
        int c = uv4Var.c(vv4Var2.b(vv4Var2.c()));
        while (vv4Var3.c() >= vv4Var2.c() && !vv4Var3.d()) {
            int c2 = vv4Var3.c() - vv4Var2.c();
            int e = uv4Var.e(vv4Var3.b(vv4Var3.c()), c);
            vv4 g = vv4Var2.g(c2, e);
            vv4Var4 = vv4Var4.a(uv4Var.a(c2, e));
            vv4Var3 = vv4Var3.a(g);
        }
        int[] iArr6 = new vv4[]{vv4Var4, vv4Var3}[1].b;
        int length4 = i - iArr6.length;
        for (int i12 = 0; i12 < length4; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        FileWriter fileWriter;
        e09 e09Var = (e09) this.c;
        JSONObject jSONObject = (JSONObject) ((pz2) ((yy6) this.b).d).a.submit(new ul(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            laa C0 = ((vm7) e09Var.d).C0(jSONObject);
            t25 t25Var = (t25) e09Var.e;
            long j = C0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) t25Var.a);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        vm2.b(fileWriter, "Failed to close settings writer.");
                        e09.e("Loaded settings: ", jSONObject);
                        String str = ((fba) e09Var.c).f;
                        SharedPreferences.Editor edit = ((Context) e09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        e09Var.a.set(C0);
                        ((TaskCompletionSource) ((AtomicReference) e09Var.h).get()).trySetResult(C0);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    vm2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                vm2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            vm2.b(fileWriter, "Failed to close settings writer.");
            e09.e("Loaded settings: ", jSONObject);
            String str2 = ((fba) e09Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) e09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            e09Var.a.set(C0);
            ((TaskCompletionSource) ((AtomicReference) e09Var.h).get()).trySetResult(C0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 24:
                return "Bounds{lower=" + ((wr5) this.b) + " upper=" + ((wr5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // jg9
    public final void u(int i, int i2) {
        gh9 gh9Var;
        switch (this.a) {
            case 5:
                ((sf9) this.b).Y0(i, i2);
                break;
            default:
                nl9 nl9Var = (nl9) this.c;
                yh9 yh9Var = nl9Var.I;
                if (yh9Var != null && nl9Var.a != null && (gh9Var = yh9Var.a.U3) != null) {
                    gh9Var.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // z09
    public final void v(String str) {
        ((xjf) this.b).a(str);
    }

    public final String x(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((zdb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? beb.k(str, (Attributes) this.c) : str2;
    }

    @Override // cc2
    public final void y() {
        int i;
        int i2;
        n6f n6fVar = (n6f) this.c;
        n6fVar.finishPreviewFragment();
        rd7 messagesController = n6fVar.getMessagesController();
        long j = n6fVar.a;
        xvb xvbVar = (xvb) this.b;
        boolean t2 = messagesController.t2(-j, xvbVar.id, null);
        n6fVar.getNotificationsController().L(-j, xvbVar.id, !t2);
        if (d41.a(n6fVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            d41.z(n6fVar, i, i2, n6fVar.getResourceProvider()).j();
        }
    }

    @Override // cc2
    public final void z() {
        ((n6f) this.c).finishPreviewFragment();
        pm.i3(new qwe((Object) this, this.b, (byte) 8), 500L);
    }

    @Override // tlg
    public final Object zzp() {
        sjg sjgVar = (sjg) this.b;
        ejg ejgVar = (ejg) this.c;
        ejgVar.getClass();
        Map a = sjg.e() ? ((Boolean) sjg.c(new at2("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() : false ? ejgVar.a() : ejgVar.e;
        if (a == null) {
            synchronized (ejgVar.d) {
                HashMap hashMap = ejgVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = ejgVar.a();
                    ejgVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(sjgVar.b);
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    private final void J() {
    }

    private final void M() {
    }

    @Override // f86
    public final void n() {
    }

    @Override // cc2
    public final void w() {
    }

    private final void N(kg9 kg9Var) {
    }

    @Override // f86
    public final void i(boolean z) {
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // zx9
    public final void e(c0f c0fVar, g84 g84Var, ldf ldfVar) {
    }

    public /* synthetic */ lq8(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public lq8(ubg ubgVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 28;
        this.b = taskCompletionSource;
        Objects.requireNonNull(ubgVar);
        this.c = ubgVar;
    }

    public lq8(uv4 uv4Var) {
        this.a = (byte) 2;
        this.b = uv4Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new vv4(uv4Var, new int[]{1}));
    }

    public lq8(int i) {
        this.a = (byte) 12;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public lq8(Handler handler, mof mofVar) {
        this.a = (byte) 19;
        if (mofVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = mofVar;
    }

    public lq8(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.b = new cu(0);
                this.c = new xj6();
                break;
            case 23:
                this.b = new kkf();
                break;
        }
    }

    public lq8(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 24;
        this.b = vag.f(bounds);
        this.c = vag.e(bounds);
    }

    public lq8(twf twfVar) {
        this.a = (byte) 21;
        this.c = twfVar;
    }

    public lq8(jdf jdfVar) {
        this.a = (byte) 18;
        this.c = jdfVar;
        this.b = new ue1(4, new byte[4]);
    }

    public /* synthetic */ lq8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
