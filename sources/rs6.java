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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs6 implements nb4, sn4, uhb, z37, ew2, q57, n57, NativeLifecycleLock.NativeDisposer, qf9, bk, cp7, ir6, omc, vt5, l4a, vd, yic, wd1, bz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs6(jia jiaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = jiaVar;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ld7 ld7Var = (ld7) this.b;
        if (z) {
            long j = i;
            if (ld7Var.s1 != j) {
                ld7Var.s1 = j;
                ld7Var.m1.setText(ld7.A0(j));
            }
            ld7Var.z0(true);
        }
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((fp8) obj).b((fo8) this.b);
    }

    @Override // cp7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final id7 id7Var = (id7) obj;
                if (i >= id7Var.J && i < id7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final xa7 xa7Var = (xa7) id7Var.y.get(i - id7Var.J);
                    final long B0 = xa7.B0(xa7Var.k);
                    final boolean D = ri3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, id7Var.getResourceProvider(), id7Var.getParentActivity());
                    if (xa7Var.y4()) {
                        arrayList.add(fi6.M0(D ? 2131747428 : 2131747453, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        o40.t(null, 2131743105, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = bm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: cd7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            xa7 xa7Var2 = xa7Var;
                            boolean y4 = xa7Var2.y4();
                            e eVar = id7.this;
                            boolean z = D;
                            long j = B0;
                            if (y4) {
                                eVar.presentFragment(z ? ProfileActivity.b3(j) : gw1.da(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", xa7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new gw1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    id7Var.showDialog(deVar);
                    break;
                }
                break;
            default:
                ey7 ey7Var = (ey7) obj;
                if (view instanceof dy7) {
                    dy7 dy7Var = (dy7) view;
                    ey7Var.d0(dy7Var.e);
                    dy7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // z37
    public final void d(w27 w27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                w27Var.a(i, (jia) obj);
                break;
            default:
                w27Var.f(i, (qo8) obj);
                break;
        }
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

    @Override // ir6
    public final Object e(Object obj, Object obj2) {
        return o3f.b((List) ((Collection) obj2), new er6(((pp7) this.b).f, obj));
    }

    @Override // n57
    public final void f(fp8 fp8Var, x27 x27Var) {
        ((ew2) this.b).accept(fp8Var);
    }

    @Override // uhb
    public final Bitmap g(BitmapFactory.Options options) {
        qu6 qu6Var = (qu6) this.b;
        String str = qu6Var.i;
        if (str == null) {
            str = qu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // wd1
    public final long get() {
        return ((vl4) this.b).D();
    }

    @Override // sn4
    public final void h(float f) {
        rt6 rt6Var = (rt6) this.b;
        bpc bpcVar = rt6Var.f1.b;
        if (bpcVar.f != f) {
            bpcVar.f = f;
            bpcVar.c(false);
        }
        rt6Var.G0(rt6Var.d0);
    }

    @Override // yic
    public final void i() {
        rkb rkbVar = (rkb) this.b;
        TextView textView = rkbVar.P0;
        boolean a = rkbVar.e0.a();
        ImageView imageView = rkbVar.O0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                jkb jkbVar = (jkb) obj3;
                zhc zhcVar = (zhc) obj;
                int i2 = zhcVar.d;
                whb whbVar = (whb) zhcVar.H;
                jkbVar.d(false, true);
                nlb nlbVar = jkbVar.P;
                if (whbVar != nlbVar.L1 && !nlbVar.Y1) {
                    nlbVar.e1.setSelected(i2);
                    nlbVar.Y1 = true;
                    gi7 gi7Var = new gi7((Object) nlbVar, i2, (byte) 27);
                    rkb rkbVar = nlbVar.w1;
                    whb whbVar2 = nlbVar.L1;
                    if (rkbVar != null && whbVar2 != null) {
                        if (rkbVar.l0()) {
                            whbVar2.f();
                            Utilities.g.b(new xea(nlbVar, rkbVar, whbVar2.i0, whbVar2.j0, whbVar2, rkbVar.p0.getPainting().E, rkbVar.l0(), gi7Var, (byte) 2));
                            break;
                        } else {
                            gi7Var.run();
                            break;
                        }
                    } else {
                        gi7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                e28 e28Var = (e28) obj3;
                zhc zhcVar2 = (zhc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = zhcVar2.d;
                if (i3 == -1) {
                    boolean z = !e28Var.d;
                    e28Var.d = z;
                    ((tub) view).setChecked(z);
                    e28Var.a.h3.O(true);
                    e28Var.b0(true);
                    break;
                } else if (i3 == -2) {
                    w2c w2cVar = new w2c(null);
                    w2cVar.n = e28Var.n;
                    w2cVar.c = new j85(e28Var, view, (byte) 17);
                    e28Var.presentFragment(w2cVar);
                    break;
                } else if (zhcVar2.a == 5 && i3 >= 0 && i3 < e28Var.f.length) {
                    if (!fi6.a0 ? floatValue < view.getMeasuredWidth() - bm.M(76.0f) : floatValue > bm.M(76.0f)) {
                        int i4 = (zhcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < e28Var.f[i4].size(); i6++) {
                            if (((d28) e28Var.f[i4].get(i6)).b > i5) {
                                i5 = ((d28) e28Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (zhcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < e28Var.f[i7].size(); i9++) {
                            if (((d28) e28Var.f[i7].get(i9)).a < i8) {
                                i8 = ((d28) e28Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = zhcVar2.m;
                        ArrayList arrayList = e28Var.f[zhcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = e28Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        g28 g28Var = new g28(charSequence, arrayList, max, i10, 28 - i11);
                        byte b3 = 29;
                        g28Var.f = new z97(e28Var, b3);
                        g28Var.h = new cl7(e28Var, zhcVar2, b3);
                        e28Var.presentFragment(g28Var);
                        break;
                    } else {
                        if (e28Var.f[zhcVar2.d].isEmpty()) {
                            ((zw7) view).setChecked(true);
                            e28Var.f[zhcVar2.d].add(new d28(0, 1439));
                            e28Var.a0(zhcVar2.d);
                        } else {
                            e28Var.f[zhcVar2.d].clear();
                            ((zw7) view).setChecked(false);
                        }
                        ((zw7) view).setValue(e28.e0(e28Var.f[zhcVar2.d]));
                        e28Var.b0(true);
                        break;
                    }
                }
                break;
            default:
                final g28 g28Var2 = (g28) obj3;
                zhc zhcVar3 = (zhc) obj;
                final View view2 = (View) obj2;
                int i13 = g28Var2.c;
                int i14 = g28Var2.d;
                ArrayList arrayList3 = g28Var2.b;
                int i15 = zhcVar3.d;
                if (i15 == -1) {
                    g28Var2.r = !g28Var2.r;
                    arrayList3.clear();
                    if (g28Var2.r) {
                        arrayList3.add(new d28(0, 1439));
                    }
                    tub tubVar = (tub) view2;
                    boolean z2 = g28Var2.r;
                    zhcVar3.e = z2;
                    tubVar.setChecked(z2);
                    boolean z3 = g28Var2.r;
                    tubVar.b(vxb.v0(null, z3 ? vxb.Z5 : vxb.Y5, false), z3);
                    g28Var2.n.h3.O(true);
                    z97 z97Var = g28Var2.f;
                    if (z97Var != null) {
                        z97Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || g28Var2.a0()) {
                        if (g28Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new d28(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((d28) o40.h(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new d28(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    z97 z97Var2 = g28Var2.f;
                    if (z97Var2 != null) {
                        z97Var2.run();
                    }
                    g28Var2.n.h3.O(true);
                    break;
                } else if (zhcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    d28 d28Var = i17 >= 0 ? (d28) arrayList3.get(i17) : null;
                    final d28 d28Var2 = (d28) arrayList3.get(i);
                    int i18 = i + 1;
                    d28 d28Var3 = i18 < arrayList3.size() ? (d28) arrayList3.get(i18) : null;
                    int i19 = zhcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = g28Var2.getParentActivity();
                        String M0 = fi6.M0(2131752725, null);
                        int i20 = d28Var2.a;
                        if (d28Var != null) {
                            i13 = d28Var.b + 1;
                        }
                        int i21 = d28Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        dk.U(parentActivity, M0, i20, i13, i21, new qmc() { // from class: f28
                            @Override // qmc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                d28 d28Var4 = d28Var2;
                                View view3 = view2;
                                g28 g28Var3 = g28Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = g28Var3.b0();
                                        int intValue = num.intValue();
                                        d28Var4.a = intValue;
                                        ((pub) view3).w(d28.a(intValue), true);
                                        if (b0 != g28Var3.b0()) {
                                            g28Var3.n.h3.O(true);
                                        }
                                        z97 z97Var3 = g28Var3.f;
                                        if (z97Var3 != null) {
                                            z97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = g28Var3.b0();
                                        int intValue2 = num.intValue();
                                        d28Var4.b = intValue2;
                                        ((pub) view3).w(d28.a(intValue2), true);
                                        if (b02 != g28Var3.b0()) {
                                            g28Var3.n.h3.O(true);
                                        }
                                        z97 z97Var4 = g28Var3.f;
                                        if (z97Var4 != null) {
                                            z97Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = g28Var2.getParentActivity();
                        String M02 = fi6.M0(2131752731, null);
                        int i22 = d28Var2.b;
                        int i23 = d28Var2.a + 1;
                        if (d28Var3 != null) {
                            i14 = d28Var3.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i14, new qmc() { // from class: f28
                            @Override // qmc
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                d28 d28Var4 = d28Var2;
                                View view3 = view2;
                                g28 g28Var3 = g28Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = g28Var3.b0();
                                        int intValue = num.intValue();
                                        d28Var4.a = intValue;
                                        ((pub) view3).w(d28.a(intValue), true);
                                        if (b0 != g28Var3.b0()) {
                                            g28Var3.n.h3.O(true);
                                        }
                                        z97 z97Var3 = g28Var3.f;
                                        if (z97Var3 != null) {
                                            z97Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = g28Var3.b0();
                                        int intValue2 = num.intValue();
                                        d28Var4.b = intValue2;
                                        ((pub) view3).w(d28.a(intValue2), true);
                                        if (b02 != g28Var3.b0()) {
                                            g28Var3.n.h3.O(true);
                                        }
                                        z97 z97Var4 = g28Var3.f;
                                        if (z97Var4 != null) {
                                            z97Var4.run();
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
                            arrayList3.add(new d28(0, 1439));
                        }
                        g28Var2.n.h3.O(true);
                        z97 z97Var3 = g28Var2.f;
                        if (z97Var3 != null) {
                            z97Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                n57 n57Var = (n57) obj;
                if (a47Var.i()) {
                    return ku5.b;
                }
                a47Var.t();
                n57Var.f(a47Var.t, x27Var);
                t57.W(a47Var, x27Var, i, new jja(0));
                return ku5.b;
            default:
                return a47Var.o(x27Var, wu5.u((hz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // bz4
    public final Object n(Object obj) {
        return Float.valueOf(((so4) this.b).a / 100.0f);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        sv9 sv9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((yx7) obj).run();
                break;
            case 22:
                ey7 ey7Var = ((by7) obj).b;
                SparseArray sparseArray = ey7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    cy7 cy7Var = (cy7) sparseArray.valueAt(i2);
                    TLRPC.Document document = cy7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        qv9 qv9Var = ey7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = cy7Var.e;
                        ArrayList arrayList2 = qv9Var.e;
                        if (document2 != null) {
                            if (!qv9Var.f) {
                                qv9Var.f(true);
                                qv9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((pv9) arrayList2.get(i3)).a == null || ((pv9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (cy7Var.g != null && (sv9Var = (sv9) ey7Var.getMediaDataController().a0.get(cy7Var.g)) != null) {
                        sv9Var.c = true;
                        sv9Var.a();
                        int i4 = sv9Var.a;
                        uf4 H = uf4.H(i4);
                        String str = sv9Var.b;
                        H.b(str, false);
                        my6.d0(i4).k1(str, null, true);
                    }
                    if (cy7Var == ey7Var.H) {
                        ey7Var.N = null;
                        ey7Var.H = (cy7) ey7Var.b.get(0);
                        ey7Var.I = true;
                    }
                    ey7Var.a.remove(cy7Var);
                    ey7Var.c.remove(cy7Var);
                }
                ey7Var.getMediaDataController().A0.h();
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
                    ey7Var.getConnectionsManager().sendRequest(saveringtone, new eh2(b2));
                }
                ey7Var.e0();
                ey7Var.j0();
                ey7Var.e.f();
                deVar.dismiss();
                break;
            case 27:
                ((h58) obj).a.U1.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                doa.r = "";
                doa.w = false;
                doa.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof nwb) {
                            xyb.X(((nwb) childAt).getTextView(), vxb.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ov7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // l4a
    public final void s(int i) {
        wx7 wx7Var = (wx7) this.b;
        if (wx7Var.f == null && !wx7Var.h.e()) {
            wx7Var.n.c.c();
        }
        wx7Var.f();
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            musicPlayerService.a(xa7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        ((us6) this.b).d0();
    }

    public /* synthetic */ rs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }
}
