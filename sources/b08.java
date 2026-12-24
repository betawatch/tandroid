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
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b08(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i;
        int i2;
        TLRPC.Chat M0;
        String a0;
        b41 I;
        id8 id8Var;
        id8 id8Var2;
        wnb wnbVar;
        pob pobVar;
        ps1 ps1Var;
        String str = "";
        byte b = 2;
        int i3 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ry0[] ry0VarArr = (ry0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ry0VarArr[0] = null;
                h08.a = null;
                zArr[0] = true;
                break;
            case 1:
                u08 u08Var = (u08) this.b;
                fc7 fc7Var = (fc7) this.c;
                da2 da2Var = u08Var.a;
                if (da2Var.getMessageObject() == fc7Var) {
                    da2Var.d0(fc7Var, true);
                    da2Var.requestLayout();
                    break;
                }
                break;
            case 2:
                j41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                break;
            case 3:
                y08 y08Var = (y08) this.b;
                bs6 bs6Var = (bs6) this.c;
                y08Var.c = bs6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(bs6Var.b);
                sb.append(", ");
                y08Var.e = nu9.l(sb, ((long[]) bs6Var.d).length, " packs");
                y08Var.Z();
                break;
            case 4:
                y08 y08Var2 = (y08) this.b;
                File[] listFiles = ((fs6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    j = 0;
                    while (i3 < length) {
                        File file = listFiles[i3];
                        if (file.getName().endsWith(".bin") || file.getName().contains(".mask")) {
                            long length2 = file.length() + j;
                            file.delete();
                            j = length2;
                        }
                        i3++;
                    }
                } else {
                    j = 0;
                }
                bm.g3(new hu((Object) y08Var2, j, (byte) 23));
                break;
            case 5:
                ((y38) this.b).Z(((ykc) this.c).d);
                break;
            case 6:
                l78 l78Var = (l78) this.b;
                View view = (View) this.c;
                if (view instanceof e74) {
                    e74 e74Var = (e74) view;
                    e74Var.m();
                    l78Var.x0(e74Var, true);
                    break;
                }
                break;
            case 7:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, wi6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 8:
                v78 v78Var = (v78) this.b;
                hl9 hl9Var = (hl9) this.c;
                v78Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) v78Var.h(v78Var.f(), true, false, false).c;
                RectF f = v78Var.f();
                Object obj = v78Var.a.b;
                v78Var.w = new oy(byteBuffer, 0, f);
                v78Var.a(false);
                hl9Var.run();
                break;
            case 9:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                ym2[] ym2VarArr = passcodeActivity.n.f;
                int length3 = ym2VarArr.length;
                while (i3 < length3) {
                    ym2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 10:
                x88 x88Var = (x88) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) x88Var.c;
                c8Var.setText(wi6.M0(!passcodeActivity2.E ? 2131747246 : 2131747247, null));
                c8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.y0();
                if (passcodeActivity2.r0()) {
                    passcodeActivity2.h.setInputType(524417);
                    bm.X3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 11:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 12:
                ((vpc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 13:
                jb8 jb8Var = (jb8) this.b;
                wp7 wp7Var = (wp7) this.c;
                int[] iArr = jb8Var.y;
                byte b3 = wp7Var.a;
                if (b3 == 2) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = jb8Var.H.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i4);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    jb8Var.G = tL_secureRequiredType;
                                    jb8Var.U1();
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                } else if (b3 == 1) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = jb8Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i5);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    jb8Var.G = tL_secureRequiredType2;
                                    jb8Var.U1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b3 == 3) {
                    if (!(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = jb8Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i6);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    jb8Var.G = tL_secureRequiredType3;
                                    jb8Var.U1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b3 == 4 && !(jb8Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = jb8Var.H.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) jb8Var.H.get(i7);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                jb8Var.G = tL_secureRequiredType4;
                                jb8Var.U1();
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.b)) {
                    jb8Var.Z[0].setText(wp7Var.b);
                }
                if (!TextUtils.isEmpty(wp7Var.d)) {
                    jb8Var.Z[1].setText(wp7Var.d);
                }
                if (!TextUtils.isEmpty(wp7Var.c)) {
                    jb8Var.Z[2].setText(wp7Var.c);
                }
                if (!TextUtils.isEmpty(wp7Var.e)) {
                    jb8Var.Z[7].setText(wp7Var.e);
                }
                int i8 = wp7Var.n;
                if (i8 != 0) {
                    if (i8 == 1) {
                        jb8Var.x = "male";
                        jb8Var.Z[4].setText(wi6.M0(2131747101, null));
                    } else if (i8 == 2) {
                        jb8Var.x = "female";
                        jb8Var.Z[4].setText(wi6.M0(2131747162, null));
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.m)) {
                    String str2 = wp7Var.m;
                    jb8Var.s = str2;
                    String str3 = (String) jb8Var.Z0.get(str2);
                    if (str3 != null) {
                        jb8Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(wp7Var.l)) {
                    String str4 = wp7Var.l;
                    jb8Var.w = str4;
                    String str5 = (String) jb8Var.Z0.get(str4);
                    if (str5 != null) {
                        jb8Var.Z[6].setText(str5);
                    }
                }
                int i9 = wp7Var.k;
                if (i9 > 0 && wp7Var.j > 0 && wp7Var.i > 0) {
                    jb8Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i9), Integer.valueOf(wp7Var.j), Integer.valueOf(wp7Var.i)));
                }
                int i10 = wp7Var.h;
                if (i10 <= 0 || (i = wp7Var.g) <= 0 || (i2 = wp7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    jb8Var.Z[8].setText(wi6.M0(2131747087, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i10;
                    jb8Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(wp7Var.g), Integer.valueOf(wp7Var.f)));
                    break;
                }
                break;
            case 14:
                jb8 jb8Var2 = (jb8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    jb8Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(jb8Var2.K);
                        jb8Var2.W1();
                        if (jb8Var2.a0[0].getVisibility() == 0) {
                            jb8Var2.Z[0].requestFocus();
                            bm.I3(jb8Var2.Z[0]);
                        }
                        if (jb8Var2.O0 == 1) {
                            jb8Var2.F1(true);
                            break;
                        }
                    } else {
                        dk.u0(jb8Var2.getParentActivity(), wi6.M0(2131743297, null), true);
                        break;
                    }
                }
                break;
            case 15:
                jb8 jb8Var3 = (jb8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    jb8Var3.g1 = true;
                    jb8Var3.O0(true);
                    jb8Var3.finishFragment();
                    break;
                } else {
                    jb8Var3.R1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(jb8Var3.getParentActivity(), wi6.M0(2131743297, null), true);
                        break;
                    } else {
                        jb8Var3.Q1(wi6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 16:
                ((eb8) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            case 17:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.K0(false);
                view2.callOnClick();
                break;
            case 18:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.O0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        fc8 fc8Var = pVar2.e0;
                        if (fc8Var != null) {
                            bm.r(fc8Var);
                            pVar2.e0 = null;
                        }
                        pVar2.i0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    px3 px3Var = pVar2.T;
                    try {
                        px3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.E3(2.5f, px3Var, null);
                    px3 px3Var2 = pVar2.T;
                    px3Var2.a.setText("");
                    px3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.M0(wi6.M0(R.string.AppName, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.M0(wi6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
            case 19:
                ((p) this.b).w0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 20:
                p pVar3 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.L1;
                }
                if (parentActivity != null) {
                    pVar3.b1 = true;
                    pVar3.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.c1;
                    boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z && (id8Var2 = pVar3.a1) != null) {
                        id8Var2.c(1);
                    }
                    pVar3.i0();
                    if (z && (id8Var = pVar3.a1) != null) {
                        id8Var.c(pVar3.g1);
                    }
                    long f0 = pVar3.f0();
                    if (f0 > 0) {
                        str = moc.l(pVar3.getMessagesController().Z1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str = M0.title;
                    }
                    long e0 = pVar3.e0();
                    int i11 = z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z ? wi6.M0(z3 ? 2131744573 : z2 ? 2131744581 : 2131744640, null) : null;
                    if (!z) {
                        a0 = wi6.a0(null, null, 2131746994, pVar3.S0[0], pVar3.r0);
                    } else if (z3) {
                        a0 = wi6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = wi6.K(z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder W2 = bm.W2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        j41 b0 = j41.b0(T);
                        if (f0 == 0 || M02 == null || z3) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i11, str6, W2) : b0.Q(i11, 36, W2);
                        } else {
                            I = b0.L(i11, M02, W2, wi6.M0(2131743026, null), new d77(b, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            u93 u93Var = new u93(pVar3, I, z2, messageArr, (byte) 4);
                            f31 f31Var = I.e;
                            if (f31Var != null) {
                                f31Var.setOnClickListener(u93Var);
                            }
                        }
                        I.k(z3);
                        break;
                    }
                }
                break;
            case 21:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                cqc cqcVar = pVar4.e1;
                if (cqcVar != null) {
                    cqcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.K0(false);
                pVar4.A0 = true;
                pVar4.O0(true, true);
                kz2 kz2Var = pVar4.r;
                if (kz2Var != null) {
                    kz2Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().e4 = new tw2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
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
                id8 id8Var3 = pVar4.a1;
                if (id8Var3 != null) {
                    id8Var3.c(3);
                    break;
                }
                break;
            case 22:
                oe8 oe8Var = (oe8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i3 < size5) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    pk7 messagesController = oe8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    oe8Var.getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj2, new ye7(messagesController, (byte) 27));
                }
                break;
            case 23:
                vg8 vg8Var = (vg8) this.b;
                in5 in5Var = (in5) this.c;
                vg8Var.removeView(in5Var);
                if (vg8Var.E1 == in5Var) {
                    vg8Var.E1 = null;
                    break;
                }
                break;
            case 24:
                vg8 vg8Var2 = (vg8) this.b;
                xnb D = xnb.D((Activity) this.c, vg8Var2.d2);
                k40 k40Var = vg8Var2.n2;
                long j2 = (k40Var == null || (pobVar = (pob) k40Var.c) == null) ? 0L : pobVar.currentPosition;
                File f2 = vg8Var2.p1.f();
                TL_stories.StoryItem storyItem = vg8Var2.p1.a;
                hkb hkbVar = new hkb();
                hkbVar.n = true;
                hkbVar.t = storyItem.media;
                int i12 = hkbVar.a;
                hkbVar.q = pk7.u1(i12).A1(storyItem.dialogId);
                hkbVar.r = storyItem.id;
                hkbVar.s = storyItem.caption;
                hkbVar.L = f2;
                hkbVar.M = false;
                hkbVar.k0 = 720;
                hkbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    hkbVar.K = false;
                    if (f2 != null) {
                        hkbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    hkbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i13);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    hkbVar.k0 = documentAttribute.w;
                                    hkbVar.l0 = documentAttribute.h;
                                    hkbVar.i = documentAttribute.duration;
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
                            hkbVar.N = str8;
                        } else if (document2.thumbs != null) {
                            for (int i14 = 0; i14 < storyItem.media.document.thumbs.size(); i14++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i14);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    hkbVar.O = fu5.B(null, photoSize.bytes);
                                } else {
                                    uf4.I(i12);
                                    File M = uf4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        hkbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                hkbVar.z();
                hkbVar.e(storyItem);
                rnb d = tnb.d(vg8Var2.k0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i15 = D.c;
                if (!D.d) {
                    if (pk7.u1(i15).y2()) {
                        i5.b(i15);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (wnbVar = D.n) != null && wnbVar.getParent() == null) {
                            bm.w3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = hkbVar;
                        dmb.a(i15, hkbVar);
                        hkb hkbVar2 = D.L1;
                        D.P1 = (hkbVar2 == null || !hkbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M2 = bm.M(100.0f);
                            Point point = bm.q;
                            rectF.set(0.0f, M2, point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                        }
                        D.r.c();
                        knb knbVar = D.i0;
                        boolean z4 = D.K;
                        knbVar.setBackgroundColor((z4 || !z4) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.i2(D.b);
                        hkb hkbVar3 = D.L1;
                        if (hkbVar3 != null) {
                            D.d1.setText(hkbVar3.C0);
                        }
                        D.K(new gmb(D, (byte) 19), j2);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new cf8(vg8Var2, (byte) 12);
                D.S = new s85(vg8Var2, D, b2);
                break;
            case 25:
                ((hob) ((qg8) this.b).x.r1).h(new lv8(((qob) this.c).f, 14, false));
                break;
            case 26:
                ((dk8) this.b).s((Bitmap) this.c);
                break;
            case 27:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                n83 n83Var = (n83) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                uk5.V0(photoViewer.F, photoViewer.l4, n83Var, null);
                break;
            case 28:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                dm8 dm8Var = (dm8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (dm8Var.getWindow() != null) {
                    dm8Var.s0(true);
                    zv1 zv1Var = photoViewer2.k4;
                    if (zv1Var != null && (ps1Var = zv1Var.b0) != null) {
                        ps1Var.N0(false);
                        break;
                    }
                }
                break;
            default:
                qhc qhcVar = (qhc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                qhcVar.a(bitmap);
                break;
        }
    }
}
