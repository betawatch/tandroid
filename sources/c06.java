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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c06 implements m28 {
    public hh7 H;
    public String I;
    public boolean J;
    public boolean L;
    public final boolean M;
    public TLRPC.User P;
    public TLRPC.InputFile Q;
    public TLRPC.InputFile R;
    public TLRPC.VideoSize S;
    public double T;
    public final boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public byte Y;
    public final byte Z;
    public e a;
    public float a0;
    public b06 b;
    public s42 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = aee.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    /* JADX WARN: Multi-variable type inference failed */
    public c06(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            gk4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            gk4.I(i).b(this.x, false);
        }
        b06 b06Var = this.b;
        if (b06Var != null) {
            b06Var.a0();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.H = null;
        if (this.J) {
            this.e.f0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.X = false;
        if (this.w == null && this.x == null && this.H == null) {
            this.a = null;
            this.b = null;
        } else {
            this.J = true;
        }
        s42 s42Var = this.c;
        if (s42Var != null) {
            s42Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        pi0 pi0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        s42 s42Var = this.c;
        if (s42Var == null) {
            s42 s42Var2 = new s42(this.a.getParentActivity(), this.a, this.V, this.W);
            this.c = s42Var2;
            byte b = this.U ? (byte) 2 : (byte) 1;
            b06 b06Var = this.b;
            if (b06Var == null || !b06Var.A()) {
                pi0Var = null;
            } else {
                b06 b06Var2 = this.b;
                Objects.requireNonNull(b06Var2);
                pi0Var = new pi0(b06Var2, (byte) 3);
            }
            s42Var2.c2 = b;
            s42Var2.d2 = pi0Var;
            s42Var2.e2 = false;
            g42 g42Var = s42Var2.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var2.s1;
            if (g42Var == null || g42Var == chatAttachAlertPhotoLayout) {
                s42Var2.E2.setVisibility(8);
            }
            byte b2 = s42Var2.c2;
            vz0 vz0Var = s42Var2.y2;
            if (b2 == 2) {
                vz0Var.setText(oo6.M0(2131752044, null));
            } else {
                vz0Var.setText(oo6.M0(2131752046, null));
            }
            if (chatAttachAlertPhotoLayout != null) {
                s42 s42Var3 = chatAttachAlertPhotoLayout.d;
                chatAttachAlertPhotoLayout.E1 = (s42Var3.c2 == 0 || s42Var3.J0) ? false : true;
            }
            s42Var = this.c;
            s42Var.g3 = new yz5(this);
            s42Var.Y0 = this;
        }
        vz0 vz0Var2 = s42Var.y2;
        byte b3 = this.Y;
        if (b3 == 1) {
            vz0Var2.setText(oo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name));
        } else if (b3 == 2) {
            vz0Var2.setText(oo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name));
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b06 b06Var;
        e eVar;
        int i3 = q28.Y1;
        int i4 = q28.X1;
        int i5 = this.d;
        int i6 = q28.W1;
        if (i == i6 || i == i4) {
            String str = (String) objArr[0];
            if (str.equals(this.w)) {
                this.w = null;
                if (i == i6) {
                    this.Q = (TLRPC.InputFile) objArr[1];
                }
            } else {
                if (!str.equals(this.x)) {
                    return;
                }
                this.x = null;
                if (i == i6) {
                    this.R = (TLRPC.InputFile) objArr[1];
                }
            }
            if (this.w == null && this.x == null && this.H == null) {
                if (i == i6) {
                    this.a0 = 1.0f;
                }
                q28.f(i5).n(this, i6);
                q28.f(i5).n(this, i3);
                q28.f(i5).n(this, i4);
                if (i == i6 && (b06Var = this.b) != null) {
                    b06Var.b0(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
                }
                b();
                return;
            }
            return;
        }
        if (i == i3) {
            String str2 = (String) objArr[0];
            String str3 = this.H != null ? this.x : this.w;
            if (this.b == null || !str2.equals(str3)) {
                return;
            }
            float min = Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue());
            b06 b06Var2 = this.b;
            this.a0 = min;
            b06Var2.L(min);
            return;
        }
        int i7 = q28.U1;
        int i8 = q28.T1;
        int i9 = q28.b2;
        int i10 = q28.a2;
        if (i == i10 || i == i9 || i == i8 || i == i7) {
            String str4 = (String) objArr[0];
            this.a0 = 1.0f;
            if (str4.equals(this.w)) {
                q28.f(i5).n(this, i10);
                q28.f(i5).n(this, i9);
                q28.f(i5).n(this, i8);
                q28.f(i5).n(this, i7);
                this.w = null;
                if (i == i10 || i == i8) {
                    r(false, lz5.H(this.I, null, 800.0f, 800.0f, true), null);
                    return;
                }
                this.e.f0(null);
                b06 b06Var3 = this.b;
                if (b06Var3 != null) {
                    b06Var3.a0();
                    return;
                }
                return;
            }
            return;
        }
        int i11 = q28.e2;
        int i12 = q28.d2;
        int i13 = q28.c2;
        if (i == i11) {
            if (((hh7) objArr[0]) != this.H || this.a == null) {
                return;
            }
            q28.f(i5).n(this, i13);
            q28.f(i5).n(this, i11);
            q28.f(i5).n(this, i12);
            b();
            return;
        }
        if (i != i12) {
            if (i == i13 && ((hh7) objArr[0]) == this.H && (eVar = this.a) != null) {
                this.x = (String) objArr[1];
                eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                return;
            }
            return;
        }
        if (((hh7) objArr[0]) != this.H || this.a == null) {
            return;
        }
        String str5 = (String) objArr[1];
        long longValue = ((Long) objArr[2]).longValue();
        long longValue2 = ((Long) objArr[3]).longValue();
        this.a.getFileLoader().p(str5, false, longValue, longValue2, null);
        if (longValue2 != 0) {
            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
            double d = this.T;
            if (d > longValue3) {
                this.T = longValue3;
            } else {
                longValue3 = d;
            }
            Bitmap r = xoa.r(str5, (long) (longValue3 * 1000.0d), null, true);
            if (r != null) {
                gk4.I(i5);
                File M = gk4.M(this.n, null, true, true);
                if (M != null) {
                    if (z31.a) {
                        lk4.d("delete file " + M);
                    }
                    M.delete();
                }
                gk4.I(i5);
                File M2 = gk4.M(this.h, null, true, true);
                if (M2 != null) {
                    if (z31.a) {
                        lk4.d("delete file " + M2);
                    }
                    M2.delete();
                }
                this.h = lz5.U(r, 800.0f, 800.0f, 80, q28.q5, q28.q5);
                TLRPC.PhotoSize U = lz5.U(r, 150.0f, 150.0f, 80, q28.f2, q28.f2);
                this.n = U;
                if (U != null) {
                    try {
                        gk4.I(i5);
                        lz5.z().L(new BitmapDrawable(BitmapFactory.decodeFile(gk4.M(this.n, null, true, true).getAbsolutePath())), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                    } catch (Throwable unused) {
                    }
                }
            }
            q28.f(i5).n(this, i13);
            q28.f(i5).n(this, i11);
            q28.f(i5).n(this, i12);
            this.y = str5;
            this.x = str5;
            this.H = null;
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        hh7 hh7Var;
        boolean z2;
        Bitmap H;
        if (arrayList.isEmpty()) {
            return;
        }
        woa woaVar = (woa) arrayList.get(0);
        Bitmap bitmap = null;
        if ((woaVar.o || woaVar.k != null) && !woaVar.p) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            hh7Var = new hh7(aee.w0, tL_message, false, false);
            hh7Var.k.attachPath = new File(gk4.B(4), pwa.p() + "_avatar.mp4").getAbsolutePath();
            hh7Var.r0 = woaVar.k;
            hh7Var.s = woaVar.v;
            bitmap = lz5.H(woaVar.e, null, 800.0f, 800.0f, true);
        } else {
            String str = woaVar.c;
            if (str == null) {
                j17 j17Var = woaVar.l;
                if (j17Var != null) {
                    TLRPC.Photo photo = j17Var.K;
                    ImageReceiver imageReceiver = this.e;
                    int i = this.d;
                    if (photo != null) {
                        TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), false, null, false);
                        if (y != null) {
                            gk4.I(i);
                            File M = gk4.M(y, null, true, true);
                            this.I = M.getAbsolutePath();
                            if (!M.exists()) {
                                gk4.I(i);
                                M = gk4.M(y, null, false, true);
                                if (!M.exists()) {
                                    M = null;
                                }
                            }
                            if (M != null) {
                                H = lz5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                q28.f(i).a(this, q28.a2);
                                q28.f(i).a(this, q28.b2);
                                this.w = gk4.t(null, y.location);
                                imageReceiver.c0(mz5.i(y, woaVar.l.K), null, null, "jpg", null, 1);
                            }
                        }
                        H = null;
                    } else if (j17Var.C != null) {
                        File file = new File(gk4.B(4), Utilities.a(woaVar.l.C) + "." + lz5.x(woaVar.l.C, "jpg"));
                        this.I = file.getAbsolutePath();
                        if (!file.exists() || file.length() == 0) {
                            this.w = woaVar.l.C;
                            q28.f(i).a(this, q28.T1);
                            q28.f(i).a(this, q28.U1);
                            imageReceiver.d0(woaVar.l.C, null, null, "jpg", 1L);
                        } else {
                            H = lz5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                        }
                    }
                }
                z2 = z;
                hh7Var = null;
                r(z2, bitmap, hh7Var);
            }
            H = lz5.H(str, null, 800.0f, 800.0f, true);
            hh7Var = null;
            bitmap = H;
        }
        z2 = z;
        r(z2, bitmap, hh7Var);
    }

    public final boolean f(Dialog dialog) {
        s42 s42Var = this.c;
        if (s42Var == null || dialog != s42Var) {
            return false;
        }
        s42Var.s1.r0(false);
        this.c.d();
        this.c.s1.A0(true);
        return true;
    }

    public final boolean g() {
        return (this.w == null && this.x == null && this.H == null) ? false : true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d();
                s42 s42Var = this.c;
                if (s42Var != null) {
                    s42Var.s1.F0(i, intent, this.f);
                }
                this.f = null;
                return;
            }
            if (i == 13) {
                this.a.getParentActivity().overridePendingTransition(R.anim.alpha_in, R.anim.alpha_out);
                PhotoViewer.s0().U1(null, this.a, null);
                o(this.f, null, an.P0(this.f), false);
                an.e(this.f);
                this.f = null;
                return;
            }
            if (i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                an.h3(new xe5(this, intent.getData(), (byte) 22));
                return;
            }
            if (i == 15) {
                p(this.f, null, true);
                an.e(this.f);
                this.f = null;
            }
        }
    }

    public final void i() {
        s42 s42Var = this.c;
        if (s42Var != null) {
            s42Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        s42 s42Var = this.c;
        if (s42Var != null) {
            if (i == 17) {
                s42Var.s1.l0(false);
                this.c.s1.p0();
            } else if (i == 4) {
                s42Var.s1.p0();
            }
        }
    }

    public final void k() {
        s42 s42Var = this.c;
        if (s42Var != null) {
            s42Var.G0();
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
            File r0 = an.r0(null, false);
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
            lk4.g(e, true);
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
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, q28.g2);
                return;
            }
        } else if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, q28.g2);
            return;
        }
        nn8 nn8Var = new nn8(this.U ? 3 : 1, false, false, null);
        nn8Var.I = this.N;
        nn8Var.b0 = new yo4((Object) this, (byte) 9);
        this.a.presentFragment(nn8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        xz0 xz0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        this.X = false;
        this.Y = i;
        boolean z2 = this.K;
        e eVar2 = this.a;
        if (z2) {
            if (eVar2 == null || eVar2.getParentActivity() == null) {
                return;
            }
            d();
            s42 s42Var = this.c;
            s42Var.b3 = this.L;
            s42Var.X0(1, false);
            this.c.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.c.v0();
            s42 s42Var2 = this.c;
            s42Var2.U = onDismissListener;
            byte b2 = this.Y;
            if (b2 != 0) {
                s42Var2.U0 = new a06(b2, this.P);
            }
            this.a.showDialog(s42Var2);
            return;
        }
        d01 j = g09.j(eVar2.getParentActivity(), false, 1, null);
        if (i == 1) {
            j.R = oo6.a0("SetPhotoFor", null, 2131745074, this.P.first_name);
            j.S = true;
        } else if (i == 2) {
            j.R = oo6.a0("SuggestPhotoFor", null, 2131743855, this.P.first_name);
            j.S = true;
        } else {
            j.R = oo6.M0(2131752046, null);
            j.S = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        w50.t(null, 2131752036, arrayList, R.drawable.msg_camera, arrayList2);
        arrayList3.add(0);
        if (this.U) {
            w50.t(null, 2131752043, arrayList, R.drawable.msg_video, arrayList2);
            arrayList3.add(4);
        }
        w50.t(null, 2131752051, arrayList, R.drawable.msg_photos, arrayList2);
        arrayList3.add(1);
        if (this.N) {
            w50.t(null, 2131752049, arrayList, R.drawable.msg_search, arrayList2);
            arrayList3.add(2);
        }
        if (z) {
            w50.t(null, 2131751437, arrayList, R.drawable.msg_delete, arrayList2);
            arrayList3.add(3);
        }
        int[] iArr = new int[arrayList2.size()];
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        xz5 xz5Var = new xz5(this, arrayList3, runnable, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = xz5Var;
        j.J0 = onDismissListener;
        this.a.showDialog(j);
        if (z) {
            int size2 = arrayList.size() - 1;
            int i3 = fqd.k7;
            int v0 = fqd.v0(null, i3, false);
            int i4 = fqd.j7;
            j.t0(size2, v0, fqd.v0(null, i4, false));
            int size3 = arrayList.size() - 1;
            if (size3 < 0 || size3 >= j.y0.size() || (xz0Var = (xz0) j.y0.get(size3)) == null || xz0Var.getTextView() == null || xz0Var.getImageView() == null) {
                return;
            }
            hrd.X(xz0Var.getTextView(), i3, null);
            hrd.s(xz0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        f17 f17Var = new f17(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        f17Var.m(pair);
        f17Var.b = z;
        f17Var.c = str2;
        arrayList.add(f17Var);
        PhotoViewer.s0().U1(null, this.a, null);
        PhotoViewer.s0().p1(arrayList, 0, 1, false, new zz5(this, arrayList), null);
        PhotoViewer.s0().T = true;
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
        bp8 bp8Var = new bp8(0, null, hashMap, arrayList, 1, false, null, this.V);
        lq4 lq4Var = new lq4();
        lq4Var.d = this;
        lq4Var.b = hashMap;
        lq4Var.c = arrayList;
        bp8Var.w0 = lq4Var;
        bp8Var.s0(1, false);
        bp8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(bp8Var);
        } else {
            eVar.presentFragment(bp8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, hh7 hh7Var) {
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            this.S = hh7Var == null ? null : hh7Var.s;
            this.h = lz5.U(bitmap, 800.0f, 800.0f, 80, q28.q5, q28.q5);
            TLRPC.PhotoSize U = lz5.U(bitmap, 150.0f, 150.0f, 80, q28.f2, q28.f2);
            this.n = U;
            if (U != null) {
                try {
                    gk4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(gk4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    lz5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                aee.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(gk4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = uwb.j(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (hh7Var == null || hh7Var.r0 == null) {
                        b06 b06Var = this.b;
                        if (b06Var != null) {
                            b06Var.U(z, false);
                        }
                        this.s = false;
                    } else {
                        if (this.M && !wp7.w1(this.d).r4.T0.f) {
                            b06 b06Var2 = this.b;
                            if (b06Var2 != null) {
                                b06Var2.U(z, true);
                            }
                            b06 b06Var3 = this.b;
                            if (b06Var3 != null) {
                                b06Var3.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.b0(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = hh7Var;
                        die dieVar = hh7Var.r0;
                        long j = dieVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (dieVar.c - j) / 1000000.0d;
                        dieVar.Z = false;
                        q28.f(this.d).a(this, q28.c2);
                        q28.f(this.d).a(this, q28.e2);
                        q28.f(this.d).a(this, q28.d2);
                        MediaController.x().e0(hh7Var, true, true, false);
                        this.w = null;
                        b06 b06Var4 = this.b;
                        if (b06Var4 != null) {
                            b06Var4.U(z, true);
                        }
                        this.s = true;
                    }
                    q28.f(this.d).a(this, q28.W1);
                    q28.f(this.d).a(this, q28.Y1);
                    q28.f(this.d).a(this, q28.X1);
                    if (this.w != null) {
                        gk4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                b06 b06Var5 = this.b;
                if (b06Var5 != null) {
                    b06Var5.b0(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(f17 f17Var) {
        Bitmap H;
        String str = f17Var.h;
        if (str == null) {
            str = f17Var.I;
        }
        hh7 hh7Var = null;
        if ((f17Var.b || f17Var.s != null) && !f17Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            hh7 hh7Var2 = new hh7(aee.w0, tL_message, false, false);
            hh7Var2.k.attachPath = new File(gk4.B(4), pwa.p() + "_avatar.mp4").getAbsolutePath();
            hh7Var2.r0 = f17Var.s;
            hh7Var2.s = f17Var.S;
            H = lz5.H(f17Var.c, null, 800.0f, 800.0f, true);
            hh7Var = hh7Var2;
        } else {
            H = lz5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, hh7Var);
    }
}
