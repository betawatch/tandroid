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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp6 implements za4, en4, igb, d37, sv2, v47, s47, NativeLifecycleLock.NativeDisposer, oe9, ak, go7, oq6, vkc, at5, f3a, ud, fhc, td1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp6(zga zgaVar) {
        this.a = (byte) 4;
        Bundle bundle = Bundle.EMPTY;
        this.b = zgaVar;
    }

    @Override // f3a
    public final boolean A1(int i) {
        return true;
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // za4
    public final void I(float f, int i) {
        byte b = this.a;
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            musicPlayerService.a(ca7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // sv2
    public final void accept(Object obj) {
        ((fo8) obj).c((fn8) this.b);
    }

    @Override // go7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // oq6
    public final Object c(Object obj, Object obj2) {
        return q1f.b((List) ((Collection) obj2), new kq6(((to7) this.b).f, obj));
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                final nc7 nc7Var = (nc7) obj;
                if (i >= nc7Var.J && i < nc7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final ca7 ca7Var = (ca7) nc7Var.y.get(i - nc7Var.J);
                    final long B0 = ca7.B0(ca7Var.k);
                    final boolean D = fi3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nc7Var.getResourceProvider(), nc7Var.getParentActivity());
                    if (ca7Var.x4()) {
                        arrayList.add(jh6.M0(D ? 2131747444 : 2131747469, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        j10.s(null, 2131743121, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = am.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: hc7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ca7 ca7Var2 = ca7Var;
                            boolean x4 = ca7Var2.x4();
                            e eVar = nc7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                eVar.presentFragment(z ? ProfileActivity.b3(j) : hw1.ha(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", ca7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new hw1(bundle));
                            }
                        }
                    };
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.Q = charSequenceArr;
                    ceVar.R = iArr;
                    ceVar.N = onClickListener;
                    nc7Var.showDialog(ceVar);
                    break;
                }
                break;
            default:
                hx7 hx7Var = (hx7) obj;
                if (view instanceof gx7) {
                    gx7 gx7Var = (gx7) view;
                    hx7Var.d0(gx7Var.e);
                    gx7Var.performHapticFeedback(0);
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

    @Override // d37
    public final void e(c27 c27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                Bundle bundle = Bundle.EMPTY;
                c27Var.a(i, (zga) obj);
                break;
            default:
                c27Var.f(i, (qn8) obj);
                break;
        }
    }

    @Override // s47
    public final void f(fo8 fo8Var, d27 d27Var) {
        ((sv2) this.b).accept(fo8Var);
    }

    @Override // en4
    public final void g(float f) {
        ws6 ws6Var = (ws6) this.b;
        hnc hncVar = ws6Var.f1.b;
        if (hncVar.f != f) {
            hncVar.f = f;
            hncVar.c(false);
        }
        ws6Var.G0(ws6Var.d0);
    }

    @Override // td1
    public final long get() {
        return ((fj4) this.b).D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        byte b2 = 27;
        final byte b3 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                xib xibVar = (xib) obj3;
                ggc ggcVar = (ggc) obj;
                int i2 = ggcVar.d;
                kgb kgbVar = (kgb) ggcVar.H;
                xibVar.d(false, true);
                bkb bkbVar = xibVar.P;
                if (kgbVar != bkbVar.L1 && !bkbVar.Y1) {
                    bkbVar.e1.setSelected(i2);
                    bkbVar.Y1 = true;
                    jh7 jh7Var = new jh7(bkbVar, i2, b2);
                    fjb fjbVar = bkbVar.w1;
                    kgb kgbVar2 = bkbVar.L1;
                    if (fjbVar != null && kgbVar2 != null) {
                        if (fjbVar.l0()) {
                            kgbVar2.f();
                            Utilities.g.b(new sda(bkbVar, fjbVar, kgbVar2.i0, kgbVar2.j0, kgbVar2, fjbVar.o0.getPainting().E, fjbVar.l0(), jh7Var, (byte) 2));
                            break;
                        } else {
                            jh7Var.run();
                            break;
                        }
                    } else {
                        jh7Var.run();
                        break;
                    }
                }
                break;
            case 24:
                c18 c18Var = (c18) obj3;
                ggc ggcVar2 = (ggc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = ggcVar2.d;
                if (i3 == -1) {
                    boolean z = !c18Var.d;
                    c18Var.d = z;
                    ((ftb) view).setChecked(z);
                    c18Var.a.h3.O(true);
                    c18Var.b0(true);
                    break;
                } else if (i3 == -2) {
                    e1c e1cVar = new e1c(null);
                    e1cVar.n = c18Var.n;
                    e1cVar.c = new t75(c18Var, view, (byte) 17);
                    c18Var.presentFragment(e1cVar);
                    break;
                } else if (ggcVar2.a == 5 && i3 >= 0 && i3 < c18Var.f.length) {
                    if (!jh6.a0 ? floatValue < view.getMeasuredWidth() - am.M(76.0f) : floatValue > am.M(76.0f)) {
                        int i4 = (ggcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < c18Var.f[i4].size(); i6++) {
                            if (((b18) c18Var.f[i4].get(i6)).b > i5) {
                                i5 = ((b18) c18Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (ggcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < c18Var.f[i7].size(); i9++) {
                            if (((b18) c18Var.f[i7].get(i9)).a < i8) {
                                i8 = ((b18) c18Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = ggcVar2.m;
                        ArrayList arrayList = c18Var.f[ggcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = c18Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        e18 e18Var = new e18(charSequence, arrayList, max, i10, 28 - i11);
                        e18Var.f = new qa7(c18Var, b2);
                        e18Var.h = new fk7(c18Var, ggcVar2, (byte) 29);
                        c18Var.presentFragment(e18Var);
                        break;
                    } else {
                        if (c18Var.f[ggcVar2.d].isEmpty()) {
                            ((cw7) view).setChecked(true);
                            c18Var.f[ggcVar2.d].add(new b18(0, 1439));
                            c18Var.a0(ggcVar2.d);
                        } else {
                            c18Var.f[ggcVar2.d].clear();
                            ((cw7) view).setChecked(false);
                        }
                        ((cw7) view).setValue(c18.e0(c18Var.f[ggcVar2.d]));
                        c18Var.b0(true);
                        break;
                    }
                }
                break;
            default:
                final e18 e18Var2 = (e18) obj3;
                ggc ggcVar3 = (ggc) obj;
                final View view2 = (View) obj2;
                int i13 = e18Var2.c;
                int i14 = e18Var2.d;
                ArrayList arrayList3 = e18Var2.b;
                int i15 = ggcVar3.d;
                if (i15 == -1) {
                    e18Var2.r = !e18Var2.r;
                    arrayList3.clear();
                    if (e18Var2.r) {
                        arrayList3.add(new b18(0, 1439));
                    }
                    ftb ftbVar = (ftb) view2;
                    boolean z2 = e18Var2.r;
                    ggcVar3.e = z2;
                    ftbVar.setChecked(z2);
                    boolean z3 = e18Var2.r;
                    ftbVar.b(jwb.x0(null, z3 ? jwb.f6 : jwb.e6, false), z3);
                    e18Var2.n.h3.O(true);
                    qa7 qa7Var = e18Var2.f;
                    if (qa7Var != null) {
                        qa7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || e18Var2.a0()) {
                        if (e18Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new b18(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((b18) j10.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new b18(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    qa7 qa7Var2 = e18Var2.f;
                    if (qa7Var2 != null) {
                        qa7Var2.run();
                    }
                    e18Var2.n.h3.O(true);
                    break;
                } else if (ggcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    b18 b18Var = i17 >= 0 ? (b18) arrayList3.get(i17) : null;
                    final b18 b18Var2 = (b18) arrayList3.get(i);
                    int i18 = i + 1;
                    b18 b18Var3 = i18 < arrayList3.size() ? (b18) arrayList3.get(i18) : null;
                    int i19 = ggcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = e18Var2.getParentActivity();
                        String M0 = jh6.M0(2131752725, null);
                        int i20 = b18Var2.a;
                        if (b18Var != null) {
                            i13 = b18Var.b + 1;
                        }
                        int i21 = b18Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        ck.U(parentActivity, M0, i20, i13, i21, new xkc() { // from class: d18
                            @Override // xkc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                b18 b18Var4 = b18Var2;
                                View view3 = view2;
                                e18 e18Var3 = e18Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = e18Var3.b0();
                                        int intValue = num.intValue();
                                        b18Var4.a = intValue;
                                        ((btb) view3).w(b18.a(intValue), true);
                                        if (b0 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var3 = e18Var3.f;
                                        if (qa7Var3 != null) {
                                            qa7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = e18Var3.b0();
                                        int intValue2 = num.intValue();
                                        b18Var4.b = intValue2;
                                        ((btb) view3).w(b18.a(intValue2), true);
                                        if (b02 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var4 = e18Var3.f;
                                        if (qa7Var4 != null) {
                                            qa7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = e18Var2.getParentActivity();
                        String M02 = jh6.M0(2131752731, null);
                        int i22 = b18Var2.b;
                        int i23 = b18Var2.a + 1;
                        if (b18Var3 != null) {
                            i14 = b18Var3.a - 1;
                        }
                        ck.U(parentActivity2, M02, i22, i23, i14, new xkc() { // from class: d18
                            @Override // xkc
                            public final void a(Object obj4) {
                                byte b4 = b3;
                                b18 b18Var4 = b18Var2;
                                View view3 = view2;
                                e18 e18Var3 = e18Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = e18Var3.b0();
                                        int intValue = num.intValue();
                                        b18Var4.a = intValue;
                                        ((btb) view3).w(b18.a(intValue), true);
                                        if (b0 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var3 = e18Var3.f;
                                        if (qa7Var3 != null) {
                                            qa7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = e18Var3.b0();
                                        int intValue2 = num.intValue();
                                        b18Var4.b = intValue2;
                                        ((btb) view3).w(b18.a(intValue2), true);
                                        if (b02 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var4 = e18Var3.f;
                                        if (qa7Var4 != null) {
                                            qa7Var4.run();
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
                            arrayList3.add(new b18(0, 1439));
                        }
                        e18Var2.n.h3.O(true);
                        qa7 qa7Var3 = e18Var2.f;
                        if (qa7Var3 != null) {
                            qa7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // fhc
    public final void j() {
        fjb fjbVar = (fjb) this.b;
        TextView textView = fjbVar.O0;
        boolean a = fjbVar.d0.a();
        ImageView imageView = fjbVar.N0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // igb
    public final Bitmap k(BitmapFactory.Options options) {
        vt6 vt6Var = (vt6) this.b;
        String str = vt6Var.i;
        if (str == null) {
            str = vt6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // v47
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                s47 s47Var = (s47) obj;
                if (e37Var.i()) {
                    return pt5.b;
                }
                e37Var.t();
                s47Var.f(e37Var.t, d27Var);
                y47.W(e37Var, d27Var, i, new yha(0));
                return pt5.b;
            default:
                return e37Var.o(d27Var, bu5.u((my6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // f3a
    public final void o(int i) {
        zw7 zw7Var = (zw7) this.b;
        if (zw7Var.f == null && !zw7Var.h.e()) {
            zw7Var.n.c.c();
        }
        zw7Var.f();
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        mu9 mu9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((bx7) obj).run();
                break;
            case 23:
                hx7 hx7Var = ((ex7) obj).b;
                SparseArray sparseArray = hx7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    fx7 fx7Var = (fx7) sparseArray.valueAt(i2);
                    TLRPC.Document document = fx7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        ku9 ku9Var = hx7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = fx7Var.e;
                        ArrayList arrayList2 = ku9Var.e;
                        if (document2 != null) {
                            if (!ku9Var.f) {
                                ku9Var.f(true);
                                ku9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((ju9) arrayList2.get(i3)).a == null || ((ju9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (fx7Var.g != null && (mu9Var = (mu9) hx7Var.getMediaDataController().a0.get(fx7Var.g)) != null) {
                        mu9Var.c = true;
                        mu9Var.a();
                        int i4 = mu9Var.a;
                        gf4 H = gf4.H(i4);
                        String str = mu9Var.b;
                        H.b(str, false);
                        rx6.d0(i4).k1(str, null, true);
                    }
                    if (fx7Var == hx7Var.H) {
                        hx7Var.N = null;
                        hx7Var.H = (fx7) hx7Var.b.get(0);
                        hx7Var.I = true;
                    }
                    hx7Var.a.remove(fx7Var);
                    hx7Var.c.remove(fx7Var);
                }
                hx7Var.getMediaDataController().A0.h();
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
                    hx7Var.getConnectionsManager().sendRequest(saveringtone, new vg2(b2));
                }
                hx7Var.e0();
                hx7Var.j0();
                hx7Var.e.f();
                ceVar.dismiss();
                break;
            case 28:
                ((e48) obj).a.T1.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                uma.r = "";
                uma.w = false;
                uma.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof avb) {
                            hxb.X(((avb) childAt).getTextView(), jwb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ru7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ep6 ep6Var = (ep6) obj;
                ep6Var.setScaleX(am.U1(1.0f, 1.019f, f));
                ep6Var.setScaleY(am.U1(1.0f, 1.019f, f));
                break;
            default:
                ((zr6) obj).d0();
                break;
        }
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        oc7 oc7Var = (oc7) this.b;
        if (z) {
            long j = i;
            if (oc7Var.s1 != j) {
                oc7Var.s1 = j;
                oc7Var.m1.setText(oc7.A0(j));
            }
            oc7Var.z0(true);
        }
    }

    public /* synthetic */ cp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void h(float f, int i) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
