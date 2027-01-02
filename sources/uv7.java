// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uv7(n98 n98Var, bvb bvbVar, TLObject tLObject, boolean z) {
        this.a = (byte) 15;
        this.b = n98Var;
        this.c = bvbVar;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x0761, code lost:
    
        if (r6 != 2) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x076b, code lost:
    
        if (r6 == 3) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0771, code lost:
    
        if (r1.Q == 2) goto L216;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07ce A[LOOP:4: B:260:0x07c9->B:262:0x07ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0785  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i4;
        tfb tfbVar;
        boolean[] zArr;
        ImageReceiver imageReceiver;
        tfb tfbVar2;
        en enVar;
        i0d i0dVar;
        JSONObject optJSONObject;
        String optString;
        a9c a9cVar;
        r8 = null;
        r8 = null;
        bu1 bu1Var = null;
        switch (this.a) {
            case 0:
                boolean[] zArr2 = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ot7 ot7Var = (ot7) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    Runnable runnable = runnableArr[0];
                    if (runnable != null) {
                        runnable.run();
                    }
                    ot7Var.a(0L);
                    break;
                }
                break;
            case 1:
                boolean[] zArr3 = (boolean[]) this.b;
                o11 o11Var = (o11) this.c;
                bf bfVar = (bf) this.d;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    o11Var.c(false);
                    bfVar.dismiss();
                    break;
                }
                break;
            case 2:
                cqa cqaVar = (cqa) this.b;
                cwc cwcVar = (cwc) this.c;
                String str = (String) this.d;
                e T = LaunchActivity.T();
                d41 d41Var = cqaVar != null ? (d41) cqaVar.run() : null;
                if (d41Var == null) {
                    d41Var = T != null ? d41.b0(T) : d41.Y();
                }
                dsb b = vci.b(cwcVar);
                w31 q = b != null ? d41Var.q(b, str) : d41Var.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 3:
                ((hx7) this.b).p0((bvb) this.c, (TLObject) this.d);
                break;
            case 4:
                i48 i48Var = (i48) this.b;
                bvb bvbVar = (bvb) this.c;
                TLObject tLObject = (TLObject) this.d;
                i48Var.I1();
                if (bvbVar == null) {
                    pgd pgdVar = (pgd) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                    alertDialog$Builder.a.X = md6.a0("RestoreEmailSent", null, 2131745608, pgdVar.email_pattern);
                    alertDialog$Builder.a.V = md6.M0(2131745606, null);
                    alertDialog$Builder.j(md6.M0(2131747363, null), new fi6(i48Var, pgdVar, (byte) 20));
                    Dialog showDialog = i48Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(bvbVar.text).intValue();
                    i48Var.X1(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    i48Var.X1(md6.M0(R.string.AppName, null), bvbVar.text);
                    break;
                }
                break;
            case 5:
                ((u38) this.b).R(((bvb) this.c).text, (String) this.d);
                break;
            case 6:
                z38 z38Var = (z38) this.b;
                byte[] bArr = (byte[]) this.c;
                String str2 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                i48 i48Var2 = z38Var.e;
                secureRandom.setSeed(i48Var2.N.secure_random);
                kzd kzdVar = new kzd();
                oed oedVar = i48Var2.N;
                rlc rlcVar = oedVar.current_algo;
                if (rlcVar instanceof slc) {
                    kzdVar.password = x8i.d(bArr, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar);
                }
                kzdVar.new_settings = new ped();
                byte[] r1 = i48.r1();
                i48Var2.g1 = r1;
                i48Var2.f1 = Utilities.g(Utilities.o(32L, r1, 0));
                ntc ntcVar = i48Var2.N.new_secure_algo;
                if (ntcVar instanceof otc) {
                    otc otcVar = (otc) ntcVar;
                    byte[] m = Utilities.m(pm.k1(str2), otcVar.salt);
                    i48Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(i48Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = i48Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    kzdVar.new_settings.new_secure_settings = new xtc();
                    xtc xtcVar = kzdVar.new_settings.new_secure_settings;
                    xtcVar.secure_algo = otcVar;
                    xtcVar.secure_secret = i48Var2.g1;
                    xtcVar.secure_secret_id = i48Var2.f1;
                }
                i = ((e) i48Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(kzdVar, new w38(z38Var, null == true ? 1 : 0));
                break;
            case 7:
                e48 e48Var = (e48) this.b;
                bvb bvbVar2 = (bvb) this.c;
                vzd vzdVar = (vzd) this.d;
                int i5 = e48Var.P;
                i48 i48Var3 = e48Var.U;
                i48Var3.I1();
                e48Var.N = false;
                if (bvbVar2 == null) {
                    e48Var.r();
                    e48Var.q();
                    i48Var3.F1.p(i48Var3.I, (String) i48Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new b38(i48Var3, (byte) 6), null);
                    break;
                } else {
                    e48Var.O = bvbVar2.text;
                    if (i5 == 3) {
                        int i6 = e48Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        e48Var.p();
                        if (i5 == 2) {
                            pm.D3(true);
                            jq7.e().a(e48Var, jq7.p4);
                        } else if (i5 == 3) {
                            pm.C3(true);
                            jq7.e().a(e48Var, jq7.q4);
                        }
                        e48Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) i48Var3).currentAccount;
                            sk.c0(i4, bvbVar2, i48Var3, vzdVar, new Object[0]);
                        }
                        i48Var3.Y1(true, false);
                        if (!bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = e48Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                            e48Var.c(true);
                            i48Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = e48Var.Q;
                        if (i7 != i2) {
                        }
                        e48Var.p();
                        if (i5 == 2) {
                        }
                        e48Var.M = true;
                        if (i5 != 3) {
                        }
                        i48Var3.Y1(true, false);
                        if (!bvbVar2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = e48Var.d;
                            if (i3 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i3].setText("");
                            i3++;
                        }
                    }
                    if (i5 == i2) {
                        break;
                    }
                    if (i5 == 2) {
                    }
                    e48Var.M = true;
                    if (i5 != 3) {
                    }
                    i48Var3.Y1(true, false);
                    if (!bvbVar2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = e48Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 8:
                m mVar = (m) this.b;
                fsd fsdVar = (fsd) this.c;
                qo7 qo7Var = (qo7) this.d;
                mVar.getClass();
                mVar.I0 = fsdVar;
                qo7Var.run();
                mVar.R0(false);
                mVar.V0(true, false);
                break;
            case 9:
                ((m) this.b).H0((bvb) this.c, (TLMethod) this.d);
                break;
            case 10:
                ((m) this.b).u0((oed) this.c, (byte[]) this.d);
                break;
            case 11:
                ((m) this.b).C0((bvb) this.c, (cje) this.d);
                break;
            case 12:
                h88 h88Var = (h88) this.b;
                a69 a69Var = (a69) this.c;
                View view = (View) this.d;
                f98 f98Var = h88Var.a;
                f98Var.Y2 = true;
                e98 e98Var = f98Var.s1;
                ImageReceiver imageReceiver2 = f98Var.P2;
                boolean[] zArr4 = {false};
                s3b s3bVar = f98Var.i0;
                s3bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dm(s3bVar, (byte) 2)).setDuration(150L).start();
                int M = pm.M(8.0f);
                s3b s3bVar2 = new s3b(f98Var.getContext(), f98Var.b1);
                f98Var.i0 = s3bVar2;
                s3bVar2.setPadding(M, M, M, M);
                f98Var.h0.addView(f98Var.i0, f2i.e(40, 40, 3));
                en enVar2 = f98Var.S2;
                if (enVar2 != null) {
                    enVar2.o(f98Var);
                    f98Var.S2 = null;
                }
                gn gnVar = f98Var.Q2;
                if (gnVar != null) {
                    gnVar.d(f98Var);
                    f98Var.Q2 = null;
                }
                f98Var.T2 = false;
                if (a69Var.g != 0) {
                    f98Var.T2 = true;
                    en enVar3 = new en(2, f98Var.g2, a69Var.g);
                    f98Var.S2 = enVar3;
                    enVar3.b(f98Var);
                } else if (a69Var.f != null && (tfbVar = (tfb) ut6.e0(f98Var.g2).r.get(a69Var.f)) != null) {
                    f98Var.R2.W(null, null, vo5.b(tfbVar.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    dsb dsbVar = tfbVar.around_animation;
                    String a = w59.a();
                    vo5 b2 = vo5.b(dsbVar);
                    zArr = zArr4;
                    imageReceiver2.b0(b2, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    f98Var.i0.setReaction(a69Var);
                    if (f98Var.h1) {
                        i0d i0dVar2 = e98Var.a;
                        if (i0dVar2.sent_reaction == null) {
                            if (i0dVar2.views == null) {
                                i0dVar2.views = new d1d();
                            }
                            i0d i0dVar3 = e98Var.a;
                            c1d c1dVar = i0dVar3.views;
                            c1dVar.reactions_count++;
                            w7i.b(null, i0dVar3.sent_reaction, c1dVar);
                            f98Var.c1(true);
                        }
                    }
                    if (a69Var.g != 0 && (enVar = f98Var.i0.f) != null) {
                        gn a2 = gn.a(enVar, false, true);
                        f98Var.Q2 = a2;
                        a2.f(f98Var);
                    }
                    f98Var.w1.i0(f98Var.f1, e98Var.a, a69Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    f98Var.getLocationInWindow(iArr2);
                    f98Var.a3 = iArr[0] - iArr2[0];
                    f98Var.b3 = iArr[1] - iArr2[1];
                    f98Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    f98Var.Z2 = 0.0f;
                    f98Var.invalidate();
                    s3b s3bVar3 = f98Var.i0;
                    s3bVar3.setAllowDrawReaction(false);
                    imageReceiver = s3bVar3.e;
                    if (a69Var.g == 0 && (tfbVar2 = (tfb) ut6.e0(yhf.w0).r.get(a69Var.f)) != null) {
                        imageReceiver.b0(vo5.b(tfbVar2.center_icon), "40_40_nolimit", null, "tgs", tfbVar2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new vl(h88Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(h88Var, zArr, s3bVar3, (byte) 11));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    f98Var.Q0(false);
                    break;
                }
                zArr = zArr4;
                f98Var.i0.setReaction(a69Var);
                if (f98Var.h1) {
                }
                if (a69Var.g != 0) {
                    gn a22 = gn.a(enVar, false, true);
                    f98Var.Q2 = a22;
                    a22.f(f98Var);
                }
                f98Var.w1.i0(f98Var.f1, e98Var.a, a69Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                f98Var.getLocationInWindow(iArr22);
                f98Var.a3 = iArr3[0] - iArr22[0];
                f98Var.b3 = iArr3[1] - iArr22[1];
                f98Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                f98Var.Z2 = 0.0f;
                f98Var.invalidate();
                s3b s3bVar32 = f98Var.i0;
                s3bVar32.setAllowDrawReaction(false);
                imageReceiver = s3bVar32.e;
                if (a69Var.g == 0) {
                    imageReceiver.b0(vo5.b(tfbVar2.center_icon), "40_40_nolimit", null, "tgs", tfbVar2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new vl(h88Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(h88Var, zArr, s3bVar32, (byte) 11));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                f98Var.Q0(false);
                break;
            case 13:
                a3b a3bVar = (a3b) this.b;
                i0d i0dVar4 = (i0d) this.c;
                xjf xjfVar = (xjf) this.d;
                for (int i8 = 0; i8 < a3bVar.i.size(); i8++) {
                    n57 n57Var = (n57) a3bVar.i.get(i8);
                    if (n57Var != null && (i0dVar = n57Var.l) != null && kdi.a(i0dVar) != null && kdi.a(i0dVar4).document != null && kdi.a(i0dVar).document != null && kdi.a(i0dVar).document.id == kdi.a(i0dVar4).document.id) {
                        xjfVar.a(kdi.a(i0dVar).document);
                        break;
                    }
                }
                xjfVar.a(null);
                break;
            case 14:
                a98 a98Var = (a98) this.b;
                e53 e53Var = (e53) this.c;
                i0d i0dVar5 = (i0d) this.d;
                f98 f98Var2 = a98Var.x;
                sk.P(f98Var2.getContext(), null, e53Var, new k78((Object) a98Var, (Object) i0dVar5, (Object) e53Var, (byte) (1 == true ? 1 : 0)));
                a98 a98Var2 = f98Var2.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                    break;
                }
                break;
            case 15:
                n98 n98Var = (n98) this.b;
                bvb bvbVar3 = (bvb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (bvbVar3 == null) {
                    n98Var.q1 = (cvb) tLObject2;
                    nlb P0 = rd7.w1(n98Var.a).P0(n98Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = n98Var.q1;
                    }
                    n98Var.n1.setLink(n98Var.q1.link);
                }
                n98Var.p1 = false;
                break;
            case 16:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                lc8 lc8Var = (lc8) this.d;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.E4.d0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                pm.r(lc8Var);
                pm.i3(lc8Var, 800L);
                break;
            case 17:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                xo5 xo5Var = (xo5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                xo5Var.a();
                if (str3.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str3;
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr5 = (boolean[]) this.b;
                fd8 fd8Var = (fd8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                if (!zArr5[0]) {
                    ImageView imageView = photoViewer3.A3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr5[0] = true;
                    fd8Var.run();
                    break;
                }
                break;
            case 19:
                cf8 cf8Var = (cf8) this.b;
                cf8 cf8Var2 = (cf8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = cf8Var.d;
                if (photoViewer4.H != null && cf8Var2 == photoViewer4.L8) {
                    photoViewer4.L8 = null;
                    photoViewer4.E8 = iArr4[5];
                    photoViewer4.w8 = iArr4[4];
                    photoViewer4.x8 = iArr4[7];
                    float f = photoViewer4.u8 / 8;
                    PhotoViewer photoViewer5 = cf8Var.d;
                    photoViewer4.F8 = (long) ((f * photoViewer5.w8) / 1000.0f);
                    boolean z = photoViewer5.y8;
                    PhotoViewer photoViewer6 = cf8Var.d;
                    if (z) {
                        photoViewer6.p8 = iArr4[8];
                        photoViewer6.U2();
                        if (cf8Var.d.m8 > cf8Var.d.n8 - 1) {
                            PhotoViewer photoViewer7 = cf8Var.d;
                            photoViewer7.m8 = photoViewer7.n8 - 1;
                        }
                        PhotoViewer photoViewer8 = cf8Var.d;
                        if (!photoViewer8.L4) {
                            vlf vlfVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.n8 > 1;
                            PhotoViewer photoViewer9 = cf8Var.d;
                            vlfVar.a(Math.min(photoViewer9.s8, cf8Var.d.t8), z2, photoViewer9.r);
                        }
                        if (i21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(cf8Var.d.n8);
                            sb.append(" w = ");
                            sb.append(cf8Var.d.q8);
                            sb.append(" h = ");
                            sb.append(cf8Var.d.r8);
                            sb.append(" r = ");
                            b50.q(cf8Var.d.p8, sb);
                        }
                        cf8Var.d.c8.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.s8, cf8Var.d.t8), false, photoViewer6.r);
                        }
                        cf8Var.d.n8 = 0;
                    }
                    cf8Var.d.R2();
                    cf8Var.d.L2();
                    break;
                }
                break;
            case 20:
                aw awVar = (aw) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                af8 af8Var = (af8) awVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + af8Var.x).put("platform", "DESKTOP"))).put("videoId", af8Var.x).toString().getBytes(StandardCharsets.UTF_8));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = y8i.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (af8Var.L == 0) {
                                    af8Var.s = optString;
                                    break;
                                } else {
                                    af8Var.f(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 21:
                ki8 ki8Var = (ki8) this.b;
                xof xofVar = (xof) this.c;
                kmf kmfVar = (kmf) this.d;
                wo4 wo4Var = ki8Var.c;
                wo4Var.getClass();
                xofVar.T(new zof(kmfVar, wo4Var));
                break;
            case 22:
                tk8 tk8Var = (tk8) this.b;
                ku1 ku1Var = (ku1) this.c;
                boc bocVar = (boc) this.d;
                n57 n57Var2 = tk8Var.L;
                byte[] bArr6 = bocVar.option;
                if (n57Var2 != null && (a9cVar = n57Var2.k) != null && (a9cVar.media instanceof bfc)) {
                    n57.E0(a9cVar);
                    bu1Var = new bu1();
                    bu1Var.a = n57Var2;
                    bu1Var.b = -1;
                    bu1Var.c = -1;
                    bu1Var.h = true;
                    bu1Var.e = bArr6;
                    bu1Var.f();
                }
                ku1Var.vc(n57Var2, bu1Var);
                tk8Var.b(false);
                break;
            case 23:
                el8 el8Var = (el8) this.b;
                dl8 dl8Var = (dl8) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (el8Var.isShowing()) {
                    el8Var.t1.remove(dl8Var);
                    if (tLObject3 != null) {
                        wpd wpdVar = (wpd) tLObject3;
                        rd7.w1(el8Var.a).o4(wpdVar.users, false);
                        dl8Var.b.addAll(wpdVar.votes);
                        dl8Var.c = wpdVar.next_offset;
                        el8Var.z0(null);
                        el8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 24:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                bvb bvbVar4 = (bvb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (bvbVar4 != null) {
                    d41.c0(bvbVar4);
                    break;
                } else if (!dja.b(xfb.b, tLObject4)) {
                    dja.u(null, 2131743230, d41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.o7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    w8d w8dVar = (w8d) arrayList.get(i9);
                    if (!hashSet.contains(Long.valueOf(w8dVar.id))) {
                        nlb nlbVar = profileActivity.y2;
                        if (nlbVar.participants == null) {
                            nlbVar.participants = new ynb();
                        }
                        if (lc2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new umc();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = w8dVar.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = w8dVar.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            rnb rnbVar = new rnb();
                            rnbVar.user_id = w8dVar.id;
                            rnbVar.inviter_id = yhf.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(rnbVar);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().n4(w8dVar, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.o7;
                if (pm.g(str5)) {
                    d41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 27:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                yq1 yq1Var = (yq1) this.c;
                ku1 ku1Var2 = (ku1) this.d;
                RectF rectF3 = ProfileActivity.o7;
                u72 u72Var = yq1Var.e;
                ViewGroup viewGroup = (ViewGroup) ku1Var2.fragmentView;
                RectF rectF4 = vrf.h;
                vrf.c(u72Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 28:
                d41.D((pg1) this.b, (w8d) this.c, ((jlb) this.d).title).j();
                break;
            default:
                cfa cfaVar = (cfa) this.b;
                bvb bvbVar5 = (bvb) this.c;
                e eVar = (e) this.d;
                cfaVar.M = -1;
                if (bvbVar5 != null) {
                    d41.b0(eVar).f0(bvbVar5, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uv7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ uv7(PhotoViewer photoViewer, boolean[] zArr, fd8 fd8Var) {
        this.a = (byte) 18;
        this.c = photoViewer;
        this.b = zArr;
        this.d = fd8Var;
    }
}
