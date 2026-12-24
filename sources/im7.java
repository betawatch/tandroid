// default package

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:302:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x061b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        long j;
        int i = 3;
        int i2 = 0;
        switch (this.a) {
            case 0:
                SQLitePreparedStatement sQLitePreparedStatement3 = null;
                en7 en7Var = (en7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement = en7Var.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        try {
                            for (TLRPC.ChatTheme chatTheme : list) {
                                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                    sQLitePreparedStatement.requery();
                                    sQLitePreparedStatement.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                    tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    nativeByteBuffer.reuse();
                                    sQLitePreparedStatement.step();
                                }
                            }
                            sQLitePreparedStatement.dispose();
                            return;
                        } catch (SQLiteException e) {
                            e = e;
                            en7Var.p(e, true);
                            if (sQLitePreparedStatement == null) {
                                return;
                            }
                            sQLitePreparedStatement.dispose();
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            zf4.g(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                    }
                    throw th;
                }
            case 1:
                ((wu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 2:
                ((r71) this.b).a((zm7) this.c);
                return;
            case 3:
                en7 en7Var2 = (en7) this.b;
                String str = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = en7Var2.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        try {
                            sQLitePreparedStatement2.bindString(1, str);
                            sQLitePreparedStatement2.step();
                        } catch (Exception e5) {
                            e = e5;
                            en7Var2.p(e, true);
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 4:
                en7 en7Var3 = (en7) this.b;
                uy7 uy7Var = (uy7) this.c;
                long j2 = uy7Var.a;
                try {
                    en7Var3.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast = en7Var3.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : uy7Var.c.entrySet()) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast.requery();
                        executeFast.bindLong(1, j2);
                        executeFast.bindInteger(2, intValue);
                        executeFast.bindLong(3, longValue);
                        String str2 = uy7Var.b;
                        if (str2 == null) {
                            str2 = "";
                            uy7Var.b = "";
                        }
                        executeFast.bindString(4, str2);
                        executeFast.bindInteger(5, uy7Var.d ? 1 : 0);
                        executeFast.bindLong(6, longValue2);
                        executeFast.step();
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e7) {
                    en7Var3.p(e7, true);
                    return;
                }
            case 5:
                en7 en7Var4 = (en7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (dn7 dn7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(dn7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = en7Var4.b;
                        Locale locale = Locale.US;
                        long j3 = dn7Var.a;
                        long j4 = dn7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e8) {
                        en7Var4.p(e8, true);
                    }
                }
                return;
            case 6:
                ly2 ly2Var = (ly2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new uk(ly2Var, (byte) 10), intentFilter);
                return;
            case 7:
                uk ukVar = (uk) this.b;
                Context context2 = (Context) this.c;
                ly2 ly2Var2 = (ly2) ukVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i = type != 9 ? 8 : 7;
                                        }
                                        i = 5;
                                    }
                                }
                                i = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i = 4;
                                    break;
                                case 13:
                                    i = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i = 6;
                                    break;
                                case 18:
                                    i = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i != 5) {
                        ly2Var2.i(i);
                        return;
                    } else {
                        fz.i(context2, ly2Var2);
                        return;
                    }
                }
                i = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                ly2Var2.i(i);
                return;
            case 8:
                jt7 jt7Var = (jt7) this.b;
                String str3 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str3));
                intent.putExtra("sms_body", wi6.a0(null, null, 2131748788, "https://telegram.org/dl"));
                jt7Var.getContext().startActivity(intent);
                return;
            case 9:
                jt7 jt7Var2 = (jt7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                jt7Var2.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.d3(user.id));
                    return;
                }
                return;
            case 10:
                ((w85) this.b).a((TLRPC.User) this.c);
                return;
            case 11:
                su7 su7Var = (su7) this.b;
                in5 in5Var = (in5) this.c;
                su7Var.getClass();
                bm.F2(in5Var);
                if (su7Var.B0 == in5Var) {
                    su7Var.B0 = null;
                    return;
                }
                return;
            case 12:
                ((su7) this.b).f1((TLObject) this.c);
                return;
            case 13:
                WeakReference weakReference = (WeakReference) this.b;
                int[] iArr = (int[]) this.c;
                su7 su7Var2 = (su7) weakReference.get();
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 != 0 || su7Var2 == null) {
                    return;
                }
                ou7 ou7Var = su7Var2.b[0];
                if (su7Var2.h) {
                    return;
                }
                boolean z = ou7Var.E;
                ArrayList arrayList = ou7Var.a;
                if (z) {
                    boolean z2 = ou7Var.t;
                    if (z2 && ou7Var.y) {
                        ou7Var.A = true;
                        ou7Var.x = true;
                        return;
                    }
                    if (!ou7Var.u) {
                        ou7Var.B = z2;
                        return;
                    }
                    su7Var2.u1();
                    int size = arrayList.size() - 1;
                    while (size >= 0 && (!(arrayList.get(size) instanceof fc7) || !ou7Var.g.contains(su7.F1(((fc7) arrayList.get(size)).k)))) {
                        size--;
                    }
                    HashSet hashSet = new HashSet();
                    for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                        if (arrayList.get(size2) instanceof fc7) {
                            hashSet.add(su7.G1(ou7Var, size2));
                        } else {
                            arrayList.remove(size2);
                        }
                    }
                    uu7 g0 = su7Var2.g0(0);
                    if (g0 != null) {
                        ArrayList arrayList2 = g0.d;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < arrayList2.size()) {
                            tu7 tu7Var = (tu7) arrayList2.get(i4);
                            if (hashSet.contains(tu7Var.i)) {
                                int i6 = i4 - 1;
                                arrayList2.remove(i4);
                                tu7Var.i = null;
                                if (tu7Var.k || tu7Var.j) {
                                    i4 = i6;
                                } else {
                                    g0.c.add(i5, tu7Var);
                                    i4 = i6;
                                    i5++;
                                }
                            }
                            i4++;
                        }
                    }
                    ou7Var.v = false;
                    ou7Var.w = false;
                    ou7Var.A = false;
                    su7Var2.s0(0);
                    su7Var2.a2(true);
                    su7Var2.J1(0);
                    if (!ou7Var.t) {
                        su7Var2.r1(0, false);
                        return;
                    } else {
                        ou7Var.B = true;
                        su7Var2.Z1(ou7Var);
                        return;
                    }
                }
                return;
            case 14:
                ((su7) this.b).Z0((nu7) this.c);
                return;
            case 15:
                j41.b0((e) this.b).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 16:
                ((hv7) this.b).a.presentFragment(zv1.fa(((TLRPC.User) this.c).id));
                return;
            case 17:
                ((hv7) this.b).a.presentFragment(ProfileActivity.d3(((TLRPC.User[]) this.c)[0].id));
                return;
            case 18:
                s11.r(((hv7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 19:
                ((db5) this.b).a((TLRPC.User) this.c);
                return;
            case 20:
                ((pv0) this.b).a((String) this.c);
                return;
            case 21:
                wv7 wv7Var = (wv7) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList3.size());
                    int size3 = arrayList3.size();
                    while (i2 < size3) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        Map.Entry entry2 = (Map.Entry) obj;
                        serializedData.writeString((String) entry2.getKey());
                        serializedData.writeString(((xv7) entry2.getValue()).a);
                        ((xv7) entry2.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(wv7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(wv7Var.a())) {
                            return;
                        }
                        zf4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e9) {
                    zf4.g(e9, true);
                    return;
                }
            case 22:
                wv7 wv7Var2 = (wv7) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList4 = wv7Var2.e;
                xv4 xv4Var = wv7Var2.b;
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!xv4Var.containsKey(entry3.getKey())) {
                        xv4Var.put((String) entry3.getKey(), (xv7) entry3.getValue());
                    }
                }
                wv7Var2.c = true;
                wv7Var2.d = false;
                ArrayList arrayList5 = new ArrayList(arrayList4);
                arrayList4.clear();
                int size4 = arrayList5.size();
                while (i2 < size4) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    ((Runnable) obj2).run();
                }
                return;
            case 23:
                Intent intent2 = (Intent) this.b;
                Intent intent3 = (Intent) this.c;
                a.b.sendBroadcast(intent2);
                a.b.sendBroadcast(intent3);
                return;
            case 24:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e10) {
                    zf4.g(e10, true);
                    return;
                }
            case 25:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e11) {
                    zf4.g(e11, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e12) {
                        zf4.g(e12, true);
                        return;
                    }
                }
                return;
            case 26:
                vy7 vy7Var = (vy7) this.b;
                if (vy7Var.s.remove((String) this.c)) {
                    vy7Var.Z(true);
                    return;
                }
                return;
            case 27:
                ((i09) this.b).x((HashSet) this.c);
                return;
            case 28:
                vy7 vy7Var2 = (vy7) this.b;
                kp6 kp6Var = (kp6) this.c;
                ArrayList arrayList6 = vy7Var2.b;
                ArrayList arrayList7 = vy7Var2.a;
                int m = kp6Var.m();
                int i7 = 0;
                boolean z3 = false;
                while (i7 < m) {
                    kp6Var.j(i7);
                    ArrayList arrayList8 = (ArrayList) kp6Var.n(i7);
                    int size5 = arrayList8.size();
                    int i8 = 0;
                    boolean z4 = z3;
                    while (i8 < size5) {
                        fc7 fc7Var = (fc7) arrayList8.get(i8);
                        boolean z5 = fc7Var.J;
                        TLRPC.Message message = fc7Var.k;
                        if (z5) {
                            j = fc7.E0(message);
                        } else {
                            long j5 = message.peer_id.channel_id;
                            j = j5 != 0 ? -j5 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) vy7Var2.c.f(j);
                        if (sparseArray != null) {
                            fc7 fc7Var2 = (fc7) sparseArray.get(fc7Var.i1());
                            if (fc7Var2 != null && (fc7Var2.I || fc7Var2.J)) {
                                fc7Var2 = null;
                            }
                            if (fc7Var2 != null) {
                                sparseArray.put(fc7Var.i1(), fc7Var);
                                int indexOf = arrayList7.indexOf(fc7Var2);
                                if (indexOf >= 0) {
                                    arrayList7.set(indexOf, fc7Var);
                                }
                                int indexOf2 = arrayList6.indexOf(fc7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList6.set(indexOf2, fc7Var);
                                }
                                z4 = true;
                            }
                            i8++;
                            z4 = z4;
                        }
                    }
                    i7++;
                    z3 = z4;
                }
                if (z3) {
                    vy7Var2.Z(false);
                    return;
                }
                return;
            default:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
        }
    }
}
