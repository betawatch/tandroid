// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j18(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        TLRPC.Chat M0;
        String M02;
        String a0;
        w41 I;
        ki8 ki8Var;
        ki8 ki8Var2;
        String str = "";
        long j3 = 0;
        byte b = 2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                Intent intent = (Intent) this.b;
                Intent intent2 = (Intent) this.c;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                break;
            case 1:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                        return;
                    }
                }
                break;
            case 3:
                t38 t38Var = (t38) this.b;
                if (t38Var.s.remove((String) this.c)) {
                    t38Var.Z(true);
                    break;
                }
                break;
            case 4:
                ((l59) this.b).x((HashSet) this.c);
                break;
            case 5:
                t38 t38Var2 = (t38) this.b;
                cu6 cu6Var = (cu6) this.c;
                ArrayList arrayList = t38Var2.b;
                ArrayList arrayList2 = t38Var2.a;
                int m = cu6Var.m();
                int i4 = 0;
                boolean z = false;
                while (i4 < m) {
                    cu6Var.j(i4);
                    ArrayList arrayList3 = (ArrayList) cu6Var.n(i4);
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            ug7 ug7Var = (ug7) arrayList3.get(i5);
                            j = j3;
                            boolean z2 = ug7Var.J;
                            TLRPC.Message message = ug7Var.k;
                            if (z2) {
                                j2 = ug7.B0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                j2 = j4 != j ? -j4 : j;
                            }
                            SparseArray sparseArray = (SparseArray) t38Var2.c.f(j2);
                            if (sparseArray != null) {
                                ug7 ug7Var2 = (ug7) sparseArray.get(ug7Var.f1());
                                if (ug7Var2 != null && (ug7Var2.I || ug7Var2.J)) {
                                    ug7Var2 = null;
                                }
                                if (ug7Var2 != null) {
                                    sparseArray.put(ug7Var.f1(), ug7Var);
                                    int indexOf = arrayList2.indexOf(ug7Var2);
                                    if (indexOf >= 0) {
                                        arrayList2.set(indexOf, ug7Var);
                                    }
                                    int indexOf2 = arrayList.indexOf(ug7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList.set(indexOf2, ug7Var);
                                    }
                                    z = true;
                                }
                                i5++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i4++;
                    j3 = j;
                }
                if (z) {
                    t38Var2.Z(false);
                    break;
                }
                break;
            case 6:
                ((NotificationsCustomSettingsActivity) this.b).u0((ArrayList) this.c);
                break;
            case 7:
                jz0[] jz0VarArr = (jz0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                jz0VarArr[0] = null;
                e58.a = null;
                zArr[0] = true;
                break;
            case 8:
                r58 r58Var = (r58) this.b;
                ug7 ug7Var3 = (ug7) this.c;
                hb2 hb2Var = r58Var.a;
                if (hb2Var.getMessageObject() == ug7Var3) {
                    hb2Var.d0(ug7Var3, true);
                    hb2Var.requestLayout();
                    break;
                }
                break;
            case 9:
                d51.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                break;
            case 10:
                v58 v58Var = (v58) this.b;
                sw6 sw6Var = (sw6) this.c;
                v58Var.c = sw6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(sw6Var.b);
                sb.append(", ");
                v58Var.e = cyb.h(sb, ((long[]) sw6Var.d).length, " packs");
                v58Var.g0();
                break;
            case 11:
                v58 v58Var2 = (v58) this.b;
                File[] listFiles = ((xw6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    while (i3 < length) {
                        File file2 = listFiles[i3];
                        if (file2.getName().endsWith(".bin") || file2.getName().contains(".mask")) {
                            long length2 = file2.length() + j3;
                            file2.delete();
                            j3 = length2;
                        }
                        i3++;
                    }
                }
                cm.f3(new ju((Object) v58Var2, j3, (byte) 23));
                break;
            case 12:
                ((w88) this.b).g0(((zqc) this.c).d);
                break;
            case 13:
                ic8 ic8Var = (ic8) this.b;
                View view = (View) this.c;
                if (view instanceof ca4) {
                    ca4 ca4Var = (ca4) view;
                    ca4Var.m();
                    ic8Var.x0(ca4Var, true);
                    break;
                }
                break;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, on6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 15:
                sc8 sc8Var = (sc8) this.b;
                iq9 iq9Var = (iq9) this.c;
                sc8Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) sc8Var.h(sc8Var.f(), true, false, false).c;
                RectF f = sc8Var.f();
                Object obj = sc8Var.a.b;
                sc8Var.w = new ty(byteBuffer, 0, f);
                sc8Var.a(false);
                iq9Var.run();
                break;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                co2[] co2VarArr = passcodeActivity.n.f;
                int length3 = co2VarArr.length;
                while (i3 < length3) {
                    co2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                break;
            case 17:
                vd8 vd8Var = (vd8) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) vd8Var.c;
                c8Var.setText(on6.M0(!passcodeActivity2.H ? 2131747259 : 2131747260, null));
                c8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.x0()) {
                    passcodeActivity2.h.setInputType(524417);
                    cm.W3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 18:
                ((PasskeysActivity) this.b).g0((TL_account.Passkey) this.c);
                break;
            case 19:
                ((rvc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 20:
                lg8 lg8Var = (lg8) this.b;
                pu7 pu7Var = (pu7) this.c;
                int[] iArr = lg8Var.y;
                byte b2 = pu7Var.a;
                if (b2 == 2) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = lg8Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i6);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    lg8Var.J = tL_secureRequiredType;
                                    lg8Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b2 == 1) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = lg8Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i7);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    lg8Var.J = tL_secureRequiredType2;
                                    lg8Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b2 == 3) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = lg8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i8);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    lg8Var.J = tL_secureRequiredType3;
                                    lg8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b2 == 4 && !(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = lg8Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i9);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                lg8Var.J = tL_secureRequiredType4;
                                lg8Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.b)) {
                    lg8Var.c0[0].setText(pu7Var.b);
                }
                if (!TextUtils.isEmpty(pu7Var.d)) {
                    lg8Var.c0[1].setText(pu7Var.d);
                }
                if (!TextUtils.isEmpty(pu7Var.c)) {
                    lg8Var.c0[2].setText(pu7Var.c);
                }
                if (!TextUtils.isEmpty(pu7Var.e)) {
                    lg8Var.c0[7].setText(pu7Var.e);
                }
                int i10 = pu7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        lg8Var.x = "male";
                        lg8Var.c0[4].setText(on6.M0(2131747114, null));
                    } else if (i10 == 2) {
                        lg8Var.x = "female";
                        lg8Var.c0[4].setText(on6.M0(2131747175, null));
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.m)) {
                    String str2 = pu7Var.m;
                    lg8Var.s = str2;
                    String str3 = (String) lg8Var.c1.get(str2);
                    if (str3 != null) {
                        lg8Var.c0[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.l)) {
                    String str4 = pu7Var.l;
                    lg8Var.w = str4;
                    String str5 = (String) lg8Var.c1.get(str4);
                    if (str5 != null) {
                        lg8Var.c0[6].setText(str5);
                    }
                }
                int i11 = pu7Var.k;
                if (i11 > 0 && pu7Var.j > 0 && pu7Var.i > 0) {
                    lg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(pu7Var.j), Integer.valueOf(pu7Var.i)));
                }
                int i12 = pu7Var.h;
                if (i12 > 0 && (i = pu7Var.g) > 0 && (i2 = pu7Var.f) > 0) {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i12;
                    lg8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(pu7Var.g), Integer.valueOf(pu7Var.f)));
                    break;
                } else {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    lg8Var.c0[8].setText(on6.M0(2131747100, null));
                    break;
                }
                break;
            case 21:
                lg8 lg8Var2 = (lg8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    lg8Var2.N = password;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        ek.u0(lg8Var2.getParentActivity(), on6.M0(2131743342, null), true);
                        break;
                    } else {
                        TwoStepVerificationActivity.m0(lg8Var2.N);
                        lg8Var2.d2();
                        if (lg8Var2.d0[0].getVisibility() == 0) {
                            lg8Var2.c0[0].requestFocus();
                            cm.H3(lg8Var2.c0[0]);
                        }
                        if (lg8Var2.R0 == 1) {
                            lg8Var2.M1(true);
                            break;
                        }
                    }
                }
                break;
            case 22:
                lg8 lg8Var3 = (lg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error != null) {
                    lg8Var3.Y1(false, false);
                    if (!"APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        lg8Var3.X1(on6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    } else {
                        ek.u0(lg8Var3.getParentActivity(), on6.M0(2131743342, null), true);
                        break;
                    }
                } else {
                    lg8Var3.j1 = true;
                    lg8Var3.V0(true);
                    lg8Var3.finishFragment();
                    break;
                }
            case 23:
                ((gg8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                break;
            case 24:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.R0(false);
                view2.callOnClick();
                break;
            case 25:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.V0(true, false);
                if (tL_error2 != null) {
                    if (!tL_error2.text.startsWith("CODE_INVALID")) {
                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                            pVar2.T0(on6.M0(R.string.AppName, null), tL_error2.text);
                            break;
                        } else {
                            int intValue = Utilities.z(tL_error2.text).intValue();
                            pVar2.T0(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                            break;
                        }
                    } else {
                        a04 a04Var = pVar2.W;
                        try {
                            a04Var.performHapticFeedback(3, 2);
                        } catch (Exception unused2) {
                        }
                        cm.D3(2.5f, a04Var, null);
                        a04 a04Var2 = pVar2.W;
                        a04Var2.a.setText("");
                        a04Var2.setWillNotDraw(true);
                        break;
                    }
                } else if (pVar2.getParentActivity() != null) {
                    hh8 hh8Var = pVar2.h0;
                    if (hh8Var != null) {
                        cm.r(hh8Var);
                        pVar2.h0 = null;
                    }
                    pVar2.p0();
                    break;
                }
                break;
            case 26:
                ((p) this.b).D0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                break;
            case 27:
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
                    pVar3.e1 = true;
                    pVar3.j1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.f1;
                    boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z4 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z5 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z3 && (ki8Var2 = pVar3.d1) != null) {
                        ki8Var2.c(1);
                    }
                    pVar3.p0();
                    if (z3 && (ki8Var = pVar3.d1) != null) {
                        ki8Var.c(pVar3.j1);
                    }
                    long m0 = pVar3.m0();
                    if (m0 > 0) {
                        str = muc.l(pVar3.getMessagesController().X1(Long.valueOf(m0)));
                    } else if (m0 < 0 && (M0 = pVar3.getMessagesController().M0(Long.valueOf(-m0))) != null) {
                        str = M0.title;
                    }
                    long l0 = pVar3.l0();
                    int i13 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    if (z3) {
                        M02 = on6.M0(z5 ? 2131744616 : z4 ? 2131744624 : 2131744683, null);
                    } else {
                        M02 = null;
                    }
                    if (!z3) {
                        a0 = on6.a0(null, null, 2131747007, pVar3.V0[0], pVar3.u0);
                    } else if (z5) {
                        a0 = on6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                    } else {
                        a0 = on6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) l0, ',', str);
                    }
                    SpannableStringBuilder V2 = cm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        d51 b0 = d51.b0(S);
                        if (m0 == 0 || M02 == null || z5) {
                            String str6 = M02;
                            I = str6 != null ? b0.I(i13, str6, V2) : b0.Q(i13, 36, V2);
                        } else {
                            I = b0.L(i13, M02, V2, on6.M0(2131743071, null), new qb7(b, m0));
                        }
                        w41 w41Var = I;
                        w41Var.s = false;
                        w41Var.j = 5000;
                        if (messageArr[0] != null) {
                            fb3 fb3Var = new fb3(pVar3, w41Var, z4, messageArr, (byte) 4);
                            a41 a41Var = w41Var.e;
                            if (a41Var != null) {
                                a41Var.setOnClickListener(fb3Var);
                            }
                        }
                        w41Var.k(z5);
                        break;
                    }
                }
                break;
            case 28:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                yvc yvcVar = pVar4.h1;
                if (yvcVar != null) {
                    yvcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.R0(false);
                pVar4.D0 = true;
                pVar4.V0(true, true);
                s03 s03Var = pVar4.r;
                if (s03Var != null) {
                    s03Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().h4 = new by2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
                WebView webView = pVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar4.x;
                    String str7 = tL_payments_paymentVerificationNeeded.url;
                    pVar4.y = str7;
                    webView2.loadUrl(str7);
                }
                pVar4.e1 = true;
                pVar4.j1 = 3;
                ki8 ki8Var3 = pVar4.d1;
                if (ki8Var3 != null) {
                    ki8Var3.c(3);
                    break;
                }
                break;
            default:
                qj8 qj8Var = (qj8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                int size6 = arrayList4.size();
                while (i3 < size6) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    ep7 messagesController = qj8Var.getMessagesController();
                    messagesController.C4++;
                    messagesController.D4++;
                    qj8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new pj7(messagesController, (byte) 26));
                }
                break;
        }
    }
}
