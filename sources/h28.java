// default package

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h28(Object obj, Object obj2, byte b) {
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
        rb8 rb8Var;
        rb8 rb8Var2;
        wlb wlbVar;
        pmb pmbVar;
        ws1 ws1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((j28) this.b).a0(((iic) this.c).d);
                break;
            case 1:
                s58 s58Var = (s58) this.b;
                View view = (View) this.c;
                if (view instanceof h74) {
                    h74 h74Var = (h74) view;
                    h74Var.m();
                    s58Var.x0(h74Var, true);
                    break;
                }
                break;
            case 2:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ii6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 3:
                c68 c68Var = (c68) this.b;
                kj9 kj9Var = (kj9) this.c;
                c68Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) c68Var.h(c68Var.f(), true, false, false).c;
                RectF f = c68Var.f();
                Object obj = c68Var.a.b;
                c68Var.w = new oy(byteBuffer, 0, f);
                c68Var.a(false);
                kj9Var.run();
                break;
            case 4:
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
            case 5:
                e78 e78Var = (e78) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) e78Var.c;
                c8Var.setText(ii6.M0(!passcodeActivity2.E ? 2131747295 : 2131747296, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.y0();
                if (passcodeActivity2.r0()) {
                    passcodeActivity2.h.setInputType(524417);
                    bm.W3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 6:
                ((PasskeysActivity) this.b).a0((TL_account.Passkey) this.c);
                break;
            case 7:
                ((smc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 8:
                s98 s98Var = (s98) this.b;
                so7 so7Var = (so7) this.c;
                int[] iArr = s98Var.y;
                byte b3 = so7Var.a;
                if (b3 == 2) {
                    if (!(s98Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = s98Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) s98Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    s98Var.G = tL_secureRequiredType;
                                    s98Var.U1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(s98Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = s98Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) s98Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    s98Var.G = tL_secureRequiredType2;
                                    s98Var.U1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(s98Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = s98Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) s98Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    s98Var.G = tL_secureRequiredType3;
                                    s98Var.U1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(s98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = s98Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) s98Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                s98Var.G = tL_secureRequiredType4;
                                s98Var.U1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(so7Var.b)) {
                    s98Var.Z[0].setText(so7Var.b);
                }
                if (!TextUtils.isEmpty(so7Var.d)) {
                    s98Var.Z[1].setText(so7Var.d);
                }
                if (!TextUtils.isEmpty(so7Var.c)) {
                    s98Var.Z[2].setText(so7Var.c);
                }
                if (!TextUtils.isEmpty(so7Var.e)) {
                    s98Var.Z[7].setText(so7Var.e);
                }
                int i8 = so7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        s98Var.x = "male";
                        s98Var.Z[4].setText(ii6.M0(2131747150, null));
                    } else if (i8 == 2) {
                        s98Var.x = "female";
                        s98Var.Z[4].setText(ii6.M0(2131747211, null));
                    }
                }
                if (!TextUtils.isEmpty(so7Var.m)) {
                    String str2 = so7Var.m;
                    s98Var.s = str2;
                    String str3 = (String) s98Var.Z0.get(str2);
                    if (str3 != null) {
                        s98Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(so7Var.l)) {
                    String str4 = so7Var.l;
                    s98Var.w = str4;
                    String str5 = (String) s98Var.Z0.get(str4);
                    if (str5 != null) {
                        s98Var.Z[6].setText(str5);
                    }
                }
                int i9 = so7Var.k;
                if (i9 > 0 && so7Var.j > 0 && so7Var.i > 0) {
                    s98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(so7Var.j), Integer.valueOf(so7Var.i)));
                }
                int i10 = so7Var.h;
                if (i10 <= 0 || (i = so7Var.g) <= 0 || (i2 = so7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    s98Var.Z[8].setText(ii6.M0(2131747136, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    s98Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(so7Var.g), Integer.valueOf(so7Var.f)));
                    break;
                }
                break;
            case 9:
                s98 s98Var2 = (s98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    s98Var2.K = password;
                    if (TwoStepVerificationActivity.c0(password, false)) {
                        TwoStepVerificationActivity.g0(s98Var2.K);
                        s98Var2.W1();
                        if (s98Var2.a0[0].getVisibility() == 0) {
                            s98Var2.Z[0].requestFocus();
                            bm.H3(s98Var2.Z[0]);
                        }
                        if (s98Var2.O0 == 1) {
                            s98Var2.F1(true);
                            break;
                        }
                    } else {
                        dk.u0(s98Var2.getParentActivity(), ii6.M0(2131743378, null), true);
                        break;
                    }
                }
                break;
            case 10:
                s98 s98Var3 = (s98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    s98Var3.g1 = true;
                    s98Var3.O0(true);
                    s98Var3.finishFragment();
                    break;
                } else {
                    s98Var3.R1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(s98Var3.getParentActivity(), ii6.M0(2131743378, null), true);
                        break;
                    } else {
                        s98Var3.Q1(ii6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 11:
                ((n98) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 12:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.K0(false);
                view2.callOnClick();
                break;
            case 13:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.O0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        oa8 oa8Var = pVar2.e0;
                        if (oa8Var != null) {
                            bm.r(oa8Var);
                            pVar2.e0 = null;
                        }
                        pVar2.j0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    ox3 ox3Var = pVar2.T;
                    try {
                        ox3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(2.5f, ox3Var, null);
                    ox3 ox3Var2 = pVar2.T;
                    ox3Var2.a.setText("");
                    ox3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.M0(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.M0(ii6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 14:
                ((p) this.b).w0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 15:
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
                    if (!z && (rb8Var2 = pVar3.a1) != null) {
                        rb8Var2.c(1);
                    }
                    pVar3.j0();
                    if (z && (rb8Var = pVar3.a1) != null) {
                        rb8Var.c(pVar3.g1);
                    }
                    long g0 = pVar3.g0();
                    if (g0 > 0) {
                        str = tlc.l(pVar3.getMessagesController().X1(Long.valueOf(g0)));
                    } else if (g0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                        str = M0.title;
                    }
                    long f0 = pVar3.f0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? ii6.M0(z3 ? 2131744652 : z2 ? 2131744660 : 2131744719, null) : null;
                    if (!z) {
                        a0 = ii6.a0(null, null, 2131747043, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = ii6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                    } else {
                        a0 = ii6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) f0, ',', str);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (g0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, V2) : b0.Q(i11, 36, V2);
                        } else {
                            I = b0.L(i11, M02, V2, ii6.M0(2131743107, null), new y57(b, g0));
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
            case 16:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                zmc zmcVar = pVar4.e1;
                if (zmcVar != null) {
                    zmcVar.a(tL_payments_paymentVerificationNeeded);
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
                rb8 rb8Var3 = pVar4.a1;
                if (rb8Var3 != null) {
                    rb8Var3.c(3);
                    break;
                }
                break;
            case 17:
                yc8 yc8Var = (yc8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    mj7 messagesController = yc8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    yc8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new xd7(messagesController, (byte) 26));
                }
                break;
            case 18:
                ff8 ff8Var = (ff8) this.b;
                vm5 vm5Var = (vm5) this.c;
                ff8Var.removeView(vm5Var);
                if (ff8Var.E1 == vm5Var) {
                    ff8Var.E1 = null;
                    break;
                }
                break;
            case 19:
                ff8 ff8Var2 = (ff8) this.b;
                xlb D = xlb.D((Activity) this.c, ff8Var2.d2);
                k40 k40Var = ff8Var2.n2;
                long j = (k40Var == null || (pmbVar = (pmb) k40Var.c) == null) ? 0L : pmbVar.currentPosition;
                File f2 = ff8Var2.p1.f();
                TL_stories.StoryItem storyItem = ff8Var2.p1.a;
                gib gibVar = new gib();
                gibVar.n = true;
                gibVar.t = storyItem.media;
                int i12 = gibVar.a;
                gibVar.q = mj7.s1(i12).y1(storyItem.dialogId);
                gibVar.r = storyItem.id;
                gibVar.s = storyItem.caption;
                gibVar.L = f2;
                gibVar.M = false;
                gibVar.k0 = 720;
                gibVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    gibVar.K = false;
                    if (f2 != null) {
                        gibVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    gibVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    gibVar.k0 = documentAttribute.w;
                                    gibVar.l0 = documentAttribute.h;
                                    gibVar.i = documentAttribute.duration;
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
                            gibVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    gibVar.O = st5.B(null, photoSize.bytes);
                                } else {
                                    xf4.H(i12);
                                    File L = xf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        gibVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                gibVar.z();
                gibVar.e(storyItem);
                qlb d = slb.d(ff8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (mj7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (wlbVar = D.n) != null && wlbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = gibVar;
                        dkb.a(i15, gibVar);
                        gib gibVar2 = D.L1;
                        D.P1 = (gibVar2 == null || !gibVar2.K) ? 0 : 1;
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
                        klb klbVar = D.i0;
                        boolean z4 = D.K;
                        klbVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        gib gibVar3 = D.L1;
                        if (gibVar3 != null) {
                            D.d1.setText(gibVar3.C0);
                        }
                        D.K(new gkb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new md8(ff8Var2, (byte) 12);
                D.S = new i85(ff8Var2, D, b2);
                break;
            case 20:
                ((hmb) ((af8) this.b).x.r1).h(new st8(((qmb) this.c).f, 14, false));
                break;
            case 21:
                ((mi8) this.b).s((Bitmap) this.c);
                break;
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                s83 s83Var = (s83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                hk5.U0(photoViewer.F, photoViewer.l4, s83Var, null);
                break;
            case 23:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                lk8 lk8Var = (lk8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (lk8Var.getWindow() != null) {
                    lk8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                        ws1Var.M0(false);
                        break;
                    }
                }
                break;
            case 24:
                zec zecVar = (zec) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                zecVar.a(bitmap);
                break;
            case 25:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                yk8 yk8Var = (yk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                yk8Var.e.h();
                yk8Var.c.postRunnable(new ln6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                break;
            case 26:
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
            case 27:
                nk8 nk8Var = (nk8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = nk8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                tl8 tl8Var = photoViewer4.F2;
                if (tl8Var != null) {
                    tl8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 28:
                uk8 uk8Var = (uk8) this.b;
                vpc vpcVar = (vpc) this.c;
                if (vpcVar.U() > 0 && vpcVar.S() >= vpcVar.U() - 590) {
                    uk8Var.a.f0.invalidate();
                    break;
                }
                break;
            default:
                s sVar = (s) this.b;
                yk8 yk8Var2 = (yk8) this.c;
                yk8Var2.e.h();
                yk8Var2.c.postRunnable(new ln6(b2));
                try {
                    sVar.b.f0.removeView(yk8Var2);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
        }
    }
}
