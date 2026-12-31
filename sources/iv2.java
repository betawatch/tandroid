// default package

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class iv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ iv2(uv2 uv2Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = uv2Var;
        this.c = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a3, code lost:
    
        if (r12 != null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a5, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01a8, code lost:
    
        qe4.b("performWriteContactsToPhoneBookInternal " + (java.lang.System.currentTimeMillis() - r17));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01bf, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018e, code lost:
    
        if (r12 != null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Cursor cursor;
        long j;
        int i = 0;
        switch (this.a) {
            case 0:
                uv2 uv2Var = this.b;
                ArrayList arrayList = this.c;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        Account account = uv2Var.a;
                        if (!uv2.w() || account == null) {
                            return;
                        }
                        if (!(a.b.checkSelfPermission("android.permission.WRITE_CONTACTS") == 0)) {
                            return;
                        }
                        SharedPreferences sharedPreferences = gg7.w1(uv2Var.currentAccount).d4;
                        boolean z = sharedPreferences.getBoolean("contacts_updated_v7", false);
                        boolean z2 = !z;
                        if (!z) {
                            sharedPreferences.edit().putBoolean("contacts_updated_v7", true).commit();
                        }
                        ContentResolver contentResolver = a.b.getContentResolver();
                        Cursor query = contentResolver.query(ContactsContract.RawContacts.CONTENT_URI, new String[]{"_id", "sync2", "account_name"}, "account_type=?", new String[]{account.type}, "deleted ASC");
                        try {
                            try {
                                bm6 bm6Var = new bm6();
                                if (query == null) {
                                    j = currentTimeMillis;
                                    cursor = query;
                                    break;
                                } else {
                                    bm6 bm6Var2 = new bm6();
                                    ArrayList arrayList2 = new ArrayList();
                                    while (query.moveToNext()) {
                                        long j2 = query.getLong(i);
                                        j = currentTimeMillis;
                                        try {
                                            long j3 = query.getLong(1);
                                            if (j3 != 0) {
                                                if (account.name.equals(query.getString(2))) {
                                                    if (!z || bm6Var2.h(j3) >= 0) {
                                                        arrayList2.add(Long.valueOf(j2));
                                                    } else {
                                                        bm6Var2.k(j3, Long.valueOf(j2));
                                                    }
                                                }
                                                bm6Var.k(j3, Long.valueOf(j2));
                                            }
                                            currentTimeMillis = j;
                                            i = 0;
                                        } catch (Exception e) {
                                            e = e;
                                            cursor = query;
                                            try {
                                                qe4.g(e, true);
                                                break;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    j = currentTimeMillis;
                                    query.close();
                                    try {
                                        qe4.b("performWriteContactsToPhoneBookInternal contacts array " + arrayList.size() + " " + z2 + " bookContactsSize=" + bm6Var.m() + " toDelete=" + arrayList2.size() + " currentAccount=" + uv2Var.currentAccount);
                                        if (!arrayList2.isEmpty()) {
                                            uv2Var.k(contentResolver, account, arrayList2, bm6Var2, bm6Var);
                                        }
                                        ArrayList arrayList3 = null;
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            jub jubVar = (jub) arrayList.get(i2);
                                            if (!z || bm6Var.h(jubVar.user_id) < 0) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                uv2Var.b(arrayList3, uv2Var.getMessagesController().b2(Long.valueOf(jubVar.user_id)));
                                                if (arrayList3.size() > 450) {
                                                    contentResolver.applyBatch("com.android.contacts", arrayList3);
                                                    arrayList3.clear();
                                                }
                                            }
                                        }
                                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                                            contentResolver.applyBatch("com.android.contacts", arrayList3);
                                            arrayList3.clear();
                                        }
                                        cursor = null;
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor = null;
                                        qe4.g(e, true);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = query;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            j = currentTimeMillis;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        j = currentTimeMillis;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
                break;
            case 1:
                uv2 uv2Var2 = this.b;
                ArrayList arrayList4 = this.c;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    uv2Var2.j(((s8d) obj).id);
                }
                return;
            default:
                this.b.i(this.c, false);
                return;
        }
    }
}
