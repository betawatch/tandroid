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
import android.util.SparseArray;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b96 implements t18, rg9, re, lc4, cs6, qo4, dib, k57, ov2, c77, z67, NativeLifecycleLock.NativeDisposer, sg9, ok, lq7, ts6, sbf, fu5, nv7, p5a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b96(hja hjaVar) {
        this.a = (byte) 10;
        Bundle bundle = Bundle.EMPTY;
        this.b = hjaVar;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            musicPlayerService.a(dc7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        me7 me7Var = (me7) this.b;
        if (z) {
            long j = i;
            if (me7Var.v1 != j) {
                me7Var.v1 = j;
                me7Var.p1.setText(me7.B0(j));
            }
            me7Var.A0(true);
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ar6 ar6Var = (ar6) obj;
                ar6Var.setScaleX(nm.V1(1.0f, 1.019f, f));
                ar6Var.setScaleY(nm.V1(1.0f, 1.019f, f));
                break;
            default:
                ((gu6) obj).k0();
                break;
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
        byte b = this.a;
    }

    @Override // p5a
    public final sp6 X0() {
        return null;
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((sq8) obj).c((rp8) this.b);
    }

    @Override // lq7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // k57
    public final void c(i47 i47Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                Bundle bundle = Bundle.EMPTY;
                i47Var.a(i, (hja) obj);
                break;
            default:
                i47Var.f(i, (dq8) obj);
                break;
        }
    }

    @Override // z67
    public final void d(sq8 sq8Var, j47 j47Var) {
        ((ov2) this.b).accept(sq8Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        int h0;
        of6 of6Var = (of6) this.b;
        ArrayList arrayList = of6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        if6 if6Var = (if6) arrayList.get(i);
        int i2 = if6Var.a;
        int i3 = if6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (tuh.f()) {
                of6Var.e = v41.b0(of6Var).M(new cj0(0.1f, yle.v0(null, yle.S5, false)), fj6.M0(2131748505, null)).j();
                return;
            }
            if (if6Var.a == 3 && Integer.bitCount(i3) > 1 && (!fj6.a0 ? f >= view.getMeasuredWidth() - nm.M(75.0f) : f <= nm.M(75.0f)) && (h0 = of6Var.h0(i3)) != -1) {
                of6Var.n[h0] = !r6[h0];
                of6Var.l0();
                of6Var.k0();
                return;
            }
            boolean z = (tuh.d(true) & i3) > 0;
            int d = tuh.d(true);
            tuh.i = !z ? d | i3 : d & (~i3);
            tuh.k();
            of6Var.l0();
        } else if (i2 == 5 && if6Var.f) {
            SharedPreferences g1 = mk7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            apa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((pie) view).setChecked(z3);
        }
        d65.f();
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                final je7 je7Var = (je7) obj;
                if (i >= je7Var.M && i < je7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final dc7 dc7Var = (dc7) je7Var.y.get(i - je7Var.M);
                    final long E0 = dc7.E0(dc7Var.k);
                    final boolean D = gj3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, je7Var.getResourceProvider(), je7Var.getParentActivity());
                    if (dc7Var.K4()) {
                        arrayList.add(fj6.M0(D ? 2131747318 : 2131747343, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        h50.t(null, 2131742961, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = nm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: fe7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            dc7 dc7Var2 = dc7Var;
                            boolean K4 = dc7Var2.K4();
                            e eVar = je7.this;
                            boolean z = D;
                            long j = E0;
                            if (K4) {
                                eVar.presentFragment(z ? ProfileActivity.m3(j) : yv1.ra(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", dc7Var2.j1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new yv1(bundle));
                            }
                        }
                    };
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.T = charSequenceArr;
                    zeVar.U = iArr;
                    zeVar.Q = onClickListener;
                    je7Var.showDialog(zeVar);
                    break;
                }
                break;
            default:
                vz7 vz7Var = (vz7) obj;
                if (view instanceof uz7) {
                    uz7 uz7Var = (uz7) view;
                    vz7Var.k0(uz7Var.e);
                    uz7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // cs6
    public final TLRPC.Document g(TLRPC.Document document) {
        js6 js6Var = (js6) this.b;
        js6Var.b();
        kdc j = js6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        ej6.n("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override // qo4
    public final void i(float f) {
        dv6 dv6Var = (dv6) this.b;
        wef wefVar = dv6Var.i1.b;
        if (wefVar.f != f) {
            wefVar.f = f;
            wefVar.c(false);
        }
        dv6Var.G0(dv6Var.g0);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        okb okbVar = (okb) this.b;
        v6f v6fVar = (v6f) obj;
        int i = v6fVar.d;
        fib fibVar = (fib) v6fVar.H;
        okbVar.d(false, true);
        rlb rlbVar = okbVar.S;
        if (fibVar == rlbVar.O1 || rlbVar.b2) {
            return;
        }
        rlbVar.h1.setSelected(i);
        rlbVar.b2 = true;
        yl7 yl7Var = new yl7((Object) rlbVar, i, (byte) 27);
        wkb wkbVar = rlbVar.z1;
        fib fibVar2 = rlbVar.O1;
        if (wkbVar == null || fibVar2 == null) {
            yl7Var.run();
            return;
        }
        if (!wkbVar.l0()) {
            yl7Var.run();
            return;
        }
        fibVar2.f();
        boolean l0 = wkbVar.l0();
        boolean z = wkbVar.s0.getPainting().E;
        Utilities.g.b(new yfa(rlbVar, wkbVar, fibVar2.i0, fibVar2.j0, fibVar2, z, l0, yl7Var, (byte) 2));
    }

    @Override // dib
    public final Bitmap k(BitmapFactory.Options options) {
        bw6 bw6Var = (bw6) this.b;
        String str = bw6Var.i;
        if (str == null) {
            str = bw6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // nv7
    public final boolean l(dc7 dc7Var, ClickableSpan clickableSpan) {
        return ((su7) this.b).Z1(dc7Var, clickableSpan);
    }

    @Override // ts6
    public final Object m(Object obj, Object obj2) {
        return suh.b((List) ((Collection) obj2), new ps6(((yq7) this.b).f, obj));
    }

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                z67 z67Var = (z67) obj;
                if (l57Var.i()) {
                    return uu5.b;
                }
                l57Var.t();
                z67Var.d(l57Var.t, j47Var);
                f77.W(l57Var, j47Var, i, new gka(0));
                return uu5.b;
            default:
                return l57Var.o(j47Var, fv5.u((u07) obj), -1, -9223372036854775807L);
        }
    }

    @Override // p5a
    public final void q(int i) {
        nz7 nz7Var = (nz7) this.b;
        if (nz7Var.f == null && !nz7Var.h.e()) {
            nz7Var.n.c.c();
        }
        nz7Var.f();
    }

    @Override // p5a
    public final boolean q1(int i) {
        return true;
    }

    @Override // p5a
    public final sp6 t0() {
        return null;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        pw9 pw9Var;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 2:
                vm6 vm6Var = (vm6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", vm6Var.M);
                bundle.putString("ephone", vm6Var.N);
                bundle.putString("phoneFormated", vm6Var.P);
                trd trdVar = new trd();
                trdVar.phone_number = vm6Var.P;
                trdVar.phone_code_hash = vm6Var.Q;
                vm6Var.d0.getConnectionsManager().sendRequest(trdVar, new nm6(vm6Var, bundle, trdVar, b3), 10);
                break;
            case 3:
                en6 en6Var = (en6) obj;
                en6Var.H.f2(en6Var.s, en6Var.w, en6Var.x);
                break;
            case 4:
                yn6 yn6Var = (yn6) obj;
                kp6 kp6Var = yn6Var.K;
                kp6Var.R1(0, true);
                ymd ymdVar = new ymd();
                ymdVar.reason = "Forgot password";
                i2 = ((e) kp6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(ymdVar, new yj5(yn6Var, (byte) 4), 10);
                break;
            case 27:
                ((pz7) obj).run();
                break;
            default:
                vz7 vz7Var = ((sz7) obj).b;
                SparseArray sparseArray = vz7Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    tz7 tz7Var = (tz7) sparseArray.valueAt(i3);
                    TLRPC.Document document = tz7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        ow9 ow9Var = vz7Var.getMediaDataController().D0;
                        TLRPC.Document document2 = tz7Var.e;
                        ArrayList arrayList2 = ow9Var.e;
                        if (document2 != null) {
                            if (!ow9Var.f) {
                                ow9Var.f(true);
                                ow9Var.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((nw9) arrayList2.get(i4)).a == null || ((nw9) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (tz7Var.g != null && (pw9Var = (pw9) vz7Var.getMediaDataController().d0.get(tz7Var.g)) != null) {
                        pw9Var.c = true;
                        pw9Var.a();
                        int i5 = pw9Var.a;
                        pg4 I = pg4.I(i5);
                        String str = pw9Var.b;
                        I.b(str, false);
                        zz6.e0(i5).l1(str, null, true);
                    }
                    if (tz7Var == vz7Var.K) {
                        vz7Var.Q = null;
                        vz7Var.K = (tz7) vz7Var.b.get(0);
                        vz7Var.L = true;
                    }
                    vz7Var.a.remove(tz7Var);
                    vz7Var.c.remove(tz7Var);
                }
                vz7Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    xod xodVar = new xod();
                    z5c z5cVar = new z5c(b2);
                    xodVar.id = z5cVar;
                    z5cVar.id = document3.id;
                    z5cVar.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    z5cVar.file_reference = bArr;
                    if (bArr == null) {
                        z5cVar.file_reference = new byte[0];
                    }
                    xodVar.unsave = true;
                    vz7Var.getConnectionsManager().sendRequest(xodVar, new bg1((byte) 2));
                }
                vz7Var.l0();
                vz7Var.q0();
                vz7Var.e.f();
                zeVar.dismiss();
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        c96 c96Var = (c96) this.b;
        ex5 J0 = nm.J0(b4gVar, false);
        if (!c96Var.a.equals(J0)) {
            c96Var.a = J0;
            c96Var.requestLayout();
        }
        int childCount = c96Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            cif.b(c96Var.getChildAt(i), b4gVar);
        }
        return b4gVar;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ b96(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p5a
    public final void H1(ArrayList arrayList) {
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void h(float f, int i) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
