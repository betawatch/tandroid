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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp6 implements yk4, xbb, c07, xt2, u17, r17, NativeLifecycleLock.NativeDisposer, ha9, hj, fl7, an6, lgc, rp5, qu7, iz9, fd, ycc, lc1, fw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fp6(ada adaVar) {
        this.a = (byte) 2;
        Bundle bundle = Bundle.EMPTY;
        this.b = adaVar;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        ep7 ep7Var = (ep7) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        ep7Var.G = I0.d;
        ep7Var.P = a7dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        ep7Var.b1(false);
        view.post(new ko7(ep7Var, (byte) 1));
        return a7d.b;
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // fl7
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((yj8) obj).c((yi8) this.b);
    }

    @Override // c07
    public final void b(bz6 bz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                Bundle bundle = Bundle.EMPTY;
                bz6Var.a(i, (ada) obj);
                break;
            default:
                bz6Var.f(i, (jj8) obj);
                break;
        }
    }

    @Override // an6
    public final Object c(Object obj, Object obj2) {
        return gxe.b((List) ((Collection) obj2), new wm6(((sl7) this.b).f, obj));
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                final i97 i97Var = (i97) obj;
                if (i >= i97Var.J && i < i97Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final a77 a77Var = (a77) i97Var.y.get(i - i97Var.J);
                    final long B0 = a77.B0(a77Var.k);
                    final boolean D = ig3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i97Var.getResourceProvider(), i97Var.getParentActivity());
                    if (a77Var.w4()) {
                        arrayList.add(xd6.M0(D ? 2131747505 : 2131747530, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        b00.s(null, 2131743194, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = hl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: d97
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            a77 a77Var2 = a77Var;
                            boolean w4 = a77Var2.w4();
                            e eVar = i97.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                eVar.presentFragment(z ? ProfileActivity.P2(j) : cv1.fa(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", a77Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new cv1(bundle));
                            }
                        }
                    };
                    id idVar = alertDialog$Builder.a;
                    idVar.Q = charSequenceArr;
                    idVar.R = iArr;
                    idVar.N = onClickListener;
                    i97Var.showDialog(idVar);
                    break;
                }
                break;
            default:
                dt7 dt7Var = (dt7) obj;
                if (view instanceof ct7) {
                    ct7 ct7Var = (ct7) view;
                    dt7Var.b0(ct7Var.e);
                    ct7Var.performHapticFeedback(0);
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
            case 8:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // r17
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        ((xt2) this.b).accept(yj8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 14:
                meb mebVar = (meb) obj3;
                acc accVar = (acc) obj;
                int i2 = accVar.d;
                zbb zbbVar = (zbb) accVar.H;
                mebVar.d(false, true);
                qfb qfbVar = mebVar.P;
                if (zbbVar != qfbVar.L1 && !qfbVar.Y1) {
                    qfbVar.e1.setSelected(i2);
                    qfbVar.Y1 = true;
                    yg7 yg7Var = new yg7((Object) qfbVar, i2, (byte) 21);
                    ueb uebVar = qfbVar.w1;
                    zbb zbbVar2 = qfbVar.L1;
                    if (uebVar != null && zbbVar2 != null) {
                        if (uebVar.r0()) {
                            zbbVar2.f();
                            Utilities.g.c(new t9a(qfbVar, uebVar, zbbVar2.i0, zbbVar2.j0, zbbVar2, uebVar.E0.getPainting().E, uebVar.r0(), yg7Var, (byte) 2));
                            break;
                        } else {
                            yg7Var.run();
                            break;
                        }
                    } else {
                        yg7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                yw7 yw7Var = (yw7) obj3;
                acc accVar2 = (acc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = accVar2.d;
                if (i3 == -1) {
                    boolean z = !yw7Var.d;
                    yw7Var.d = z;
                    ((tob) view).setChecked(z);
                    yw7Var.a.g3.O(true);
                    yw7Var.Z(true);
                    break;
                } else if (i3 == -2) {
                    swb swbVar = new swb(null);
                    swbVar.n = yw7Var.n;
                    swbVar.c = new c55(yw7Var, view, (byte) 15);
                    yw7Var.presentFragment(swbVar);
                    break;
                } else if (accVar2.a == 5 && i3 >= 0 && i3 < yw7Var.f.length) {
                    if (!xd6.a0 ? floatValue < view.getMeasuredWidth() - hl.M(76.0f) : floatValue > hl.M(76.0f)) {
                        int i4 = (accVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < yw7Var.f[i4].size(); i6++) {
                            if (((xw7) yw7Var.f[i4].get(i6)).b > i5) {
                                i5 = ((xw7) yw7Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (accVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < yw7Var.f[i7].size(); i9++) {
                            if (((xw7) yw7Var.f[i7].get(i9)).a < i8) {
                                i8 = ((xw7) yw7Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = accVar2.m;
                        ArrayList arrayList = yw7Var.f[accVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = yw7Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        ax7 ax7Var = new ax7(charSequence, arrayList, max, i10, 28 - i11);
                        byte b3 = 17;
                        ax7Var.f = new qg7(yw7Var, b3);
                        ax7Var.h = new co7(yw7Var, accVar2, b3);
                        yw7Var.presentFragment(ax7Var);
                        break;
                    } else {
                        if (yw7Var.f[accVar2.d].isEmpty()) {
                            ((wr7) view).setChecked(true);
                            yw7Var.f[accVar2.d].add(new xw7(0, 1439));
                            yw7Var.Y(accVar2.d);
                        } else {
                            yw7Var.f[accVar2.d].clear();
                            ((wr7) view).setChecked(false);
                        }
                        ((wr7) view).setValue(yw7.c0(yw7Var.f[accVar2.d]));
                        yw7Var.Z(true);
                        break;
                    }
                }
                break;
            default:
                final ax7 ax7Var2 = (ax7) obj3;
                acc accVar3 = (acc) obj;
                final View view2 = (View) obj2;
                int i13 = ax7Var2.c;
                int i14 = ax7Var2.d;
                ArrayList arrayList3 = ax7Var2.b;
                int i15 = accVar3.d;
                if (i15 == -1) {
                    ax7Var2.r = !ax7Var2.r;
                    arrayList3.clear();
                    if (ax7Var2.r) {
                        arrayList3.add(new xw7(0, 1439));
                    }
                    tob tobVar = (tob) view2;
                    boolean z2 = ax7Var2.r;
                    accVar3.e = z2;
                    tobVar.setChecked(z2);
                    boolean z3 = ax7Var2.r;
                    tobVar.b(xrb.w0(null, z3 ? xrb.f6 : xrb.e6, false), z3);
                    ax7Var2.n.g3.O(true);
                    qg7 qg7Var = ax7Var2.f;
                    if (qg7Var != null) {
                        qg7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || ax7Var2.Y()) {
                        if (ax7Var2.Y()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new xw7(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((xw7) b00.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new xw7(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    qg7 qg7Var2 = ax7Var2.f;
                    if (qg7Var2 != null) {
                        qg7Var2.run();
                    }
                    ax7Var2.n.g3.O(true);
                    break;
                } else if (accVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    xw7 xw7Var = i17 >= 0 ? (xw7) arrayList3.get(i17) : null;
                    final xw7 xw7Var2 = (xw7) arrayList3.get(i);
                    int i18 = i + 1;
                    xw7 xw7Var3 = i18 < arrayList3.size() ? (xw7) arrayList3.get(i18) : null;
                    int i19 = accVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = ax7Var2.getParentActivity();
                        String M0 = xd6.M0(2131752723, null);
                        int i20 = xw7Var2.a;
                        if (xw7Var != null) {
                            i13 = xw7Var.b + 1;
                        }
                        int i21 = xw7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        jj.U(parentActivity, M0, i20, i13, i21, new ngc() { // from class: zw7
                            @Override // ngc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                xw7 xw7Var4 = xw7Var2;
                                View view3 = view2;
                                ax7 ax7Var3 = ax7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean Z = ax7Var3.Z();
                                        int intValue = num.intValue();
                                        xw7Var4.a = intValue;
                                        ((pob) view3).w(xw7.a(intValue), true);
                                        if (Z != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var3 = ax7Var3.f;
                                        if (qg7Var3 != null) {
                                            qg7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean Z2 = ax7Var3.Z();
                                        int intValue2 = num.intValue();
                                        xw7Var4.b = intValue2;
                                        ((pob) view3).w(xw7.a(intValue2), true);
                                        if (Z2 != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var4 = ax7Var3.f;
                                        if (qg7Var4 != null) {
                                            qg7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = ax7Var2.getParentActivity();
                        String M02 = xd6.M0(2131752729, null);
                        int i22 = xw7Var2.b;
                        int i23 = xw7Var2.a + 1;
                        if (xw7Var3 != null) {
                            i14 = xw7Var3.a - 1;
                        }
                        jj.U(parentActivity2, M02, i22, i23, i14, new ngc() { // from class: zw7
                            @Override // ngc
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                xw7 xw7Var4 = xw7Var2;
                                View view3 = view2;
                                ax7 ax7Var3 = ax7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean Z = ax7Var3.Z();
                                        int intValue = num.intValue();
                                        xw7Var4.a = intValue;
                                        ((pob) view3).w(xw7.a(intValue), true);
                                        if (Z != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var3 = ax7Var3.f;
                                        if (qg7Var3 != null) {
                                            qg7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean Z2 = ax7Var3.Z();
                                        int intValue2 = num.intValue();
                                        xw7Var4.b = intValue2;
                                        ((pob) view3).w(xw7.a(intValue2), true);
                                        if (Z2 != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var4 = ax7Var3.f;
                                        if (qg7Var4 != null) {
                                            qg7Var4.run();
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
                            arrayList3.add(new xw7(0, 1439));
                        }
                        ax7Var2.n.g3.O(true);
                        qg7 qg7Var3 = ax7Var2.f;
                        if (qg7Var3 != null) {
                            qg7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ycc
    public final void g() {
        ueb uebVar = (ueb) this.b;
        TextView textView = uebVar.e1;
        boolean a = uebVar.t0.a();
        ImageView imageView = uebVar.d1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // lc1
    public final long get() {
        return ((bj4) this.b).w();
    }

    @Override // xbb
    public final Bitmap h(BitmapFactory.Options options) {
        uq6 uq6Var = (uq6) this.b;
        String str = uq6Var.i;
        if (str == null) {
            str = uq6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // yk4
    public final void j(float f) {
        jp6 jp6Var = (jp6) this.b;
        yic yicVar = jp6Var.f1.b;
        if (yicVar.f != f) {
            yicVar.f = f;
            yicVar.c(false);
        }
        jp6Var.G0(jp6Var.d0);
    }

    @Override // fw4
    public final Object k(Object obj) {
        return Float.valueOf(((yl4) this.b).a / 100.0f);
    }

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                r17 r17Var = (r17) obj;
                if (d07Var.i()) {
                    return gq5.b;
                }
                d07Var.t();
                r17Var.e(d07Var.t, cz6Var);
                x17.W(d07Var, cz6Var, i, new zda(0));
                return gq5.b;
            default:
                return d07Var.o(cz6Var, sq5.u((lv6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // iz9
    public final void p(int i) {
        vs7 vs7Var = (vs7) this.b;
        if (vs7Var.f == null && !vs7Var.h.e()) {
            vs7Var.n.c.c();
        }
        vs7Var.f();
    }

    @Override // fd
    public final void u(id idVar, int i) {
        pq9 pq9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((xs7) obj).run();
                break;
            case 22:
                dt7 dt7Var = ((at7) obj).b;
                SparseArray sparseArray = dt7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    bt7 bt7Var = (bt7) sparseArray.valueAt(i2);
                    TLRPC.Document document = bt7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        nq9 nq9Var = dt7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = bt7Var.e;
                        ArrayList arrayList2 = nq9Var.e;
                        if (document2 != null) {
                            if (!nq9Var.f) {
                                nq9Var.f(true);
                                nq9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((mq9) arrayList2.get(i3)).a == null || ((mq9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (bt7Var.g != null && (pq9Var = (pq9) dt7Var.getMediaDataController().a0.get(bt7Var.g)) != null) {
                        pq9Var.c = true;
                        pq9Var.a();
                        int i4 = pq9Var.a;
                        zc4 H = zc4.H(i4);
                        String str = pq9Var.b;
                        H.b(str, false);
                        qu6.d0(i4).k1(str, null, true);
                    }
                    if (bt7Var == dt7Var.H) {
                        dt7Var.N = null;
                        dt7Var.H = (bt7) dt7Var.b.get(0);
                        dt7Var.I = true;
                    }
                    dt7Var.a.remove(bt7Var);
                    dt7Var.c.remove(bt7Var);
                }
                dt7Var.getMediaDataController().A0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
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
                    dt7Var.getConnectionsManager().sendRequest(saveringtone, new hf2(b2));
                }
                dt7Var.c0();
                dt7Var.h0();
                dt7Var.e.f();
                idVar.dismiss();
                break;
            case 27:
                ((a08) obj).a.j2.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                qia.r = "";
                qia.w = false;
                qia.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof oqb) {
                            vsb.X(((oqb) childAt).getTextView(), xrb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                lq7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            musicPlayerService.a(a77Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // hj
    public final void y(int i, int i2, boolean z) {
        j97 j97Var = (j97) this.b;
        if (z) {
            long j = i;
            if (j97Var.w1 != j) {
                j97Var.w1 = j;
                j97Var.q1.setText(j97.G0(j));
            }
            j97Var.F0(true);
        }
    }

    public /* synthetic */ fp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
