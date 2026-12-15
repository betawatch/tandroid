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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts6 implements pb4, un4, bib, c47, ew2, t57, q57, NativeLifecycleLock.NativeDisposer, tf9, bk, fp7, kr6, vmc, xt5, o4a, vd, fjc, wd1, dz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ts6(mia miaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = miaVar;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        od7 od7Var = (od7) this.b;
        if (z) {
            long j = i;
            if (od7Var.s1 != j) {
                od7Var.s1 = j;
                od7Var.m1.setText(od7.A0(j));
            }
            od7Var.z0(true);
        }
    }

    @Override // o4a
    public final to6 S0() {
        return null;
    }

    @Override // o4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((ip8) obj).b((io8) this.b);
    }

    @Override // fp7
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final ld7 ld7Var = (ld7) obj;
                if (i >= ld7Var.J && i < ld7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final ab7 ab7Var = (ab7) ld7Var.y.get(i - ld7Var.J);
                    final long B0 = ab7.B0(ab7Var.k);
                    final boolean D = si3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ld7Var.getResourceProvider(), ld7Var.getParentActivity());
                    if (ab7Var.y4()) {
                        arrayList.add(hi6.M0(D ? 2131747428 : 2131747453, null));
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
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: fd7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            ab7 ab7Var2 = ab7Var;
                            boolean y4 = ab7Var2.y4();
                            e eVar = ld7.this;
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
                            bundle.putInt("message_id", ab7Var2.f1());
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
                    ld7Var.showDialog(deVar);
                    break;
                }
                break;
            default:
                hy7 hy7Var = (hy7) obj;
                if (view instanceof gy7) {
                    gy7 gy7Var = (gy7) view;
                    hy7Var.d0(gy7Var.e);
                    gy7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // c47
    public final void d(z27 z27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                z27Var.a(i, (mia) obj);
                break;
            default:
                z27Var.f(i, (to8) obj);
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

    @Override // kr6
    public final Object e(Object obj, Object obj2) {
        return y3f.b((List) ((Collection) obj2), new gr6(((sp7) this.b).f, obj));
    }

    @Override // q57
    public final void f(ip8 ip8Var, a37 a37Var) {
        ((ew2) this.b).accept(ip8Var);
    }

    @Override // bib
    public final Bitmap g(BitmapFactory.Options options) {
        tu6 tu6Var = (tu6) this.b;
        String str = tu6Var.i;
        if (str == null) {
            str = tu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // wd1
    public final long get() {
        return ((xl4) this.b).D();
    }

    @Override // un4
    public final void h(float f) {
        tt6 tt6Var = (tt6) this.b;
        ipc ipcVar = tt6Var.f1.b;
        if (ipcVar.f != f) {
            ipcVar.f = f;
            ipcVar.c(false);
        }
        tt6Var.G0(tt6Var.d0);
    }

    @Override // fjc
    public final void i() {
        ykb ykbVar = (ykb) this.b;
        TextView textView = ykbVar.P0;
        boolean a = ykbVar.e0.a();
        ImageView imageView = ykbVar.O0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                qkb qkbVar = (qkb) obj3;
                gic gicVar = (gic) obj;
                int i2 = gicVar.d;
                dib dibVar = (dib) gicVar.H;
                qkbVar.d(false, true);
                ulb ulbVar = qkbVar.P;
                if (dibVar != ulbVar.L1 && !ulbVar.Y1) {
                    ulbVar.e1.setSelected(i2);
                    ulbVar.Y1 = true;
                    ji7 ji7Var = new ji7((Object) ulbVar, i2, (byte) 27);
                    ykb ykbVar = ulbVar.w1;
                    dib dibVar2 = ulbVar.L1;
                    if (ykbVar != null && dibVar2 != null) {
                        if (ykbVar.l0()) {
                            dibVar2.f();
                            Utilities.g.b(new afa(ulbVar, ykbVar, dibVar2.i0, dibVar2.j0, dibVar2, ykbVar.p0.getPainting().E, ykbVar.l0(), ji7Var, (byte) 2));
                            break;
                        } else {
                            ji7Var.run();
                            break;
                        }
                    } else {
                        ji7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                i28 i28Var = (i28) obj3;
                gic gicVar2 = (gic) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = gicVar2.d;
                if (i3 == -1) {
                    boolean z = !i28Var.d;
                    i28Var.d = z;
                    ((avb) view).setChecked(z);
                    i28Var.a.h3.O(true);
                    i28Var.b0(true);
                    break;
                } else if (i3 == -2) {
                    e3c e3cVar = new e3c(null);
                    e3cVar.n = i28Var.n;
                    e3cVar.c = new l85(i28Var, view, (byte) 17);
                    i28Var.presentFragment(e3cVar);
                    break;
                } else if (gicVar2.a == 5 && i3 >= 0 && i3 < i28Var.f.length) {
                    if (!hi6.a0 ? floatValue < view.getMeasuredWidth() - bm.M(76.0f) : floatValue > bm.M(76.0f)) {
                        int i4 = (gicVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < i28Var.f[i4].size(); i6++) {
                            if (((h28) i28Var.f[i4].get(i6)).b > i5) {
                                i5 = ((h28) i28Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (gicVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < i28Var.f[i7].size(); i9++) {
                            if (((h28) i28Var.f[i7].get(i9)).a < i8) {
                                i8 = ((h28) i28Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = gicVar2.m;
                        ArrayList arrayList = i28Var.f[gicVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = i28Var.f[i12];
                            if (arrayList2 != null) {
                                i11 += Math.max(1, arrayList2.size());
                            }
                        }
                        k28 k28Var = new k28(charSequence, arrayList, max, i10, 28 - i11);
                        k28Var.f = new ca7(i28Var, (byte) 29);
                        k28Var.h = new g28(i28Var, gicVar2, b3);
                        i28Var.presentFragment(k28Var);
                        break;
                    } else {
                        if (i28Var.f[gicVar2.d].isEmpty()) {
                            ((cx7) view).setChecked(true);
                            i28Var.f[gicVar2.d].add(new h28(0, 1439));
                            i28Var.a0(gicVar2.d);
                        } else {
                            i28Var.f[gicVar2.d].clear();
                            ((cx7) view).setChecked(false);
                        }
                        ((cx7) view).setValue(i28.e0(i28Var.f[gicVar2.d]));
                        i28Var.b0(true);
                        break;
                    }
                }
                break;
            default:
                final k28 k28Var2 = (k28) obj3;
                gic gicVar3 = (gic) obj;
                final View view2 = (View) obj2;
                int i13 = k28Var2.c;
                int i14 = k28Var2.d;
                ArrayList arrayList3 = k28Var2.b;
                int i15 = gicVar3.d;
                if (i15 == -1) {
                    k28Var2.r = !k28Var2.r;
                    arrayList3.clear();
                    if (k28Var2.r) {
                        arrayList3.add(new h28(0, 1439));
                    }
                    avb avbVar = (avb) view2;
                    boolean z2 = k28Var2.r;
                    gicVar3.e = z2;
                    avbVar.setChecked(z2);
                    boolean z3 = k28Var2.r;
                    avbVar.b(cyb.v0(null, z3 ? cyb.Z5 : cyb.Y5, false), z3);
                    k28Var2.n.h3.O(true);
                    ca7 ca7Var = k28Var2.f;
                    if (ca7Var != null) {
                        ca7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || k28Var2.a0()) {
                        if (k28Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new h28(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((h28) o40.h(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new h28(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    ca7 ca7Var2 = k28Var2.f;
                    if (ca7Var2 != null) {
                        ca7Var2.run();
                    }
                    k28Var2.n.h3.O(true);
                    break;
                } else if (gicVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    h28 h28Var = i17 >= 0 ? (h28) arrayList3.get(i17) : null;
                    final h28 h28Var2 = (h28) arrayList3.get(i);
                    int i18 = i + 1;
                    h28 h28Var3 = i18 < arrayList3.size() ? (h28) arrayList3.get(i18) : null;
                    int i19 = gicVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = k28Var2.getParentActivity();
                        String M0 = hi6.M0(2131752725, null);
                        int i20 = h28Var2.a;
                        if (h28Var != null) {
                            i13 = h28Var.b + 1;
                        }
                        dk.U(parentActivity, M0, i20, i13, h28Var2.b - 1, new xmc() { // from class: j28
                            @Override // xmc
                            public final void a(Object obj4) {
                                byte b4 = b3;
                                h28 h28Var4 = h28Var2;
                                View view3 = view2;
                                k28 k28Var3 = k28Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = k28Var3.b0();
                                        int intValue = num.intValue();
                                        h28Var4.a = intValue;
                                        ((wub) view3).w(h28.a(intValue), true);
                                        if (b0 != k28Var3.b0()) {
                                            k28Var3.n.h3.O(true);
                                        }
                                        ca7 ca7Var3 = k28Var3.f;
                                        if (ca7Var3 != null) {
                                            ca7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = k28Var3.b0();
                                        int intValue2 = num.intValue();
                                        h28Var4.b = intValue2;
                                        ((wub) view3).w(h28.a(intValue2), true);
                                        if (b02 != k28Var3.b0()) {
                                            k28Var3.n.h3.O(true);
                                        }
                                        ca7 ca7Var4 = k28Var3.f;
                                        if (ca7Var4 != null) {
                                            ca7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = k28Var2.getParentActivity();
                        String M02 = hi6.M0(2131752731, null);
                        int i21 = h28Var2.b;
                        int i22 = h28Var2.a + 1;
                        if (h28Var3 != null) {
                            i14 = h28Var3.a - 1;
                        }
                        dk.U(parentActivity2, M02, i21, i22, i14, new xmc() { // from class: j28
                            @Override // xmc
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                h28 h28Var4 = h28Var2;
                                View view3 = view2;
                                k28 k28Var3 = k28Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean b0 = k28Var3.b0();
                                        int intValue = num.intValue();
                                        h28Var4.a = intValue;
                                        ((wub) view3).w(h28.a(intValue), true);
                                        if (b0 != k28Var3.b0()) {
                                            k28Var3.n.h3.O(true);
                                        }
                                        ca7 ca7Var3 = k28Var3.f;
                                        if (ca7Var3 != null) {
                                            ca7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean b02 = k28Var3.b0();
                                        int intValue2 = num.intValue();
                                        h28Var4.b = intValue2;
                                        ((wub) view3).w(h28.a(intValue2), true);
                                        if (b02 != k28Var3.b0()) {
                                            k28Var3.n.h3.O(true);
                                        }
                                        ca7 ca7Var4 = k28Var3.f;
                                        if (ca7Var4 != null) {
                                            ca7Var4.run();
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
                            arrayList3.add(new h28(0, 1439));
                        }
                        k28Var2.n.h3.O(true);
                        ca7 ca7Var3 = k28Var2.f;
                        if (ca7Var3 != null) {
                            ca7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // t57
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                q57 q57Var = (q57) obj;
                if (d47Var.i()) {
                    return mu5.b;
                }
                d47Var.t();
                q57Var.f(d47Var.t, a37Var);
                w57.W(d47Var, a37Var, i, new mja(0));
                return mu5.b;
            default:
                return d47Var.o(a37Var, yu5.u((kz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // dz4
    public final Object n(Object obj) {
        return Float.valueOf(((uo4) this.b).a / 100.0f);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        vv9 vv9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((by7) obj).run();
                break;
            case 22:
                hy7 hy7Var = ((ey7) obj).b;
                SparseArray sparseArray = hy7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    fy7 fy7Var = (fy7) sparseArray.valueAt(i2);
                    TLRPC.Document document = fy7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        tv9 tv9Var = hy7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = fy7Var.e;
                        ArrayList arrayList2 = tv9Var.e;
                        if (document2 != null) {
                            if (!tv9Var.f) {
                                tv9Var.f(true);
                                tv9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((sv9) arrayList2.get(i3)).a == null || ((sv9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (fy7Var.g != null && (vv9Var = (vv9) hy7Var.getMediaDataController().a0.get(fy7Var.g)) != null) {
                        vv9Var.c = true;
                        vv9Var.a();
                        int i4 = vv9Var.a;
                        wf4 H = wf4.H(i4);
                        String str = vv9Var.b;
                        H.b(str, false);
                        py6.d0(i4).k1(str, null, true);
                    }
                    if (fy7Var == hy7Var.H) {
                        hy7Var.N = null;
                        hy7Var.H = (fy7) hy7Var.b.get(0);
                        hy7Var.I = true;
                    }
                    hy7Var.a.remove(fy7Var);
                    hy7Var.c.remove(fy7Var);
                }
                hy7Var.getMediaDataController().A0.h();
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
                    hy7Var.getConnectionsManager().sendRequest(saveringtone, new eh2(b2));
                }
                hy7Var.e0();
                hy7Var.j0();
                hy7Var.e.f();
                deVar.dismiss();
                break;
            case 27:
                ((k58) obj).a.U1.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                goa.r = "";
                goa.w = false;
                goa.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof uwb) {
                            ezb.X(((uwb) childAt).getTextView(), cyb.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                rv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // o4a
    public final void s(int i) {
        zx7 zx7Var = (zx7) this.b;
        if (zx7Var.f == null && !zx7Var.h.e()) {
            zx7Var.n.c.c();
        }
        zx7Var.f();
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            musicPlayerService.a(ab7Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        ((ws6) this.b).d0();
    }

    @Override // o4a
    public final to6 u1() {
        return null;
    }

    public /* synthetic */ ts6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }
}
