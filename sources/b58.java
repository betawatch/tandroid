// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b58(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.Chat M0;
        String a0;
        z31 I;
        p98 p98Var;
        p98 p98Var2;
        jjb jjbVar;
        ckb ckbVar;
        ts1 ts1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                jm2[] jm2VarArr = passcodeActivity.n.f;
                int length = jm2VarArr.length;
                while (i3 < length) {
                    jm2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 1:
                d58 d58Var = (d58) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) d58Var.c;
                c8Var.setText(fg6.M0(!passcodeActivity2.E ? 2131747328 : 2131747329, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    ul.V3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 2:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 3:
                ((fkc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 4:
                r78 r78Var = (r78) this.b;
                ym7 ym7Var = (ym7) this.c;
                int[] iArr = r78Var.y;
                byte b3 = ym7Var.a;
                if (b3 == 2) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = r78Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) r78Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    r78Var.G = tL_secureRequiredType;
                                    r78Var.T1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = r78Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    r78Var.G = tL_secureRequiredType2;
                                    r78Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(r78Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = r78Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    r78Var.G = tL_secureRequiredType3;
                                    r78Var.T1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(r78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = r78Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) r78Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                r78Var.G = tL_secureRequiredType4;
                                r78Var.T1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.b)) {
                    r78Var.Z[0].setText(ym7Var.b);
                }
                if (!TextUtils.isEmpty(ym7Var.d)) {
                    r78Var.Z[1].setText(ym7Var.d);
                }
                if (!TextUtils.isEmpty(ym7Var.c)) {
                    r78Var.Z[2].setText(ym7Var.c);
                }
                if (!TextUtils.isEmpty(ym7Var.e)) {
                    r78Var.Z[7].setText(ym7Var.e);
                }
                int i8 = ym7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        r78Var.x = "male";
                        r78Var.Z[4].setText(fg6.M0(2131747183, null));
                    } else if (i8 == 2) {
                        r78Var.x = "female";
                        r78Var.Z[4].setText(fg6.M0(2131747244, null));
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.m)) {
                    String str2 = ym7Var.m;
                    r78Var.s = str2;
                    String str3 = (String) r78Var.Z0.get(str2);
                    if (str3 != null) {
                        r78Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(ym7Var.l)) {
                    String str4 = ym7Var.l;
                    r78Var.w = str4;
                    String str5 = (String) r78Var.Z0.get(str4);
                    if (str5 != null) {
                        r78Var.Z[6].setText(str5);
                    }
                }
                int i9 = ym7Var.k;
                if (i9 > 0 && ym7Var.j > 0 && ym7Var.i > 0) {
                    r78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(ym7Var.j), Integer.valueOf(ym7Var.i)));
                }
                int i10 = ym7Var.h;
                if (i10 <= 0 || (i = ym7Var.g) <= 0 || (i2 = ym7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    r78Var.Z[8].setText(fg6.M0(2131747169, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    r78Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(ym7Var.g), Integer.valueOf(ym7Var.f)));
                    break;
                }
                break;
            case 5:
                r78 r78Var2 = (r78) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    r78Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(r78Var2.K);
                        r78Var2.V1();
                        if (r78Var2.a0[0].getVisibility() == 0) {
                            r78Var2.Z[0].requestFocus();
                            ul.G3(r78Var2.Z[0]);
                        }
                        if (r78Var2.O0 == 1) {
                            r78Var2.E1(true);
                            break;
                        }
                    } else {
                        xj.u0(r78Var2.getParentActivity(), fg6.M0(2131743417, null), true);
                        break;
                    }
                }
                break;
            case 6:
                r78 r78Var3 = (r78) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    r78Var3.g1 = true;
                    r78Var3.N0(true);
                    r78Var3.finishFragment();
                    break;
                } else {
                    r78Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        xj.u0(r78Var3.getParentActivity(), fg6.M0(2131743417, null), true);
                        break;
                    } else {
                        r78Var3.P1(fg6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 7:
                ((m78) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 8:
                p pVar = (p) this.b;
                View view = (View) this.c;
                pVar.J0(false);
                view.callOnClick();
                break;
            case 9:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        n88 n88Var = pVar2.e0;
                        if (n88Var != null) {
                            ul.r(n88Var);
                            pVar2.e0 = null;
                        }
                        pVar2.i0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    vw3 vw3Var = pVar2.T;
                    try {
                        vw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ul.C3(2.5f, vw3Var, null);
                    vw3 vw3Var2 = pVar2.T;
                    vw3Var2.a.setText("");
                    vw3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.L0(fg6.M0(R.string.AppName, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.L0(fg6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 10:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 11:
                p pVar3 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity != null) {
                    pVar3.b1 = true;
                    pVar3.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.c1;
                    boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z && (p98Var2 = pVar3.a1) != null) {
                        p98Var2.d(1);
                    }
                    pVar3.i0();
                    if (z && (p98Var = pVar3.a1) != null) {
                        p98Var.d(pVar3.g1);
                    }
                    long f0 = pVar3.f0();
                    if (f0 > 0) {
                        str = ijc.l(pVar3.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str = M0.title;
                    }
                    long e0 = pVar3.e0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? fg6.M0(z3 ? 2131744691 : z2 ? 2131744699 : 2131744758, null) : null;
                    if (!z) {
                        a0 = fg6.a0(null, null, 2131747076, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = fg6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = fg6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder U2 = ul.U2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        h41 b0 = h41.b0(S);
                        if (f0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, U2) : b0.Q(i11, 36, U2);
                        } else {
                            I = b0.L(i11, M02, U2, fg6.M0(2131743146, null), new h47(b, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            i93 i93Var = new i93(pVar3, I, z2, messageArr, (byte) 4);
                            d31 d31Var = I.e;
                            if (d31Var != null) {
                                d31Var.setOnClickListener(i93Var);
                            }
                        }
                        I.k(z3);
                        break;
                    }
                }
                break;
            case 12:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                mkc mkcVar = pVar4.e1;
                if (mkcVar != null) {
                    mkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.J0(false);
                pVar4.A0 = true;
                pVar4.N0(true, true);
                yy2 yy2Var = pVar4.r;
                if (yy2Var != null) {
                    yy2Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new gw2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
                WebView webView = pVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar4.x;
                    String str7 = tL_payments_paymentVerificationNeeded.url;
                    pVar4.y = str7;
                    webView2.loadUrl(str7);
                }
                pVar4.b1 = true;
                pVar4.g1 = 3;
                p98 p98Var3 = pVar4.a1;
                if (p98Var3 != null) {
                    p98Var3.d(3);
                    break;
                }
                break;
            case 13:
                wa8 wa8Var = (wa8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    qh7 messagesController = wa8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    wa8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj, new dc7(messagesController, (byte) 26));
                }
                break;
            case 14:
                dd8 dd8Var = (dd8) this.b;
                uk5 uk5Var = (uk5) this.c;
                dd8Var.removeView(uk5Var);
                if (dd8Var.D1 == uk5Var) {
                    dd8Var.D1 = null;
                    break;
                }
                break;
            case 15:
                dd8 dd8Var2 = (dd8) this.b;
                kjb D = kjb.D((Activity) this.c, dd8Var2.c2);
                f40 f40Var = dd8Var2.m2;
                long j = (f40Var == null || (ckbVar = (ckb) f40Var.c) == null) ? 0L : ckbVar.currentPosition;
                File f = dd8Var2.o1.f();
                TL_stories.StoryItem storyItem = dd8Var2.o1.a;
                ufb ufbVar = new ufb();
                ufbVar.n = true;
                ufbVar.t = storyItem.media;
                int i12 = ufbVar.a;
                ufbVar.q = qh7.s1(i12).y1(storyItem.dialogId);
                ufbVar.r = storyItem.id;
                ufbVar.s = storyItem.caption;
                ufbVar.L = f;
                ufbVar.M = false;
                ufbVar.k0 = 720;
                ufbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    ufbVar.K = false;
                    if (f != null) {
                        ufbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    ufbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    ufbVar.k0 = documentAttribute.w;
                                    ufbVar.l0 = documentAttribute.h;
                                    ufbVar.i = documentAttribute.duration;
                                } else {
                                    i13++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str8 = storyItem.firstFramePath;
                        if (str8 != null) {
                            ufbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    ufbVar.O = rr5.B(null, photoSize.bytes);
                                } else {
                                    df4.H(i12);
                                    File L = df4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        ufbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                ufbVar.z();
                ufbVar.e(storyItem);
                djb d = fjb.d(dd8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (qh7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (jjbVar = D.n) != null && jjbVar.getParent() == null) {
                            ul.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = ufbVar;
                        qhb.a(i15, ufbVar);
                        ufb ufbVar2 = D.L1;
                        D.P1 = (ufbVar2 == null || !ufbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = ul.M(100.0f);
                            Point point = ul.q;
                            rectF.set(0.0f, M, point.x, ul.M(100.0f) + point.y);
                            D.H = ul.M(8.0f);
                        }
                        D.r.c();
                        xib xibVar = D.i0;
                        boolean z4 = D.K;
                        xibVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        ul.g2(D.b);
                        ufb ufbVar3 = D.L1;
                        if (ufbVar3 != null) {
                            D.d1.setText(ufbVar3.C0);
                        }
                        D.K(new thb(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new kb8(dd8Var2, (byte) 12);
                D.S = new l65(dd8Var2, D, b2);
                break;
            case 16:
                ((ujb) ((yc8) this.b).x.q1).h(new tr8(((dkb) this.c).f, 14, false));
                break;
            case 17:
                ((lg8) this.b).s((Bitmap) this.c);
                break;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                b83 b83Var = (b83) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                gi5.U0(photoViewer.F, photoViewer.l4, b83Var, null);
                break;
            case 19:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ki8 ki8Var = (ki8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (ki8Var.getWindow() != null) {
                    ki8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ts1Var = gw1Var.a0) != null) {
                        ts1Var.M0(false);
                        break;
                    }
                }
                break;
            case 20:
                jcc jccVar = (jcc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                jccVar.a(bitmap);
                break;
            case 21:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                yi8 yi8Var = (yi8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                yi8Var.e.h();
                yi8Var.c.postRunnable(new hl6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 22:
                ym ymVar = (ym) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList2 = ymVar.h;
                vm vmVar = ymVar.n;
                if (vmVar != null) {
                    arrayList2.add(vmVar);
                }
                vm vmVar2 = ymVar.r;
                if (vmVar2 != null) {
                    arrayList2.add(vmVar2);
                }
                vm vmVar3 = ymVar.s;
                if (vmVar3 != null) {
                    arrayList2.add(vmVar3);
                }
                ymVar.n = new vm(bitmap2);
                ymVar.r = null;
                ymVar.s = null;
                ymVar.t();
                break;
            case 23:
                ni8 ni8Var = (ni8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ni8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                rj8 rj8Var = photoViewer4.F2;
                if (rj8Var != null) {
                    rj8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 24:
                ui8 ui8Var = (ui8) this.b;
                inc incVar = (inc) this.c;
                if (incVar.U() > 0 && incVar.S() >= incVar.U() - 590) {
                    ui8Var.a.f0.invalidate();
                    break;
                }
                break;
            case 25:
                s sVar = (s) this.b;
                yi8 yi8Var2 = (yi8) this.c;
                yi8Var2.e.h();
                yi8Var2.c.postRunnable(new hl6(b2));
                try {
                    sVar.b.f0.removeView(yi8Var2);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 26:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                break;
            case 27:
                v vVar2 = (v) this.b;
                xj8 xj8Var = (xj8) this.c;
                vVar2.r.r4 = false;
                if (!xj8Var.s) {
                    xj8Var.a.v0(false, true);
                    break;
                }
                break;
            case 28:
                oi8 oi8Var = (oi8) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (oi8Var.b.o4 == runnable2) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                hl8 hl8Var = (hl8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (hl8Var.a == surfaceTexture && hl8Var.getSurfaceTexture() == null) {
                    hl8Var.setSurfaceTexture(surfaceTexture);
                    break;
                }
                break;
        }
    }
}
