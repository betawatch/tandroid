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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l36 implements vu7, p79, te, s84, em6, kk4, q5b, fz6, ct2, x07, u07, NativeLifecycleLock.NativeDisposer, q79, qk, qj7, vjf, zo5, so7, iv9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l36(m8a m8aVar) {
        this.a = (byte) 11;
        Bundle bundle = Bundle.EMPTY;
        this.b = m8aVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                el6 el6Var = (el6) obj;
                el6Var.setScaleX(pm.V1(1.0f, 1.019f, f));
                el6Var.setScaleY(pm.V1(1.0f, 1.019f, f));
                break;
            default:
                ((do6) obj).i0();
                break;
        }
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // ct2
    public final void accept(Object obj) {
        ((ej8) obj).e((di8) this.b);
    }

    @Override // qj7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // fz6
    public final void c(dy6 dy6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                Bundle bundle = Bundle.EMPTY;
                dy6Var.a(i, (m8a) obj);
                break;
            default:
                dy6Var.g(i, (pi8) obj);
                break;
        }
    }

    @Override // u07
    public final void d(ej8 ej8Var, ey6 ey6Var) {
        ((ct2) this.b).accept(ej8Var);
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

    @Override // em6
    public final dsb e(dsb dsbVar) {
        lm6 lm6Var = (lm6) this.b;
        lm6Var.b();
        k8c j = lm6Var.j();
        dsb[] dsbVarArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            dsb dsbVar2 = dsbVarArr[i];
            if (dsbVar2.id == dsbVar.id) {
                return dsbVar2;
            }
        }
        ld6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        final o77 o77Var = (o77) this.b;
        if (i >= o77Var.M && i < o77Var.N) {
            try {
                view.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
            final n57 n57Var = (n57) o77Var.y.get(i - o77Var.M);
            final long E0 = n57.E0(n57Var.k);
            final boolean D = pth.D(E0);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o77Var.getResourceProvider(), o77Var.getParentActivity());
            if (n57Var.K4()) {
                arrayList.add(md6.M0(D ? 2131747318 : 2131747343, null));
                arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
            } else {
                b50.t(null, 2131742897, arrayList, R.drawable.msg_msgbubble3, arrayList3);
            }
            arrayList2.add(0);
            CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
            Typeface typeface = pm.a;
            int size = arrayList3.size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
            }
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: l77
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    n57 n57Var2 = n57Var;
                    boolean K4 = n57Var2.K4();
                    e eVar = o77.this;
                    boolean z = D;
                    long j = E0;
                    if (K4) {
                        eVar.presentFragment(z ? ProfileActivity.m3(j) : ku1.ra(j));
                        return;
                    }
                    Bundle bundle = new Bundle();
                    if (z) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putInt("message_id", n57Var2.j1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new ku1(bundle));
                    }
                }
            };
            bf bfVar = alertDialog$Builder.a;
            bfVar.T = charSequenceArr;
            bfVar.U = iArr;
            bfVar.Q = onClickListener;
            o77Var.showDialog(bfVar);
        }
        return false;
    }

    @Override // s84
    public final void f0(float f, int i) {
        byte b = this.a;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        int e0;
        x96 x96Var = (x96) this.b;
        ArrayList arrayList = x96Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        r96 r96Var = (r96) arrayList.get(i);
        int i2 = r96Var.a;
        int i3 = r96Var.e;
        if (i2 == 3 || i2 == 4) {
            if (a3i.f()) {
                x96Var.e = d41.b0(x96Var).N(new vi0(0.1f, eve.v0(null, eve.S5, false)), md6.M0(2131748505, null)).j();
                return;
            }
            if (r96Var.a == 3 && Integer.bitCount(i3) > 1 && (!md6.a0 ? f >= view.getMeasuredWidth() - pm.M(75.0f) : f <= pm.M(75.0f)) && (e0 = x96Var.e0(i3)) != -1) {
                x96Var.n[e0] = !r6[e0];
                x96Var.j0();
                x96Var.i0();
                return;
            }
            boolean z = (a3i.d(true) & i3) > 0;
            int d = a3i.d(true);
            a3i.i = !z ? d | i3 : d & (~i3);
            a3i.k();
            x96Var.j0();
        } else if (i2 == 5 && r96Var.f) {
            SharedPreferences g1 = rd7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            yda.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((wre) view).setChecked(z3);
        }
        n15.f();
    }

    @Override // kk4
    public final void h(float f) {
        ap6 ap6Var = (ap6) this.b;
        zmf zmfVar = ap6Var.i1.b;
        if (zmfVar.f != f) {
            zmfVar.f = f;
            zmfVar.c(false);
        }
        ap6Var.G0(ap6Var.g0);
    }

    @Override // q5b
    public final Bitmap i(BitmapFactory.Options options) {
        vp6 vp6Var = (vp6) this.b;
        String str = vp6Var.i;
        if (str == null) {
            str = vp6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                u07 u07Var = (u07) obj;
                if (gz6Var.i()) {
                    return np5.b;
                }
                gz6Var.t();
                u07Var.d(gz6Var.t, ey6Var);
                a17.W(gz6Var, ey6Var, i, new l9a(0));
                return np5.b;
            default:
                return gz6Var.o(ey6Var, xp5.u((pu6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        b8b b8bVar = (b8b) this.b;
        zef zefVar = (zef) obj;
        int i = zefVar.d;
        s5b s5bVar = (s5b) zefVar.H;
        b8bVar.d(false, true);
        e9b e9bVar = b8bVar.S;
        if (s5bVar == e9bVar.O1 || e9bVar.b2) {
            return;
        }
        e9bVar.h1.setSelected(i);
        e9bVar.b2 = true;
        ff7 ff7Var = new ff7((Object) e9bVar, i, (byte) 27);
        j8b j8bVar = e9bVar.z1;
        s5b s5bVar2 = e9bVar.O1;
        if (j8bVar == null || s5bVar2 == null) {
            ff7Var.run();
            return;
        }
        if (!j8bVar.l0()) {
            ff7Var.run();
            return;
        }
        s5bVar2.f();
        boolean l0 = j8bVar.l0();
        boolean z = j8bVar.s0.getPainting().E;
        Utilities.g.b(new h5a(e9bVar, j8bVar, s5bVar2.i0, s5bVar2.j0, s5bVar2, z, l0, ff7Var, (byte) 2));
    }

    @Override // so7
    public final boolean m(n57 n57Var, ClickableSpan clickableSpan) {
        return ((zn7) this.b).Z1(n57Var, clickableSpan);
    }

    public final Object n(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                return ((p41) obj3).apply(obj2);
            case 22:
                return ((p41) obj3).apply(obj2);
            default:
                return z2i.b((List) ((Collection) obj2), new dk7((ek7) obj3, obj));
        }
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 2:
                zg6 zg6Var = (zg6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", zg6Var.M);
                bundle.putString("ephone", zg6Var.N);
                bundle.putString("phoneFormated", zg6Var.P);
                a1e a1eVar = new a1e();
                a1eVar.phone_number = zg6Var.P;
                a1eVar.phone_code_hash = zg6Var.Q;
                zg6Var.d0.getConnectionsManager().sendRequest(a1eVar, new sg6(zg6Var, bundle, a1eVar, b2), 10);
                break;
            case 3:
                ih6 ih6Var = (ih6) obj;
                ih6Var.H.f2(ih6Var.s, ih6Var.w, ih6Var.x);
                break;
            case 4:
                di6 di6Var = (di6) obj;
                pj6 pj6Var = di6Var.K;
                pj6Var.R1(0, true);
                fwd fwdVar = new fwd();
                fwdVar.reason = "Forgot password";
                i2 = ((e) pj6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(fwdVar, new df5(di6Var, (byte) 4), 10);
                break;
            default:
                ((us7) obj).run();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        m36 m36Var = (m36) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        if (!m36Var.a.equals(J0)) {
            m36Var.a = J0;
            m36Var.requestLayout();
        }
        int childCount = m36Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            eqf.b(m36Var.getChildAt(i), mbgVar);
        }
        return mbgVar;
    }

    @Override // iv9
    public final void x(int i) {
        ss7 ss7Var = (ss7) this.b;
        if (ss7Var.f == null && !ss7Var.h.e()) {
            ss7Var.n.c.c();
        }
        ss7Var.f();
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        r77 r77Var = (r77) this.b;
        if (z) {
            long j = i;
            if (r77Var.v1 != j) {
                r77Var.v1 = j;
                r77Var.p1.setText(r77.B0(j));
            }
            r77Var.A0(true);
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            musicPlayerService.a(n57Var, true);
        }
        musicPlayerService.n = null;
    }

    public /* synthetic */ l36(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void j(float f, int i) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
