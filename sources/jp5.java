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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jp5 implements fq7 {
    public n57 H;
    public String I;
    public boolean J;
    public boolean L;
    public final boolean M;
    public w8d P;
    public qzb Q;
    public qzb R;
    public hbd S;
    public double T;
    public final boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public byte Y;
    public final byte Z;
    public e a;
    public float a0;
    public ip5 b;
    public f12 c;
    public String f;
    public qnc h;
    public qnc n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = yhf.w0;
    public boolean K = true;
    public boolean N = true;
    public boolean O = true;
    public final ImageReceiver e = new ImageReceiver(null);

    /* JADX WARN: Multi-variable type inference failed */
    public jp5(int i, boolean z, boolean z2) {
        this.U = z;
        this.M = z2;
        this.Z = i;
    }

    public final void a() {
        this.X = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            sc4.I(i).b(this.w, false);
        }
        if (this.x != null) {
            sc4.I(i).b(this.x, false);
        }
        ip5 ip5Var = this.b;
        if (ip5Var != null) {
            ip5Var.b0();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.H = null;
        if (this.J) {
            this.e.e0(null);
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
        f12 f12Var = this.c;
        if (f12Var != null) {
            f12Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        ph0 ph0Var;
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        f12 f12Var = this.c;
        if (f12Var == null) {
            f12 f12Var2 = new f12(this.a.getParentActivity(), this.a, this.V, this.W);
            this.c = f12Var2;
            byte b = this.U ? (byte) 2 : (byte) 1;
            ip5 ip5Var = this.b;
            if (ip5Var == null || !ip5Var.A()) {
                ph0Var = null;
            } else {
                ip5 ip5Var2 = this.b;
                Objects.requireNonNull(ip5Var2);
                ph0Var = new ph0(ip5Var2, (byte) 3);
            }
            f12Var2.c2 = b;
            f12Var2.d2 = ph0Var;
            f12Var2.e2 = false;
            t02 t02Var = f12Var2.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var2.s1;
            if (t02Var == null || t02Var == chatAttachAlertPhotoLayout) {
                f12Var2.E2.setVisibility(8);
            }
            byte b2 = f12Var2.c2;
            fy0 fy0Var = f12Var2.y2;
            if (b2 == 2) {
                fy0Var.setText(md6.M0(2131752044, null));
            } else {
                fy0Var.setText(md6.M0(2131752046, null));
            }
            if (chatAttachAlertPhotoLayout != null) {
                f12 f12Var3 = chatAttachAlertPhotoLayout.d;
                chatAttachAlertPhotoLayout.E1 = (f12Var3.c2 == 0 || f12Var3.J0) ? false : true;
            }
            f12Var = this.c;
            f12Var.g3 = new o53((Object) this, (byte) 20);
            f12Var.Y0 = this;
        }
        fy0 fy0Var2 = f12Var.y2;
        byte b3 = this.Y;
        if (b3 == 1) {
            fy0Var2.setText(md6.a0("SetPhotoFor", null, 2131745041, this.P.first_name));
        } else if (b3 == 2) {
            fy0Var2.setText(md6.a0("SuggestPhotoFor", null, 2131743757, this.P.first_name));
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ip5 ip5Var;
        e eVar;
        int i3 = jq7.Y1;
        int i4 = jq7.X1;
        int i5 = this.d;
        int i6 = jq7.W1;
        if (i == i6 || i == i4) {
            String str = (String) objArr[0];
            if (str.equals(this.w)) {
                this.w = null;
                if (i == i6) {
                    this.Q = (qzb) objArr[1];
                }
            } else {
                if (!str.equals(this.x)) {
                    return;
                }
                this.x = null;
                if (i == i6) {
                    this.R = (qzb) objArr[1];
                }
            }
            if (this.w == null && this.x == null && this.H == null) {
                if (i == i6) {
                    this.a0 = 1.0f;
                }
                jq7.f(i5).n(this, i6);
                jq7.f(i5).n(this, i3);
                jq7.f(i5).n(this, i4);
                if (i == i6 && (ip5Var = this.b) != null) {
                    ip5Var.N(this.Q, this.R, this.T, this.y, this.h, this.n, this.s, this.S);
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
            ip5 ip5Var2 = this.b;
            this.a0 = min;
            ip5Var2.M(min);
            return;
        }
        int i7 = jq7.U1;
        int i8 = jq7.T1;
        int i9 = jq7.b2;
        int i10 = jq7.a2;
        if (i == i10 || i == i9 || i == i8 || i == i7) {
            String str4 = (String) objArr[0];
            this.a0 = 1.0f;
            if (str4.equals(this.w)) {
                jq7.f(i5).n(this, i10);
                jq7.f(i5).n(this, i9);
                jq7.f(i5).n(this, i8);
                jq7.f(i5).n(this, i7);
                this.w = null;
                if (i == i10 || i == i8) {
                    r(false, uo5.H(this.I, null, 800.0f, 800.0f, true), null);
                    return;
                }
                this.e.e0(null);
                ip5 ip5Var3 = this.b;
                if (ip5Var3 != null) {
                    ip5Var3.b0();
                    return;
                }
                return;
            }
            return;
        }
        int i11 = jq7.e2;
        int i12 = jq7.d2;
        int i13 = jq7.c2;
        if (i == i11) {
            if (((n57) objArr[0]) != this.H || this.a == null) {
                return;
            }
            jq7.f(i5).n(this, i13);
            jq7.f(i5).n(this, i11);
            jq7.f(i5).n(this, i12);
            b();
            return;
        }
        if (i != i12) {
            if (i == i13 && ((n57) objArr[0]) == this.H && (eVar = this.a) != null) {
                this.x = (String) objArr[1];
                eVar.getFileLoader().j0(this.x, false, false, (int) this.H.r0.q, 33554432, false);
                return;
            }
            return;
        }
        if (((n57) objArr[0]) != this.H || this.a == null) {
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
            Bitmap r = u6a.r(str5, (long) (longValue3 * 1000.0d), null, true);
            if (r != null) {
                sc4.I(i5);
                File M = sc4.M(this.n, null, true, true);
                if (M != null) {
                    if (i21.a) {
                        xc4.d("delete file " + M);
                    }
                    M.delete();
                }
                sc4.I(i5);
                File M2 = sc4.M(this.h, null, true, true);
                if (M2 != null) {
                    if (i21.a) {
                        xc4.d("delete file " + M2);
                    }
                    M2.delete();
                }
                this.h = uo5.V(r, 800.0f, 800.0f, 80, jq7.q5, jq7.q5);
                qnc V = uo5.V(r, 150.0f, 150.0f, 80, jq7.f2, jq7.f2);
                this.n = V;
                if (V != null) {
                    try {
                        sc4.I(i5);
                        uo5.z().L(new BitmapDrawable(BitmapFactory.decodeFile(sc4.M(this.n, null, true, true).getAbsolutePath())), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                    } catch (Throwable unused) {
                    }
                }
            }
            jq7.f(i5).n(this, i13);
            jq7.f(i5).n(this, i11);
            jq7.f(i5).n(this, i12);
            this.y = str5;
            this.x = str5;
            this.H = null;
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        n57 n57Var;
        boolean z2;
        Bitmap H;
        if (arrayList.isEmpty()) {
            return;
        }
        t6a t6aVar = (t6a) arrayList.get(0);
        Bitmap bitmap = null;
        if ((t6aVar.o || t6aVar.k != null) && !t6aVar.p) {
            lgc lgcVar = new lgc();
            lgcVar.id = 0;
            lgcVar.message = "";
            lgcVar.media = new nec();
            lgcVar.action = new eac();
            lgcVar.dialog_id = 0L;
            n57Var = new n57(yhf.w0, lgcVar, false, false);
            n57Var.k.attachPath = new File(sc4.B(4), yda.p() + "_avatar.mp4").getAbsolutePath();
            n57Var.r0 = t6aVar.k;
            n57Var.s = t6aVar.v;
            bitmap = uo5.H(t6aVar.e, null, 800.0f, 800.0f, true);
        } else {
            String str = t6aVar.c;
            if (str == null) {
                zp6 zp6Var = t6aVar.l;
                if (zp6Var != null) {
                    TLRPC.Photo photo = zp6Var.K;
                    ImageReceiver imageReceiver = this.e;
                    int i = this.d;
                    if (photo != null) {
                        qnc y = sc4.y(photo.sizes, pm.b1(false), false, null, false);
                        if (y != null) {
                            sc4.I(i);
                            File M = sc4.M(y, null, true, true);
                            this.I = M.getAbsolutePath();
                            if (!M.exists()) {
                                sc4.I(i);
                                M = sc4.M(y, null, false, true);
                                if (!M.exists()) {
                                    M = null;
                                }
                            }
                            if (M != null) {
                                H = uo5.H(M.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                jq7.f(i).a(this, jq7.a2);
                                jq7.f(i).a(this, jq7.b2);
                                this.w = sc4.t(null, y.location);
                                imageReceiver.b0(vo5.h(y, t6aVar.l.K), null, null, "jpg", null, 1);
                            }
                        }
                        H = null;
                    } else if (zp6Var.C != null) {
                        File file = new File(sc4.B(4), Utilities.a(t6aVar.l.C) + "." + uo5.x(t6aVar.l.C, "jpg"));
                        this.I = file.getAbsolutePath();
                        if (!file.exists() || file.length() == 0) {
                            this.w = t6aVar.l.C;
                            jq7.f(i).a(this, jq7.T1);
                            jq7.f(i).a(this, jq7.U1);
                            imageReceiver.c0(t6aVar.l.C, null, null, "jpg", 1L);
                        } else {
                            H = uo5.H(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                        }
                    }
                }
                z2 = z;
                n57Var = null;
                r(z2, bitmap, n57Var);
            }
            H = uo5.H(str, null, 800.0f, 800.0f, true);
            n57Var = null;
            bitmap = H;
        }
        z2 = z;
        r(z2, bitmap, n57Var);
    }

    public final boolean f(Dialog dialog) {
        f12 f12Var = this.c;
        if (f12Var == null || dialog != f12Var) {
            return false;
        }
        f12Var.s1.r0(false);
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
                f12 f12Var = this.c;
                if (f12Var != null) {
                    f12Var.s1.F0(i, intent, this.f);
                }
                this.f = null;
                return;
            }
            if (i == 13) {
                this.a.getParentActivity().overridePendingTransition(R.anim.alpha_in, R.anim.alpha_out);
                PhotoViewer.s0().U1(null, this.a, null);
                o(this.f, null, pm.P0(this.f), false);
                pm.e(this.f);
                this.f = null;
                return;
            }
            if (i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                pm.h3(new f65(this, intent.getData(), (byte) 22));
                return;
            }
            if (i == 15) {
                p(this.f, null, true);
                pm.e(this.f);
                this.f = null;
            }
        }
    }

    public final void i() {
        f12 f12Var = this.c;
        if (f12Var != null) {
            f12Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        f12 f12Var = this.c;
        if (f12Var != null) {
            if (i == 17) {
                f12Var.s1.l0(false);
                this.c.s1.p0();
            } else if (i == 4) {
                f12Var.s1.p0();
            }
        }
    }

    public final void k() {
        f12 f12Var = this.c;
        if (f12Var != null) {
            f12Var.G0();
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
            File r0 = pm.r0(null, false);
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
            xc4.g(e, true);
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
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, jq7.g2);
                return;
            }
        } else if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, jq7.g2);
            return;
        }
        ja8 ja8Var = new ja8(this.U ? 3 : 1, false, false, null);
        ja8Var.I = this.N;
        ja8Var.b0 = new se3((Object) this, (byte) 15);
        this.a.presentFragment(ja8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        hy0 hy0Var;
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
            f12 f12Var = this.c;
            f12Var.b3 = this.L;
            f12Var.X0(1, false);
            this.c.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.c.v0();
            f12 f12Var2 = this.c;
            f12Var2.U = onDismissListener;
            byte b2 = this.Y;
            if (b2 != 0) {
                f12Var2.U0 = new hp5(b2, this.P);
            }
            this.a.showDialog(f12Var2);
            return;
        }
        ny0 j = qm8.j(eVar2.getParentActivity(), false, 1, null);
        if (i == 1) {
            j.R = md6.a0("SetPhotoFor", null, 2131745041, this.P.first_name);
            j.S = true;
        } else if (i == 2) {
            j.R = md6.a0("SuggestPhotoFor", null, 2131743757, this.P.first_name);
            j.S = true;
        } else {
            j.R = md6.M0(2131752046, null);
            j.S = true;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b50.t(null, 2131752036, arrayList, R.drawable.msg_camera, arrayList2);
        arrayList3.add(0);
        if (this.U) {
            b50.t(null, 2131752043, arrayList, R.drawable.msg_video, arrayList2);
            arrayList3.add(4);
        }
        b50.t(null, 2131752051, arrayList, R.drawable.msg_photos, arrayList2);
        arrayList3.add(1);
        if (this.N) {
            b50.t(null, 2131752049, arrayList, R.drawable.msg_search, arrayList2);
            arrayList3.add(2);
        }
        if (z) {
            b50.t(null, 2131751437, arrayList, R.drawable.msg_delete, arrayList2);
            arrayList3.add(3);
        }
        int[] iArr = new int[arrayList2.size()];
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList2.get(i2)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        fp5 fp5Var = new fp5(this, arrayList3, runnable, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = fp5Var;
        j.J0 = onDismissListener;
        this.a.showDialog(j);
        if (z) {
            int size2 = arrayList.size() - 1;
            int i3 = eve.k7;
            int v0 = eve.v0(null, i3, false);
            int i4 = eve.j7;
            j.t0(size2, v0, eve.v0(null, i4, false));
            int size3 = arrayList.size() - 1;
            if (size3 < 0 || size3 >= j.y0.size() || (hy0Var = (hy0) j.y0.get(size3)) == null || hy0Var.getTextView() == null || hy0Var.getImageView() == null) {
                return;
            }
            fwe.X(hy0Var.getTextView(), i3, null);
            fwe.s(hy0Var.getImageView(), i4, null, PorterDuff.Mode.MULTIPLY);
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        vp6 vp6Var = new vp6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        vp6Var.m(pair);
        vp6Var.b = z;
        vp6Var.c = str2;
        arrayList.add(vp6Var);
        PhotoViewer.s0().U1(null, this.a, null);
        PhotoViewer.s0().p1(arrayList, 0, 1, false, new gp5(this, arrayList), null);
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
        wb8 wb8Var = new wb8(0, null, hashMap, arrayList, 1, false, null, this.V);
        wb8Var.w0 = new mi4((fq7) this, (Object) hashMap, (Object) arrayList, (byte) 12);
        wb8Var.s0(1, false);
        wb8Var.t0 = this.b.getInitialSearchString();
        boolean z = this.W;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(wb8Var);
        } else {
            eVar.presentFragment(wb8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, n57 n57Var) {
        if (bitmap != null) {
            this.R = null;
            this.Q = null;
            this.H = null;
            this.y = null;
            this.S = n57Var == null ? null : n57Var.s;
            this.h = uo5.V(bitmap, 800.0f, 800.0f, 80, jq7.q5, jq7.q5);
            qnc V = uo5.V(bitmap, 150.0f, 150.0f, 80, jq7.f2, jq7.f2);
            this.n = V;
            if (V != null) {
                try {
                    sc4.I(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(sc4.M(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    uo5.z().L(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                yhf.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(sc4.B(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = dja.k(sb, this.h.location.local_id, ".jpg");
                if (this.O) {
                    if (n57Var == null || n57Var.r0 == null) {
                        ip5 ip5Var = this.b;
                        if (ip5Var != null) {
                            ip5Var.V(z, false);
                        }
                        this.s = false;
                    } else {
                        if (this.M && !rd7.w1(this.d).r4.V0.f) {
                            ip5 ip5Var2 = this.b;
                            if (ip5Var2 != null) {
                                ip5Var2.V(z, true);
                            }
                            ip5 ip5Var3 = this.b;
                            if (ip5Var3 != null) {
                                ip5Var3.N(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.N(null, null, this.T, this.y, this.h, this.n, this.s, this.S);
                                b();
                                return;
                            }
                            return;
                        }
                        this.H = n57Var;
                        bmf bmfVar = n57Var.r0;
                        long j = bmfVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.T = (bmfVar.c - j) / 1000000.0d;
                        bmfVar.Z = false;
                        jq7.f(this.d).a(this, jq7.c2);
                        jq7.f(this.d).a(this, jq7.e2);
                        jq7.f(this.d).a(this, jq7.d2);
                        MediaController.x().e0(n57Var, true, true, false);
                        this.w = null;
                        ip5 ip5Var4 = this.b;
                        if (ip5Var4 != null) {
                            ip5Var4.V(z, true);
                        }
                        this.s = true;
                    }
                    jq7.f(this.d).a(this, jq7.W1);
                    jq7.f(this.d).a(this, jq7.Y1);
                    jq7.f(this.d).a(this, jq7.X1);
                    if (this.w != null) {
                        sc4.I(this.d).k0(false, 16777216, this.w, true);
                    }
                }
                ip5 ip5Var5 = this.b;
                if (ip5Var5 != null) {
                    ip5Var5.N(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(vp6 vp6Var) {
        Bitmap H;
        String str = vp6Var.h;
        if (str == null) {
            str = vp6Var.I;
        }
        n57 n57Var = null;
        if ((vp6Var.b || vp6Var.s != null) && !vp6Var.d()) {
            lgc lgcVar = new lgc();
            lgcVar.id = 0;
            lgcVar.message = "";
            lgcVar.media = new nec();
            lgcVar.action = new eac();
            lgcVar.dialog_id = 0L;
            n57 n57Var2 = new n57(yhf.w0, lgcVar, false, false);
            n57Var2.k.attachPath = new File(sc4.B(4), yda.p() + "_avatar.mp4").getAbsolutePath();
            n57Var2.r0 = vp6Var.s;
            n57Var2.s = vp6Var.S;
            H = uo5.H(vp6Var.c, null, 800.0f, 800.0f, true);
            n57Var = n57Var2;
        } else {
            H = uo5.H(str, null, 800.0f, 800.0f, true);
        }
        r(false, H, n57Var);
    }
}
