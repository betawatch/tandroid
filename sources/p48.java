// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p48(Object obj, Object obj2, byte b) {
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
        e41 I;
        nb8 nb8Var;
        nb8 nb8Var2;
        mlb mlbVar;
        fmb fmbVar;
        ws1 ws1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                o58 o58Var = (o58) this.b;
                View view = (View) this.c;
                if (view instanceof e74) {
                    e74 e74Var = (e74) view;
                    e74Var.m();
                    o58Var.x0(e74Var, true);
                    break;
                }
                break;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, fi6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 2:
                y58 y58Var = (y58) this.b;
                gj9 gj9Var = (gj9) this.c;
                y58Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) y58Var.h(y58Var.f(), true, false, false).c;
                RectF f = y58Var.f();
                Object obj = y58Var.a.b;
                y58Var.w = new oy(byteBuffer, 0, f);
                y58Var.a(false);
                gj9Var.run();
                break;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                zm2[] zm2VarArr = passcodeActivity.n.f;
                int length = zm2VarArr.length;
                while (i3 < length) {
                    zm2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 4:
                a78 a78Var = (a78) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) a78Var.c;
                c8Var.setText(fi6.M0(!passcodeActivity2.E ? 2131747295 : 2131747296, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.y0();
                if (passcodeActivity2.r0()) {
                    passcodeActivity2.h.setInputType(524417);
                    bm.W3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 5:
                ((PasskeysActivity) this.b).a0((TL_account.Passkey) this.c);
                break;
            case 6:
                ((jmc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 7:
                o98 o98Var = (o98) this.b;
                oo7 oo7Var = (oo7) this.c;
                int[] iArr = o98Var.y;
                byte b3 = oo7Var.a;
                if (b3 == 2) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = o98Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) o98Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    o98Var.G = tL_secureRequiredType;
                                    o98Var.U1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = o98Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    o98Var.G = tL_secureRequiredType2;
                                    o98Var.U1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(o98Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = o98Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    o98Var.G = tL_secureRequiredType3;
                                    o98Var.U1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(o98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = o98Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) o98Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                o98Var.G = tL_secureRequiredType4;
                                o98Var.U1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.b)) {
                    o98Var.Z[0].setText(oo7Var.b);
                }
                if (!TextUtils.isEmpty(oo7Var.d)) {
                    o98Var.Z[1].setText(oo7Var.d);
                }
                if (!TextUtils.isEmpty(oo7Var.c)) {
                    o98Var.Z[2].setText(oo7Var.c);
                }
                if (!TextUtils.isEmpty(oo7Var.e)) {
                    o98Var.Z[7].setText(oo7Var.e);
                }
                int i8 = oo7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        o98Var.x = "male";
                        o98Var.Z[4].setText(fi6.M0(2131747150, null));
                    } else if (i8 == 2) {
                        o98Var.x = "female";
                        o98Var.Z[4].setText(fi6.M0(2131747211, null));
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.m)) {
                    String str2 = oo7Var.m;
                    o98Var.s = str2;
                    String str3 = (String) o98Var.Z0.get(str2);
                    if (str3 != null) {
                        o98Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(oo7Var.l)) {
                    String str4 = oo7Var.l;
                    o98Var.w = str4;
                    String str5 = (String) o98Var.Z0.get(str4);
                    if (str5 != null) {
                        o98Var.Z[6].setText(str5);
                    }
                }
                int i9 = oo7Var.k;
                if (i9 > 0 && oo7Var.j > 0 && oo7Var.i > 0) {
                    o98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(oo7Var.j), Integer.valueOf(oo7Var.i)));
                }
                int i10 = oo7Var.h;
                if (i10 <= 0 || (i = oo7Var.g) <= 0 || (i2 = oo7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    o98Var.Z[8].setText(fi6.M0(2131747136, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    o98Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(oo7Var.g), Integer.valueOf(oo7Var.f)));
                    break;
                }
                break;
            case 8:
                o98 o98Var2 = (o98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    o98Var2.K = password;
                    if (TwoStepVerificationActivity.c0(password, false)) {
                        TwoStepVerificationActivity.g0(o98Var2.K);
                        o98Var2.W1();
                        if (o98Var2.a0[0].getVisibility() == 0) {
                            o98Var2.Z[0].requestFocus();
                            bm.H3(o98Var2.Z[0]);
                        }
                        if (o98Var2.O0 == 1) {
                            o98Var2.F1(true);
                            break;
                        }
                    } else {
                        dk.u0(o98Var2.getParentActivity(), fi6.M0(2131743378, null), true);
                        break;
                    }
                }
                break;
            case 9:
                o98 o98Var3 = (o98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    o98Var3.g1 = true;
                    o98Var3.O0(true);
                    o98Var3.finishFragment();
                    break;
                } else {
                    o98Var3.R1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(o98Var3.getParentActivity(), fi6.M0(2131743378, null), true);
                        break;
                    } else {
                        o98Var3.Q1(fi6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 10:
                ((j98) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 11:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.K0(false);
                view2.callOnClick();
                break;
            case 12:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.O0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        ka8 ka8Var = pVar2.e0;
                        if (ka8Var != null) {
                            bm.r(ka8Var);
                            pVar2.e0 = null;
                        }
                        pVar2.j0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    lx3 lx3Var = pVar2.T;
                    try {
                        lx3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(2.5f, lx3Var, null);
                    lx3 lx3Var2 = pVar2.T;
                    lx3Var2.a.setText("");
                    lx3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.M0(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.M0(fi6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 13:
                ((p) this.b).w0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 14:
                p pVar3 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.I1;
                }
                if (parentActivity != null) {
                    pVar3.b1 = true;
                    pVar3.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.c1;
                    boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z && (nb8Var2 = pVar3.a1) != null) {
                        nb8Var2.c(1);
                    }
                    pVar3.j0();
                    if (z && (nb8Var = pVar3.a1) != null) {
                        nb8Var.c(pVar3.g1);
                    }
                    long g0 = pVar3.g0();
                    if (g0 > 0) {
                        str = klc.l(pVar3.getMessagesController().X1(Long.valueOf(g0)));
                    } else if (g0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                        str = M0.title;
                    }
                    long f0 = pVar3.f0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? fi6.M0(z3 ? 2131744652 : z2 ? 2131744660 : 2131744719, null) : null;
                    if (!z) {
                        a0 = fi6.a0(null, null, 2131747043, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = fi6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                    } else {
                        a0 = fi6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) f0, ',', str);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (g0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, V2) : b0.Q(i11, 36, V2);
                        } else {
                            I = b0.L(i11, M02, V2, fi6.M0(2131743107, null), new u57(b, g0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            z93 z93Var = new z93(pVar3, I, z2, messageArr, (byte) 4);
                            i31 i31Var = I.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(z93Var);
                            }
                        }
                        I.k(z3);
                        break;
                    }
                }
                break;
            case 15:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                qmc qmcVar = pVar4.e1;
                if (qmcVar != null) {
                    qmcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.K0(false);
                pVar4.A0 = true;
                pVar4.O0(true, true);
                nz2 nz2Var = pVar4.r;
                if (nz2Var != null) {
                    nz2Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new ww2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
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
                nb8 nb8Var3 = pVar4.a1;
                if (nb8Var3 != null) {
                    nb8Var3.c(3);
                    break;
                }
                break;
            case 16:
                uc8 uc8Var = (uc8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ij7 messagesController = uc8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    uc8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new td7(messagesController, (byte) 26));
                }
                break;
            case 17:
                bf8 bf8Var = (bf8) this.b;
                sm5 sm5Var = (sm5) this.c;
                bf8Var.removeView(sm5Var);
                if (bf8Var.E1 == sm5Var) {
                    bf8Var.E1 = null;
                    break;
                }
                break;
            case 18:
                bf8 bf8Var2 = (bf8) this.b;
                nlb D = nlb.D((Activity) this.c, bf8Var2.d2);
                k40 k40Var = bf8Var2.n2;
                long j = (k40Var == null || (fmbVar = (fmb) k40Var.c) == null) ? 0L : fmbVar.currentPosition;
                File f2 = bf8Var2.p1.f();
                TL_stories.StoryItem storyItem = bf8Var2.p1.a;
                whb whbVar = new whb();
                whbVar.n = true;
                whbVar.t = storyItem.media;
                int i12 = whbVar.a;
                whbVar.q = ij7.s1(i12).y1(storyItem.dialogId);
                whbVar.r = storyItem.id;
                whbVar.s = storyItem.caption;
                whbVar.L = f2;
                whbVar.M = false;
                whbVar.k0 = 720;
                whbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    whbVar.K = false;
                    if (f2 != null) {
                        whbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    whbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    whbVar.k0 = documentAttribute.w;
                                    whbVar.l0 = documentAttribute.h;
                                    whbVar.i = documentAttribute.duration;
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
                            whbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    whbVar.O = pt5.B(null, photoSize.bytes);
                                } else {
                                    uf4.H(i12);
                                    File L = uf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        whbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                whbVar.z();
                whbVar.e(storyItem);
                glb d = ilb.d(bf8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (ij7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (mlbVar = D.n) != null && mlbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = whbVar;
                        tjb.a(i15, whbVar);
                        whb whbVar2 = D.L1;
                        D.P1 = (whbVar2 == null || !whbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = bm.M(100.0f);
                            Point point = bm.q;
                            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                        }
                        D.r.c();
                        alb albVar = D.i0;
                        boolean z4 = D.K;
                        albVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        whb whbVar3 = D.L1;
                        if (whbVar3 != null) {
                            D.d1.setText(whbVar3.C0);
                        }
                        D.K(new wjb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new id8(bf8Var2, (byte) 12);
                D.S = new f85(bf8Var2, D, b2);
                break;
            case 19:
                ((xlb) ((we8) this.b).x.r1).h(new ot8(((gmb) this.c).f, 14, false));
                break;
            case 20:
                ((ii8) this.b).s((Bitmap) this.c);
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                s83 s83Var = (s83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                ek5.U0(photoViewer.F, photoViewer.l4, s83Var, null);
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                hk8 hk8Var = (hk8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (hk8Var.getWindow() != null) {
                    hk8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                        ws1Var.M0(false);
                        break;
                    }
                }
                break;
            case 23:
                qec qecVar = (qec) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                qecVar.a(bitmap);
                break;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                uk8 uk8Var = (uk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                uk8Var.e.h();
                uk8Var.c.postRunnable(new in6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 25:
                fn fnVar = (fn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = fnVar.h;
                cn cnVar = fnVar.n;
                if (cnVar != null) {
                    arrayList2.add(cnVar);
                }
                cn cnVar2 = fnVar.r;
                if (cnVar2 != null) {
                    arrayList2.add(cnVar2);
                }
                cn cnVar3 = fnVar.s;
                if (cnVar3 != null) {
                    arrayList2.add(cnVar3);
                }
                fnVar.n = new cn(bitmap2);
                fnVar.r = null;
                fnVar.s = null;
                fnVar.t();
                break;
            case 26:
                jk8 jk8Var = (jk8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = jk8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                pl8 pl8Var = photoViewer4.F2;
                if (pl8Var != null) {
                    pl8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 27:
                qk8 qk8Var = (qk8) this.b;
                mpc mpcVar = (mpc) this.c;
                if (mpcVar.U() > 0 && mpcVar.S() >= mpcVar.U() - 590) {
                    qk8Var.a.f0.invalidate();
                    break;
                }
                break;
            case 28:
                s sVar = (s) this.b;
                uk8 uk8Var2 = (uk8) this.c;
                uk8Var2.e.h();
                uk8Var2.c.postRunnable(new in6(b2));
                try {
                    sVar.b.f0.removeView(uk8Var2);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                break;
        }
    }
}
