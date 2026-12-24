// default package

import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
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
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d28(Object obj, Object obj2, byte b) {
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
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((gx0) this.b).a((String) this.c);
                return;
            case 1:
                h28 h28Var = (h28) this.b;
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
                        serializedData.writeString(((i28) entry.getValue()).a);
                        ((i28) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(h28Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(h28Var.a())) {
                            return;
                        }
                        tk4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
                h28 h28Var2 = (h28) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = h28Var2.e;
                z05 z05Var = h28Var2.b;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!z05Var.containsKey(entry2.getKey())) {
                        z05Var.put((String) entry2.getKey(), (i28) entry2.getValue());
                    }
                }
                h28Var2.c = true;
                h28Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ((Runnable) obj2).run();
                }
                return;
            case 3:
                Intent intent = (Intent) this.b;
                Intent intent2 = (Intent) this.c;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                return;
            case 4:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 5:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                h58 h58Var = (h58) this.b;
                if (h58Var.s.remove((String) this.c)) {
                    h58Var.Z(true);
                    return;
                }
                return;
            case 7:
                ((y69) this.b).x((HashSet) this.c);
                return;
            case 8:
                h58 h58Var2 = (h58) this.b;
                mv6 mv6Var = (mv6) this.c;
                ArrayList arrayList4 = h58Var2.b;
                ArrayList arrayList5 = h58Var2.a;
                int m = mv6Var.m();
                boolean z = false;
                for (int i4 = 0; i4 < m; i4++) {
                    mv6Var.j(i4);
                    ArrayList arrayList6 = (ArrayList) mv6Var.n(i4);
                    int size3 = arrayList6.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        fi7 fi7Var = (fi7) arrayList6.get(i5);
                        boolean z2 = fi7Var.J;
                        TLRPC.Message message = fi7Var.k;
                        if (z2) {
                            j = fi7.E0(message);
                        } else {
                            long j3 = message.peer_id.channel_id;
                            j = j3 != 0 ? -j3 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) h58Var2.c.f(j);
                        if (sparseArray != null) {
                            fi7 fi7Var2 = (fi7) sparseArray.get(fi7Var.i1());
                            if (fi7Var2 != null && (fi7Var2.I || fi7Var2.J)) {
                                fi7Var2 = null;
                            }
                            if (fi7Var2 != null) {
                                sparseArray.put(fi7Var.i1(), fi7Var);
                                int indexOf = arrayList5.indexOf(fi7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, fi7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(fi7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, fi7Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    h58Var2.Z(false);
                    return;
                }
                return;
            case 9:
                ((NotificationsCustomSettingsActivity) this.b).u0((ArrayList) this.c);
                return;
            case 10:
                i01[] i01VarArr = (i01[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                i01VarArr[0] = null;
                t68.a = null;
                zArr[0] = true;
                return;
            case 11:
                g78 g78Var = (g78) this.b;
                fi7 fi7Var3 = (fi7) this.c;
                ic2 ic2Var = g78Var.a;
                if (ic2Var.getMessageObject() == fi7Var3) {
                    ic2Var.c0(fi7Var3, true);
                    ic2Var.requestLayout();
                    return;
                }
                return;
            case 12:
                d61.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 13:
                k78 k78Var = (k78) this.b;
                dy6 dy6Var = (dy6) this.c;
                k78Var.c = dy6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(dy6Var.b);
                sb.append(", ");
                k78Var.e = xyb.i(sb, ((long[]) dy6Var.d).length, " packs");
                k78Var.g0();
                return;
            case 14:
                k78 k78Var2 = (k78) this.b;
                File[] listFiles = ((hy6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    j2 = 0;
                    while (i3 < length) {
                        File file3 = listFiles[i3];
                        if (file3.getName().endsWith(".bin") || file3.getName().contains(".mask")) {
                            long length2 = file3.length() + j2;
                            file3.delete();
                            j2 = length2;
                        }
                        i3++;
                    }
                } else {
                    j2 = 0;
                }
                cn.g3(new jv((Object) k78Var2, j2, (byte) 23));
                return;
            case 15:
                ((la8) this.b).g0(((htc) this.c).d);
                return;
            case 16:
                xd8 xd8Var = (xd8) this.b;
                View view = (View) this.c;
                if (view instanceof jb4) {
                    jb4 jb4Var = (jb4) view;
                    jb4Var.m();
                    xd8Var.x0(jb4Var, true);
                    return;
                }
                return;
            case 17:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, xo6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 18:
                he8 he8Var = (he8) this.b;
                as9 as9Var = (as9) this.c;
                he8Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) he8Var.h(he8Var.f(), true, false, false).c;
                RectF f = he8Var.f();
                Object obj3 = he8Var.a.b;
                he8Var.w = new tz(byteBuffer, 0, f);
                he8Var.a(false);
                as9Var.run();
                return;
            case 19:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                ep2[] ep2VarArr = passcodeActivity.n.f;
                int length3 = ep2VarArr.length;
                while (i3 < length3) {
                    ep2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                return;
            case 20:
                jf8 jf8Var = (jf8) this.b;
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) jf8Var.c;
                c8Var.setText(xo6.M0(!passcodeActivity2.H ? 2131747215 : 2131747216, null));
                c8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.y0()) {
                    passcodeActivity2.h.setInputType(524417);
                    cn.X3(passcodeActivity2.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 21:
                ((PasskeysActivity) this.b).g0((TL_account.Passkey) this.c);
                return;
            case 22:
                ((dyc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 23:
                wh8 wh8Var = (wh8) this.b;
                bw7 bw7Var = (bw7) this.c;
                int[] iArr = wh8Var.y;
                byte b = bw7Var.a;
                if (b == 2) {
                    if (!(wh8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size4 = wh8Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) wh8Var.K.get(i6);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    wh8Var.J = tL_secureRequiredType;
                                    wh8Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(wh8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size5 = wh8Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) wh8Var.K.get(i7);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    wh8Var.J = tL_secureRequiredType2;
                                    wh8Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(wh8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size6 = wh8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) wh8Var.K.get(i8);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    wh8Var.J = tL_secureRequiredType3;
                                    wh8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(wh8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size7 = wh8Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size7) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) wh8Var.K.get(i9);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                wh8Var.J = tL_secureRequiredType4;
                                wh8Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(bw7Var.b)) {
                    wh8Var.c0[0].setText(bw7Var.b);
                }
                if (!TextUtils.isEmpty(bw7Var.d)) {
                    wh8Var.c0[1].setText(bw7Var.d);
                }
                if (!TextUtils.isEmpty(bw7Var.c)) {
                    wh8Var.c0[2].setText(bw7Var.c);
                }
                if (!TextUtils.isEmpty(bw7Var.e)) {
                    wh8Var.c0[7].setText(bw7Var.e);
                }
                int i10 = bw7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        wh8Var.x = "male";
                        wh8Var.c0[4].setText(xo6.M0(2131747070, null));
                    } else if (i10 == 2) {
                        wh8Var.x = "female";
                        wh8Var.c0[4].setText(xo6.M0(2131747131, null));
                    }
                }
                if (!TextUtils.isEmpty(bw7Var.m)) {
                    String str = bw7Var.m;
                    wh8Var.s = str;
                    String str2 = (String) wh8Var.c1.get(str);
                    if (str2 != null) {
                        wh8Var.c0[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(bw7Var.l)) {
                    String str3 = bw7Var.l;
                    wh8Var.w = str3;
                    String str4 = (String) wh8Var.c1.get(str3);
                    if (str4 != null) {
                        wh8Var.c0[6].setText(str4);
                    }
                }
                int i11 = bw7Var.k;
                if (i11 > 0 && bw7Var.j > 0 && bw7Var.i > 0) {
                    wh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(bw7Var.j), Integer.valueOf(bw7Var.i)));
                }
                int i12 = bw7Var.h;
                if (i12 <= 0 || (i = bw7Var.g) <= 0 || (i2 = bw7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    wh8Var.c0[8].setText(xo6.M0(2131747056, null));
                    return;
                }
                iArr[0] = i2;
                iArr[1] = i;
                iArr[2] = i12;
                wh8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(bw7Var.g), Integer.valueOf(bw7Var.f)));
                return;
            case 24:
                wh8 wh8Var2 = (wh8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    wh8Var2.N = password;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(wh8Var2.getParentActivity(), xo6.M0(2131743266, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.m0(wh8Var2.N);
                    wh8Var2.d2();
                    if (wh8Var2.d0[0].getVisibility() == 0) {
                        wh8Var2.c0[0].requestFocus();
                        cn.I3(wh8Var2.c0[0]);
                    }
                    if (wh8Var2.R0 == 1) {
                        wh8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                wh8 wh8Var3 = (wh8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    wh8Var3.j1 = true;
                    wh8Var3.V0(true);
                    wh8Var3.finishFragment();
                    return;
                } else {
                    wh8Var3.Y1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        el.u0(wh8Var3.getParentActivity(), xo6.M0(2131743266, null), true);
                        return;
                    } else {
                        wh8Var3.X1(xo6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    }
                }
            case 26:
                ((rh8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 27:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.R0(false);
                view2.callOnClick();
                return;
            case 28:
                p pVar2 = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar2.V0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        ti8 ti8Var = pVar2.h0;
                        if (ti8Var != null) {
                            cn.r(ti8Var);
                            pVar2.h0 = null;
                        }
                        pVar2.p0();
                        return;
                    }
                    return;
                }
                if (!tL_error2.text.startsWith("CODE_INVALID")) {
                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                        pVar2.T0(xo6.M0(R.string.AppName, null), tL_error2.text);
                        return;
                    } else {
                        int intValue = Utilities.z(tL_error2.text).intValue();
                        pVar2.T0(xo6.M0(R.string.AppName, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                i14 i14Var = pVar2.W;
                try {
                    i14Var.performHapticFeedback(3, 2);
                } catch (Exception unused2) {
                }
                cn.E3(2.5f, i14Var, null);
                i14 i14Var2 = pVar2.W;
                i14Var2.a.setText("");
                i14Var2.setWillNotDraw(true);
                return;
            default:
                ((p) this.b).D0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
        }
    }
}
