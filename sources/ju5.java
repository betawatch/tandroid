// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ju5 implements ov7 {
    public bb7 E;
    public String F;
    public boolean G;
    public boolean I;
    public final boolean J;
    public TLRPC.User M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
    public TLRPC.VideoSize P;
    public double Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public byte V;
    public final byte W;
    public float X;
    public e a;
    public iu5 b;
    public b32 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = glc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    /* JADX WARN: Multi-variable type inference failed */
    public ju5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            xf4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            xf4.H(i).b(this.x, false);
        }
        iu5 iu5Var = this.b;
        if (iu5Var != null) {
            iu5Var.U();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.E = null;
        if (this.G) {
            this.e.g0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.U = false;
        if (this.w == null && this.x == null && this.E == null) {
            this.a = null;
            this.b = null;
        } else {
            this.G = true;
        }
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        gh0 gh0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        b32 b32Var = this.c;
        if (b32Var == null) {
            b32 b32Var2 = new b32(this.a.getParentActivity(), this.a, this.S, this.T);
            this.c = b32Var2;
            byte b = this.R ? (byte) 2 : (byte) 1;
            iu5 iu5Var = this.b;
            if (iu5Var == null || !iu5Var.y()) {
                gh0Var = null;
            } else {
                iu5 iu5Var2 = this.b;
                Objects.requireNonNull(iu5Var2);
                gh0Var = new gh0(iu5Var2, (byte) 3);
            }
            b32Var2.Z1 = b;
            b32Var2.a2 = gh0Var;
            b32Var2.b2 = false;
            p22 p22Var = b32Var2.H1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
            if (p22Var == null || p22Var == chatAttachAlertPhotoLayout) {
                b32Var2.B2.setVisibility(8);
            }
            byte b2 = b32Var2.Z1;
            ny0 ny0Var = b32Var2.v2;
            if (b2 == 2) {
                ny0Var.setText(ii6.M0(2131752080, null));
            } else {
                ny0Var.setText(ii6.M0(2131752082, null));
            }
            if (chatAttachAlertPhotoLayout != null) {
                b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                chatAttachAlertPhotoLayout.H1 = (b32Var3.Z1 == 0 || b32Var3.G0) ? false : true;
            }
            b32Var = this.c;
            b32Var.d3 = new fu5(this);
            b32Var.V0 = this;
        }
        ny0 ny0Var2 = b32Var.v2;
        byte b3 = this.V;
        if (b3 == 1) {
            ny0Var2.setText(ii6.a0("SetPhotoFor", null, 2131745152, this.M.first_name));
        } else if (b3 == 2) {
            ny0Var2.setText(ii6.a0("SuggestPhotoFor", null, 2131743962, this.M.first_name));
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        iu5 iu5Var;
        e eVar;
        int i3 = sv7.Y1;
        int i4 = sv7.X1;
        int i5 = this.d;
        int i6 = sv7.W1;
        if (i == i6 || i == i4) {
            String str = (String) objArr[0];
            if (str.equals(this.w)) {
                this.w = null;
                if (i == i6) {
                    this.N = (TLRPC.InputFile) objArr[1];
                }
            } else {
                if (!str.equals(this.x)) {
                    return;
                }
                this.x = null;
                if (i == i6) {
                    this.O = (TLRPC.InputFile) objArr[1];
                }
            }
            if (this.w == null && this.x == null && this.E == null) {
                if (i == i6) {
                    this.X = 1.0f;
                }
                sv7.f(i5).n(this, i6);
                sv7.f(i5).n(this, i3);
                sv7.f(i5).n(this, i4);
                if (i == i6 && (iu5Var = this.b) != null) {
                    iu5Var.V(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
                }
                b();
                return;
            }
            return;
        }
        if (i == i3) {
            String str2 = (String) objArr[0];
            String str3 = this.E != null ? this.x : this.w;
            if (this.b == null || !str2.equals(str3)) {
                return;
            }
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            iu5 iu5Var2 = this.b;
            this.X = min;
            iu5Var2.J(min);
            return;
        }
        int i7 = sv7.U1;
        int i8 = sv7.T1;
        int i9 = sv7.b2;
        int i10 = sv7.a2;
        if (i == i10 || i == i9 || i == i8 || i == i7) {
            String str4 = (String) objArr[0];
            this.X = 1.0f;
            if (str4.equals(this.w)) {
                sv7.f(i5).n(this, i10);
                sv7.f(i5).n(this, i9);
                sv7.f(i5).n(this, i8);
                sv7.f(i5).n(this, i7);
                this.w = null;
                if (i == i10 || i == i8) {
                    r(false, st5.H(this.F, null, 800.0f, 800.0f, true), null);
                    return;
                }
                this.e.g0(null);
                iu5 iu5Var3 = this.b;
                if (iu5Var3 != null) {
                    iu5Var3.U();
                    return;
                }
                return;
            }
            return;
        }
        int i11 = sv7.e2;
        int i12 = sv7.d2;
        int i13 = sv7.c2;
        if (i == i11) {
            if (((bb7) objArr[0]) != this.E || this.a == null) {
                return;
            }
            sv7.f(i5).n(this, i13);
            sv7.f(i5).n(this, i11);
            sv7.f(i5).n(this, i12);
            b();
            return;
        }
        if (i != i12) {
            if (i == i13 && ((bb7) objArr[0]) == this.E && (eVar = this.a) != null) {
                this.x = (String) objArr[1];
                eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                return;
            }
            return;
        }
        if (((bb7) objArr[0]) != this.E || this.a == null) {
            return;
        }
        String str5 = (String) objArr[1];
        long longValue = ((Long) objArr[2]).longValue();
        long longValue2 = ((Long) objArr[3]).longValue();
        this.a.getFileLoader().o(str5, false, longValue, longValue2, null);
        if (longValue2 != 0) {
            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
            double d = this.Q;
            if (d > longValue3) {
                this.Q = longValue3;
            } else {
                longValue3 = d;
            }
            Bitmap r = rga.r(str5, (long) (longValue3 * 1000.0d), null, true);
            if (r != null) {
                xf4.H(i5);
                File L = xf4.L(this.n, null, true, true);
                if (L != null) {
                    if (o21.a) {
                        cg4.d("delete file " + L);
                    }
                    L.delete();
                }
                xf4.H(i5);
                File L2 = xf4.L(this.h, null, true, true);
                if (L2 != null) {
                    if (o21.a) {
                        cg4.d("delete file " + L2);
                    }
                    L2.delete();
                }
                this.h = st5.U(r, 800.0f, 800.0f, 80, sv7.q5, sv7.q5);
                TLRPC.PhotoSize U = st5.U(r, 150.0f, 150.0f, 80, sv7.f2, sv7.f2);
                this.n = U;
                if (U != null) {
                    try {
                        xf4.H(i5);
                        st5.z().L(new BitmapDrawable(BitmapFactory.decodeFile(xf4.L(this.n, null, true, true).getAbsolutePath())), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                    } catch (Throwable unused) {
                    }
                }
            }
            sv7.f(i5).n(this, i13);
            sv7.f(i5).n(this, i11);
            sv7.f(i5).n(this, i12);
            this.y = str5;
            this.x = str5;
            this.E = null;
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        bb7 bb7Var;
        boolean z2;
        Bitmap H;
        if (arrayList.isEmpty()) {
            return;
        }
        qga qgaVar = (qga) arrayList.get(0);
        Bitmap bitmap = null;
        if ((qgaVar.o || qgaVar.k != null) && !qgaVar.p) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            bb7Var = new bb7(glc.t0, tL_message, false, false);
            bb7Var.k.attachPath = new File(xf4.A(4), hoa.p() + "_avatar.mp4").getAbsolutePath();
            bb7Var.r0 = qgaVar.k;
            bb7Var.s = qgaVar.v;
            bitmap = st5.H(qgaVar.e, null, 800.0f, 800.0f, true);
        } else {
            String str = qgaVar.c;
            if (str == null) {
                yu6 yu6Var = qgaVar.l;
                if (yu6Var != null) {
                    TLRPC.Photo photo = yu6Var.K;
                    ImageReceiver imageReceiver = this.e;
                    int i = this.d;
                    if (photo != null) {
                        TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
                        if (x != null) {
                            xf4.H(i);
                            File L = xf4.L(x, null, true, true);
                            this.F = L.getAbsolutePath();
                            if (!L.exists()) {
                                xf4.H(i);
                                L = xf4.L(x, null, false, true);
                                if (!L.exists()) {
                                    L = null;
                                }
                            }
                            if (L != null) {
                                H = st5.H(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                sv7.f(i).a(this, sv7.a2);
                                sv7.f(i).a(this, sv7.b2);
                                this.w = xf4.s(null, x.location);
                                imageReceiver.d0(tt5.i(x, qgaVar.l.K), null, null, "jpg", null, 1);
                            }
                        }
                        H = null;
                    } else if (yu6Var.C != null) {
                        File file = new File(xf4.A(4), Utilities.a(qgaVar.l.C) + "." + st5.x(qgaVar.l.C, "jpg"));
                        this.F = file.getAbsolutePath();
                        if (!file.exists() || file.length() == 0) {
                            this.w = qgaVar.l.C;
                            sv7.f(i).a(this, sv7.T1);
                            sv7.f(i).a(this, sv7.U1);
                            imageReceiver.e0(qgaVar.l.C, null, null, "jpg", 1L);
                        } else {
                            H = st5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                        }
                    }
                }
                z2 = z;
                bb7Var = null;
                r(z2, bitmap, bb7Var);
            }
            H = st5.H(str, null, 800.0f, 800.0f, true);
            bb7Var = null;
            bitmap = H;
        }
        z2 = z;
        r(z2, bitmap, bb7Var);
    }

    public final boolean f(Dialog dialog) {
        b32 b32Var = this.c;
        if (b32Var == null || dialog != b32Var) {
            return false;
        }
        b32Var.p1.r0(false);
        this.c.d();
        this.c.p1.B0(true);
        return true;
    }

    public final boolean g() {
        return (this.w == null && this.x == null && this.E == null) ? false : true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d();
                b32 b32Var = this.c;
                if (b32Var != null) {
                    b32Var.p1.G0(i, intent, this.f);
                }
                this.f = null;
                return;
            }
            byte b = 13;
            if (i == 13) {
                this.a.getParentActivity().overridePendingTransition(R.anim.alpha_in, R.anim.alpha_out);
                PhotoViewer.r0().T1(null, this.a, null);
                o(this.f, null, bm.O0(this.f), false);
                bm.e(this.f);
                this.f = null;
                return;
            }
            if (i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                bm.f3(new sj5(this, intent.getData(), b));
                return;
            }
            if (i == 15) {
                p(this.f, null, true);
                bm.e(this.f);
                this.f = null;
            }
        }
    }

    public final void i() {
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        b32 b32Var = this.c;
        if (b32Var != null) {
            if (i == 17) {
                b32Var.p1.l0(false);
                this.c.p1.p0();
            } else if (i == 4) {
                b32Var.p1.p0();
            }
        }
    }

    public final void k() {
        b32 b32Var = this.c;
        if (b32Var != null) {
            b32Var.G0();
        }
    }

    public final void l() {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        try {
            if (this.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                this.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                return;
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            File r0 = bm.r0(null, false);
            if (r0 != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Activity parentActivity = this.a.getParentActivity();
                    a.d();
                    intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                    intent.addFlags(2);
                    intent.addFlags(1);
                } else {
                    intent.putExtra("output", Uri.fromFile(r0));
                }
                this.f = r0.getAbsolutePath();
            }
            this.a.startActivityForResult(intent, 13);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void m() {
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        if (Build.VERSION.SDK_INT < 33 || parentActivity == null) {
            if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, sv7.g2);
                return;
            }
        } else if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, sv7.g2);
            return;
        }
        ng8 ng8Var = new ng8(this.R ? 3 : 1, false, false, null);
        ng8Var.F = this.K;
        ng8Var.Y = new pd3(this, (byte) 15);
        this.a.presentFragment(ng8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        py0 py0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        this.U = false;
        this.V = i;
        boolean z2 = this.H;
        e eVar2 = this.a;
        if (z2) {
            if (eVar2 == null || eVar2.getParentActivity() == null) {
                return;
            }
            d();
            b32 b32Var = this.c;
            b32Var.Y2 = this.I;
            b32Var.X0(1, false);
            this.c.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            this.c.v0();
            b32 b32Var2 = this.c;
            b32Var2.R = onDismissListener;
            byte b2 = this.V;
            if (b2 != 0) {
                b32Var2.R0 = new hu5(b2, this.M);
            }
            this.a.showDialog(b32Var2);
            return;
        }
        vy0 i2 = dt8.i(eVar2.getParentActivity(), false, 1, null);
        if (i == 1) {
            i2.O = ii6.a0("SetPhotoFor", null, 2131745152, this.M.first_name);
            i2.P = true;
        } else if (i == 2) {
            i2.O = ii6.a0("SuggestPhotoFor", null, 2131743962, this.M.first_name);
            i2.P = true;
        } else {
            i2.O = ii6.M0(2131752082, null);
            i2.P = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        o40.t(null, 2131752072, arrayList, R.drawable.msg_camera, arrayList2);
        arrayList3.add(0);
        if (this.R) {
            o40.t(null, 2131752079, arrayList, R.drawable.msg_video, arrayList2);
            arrayList3.add(4);
        }
        o40.t(null, 2131752087, arrayList, R.drawable.msg_photos, arrayList2);
        arrayList3.add(1);
        if (this.K) {
            o40.t(null, 2131752085, arrayList, R.drawable.msg_search, arrayList2);
            arrayList3.add(2);
        }
        if (z) {
            o40.t(null, 2131751473, arrayList, R.drawable.msg_delete, arrayList2);
            arrayList3.add(3);
        }
        int[] iArr = new int[arrayList2.size()];
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        eu5 eu5Var = new eu5(this, arrayList3, runnable, b);
        i2.L = charSequenceArr;
        i2.M = iArr;
        i2.K = eu5Var;
        i2.G0 = onDismissListener;
        ArrayList arrayList4 = i2.v0;
        this.a.showDialog(i2);
        if (z) {
            int size2 = arrayList.size() - 1;
            int i4 = eyb.k7;
            int v0 = eyb.v0(null, i4, false);
            int i5 = eyb.j7;
            i2.s0(size2, v0, eyb.v0(null, i5, false));
            int size3 = arrayList.size() - 1;
            if (size3 < 0 || size3 >= arrayList4.size() || (py0Var = (py0) arrayList4.get(size3)) == null || py0Var.getTextView() == null || py0Var.getImageView() == null) {
                return;
            }
            gzb.X(py0Var.getTextView(), i4, null);
            gzb.s(py0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        uu6 uu6Var = new uu6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        uu6Var.m(pair);
        uu6Var.b = z;
        uu6Var.c = str2;
        arrayList.add(uu6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new gu5(this, arrayList), null);
        PhotoViewer.r0().Q = true;
    }

    public final void p(String str, String str2, boolean z) {
        o(str, str2, new Pair(0, 0), z);
    }

    public final void q() {
        if (this.a == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ai8 ai8Var = new ai8(0, null, hashMap, arrayList, 1, false, null, this.S);
        wl4 wl4Var = new wl4();
        wl4Var.d = this;
        wl4Var.b = hashMap;
        wl4Var.c = arrayList;
        ai8Var.t0 = wl4Var;
        ai8Var.l0(1, false);
        ai8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(ai8Var);
        } else {
            eVar.presentFragment(ai8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, bb7 bb7Var) {
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            this.P = bb7Var == null ? null : bb7Var.s;
            this.h = st5.U(bitmap, 800.0f, 800.0f, 80, sv7.q5, sv7.q5);
            TLRPC.PhotoSize U = st5.U(bitmap, 150.0f, 150.0f, 80, sv7.f2, sv7.f2);
            this.n = U;
            if (U != null) {
                try {
                    xf4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(xf4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    st5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                glc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(xf4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = qs9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (bb7Var == null || bb7Var.r0 == null) {
                        iu5 iu5Var = this.b;
                        if (iu5Var != null) {
                            iu5Var.P(z, false);
                        }
                        this.s = false;
                    } else {
                        if (this.J && !mj7.s1(this.d).n4.M0.f) {
                            iu5 iu5Var2 = this.b;
                            if (iu5Var2 != null) {
                                iu5Var2.P(z, true);
                            }
                            iu5 iu5Var3 = this.b;
                            if (iu5Var3 != null) {
                                iu5Var3.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.V(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = bb7Var;
                        zoc zocVar = bb7Var.r0;
                        long j = zocVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (zocVar.c - j) / 1000000.0d;
                        zocVar.Y = false;
                        sv7.f(this.d).a(this, sv7.c2);
                        sv7.f(this.d).a(this, sv7.e2);
                        sv7.f(this.d).a(this, sv7.d2);
                        MediaController.y().e0(bb7Var, true, true, false);
                        this.w = null;
                        iu5 iu5Var4 = this.b;
                        if (iu5Var4 != null) {
                            iu5Var4.P(z, true);
                        }
                        this.s = true;
                    }
                    sv7.f(this.d).a(this, sv7.W1);
                    sv7.f(this.d).a(this, sv7.Y1);
                    sv7.f(this.d).a(this, sv7.X1);
                    if (this.w != null) {
                        xf4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                iu5 iu5Var5 = this.b;
                if (iu5Var5 != null) {
                    iu5Var5.V(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(uu6 uu6Var) {
        Bitmap H;
        String str = uu6Var.h;
        if (str == null) {
            str = uu6Var.I;
        }
        bb7 bb7Var = null;
        if ((uu6Var.b || uu6Var.s != null) && !uu6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            bb7 bb7Var2 = new bb7(glc.t0, tL_message, false, false);
            bb7Var2.k.attachPath = new File(xf4.A(4), hoa.p() + "_avatar.mp4").getAbsolutePath();
            bb7Var2.r0 = uu6Var.s;
            bb7Var2.s = uu6Var.S;
            H = st5.H(uu6Var.c, null, 800.0f, 800.0f, true);
            bb7Var = bb7Var2;
        } else {
            H = st5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, bb7Var);
    }
}
