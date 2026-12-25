// default package

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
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
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs6 implements we, fg4, rs4, arb, sa7, ly2, kc7, hc7, NativeLifecycleLock.NativeDisposer, kn9, cl, aw7, cy6, axc, xz5, vca, xsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs6(dra draVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = draVar;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ek7 ek7Var = (ek7) this.b;
        if (z) {
            long j = i;
            if (ek7Var.v1 != j) {
                ek7Var.v1 = j;
                ek7Var.p1.setText(ek7.B0(j));
            }
            ek7Var.A0(true);
        }
    }

    @Override // vca
    public final jv6 G0() {
        return null;
    }

    @Override // xsc
    public final void a() {
        ytb ytbVar = (ytb) this.b;
        TextView textView = ytbVar.U0;
        boolean a = ytbVar.h0.a();
        ImageView imageView = ytbVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // ly2
    public final void accept(Object obj) {
        ((pw8) obj).b((ov8) this.b);
    }

    @Override // aw7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // cy6
    public final Object c(Object obj, Object obj2) {
        return uff.b((List) ((Collection) obj2), new yx6(((nw7) this.b).f, obj));
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final bk7 bk7Var = (bk7) obj;
                if (i >= bk7Var.M && i < bk7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final qh7 qh7Var = (qh7) bk7Var.y.get(i - bk7Var.M);
                    final long E0 = qh7.E0(qh7Var.k);
                    final boolean D = im3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bk7Var.getResourceProvider(), bk7Var.getParentActivity());
                    if (qh7Var.I4()) {
                        arrayList.add(uo6.M0(D ? 2131747351 : 2131747376, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        y50.t(null, 2131742996, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = cn.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: uj7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            qh7 qh7Var2 = qh7Var;
                            boolean I4 = qh7Var2.I4();
                            e eVar = bk7.this;
                            boolean z = D;
                            long j = E0;
                            if (I4) {
                                eVar.presentFragment(z ? ProfileActivity.m3(j) : wx1.oa(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", qh7Var2.i1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new wx1(bundle));
                            }
                        }
                    };
                    ef efVar = alertDialog$Builder.a;
                    efVar.T = charSequenceArr;
                    efVar.U = iArr;
                    efVar.Q = onClickListener;
                    bk7Var.showDialog(efVar);
                    break;
                }
                break;
            default:
                m58 m58Var = (m58) obj;
                if (view instanceof l58) {
                    l58 l58Var = (l58) view;
                    m58Var.j0(l58Var.e);
                    l58Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // sa7
    public final void e(r97 r97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                r97Var.a(i, (dra) obj);
                break;
            default:
                r97Var.f(i, (aw8) obj);
                break;
        }
    }

    @Override // hc7
    public final void f(pw8 pw8Var, s97 s97Var) {
        ((ly2) this.b).accept(pw8Var);
    }

    @Override // rs4
    public final void g(float f) {
        n07 n07Var = (n07) this.b;
        yzc yzcVar = n07Var.i1.b;
        if (yzcVar.f != f) {
            yzcVar.f = f;
            yzcVar.c(false);
        }
        n07Var.G0(n07Var.g0);
    }

    @Override // vca
    public final boolean h1(int i) {
        return true;
    }

    @Override // arb
    public final Bitmap i(BitmapFactory.Options options) {
        l17 l17Var = (l17) this.b;
        String str = l17Var.i;
        if (str == null) {
            str = l17Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // kc7
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                hc7 hc7Var = (hc7) obj;
                if (ta7Var.i()) {
                    return m06.b;
                }
                ta7Var.t();
                hc7Var.f(ta7Var.t, s97Var);
                nc7.W(ta7Var, s97Var, i, new csa(0));
                return m06.b;
            default:
                return ta7Var.o(s97Var, x06.u((d67) obj), -1, -9223372036854775807L);
        }
    }

    @Override // vca
    public final void l(int i) {
        e58 e58Var = (e58) this.b;
        if (e58Var.f == null && !e58Var.h.e()) {
            e58Var.n.c.c();
        }
        e58Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                qtb qtbVar = (qtb) obj3;
                yrc yrcVar = (yrc) obj;
                int i2 = yrcVar.d;
                crb crbVar = (crb) yrcVar.H;
                qtbVar.d(false, true);
                uub uubVar = qtbVar.S;
                if (crbVar != uubVar.O1 && !uubVar.b2) {
                    uubVar.h1.setSelected(i2);
                    uubVar.b2 = true;
                    pr7 pr7Var = new pr7((Object) uubVar, i2, (byte) 27);
                    ytb ytbVar = uubVar.z1;
                    crb crbVar2 = uubVar.O1;
                    if (ytbVar != null && crbVar2 != null) {
                        if (ytbVar.l0()) {
                            crbVar2.f();
                            Utilities.g.b(new ona(uubVar, ytbVar, crbVar2.i0, crbVar2.j0, crbVar2, ytbVar.s0.getPainting().E, ytbVar.l0(), pr7Var, (byte) 2));
                            break;
                        } else {
                            pr7Var.run();
                            break;
                        }
                    } else {
                        pr7Var.run();
                        break;
                    }
                }
                break;
            case 27:
                o98 o98Var = (o98) obj3;
                yrc yrcVar2 = (yrc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = yrcVar2.d;
                if (i3 == -1) {
                    boolean z = !o98Var.d;
                    o98Var.d = z;
                    ((a4c) view).setChecked(z);
                    o98Var.a.j3.O(true);
                    o98Var.h0(true);
                    break;
                } else if (i3 == -2) {
                    lcc lccVar = new lcc(null);
                    lccVar.n = o98Var.n;
                    lccVar.c = new fe5((Object) o98Var, (Object) view, (byte) 19);
                    o98Var.presentFragment(lccVar);
                    break;
                } else if (yrcVar2.a == 5 && i3 >= 0 && i3 < o98Var.f.length) {
                    if (!uo6.a0 ? floatValue < view.getMeasuredWidth() - cn.M(76.0f) : floatValue > cn.M(76.0f)) {
                        int i4 = (yrcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < o98Var.f[i4].size(); i6++) {
                            if (((n98) o98Var.f[i4].get(i6)).b > i5) {
                                i5 = ((n98) o98Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (yrcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < o98Var.f[i7].size(); i9++) {
                            if (((n98) o98Var.f[i7].get(i9)).a < i8) {
                                i8 = ((n98) o98Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = yrcVar2.m;
                        ArrayList arrayList = o98Var.f[yrcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = o98Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        q98 q98Var = new q98(charSequence, arrayList, max, i10, 28 - i11);
                        q98Var.f = new p18(o98Var, (byte) 9);
                        q98Var.h = new t18(o98Var, yrcVar2, (byte) 12);
                        o98Var.presentFragment(q98Var);
                        break;
                    } else {
                        if (o98Var.f[yrcVar2.d].isEmpty()) {
                            ((g48) view).setChecked(true);
                            o98Var.f[yrcVar2.d].add(new n98(0, 1439));
                            o98Var.g0(yrcVar2.d);
                        } else {
                            o98Var.f[yrcVar2.d].clear();
                            ((g48) view).setChecked(false);
                        }
                        ((g48) view).setValue(o98.k0(o98Var.f[yrcVar2.d]));
                        o98Var.h0(true);
                        break;
                    }
                }
                break;
            default:
                final q98 q98Var2 = (q98) obj3;
                yrc yrcVar3 = (yrc) obj;
                final View view2 = (View) obj2;
                int i13 = q98Var2.c;
                int i14 = q98Var2.d;
                ArrayList arrayList3 = q98Var2.b;
                int i15 = yrcVar3.d;
                if (i15 == -1) {
                    q98Var2.r = !q98Var2.r;
                    arrayList3.clear();
                    if (q98Var2.r) {
                        arrayList3.add(new n98(0, 1439));
                    }
                    a4c a4cVar = (a4c) view2;
                    boolean z2 = q98Var2.r;
                    yrcVar3.e = z2;
                    a4cVar.setChecked(z2);
                    boolean z3 = q98Var2.r;
                    a4cVar.b(d7c.v0(null, z3 ? d7c.Z5 : d7c.Y5, false), z3);
                    q98Var2.n.j3.O(true);
                    p18 p18Var = q98Var2.f;
                    if (p18Var != null) {
                        p18Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || q98Var2.g0()) {
                        if (q98Var2.g0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new n98(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((n98) y50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new n98(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    p18 p18Var2 = q98Var2.f;
                    if (p18Var2 != null) {
                        p18Var2.run();
                    }
                    q98Var2.n.j3.O(true);
                    break;
                } else if (yrcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    n98 n98Var = i17 >= 0 ? (n98) arrayList3.get(i17) : null;
                    final n98 n98Var2 = (n98) arrayList3.get(i);
                    int i18 = i + 1;
                    n98 n98Var3 = i18 < arrayList3.size() ? (n98) arrayList3.get(i18) : null;
                    int i19 = yrcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = q98Var2.getParentActivity();
                        String M0 = uo6.M0(2131752693, null);
                        int i20 = n98Var2.a;
                        if (n98Var != null) {
                            i13 = n98Var.b + 1;
                        }
                        int i21 = n98Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        el.U(parentActivity, M0, i20, i13, i21, new cxc() { // from class: p98
                            @Override // cxc
                            public final void a(Object obj4) {
                                byte b3 = objArr2;
                                n98 n98Var4 = n98Var2;
                                View view3 = view2;
                                q98 q98Var3 = q98Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean h0 = q98Var3.h0();
                                        int intValue = num.intValue();
                                        n98Var4.a = intValue;
                                        ((w3c) view3).w(n98.a(intValue), true);
                                        if (h0 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var3 = q98Var3.f;
                                        if (p18Var3 != null) {
                                            p18Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean h02 = q98Var3.h0();
                                        int intValue2 = num.intValue();
                                        n98Var4.b = intValue2;
                                        ((w3c) view3).w(n98.a(intValue2), true);
                                        if (h02 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var4 = q98Var3.f;
                                        if (p18Var4 != null) {
                                            p18Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = q98Var2.getParentActivity();
                        String M02 = uo6.M0(2131752699, null);
                        int i22 = n98Var2.b;
                        int i23 = n98Var2.a + 1;
                        if (n98Var3 != null) {
                            i14 = n98Var3.a - 1;
                        }
                        el.U(parentActivity2, M02, i22, i23, i14, new cxc() { // from class: p98
                            @Override // cxc
                            public final void a(Object obj4) {
                                byte b3 = b2;
                                n98 n98Var4 = n98Var2;
                                View view3 = view2;
                                q98 q98Var3 = q98Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean h0 = q98Var3.h0();
                                        int intValue = num.intValue();
                                        n98Var4.a = intValue;
                                        ((w3c) view3).w(n98.a(intValue), true);
                                        if (h0 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var3 = q98Var3.f;
                                        if (p18Var3 != null) {
                                            p18Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean h02 = q98Var3.h0();
                                        int intValue2 = num.intValue();
                                        n98Var4.b = intValue2;
                                        ((w3c) view3).w(n98.a(intValue2), true);
                                        if (h02 != q98Var3.h0()) {
                                            q98Var3.n.j3.O(true);
                                        }
                                        p18 p18Var4 = q98Var3.f;
                                        if (p18Var4 != null) {
                                            p18Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new n98(0, 1439));
                        }
                        q98Var2.n.j3.O(true);
                        p18 p18Var3 = q98Var2.f;
                        if (p18Var3 != null) {
                            p18Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            musicPlayerService.a(qh7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // vca
    public final jv6 t0() {
        return null;
    }

    @Override // fg4
    public final void u0(float f, int i) {
        byte b = this.a;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                rw6 rw6Var = (rw6) obj;
                rw6Var.setScaleX(cn.V1(1.0f, 1.019f, f));
                rw6Var.setScaleY(cn.V1(1.0f, 1.019f, f));
                break;
            default:
                ((qz6) obj).j0();
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        int i2;
        j3a j3aVar;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ns6 ns6Var = (ns6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ns6Var.M);
                bundle.putString("ephone", ns6Var.N);
                bundle.putString("phoneFormated", ns6Var.P);
                TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
                tLMethod_auth_resetLoginEmail.phone_number = ns6Var.P;
                tLMethod_auth_resetLoginEmail.phone_code_hash = ns6Var.Q;
                ns6Var.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new ds6(ns6Var, bundle, tLMethod_auth_resetLoginEmail, b3), 10);
                break;
            case 1:
                vs6 vs6Var = (vs6) obj;
                vs6Var.H.f2(vs6Var.s, vs6Var.w, vs6Var.x);
                break;
            case 2:
                ot6 ot6Var = (ot6) obj;
                bv6 bv6Var = ot6Var.K;
                bv6Var.R1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                i2 = ((e) bv6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_deleteAccount_layer142, new qk5(ot6Var, (byte) 5), 10);
                break;
            case 24:
                ((g58) obj).run();
                break;
            default:
                m58 m58Var = ((j58) obj).b;
                SparseArray sparseArray = m58Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    k58 k58Var = (k58) sparseArray.valueAt(i3);
                    TLRPC.Document document = k58Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        i3a i3aVar = m58Var.getMediaDataController().D0;
                        TLRPC.Document document2 = k58Var.e;
                        ArrayList arrayList2 = i3aVar.e;
                        if (document2 != null) {
                            if (!i3aVar.f) {
                                i3aVar.f(true);
                                i3aVar.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((h3a) arrayList2.get(i4)).a == null || ((h3a) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (k58Var.g != null && (j3aVar = (j3a) m58Var.getMediaDataController().d0.get(k58Var.g)) != null) {
                        j3aVar.c = true;
                        j3aVar.a();
                        int i5 = j3aVar.a;
                        mk4 I = mk4.I(i5);
                        String str = j3aVar.b;
                        I.b(str, false);
                        i57.e0(i5).l1(str, null, true);
                    }
                    if (k58Var == m58Var.K) {
                        m58Var.Q = null;
                        m58Var.K = (k58) m58Var.b.get(0);
                        m58Var.L = true;
                    }
                    m58Var.a.remove(k58Var);
                    m58Var.c.remove(k58Var);
                }
                m58Var.getMediaDataController().D0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveRingtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    tLMethod_account_saveRingtone.unsave = true;
                    m58Var.getConnectionsManager().sendRequest(tLMethod_account_saveRingtone, new jj2(b2));
                }
                m58Var.k0();
                m58Var.p0();
                m58Var.e.f();
                efVar.dismiss();
                break;
        }
    }

    public /* synthetic */ gs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    private final void h(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
