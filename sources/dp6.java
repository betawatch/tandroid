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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp6 implements ab4, fn4, ngb, p37, uv2, h57, e57, NativeLifecycleLock.NativeDisposer, xe9, bk, to7, pq6, elc, bt5, o3a, vd, qhc, td1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp6(hha hhaVar) {
        this.a = (byte) 4;
        Bundle bundle = Bundle.EMPTY;
        this.b = hhaVar;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        ad7 ad7Var = (ad7) this.b;
        if (z) {
            long j = i;
            if (ad7Var.s1 != j) {
                ad7Var.s1 = j;
                ad7Var.m1.setText(ad7.A0(j));
            }
            ad7Var.z0(true);
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override // o3a
    public final boolean D1(int i) {
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        return null;
    }

    @Override // o3a
    public final wn6 Z0() {
        return null;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            musicPlayerService.a(pa7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // uv2
    public final void accept(Object obj) {
        ((po8) obj).c((pn8) this.b);
    }

    @Override // to7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // pq6
    public final Object c(Object obj, Object obj2) {
        return z1f.b((List) ((Collection) obj2), new lq6(((gp7) this.b).f, obj));
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                final zc7 zc7Var = (zc7) obj;
                if (i >= zc7Var.J && i < zc7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final pa7 pa7Var = (pa7) zc7Var.y.get(i - zc7Var.J);
                    final long B0 = pa7.B0(pa7Var.k);
                    final boolean D = gi3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zc7Var.getResourceProvider(), zc7Var.getParentActivity());
                    if (pa7Var.x4()) {
                        arrayList.add(kh6.M0(D ? 2131747452 : 2131747477, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        k10.s(null, 2131743135, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = bm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: uc7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            pa7 pa7Var2 = pa7Var;
                            boolean x4 = pa7Var2.x4();
                            e eVar = zc7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                eVar.presentFragment(z ? ProfileActivity.a3(j) : kw1.ga(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", pa7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new kw1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    zc7Var.showDialog(deVar);
                    break;
                }
                break;
            default:
                ux7 ux7Var = (ux7) obj;
                if (view instanceof tx7) {
                    tx7 tx7Var = (tx7) view;
                    ux7Var.c0(tx7Var.e);
                    tx7Var.performHapticFeedback(0);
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
            case 10:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // p37
    public final void e(o27 o27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                Bundle bundle = Bundle.EMPTY;
                o27Var.a(i, (hha) obj);
                break;
            default:
                o27Var.f(i, (ao8) obj);
                break;
        }
    }

    @Override // e57
    public final void f(po8 po8Var, p27 p27Var) {
        ((uv2) this.b).accept(po8Var);
    }

    @Override // fn4
    public final void g(float f) {
        xs6 xs6Var = (xs6) this.b;
        snc sncVar = xs6Var.f1.b;
        if (sncVar.f != f) {
            sncVar.f = f;
            sncVar.c(false);
        }
        xs6Var.G0(xs6Var.d0);
    }

    @Override // td1
    public final long get() {
        return ((so4) this.b).A();
    }

    @Override // qhc
    public final void h() {
        kjb kjbVar = (kjb) this.b;
        TextView textView = kjbVar.O0;
        boolean a = kjbVar.d0.a();
        ImageView imageView = kjbVar.N0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                cjb cjbVar = (cjb) obj3;
                sgc sgcVar = (sgc) obj;
                int i2 = sgcVar.d;
                pgb pgbVar = (pgb) sgcVar.H;
                cjbVar.d(false, true);
                gkb gkbVar = cjbVar.P;
                if (pgbVar != gkbVar.L1 && !gkbVar.Y1) {
                    gkbVar.e1.setSelected(i2);
                    gkbVar.Y1 = true;
                    xh7 xh7Var = new xh7((Object) gkbVar, i2, (byte) 27);
                    kjb kjbVar = gkbVar.w1;
                    pgb pgbVar2 = gkbVar.L1;
                    if (kjbVar != null && pgbVar2 != null) {
                        if (kjbVar.l0()) {
                            pgbVar2.f();
                            Utilities.g.b(new zda(gkbVar, kjbVar, pgbVar2.i0, pgbVar2.j0, pgbVar2, kjbVar.o0.getPainting().E, kjbVar.l0(), xh7Var, (byte) 2));
                            break;
                        } else {
                            xh7Var.run();
                            break;
                        }
                    } else {
                        xh7Var.run();
                        break;
                    }
                }
                break;
            case 24:
                n18 n18Var = (n18) obj3;
                sgc sgcVar2 = (sgc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = sgcVar2.d;
                if (i3 == -1) {
                    boolean z = !n18Var.d;
                    n18Var.d = z;
                    ((ktb) view).setChecked(z);
                    n18Var.a.h3.O(true);
                    n18Var.a0(true);
                    break;
                } else if (i3 == -2) {
                    k1c k1cVar = new k1c(null);
                    k1cVar.n = n18Var.n;
                    k1cVar.c = new u75(n18Var, view, (byte) 16);
                    n18Var.presentFragment(k1cVar);
                    break;
                } else if (sgcVar2.a == 5 && i3 >= 0 && i3 < n18Var.f.length) {
                    if (!kh6.a0 ? floatValue < view.getMeasuredWidth() - bm.M(76.0f) : floatValue > bm.M(76.0f)) {
                        int i4 = (sgcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < n18Var.f[i4].size(); i6++) {
                            if (((m18) n18Var.f[i4].get(i6)).b > i5) {
                                i5 = ((m18) n18Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (sgcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < n18Var.f[i7].size(); i9++) {
                            if (((m18) n18Var.f[i7].get(i9)).a < i8) {
                                i8 = ((m18) n18Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = sgcVar2.m;
                        ArrayList arrayList = n18Var.f[sgcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = n18Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        p18 p18Var = new p18(charSequence, arrayList, max, i10, 28 - i11);
                        byte b3 = 29;
                        p18Var.f = new o97(n18Var, b3);
                        p18Var.h = new sk7(n18Var, sgcVar2, b3);
                        n18Var.presentFragment(p18Var);
                        break;
                    } else {
                        if (n18Var.f[sgcVar2.d].isEmpty()) {
                            ((ow7) view).setChecked(true);
                            n18Var.f[sgcVar2.d].add(new m18(0, 1439));
                            n18Var.Z(sgcVar2.d);
                        } else {
                            n18Var.f[sgcVar2.d].clear();
                            ((ow7) view).setChecked(false);
                        }
                        ((ow7) view).setValue(n18.d0(n18Var.f[sgcVar2.d]));
                        n18Var.a0(true);
                        break;
                    }
                }
                break;
            default:
                final p18 p18Var2 = (p18) obj3;
                sgc sgcVar3 = (sgc) obj;
                final View view2 = (View) obj2;
                int i13 = p18Var2.c;
                int i14 = p18Var2.d;
                ArrayList arrayList3 = p18Var2.b;
                int i15 = sgcVar3.d;
                if (i15 == -1) {
                    p18Var2.r = !p18Var2.r;
                    arrayList3.clear();
                    if (p18Var2.r) {
                        arrayList3.add(new m18(0, 1439));
                    }
                    ktb ktbVar = (ktb) view2;
                    boolean z2 = p18Var2.r;
                    sgcVar3.e = z2;
                    ktbVar.setChecked(z2);
                    boolean z3 = p18Var2.r;
                    ktbVar.b(nwb.x0(null, z3 ? nwb.f6 : nwb.e6, false), z3);
                    p18Var2.n.h3.O(true);
                    o97 o97Var = p18Var2.f;
                    if (o97Var != null) {
                        o97Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || p18Var2.Z()) {
                        if (p18Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new m18(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((m18) k10.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new m18(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    o97 o97Var2 = p18Var2.f;
                    if (o97Var2 != null) {
                        o97Var2.run();
                    }
                    p18Var2.n.h3.O(true);
                    break;
                } else if (sgcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    m18 m18Var = i17 >= 0 ? (m18) arrayList3.get(i17) : null;
                    final m18 m18Var2 = (m18) arrayList3.get(i);
                    int i18 = i + 1;
                    m18 m18Var3 = i18 < arrayList3.size() ? (m18) arrayList3.get(i18) : null;
                    int i19 = sgcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = p18Var2.getParentActivity();
                        String M0 = kh6.M0(2131752724, null);
                        int i20 = m18Var2.a;
                        if (m18Var != null) {
                            i13 = m18Var.b + 1;
                        }
                        int i21 = m18Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        dk.U(parentActivity, M0, i20, i13, i21, new glc() { // from class: o18
                            @Override // glc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                m18 m18Var4 = m18Var2;
                                View view3 = view2;
                                p18 p18Var3 = p18Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = p18Var3.a0();
                                        int intValue = num.intValue();
                                        m18Var4.a = intValue;
                                        ((gtb) view3).w(m18.a(intValue), true);
                                        if (a0 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var3 = p18Var3.f;
                                        if (o97Var3 != null) {
                                            o97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = p18Var3.a0();
                                        int intValue2 = num.intValue();
                                        m18Var4.b = intValue2;
                                        ((gtb) view3).w(m18.a(intValue2), true);
                                        if (a02 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var4 = p18Var3.f;
                                        if (o97Var4 != null) {
                                            o97Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = p18Var2.getParentActivity();
                        String M02 = kh6.M0(2131752730, null);
                        int i22 = m18Var2.b;
                        int i23 = m18Var2.a + 1;
                        if (m18Var3 != null) {
                            i14 = m18Var3.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i14, new glc() { // from class: o18
                            @Override // glc
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                m18 m18Var4 = m18Var2;
                                View view3 = view2;
                                p18 p18Var3 = p18Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = p18Var3.a0();
                                        int intValue = num.intValue();
                                        m18Var4.a = intValue;
                                        ((gtb) view3).w(m18.a(intValue), true);
                                        if (a0 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var3 = p18Var3.f;
                                        if (o97Var3 != null) {
                                            o97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = p18Var3.a0();
                                        int intValue2 = num.intValue();
                                        m18Var4.b = intValue2;
                                        ((gtb) view3).w(m18.a(intValue2), true);
                                        if (a02 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var4 = p18Var3.f;
                                        if (o97Var4 != null) {
                                            o97Var4.run();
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
                            arrayList3.add(new m18(0, 1439));
                        }
                        p18Var2.n.h3.O(true);
                        o97 o97Var3 = p18Var2.f;
                        if (o97Var3 != null) {
                            o97Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ngb
    public final Bitmap j(BitmapFactory.Options options) {
        hu6 hu6Var = (hu6) this.b;
        String str = hu6Var.i;
        if (str == null) {
            str = hu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        vu9 vu9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((ox7) obj).run();
                break;
            case 23:
                ux7 ux7Var = ((rx7) obj).b;
                SparseArray sparseArray = ux7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    sx7 sx7Var = (sx7) sparseArray.valueAt(i2);
                    TLRPC.Document document = sx7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        tu9 tu9Var = ux7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = sx7Var.e;
                        ArrayList arrayList2 = tu9Var.e;
                        if (document2 != null) {
                            if (!tu9Var.f) {
                                tu9Var.f(true);
                                tu9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((su9) arrayList2.get(i3)).a == null || ((su9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (sx7Var.g != null && (vu9Var = (vu9) ux7Var.getMediaDataController().a0.get(sx7Var.g)) != null) {
                        vu9Var.c = true;
                        vu9Var.a();
                        int i4 = vu9Var.a;
                        hf4 H = hf4.H(i4);
                        String str = vu9Var.b;
                        H.b(str, false);
                        dy6.d0(i4).k1(str, null, true);
                    }
                    if (sx7Var == ux7Var.H) {
                        ux7Var.N = null;
                        ux7Var.H = (sx7) ux7Var.b.get(0);
                        ux7Var.I = true;
                    }
                    ux7Var.a.remove(sx7Var);
                    ux7Var.c.remove(sx7Var);
                }
                ux7Var.getMediaDataController().A0.h();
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
                    ux7Var.getConnectionsManager().sendRequest(saveringtone, new wg2(b2));
                }
                ux7Var.d0();
                ux7Var.i0();
                ux7Var.e.f();
                deVar.dismiss();
                break;
            case 28:
                ((q48) obj).a.T1.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                bna.r = "";
                bna.w = false;
                bna.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof evb) {
                            lxb.X(((evb) childAt).getTextView(), nwb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                dv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                e57 e57Var = (e57) obj;
                if (q37Var.i()) {
                    return qt5.b;
                }
                q37Var.t();
                e57Var.f(q37Var.t, p27Var);
                k57.W(q37Var, p27Var, i, new gia(0));
                return qt5.b;
            default:
                return q37Var.o(p27Var, cu5.u((yy6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // o3a
    public final void p(int i) {
        mx7 mx7Var = (mx7) this.b;
        if (mx7Var.f == null && !mx7Var.h.e()) {
            mx7Var.n.c.c();
        }
        mx7Var.f();
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fp6 fp6Var = (fp6) obj;
                fp6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
                fp6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
                break;
            default:
                ((as6) obj).c0();
                break;
        }
    }

    public /* synthetic */ dp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
