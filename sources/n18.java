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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n18(Object obj, Object obj2, byte b) {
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
        p51 I;
        qi8 qi8Var;
        qi8 qi8Var2;
        long j3 = 0;
        String str = "";
        byte b = 2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                o18 o18Var = (o18) this.b;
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
                        serializedData.writeString(((p18) entry.getValue()).a);
                        ((p18) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(o18Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(o18Var.a())) {
                            return;
                        }
                        lk4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 1:
                o18 o18Var2 = (o18) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = o18Var2.e;
                s05 s05Var = o18Var2.b;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!s05Var.containsKey(entry2.getKey())) {
                        s05Var.put((String) entry2.getKey(), (p18) entry2.getValue());
                    }
                }
                o18Var2.c = true;
                o18Var2.d = false;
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
                    lk4.g(e2, true);
                    return;
                }
            case 4:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        lk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 5:
                o48 o48Var = (o48) this.b;
                if (o48Var.s.remove((String) this.c)) {
                    o48Var.Z(true);
                    return;
                }
                return;
            case 6:
                ((u59) this.b).x((HashSet) this.c);
                return;
            case 7:
                o48 o48Var2 = (o48) this.b;
                dv6 dv6Var = (dv6) this.c;
                ArrayList arrayList4 = o48Var2.b;
                ArrayList arrayList5 = o48Var2.a;
                int m = dv6Var.m();
                int i4 = 0;
                boolean z = false;
                while (i4 < m) {
                    dv6Var.j(i4);
                    ArrayList arrayList6 = (ArrayList) dv6Var.n(i4);
                    int size3 = arrayList6.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size3) {
                            hh7 hh7Var = (hh7) arrayList6.get(i5);
                            j = j3;
                            boolean z2 = hh7Var.J;
                            TLRPC.Message message = hh7Var.k;
                            if (z2) {
                                j2 = hh7.E0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                j2 = j4 != j ? -j4 : j;
                            }
                            SparseArray sparseArray = (SparseArray) o48Var2.c.f(j2);
                            if (sparseArray != null) {
                                hh7 hh7Var2 = (hh7) sparseArray.get(hh7Var.i1());
                                if (hh7Var2 != null && (hh7Var2.I || hh7Var2.J)) {
                                    hh7Var2 = null;
                                }
                                if (hh7Var2 != null) {
                                    sparseArray.put(hh7Var.i1(), hh7Var);
                                    int indexOf = arrayList5.indexOf(hh7Var2);
                                    if (indexOf >= 0) {
                                        arrayList5.set(indexOf, hh7Var);
                                    }
                                    int indexOf2 = arrayList4.indexOf(hh7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList4.set(indexOf2, hh7Var);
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
                    o48Var2.Z(false);
                    return;
                }
                return;
            case 8:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 9:
                d01[] d01VarArr = (d01[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                d01VarArr[0] = null;
                a68.a = null;
                zArr[0] = true;
                return;
            case 10:
                n68 n68Var = (n68) this.b;
                hh7 hh7Var3 = (hh7) this.c;
                zb2 zb2Var = n68Var.a;
                if (zb2Var.getMessageObject() == hh7Var3) {
                    zb2Var.c0(hh7Var3, true);
                    zb2Var.requestLayout();
                    return;
                }
                return;
            case 11:
                w51.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 12:
                ((j98) this.b).h0(((zae) this.c).d);
                return;
            case 13:
                sc8 sc8Var = (sc8) this.b;
                View view = (View) this.c;
                if (view instanceof cb4) {
                    cb4 cb4Var = (cb4) view;
                    cb4Var.m();
                    sc8Var.x0(cb4Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, oo6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                cd8 cd8Var = (cd8) this.b;
                vq9 vq9Var = (vq9) this.c;
                cd8Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) cd8Var.h(cd8Var.f(), true, false, false).c;
                RectF f = cd8Var.f();
                Object obj3 = cd8Var.a.b;
                cd8Var.w = new rz(byteBuffer, 0, f);
                cd8Var.a(false);
                vq9Var.run();
                return;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                vo2[] vo2VarArr = passcodeActivity.n.f;
                int length = vo2VarArr.length;
                while (i3 < length) {
                    vo2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                return;
            case 17:
                ee8 ee8Var = (ee8) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) ee8Var.c;
                c8Var.setText(oo6.M0(!passcodeActivity2.H ? 2131747218 : 2131747219, null));
                c8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.y0()) {
                    passcodeActivity2.h.setInputType(524417);
                    an.Y3(passcodeActivity2.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).h0((e5c) this.c);
                return;
            case 19:
                ((xfe) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                rg8 rg8Var = (rg8) this.b;
                jv7 jv7Var = (jv7) this.c;
                int[] iArr = rg8Var.y;
                byte b2 = jv7Var.a;
                if (b2 == 2) {
                    if (!(rg8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size4 = rg8Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size4) {
                                w6c w6cVar = (w6c) rg8Var.K.get(i6);
                                if (w6cVar.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    rg8Var.J = w6cVar;
                                    rg8Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b2 == 1) {
                    if (!(rg8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size5 = rg8Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                w6c w6cVar2 = (w6c) rg8Var.K.get(i7);
                                if (w6cVar2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    rg8Var.J = w6cVar2;
                                    rg8Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b2 == 3) {
                    if (!(rg8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size6 = rg8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                w6c w6cVar3 = (w6c) rg8Var.K.get(i8);
                                if (w6cVar3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    rg8Var.J = w6cVar3;
                                    rg8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b2 == 4 && !(rg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size7 = rg8Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size7) {
                            w6c w6cVar4 = (w6c) rg8Var.K.get(i9);
                            if (w6cVar4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                rg8Var.J = w6cVar4;
                                rg8Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(jv7Var.b)) {
                    rg8Var.c0[0].setText(jv7Var.b);
                }
                if (!TextUtils.isEmpty(jv7Var.d)) {
                    rg8Var.c0[1].setText(jv7Var.d);
                }
                if (!TextUtils.isEmpty(jv7Var.c)) {
                    rg8Var.c0[2].setText(jv7Var.c);
                }
                if (!TextUtils.isEmpty(jv7Var.e)) {
                    rg8Var.c0[7].setText(jv7Var.e);
                }
                int i10 = jv7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        rg8Var.x = "male";
                        rg8Var.c0[4].setText(oo6.M0(2131747073, null));
                    } else if (i10 == 2) {
                        rg8Var.x = "female";
                        rg8Var.c0[4].setText(oo6.M0(2131747134, null));
                    }
                }
                if (!TextUtils.isEmpty(jv7Var.m)) {
                    String str2 = jv7Var.m;
                    rg8Var.s = str2;
                    String str3 = (String) rg8Var.c1.get(str2);
                    if (str3 != null) {
                        rg8Var.c0[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(jv7Var.l)) {
                    String str4 = jv7Var.l;
                    rg8Var.w = str4;
                    String str5 = (String) rg8Var.c1.get(str4);
                    if (str5 != null) {
                        rg8Var.c0[6].setText(str5);
                    }
                }
                int i11 = jv7Var.k;
                if (i11 > 0 && jv7Var.j > 0 && jv7Var.i > 0) {
                    rg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(jv7Var.j), Integer.valueOf(jv7Var.i)));
                }
                int i12 = jv7Var.h;
                if (i12 <= 0 || (i = jv7Var.g) <= 0 || (i2 = jv7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    rg8Var.c0[8].setText(oo6.M0(2131747059, null));
                    return;
                }
                iArr[0] = i2;
                iArr[1] = i;
                iArr[2] = i12;
                rg8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(jv7Var.g), Integer.valueOf(jv7Var.f)));
                return;
            case 21:
                rg8 rg8Var2 = (rg8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    rg8Var2.N = password;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(rg8Var2.getParentActivity(), oo6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.n0(rg8Var2.N);
                    rg8Var2.d2();
                    if (rg8Var2.d0[0].getVisibility() == 0) {
                        rg8Var2.c0[0].requestFocus();
                        an.J3(rg8Var2.c0[0]);
                    }
                    if (rg8Var2.R0 == 1) {
                        rg8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                rg8 rg8Var3 = (rg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    rg8Var3.j1 = true;
                    rg8Var3.V0(true);
                    rg8Var3.finishFragment();
                    return;
                } else {
                    rg8Var3.Y1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dl.u0(rg8Var3.getParentActivity(), oo6.M0(2131743269, null), true);
                        return;
                    } else {
                        rg8Var3.X1(oo6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    }
                }
            case 23:
                ((mg8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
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
                        oh8 oh8Var = pVar2.h0;
                        if (oh8Var != null) {
                            an.r(oh8Var);
                            pVar2.h0 = null;
                        }
                        pVar2.q0();
                        return;
                    }
                    return;
                }
                if (!tL_error2.text.startsWith("CODE_INVALID")) {
                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                        pVar2.T0(oo6.M0(R.string.AppName, null), tL_error2.text);
                        return;
                    } else {
                        int intValue = Utilities.z(tL_error2.text).intValue();
                        pVar2.T0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                c14 c14Var = pVar2.W;
                try {
                    c14Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                an.F3(2.5f, c14Var, null);
                c14 c14Var2 = pVar2.W;
                c14Var2.a.setText("");
                c14Var2.setWillNotDraw(true);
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
                    if (!z3 && (qi8Var2 = pVar3.d1) != null) {
                        qi8Var2.c(1);
                    }
                    pVar3.q0();
                    if (z3 && (qi8Var = pVar3.d1) != null) {
                        qi8Var.c(pVar3.j1);
                    }
                    long n0 = pVar3.n0();
                    if (n0 > 0) {
                        str = nee.l(pVar3.getMessagesController().b2(Long.valueOf(n0)));
                    } else if (n0 < 0 && (O0 = pVar3.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                        str = O0.title;
                    }
                    long m0 = pVar3.m0();
                    int i13 = z3 ? (z4 || z5) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z3 ? oo6.M0(z5 ? 2131744545 : z4 ? 2131744553 : 2131744612, null) : null;
                    if (!z3) {
                        a0 = oo6.a0(null, null, 2131746966, pVar3.V0[0], pVar3.u0);
                    } else if (z5) {
                        a0 = oo6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                    } else {
                        a0 = oo6.K(z4 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) m0, ',', str);
                    }
                    SpannableStringBuilder X2 = an.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        w51 b0 = w51.b0(T);
                        if (n0 == 0 || M0 == null || z5) {
                            String str6 = M0;
                            I = str6 != null ? b0.I(i13, str6, X2) : b0.Q(i13, 36, X2);
                        } else {
                            I = b0.L(i13, M0, X2, oo6.M0(2131742998, null), new hc7(b, n0));
                        }
                        p51 p51Var = I;
                        p51Var.s = false;
                        p51Var.j = 5000;
                        if (messageArr[0] != null) {
                            ac3 ac3Var = new ac3(pVar3, p51Var, z4, messageArr, (byte) 4);
                            t41 t41Var = p51Var.e;
                            if (t41Var != null) {
                                t41Var.setOnClickListener(ac3Var);
                            }
                        }
                        p51Var.k(z5);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p pVar4 = (p) this.b;
                anc ancVar = (anc) this.c;
                ege egeVar = pVar4.h1;
                if (egeVar != null) {
                    egeVar.a(ancVar);
                }
                pVar4.R0(false);
                pVar4.D0 = true;
                pVar4.V0(true, true);
                l13 l13Var = pVar4.r;
                if (l13Var != null) {
                    l13Var.setVisibility(0);
                }
                t7 t7Var = pVar4.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar4.n.getContentView().setVisibility(4);
                }
                pVar4.getMessagesController().h4 = new vy2((Object) pVar4, (Object) pVar4.getParentLayout(), (Object) pVar4.getParentActivity(), (byte) 21);
                WebView webView = pVar4.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar4.x;
                    String str7 = ancVar.url;
                    pVar4.y = str7;
                    webView2.loadUrl(str7);
                }
                pVar4.e1 = true;
                pVar4.j1 = 3;
                qi8 qi8Var3 = pVar4.d1;
                if (qi8Var3 != null) {
                    qi8Var3.c(3);
                    return;
                }
                return;
            default:
                xj8 xj8Var = (xj8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int size8 = arrayList7.size();
                while (i3 < size8) {
                    Object obj4 = arrayList7.get(i3);
                    i3++;
                    wp7 messagesController = xj8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    xj8Var.getConnectionsManager().sendRequest((rtc) obj4, new ak7(messagesController, (byte) 27));
                }
                return;
        }
    }
}
