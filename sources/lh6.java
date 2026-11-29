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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh6 implements fe, v94, bl4, xab, uz6, tu2, m17, j17, NativeLifecycleLock.NativeDisposer, k99, hk, yk7, rm6, pfc, jp5, st7, jy9, ccc, kd1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lh6(aca acaVar) {
        this.a = (byte) 6;
        Bundle bundle = Bundle.EMPTY;
        this.b = acaVar;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                hl6 hl6Var = (hl6) obj;
                hl6Var.setScaleX(hm.R1(1.0f, 1.019f, f));
                hl6Var.setScaleY(hm.R1(1.0f, 1.019f, f));
                break;
            default:
                ((co6) obj).c0();
                break;
        }
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        qo7 qo7Var = (qo7) this.b;
        gs5 H0 = hm.H0(t5dVar, false);
        qo7Var.G = H0.d;
        qo7Var.P = t5dVar.a.f(8).d;
        view.setPadding(H0.a, view.getPaddingTop(), H0.c, 0);
        qo7Var.K0(false);
        view.post(new bo7(qo7Var, (byte) 1));
        return t5d.b;
    }

    @Override // v94
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override // ccc
    public final void a() {
        wdb wdbVar = (wdb) this.b;
        TextView textView = wdbVar.e1;
        boolean a = wdbVar.t0.a();
        ImageView imageView = wdbVar.d1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // tu2
    public final void accept(Object obj) {
        ((zi8) obj).c((zh8) this.b);
    }

    @Override // yk7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // uz6
    public final void c(ty6 ty6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                Bundle bundle = Bundle.EMPTY;
                ty6Var.a(i, (aca) obj);
                break;
            default:
                ty6Var.f(i, (ki8) obj);
                break;
        }
    }

    @Override // k99
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                final a97 a97Var = (a97) obj;
                if (i >= a97Var.J && i < a97Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final s67 s67Var = (s67) a97Var.y.get(i - a97Var.J);
                    final long B0 = s67.B0(s67Var.k);
                    final boolean D = fh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a97Var.getResourceProvider(), a97Var.getParentActivity());
                    if (s67Var.w4()) {
                        arrayList.add(nd6.M0(D ? 2131747481 : 2131747506, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        b10.s(null, 2131743170, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = hm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: v87
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            s67 s67Var2 = s67Var;
                            boolean w4 = s67Var2.w4();
                            e eVar = a97.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                eVar.presentFragment(z ? ProfileActivity.S2(j) : zv1.ha(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", s67Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new zv1(bundle));
                            }
                        }
                    };
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.Q = charSequenceArr;
                    ieVar.R = iArr;
                    ieVar.N = onClickListener;
                    a97Var.showDialog(ieVar);
                    break;
                }
                break;
            default:
                gs7 gs7Var = (gs7) obj;
                if (view instanceof fs7) {
                    fs7 fs7Var = (fs7) view;
                    gs7Var.c0(fs7Var.e);
                    fs7Var.performHapticFeedback(0);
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
            case 12:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // rm6
    public final Object e(Object obj, Object obj2) {
        return yve.b((List) ((Collection) obj2), new nm6(((ll7) this.b).f, obj));
    }

    @Override // j17
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        ((tu2) this.b).accept(zi8Var);
    }

    @Override // xab
    public final Bitmap g(BitmapFactory.Options options) {
        lq6 lq6Var = (lq6) this.b;
        String str = lq6Var.i;
        if (str == null) {
            str = lq6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // kd1
    public final long get() {
        return ((dj4) this.b).w();
    }

    @Override // bl4
    public final void i(float f) {
        ap6 ap6Var = (ap6) this.b;
        bic bicVar = ap6Var.f1.b;
        if (bicVar.f != f) {
            bicVar.f = f;
            bicVar.c(false);
        }
        ap6Var.G0(ap6Var.d0);
    }

    @Override // m17
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                j17 j17Var = (j17) obj;
                if (vz6Var.i()) {
                    return yp5.b;
                }
                vz6Var.t();
                j17Var.f(vz6Var.t, uy6Var);
                p17.W(vz6Var, uy6Var, i, new zca(0));
                return yp5.b;
            default:
                return vz6Var.o(uy6Var, kq5.u((dv6) obj), -1, -9223372036854775807L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 18:
                odb odbVar = (odb) obj3;
                ebc ebcVar = (ebc) obj;
                int i2 = ebcVar.d;
                zab zabVar = (zab) ebcVar.H;
                odbVar.d(false, true);
                seb sebVar = odbVar.P;
                if (zabVar != sebVar.L1 && !sebVar.Y1) {
                    sebVar.e1.setSelected(i2);
                    sebVar.Y1 = true;
                    rg7 rg7Var = new rg7((Object) sebVar, i2, (byte) 21);
                    wdb wdbVar = sebVar.w1;
                    zab zabVar2 = sebVar.L1;
                    if (wdbVar != null && zabVar2 != null) {
                        if (wdbVar.r0()) {
                            zabVar2.f();
                            Utilities.g.c(new t8a(sebVar, wdbVar, zabVar2.i0, zabVar2.j0, zabVar2, wdbVar.E0.getPainting().E, wdbVar.r0(), rg7Var, (byte) 2));
                            break;
                        } else {
                            rg7Var.run();
                            break;
                        }
                    } else {
                        rg7Var.run();
                        break;
                    }
                }
                break;
            case 26:
                aw7 aw7Var = (aw7) obj3;
                ebc ebcVar2 = (ebc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = ebcVar2.d;
                if (i3 == -1) {
                    boolean z = !aw7Var.d;
                    aw7Var.d = z;
                    ((xnb) view).setChecked(z);
                    aw7Var.a.g3.O(true);
                    aw7Var.a0(true);
                    break;
                } else if (i3 == -2) {
                    xvb xvbVar = new xvb(null);
                    xvbVar.n = aw7Var.n;
                    xvbVar.c = new i45(aw7Var, view, (byte) 15);
                    aw7Var.presentFragment(xvbVar);
                    break;
                } else if (ebcVar2.a == 5 && i3 >= 0 && i3 < aw7Var.f.length) {
                    if (!nd6.a0 ? floatValue < view.getMeasuredWidth() - hm.L(76.0f) : floatValue > hm.L(76.0f)) {
                        int i4 = (ebcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < aw7Var.f[i4].size(); i6++) {
                            if (((zv7) aw7Var.f[i4].get(i6)).b > i5) {
                                i5 = ((zv7) aw7Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (ebcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < aw7Var.f[i7].size(); i9++) {
                            if (((zv7) aw7Var.f[i7].get(i9)).a < i8) {
                                i8 = ((zv7) aw7Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = ebcVar2.m;
                        ArrayList arrayList = aw7Var.f[ebcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = aw7Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        cw7 cw7Var = new cw7(charSequence, arrayList, max, i10, 28 - i11);
                        cw7Var.f = new c97(aw7Var, (byte) 18);
                        cw7Var.h = new vn7(aw7Var, ebcVar2, (byte) 13);
                        aw7Var.presentFragment(cw7Var);
                        break;
                    } else {
                        if (aw7Var.f[ebcVar2.d].isEmpty()) {
                            ((zq7) view).setChecked(true);
                            aw7Var.f[ebcVar2.d].add(new zv7(0, 1439));
                            aw7Var.Z(ebcVar2.d);
                        } else {
                            aw7Var.f[ebcVar2.d].clear();
                            ((zq7) view).setChecked(false);
                        }
                        ((zq7) view).setValue(aw7.d0(aw7Var.f[ebcVar2.d]));
                        aw7Var.a0(true);
                        break;
                    }
                }
                break;
            default:
                final cw7 cw7Var2 = (cw7) obj3;
                ebc ebcVar3 = (ebc) obj;
                final View view2 = (View) obj2;
                int i13 = cw7Var2.c;
                int i14 = cw7Var2.d;
                ArrayList arrayList3 = cw7Var2.b;
                int i15 = ebcVar3.d;
                if (i15 == -1) {
                    cw7Var2.r = !cw7Var2.r;
                    arrayList3.clear();
                    if (cw7Var2.r) {
                        arrayList3.add(new zv7(0, 1439));
                    }
                    xnb xnbVar = (xnb) view2;
                    boolean z2 = cw7Var2.r;
                    ebcVar3.e = z2;
                    xnbVar.setChecked(z2);
                    boolean z3 = cw7Var2.r;
                    xnbVar.b(brb.w0(null, z3 ? brb.f6 : brb.e6, false), z3);
                    cw7Var2.n.g3.O(true);
                    c97 c97Var = cw7Var2.f;
                    if (c97Var != null) {
                        c97Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || cw7Var2.Z()) {
                        if (cw7Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new zv7(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((zv7) b10.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new zv7(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    c97 c97Var2 = cw7Var2.f;
                    if (c97Var2 != null) {
                        c97Var2.run();
                    }
                    cw7Var2.n.g3.O(true);
                    break;
                } else if (ebcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    zv7 zv7Var = i17 >= 0 ? (zv7) arrayList3.get(i17) : null;
                    final zv7 zv7Var2 = (zv7) arrayList3.get(i);
                    int i18 = i + 1;
                    zv7 zv7Var3 = i18 < arrayList3.size() ? (zv7) arrayList3.get(i18) : null;
                    int i19 = ebcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = cw7Var2.getParentActivity();
                        String M0 = nd6.M0(2131752699, null);
                        int i20 = zv7Var2.a;
                        if (zv7Var != null) {
                            i13 = zv7Var.b + 1;
                        }
                        int i21 = zv7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        jk.U(parentActivity, M0, i20, i13, i21, new rfc() { // from class: bw7
                            @Override // rfc
                            public final void a(Object obj4) {
                                byte b3 = objArr2;
                                zv7 zv7Var4 = zv7Var2;
                                View view3 = view2;
                                cw7 cw7Var3 = cw7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean a0 = cw7Var3.a0();
                                        int intValue = num.intValue();
                                        zv7Var4.a = intValue;
                                        ((tnb) view3).w(zv7.a(intValue), true);
                                        if (a0 != cw7Var3.a0()) {
                                            cw7Var3.n.g3.O(true);
                                        }
                                        c97 c97Var3 = cw7Var3.f;
                                        if (c97Var3 != null) {
                                            c97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = cw7Var3.a0();
                                        int intValue2 = num.intValue();
                                        zv7Var4.b = intValue2;
                                        ((tnb) view3).w(zv7.a(intValue2), true);
                                        if (a02 != cw7Var3.a0()) {
                                            cw7Var3.n.g3.O(true);
                                        }
                                        c97 c97Var4 = cw7Var3.f;
                                        if (c97Var4 != null) {
                                            c97Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = cw7Var2.getParentActivity();
                        String M02 = nd6.M0(2131752705, null);
                        int i22 = zv7Var2.b;
                        int i23 = zv7Var2.a + 1;
                        if (zv7Var3 != null) {
                            i14 = zv7Var3.a - 1;
                        }
                        jk.U(parentActivity2, M02, i22, i23, i14, new rfc() { // from class: bw7
                            @Override // rfc
                            public final void a(Object obj4) {
                                byte b3 = b2;
                                zv7 zv7Var4 = zv7Var2;
                                View view3 = view2;
                                cw7 cw7Var3 = cw7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean a0 = cw7Var3.a0();
                                        int intValue = num.intValue();
                                        zv7Var4.a = intValue;
                                        ((tnb) view3).w(zv7.a(intValue), true);
                                        if (a0 != cw7Var3.a0()) {
                                            cw7Var3.n.g3.O(true);
                                        }
                                        c97 c97Var3 = cw7Var3.f;
                                        if (c97Var3 != null) {
                                            c97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = cw7Var3.a0();
                                        int intValue2 = num.intValue();
                                        zv7Var4.b = intValue2;
                                        ((tnb) view3).w(zv7.a(intValue2), true);
                                        if (a02 != cw7Var3.a0()) {
                                            cw7Var3.n.g3.O(true);
                                        }
                                        c97 c97Var4 = cw7Var3.f;
                                        if (c97Var4 != null) {
                                            c97Var4.run();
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
                            arrayList3.add(new zv7(0, 1439));
                        }
                        cw7Var2.n.g3.O(true);
                        c97 c97Var3 = cw7Var2.f;
                        if (c97Var3 != null) {
                            c97Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // jy9
    public final void p(int i) {
        yr7 yr7Var = (yr7) this.b;
        if (yr7Var.f == null && !yr7Var.h.e()) {
            yr7Var.n.c.c();
        }
        yr7Var.f();
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        int i2;
        rp9 rp9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mh6 mh6Var = (mh6) obj;
                mh6Var.E.O1(mh6Var.s, mh6Var.w, mh6Var.x);
                break;
            case 1:
                ei6 ei6Var = (ei6) obj;
                rj6 rj6Var = ei6Var.H;
                rj6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) rj6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new o35(ei6Var, (byte) 7), 10);
                break;
            case 23:
                ((as7) obj).run();
                break;
            default:
                gs7 gs7Var = ((ds7) obj).b;
                SparseArray sparseArray = gs7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    es7 es7Var = (es7) sparseArray.valueAt(i3);
                    TLRPC.Document document = es7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        qp9 qp9Var = gs7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = es7Var.e;
                        ArrayList arrayList2 = qp9Var.e;
                        if (document2 != null) {
                            if (!qp9Var.f) {
                                qp9Var.f(true);
                                qp9Var.f = true;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList2.size()) {
                                    if (((pp9) arrayList2.get(i4)).a == null || ((pp9) arrayList2.get(i4)).a.id != document2.id) {
                                        i4++;
                                    } else {
                                        arrayList2.remove(i4);
                                    }
                                }
                            }
                        }
                    }
                    if (es7Var.g != null && (rp9Var = (rp9) gs7Var.getMediaDataController().a0.get(es7Var.g)) != null) {
                        rp9Var.c = true;
                        rp9Var.a();
                        int i5 = rp9Var.a;
                        ad4 G = ad4.G(i5);
                        String str = rp9Var.b;
                        G.b(str, false);
                        iu6.d0(i5).k1(str, null, true);
                    }
                    if (es7Var == gs7Var.H) {
                        gs7Var.N = null;
                        gs7Var.H = (es7) gs7Var.b.get(0);
                        gs7Var.I = true;
                    }
                    gs7Var.a.remove(es7Var);
                    gs7Var.c.remove(es7Var);
                }
                gs7Var.getMediaDataController().A0.h();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i6);
                    TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    saveringtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    saveringtone.unsave = true;
                    gs7Var.getConnectionsManager().sendRequest(saveringtone, new dg2(b2));
                }
                gs7Var.d0();
                gs7Var.i0();
                gs7Var.e.f();
                ieVar.dismiss();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            musicPlayerService.a(s67Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        d97 d97Var = (d97) this.b;
        if (z) {
            long j = i;
            if (d97Var.w1 != j) {
                d97Var.w1 = j;
                d97Var.q1.setText(d97.G0(j));
            }
            d97Var.F0(true);
        }
    }

    public /* synthetic */ lh6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    private final void h(float f, int i) {
    }

    private final void j(float f, int i) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
