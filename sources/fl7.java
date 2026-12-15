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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fl7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:245:0x04ee  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        int i = 3;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((dv1) this.b).a(((int[]) this.c)[0]);
                return;
            case 1:
                zl7 zl7Var = (zl7) this.b;
                String str = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement = zl7Var.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        try {
                            sQLitePreparedStatement.bindString(1, str);
                            sQLitePreparedStatement.step();
                        } catch (Exception e) {
                            e = e;
                            zl7Var.p(e, true);
                            if (sQLitePreparedStatement == null) {
                                return;
                            }
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement.dispose();
                return;
            case 2:
                zl7 zl7Var2 = (zl7) this.b;
                ox7 ox7Var = (ox7) this.c;
                long j2 = ox7Var.a;
                try {
                    zl7Var2.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast = zl7Var2.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : ox7Var.c.entrySet()) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast.requery();
                        executeFast.bindLong(1, j2);
                        executeFast.bindInteger(2, intValue);
                        executeFast.bindLong(3, longValue);
                        String str2 = ox7Var.b;
                        if (str2 == null) {
                            str2 = "";
                            ox7Var.b = "";
                        }
                        executeFast.bindString(4, str2);
                        executeFast.bindInteger(5, ox7Var.d ? 1 : 0);
                        executeFast.bindLong(6, longValue2);
                        executeFast.step();
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e3) {
                    zl7Var2.p(e3, true);
                    return;
                }
            case 3:
                zl7 zl7Var3 = (zl7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (yl7 yl7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(yl7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = zl7Var3.b;
                        Locale locale = Locale.US;
                        long j3 = yl7Var.a;
                        long j4 = yl7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e4) {
                        zl7Var3.p(e4, true);
                    }
                }
                return;
            case 4:
                oy2 oy2Var = (oy2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new uk(oy2Var, (byte) 10), intentFilter);
                return;
            case 5:
                uk ukVar = (uk) this.b;
                Context context2 = (Context) this.c;
                oy2 oy2Var2 = (oy2) ukVar.b;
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
                        oy2Var2.i(i);
                        return;
                    } else {
                        fz.i(context2, oy2Var2);
                        return;
                    }
                }
                i = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                oy2Var2.i(i);
                return;
            case 6:
                es7 es7Var = (es7) this.b;
                String str3 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str3));
                intent.putExtra("sms_body", hi6.a0(null, null, 2131748837, "https://telegram.org/dl"));
                es7Var.getContext().startActivity(intent);
                return;
            case 7:
                es7 es7Var2 = (es7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                es7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(user.id));
                    return;
                }
                return;
            case 8:
                ((l85) this.b).a((TLRPC.User) this.c);
                return;
            case 9:
                mt7 mt7Var = (mt7) this.b;
                um5 um5Var = (um5) this.c;
                mt7Var.getClass();
                bm.E2(um5Var);
                if (mt7Var.z0 == um5Var) {
                    mt7Var.z0 = null;
                    return;
                }
                return;
            case 10:
                ((mt7) this.b).h1((TLObject) this.c);
                return;
            case 11:
                ((mt7) this.b).c1((ht7) this.c);
                return;
            case 12:
                m41.b0((e) this.b).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 13:
                ((bu7) this.b).a.presentFragment(gw1.da(((TLRPC.User) this.c).id));
                return;
            case 14:
                ((bu7) this.b).a.presentFragment(ProfileActivity.b3(((TLRPC.User[]) this.c)[0].id));
                return;
            case 15:
                v11.r(((bu7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 16:
                ((sa5) this.b).a((TLRPC.User) this.c);
                return;
            case 17:
                ((tv0) this.b).a((String) this.c);
                return;
            case 18:
                qu7 qu7Var = (qu7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        Map.Entry entry2 = (Map.Entry) obj;
                        serializedData.writeString((String) entry2.getKey());
                        serializedData.writeString(((ru7) entry2.getValue()).a);
                        ((ru7) entry2.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(qu7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(qu7Var.a())) {
                            return;
                        }
                        bg4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e5) {
                    bg4.g(e5, true);
                    return;
                }
            case 19:
                qu7 qu7Var2 = (qu7) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = qu7Var2.e;
                pv4 pv4Var = qu7Var2.b;
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!pv4Var.containsKey(entry3.getKey())) {
                        pv4Var.put((String) entry3.getKey(), (ru7) entry3.getValue());
                    }
                }
                qu7Var2.c = true;
                qu7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ((Runnable) obj2).run();
                }
                return;
            case 20:
                Intent intent2 = (Intent) this.b;
                Intent intent3 = (Intent) this.c;
                a.b.sendBroadcast(intent2);
                a.b.sendBroadcast(intent3);
                return;
            case 21:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e6) {
                    bg4.g(e6, true);
                    return;
                }
            case 22:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e7) {
                    bg4.g(e7, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e8) {
                        bg4.g(e8, true);
                        return;
                    }
                }
                return;
            case 23:
                px7 px7Var = (px7) this.b;
                if (px7Var.s.remove((String) this.c)) {
                    px7Var.Z(true);
                    return;
                }
                return;
            case 24:
                ((py8) this.b).x((HashSet) this.c);
                return;
            case 25:
                px7 px7Var2 = (px7) this.b;
                to6 to6Var = (to6) this.c;
                ArrayList arrayList4 = px7Var2.b;
                ArrayList arrayList5 = px7Var2.a;
                int m = to6Var.m();
                int i3 = 0;
                boolean z = false;
                while (i3 < m) {
                    to6Var.j(i3);
                    ArrayList arrayList6 = (ArrayList) to6Var.n(i3);
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    boolean z2 = z;
                    while (i4 < size3) {
                        ab7 ab7Var = (ab7) arrayList6.get(i4);
                        boolean z3 = ab7Var.J;
                        TLRPC.Message message = ab7Var.k;
                        if (z3) {
                            j = ab7.B0(message);
                        } else {
                            long j5 = message.peer_id.channel_id;
                            j = j5 != 0 ? -j5 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) px7Var2.c.f(j);
                        if (sparseArray != null) {
                            ab7 ab7Var2 = (ab7) sparseArray.get(ab7Var.f1());
                            if (ab7Var2 != null && (ab7Var2.I || ab7Var2.J)) {
                                ab7Var2 = null;
                            }
                            if (ab7Var2 != null) {
                                sparseArray.put(ab7Var.f1(), ab7Var);
                                int indexOf = arrayList5.indexOf(ab7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, ab7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(ab7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, ab7Var);
                                }
                                z2 = true;
                            }
                            i4++;
                            z2 = z2;
                        }
                    }
                    i3++;
                    z = z2;
                }
                if (z) {
                    px7Var2.Z(false);
                    return;
                }
                return;
            case 26:
                ((NotificationsCustomSettingsActivity) this.b).o0((ArrayList) this.c);
                return;
            case 27:
                vy0[] vy0VarArr = (vy0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0VarArr[0] = null;
                az7.a = null;
                zArr[0] = true;
                return;
            case 28:
                nz7 nz7Var = (nz7) this.b;
                ab7 ab7Var3 = (ab7) this.c;
                ea2 ea2Var = nz7Var.a;
                if (ea2Var.getMessageObject() == ab7Var3) {
                    ea2Var.e0(ab7Var3, true);
                    ea2Var.requestLayout();
                    return;
                }
                return;
            default:
                m41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
        }
    }
}
