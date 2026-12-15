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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cl7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x0539  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        long j;
        int i = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                wl7 wl7Var = (wl7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement = wl7Var.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                            wl7Var.p(e, true);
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
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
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
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
            case 1:
                wl7 wl7Var2 = (wl7) this.b;
                lx7 lx7Var = (lx7) this.c;
                long j2 = lx7Var.a;
                try {
                    wl7Var2.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast = wl7Var2.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : lx7Var.c.entrySet()) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast.requery();
                        executeFast.bindLong(1, j2);
                        executeFast.bindInteger(2, intValue);
                        executeFast.bindLong(3, longValue);
                        String str = lx7Var.b;
                        if (str == null) {
                            str = "";
                            lx7Var.b = "";
                        }
                        executeFast.bindString(4, str);
                        executeFast.bindInteger(5, lx7Var.d ? 1 : 0);
                        executeFast.bindLong(6, longValue2);
                        executeFast.step();
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e5) {
                    wl7Var2.p(e5, true);
                    return;
                }
            case 2:
                wl7 wl7Var3 = (wl7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (vl7 vl7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(vl7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = wl7Var3.b;
                        Locale locale = Locale.US;
                        long j3 = vl7Var.a;
                        long j4 = vl7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e6) {
                        wl7Var3.p(e6, true);
                    }
                }
                return;
            case 3:
                oy2 oy2Var = (oy2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new uk(oy2Var, (byte) 10), intentFilter);
                return;
            case 4:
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
            case 5:
                bs7 bs7Var = (bs7) this.b;
                String str2 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str2));
                intent.putExtra("sms_body", fi6.a0(null, null, 2131748837, "https://telegram.org/dl"));
                bs7Var.getContext().startActivity(intent);
                return;
            case 6:
                bs7 bs7Var2 = (bs7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                bs7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(user.id));
                    return;
                }
                return;
            case 7:
                ((j85) this.b).a((TLRPC.User) this.c);
                return;
            case 8:
                jt7 jt7Var = (jt7) this.b;
                sm5 sm5Var = (sm5) this.c;
                jt7Var.getClass();
                bm.E2(sm5Var);
                if (jt7Var.z0 == sm5Var) {
                    jt7Var.z0 = null;
                    return;
                }
                return;
            case 9:
                ((jt7) this.b).h1((TLObject) this.c);
                return;
            case 10:
                ((jt7) this.b).c1((et7) this.c);
                return;
            case 11:
                m41.b0((e) this.b).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 12:
                ((yt7) this.b).a.presentFragment(gw1.da(((TLRPC.User) this.c).id));
                return;
            case 13:
                ((yt7) this.b).a.presentFragment(ProfileActivity.b3(((TLRPC.User[]) this.c)[0].id));
                return;
            case 14:
                v11.r(((yt7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 15:
                ((qa5) this.b).a((TLRPC.User) this.c);
                return;
            case 16:
                ((tv0) this.b).a((String) this.c);
                return;
            case 17:
                nu7 nu7Var = (nu7) this.b;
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
                        serializedData.writeString(((ou7) entry2.getValue()).a);
                        ((ou7) entry2.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(nu7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(nu7Var.a())) {
                            return;
                        }
                        zf4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e7) {
                    zf4.g(e7, true);
                    return;
                }
            case 18:
                nu7 nu7Var2 = (nu7) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = nu7Var2.e;
                nv4 nv4Var = nu7Var2.b;
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!nv4Var.containsKey(entry3.getKey())) {
                        nv4Var.put((String) entry3.getKey(), (ou7) entry3.getValue());
                    }
                }
                nu7Var2.c = true;
                nu7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ((Runnable) obj2).run();
                }
                return;
            case 19:
                Intent intent2 = (Intent) this.b;
                Intent intent3 = (Intent) this.c;
                a.b.sendBroadcast(intent2);
                a.b.sendBroadcast(intent3);
                return;
            case 20:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e8) {
                    zf4.g(e8, true);
                    return;
                }
            case 21:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e9) {
                    zf4.g(e9, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e10) {
                        zf4.g(e10, true);
                        return;
                    }
                }
                return;
            case 22:
                mx7 mx7Var = (mx7) this.b;
                if (mx7Var.s.remove((String) this.c)) {
                    mx7Var.Z(true);
                    return;
                }
                return;
            case 23:
                ((ly8) this.b).x((HashSet) this.c);
                return;
            case 24:
                mx7 mx7Var2 = (mx7) this.b;
                ro6 ro6Var = (ro6) this.c;
                ArrayList arrayList4 = mx7Var2.b;
                ArrayList arrayList5 = mx7Var2.a;
                int m = ro6Var.m();
                int i3 = 0;
                boolean z = false;
                while (i3 < m) {
                    ro6Var.j(i3);
                    ArrayList arrayList6 = (ArrayList) ro6Var.n(i3);
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    boolean z2 = z;
                    while (i4 < size3) {
                        xa7 xa7Var = (xa7) arrayList6.get(i4);
                        boolean z3 = xa7Var.J;
                        TLRPC.Message message = xa7Var.k;
                        if (z3) {
                            j = xa7.B0(message);
                        } else {
                            long j5 = message.peer_id.channel_id;
                            j = j5 != 0 ? -j5 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) mx7Var2.c.f(j);
                        if (sparseArray != null) {
                            xa7 xa7Var2 = (xa7) sparseArray.get(xa7Var.f1());
                            if (xa7Var2 != null && (xa7Var2.I || xa7Var2.J)) {
                                xa7Var2 = null;
                            }
                            if (xa7Var2 != null) {
                                sparseArray.put(xa7Var.f1(), xa7Var);
                                int indexOf = arrayList5.indexOf(xa7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, xa7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(xa7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, xa7Var);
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
                    mx7Var2.Z(false);
                    return;
                }
                return;
            case 25:
                ((NotificationsCustomSettingsActivity) this.b).o0((ArrayList) this.c);
                return;
            case 26:
                vy0[] vy0VarArr = (vy0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0VarArr[0] = null;
                xy7.a = null;
                zArr[0] = true;
                return;
            case 27:
                kz7 kz7Var = (kz7) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                ea2 ea2Var = kz7Var.a;
                if (ea2Var.getMessageObject() == xa7Var3) {
                    ea2Var.e0(xa7Var3, true);
                    ea2Var.requestLayout();
                    return;
                }
                return;
            case 28:
                m41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            default:
                ((e28) this.b).a0(((zhc) this.c).d);
                return;
        }
    }
}
