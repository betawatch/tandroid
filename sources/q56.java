// default package

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q56 implements lx7, gb9, te, ka4, jo6, dm4, zab, m17, zt2, f37, c37, NativeLifecycleLock.NativeDisposer, hb9, qk, fm7, wjf, xq5, fr7, rz9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q56(zca zcaVar) {
        this.a = (byte) 11;
        Bundle bundle = Bundle.EMPTY;
        this.b = zcaVar;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ga7 ga7Var = (ga7) this.b;
        if (z) {
            long j = i;
            if (ga7Var.v1 != j) {
                ga7Var.v1 = j;
                ga7Var.p1.setText(ga7.A0(j));
            }
            ga7Var.z0(true);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
        byte b = this.a;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                jn6 jn6Var = (jn6) obj;
                jn6Var.setScaleX(pm.V1(1.0f, 1.019f, f));
                jn6Var.setScaleY(pm.V1(1.0f, 1.019f, f));
                break;
            default:
                ((jq6) obj).j0();
                break;
        }
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            musicPlayerService.a(z77Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // rz9
    public final bm6 V() {
        return null;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        r56 r56Var = (r56) this.b;
        ut5 J0 = pm.J0(qbgVar, false);
        if (!r56Var.a.equals(J0)) {
            r56Var.a = J0;
            r56Var.requestLayout();
        }
        int childCount = r56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            fqf.b(r56Var.getChildAt(i), qbgVar);
        }
        return qbgVar;
    }

    @Override // zt2
    public final void accept(Object obj) {
        ((yl8) obj).b((xk8) this.b);
    }

    @Override // fm7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // m17
    public final void c(k07 k07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                Bundle bundle = Bundle.EMPTY;
                k07Var.a(i, (zca) obj);
                break;
            default:
                k07Var.h(i, (jl8) obj);
                break;
        }
    }

    @Override // jo6
    public final TLRPC.Document d(TLRPC.Document document) {
        qo6 qo6Var = (qo6) this.b;
        qo6Var.b();
        p9c j = qo6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        qf6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        int e0;
        ac6 ac6Var = (ac6) this.b;
        ArrayList arrayList = ac6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ub6 ub6Var = (ub6) arrayList.get(i);
        int i2 = ub6Var.a;
        int i3 = ub6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (a3i.f()) {
                ac6Var.e = j41.b0(ac6Var).M(new wi0(0.1f, ave.v0(null, ave.S5, false)), rf6.M0(2131748505, null)).j();
                return;
            }
            if (ub6Var.a == 3 && Integer.bitCount(i3) > 1 && (!rf6.a0 ? f >= view.getMeasuredWidth() - pm.M(75.0f) : f <= pm.M(75.0f)) && (e0 = ac6Var.e0(i3)) != -1) {
                ac6Var.n[e0] = !r6[e0];
                ac6Var.k0();
                ac6Var.j0();
                return;
            }
            boolean z = (a3i.d(true) & i3) > 0;
            int d = a3i.d(true);
            a3i.i = !z ? d | i3 : d & (~i3);
            a3i.k();
            ac6Var.k0();
        } else if (i2 == 5 && ub6Var.f) {
            SharedPreferences g1 = gg7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            oia.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((rre) view).setChecked(z3);
        }
        j35.f();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        final da7 da7Var = (da7) this.b;
        if (i >= da7Var.M && i < da7Var.N) {
            try {
                view.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
            final z77 z77Var = (z77) da7Var.y.get(i - da7Var.M);
            final long E0 = z77.E0(z77Var.k);
            final boolean D = nth.D(E0);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, da7Var.getResourceProvider(), da7Var.getParentActivity());
            if (z77Var.K4()) {
                arrayList.add(rf6.M0(D ? 2131747318 : 2131747343, null));
                arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
            } else {
                c50.t(null, 2131742959, arrayList, R.drawable.msg_msgbubble3, arrayList3);
            }
            arrayList2.add(0);
            CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
            Typeface typeface = pm.a;
            int size = arrayList3.size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
            }
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: aa7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    z77 z77Var2 = z77Var;
                    boolean K4 = z77Var2.K4();
                    e eVar = da7.this;
                    boolean z = D;
                    long j = E0;
                    if (K4) {
                        eVar.presentFragment(z ? ProfileActivity.m3(j) : wu1.ra(j));
                        return;
                    }
                    Bundle bundle = new Bundle();
                    if (z) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putInt("message_id", z77Var2.j1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new wu1(bundle));
                    }
                }
            };
            bf bfVar = alertDialog$Builder.a;
            bfVar.T = charSequenceArr;
            bfVar.U = iArr;
            bfVar.Q = onClickListener;
            da7Var.showDialog(bfVar);
        }
        return false;
    }

    @Override // c37
    public final void g(yl8 yl8Var, l07 l07Var) {
        ((zt2) this.b).accept(yl8Var);
    }

    @Override // dm4
    public final void h(float f) {
        gr6 gr6Var = (gr6) this.b;
        zmf zmfVar = gr6Var.i1.b;
        if (zmfVar.f != f) {
            zmfVar.f = f;
            zmfVar.c(false);
        }
        gr6Var.G0(gr6Var.g0);
    }

    @Override // zab
    public final Bitmap i(BitmapFactory.Options options) {
        ds6 ds6Var = (ds6) this.b;
        String str = ds6Var.i;
        if (str == null) {
            str = ds6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kdb kdbVar = (kdb) this.b;
        aff affVar = (aff) obj;
        int i = affVar.d;
        bbb bbbVar = (bbb) affVar.H;
        kdbVar.d(false, true);
        neb nebVar = kdbVar.S;
        if (bbbVar == nebVar.O1 || nebVar.b2) {
            return;
        }
        nebVar.h1.setSelected(i);
        nebVar.b2 = true;
        uh7 uh7Var = new uh7((Object) nebVar, i, (byte) 27);
        sdb sdbVar = nebVar.z1;
        bbb bbbVar2 = nebVar.O1;
        if (sdbVar == null || bbbVar2 == null) {
            uh7Var.run();
            return;
        }
        if (!sdbVar.l0()) {
            uh7Var.run();
            return;
        }
        bbbVar2.f();
        boolean l0 = sdbVar.l0();
        boolean z = sdbVar.s0.getPainting().E;
        Utilities.g.b(new t9a(nebVar, sdbVar, bbbVar2.i0, bbbVar2.j0, bbbVar2, z, l0, uh7Var, (byte) 2));
    }

    @Override // rz9
    public final boolean k1(int i) {
        return true;
    }

    public final Object l(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                return ((v41) obj3).apply(obj2);
            case 22:
                return ((v41) obj3).apply(obj2);
            default:
                return w2i.b((List) ((Collection) obj2), new sm7((tm7) obj3, obj));
        }
    }

    @Override // f37
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                c37 c37Var = (c37) obj;
                if (n17Var.i()) {
                    return lr5.b;
                }
                n17Var.t();
                c37Var.g(n17Var.t, l07Var);
                i37.W(n17Var, l07Var, i, new yda(0));
                return lr5.b;
            default:
                return n17Var.o(l07Var, vr5.u((ww6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // fr7
    public final boolean n(z77 z77Var, ClickableSpan clickableSpan) {
        return ((mq7) this.b).Z1(z77Var, clickableSpan);
    }

    @Override // rz9
    public final bm6 o0() {
        return null;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 2:
                ej6 ej6Var = (ej6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ej6Var.M);
                bundle.putString("ephone", ej6Var.N);
                bundle.putString("phoneFormated", ej6Var.P);
                v0e v0eVar = new v0e();
                v0eVar.phone_number = ej6Var.P;
                v0eVar.phone_code_hash = ej6Var.Q;
                ej6Var.d0.getConnectionsManager().sendRequest(v0eVar, new xi6(ej6Var, bundle, v0eVar, b2), 10);
                break;
            case 3:
                nj6 nj6Var = (nj6) obj;
                nj6Var.H.f2(nj6Var.s, nj6Var.w, nj6Var.x);
                break;
            case 4:
                hk6 hk6Var = (hk6) obj;
                tl6 tl6Var = hk6Var.K;
                tl6Var.R1(0, true);
                awd awdVar = new awd();
                awdVar.reason = "Forgot password";
                i2 = ((e) tl6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(awdVar, new zg5(hk6Var, (byte) 4), 10);
                break;
            default:
                ((hv7) obj).run();
                break;
        }
    }

    @Override // rz9
    public final void r(int i) {
        fv7 fv7Var = (fv7) this.b;
        if (fv7Var.f == null && !fv7Var.h.e()) {
            fv7Var.n.c.c();
        }
        fv7Var.f();
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ q56(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // rz9
    public final void p1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
