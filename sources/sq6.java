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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq6 implements wa4, bn4, sfb, l27, ov2, d47, a47, NativeLifecycleLock.NativeDisposer, sd9, vj, mn7, ip6, kkc, xr5, t2a, td, wgc, od1, ly4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq6(mga mgaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = mgaVar;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
        vb7 vb7Var = (vb7) this.b;
        if (z) {
            long j = i;
            if (vb7Var.s1 != j) {
                vb7Var.s1 = j;
                vb7Var.m1.setText(vb7.A0(j));
            }
            vb7Var.z0(true);
        }
    }

    @Override // t2a
    public final qm6 C0() {
        return null;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // mn7
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((in8) obj).c((im8) this.b);
    }

    @Override // l27
    public final void b(k17 k17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                k17Var.a(i, (mga) obj);
                break;
            default:
                k17Var.f(i, (tm8) obj);
                break;
        }
    }

    @Override // a47
    public final void c(in8 in8Var, l17 l17Var) {
        ((ov2) this.b).accept(in8Var);
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final tb7 tb7Var = (tb7) obj;
                if (i >= tb7Var.J && i < tb7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final k97 k97Var = (k97) tb7Var.y.get(i - tb7Var.J);
                    final long B0 = k97.B0(k97Var.k);
                    final boolean D = ai3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb7Var.getResourceProvider(), tb7Var.getParentActivity());
                    if (k97Var.x4()) {
                        arrayList.add(fg6.M0(D ? 2131747461 : 2131747486, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        f10.s(null, 2131743144, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = ul.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ob7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            k97 k97Var2 = k97Var;
                            boolean x4 = k97Var2.x4();
                            e eVar = tb7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                eVar.presentFragment(z ? ProfileActivity.a3(j) : gw1.ga(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", k97Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new gw1(bundle));
                            }
                        }
                    };
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.Q = charSequenceArr;
                    wdVar.R = iArr;
                    wdVar.N = onClickListener;
                    tb7Var.showDialog(wdVar);
                    break;
                }
                break;
            default:
                pw7 pw7Var = (pw7) obj;
                if (view instanceof ow7) {
                    ow7 ow7Var = (ow7) view;
                    pw7Var.c0(ow7Var.e);
                    ow7Var.performHapticFeedback(0);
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
            case 9:
                ((MediaSource) obj).lambda$dispose$2(j);
                break;
            default:
                ((MediaStream) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // bn4
    public final void f(float f) {
        sr6 sr6Var = (sr6) this.b;
        wmc wmcVar = sr6Var.f1.b;
        if (wmcVar.f != f) {
            wmcVar.f = f;
            wmcVar.c(false);
        }
        sr6Var.G0(sr6Var.d0);
    }

    @Override // sfb
    public final Bitmap g(BitmapFactory.Options options) {
        ct6 ct6Var = (ct6) this.b;
        String str = ct6Var.i;
        if (str == null) {
            str = ct6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // od1
    public final long get() {
        return ((xu4) this.b).z();
    }

    @Override // ip6
    public final Object i(Object obj, Object obj2) {
        return e1f.b((List) ((Collection) obj2), new ep6(((zn7) this.b).f, obj));
    }

    @Override // wgc
    public final void j() {
        oib oibVar = (oib) this.b;
        TextView textView = oibVar.O0;
        boolean a = oibVar.d0.a();
        ImageView imageView = oibVar.N0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        byte b2 = 26;
        final byte b3 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                gib gibVar = (gib) obj3;
                yfc yfcVar = (yfc) obj;
                int i2 = yfcVar.d;
                ufb ufbVar = (ufb) yfcVar.H;
                gibVar.d(false, true);
                kjb kjbVar = gibVar.P;
                if (ufbVar != kjbVar.L1 && !kjbVar.Y1) {
                    kjbVar.e1.setSelected(i2);
                    kjbVar.Y1 = true;
                    ej7 ej7Var = new ej7(kjbVar, i2, b2);
                    oib oibVar = kjbVar.w1;
                    ufb ufbVar2 = kjbVar.L1;
                    if (oibVar != null && ufbVar2 != null) {
                        if (oibVar.l0()) {
                            ufbVar2.f();
                            Utilities.g.b(new fda(kjbVar, oibVar, ufbVar2.i0, ufbVar2.j0, ufbVar2, oibVar.o0.getPainting().E, oibVar.l0(), ej7Var, (byte) 2));
                            break;
                        } else {
                            ej7Var.run();
                            break;
                        }
                    } else {
                        ej7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                i08 i08Var = (i08) obj3;
                yfc yfcVar2 = (yfc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = yfcVar2.d;
                if (i3 == -1) {
                    boolean z = !i08Var.d;
                    i08Var.d = z;
                    ((osb) view).setChecked(z);
                    i08Var.a.h3.O(true);
                    i08Var.a0(true);
                    break;
                } else if (i3 == -2) {
                    p0c p0cVar = new p0c(null);
                    p0cVar.n = i08Var.n;
                    p0cVar.c = new j75(i08Var, view, (byte) 15);
                    i08Var.presentFragment(p0cVar);
                    break;
                } else if (yfcVar2.a == 5 && i3 >= 0 && i3 < i08Var.f.length) {
                    if (!fg6.a0 ? floatValue < view.getMeasuredWidth() - ul.M(76.0f) : floatValue > ul.M(76.0f)) {
                        int i4 = (yfcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < i08Var.f[i4].size(); i6++) {
                            if (((h08) i08Var.f[i4].get(i6)).b > i5) {
                                i5 = ((h08) i08Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (yfcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < i08Var.f[i7].size(); i9++) {
                            if (((h08) i08Var.f[i7].get(i9)).a < i8) {
                                i8 = ((h08) i08Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = yfcVar2.m;
                        ArrayList arrayList = i08Var.f[yfcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = i08Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        k08 k08Var = new k08(charSequence, arrayList, max, i10, 28 - i11);
                        k08Var.f = new ub7(i08Var, (byte) 25);
                        k08Var.h = new sj7(i08Var, yfcVar2, b2);
                        i08Var.presentFragment(k08Var);
                        break;
                    } else {
                        if (i08Var.f[yfcVar2.d].isEmpty()) {
                            ((jv7) view).setChecked(true);
                            i08Var.f[yfcVar2.d].add(new h08(0, 1439));
                            i08Var.Z(yfcVar2.d);
                        } else {
                            i08Var.f[yfcVar2.d].clear();
                            ((jv7) view).setChecked(false);
                        }
                        ((jv7) view).setValue(i08.d0(i08Var.f[yfcVar2.d]));
                        i08Var.a0(true);
                        break;
                    }
                }
                break;
            default:
                final k08 k08Var2 = (k08) obj3;
                yfc yfcVar3 = (yfc) obj;
                final View view2 = (View) obj2;
                int i13 = k08Var2.c;
                int i14 = k08Var2.d;
                ArrayList arrayList3 = k08Var2.b;
                int i15 = yfcVar3.d;
                if (i15 == -1) {
                    k08Var2.r = !k08Var2.r;
                    arrayList3.clear();
                    if (k08Var2.r) {
                        arrayList3.add(new h08(0, 1439));
                    }
                    osb osbVar = (osb) view2;
                    boolean z2 = k08Var2.r;
                    yfcVar3.e = z2;
                    osbVar.setChecked(z2);
                    boolean z3 = k08Var2.r;
                    osbVar.b(svb.x0(null, z3 ? svb.f6 : svb.e6, false), z3);
                    k08Var2.n.h3.O(true);
                    ub7 ub7Var = k08Var2.f;
                    if (ub7Var != null) {
                        ub7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || k08Var2.Z()) {
                        if (k08Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new h08(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((h08) f10.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new h08(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    ub7 ub7Var2 = k08Var2.f;
                    if (ub7Var2 != null) {
                        ub7Var2.run();
                    }
                    k08Var2.n.h3.O(true);
                    break;
                } else if (yfcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    h08 h08Var = i17 >= 0 ? (h08) arrayList3.get(i17) : null;
                    final h08 h08Var2 = (h08) arrayList3.get(i);
                    int i18 = i + 1;
                    h08 h08Var3 = i18 < arrayList3.size() ? (h08) arrayList3.get(i18) : null;
                    int i19 = yfcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = k08Var2.getParentActivity();
                        String M0 = fg6.M0(2131752724, null);
                        int i20 = h08Var2.a;
                        if (h08Var != null) {
                            i13 = h08Var.b + 1;
                        }
                        int i21 = h08Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        xj.U(parentActivity, M0, i20, i13, i21, new mkc() { // from class: j08
                            @Override // mkc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                h08 h08Var4 = h08Var2;
                                View view3 = view2;
                                k08 k08Var3 = k08Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = k08Var3.a0();
                                        int intValue = num.intValue();
                                        h08Var4.a = intValue;
                                        ((ksb) view3).w(h08.a(intValue), true);
                                        if (a0 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var3 = k08Var3.f;
                                        if (ub7Var3 != null) {
                                            ub7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = k08Var3.a0();
                                        int intValue2 = num.intValue();
                                        h08Var4.b = intValue2;
                                        ((ksb) view3).w(h08.a(intValue2), true);
                                        if (a02 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var4 = k08Var3.f;
                                        if (ub7Var4 != null) {
                                            ub7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = k08Var2.getParentActivity();
                        String M02 = fg6.M0(2131752730, null);
                        int i22 = h08Var2.b;
                        int i23 = h08Var2.a + 1;
                        if (h08Var3 != null) {
                            i14 = h08Var3.a - 1;
                        }
                        xj.U(parentActivity2, M02, i22, i23, i14, new mkc() { // from class: j08
                            @Override // mkc
                            public final void a(Object obj4) {
                                byte b4 = b3;
                                h08 h08Var4 = h08Var2;
                                View view3 = view2;
                                k08 k08Var3 = k08Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = k08Var3.a0();
                                        int intValue = num.intValue();
                                        h08Var4.a = intValue;
                                        ((ksb) view3).w(h08.a(intValue), true);
                                        if (a0 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var3 = k08Var3.f;
                                        if (ub7Var3 != null) {
                                            ub7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = k08Var3.a0();
                                        int intValue2 = num.intValue();
                                        h08Var4.b = intValue2;
                                        ((ksb) view3).w(h08.a(intValue2), true);
                                        if (a02 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var4 = k08Var3.f;
                                        if (ub7Var4 != null) {
                                            ub7Var4.run();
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
                            arrayList3.add(new h08(0, 1439));
                        }
                        k08Var2.n.h3.O(true);
                        ub7 ub7Var3 = k08Var2.f;
                        if (ub7Var3 != null) {
                            ub7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ly4
    public final Object l(Object obj) {
        return Float.valueOf(((ao4) this.b).a / 100.0f);
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                a47 a47Var = (a47) obj;
                if (m27Var.i()) {
                    return ms5.b;
                }
                m27Var.t();
                a47Var.c(m27Var.t, l17Var);
                g47.W(m27Var, l17Var, i, new lha(0));
                return ms5.b;
            default:
                return m27Var.o(l17Var, ys5.u((tx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // t2a
    public final void p(int i) {
        hw7 hw7Var = (hw7) this.b;
        if (hw7Var.f == null && !hw7Var.h.e()) {
            hw7Var.n.c.c();
        }
        hw7Var.f();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((vq6) this.b).c0();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        zt9 zt9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((jw7) obj).run();
                break;
            case 22:
                pw7 pw7Var = ((mw7) obj).b;
                SparseArray sparseArray = pw7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    nw7 nw7Var = (nw7) sparseArray.valueAt(i2);
                    TLRPC.Document document = nw7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        xt9 xt9Var = pw7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = nw7Var.e;
                        ArrayList arrayList2 = xt9Var.e;
                        if (document2 != null) {
                            if (!xt9Var.f) {
                                xt9Var.f(true);
                                xt9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((wt9) arrayList2.get(i3)).a == null || ((wt9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (nw7Var.g != null && (zt9Var = (zt9) pw7Var.getMediaDataController().a0.get(nw7Var.g)) != null) {
                        zt9Var.c = true;
                        zt9Var.a();
                        int i4 = zt9Var.a;
                        df4 H = df4.H(i4);
                        String str = zt9Var.b;
                        H.b(str, false);
                        yw6.d0(i4).k1(str, null, true);
                    }
                    if (nw7Var == pw7Var.H) {
                        pw7Var.N = null;
                        pw7Var.H = (nw7) pw7Var.b.get(0);
                        pw7Var.I = true;
                    }
                    pw7Var.a.remove(nw7Var);
                    pw7Var.c.remove(nw7Var);
                }
                pw7Var.getMediaDataController().A0.h();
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
                    pw7Var.getConnectionsManager().sendRequest(saveringtone, new sg2(b2));
                }
                pw7Var.d0();
                pw7Var.i0();
                pw7Var.e.f();
                wdVar.dismiss();
                break;
            case 27:
                ((j38) obj).a.T1.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                fma.r = "";
                fma.w = false;
                fma.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof iub) {
                            qwb.X(((iub) childAt).getTextView(), svb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                yt7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            musicPlayerService.a(k97Var, true);
        }
        musicPlayerService.n = null;
    }

    public /* synthetic */ sq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
