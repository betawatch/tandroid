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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k28(Object obj, Object obj2, byte b) {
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
        tb8 tb8Var;
        tb8 tb8Var2;
        ylb ylbVar;
        rmb rmbVar;
        ws1 ws1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((m28) this.b).a0(((kic) this.c).d);
                break;
            case 1:
                u58 u58Var = (u58) this.b;
                View view = (View) this.c;
                if (view instanceof h74) {
                    h74 h74Var = (h74) view;
                    h74Var.m();
                    u58Var.x0(h74Var, true);
                    break;
                }
                break;
            case 2:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ki6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                e68 e68Var = (e68) this.b;
                mj9 mj9Var = (mj9) this.c;
                e68Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) e68Var.h(e68Var.f(), true, false, false).c;
                RectF f = e68Var.f();
                Object obj = e68Var.a.b;
                e68Var.w = new oy(byteBuffer, 0, f);
                e68Var.a(false);
                mj9Var.run();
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
                g78 g78Var = (g78) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) g78Var.c;
                c8Var.setText(ki6.M0(!passcodeActivity2.E ? 2131747295 : 2131747296, null));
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
                ((vmc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 8:
                u98 u98Var = (u98) this.b;
                uo7 uo7Var = (uo7) this.c;
                int[] iArr = u98Var.y;
                byte b3 = uo7Var.a;
                if (b3 == 2) {
                    if (!(u98Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = u98Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) u98Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    u98Var.G = tL_secureRequiredType;
                                    u98Var.U1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(u98Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = u98Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) u98Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    u98Var.G = tL_secureRequiredType2;
                                    u98Var.U1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(u98Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = u98Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) u98Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    u98Var.G = tL_secureRequiredType3;
                                    u98Var.U1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(u98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = u98Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) u98Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                u98Var.G = tL_secureRequiredType4;
                                u98Var.U1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(uo7Var.b)) {
                    u98Var.Z[0].setText(uo7Var.b);
                }
                if (!TextUtils.isEmpty(uo7Var.d)) {
                    u98Var.Z[1].setText(uo7Var.d);
                }
                if (!TextUtils.isEmpty(uo7Var.c)) {
                    u98Var.Z[2].setText(uo7Var.c);
                }
                if (!TextUtils.isEmpty(uo7Var.e)) {
                    u98Var.Z[7].setText(uo7Var.e);
                }
                int i8 = uo7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        u98Var.x = "male";
                        u98Var.Z[4].setText(ki6.M0(2131747150, null));
                    } else if (i8 == 2) {
                        u98Var.x = "female";
                        u98Var.Z[4].setText(ki6.M0(2131747211, null));
                    }
                }
                if (!TextUtils.isEmpty(uo7Var.m)) {
                    String str2 = uo7Var.m;
                    u98Var.s = str2;
                    String str3 = (String) u98Var.Z0.get(str2);
                    if (str3 != null) {
                        u98Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(uo7Var.l)) {
                    String str4 = uo7Var.l;
                    u98Var.w = str4;
                    String str5 = (String) u98Var.Z0.get(str4);
                    if (str5 != null) {
                        u98Var.Z[6].setText(str5);
                    }
                }
                int i9 = uo7Var.k;
                if (i9 > 0 && uo7Var.j > 0 && uo7Var.i > 0) {
                    u98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(uo7Var.j), Integer.valueOf(uo7Var.i)));
                }
                int i10 = uo7Var.h;
                if (i10 <= 0 || (i = uo7Var.g) <= 0 || (i2 = uo7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    u98Var.Z[8].setText(ki6.M0(2131747136, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    u98Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(uo7Var.g), Integer.valueOf(uo7Var.f)));
                    break;
                }
                break;
            case 9:
                u98 u98Var2 = (u98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    u98Var2.K = password;
                    if (TwoStepVerificationActivity.c0(password, false)) {
                        TwoStepVerificationActivity.g0(u98Var2.K);
                        u98Var2.W1();
                        if (u98Var2.a0[0].getVisibility() == 0) {
                            u98Var2.Z[0].requestFocus();
                            bm.H3(u98Var2.Z[0]);
                        }
                        if (u98Var2.O0 == 1) {
                            u98Var2.F1(true);
                            break;
                        }
                    } else {
                        dk.u0(u98Var2.getParentActivity(), ki6.M0(2131743378, null), true);
                        break;
                    }
                }
                break;
            case 10:
                u98 u98Var3 = (u98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    u98Var3.g1 = true;
                    u98Var3.O0(true);
                    u98Var3.finishFragment();
                    break;
                } else {
                    u98Var3.R1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(u98Var3.getParentActivity(), ki6.M0(2131743378, null), true);
                        break;
                    } else {
                        u98Var3.Q1(ki6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 11:
                ((p98) this.b).a.L = ((TLRPC.TL_error) this.c).text;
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
                        qa8 qa8Var = pVar2.e0;
                        if (qa8Var != null) {
                            bm.r(qa8Var);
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
                    pVar2.M0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.M0(ki6.M0(R.string.AppName, null), tL_error2.text);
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
                    if (!z && (tb8Var2 = pVar3.a1) != null) {
                        tb8Var2.c(1);
                    }
                    pVar3.j0();
                    if (z && (tb8Var = pVar3.a1) != null) {
                        tb8Var.c(pVar3.g1);
                    }
                    long g0 = pVar3.g0();
                    if (g0 > 0) {
                        str = wlc.l(pVar3.getMessagesController().X1(Long.valueOf(g0)));
                    } else if (g0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                        str = M0.title;
                    }
                    long f0 = pVar3.f0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? ki6.M0(z3 ? 2131744652 : z2 ? 2131744660 : 2131744719, null) : null;
                    if (!z) {
                        a0 = ki6.a0(null, null, 2131747043, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = ki6.H(',', "StarsGiveawaySentPopupInfo", (int) f0);
                    } else {
                        a0 = ki6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) f0, ',', str);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (g0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, V2) : b0.Q(i11, 36, V2);
                        } else {
                            I = b0.L(i11, M02, V2, ki6.M0(2131743107, null), new a67(b, g0));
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
                cnc cncVar = pVar4.e1;
                if (cncVar != null) {
                    cncVar.a(tL_payments_paymentVerificationNeeded);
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
                tb8 tb8Var3 = pVar4.a1;
                if (tb8Var3 != null) {
                    tb8Var3.c(3);
                    break;
                }
                break;
            case 17:
                ad8 ad8Var = (ad8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    oj7 messagesController = ad8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    ad8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new zd7(messagesController, (byte) 26));
                }
                break;
            case 18:
                hf8 hf8Var = (hf8) this.b;
                xm5 xm5Var = (xm5) this.c;
                hf8Var.removeView(xm5Var);
                if (hf8Var.E1 == xm5Var) {
                    hf8Var.E1 = null;
                    break;
                }
                break;
            case 19:
                hf8 hf8Var2 = (hf8) this.b;
                zlb D = zlb.D((Activity) this.c, hf8Var2.d2);
                k40 k40Var = hf8Var2.n2;
                long j = (k40Var == null || (rmbVar = (rmb) k40Var.c) == null) ? 0L : rmbVar.currentPosition;
                File f2 = hf8Var2.p1.f();
                TL_stories.StoryItem storyItem = hf8Var2.p1.a;
                iib iibVar = new iib();
                iibVar.n = true;
                iibVar.t = storyItem.media;
                int i12 = iibVar.a;
                iibVar.q = oj7.s1(i12).y1(storyItem.dialogId);
                iibVar.r = storyItem.id;
                iibVar.s = storyItem.caption;
                iibVar.L = f2;
                iibVar.M = false;
                iibVar.k0 = 720;
                iibVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    iibVar.K = false;
                    if (f2 != null) {
                        iibVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    iibVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    iibVar.k0 = documentAttribute.w;
                                    iibVar.l0 = documentAttribute.h;
                                    iibVar.i = documentAttribute.duration;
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
                            iibVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    iibVar.O = ut5.B(null, photoSize.bytes);
                                } else {
                                    xf4.H(i12);
                                    File L = xf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        iibVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                iibVar.z();
                iibVar.e(storyItem);
                slb d = ulb.d(hf8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (oj7.s1(i15).x2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (ylbVar = D.n) != null && ylbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = iibVar;
                        fkb.a(i15, iibVar);
                        iib iibVar2 = D.L1;
                        D.P1 = (iibVar2 == null || !iibVar2.K) ? 0 : 1;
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
                        mlb mlbVar = D.i0;
                        boolean z4 = D.K;
                        mlbVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        iib iibVar3 = D.L1;
                        if (iibVar3 != null) {
                            D.d1.setText(iibVar3.C0);
                        }
                        D.K(new ikb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new od8(hf8Var2, (byte) 12);
                D.S = new k85(hf8Var2, D, b2);
                break;
            case 20:
                ((jmb) ((cf8) this.b).x.r1).h(new ut8(((smb) this.c).f, 14, false));
                break;
            case 21:
                ((oi8) this.b).s((Bitmap) this.c);
                break;
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                s83 s83Var = (s83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                jk5.U0(photoViewer.F, photoViewer.l4, s83Var, null);
                break;
            case 23:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                nk8 nk8Var = (nk8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (nk8Var.getWindow() != null) {
                    nk8Var.r0(true);
                    gw1 gw1Var = photoViewer2.k4;
                    if (gw1Var != null && (ws1Var = gw1Var.a0) != null) {
                        ws1Var.M0(false);
                        break;
                    }
                }
                break;
            case 24:
                bfc bfcVar = (bfc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                bfcVar.a(bitmap);
                break;
            case 25:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                al8 al8Var = (al8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                al8Var.e.h();
                al8Var.c.postRunnable(new nn6(b2));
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
                pk8 pk8Var = (pk8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = pk8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                vl8 vl8Var = photoViewer4.F2;
                if (vl8Var != null) {
                    vl8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 28:
                wk8 wk8Var = (wk8) this.b;
                xpc xpcVar = (xpc) this.c;
                if (xpcVar.U() > 0 && xpcVar.S() >= xpcVar.U() - 590) {
                    wk8Var.a.f0.invalidate();
                    break;
                }
                break;
            default:
                s sVar = (s) this.b;
                al8 al8Var2 = (al8) this.c;
                al8Var2.e.h();
                al8Var2.c.postRunnable(new nn6(b2));
                try {
                    sVar.b.f0.removeView(al8Var2);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
        }
    }
}
