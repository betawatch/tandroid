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
import java.nio.ByteBuffer;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s38(Object obj, Object obj2, byte b) {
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
        u31 I;
        i98 i98Var;
        i98 i98Var2;
        ajb ajbVar;
        tjb tjbVar;
        ns1 ns1Var;
        String str = "";
        byte b = 2;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                u38 u38Var = (u38) this.b;
                zg9 zg9Var = (zg9) this.c;
                u38Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) u38Var.h(u38Var.f(), true, false, false).c;
                RectF f = u38Var.f();
                Object obj = u38Var.a.b;
                u38Var.w = new ey(byteBuffer, 0, f);
                u38Var.a(false);
                zg9Var.run();
                break;
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                for (em2 em2Var : passcodeActivity.n.f) {
                    em2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 2:
                w48 w48Var = (w48) this.b;
                b8 b8Var = (b8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) w48Var.c;
                b8Var.setText(ag6.M0(!passcodeActivity2.E ? 2131747327 : 2131747328, null));
                b8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    pl.V3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 3:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 4:
                ((yjc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 5:
                k78 k78Var = (k78) this.b;
                sm7 sm7Var = (sm7) this.c;
                int[] iArr = k78Var.y;
                byte b3 = sm7Var.a;
                if (b3 == 2) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = k78Var.H.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) k78Var.H.get(i3);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    k78Var.G = tL_secureRequiredType;
                                    k78Var.T1();
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = k78Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i4);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    k78Var.G = tL_secureRequiredType2;
                                    k78Var.T1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(k78Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = k78Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i5);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    k78Var.G = tL_secureRequiredType3;
                                    k78Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(k78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = k78Var.H.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) k78Var.H.get(i6);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                k78Var.G = tL_secureRequiredType4;
                                k78Var.T1();
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.b)) {
                    k78Var.Z[0].setText(sm7Var.b);
                }
                if (!TextUtils.isEmpty(sm7Var.d)) {
                    k78Var.Z[1].setText(sm7Var.d);
                }
                if (!TextUtils.isEmpty(sm7Var.c)) {
                    k78Var.Z[2].setText(sm7Var.c);
                }
                if (!TextUtils.isEmpty(sm7Var.e)) {
                    k78Var.Z[7].setText(sm7Var.e);
                }
                int i7 = sm7Var.n;
                if (i7 != 0) {
                    if (i7 == 1) {
                        k78Var.x = "male";
                        k78Var.Z[4].setText(ag6.M0(2131747182, null));
                    } else if (i7 == 2) {
                        k78Var.x = "female";
                        k78Var.Z[4].setText(ag6.M0(2131747243, null));
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.m)) {
                    String str2 = sm7Var.m;
                    k78Var.s = str2;
                    String str3 = (String) k78Var.Z0.get(str2);
                    if (str3 != null) {
                        k78Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(sm7Var.l)) {
                    String str4 = sm7Var.l;
                    k78Var.w = str4;
                    String str5 = (String) k78Var.Z0.get(str4);
                    if (str5 != null) {
                        k78Var.Z[6].setText(str5);
                    }
                }
                int i8 = sm7Var.k;
                if (i8 > 0 && sm7Var.j > 0 && sm7Var.i > 0) {
                    k78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i8), Integer.valueOf(sm7Var.j), Integer.valueOf(sm7Var.i)));
                }
                int i9 = sm7Var.h;
                if (i9 <= 0 || (i = sm7Var.g) <= 0 || (i2 = sm7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    k78Var.Z[8].setText(ag6.M0(2131747168, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i9;
                    k78Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(sm7Var.g), Integer.valueOf(sm7Var.f)));
                    break;
                }
            case 6:
                k78 k78Var2 = (k78) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    k78Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(k78Var2.K);
                        k78Var2.V1();
                        if (k78Var2.a0[0].getVisibility() == 0) {
                            k78Var2.Z[0].requestFocus();
                            pl.G3(k78Var2.Z[0]);
                        }
                        if (k78Var2.O0 == 1) {
                            k78Var2.E1(true);
                            break;
                        }
                    } else {
                        rj.u0(k78Var2.getParentActivity(), ag6.M0(2131743416, null), true);
                        break;
                    }
                }
                break;
            case 7:
                k78 k78Var3 = (k78) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    k78Var3.g1 = true;
                    k78Var3.N0(true);
                    k78Var3.finishFragment();
                    break;
                } else {
                    k78Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        rj.u0(k78Var3.getParentActivity(), ag6.M0(2131743416, null), true);
                        break;
                    } else {
                        k78Var3.P1(ag6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 8:
                ((f78) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 9:
                p pVar = (p) this.b;
                View view = (View) this.c;
                pVar.J0(false);
                view.callOnClick();
                break;
            case 10:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        g88 g88Var = pVar2.e0;
                        if (g88Var != null) {
                            pl.r(g88Var);
                            pVar2.e0 = null;
                        }
                        pVar2.i0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    rw3 rw3Var = pVar2.T;
                    try {
                        rw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pl.C3(2.5f, rw3Var, null);
                    rw3 rw3Var2 = pVar2.T;
                    rw3Var2.a.setText("");
                    rw3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.L0(ag6.M0(R.string.AppName, null), ag6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ag6.G(intValue, "Seconds", new Object[0]) : ag6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.L0(ag6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 11:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 12:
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
                    if (!z && (i98Var2 = pVar3.a1) != null) {
                        i98Var2.c(1);
                    }
                    pVar3.i0();
                    if (z && (i98Var = pVar3.a1) != null) {
                        i98Var.c(pVar3.g1);
                    }
                    long f0 = pVar3.f0();
                    if (f0 > 0) {
                        str = bjc.l(pVar3.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str = M0.title;
                    }
                    long e0 = pVar3.e0();
                    int i10 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? ag6.M0(z3 ? 2131744690 : z2 ? 2131744698 : 2131744757, null) : null;
                    if (!z) {
                        a0 = ag6.a0(null, null, 2131747075, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = ag6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = ag6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder U2 = pl.U2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        c41 b0 = c41.b0(S);
                        if (f0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i10, str6, U2) : b0.Q(i10, 36, U2);
                        } else {
                            I = b0.L(i10, M02, U2, ag6.M0(2131743145, null), new b47(b, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            d93 d93Var = new d93(pVar3, I, z2, messageArr, (byte) 4);
                            y21 y21Var = I.e;
                            if (y21Var != null) {
                                y21Var.setOnClickListener(d93Var);
                            }
                        }
                        I.k(z3);
                        break;
                    }
                }
                break;
            case 13:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                fkc fkcVar = pVar4.e1;
                if (fkcVar != null) {
                    fkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.J0(false);
                pVar4.A0 = true;
                pVar4.N0(true, true);
                ty2 ty2Var = pVar4.r;
                if (ty2Var != null) {
                    ty2Var.setVisibility(0);
                }
                s7 s7Var = pVar4.n;
                if (s7Var != null) {
                    s7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new bw2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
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
                i98 i98Var3 = pVar4.a1;
                if (i98Var3 != null) {
                    i98Var3.c(3);
                    break;
                }
                break;
            case 14:
                wc8 wc8Var = (wc8) this.b;
                ok5 ok5Var = (ok5) this.c;
                wc8Var.removeView(ok5Var);
                if (wc8Var.X1 == ok5Var) {
                    wc8Var.X1 = null;
                    break;
                }
                break;
            case 15:
                wc8 wc8Var2 = (wc8) this.b;
                bjb D = bjb.D((Activity) this.c, wc8Var2.w2);
                a40 a40Var = wc8Var2.G2;
                long j = (a40Var == null || (tjbVar = (tjb) a40Var.c) == null) ? 0L : tjbVar.currentPosition;
                File f2 = wc8Var2.I1.f();
                TL_stories.StoryItem storyItem = wc8Var2.I1.a;
                lfb lfbVar = new lfb();
                lfbVar.n = true;
                lfbVar.t = storyItem.media;
                int i11 = lfbVar.a;
                lfbVar.q = kh7.s1(i11).y1(storyItem.dialogId);
                lfbVar.r = storyItem.id;
                lfbVar.s = storyItem.caption;
                lfbVar.L = f2;
                lfbVar.M = false;
                lfbVar.k0 = 720;
                lfbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    lfbVar.K = false;
                    if (f2 != null) {
                        lfbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    lfbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i12 = 0;
                        while (true) {
                            if (i12 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i12);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    lfbVar.k0 = documentAttribute.w;
                                    lfbVar.l0 = documentAttribute.h;
                                    lfbVar.i = documentAttribute.duration;
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str8 = storyItem.firstFramePath;
                        if (str8 != null) {
                            lfbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i13 = 0; i13 < storyItem.media.document.thumbs.size(); i13++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i13);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    lfbVar.O = kr5.B(null, photoSize.bytes);
                                } else {
                                    ze4.H(i11);
                                    File L = ze4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        lfbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                lfbVar.z();
                lfbVar.e(storyItem);
                uib d = wib.d(wc8Var2.D0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i14 = D.c;
                if (!D.d) {
                    if (kh7.s1(i14).x2()) {
                        i5.b(i14);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (ajbVar = D.n) != null && ajbVar.getParent() == null) {
                            pl.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = lfbVar;
                        hhb.a(i14, lfbVar);
                        lfb lfbVar2 = D.L1;
                        D.P1 = (lfbVar2 == null || !lfbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = pl.M(100.0f);
                            Point point = pl.q;
                            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
                            D.H = pl.M(8.0f);
                        }
                        D.r.c();
                        oib oibVar = D.i0;
                        boolean z4 = D.K;
                        oibVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        pl.g2(D.b);
                        lfb lfbVar3 = D.L1;
                        if (lfbVar3 != null) {
                            D.d1.setText(lfbVar3.C0);
                        }
                        D.K(new khb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new db8(wc8Var2, (byte) 12);
                D.S = new f65(wc8Var2, D, b2);
                break;
            case 16:
                ((ljb) ((rc8) this.b).x.K1).h(new mr8(((ujb) this.c).f, 14, false));
                break;
            case 17:
                ((eg8) this.b).s((Bitmap) this.c);
                break;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                w73 w73Var = (w73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                ai5.U0(photoViewer.F, photoViewer.l4, w73Var, null);
                break;
            case 19:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                di8 di8Var = (di8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (di8Var.getWindow() != null) {
                    di8Var.r0(true);
                    bw1 bw1Var = photoViewer2.k4;
                    if (bw1Var != null && (ns1Var = bw1Var.a0) != null) {
                        ns1Var.M0(false);
                        break;
                    }
                }
                break;
            case 20:
                dcc dccVar = (dcc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                dccVar.a(bitmap);
                break;
            case 21:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                qi8 qi8Var = (qi8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                qi8Var.e.h();
                qi8Var.c.postRunnable(new cl6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 22:
                tm tmVar = (tm) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = tmVar.h;
                qm qmVar = tmVar.n;
                if (qmVar != null) {
                    arrayList.add(qmVar);
                }
                qm qmVar2 = tmVar.r;
                if (qmVar2 != null) {
                    arrayList.add(qmVar2);
                }
                qm qmVar3 = tmVar.s;
                if (qmVar3 != null) {
                    arrayList.add(qmVar3);
                }
                tmVar.n = new qm(bitmap2);
                tmVar.r = null;
                tmVar.s = null;
                tmVar.t();
                break;
            case 23:
                fi8 fi8Var = (fi8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = fi8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                jj8 jj8Var = photoViewer4.F2;
                if (jj8Var != null) {
                    jj8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 24:
                mi8 mi8Var = (mi8) this.b;
                bnc bncVar = (bnc) this.c;
                if (bncVar.U() > 0 && bncVar.S() >= bncVar.U() - 590) {
                    mi8Var.a.f0.invalidate();
                    break;
                }
                break;
            case 25:
                s sVar = (s) this.b;
                qi8 qi8Var2 = (qi8) this.c;
                qi8Var2.e.h();
                qi8Var2.c.postRunnable(new cl6(b2));
                try {
                    sVar.b.f0.removeView(qi8Var2);
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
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
                pj8 pj8Var = (pj8) this.c;
                vVar2.r.r4 = false;
                if (!pj8Var.s) {
                    pj8Var.a.v0(false, true);
                    break;
                }
                break;
            case 28:
                gi8 gi8Var = (gi8) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (gi8Var.b.o4 == runnable2) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                al8 al8Var = (al8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (al8Var.a == surfaceTexture && al8Var.getSurfaceTexture() == null) {
                    al8Var.setSurfaceTexture(surfaceTexture);
                    break;
                }
                break;
        }
    }
}
