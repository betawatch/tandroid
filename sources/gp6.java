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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp6 implements y94, vl4, bdb, a17, ru2, s27, p27, NativeLifecycleLock.NativeDisposer, kb9, gj, fm7, xn6, thc, nq5, l0a, ed, fec, wc1, bx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gp6(fea feaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = feaVar;
    }

    @Override // l0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // l0a
    public final fl6 G0() {
        return null;
    }

    @Override // fm7
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((el8) obj).c((ek8) this.b);
    }

    @Override // a17
    public final void b(zz6 zz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                zz6Var.a(i, (fea) obj);
                break;
            default:
                zz6Var.f(i, (pk8) obj);
                break;
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (!z || TextUtils.isEmpty(musicPlayerService.n)) {
            return;
        }
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            musicPlayerService.a(z77Var, true);
        }
        musicPlayerService.n = null;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final ia7 ia7Var = (ia7) obj;
                if (i >= ia7Var.J && i < ia7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final z77 z77Var = (z77) ia7Var.y.get(i - ia7Var.J);
                    final long B0 = z77.B0(z77Var.k);
                    final boolean D = bh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ia7Var.getResourceProvider(), ia7Var.getParentActivity());
                    if (z77Var.w4()) {
                        arrayList.add(ue6.M0(D ? 2131747503 : 2131747528, null));
                        arrayList3.add(Integer.valueOf(D ? R.drawable.msg_openprofile : R.drawable.msg_channel));
                    } else {
                        m00.s(null, 2131743192, arrayList, R.drawable.msg_msgbubble3, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = gl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr[i2] = ((Integer) arrayList3.get(i2)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: da7
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            z77 z77Var2 = z77Var;
                            boolean w4 = z77Var2.w4();
                            e eVar = ia7.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                eVar.presentFragment(z ? ProfileActivity.Q2(j) : ov1.ga(j));
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", z77Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new ov1(bundle));
                            }
                        }
                    };
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.Q = charSequenceArr;
                    hdVar.R = iArr;
                    hdVar.N = onClickListener;
                    ia7Var.showDialog(hdVar);
                    break;
                }
                break;
            default:
                iu7 iu7Var = (iu7) obj;
                if (view instanceof hu7) {
                    hu7 hu7Var = (hu7) view;
                    iu7Var.c0(hu7Var.e);
                    hu7Var.performHapticFeedback(0);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // xn6
    public final Object d(Object obj, Object obj2) {
        return mye.b((List) ((Collection) obj2), new tn6(((sm7) this.b).f, obj));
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

    @Override // p27
    public final void e(el8 el8Var, a07 a07Var) {
        ((ru2) this.b).accept(el8Var);
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        byte b2 = 21;
        final byte b3 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                rfb rfbVar = (rfb) obj3;
                hdc hdcVar = (hdc) obj;
                int i2 = hdcVar.d;
                ddb ddbVar = (ddb) hdcVar.H;
                rfbVar.d(false, true);
                vgb vgbVar = rfbVar.P;
                if (ddbVar != vgbVar.L1 && !vgbVar.Y1) {
                    vgbVar.e1.setSelected(i2);
                    vgbVar.Y1 = true;
                    xh7 xh7Var = new xh7(vgbVar, i2, b2);
                    zfb zfbVar = vgbVar.w1;
                    ddb ddbVar2 = vgbVar.L1;
                    if (zfbVar != null && ddbVar2 != null) {
                        if (zfbVar.r0()) {
                            ddbVar2.f();
                            Utilities.g.c(new xaa(vgbVar, zfbVar, ddbVar2.i0, ddbVar2.j0, ddbVar2, zfbVar.E0.getPainting().E, zfbVar.r0(), xh7Var, (byte) 2));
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
            case 23:
                dy7 dy7Var = (dy7) obj3;
                hdc hdcVar2 = (hdc) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i3 = hdcVar2.d;
                if (i3 == -1) {
                    boolean z = !dy7Var.d;
                    dy7Var.d = z;
                    ((bqb) view).setChecked(z);
                    dy7Var.a.g3.O(true);
                    dy7Var.a0(true);
                    break;
                } else if (i3 == -2) {
                    ayb aybVar = new ayb(null);
                    aybVar.n = dy7Var.n;
                    aybVar.c = new z55(dy7Var, view, (byte) 15);
                    dy7Var.presentFragment(aybVar);
                    break;
                } else if (hdcVar2.a == 5 && i3 >= 0 && i3 < dy7Var.f.length) {
                    if (!ue6.a0 ? floatValue < view.getMeasuredWidth() - gl.M(76.0f) : floatValue > gl.M(76.0f)) {
                        int i4 = (hdcVar2.d + 6) % 7;
                        int i5 = 0;
                        for (int i6 = 0; i6 < dy7Var.f[i4].size(); i6++) {
                            if (((cy7) dy7Var.f[i4].get(i6)).b > i5) {
                                i5 = ((cy7) dy7Var.f[i4].get(i6)).b;
                            }
                        }
                        int max = Math.max(0, i5 - 1439);
                        int i7 = (hdcVar2.d + 1) % 7;
                        int i8 = 1440;
                        for (int i9 = 0; i9 < dy7Var.f[i7].size(); i9++) {
                            if (((cy7) dy7Var.f[i7].get(i9)).a < i8) {
                                i8 = ((cy7) dy7Var.f[i7].get(i9)).a;
                            }
                        }
                        int i10 = i8 + 1439;
                        CharSequence charSequence = hdcVar2.m;
                        ArrayList arrayList = dy7Var.f[hdcVar2.d];
                        int i11 = 0;
                        for (int i12 = 0; i12 < 7; i12++) {
                            ArrayList arrayList2 = dy7Var.f[i12];
                            if (arrayList2 != null) {
                                i11 = Math.max(1, arrayList2.size()) + i11;
                            }
                        }
                        fy7 fy7Var = new fy7(charSequence, arrayList, max, i10, 28 - i11);
                        fy7Var.f = new ja7(dy7Var, b2);
                        fy7Var.h = new cp7(dy7Var, hdcVar2, (byte) 17);
                        dy7Var.presentFragment(fy7Var);
                        break;
                    } else {
                        if (dy7Var.f[hdcVar2.d].isEmpty()) {
                            ((at7) view).setChecked(true);
                            dy7Var.f[hdcVar2.d].add(new cy7(0, 1439));
                            dy7Var.Z(hdcVar2.d);
                        } else {
                            dy7Var.f[hdcVar2.d].clear();
                            ((at7) view).setChecked(false);
                        }
                        ((at7) view).setValue(dy7.d0(dy7Var.f[hdcVar2.d]));
                        dy7Var.a0(true);
                        break;
                    }
                }
                break;
            default:
                final fy7 fy7Var2 = (fy7) obj3;
                hdc hdcVar3 = (hdc) obj;
                final View view2 = (View) obj2;
                int i13 = fy7Var2.c;
                int i14 = fy7Var2.d;
                ArrayList arrayList3 = fy7Var2.b;
                int i15 = hdcVar3.d;
                if (i15 == -1) {
                    fy7Var2.r = !fy7Var2.r;
                    arrayList3.clear();
                    if (fy7Var2.r) {
                        arrayList3.add(new cy7(0, 1439));
                    }
                    bqb bqbVar = (bqb) view2;
                    boolean z2 = fy7Var2.r;
                    hdcVar3.e = z2;
                    bqbVar.setChecked(z2);
                    boolean z3 = fy7Var2.r;
                    bqbVar.b(etb.w0(null, z3 ? etb.f6 : etb.e6, false), z3);
                    fy7Var2.n.g3.O(true);
                    ja7 ja7Var = fy7Var2.f;
                    if (ja7Var != null) {
                        ja7Var.run();
                        break;
                    }
                } else if (i15 == -2) {
                    if (arrayList3.isEmpty() || fy7Var2.Z()) {
                        if (fy7Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i14 - 1, i13);
                        arrayList3.add(new cy7(j, Utilities.j(1200, i14, j + 1)));
                    } else {
                        int i16 = ((cy7) m00.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i16 + 30, i14 - 1, i13);
                        arrayList3.add(new cy7(j2, Utilities.j((i16 + 1560) / 2, i14, j2 + 1)));
                    }
                    ja7 ja7Var2 = fy7Var2.f;
                    if (ja7Var2 != null) {
                        ja7Var2.run();
                    }
                    fy7Var2.n.g3.O(true);
                    break;
                } else if (hdcVar3.a == 3 && (i = i15 / 3) >= 0 && i < arrayList3.size()) {
                    int i17 = i - 1;
                    cy7 cy7Var = i17 >= 0 ? (cy7) arrayList3.get(i17) : null;
                    final cy7 cy7Var2 = (cy7) arrayList3.get(i);
                    int i18 = i + 1;
                    cy7 cy7Var3 = i18 < arrayList3.size() ? (cy7) arrayList3.get(i18) : null;
                    int i19 = hdcVar3.d % 3;
                    if (i19 == 0) {
                        Activity parentActivity = fy7Var2.getParentActivity();
                        String M0 = ue6.M0(2131752723, null);
                        int i20 = cy7Var2.a;
                        if (cy7Var != null) {
                            i13 = cy7Var.b + 1;
                        }
                        int i21 = cy7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        ij.U(parentActivity, M0, i20, i13, i21, new vhc() { // from class: ey7
                            @Override // vhc
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                cy7 cy7Var4 = cy7Var2;
                                View view3 = view2;
                                fy7 fy7Var3 = fy7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = fy7Var3.a0();
                                        int intValue = num.intValue();
                                        cy7Var4.a = intValue;
                                        ((xpb) view3).w(cy7.a(intValue), true);
                                        if (a0 != fy7Var3.a0()) {
                                            fy7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var3 = fy7Var3.f;
                                        if (ja7Var3 != null) {
                                            ja7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = fy7Var3.a0();
                                        int intValue2 = num.intValue();
                                        cy7Var4.b = intValue2;
                                        ((xpb) view3).w(cy7.a(intValue2), true);
                                        if (a02 != fy7Var3.a0()) {
                                            fy7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var4 = fy7Var3.f;
                                        if (ja7Var4 != null) {
                                            ja7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i19 == 1) {
                        Activity parentActivity2 = fy7Var2.getParentActivity();
                        String M02 = ue6.M0(2131752729, null);
                        int i22 = cy7Var2.b;
                        int i23 = cy7Var2.a + 1;
                        if (cy7Var3 != null) {
                            i14 = cy7Var3.a - 1;
                        }
                        ij.U(parentActivity2, M02, i22, i23, i14, new vhc() { // from class: ey7
                            @Override // vhc
                            public final void a(Object obj4) {
                                byte b4 = b3;
                                cy7 cy7Var4 = cy7Var2;
                                View view3 = view2;
                                fy7 fy7Var3 = fy7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean a0 = fy7Var3.a0();
                                        int intValue = num.intValue();
                                        cy7Var4.a = intValue;
                                        ((xpb) view3).w(cy7.a(intValue), true);
                                        if (a0 != fy7Var3.a0()) {
                                            fy7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var3 = fy7Var3.f;
                                        if (ja7Var3 != null) {
                                            ja7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean a02 = fy7Var3.a0();
                                        int intValue2 = num.intValue();
                                        cy7Var4.b = intValue2;
                                        ((xpb) view3).w(cy7.a(intValue2), true);
                                        if (a02 != fy7Var3.a0()) {
                                            fy7Var3.n.g3.O(true);
                                        }
                                        ja7 ja7Var4 = fy7Var3.f;
                                        if (ja7Var4 != null) {
                                            ja7Var4.run();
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
                            arrayList3.add(new cy7(0, 1439));
                        }
                        fy7Var2.n.g3.O(true);
                        ja7 ja7Var3 = fy7Var2.f;
                        if (ja7Var3 != null) {
                            ja7Var3.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vl4
    public final void g(float f) {
        gq6 gq6Var = (gq6) this.b;
        gkc gkcVar = gq6Var.f1.b;
        if (gkcVar.f != f) {
            gkcVar.f = f;
            gkcVar.c(false);
        }
        gq6Var.G0(gq6Var.d0);
    }

    @Override // wc1
    public final long get() {
        return ((th4) this.b).q();
    }

    @Override // bdb
    public final Bitmap h(BitmapFactory.Options options) {
        rr6 rr6Var = (rr6) this.b;
        String str = rr6Var.i;
        if (str == null) {
            str = rr6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override // fec
    public final void i() {
        zfb zfbVar = (zfb) this.b;
        TextView textView = zfbVar.e1;
        boolean a = zfbVar.t0.a();
        ImageView imageView = zfbVar.d1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // bx4
    public final Object j(Object obj) {
        return Float.valueOf(((vm4) this.b).a / 100.0f);
    }

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                p27 p27Var = (p27) obj;
                if (b17Var.i()) {
                    return cr5.b;
                }
                b17Var.t();
                p27Var.e(b17Var.t, a07Var);
                v27.W(b17Var, a07Var, i, new efa(0));
                return cr5.b;
            default:
                return b17Var.o(a07Var, or5.u((iw6) obj), -1, -9223372036854775807L);
        }
    }

    @Override // l0a
    public final void o(int i) {
        au7 au7Var = (au7) this.b;
        if (au7Var.f == null && !au7Var.h.e()) {
            au7Var.n.c.c();
        }
        au7Var.f();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        tr9 tr9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((cu7) obj).run();
                break;
            case 22:
                iu7 iu7Var = ((fu7) obj).b;
                SparseArray sparseArray = iu7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    gu7 gu7Var = (gu7) sparseArray.valueAt(i2);
                    TLRPC.Document document = gu7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        rr9 rr9Var = iu7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = gu7Var.e;
                        ArrayList arrayList2 = rr9Var.e;
                        if (document2 != null) {
                            if (!rr9Var.f) {
                                rr9Var.f(true);
                                rr9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((qr9) arrayList2.get(i3)).a == null || ((qr9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (gu7Var.g != null && (tr9Var = (tr9) iu7Var.getMediaDataController().a0.get(gu7Var.g)) != null) {
                        tr9Var.c = true;
                        tr9Var.a();
                        int i4 = tr9Var.a;
                        ud4 H = ud4.H(i4);
                        String str = tr9Var.b;
                        H.b(str, false);
                        nv6.d0(i4).k1(str, null, true);
                    }
                    if (gu7Var == iu7Var.H) {
                        iu7Var.N = null;
                        iu7Var.H = (gu7) iu7Var.b.get(0);
                        iu7Var.I = true;
                    }
                    iu7Var.a.remove(gu7Var);
                    iu7Var.c.remove(gu7Var);
                }
                iu7Var.getMediaDataController().A0.h();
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
                    iu7Var.getConnectionsManager().sendRequest(saveringtone, new ag2(b2));
                }
                iu7Var.d0();
                iu7Var.i0();
                iu7Var.e.f();
                hdVar.dismiss();
                break;
            case 27:
                ((f18) obj).a.j2.p();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                wja.r = "";
                wja.w = false;
                wja.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof vrb) {
                            cub.X(((vrb) childAt).getTextView(), etb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                or7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                break;
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((jp6) this.b).c0();
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ka7 ka7Var = (ka7) this.b;
        if (z) {
            long j = i;
            if (ka7Var.s1 != j) {
                ka7Var.s1 = j;
                ka7Var.m1.setText(ka7.A0(j));
            }
            ka7Var.z0(true);
        }
    }

    public /* synthetic */ gp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
