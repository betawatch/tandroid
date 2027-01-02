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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qo7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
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
                ((m7g) this.c).V(ku1.ra(((w8d) this.b).id));
                return;
            case 1:
                ((s75) this.c).a((w8d) this.b);
                return;
            case 2:
                ((mv0) this.c).a((String) this.b);
                return;
            case 3:
                hp7 hp7Var = (hp7) this.c;
                ArrayList arrayList = (ArrayList) this.b;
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
                        serializedData.writeString(((ip7) entry.getValue()).a);
                        ((ip7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(hp7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(hp7Var.a())) {
                            return;
                        }
                        xc4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 4:
                hp7 hp7Var2 = (hp7) this.c;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
                ArrayList arrayList2 = hp7Var2.e;
                ks4 ks4Var = hp7Var2.b;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (!ks4Var.containsKey(entry2.getKey())) {
                        ks4Var.put((String) entry2.getKey(), (ip7) entry2.getValue());
                    }
                }
                hp7Var2.c = true;
                hp7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ((Runnable) obj2).run();
                }
                return;
            case 5:
                Intent intent = (Intent) this.c;
                Intent intent2 = (Intent) this.b;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                return;
            case 6:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.c).a, "setAppBadgeCount", (String) null, (Bundle) this.b);
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 7:
                Uri uri = (Uri) this.c;
                File file2 = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                        return;
                    }
                }
                return;
            case 8:
                is7 is7Var = (is7) this.c;
                if (is7Var.s.remove((String) this.b)) {
                    is7Var.e0(true);
                    return;
                }
                return;
            case 9:
                ((ur8) this.c).x((HashSet) this.b);
                return;
            case 10:
                is7 is7Var2 = (is7) this.c;
                xj6 xj6Var = (xj6) this.b;
                ArrayList arrayList4 = is7Var2.b;
                ArrayList arrayList5 = is7Var2.a;
                int m = xj6Var.m();
                boolean z = false;
                for (int i4 = 0; i4 < m; i4++) {
                    xj6Var.j(i4);
                    ArrayList arrayList6 = (ArrayList) xj6Var.n(i4);
                    int size3 = arrayList6.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        n57 n57Var = (n57) arrayList6.get(i5);
                        boolean z2 = n57Var.J;
                        a9c a9cVar = n57Var.k;
                        if (z2) {
                            j = n57.E0(a9cVar);
                        } else {
                            long j3 = a9cVar.peer_id.channel_id;
                            j = j3 != 0 ? -j3 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) is7Var2.c.f(j);
                        if (sparseArray != null) {
                            n57 n57Var2 = (n57) sparseArray.get(n57Var.j1());
                            if (n57Var2 != null && (n57Var2.I || n57Var2.J)) {
                                n57Var2 = null;
                            }
                            if (n57Var2 != null) {
                                sparseArray.put(n57Var.j1(), n57Var);
                                int indexOf = arrayList5.indexOf(n57Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, n57Var);
                                }
                                int indexOf2 = arrayList4.indexOf(n57Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, n57Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    is7Var2.e0(false);
                    return;
                }
                return;
            case 11:
                ((NotificationsCustomSettingsActivity) this.c).v0((ArrayList) this.b);
                return;
            case 12:
                ny0[] ny0VarArr = (ny0[]) this.c;
                boolean[] zArr = (boolean[]) this.b;
                ny0VarArr[0] = null;
                q5i.a = null;
                zArr[0] = true;
                return;
            case 13:
                du7 du7Var = (du7) this.c;
                n57 n57Var3 = (n57) this.b;
                b82 b82Var = du7Var.a;
                if (b82Var.getMessageObject() == n57Var3) {
                    b82Var.a0(n57Var3, true);
                    b82Var.requestLayout();
                    return;
                }
                return;
            case 14:
                d41.b0((e) this.c).f0((bvb) this.b, false);
                return;
            case 15:
                iu7 iu7Var = (iu7) this.c;
                hm6 hm6Var = (hm6) this.b;
                iu7Var.c = hm6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(hm6Var.b);
                sb.append(", ");
                iu7Var.e = dja.k(sb, ((long[]) hm6Var.d).length, " packs");
                iu7Var.e0();
                return;
            case 16:
                iu7 iu7Var2 = (iu7) this.c;
                File[] listFiles = ((lm6) this.b).b.listFiles();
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
                pm.h3(new uu((Object) iu7Var2, j2, (byte) 22));
                return;
            case 17:
                ((hx7) this.c).e0(((zef) this.b).d);
                return;
            case 18:
                q08 q08Var = (q08) this.c;
                View view = (View) this.b;
                if (view instanceof y34) {
                    y34 y34Var = (y34) view;
                    y34Var.m();
                    q08Var.x0(y34Var, true);
                    return;
                }
                return;
            case 19:
                fec fecVar = (fec) this.c;
                t8c t8cVar = (t8c) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, md6.D0().y).getFromLocationName(fecVar.title, 1);
                    if (fromLocationName.size() > 0) {
                        t8cVar.geo.lat = fromLocationName.get(0).getLatitude();
                        t8cVar.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                a18 a18Var = (a18) this.c;
                eb9 eb9Var = (eb9) this.b;
                a18Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) a18Var.h(a18Var.f(), true, false, false).c;
                RectF f = a18Var.f();
                Object obj3 = a18Var.a.b;
                a18Var.w = new xy(byteBuffer, 0, f);
                a18Var.a(false);
                eb9Var.run();
                return;
            case 21:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.c;
                Runnable runnable = (Runnable) this.b;
                zj2[] zj2VarArr = passcodeActivity.n.f;
                int length3 = zj2VarArr.length;
                while (i3 < length3) {
                    zj2VarArr[i3].E(0.0f);
                    i3++;
                }
                runnable.run();
                return;
            case 22:
                wq1 wq1Var = (wq1) this.c;
                c8 c8Var = (c8) this.b;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) wq1Var.c;
                c8Var.setText(md6.M0(!passcodeActivity2.H ? 2131747185 : 2131747186, null));
                c8Var.setIcon(!passcodeActivity2.H ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.F0();
                if (passcodeActivity2.y0()) {
                    passcodeActivity2.h.setInputType(524417);
                    pm.Y3(passcodeActivity2.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.c).e0((qlc) this.b);
                return;
            case 24:
                ((qjf) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 25:
                i48 i48Var = (i48) this.c;
                dj7 dj7Var = (dj7) this.b;
                int[] iArr = i48Var.y;
                kuc kucVar = kuc.c;
                kuc kucVar2 = kuc.f;
                kuc kucVar3 = kuc.h;
                kuc kucVar4 = kuc.e;
                byte b = dj7Var.a;
                if (b == 2) {
                    if (i48Var.J.type != kucVar4) {
                        int size4 = i48Var.K.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size4) {
                                vtc vtcVar = (vtc) i48Var.K.get(i6);
                                if (vtcVar.type == kucVar4) {
                                    i48Var.J = vtcVar;
                                    i48Var.b2();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (i48Var.J.type != kucVar3) {
                        int size5 = i48Var.K.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size5) {
                                vtc vtcVar2 = (vtc) i48Var.K.get(i7);
                                if (vtcVar2.type == kucVar3) {
                                    i48Var.J = vtcVar2;
                                    i48Var.b2();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (i48Var.J.type != kucVar2) {
                        int size6 = i48Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size6) {
                                vtc vtcVar3 = (vtc) i48Var.K.get(i8);
                                if (vtcVar3.type == kucVar2) {
                                    i48Var.J = vtcVar3;
                                    i48Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && i48Var.J.type != kucVar) {
                    int size7 = i48Var.K.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size7) {
                            vtc vtcVar4 = (vtc) i48Var.K.get(i9);
                            if (vtcVar4.type == kucVar) {
                                i48Var.J = vtcVar4;
                                i48Var.b2();
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(dj7Var.b)) {
                    i48Var.c0[0].setText(dj7Var.b);
                }
                if (!TextUtils.isEmpty(dj7Var.d)) {
                    i48Var.c0[1].setText(dj7Var.d);
                }
                if (!TextUtils.isEmpty(dj7Var.c)) {
                    i48Var.c0[2].setText(dj7Var.c);
                }
                if (!TextUtils.isEmpty(dj7Var.e)) {
                    i48Var.c0[7].setText(dj7Var.e);
                }
                int i10 = dj7Var.n;
                if (i10 != 0) {
                    if (i10 == 1) {
                        i48Var.x = "male";
                        i48Var.c0[4].setText(md6.M0(2131747040, null));
                    } else if (i10 == 2) {
                        i48Var.x = "female";
                        i48Var.c0[4].setText(md6.M0(2131747101, null));
                    }
                }
                if (!TextUtils.isEmpty(dj7Var.m)) {
                    String str = dj7Var.m;
                    i48Var.s = str;
                    String str2 = (String) i48Var.c1.get(str);
                    if (str2 != null) {
                        i48Var.c0[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(dj7Var.l)) {
                    String str3 = dj7Var.l;
                    i48Var.w = str3;
                    String str4 = (String) i48Var.c1.get(str3);
                    if (str4 != null) {
                        i48Var.c0[6].setText(str4);
                    }
                }
                int i11 = dj7Var.k;
                if (i11 > 0 && dj7Var.j > 0 && dj7Var.i > 0) {
                    i48Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(dj7Var.j), Integer.valueOf(dj7Var.i)));
                }
                int i12 = dj7Var.h;
                if (i12 <= 0 || (i = dj7Var.g) <= 0 || (i2 = dj7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    i48Var.c0[8].setText(md6.M0(2131747026, null));
                    return;
                }
                iArr[0] = i2;
                iArr[1] = i;
                iArr[2] = i12;
                i48Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(dj7Var.g), Integer.valueOf(dj7Var.f)));
                return;
            case 26:
                i48 i48Var2 = (i48) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    oed oedVar = (oed) tLObject;
                    i48Var2.N = oedVar;
                    if (!TwoStepVerificationActivity.h0(oedVar, false)) {
                        sk.u0(i48Var2.getParentActivity(), md6.M0(2131743171, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.l0(i48Var2.N);
                    i48Var2.d2();
                    if (i48Var2.d0[0].getVisibility() == 0) {
                        i48Var2.c0[0].requestFocus();
                        pm.J3(i48Var2.c0[0]);
                    }
                    if (i48Var2.R0 == 1) {
                        i48Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                i48 i48Var3 = (i48) this.c;
                bvb bvbVar = (bvb) this.b;
                if (bvbVar == null) {
                    i48Var3.j1 = true;
                    i48Var3.V0(true);
                    i48Var3.finishFragment();
                    return;
                } else {
                    i48Var3.Y1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(bvbVar.text)) {
                        sk.u0(i48Var3.getParentActivity(), md6.M0(2131743171, null), true);
                        return;
                    } else {
                        i48Var3.X1(md6.M0(R.string.AppName, null), bvbVar.text);
                        return;
                    }
                }
            case 28:
                ((d48) this.c).b.O = ((bvb) this.b).text;
                return;
            default:
                m mVar = (m) this.c;
                View view2 = (View) this.b;
                mVar.R0(false);
                view2.callOnClick();
                return;
        }
    }
}
