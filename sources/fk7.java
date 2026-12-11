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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class fk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fk7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x0504  */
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
                ((ev1) this.b).a(((int[]) this.c)[0]);
                return;
            case 1:
                zk7 zk7Var = (zk7) this.b;
                String str = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement = zk7Var.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        try {
                            sQLitePreparedStatement.bindString(1, str);
                            sQLitePreparedStatement.step();
                        } catch (Exception e) {
                            e = e;
                            zk7Var.p(e, true);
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
                zk7 zk7Var2 = (zk7) this.b;
                ow7 ow7Var = (ow7) this.c;
                long j2 = ow7Var.a;
                try {
                    zk7Var2.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast = zk7Var2.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : ow7Var.c.entrySet()) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast.requery();
                        executeFast.bindLong(1, j2);
                        executeFast.bindInteger(2, intValue);
                        executeFast.bindLong(3, longValue);
                        String str2 = ow7Var.b;
                        if (str2 == null) {
                            str2 = "";
                            ow7Var.b = "";
                        }
                        executeFast.bindString(4, str2);
                        executeFast.bindInteger(5, ow7Var.d ? 1 : 0);
                        executeFast.bindLong(6, longValue2);
                        executeFast.step();
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e3) {
                    zk7Var2.p(e3, true);
                    return;
                }
            case 3:
                zk7 zk7Var3 = (zk7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (yk7 yk7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(yk7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7Var3.b;
                        Locale locale = Locale.US;
                        long j3 = yk7Var.a;
                        long j4 = yk7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e4) {
                        zk7Var3.p(e4, true);
                    }
                }
                return;
            case 4:
                cy2 cy2Var = (cy2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new tk(cy2Var, (byte) 10), intentFilter);
                return;
            case 5:
                tk tkVar = (tk) this.b;
                Context context2 = (Context) this.c;
                cy2 cy2Var2 = (cy2) tkVar.b;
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
                        cy2Var2.i(i);
                        return;
                    } else {
                        ez.i(context2, cy2Var2);
                        return;
                    }
                }
                i = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                cy2Var2.i(i);
                return;
            case 6:
                fr7 fr7Var = (fr7) this.b;
                String str3 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str3));
                intent.putExtra("sms_body", jh6.a0(null, null, 2131748846, "https://telegram.org/dl"));
                fr7Var.getContext().startActivity(intent);
                return;
            case 7:
                fr7 fr7Var2 = (fr7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                fr7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(user.id));
                    return;
                }
                return;
            case 8:
                ((t75) this.b).a((TLRPC.User) this.c);
                return;
            case 9:
                ms7 ms7Var = (ms7) this.b;
                xl5 xl5Var = (xl5) this.c;
                ms7Var.getClass();
                am.E2(xl5Var);
                if (ms7Var.z0 == xl5Var) {
                    ms7Var.z0 = null;
                    return;
                }
                return;
            case 10:
                ((ms7) this.b).i1((TLObject) this.c);
                return;
            case 11:
                ((ms7) this.b).d1((hs7) this.c);
                return;
            case 12:
                m41.b0((e) this.b).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 13:
                ((bt7) this.b).a.presentFragment(hw1.ha(((TLRPC.User) this.c).id));
                return;
            case 14:
                ((bt7) this.b).a.presentFragment(ProfileActivity.b3(((TLRPC.User[]) this.c)[0].id));
                return;
            case 15:
                v11.r(((bt7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 16:
                ((z95) this.b).a((TLRPC.User) this.c);
                return;
            case 17:
                ((tv0) this.b).a((String) this.c);
                return;
            case 18:
                rt7 rt7Var = (rt7) this.b;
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
                        serializedData.writeString(((st7) entry2.getValue()).a);
                        ((st7) entry2.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(rt7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(serializedData.toByteArray());
                        fileOutputStream.close();
                        serializedData.cleanup();
                        if (file.renameTo(rt7Var.a())) {
                            return;
                        }
                        lf4.b("news translations: can't save");
                        return;
                    } finally {
                    }
                } catch (Exception e5) {
                    lf4.g(e5, true);
                    return;
                }
            case 19:
                rt7 rt7Var2 = (rt7) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                ArrayList arrayList2 = rt7Var2.e;
                zu4 zu4Var = rt7Var2.b;
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (!zu4Var.containsKey(entry3.getKey())) {
                        zu4Var.put((String) entry3.getKey(), (st7) entry3.getValue());
                    }
                }
                rt7Var2.c = true;
                rt7Var2.d = false;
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
                    lf4.g(e6, true);
                    return;
                }
            case 22:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e7) {
                    lf4.g(e7, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e8) {
                        lf4.g(e8, true);
                        return;
                    }
                }
                return;
            case 23:
                pw7 pw7Var = (pw7) this.b;
                if (pw7Var.s.remove((String) this.c)) {
                    pw7Var.Z(true);
                    return;
                }
                return;
            case 24:
                ((lx8) this.b).x((HashSet) this.c);
                return;
            case 25:
                pw7 pw7Var2 = (pw7) this.b;
                vn6 vn6Var = (vn6) this.c;
                ArrayList arrayList4 = pw7Var2.b;
                ArrayList arrayList5 = pw7Var2.a;
                int m = vn6Var.m();
                int i3 = 0;
                boolean z = false;
                while (i3 < m) {
                    vn6Var.j(i3);
                    ArrayList arrayList6 = (ArrayList) vn6Var.n(i3);
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    boolean z2 = z;
                    while (i4 < size3) {
                        ca7 ca7Var = (ca7) arrayList6.get(i4);
                        boolean z3 = ca7Var.J;
                        TLRPC.Message message = ca7Var.k;
                        if (z3) {
                            j = ca7.B0(message);
                        } else {
                            long j5 = message.peer_id.channel_id;
                            j = j5 != 0 ? -j5 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) pw7Var2.c.f(j);
                        if (sparseArray != null) {
                            ca7 ca7Var2 = (ca7) sparseArray.get(ca7Var.f1());
                            if (ca7Var2 != null && (ca7Var2.I || ca7Var2.J)) {
                                ca7Var2 = null;
                            }
                            if (ca7Var2 != null) {
                                sparseArray.put(ca7Var.f1(), ca7Var);
                                int indexOf = arrayList5.indexOf(ca7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, ca7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(ca7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, ca7Var);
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
                    pw7Var2.Z(false);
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
                ay7.a = null;
                zArr[0] = true;
                return;
            case 28:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str4 = (String) this.c;
                e S2 = LaunchActivity.S();
                m41 b0 = S2 != null ? m41.b0(S2) : m41.Y();
                TLRPC.Document document = starGift.getDocument();
                e41 q = document != null ? b0.q(document, str4) : b0.Q(R.raw.contact_check, 36, str4);
                q.u = true;
                q.j();
                return;
            default:
                ((c18) this.b).a0(((ggc) this.c).d);
                return;
        }
    }
}
