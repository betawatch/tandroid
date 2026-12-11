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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m38(Object obj, Object obj2, byte b) {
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
        la8 la8Var;
        la8 la8Var2;
        akb akbVar;
        tkb tkbVar;
        ws1 ws1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                m48 m48Var = (m48) this.b;
                View view = (View) this.c;
                if (view instanceof p64) {
                    p64 p64Var = (p64) view;
                    p64Var.m();
                    m48Var.x0(p64Var, true);
                    break;
                }
                break;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, jh6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                x48 x48Var = (x48) this.b;
                ei9 ei9Var = (ei9) this.c;
                x48Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) x48Var.h(x48Var.f(), true, false, false).c;
                RectF f = x48Var.f();
                Object obj = x48Var.a.b;
                x48Var.w = new ny(byteBuffer, 0, f);
                x48Var.a(false);
                ei9Var.run();
                break;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                nm2[] nm2VarArr = passcodeActivity.n.f;
                int length = nm2VarArr.length;
                while (i3 < length) {
                    nm2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 4:
                z58 z58Var = (z58) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) z58Var.c;
                c8Var.setText(jh6.M0(!passcodeActivity2.E ? 2131747311 : 2131747312, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.y0();
                if (passcodeActivity2.r0()) {
                    passcodeActivity2.h.setInputType(524417);
                    am.W3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 5:
                ((PasskeysActivity) this.b).a0((TL_account.Passkey) this.c);
                break;
            case 6:
                ((qkc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 7:
                m88 m88Var = (m88) this.b;
                rn7 rn7Var = (rn7) this.c;
                int[] iArr = m88Var.y;
                byte b3 = rn7Var.a;
                if (b3 == 2) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = m88Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) m88Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    m88Var.G = tL_secureRequiredType;
                                    m88Var.U1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = m88Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    m88Var.G = tL_secureRequiredType2;
                                    m88Var.U1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(m88Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = m88Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    m88Var.G = tL_secureRequiredType3;
                                    m88Var.U1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(m88Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = m88Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) m88Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                m88Var.G = tL_secureRequiredType4;
                                m88Var.U1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.b)) {
                    m88Var.Z[0].setText(rn7Var.b);
                }
                if (!TextUtils.isEmpty(rn7Var.d)) {
                    m88Var.Z[1].setText(rn7Var.d);
                }
                if (!TextUtils.isEmpty(rn7Var.c)) {
                    m88Var.Z[2].setText(rn7Var.c);
                }
                if (!TextUtils.isEmpty(rn7Var.e)) {
                    m88Var.Z[7].setText(rn7Var.e);
                }
                int i8 = rn7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        m88Var.x = "male";
                        m88Var.Z[4].setText(jh6.M0(2131747166, null));
                    } else if (i8 == 2) {
                        m88Var.x = "female";
                        m88Var.Z[4].setText(jh6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.m)) {
                    String str2 = rn7Var.m;
                    m88Var.s = str2;
                    String str3 = (String) m88Var.Z0.get(str2);
                    if (str3 != null) {
                        m88Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(rn7Var.l)) {
                    String str4 = rn7Var.l;
                    m88Var.w = str4;
                    String str5 = (String) m88Var.Z0.get(str4);
                    if (str5 != null) {
                        m88Var.Z[6].setText(str5);
                    }
                }
                int i9 = rn7Var.k;
                if (i9 > 0 && rn7Var.j > 0 && rn7Var.i > 0) {
                    m88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(rn7Var.j), Integer.valueOf(rn7Var.i)));
                }
                int i10 = rn7Var.h;
                if (i10 <= 0 || (i = rn7Var.g) <= 0 || (i2 = rn7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    m88Var.Z[8].setText(jh6.M0(2131747152, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    m88Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(rn7Var.g), Integer.valueOf(rn7Var.f)));
                    break;
                }
                break;
            case 8:
                m88 m88Var2 = (m88) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    m88Var2.K = password;
                    if (TwoStepVerificationActivity.c0(password, false)) {
                        TwoStepVerificationActivity.g0(m88Var2.K);
                        m88Var2.W1();
                        if (m88Var2.a0[0].getVisibility() == 0) {
                            m88Var2.Z[0].requestFocus();
                            am.H3(m88Var2.Z[0]);
                        }
                        if (m88Var2.O0 == 1) {
                            m88Var2.F1(true);
                            break;
                        }
                    } else {
                        ck.u0(m88Var2.getParentActivity(), jh6.M0(2131743394, null), true);
                        break;
                    }
                }
                break;
            case 9:
                m88 m88Var3 = (m88) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    m88Var3.g1 = true;
                    m88Var3.O0(true);
                    m88Var3.finishFragment();
                    break;
                } else {
                    m88Var3.R1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ck.u0(m88Var3.getParentActivity(), jh6.M0(2131743394, null), true);
                        break;
                    } else {
                        m88Var3.Q1(jh6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 10:
                ((h88) this.b).a.L = ((TLRPC.TL_error) this.c).text;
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
                        i98 i98Var = pVar2.e0;
                        if (i98Var != null) {
                            am.r(i98Var);
                            pVar2.e0 = null;
                        }
                        pVar2.j0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    xw3 xw3Var = pVar2.T;
                    try {
                        xw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    am.D3(2.5f, xw3Var, null);
                    xw3 xw3Var2 = pVar2.T;
                    xw3Var2.a.setText("");
                    xw3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.M0(jh6.M0(R.string.AppName, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.M0(jh6.M0(R.string.AppName, null), tL_error2.text);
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
                    if (!z && (la8Var2 = pVar3.a1) != null) {
                        la8Var2.d(1);
                    }
                    pVar3.j0();
                    if (z && (la8Var = pVar3.a1) != null) {
                        la8Var.d(pVar3.g1);
                    }
                    long g0 = pVar3.g0();
                    if (g0 > 0) {
                        str = rjc.l(pVar3.getMessagesController().X1(Long.valueOf(g0)));
                    } else if (g0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                        str = M0.title;
                    }
                    long f0 = pVar3.f0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? jh6.M0(z3 ? 2131744668 : z2 ? 2131744676 : 2131744735, null) : null;
                    if (!z) {
                        a0 = jh6.a0(null, null, 2131747059, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = jh6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                    } else {
                        a0 = jh6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) f0, ',', str);
                    }
                    SpannableStringBuilder V2 = am.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (g0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, V2) : b0.Q(i11, 36, V2);
                        } else {
                            I = b0.L(i11, M02, V2, jh6.M0(2131743123, null), new z47(b, g0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            l93 l93Var = new l93(pVar3, I, z2, messageArr, (byte) 4);
                            i31 i31Var = I.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(l93Var);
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
                xkc xkcVar = pVar4.e1;
                if (xkcVar != null) {
                    xkcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.K0(false);
                pVar4.A0 = true;
                pVar4.O0(true, true);
                az2 az2Var = pVar4.r;
                if (az2Var != null) {
                    az2Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new jw2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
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
                la8 la8Var3 = pVar4.a1;
                if (la8Var3 != null) {
                    la8Var3.d(3);
                    break;
                }
                break;
            case 16:
                sb8 sb8Var = (sb8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    li7 messagesController = sb8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    sb8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new wc7(messagesController, (byte) 26));
                }
                break;
            case 17:
                zd8 zd8Var = (zd8) this.b;
                xl5 xl5Var = (xl5) this.c;
                zd8Var.removeView(xl5Var);
                if (zd8Var.D1 == xl5Var) {
                    zd8Var.D1 = null;
                    break;
                }
                break;
            case 18:
                zd8 zd8Var2 = (zd8) this.b;
                bkb D = bkb.D((Activity) this.c, zd8Var2.c2);
                k40 k40Var = zd8Var2.m2;
                long j = (k40Var == null || (tkbVar = (tkb) k40Var.c) == null) ? 0L : tkbVar.currentPosition;
                File f2 = zd8Var2.o1.f();
                TL_stories.StoryItem storyItem = zd8Var2.o1.a;
                kgb kgbVar = new kgb();
                kgbVar.n = true;
                kgbVar.t = storyItem.media;
                int i12 = kgbVar.a;
                kgbVar.q = li7.s1(i12).y1(storyItem.dialogId);
                kgbVar.r = storyItem.id;
                kgbVar.s = storyItem.caption;
                kgbVar.L = f2;
                kgbVar.M = false;
                kgbVar.k0 = 720;
                kgbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    kgbVar.K = false;
                    if (f2 != null) {
                        kgbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    kgbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    kgbVar.k0 = documentAttribute.w;
                                    kgbVar.l0 = documentAttribute.h;
                                    kgbVar.i = documentAttribute.duration;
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
                            kgbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    kgbVar.O = us5.B(null, photoSize.bytes);
                                } else {
                                    gf4.H(i12);
                                    File L = gf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        kgbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                kgbVar.z();
                kgbVar.e(storyItem);
                ujb d = wjb.d(zd8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (li7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (akbVar = D.n) != null && akbVar.getParent() == null) {
                            am.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = kgbVar;
                        gib.a(i15, kgbVar);
                        kgb kgbVar2 = D.L1;
                        D.P1 = (kgbVar2 == null || !kgbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = am.M(100.0f);
                            Point point = am.q;
                            rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
                            D.H = am.M(8.0f);
                        }
                        D.r.c();
                        ojb ojbVar = D.i0;
                        boolean z4 = D.K;
                        ojbVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        am.h2(D.b);
                        kgb kgbVar3 = D.L1;
                        if (kgbVar3 != null) {
                            D.d1.setText(kgbVar3.C0);
                        }
                        D.K(new jib(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new gc8(zd8Var2, (byte) 12);
                D.S = new p75(zd8Var2, D, b2);
                break;
            case 19:
                ((lkb) ((ud8) this.b).x.q1).h(new os8(((ukb) this.c).f, 14, false));
                break;
            case 20:
                ((hh8) this.b).s((Bitmap) this.c);
                break;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                e83 e83Var = (e83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                jj5.U0(photoViewer.F, photoViewer.l4, e83Var, null);
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                gj8 gj8Var = (gj8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (gj8Var.getWindow() != null) {
                    gj8Var.r0(true);
                    hw1 hw1Var = photoViewer2.k4;
                    if (hw1Var != null && (ws1Var = hw1Var.a0) != null) {
                        ws1Var.M0(false);
                        break;
                    }
                }
                break;
            case 23:
                xcc xccVar = (xcc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                xccVar.a(bitmap);
                break;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                uj8 uj8Var = (uj8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                uj8Var.e.h();
                uj8Var.c.postRunnable(new km6(b));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 25:
                en enVar = (en) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = enVar.h;
                bn bnVar = enVar.n;
                if (bnVar != null) {
                    arrayList2.add(bnVar);
                }
                bn bnVar2 = enVar.r;
                if (bnVar2 != null) {
                    arrayList2.add(bnVar2);
                }
                bn bnVar3 = enVar.s;
                if (bnVar3 != null) {
                    arrayList2.add(bnVar3);
                }
                enVar.n = new bn(bitmap2);
                enVar.r = null;
                enVar.s = null;
                enVar.t();
                break;
            case 26:
                jj8 jj8Var = (jj8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = jj8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                pk8 pk8Var = photoViewer4.F2;
                if (pk8Var != null) {
                    pk8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 27:
                qj8 qj8Var = (qj8) this.b;
                tnc tncVar = (tnc) this.c;
                if (tncVar.U() > 0 && tncVar.S() >= tncVar.U() - 590) {
                    qj8Var.a.f0.invalidate();
                    break;
                }
                break;
            case 28:
                s sVar = (s) this.b;
                uj8 uj8Var2 = (uj8) this.c;
                uj8Var2.e.h();
                uj8Var2.c.postRunnable(new km6(b));
                try {
                    sVar.b.f0.removeView(uj8Var2);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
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
