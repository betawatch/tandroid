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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq6 implements ta4, qm4, udb, v17, lv2, n37, k37, NativeLifecycleLock.NativeDisposer, cc9, pj, vm7, so6, oic, jr5, b1a, nd, afc, jd1, xx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq6(uea ueaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = ueaVar;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((eq6) this.b).c0();
    }

    @Override // b1a
    public final bm6 D0() {
        return null;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            musicPlayerService.a(u87Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // vm7
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // lv2
    public final void accept(Object obj) {
        ((ul8) obj).c((uk8) this.b);
    }

    @Override // v17
    public final void b(t07 t07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                t07Var.a(i, (uea) obj);
                break;
            default:
                t07Var.f(i, (fl8) obj);
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final db7 db7Var = (db7) obj;
                if (i >= db7Var.J && i < db7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final u87 u87Var = (u87) db7Var.y.get(i - db7Var.J);
                    final long B0 = u87.B0(u87Var.k);
                    final boolean D = vh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, db7Var.getResourceProvider(), db7Var.getParentActivity());
                    if (u87Var.x4()) {
                        arrayList.add(qf6.M0(D ? 2131747500 : 2131747525, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        a10.s(null, 2131743186, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = pl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ya7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            u87 u87Var2 = u87Var;
                            boolean x4 = u87Var2.x4();
                            e eVar = db7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                eVar.presentFragment(z ? ProfileActivity.Q2(j) : cw1.ga(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", u87Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new cw1(bundle));
                            }
                        }
                    };
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.Q = charSequenceArr;
                    qdVar.R = iArr;
                    qdVar.N = onClickListener;
                    db7Var.showDialog(qdVar);
                    break;
                }
                break;
            default:
                yu7 yu7Var = (yu7) obj;
                if (view instanceof xu7) {
                    xu7 xu7Var = (xu7) view;
                    yu7Var.c0(xu7Var.e);
                    xu7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // so6
    public final Object d(Object obj, Object obj2) {
        return jze.b((List) ((Collection) obj2), new oo6(((in7) this.b).f, obj));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // k37
    public final void e(ul8 ul8Var, u07 u07Var) {
        ((lv2) this.b).accept(ul8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                kgb kgbVar = (kgb) obj3;
                cec cecVar = (cec) obj;
                int i2 = cecVar.d;
                wdb wdbVar = (wdb) cecVar.H;
                kgbVar.d(false, true);
                ohb ohbVar = kgbVar.P;
                if (wdbVar != ohbVar.L1 && !ohbVar.Y1) {
                    ohbVar.e1.setSelected(i2);
                    ohbVar.Y1 = true;
                    oi7 oi7Var = new oi7((Object) ohbVar, i2, (byte) 23);
                    sgb sgbVar = ohbVar.w1;
                    wdb wdbVar2 = ohbVar.L1;
                    if (sgbVar != null && wdbVar2 != null) {
                        if (sgbVar.t0()) {
                            wdbVar2.f();
                            Utilities.g.b(new mba(ohbVar, sgbVar, wdbVar2.i0, wdbVar2.j0, wdbVar2, sgbVar.I0.getPainting().E, sgbVar.t0(), oi7Var, (byte) 2));
                            break;
                        } else {
                            oi7Var.run();
                            break;
                        }
                    } else {
                        oi7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                ty7 ty7Var = (ty7) obj3;
                cec cecVar2 = (cec) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = cecVar2.d;
                if (i3 == -1) {
                    boolean z = !ty7Var.d;
                    ty7Var.d = z;
                    ((uqb) view).setChecked(z);
                    ty7Var.a.g3.O(true);
                    ty7Var.a0(true);
                    break;
                } else if (i3 == -2) {
                    syb sybVar = new syb(null);
                    sybVar.n = ty7Var.n;
                    sybVar.c = new v65(ty7Var, view, (byte) 15);
                    ty7Var.presentFragment(sybVar);
                    break;
                } else if (cecVar2.a == 5 && i3 >= 0 && i3 < ty7Var.f.length) {
                    if (!qf6.a0 ? floatValue < view.getMeasuredWidth() - pl.M(76.0f) : floatValue > pl.M(76.0f)) {
                        int i4 = (cecVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < ty7Var.f[i4].size(); i6++) {
                            if (((sy7) ty7Var.f[i4].get(i6)).b > i5) {
                                i5 = ((sy7) ty7Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (cecVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < ty7Var.f[i7].size(); i9++) {
                            if (((sy7) ty7Var.f[i7].get(i9)).a < i8) {
                                i8 = ((sy7) ty7Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = cecVar2.m;
                        ArrayList arrayList = ty7Var.f[cecVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = ty7Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        vy7 vy7Var = new vy7(charSequence, arrayList, max, i10, 28 - i11);
                        vy7Var.f = new pf7(ty7Var, (byte) 20);
                        vy7Var.h = new sp7(ty7Var, cecVar2, (byte) 17);
                        ty7Var.presentFragment(vy7Var);
                        break;
                    } else {
                        if (ty7Var.f[cecVar2.d].isEmpty()) {
                            ((qt7) view).setChecked(true);
                            ty7Var.f[cecVar2.d].add(new sy7(0, 1439));
                            ty7Var.Z(cecVar2.d);
                        } else {
                            ty7Var.f[cecVar2.d].clear();
                            ((qt7) view).setChecked(false);
                        }
                        ((qt7) view).setValue(ty7.d0(ty7Var.f[cecVar2.d]));
                        ty7Var.a0(true);
                        break;
                    }
                }
                break;
            default:
                final vy7 vy7Var2 = (vy7) obj3;
                cec cecVar3 = (cec) obj;
                final View view2 = (View) obj2;
                int i13 = vy7Var2.c;
                int i14 = vy7Var2.d;
                ArrayList arrayList3 = vy7Var2.b;
                int i15 = cecVar3.d;
                if (i15 == -1) {
                    vy7Var2.r = !vy7Var2.r;
                    arrayList3.clear();
                    if (vy7Var2.r) {
                        arrayList3.add(new sy7(0, 1439));
                    }
                    uqb uqbVar = (uqb) view2;
                    boolean z2 = vy7Var2.r;
                    cecVar3.e = z2;
                    uqbVar.setChecked(z2);
                    boolean z3 = vy7Var2.r;
                    uqbVar.b(wtb.w0(null, z3 ? wtb.f6 : wtb.e6, false), z3);
                    vy7Var2.n.g3.O(true);
                    pf7 pf7Var = vy7Var2.f;
                    if (pf7Var != null) {
                        pf7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || vy7Var2.Z()) {
                        if (vy7Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new sy7(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((sy7) a10.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new sy7(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    pf7 pf7Var2 = vy7Var2.f;
                    if (pf7Var2 != null) {
                        pf7Var2.run();
                    }
                    vy7Var2.n.g3.O(true);
                    break;
                } else if (cecVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    sy7 sy7Var = i17 >= 0 ? (sy7) arrayList3.get(i17) : null;
                    final sy7 sy7Var2 = (sy7) arrayList3.get(i);
                    int i18 = i + 1;
                    sy7 sy7Var3 = i18 < arrayList3.size() ? (sy7) arrayList3.get(i18) : null;
                    int i19 = cecVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = vy7Var2.getParentActivity();
                        String M0 = qf6.M0(2131752723, null);
                        int i20 = sy7Var2.a;
                        if (sy7Var != null) {
                            i13 = sy7Var.b + 1;
                        }
                        int i21 = sy7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        rj.U(parentActivity, M0, i20, i13, i21, new qic() { // from class: uy7
                            @Override // qic
                            public final void a(Object obj4) {
                                byte b3 = objArr2;
                                sy7 sy7Var4 = sy7Var2;
                                View view3 = view2;
                                vy7 vy7Var3 = vy7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean a0 = vy7Var3.a0();
                                        int intValue = num.intValue();
                                        sy7Var4.a = intValue;
                                        ((qqb) view3).w(sy7.a(intValue), true);
                                        if (a0 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        pf7 pf7Var3 = vy7Var3.f;
                                        if (pf7Var3 != null) {
                                            pf7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = vy7Var3.a0();
                                        int intValue2 = num.intValue();
                                        sy7Var4.b = intValue2;
                                        ((qqb) view3).w(sy7.a(intValue2), true);
                                        if (a02 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        pf7 pf7Var4 = vy7Var3.f;
                                        if (pf7Var4 != null) {
                                            pf7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = vy7Var2.getParentActivity();
                        String M02 = qf6.M0(2131752729, null);
                        int i22 = sy7Var2.b;
                        int i23 = sy7Var2.a + 1;
                        if (sy7Var3 != null) {
                            i14 = sy7Var3.a - 1;
                        }
                        rj.U(parentActivity2, M02, i22, i23, i14, new qic() { // from class: uy7
                            @Override // qic
                            public final void a(Object obj4) {
                                byte b3 = b2;
                                sy7 sy7Var4 = sy7Var2;
                                View view3 = view2;
                                vy7 vy7Var3 = vy7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean a0 = vy7Var3.a0();
                                        int intValue = num.intValue();
                                        sy7Var4.a = intValue;
                                        ((qqb) view3).w(sy7.a(intValue), true);
                                        if (a0 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        pf7 pf7Var3 = vy7Var3.f;
                                        if (pf7Var3 != null) {
                                            pf7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = vy7Var3.a0();
                                        int intValue2 = num.intValue();
                                        sy7Var4.b = intValue2;
                                        ((qqb) view3).w(sy7.a(intValue2), true);
                                        if (a02 != vy7Var3.a0()) {
                                            vy7Var3.n.g3.O(true);
                                        }
                                        pf7 pf7Var4 = vy7Var3.f;
                                        if (pf7Var4 != null) {
                                            pf7Var4.run();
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
                            arrayList3.add(new sy7(0, 1439));
                        }
                        vy7Var2.n.g3.O(true);
                        pf7 pf7Var3 = vy7Var2.f;
                        if (pf7Var3 != null) {
                            pf7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // qm4
    public final void g(float f) {
        br6 br6Var = (br6) this.b;
        blc blcVar = br6Var.f1.b;
        if (blcVar.f != f) {
            blcVar.f = f;
            blcVar.c(false);
        }
        br6Var.G0(br6Var.d0);
    }

    @Override // jd1
    public final long get() {
        return ((do4) this.b).r();
    }

    @Override // udb
    public final Bitmap h(BitmapFactory.Options options) {
        ms6 ms6Var = (ms6) this.b;
        String str = ms6Var.i;
        if (str == null) {
            str = ms6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // afc
    public final void i() {
        sgb sgbVar = (sgb) this.b;
        TextView textView = sgbVar.i1;
        boolean a = sgbVar.x0.a();
        ImageView imageView = sgbVar.h1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // xx4
    public final Object j(Object obj) {
        return Float.valueOf(((qn4) this.b).a / 100.0f);
    }

    @Override // n37
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                k37 k37Var = (k37) obj;
                if (w17Var.i()) {
                    return yr5.b;
                }
                w17Var.t();
                k37Var.e(w17Var.t, u07Var);
                q37.W(w17Var, u07Var, i, new tfa(0));
                return yr5.b;
            default:
                return w17Var.o(u07Var, ks5.u((dx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        js9 js9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((su7) obj).run();
                break;
            case 22:
                yu7 yu7Var = ((vu7) obj).b;
                SparseArray sparseArray = yu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    wu7 wu7Var = (wu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = wu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        hs9 hs9Var = yu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = wu7Var.e;
                        ArrayList arrayList2 = hs9Var.e;
                        if (document2 != null) {
                            if (!hs9Var.f) {
                                hs9Var.f(true);
                                hs9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((gs9) arrayList2.get(i3)).a == null || ((gs9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (wu7Var.g != null && (js9Var = (js9) yu7Var.getMediaDataController().a0.get(wu7Var.g)) != null) {
                        js9Var.c = true;
                        js9Var.a();
                        int i4 = js9Var.a;
                        qe4 H = qe4.H(i4);
                        String str = js9Var.b;
                        H.b(str, false);
                        iw6.d0(i4).k1(str, null, true);
                    }
                    if (wu7Var == yu7Var.H) {
                        yu7Var.N = null;
                        yu7Var.H = (wu7) yu7Var.b.get(0);
                        yu7Var.I = true;
                    }
                    yu7Var.a.remove(wu7Var);
                    yu7Var.c.remove(wu7Var);
                }
                yu7Var.getMediaDataController().A0.h();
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
                    yu7Var.getConnectionsManager().sendRequest(saveringtone, new og2(b2));
                }
                yu7Var.d0();
                yu7Var.i0();
                yu7Var.e.f();
                qdVar.dismiss();
                break;
            case 27:
                ((v18) obj).a.n2.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                mka.q = "";
                mka.v = false;
                mka.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof osb) {
                            uub.X(((osb) childAt).getTextView(), wtb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                es7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // b1a
    public final void o(int i) {
        qu7 qu7Var = (qu7) this.b;
        if (qu7Var.f == null && !qu7Var.h.e()) {
            qu7Var.n.c.c();
        }
        qu7Var.f();
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        eb7 eb7Var = (eb7) this.b;
        if (z) {
            long j = i;
            if (eb7Var.s1 != j) {
                eb7Var.s1 = j;
                eb7Var.m1.setText(eb7.A0(j));
            }
            eb7Var.z0(true);
        }
    }

    public /* synthetic */ bq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }
}
