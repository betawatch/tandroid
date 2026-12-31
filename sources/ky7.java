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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ky7(fc8 fc8Var, jxb jxbVar, TLObject tLObject, boolean z) {
        this.a = (byte) 15;
        this.b = fc8Var;
        this.c = jxbVar;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x0747, code lost:
    
        if (r6 != 2) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0752, code lost:
    
        if (r6 == 3) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0758, code lost:
    
        if (r1.Q == r13) goto L216;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07b5 A[LOOP:4: B:260:0x07b0->B:262:0x07b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x076c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i5;
        blb blbVar;
        boolean[] zArr;
        ImageReceiver imageReceiver;
        blb blbVar2;
        en enVar;
        e0d e0dVar;
        mfc mfcVar;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        fac facVar;
        r8 = null;
        r8 = null;
        nu1 nu1Var = null;
        switch (this.a) {
            case 0:
                boolean[] zArr2 = (boolean[]) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                dw7 dw7Var = (dw7) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    Runnable runnable = runnableArr[0];
                    if (runnable != null) {
                        runnable.run();
                    }
                    dw7Var.a(0L);
                    break;
                }
                break;
            case 1:
                boolean[] zArr3 = (boolean[]) this.b;
                t11 t11Var = (t11) this.c;
                bf bfVar = (bf) this.d;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    t11Var.c(false);
                    bfVar.dismiss();
                    break;
                }
                break;
            case 2:
                yua yuaVar = (yua) this.b;
                fwc fwcVar = (fwc) this.c;
                String str = (String) this.d;
                e T = LaunchActivity.T();
                j41 j41Var = yuaVar != null ? (j41) yuaVar.run() : null;
                if (j41Var == null) {
                    j41Var = T != null ? j41.b0(T) : j41.Y();
                }
                TLRPC.Document b = roe.b(fwcVar);
                c41 q = b != null ? j41Var.q(b, str) : j41Var.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 3:
                ((xz7) this.b).p0((jxb) this.c, (TLObject) this.d);
                break;
            case 4:
                x68 x68Var = (x68) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                x68Var.I1();
                if (jxbVar == null) {
                    mgd mgdVar = (mgd) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                    alertDialog$Builder.a.X = rf6.a0("RestoreEmailSent", null, 2131745608, mgdVar.email_pattern);
                    alertDialog$Builder.a.V = rf6.M0(2131745606, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new jk6(x68Var, mgdVar, (byte) 20));
                    Dialog showDialog = x68Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(jxbVar.text).intValue();
                    x68Var.X1(rf6.M0(R.string.AppName, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    x68Var.X1(rf6.M0(R.string.AppName, null), jxbVar.text);
                    break;
                }
                break;
            case 5:
                ((nw3) this.b).W(((jxb) this.c).text, (String) this.d);
                break;
            case 6:
                o68 o68Var = (o68) this.b;
                byte[] bArr = (byte[]) this.c;
                String str2 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                x68 x68Var2 = o68Var.e;
                secureRandom.setSeed(x68Var2.N.secure_random);
                fzd fzdVar = new fzd();
                led ledVar = x68Var2.N;
                umc umcVar = ledVar.current_algo;
                if (umcVar instanceof vmc) {
                    fzdVar.password = k8i.d(bArr, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
                }
                fzdVar.new_settings = new med();
                byte[] r1 = x68.r1();
                x68Var2.g1 = r1;
                x68Var2.f1 = Utilities.g(Utilities.o(32L, r1, 0));
                vtc vtcVar = x68Var2.N.new_secure_algo;
                if (vtcVar instanceof wtc) {
                    wtc wtcVar = (wtc) vtcVar;
                    byte[] m = Utilities.m(pm.k1(str2), wtcVar.salt);
                    x68Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(x68Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = x68Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    fzdVar.new_settings.new_secure_settings = new fuc();
                    med medVar = fzdVar.new_settings;
                    fuc fucVar = medVar.new_secure_settings;
                    fucVar.secure_algo = wtcVar;
                    fucVar.secure_secret = x68Var2.g1;
                    fucVar.secure_secret_id = x68Var2.f1;
                    medVar.flags |= 4;
                }
                i = ((e) x68Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(fzdVar, new l68(o68Var, null == true ? 1 : 0));
                break;
            case 7:
                t68 t68Var = (t68) this.b;
                jxb jxbVar2 = (jxb) this.c;
                qzd qzdVar = (qzd) this.d;
                int i6 = t68Var.P;
                x68 x68Var3 = t68Var.U;
                x68Var3.I1();
                t68Var.N = false;
                if (jxbVar2 == null) {
                    t68Var.r();
                    t68Var.q();
                    x68Var3.F1.p(x68Var3.I, (String) x68Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new r58(x68Var3, (byte) 6), null);
                    break;
                } else {
                    t68Var.O = jxbVar2.text;
                    if (i6 == 3) {
                        int i7 = t68Var.Q;
                        i2 = 4;
                        i3 = 2;
                        if (i7 != 4) {
                        }
                        t68Var.p();
                        if (i6 == i3) {
                            pm.D3(true);
                            ws7.e().a(t68Var, ws7.p4);
                        } else if (i6 == 3) {
                            pm.C3(true);
                            ws7.e().a(t68Var, ws7.q4);
                        }
                        t68Var.M = true;
                        if (i6 != 3) {
                            i5 = ((e) x68Var3).currentAccount;
                            sk.c0(i5, jxbVar2, x68Var3, qzdVar, new Object[0]);
                        }
                        x68Var3.Y1(true, false);
                        if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") || jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                            i4 = 0;
                            while (true) {
                                editTextBoldCursorArr = t68Var.d;
                                if (i4 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i4].setText("");
                                    i4++;
                                }
                            }
                        } else if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                            t68Var.c(true);
                            x68Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                        i3 = 2;
                    }
                    if (i6 == i3) {
                        int i8 = t68Var.Q;
                        if (i8 != i2) {
                        }
                        t68Var.p();
                        if (i6 == i3) {
                        }
                        t68Var.M = true;
                        if (i6 != 3) {
                        }
                        x68Var3.Y1(true, false);
                        if (!jxbVar2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i4 = 0;
                        while (true) {
                            editTextBoldCursorArr = t68Var.d;
                            if (i4 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i4].setText("");
                            i4++;
                        }
                    }
                    if (i6 == i2) {
                        break;
                    }
                    if (i6 == i3) {
                    }
                    t68Var.M = true;
                    if (i6 != 3) {
                    }
                    x68Var3.Y1(true, false);
                    if (!jxbVar2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i4 = 0;
                    while (true) {
                        editTextBoldCursorArr = t68Var.d;
                        if (i4 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i4].setText("");
                        i4++;
                    }
                }
                break;
            case 8:
                m mVar = (m) this.b;
                asd asdVar = (asd) this.c;
                dr7 dr7Var = (dr7) this.d;
                mVar.getClass();
                mVar.I0 = asdVar;
                dr7Var.run();
                mVar.R0(false);
                mVar.V0(true, false);
                break;
            case 9:
                ((m) this.b).H0((jxb) this.c, (TLMethod) this.d);
                break;
            case 10:
                ((m) this.b).t0((led) this.c, (byte[]) this.d);
                break;
            case 11:
                ((m) this.b).B0((jxb) this.c, (uie) this.d);
                break;
            case 12:
                db8 db8Var = (db8) this.b;
                p99 p99Var = (p99) this.c;
                View view = (View) this.d;
                xb8 xb8Var = db8Var.a;
                xb8Var.Y2 = true;
                wb8 wb8Var = xb8Var.s1;
                ImageReceiver imageReceiver2 = xb8Var.P2;
                boolean[] zArr4 = {false};
                x8b x8bVar = xb8Var.i0;
                x8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dm(x8bVar, (byte) 2)).setDuration(150L).start();
                int M = pm.M(8.0f);
                x8b x8bVar2 = new x8b(xb8Var.getContext(), xb8Var.b1);
                xb8Var.i0 = x8bVar2;
                x8bVar2.setPadding(M, M, M, M);
                xb8Var.h0.addView(xb8Var.i0, g2i.e(40, 40, 3));
                en enVar2 = xb8Var.S2;
                if (enVar2 != null) {
                    enVar2.o(xb8Var);
                    xb8Var.S2 = null;
                }
                gn gnVar = xb8Var.Q2;
                if (gnVar != null) {
                    gnVar.d(xb8Var);
                    xb8Var.Q2 = null;
                }
                xb8Var.T2 = false;
                if (p99Var.g != 0) {
                    xb8Var.T2 = true;
                    en enVar3 = new en(2, xb8Var.g2, p99Var.g);
                    xb8Var.S2 = enVar3;
                    enVar3.b(xb8Var);
                } else if (p99Var.f != null && (blbVar = (blb) cw6.e0(xb8Var.g2).r.get(p99Var.f)) != null) {
                    xb8Var.R2.W(null, null, tq5.c(blbVar.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = blbVar.around_animation;
                    String a = l99.a();
                    tq5 c = tq5.c(document3);
                    zArr = zArr4;
                    imageReceiver2.b0(c, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    xb8Var.i0.setReaction(p99Var);
                    if (xb8Var.h1) {
                        e0d e0dVar2 = wb8Var.a;
                        if (e0dVar2.sent_reaction == null) {
                            if (e0dVar2.views == null) {
                                e0dVar2.views = new y0d();
                            }
                            e0d e0dVar3 = wb8Var.a;
                            x0d x0dVar = e0dVar3.views;
                            x0dVar.reactions_count++;
                            s99.b(null, e0dVar3.sent_reaction, x0dVar);
                            xb8Var.c1(true);
                        }
                    }
                    if (p99Var.g != 0 && (enVar = xb8Var.i0.f) != null) {
                        gn a2 = gn.a(enVar, false, true);
                        xb8Var.Q2 = a2;
                        a2.f(xb8Var);
                    }
                    xb8Var.w1.i0(xb8Var.f1, wb8Var.a, p99Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    xb8Var.getLocationInWindow(iArr2);
                    xb8Var.a3 = iArr[0] - iArr2[0];
                    xb8Var.b3 = iArr[1] - iArr2[1];
                    xb8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xb8Var.Z2 = 0.0f;
                    xb8Var.invalidate();
                    x8b x8bVar3 = xb8Var.i0;
                    x8bVar3.setAllowDrawReaction(false);
                    imageReceiver = x8bVar3.e;
                    if (p99Var.g == 0 && (blbVar2 = (blb) cw6.e0(zhf.w0).r.get(p99Var.f)) != null) {
                        imageReceiver.b0(tq5.c(blbVar2.center_icon), "40_40_nolimit", null, "tgs", blbVar2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new vl(db8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(db8Var, zArr, x8bVar3, (byte) 11));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    xb8Var.Q0(false);
                    break;
                }
                zArr = zArr4;
                xb8Var.i0.setReaction(p99Var);
                if (xb8Var.h1) {
                }
                if (p99Var.g != 0) {
                    gn a22 = gn.a(enVar, false, true);
                    xb8Var.Q2 = a22;
                    a22.f(xb8Var);
                }
                xb8Var.w1.i0(xb8Var.f1, wb8Var.a, p99Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                xb8Var.getLocationInWindow(iArr22);
                xb8Var.a3 = iArr3[0] - iArr22[0];
                xb8Var.b3 = iArr3[1] - iArr22[1];
                xb8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                xb8Var.Z2 = 0.0f;
                xb8Var.invalidate();
                x8b x8bVar32 = xb8Var.i0;
                x8bVar32.setAllowDrawReaction(false);
                imageReceiver = x8bVar32.e;
                if (p99Var.g == 0) {
                    imageReceiver.b0(tq5.c(blbVar2.center_icon), "40_40_nolimit", null, "tgs", blbVar2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new vl(db8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(db8Var, zArr, x8bVar32, (byte) 11));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                xb8Var.Q0(false);
                break;
            case 13:
                f8b f8bVar = (f8b) this.b;
                e0d e0dVar4 = (e0d) this.c;
                yjf yjfVar = (yjf) this.d;
                for (int i9 = 0; i9 < f8bVar.i.size(); i9++) {
                    z77 z77Var = (z77) f8bVar.i.get(i9);
                    if (z77Var != null && (e0dVar = z77Var.l) != null && (mfcVar = e0dVar.media) != null && (document = e0dVar4.media.document) != null && (document2 = mfcVar.document) != null && document2.id == document.id) {
                        yjfVar.a(document2);
                        break;
                    }
                }
                yjfVar.a(null);
                break;
            case 14:
                sb8 sb8Var = (sb8) this.b;
                j63 j63Var = (j63) this.c;
                e0d e0dVar5 = (e0d) this.d;
                xb8 xb8Var2 = sb8Var.x;
                sk.P(xb8Var2.getContext(), null, j63Var, new da8((Object) sb8Var, (Object) e0dVar5, (Object) j63Var, (byte) (1 == true ? 1 : 0)));
                sb8 sb8Var2 = xb8Var2.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    break;
                }
                break;
            case 15:
                fc8 fc8Var = (fc8) this.b;
                jxb jxbVar3 = (jxb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (jxbVar3 == null) {
                    fc8Var.q1 = (kxb) tLObject2;
                    lqb P0 = gg7.w1(fc8Var.a).P0(fc8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = fc8Var.q1;
                    }
                    fc8Var.n1.setLink(fc8Var.q1.link);
                }
                fc8Var.p1 = false;
                break;
            case 16:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                ef8 ef8Var = (ef8) this.d;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.E4.d0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                pm.r(ef8Var);
                pm.i3(ef8Var, 800L);
                break;
            case 17:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vq5 vq5Var = (vq5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                vq5Var.a();
                if (str3.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str3;
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr5 = (boolean[]) this.b;
                yf8 yf8Var = (yf8) this.d;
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
                    yf8Var.run();
                    break;
                }
                break;
            case 19:
                wh8 wh8Var = (wh8) this.b;
                wh8 wh8Var2 = (wh8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = wh8Var.d;
                if (photoViewer4.H != null && wh8Var2 == photoViewer4.L8) {
                    photoViewer4.L8 = null;
                    photoViewer4.E8 = iArr4[5];
                    photoViewer4.w8 = iArr4[4];
                    photoViewer4.x8 = iArr4[7];
                    float f = photoViewer4.u8 / 8;
                    PhotoViewer photoViewer5 = wh8Var.d;
                    photoViewer4.F8 = (long) ((f * photoViewer5.w8) / 1000.0f);
                    boolean z = photoViewer5.y8;
                    PhotoViewer photoViewer6 = wh8Var.d;
                    if (z) {
                        photoViewer6.p8 = iArr4[8];
                        photoViewer6.U2();
                        if (wh8Var.d.m8 > wh8Var.d.n8 - 1) {
                            PhotoViewer photoViewer7 = wh8Var.d;
                            photoViewer7.m8 = photoViewer7.n8 - 1;
                        }
                        PhotoViewer photoViewer8 = wh8Var.d;
                        if (!photoViewer8.L4) {
                            vlf vlfVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.n8 > 1;
                            PhotoViewer photoViewer9 = wh8Var.d;
                            vlfVar.a(Math.min(photoViewer9.s8, wh8Var.d.t8), z2, photoViewer9.r);
                        }
                        if (n21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(wh8Var.d.n8);
                            sb.append(" w = ");
                            sb.append(wh8Var.d.q8);
                            sb.append(" h = ");
                            sb.append(wh8Var.d.r8);
                            sb.append(" r = ");
                            c50.q(wh8Var.d.p8, sb);
                        }
                        wh8Var.d.c8.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.s8, wh8Var.d.t8), false, photoViewer6.r);
                        }
                        wh8Var.d.n8 = 0;
                    }
                    wh8Var.d.R2();
                    wh8Var.d.L2();
                    break;
                }
                break;
            case 20:
                aw awVar = (aw) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                uh8 uh8Var = (uh8) awVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + uh8Var.x).put("platform", "DESKTOP"))).put("videoId", uh8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = l8i.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (uh8Var.L == 0) {
                                    uh8Var.s = optString;
                                    break;
                                } else {
                                    uh8Var.f(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 21:
                el8 el8Var = (el8) this.b;
                zof zofVar = (zof) this.c;
                kmf kmfVar = (kmf) this.d;
                qq4 qq4Var = el8Var.c;
                qq4Var.getClass();
                zofVar.b1(new bpf(kmfVar, qq4Var));
                break;
            case 22:
                sn8 sn8Var = (sn8) this.b;
                wu1 wu1Var = (wu1) this.c;
                toc tocVar = (toc) this.d;
                z77 z77Var2 = sn8Var.L;
                byte[] bArr6 = tocVar.option;
                if (z77Var2 != null && (facVar = z77Var2.k) != null && (facVar.media instanceof hgc)) {
                    z77.E0(facVar);
                    nu1Var = new nu1();
                    nu1Var.a = z77Var2;
                    nu1Var.b = -1;
                    nu1Var.c = -1;
                    nu1Var.h = true;
                    nu1Var.e = bArr6;
                    nu1Var.f();
                }
                wu1Var.vc(z77Var2, nu1Var);
                sn8Var.b(false);
                break;
            case 23:
                do8 do8Var = (do8) this.b;
                co8 co8Var = (co8) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (do8Var.isShowing()) {
                    do8Var.t1.remove(co8Var);
                    if (tLObject3 != null) {
                        rpd rpdVar = (rpd) tLObject3;
                        gg7.w1(do8Var.a).o4(rpdVar.users, false);
                        co8Var.b.addAll(rpdVar.votes);
                        co8Var.c = rpdVar.next_offset;
                        do8Var.y0(null);
                        do8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 24:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                jxb jxbVar4 = (jxb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (jxbVar4 != null) {
                    j41.c0(jxbVar4);
                    break;
                } else if (!loa.d(flb.b, tLObject4)) {
                    loa.v(null, 2131743292, j41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.o7;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    s8d s8dVar = (s8d) arrayList.get(i10);
                    if (!hashSet.contains(Long.valueOf(s8dVar.id))) {
                        lqb lqbVar = profileActivity.y2;
                        if (lqbVar.participants == null) {
                            lqbVar.participants = new ssb();
                        }
                        if (gd2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new wnc();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = s8dVar.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = s8dVar.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            lsb lsbVar = new lsb();
                            lsbVar.user_id = s8dVar.id;
                            lsbVar.inviter_id = zhf.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(lsbVar);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().n4(s8dVar, false, false);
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
                    j41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 27:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                fr1 fr1Var = (fr1) this.c;
                wu1 wu1Var2 = (wu1) this.d;
                RectF rectF3 = ProfileActivity.o7;
                l82 l82Var = fr1Var.e;
                ViewGroup viewGroup = (ViewGroup) wu1Var2.fragmentView;
                RectF rectF4 = xrf.h;
                xrf.c(l82Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 28:
                j41.D((vg1) this.b, (s8d) this.c, ((iqb) this.d).title).j();
                break;
            default:
                sja sjaVar = (sja) this.b;
                jxb jxbVar5 = (jxb) this.c;
                e eVar = (e) this.d;
                sjaVar.M = -1;
                if (jxbVar5 != null) {
                    j41.b0(eVar).f0(jxbVar5, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ky7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ky7(PhotoViewer photoViewer, boolean[] zArr, yf8 yf8Var) {
        this.a = (byte) 18;
        this.c = photoViewer;
        this.b = zArr;
        this.d = yf8Var;
    }
}
