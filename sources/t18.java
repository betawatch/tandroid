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
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t18(Object obj, Object obj2, byte b) {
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
        TLRPC.Chat O0;
        String a0;
        u51 I;
        vi8 vi8Var;
        vi8 vi8Var2;
        long j3 = 0;
        String str = "";
        byte b = 2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                u18 u18Var = (u18) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((v18) entry.getValue()).a);
                        ((v18) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(u18Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(u18Var.a())) {
                            return;
                        }
                        rk4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                u18 u18Var2 = (u18) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = u18Var2.e;
                x05 x05Var = u18Var2.b;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!x05Var.containsKey(entry2.getKey())) {
                        x05Var.put((String) entry2.getKey(), (v18) entry2.getValue());
                    }
                }
                u18Var2.c = true;
                u18Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ((Runnable) obj2).run();
                }
                return;
            case 2:
                Intent intent = (Intent) this.b;
                Intent intent2 = (Intent) this.c;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                return;
            case 3:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 4:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 5:
                t48 t48Var = (t48) this.b;
                if (t48Var.s.remove((String) this.c)) {
                    t48Var.Z(true);
                    return;
                }
                return;
            case 6:
                ((z59) this.b).x((HashSet) this.c);
                return;
            case 7:
                t48 t48Var2 = (t48) this.b;
                jv6 jv6Var = (jv6) this.c;
                ArrayList arrayList4 = t48Var2.b;
                ArrayList arrayList5 = t48Var2.a;
                int m = jv6Var.m();
                int i4 = 0;
                boolean z = false;
                while (i4 < m) {
                    jv6Var.j(i4);
                    ArrayList arrayList6 = (ArrayList) jv6Var.n(i4);
                    int size3 = arrayList6.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size3) {
                            qh7 qh7Var = (qh7) arrayList6.get(i5);
                            j = j3;
                            boolean z2 = qh7Var.J;
                            TLRPC.Message message = qh7Var.k;
                            if (z2) {
                                j2 = qh7.E0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                j2 = j4 != j ? -j4 : j;
                            }
                            SparseArray sparseArray = (SparseArray) t48Var2.c.f(j2);
                            if (sparseArray != null) {
                                qh7 qh7Var2 = (qh7) sparseArray.get(qh7Var.i1());
                                if (qh7Var2 != null && (qh7Var2.I || qh7Var2.J)) {
                                    qh7Var2 = null;
                                }
                                if (qh7Var2 != null) {
                                    sparseArray.put(qh7Var.i1(), qh7Var);
                                    int indexOf = arrayList5.indexOf(qh7Var2);
                                    if (indexOf >= 0) {
                                        arrayList5.set(indexOf, qh7Var);
                                    }
                                    int indexOf2 = arrayList4.indexOf(qh7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList4.set(indexOf2, qh7Var);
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
                    t48Var2.Z(false);
                    return;
                }
                return;
            case 8:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 9:
                h01[] h01VarArr = (h01[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                h01VarArr[0] = null;
                f68.a = null;
                zArr[0] = true;
                return;
            case 10:
                s68 s68Var = (s68) this.b;
                qh7 qh7Var3 = (qh7) this.c;
                gc2 gc2Var = s68Var.a;
                if (gc2Var.getMessageObject() == qh7Var3) {
                    gc2Var.c0(qh7Var3, true);
                    gc2Var.requestLayout();
                    return;
                }
                return;
            case 11:
                b61.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 12:
                ((o98) this.b).g0(((yrc) this.c).d);
                return;
            case 13:
                xc8 xc8Var = (xc8) this.b;
                View view = (View) this.c;
                if (view instanceof hb4) {
                    hb4 hb4Var = (hb4) view;
                    hb4Var.m();
                    xc8Var.x0(hb4Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, uo6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                hd8 hd8Var = (hd8) this.b;
                ar9 ar9Var = (ar9) this.c;
                hd8Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) hd8Var.h(hd8Var.f(), true, false, false).c;
                RectF f = hd8Var.f();
                Object obj3 = hd8Var.a.b;
                hd8Var.w = new tz(byteBuffer, 0, f);
                hd8Var.a(false);
                ar9Var.run();
                return;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                cp2[] cp2VarArr = passcodeActivity.n.f;
                int length = cp2VarArr.length;
                while (i3 < length) {
                    cp2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                return;
            case 17:
                je8 je8Var = (je8) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) je8Var.c;
                c8Var.setText(uo6.M0(!passcodeActivity2.H ? 2131747218 : 2131747219, null));
                c8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.y0()) {
                    passcodeActivity2.h.setInputType(524417);
                    cn.X3(passcodeActivity2.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).g0((TL_account.Passkey) this.c);
                return;
            case 19:
                ((vwc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                wg8 wg8Var = (wg8) this.b;
                nv7 nv7Var = (nv7) this.c;
                int[] iArr = wg8Var.y;
                byte b2 = nv7Var.a;
                if (b2 == 2) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size4 = wg8Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i6);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    wg8Var.J = tL_secureRequiredType;
                                    wg8Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b2 == 1) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size5 = wg8Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i7);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    wg8Var.J = tL_secureRequiredType2;
                                    wg8Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b2 == 3) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size6 = wg8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i8);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    wg8Var.J = tL_secureRequiredType3;
                                    wg8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b2 == 4 && !(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size7 = wg8Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size7) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i9);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                wg8Var.J = tL_secureRequiredType4;
                                wg8Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.b)) {
                    wg8Var.c0[0].setText(nv7Var.b);
                }
                if (!TextUtils.isEmpty(nv7Var.d)) {
                    wg8Var.c0[1].setText(nv7Var.d);
                }
                if (!TextUtils.isEmpty(nv7Var.c)) {
                    wg8Var.c0[2].setText(nv7Var.c);
                }
                if (!TextUtils.isEmpty(nv7Var.e)) {
                    wg8Var.c0[7].setText(nv7Var.e);
                }
                int i10 = nv7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        wg8Var.x = "male";
                        wg8Var.c0[4].setText(uo6.M0(2131747073, null));
                    } else if (i10 == 2) {
                        wg8Var.x = "female";
                        wg8Var.c0[4].setText(uo6.M0(2131747134, null));
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.m)) {
                    String str2 = nv7Var.m;
                    wg8Var.s = str2;
                    String str3 = (String) wg8Var.c1.get(str2);
                    if (str3 != null) {
                        wg8Var.c0[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.l)) {
                    String str4 = nv7Var.l;
                    wg8Var.w = str4;
                    String str5 = (String) wg8Var.c1.get(str4);
                    if (str5 != null) {
                        wg8Var.c0[6].setText(str5);
                    }
                }
                int i11 = nv7Var.k;
                if (i11 > 0 && nv7Var.j > 0 && nv7Var.i > 0) {
                    wg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(nv7Var.j), Integer.valueOf(nv7Var.i)));
                }
                int i12 = nv7Var.h;
                if (i12 <= 0 || (i = nv7Var.g) <= 0 || (i2 = nv7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    wg8Var.c0[8].setText(uo6.M0(2131747059, null));
                    return;
                }
                iArr[0] = i2;
                iArr[1] = i;
                iArr[2] = i12;
                wg8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(nv7Var.g), Integer.valueOf(nv7Var.f)));
                return;
            case 21:
                wg8 wg8Var2 = (wg8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    wg8Var2.N = password;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(wg8Var2.getParentActivity(), uo6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.m0(wg8Var2.N);
                    wg8Var2.d2();
                    if (wg8Var2.d0[0].getVisibility() == 0) {
                        wg8Var2.c0[0].requestFocus();
                        cn.I3(wg8Var2.c0[0]);
                    }
                    if (wg8Var2.R0 == 1) {
                        wg8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                wg8 wg8Var3 = (wg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    wg8Var3.j1 = true;
                    wg8Var3.V0(true);
                    wg8Var3.finishFragment();
                    return;
                } else {
                    wg8Var3.Y1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        el.u0(wg8Var3.getParentActivity(), uo6.M0(2131743269, null), true);
                        return;
                    } else {
                        wg8Var3.X1(uo6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    }
                }
            case 23:
                ((rg8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 24:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.R0(false);
                view2.callOnClick();
                return;
            case 25:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.V0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        th8 th8Var = pVar2.h0;
                        if (th8Var != null) {
                            cn.r(th8Var);
                            pVar2.h0 = null;
                        }
                        pVar2.p0();
                        return;
                    }
                    return;
                }
                if (!tL_error2.text.startsWith("CODE_INVALID")) {
                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                        pVar2.T0(uo6.M0(R.string.AppName, null), tL_error2.text);
                        return;
                    } else {
                        int intValue = Utilities.z(tL_error2.text).intValue();
                        pVar2.T0(uo6.M0(R.string.AppName, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                g14 g14Var = pVar2.W;
                try {
                    g14Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                cn.E3(2.5f, g14Var, null);
                g14 g14Var2 = pVar2.W;
                g14Var2.a.setText("");
                g14Var2.setWillNotDraw(true);
                return;
            case 26:
                ((p) this.b).D0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 27:
                p pVar3 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar3.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity != null) {
                    pVar3.e1 = true;
                    pVar3.j1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar3.f1;
                    boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z4 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z5 = z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z3 && (vi8Var2 = pVar3.d1) != null) {
                        vi8Var2.c(1);
                    }
                    pVar3.p0();
                    if (z3 && (vi8Var = pVar3.d1) != null) {
                        vi8Var.c(pVar3.j1);
                    }
                    long m0 = pVar3.m0();
                    if (m0 > 0) {
                        str = lvc.l(pVar3.getMessagesController().b2(Long.valueOf(m0)));
                    } else if (m0 < 0 && (O0 = pVar3.getMessagesController().O0(Long.valueOf(-m0))) != null) {
                        str = O0.title;
                    }
                    long l0 = pVar3.l0();
                    int i13 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z3 ? uo6.M0(z5 ? 2131744545 : z4 ? 2131744553 : 2131744612, null) : null;
                    if (!z3) {
                        a0 = uo6.a0(null, null, 2131746966, pVar3.V0[0], pVar3.u0);
                    } else if (z5) {
                        a0 = uo6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                    } else {
                        a0 = uo6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) l0, ',', str);
                    }
                    SpannableStringBuilder W2 = cn.W2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        b61 b0 = b61.b0(T);
                        if (m0 == 0 || M0 == null || z5) {
                            String str6 = M0;
                            I = str6 != null ? b0.I(i13, str6, W2) : b0.Q(i13, 36, W2);
                        } else {
                            I = b0.L(i13, M0, W2, uo6.M0(2131742998, null), new oc7(b, m0));
                        }
                        u51 u51Var = I;
                        u51Var.s = false;
                        u51Var.j = 5000;
                        if (messageArr[0] != null) {
                            hc3 hc3Var = new hc3(pVar3, u51Var, z4, messageArr, (byte) 4);
                            y41 y41Var = u51Var.e;
                            if (y41Var != null) {
                                y41Var.setOnClickListener(hc3Var);
                            }
                        }
                        u51Var.k(z5);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p pVar4 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                cxc cxcVar = pVar4.h1;
                if (cxcVar != null) {
                    cxcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar4.R0(false);
                pVar4.D0 = true;
                pVar4.V0(true, true);
                s13 s13Var = pVar4.r;
                if (s13Var != null) {
                    s13Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().h4 = new cz2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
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
                vi8 vi8Var3 = pVar4.d1;
                if (vi8Var3 != null) {
                    vi8Var3.c(3);
                    return;
                }
                return;
            default:
                ck8 ck8Var = (ck8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int size8 = arrayList7.size();
                while (i3 < size8) {
                    Object obj4 = arrayList7.get(i3);
                    i3++;
                    cq7 messagesController = ck8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    ck8Var.getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj4, new kk7(messagesController, (byte) 27));
                }
                return;
        }
    }
}
