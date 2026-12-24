// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j03 b;

    public /* synthetic */ oz2(j03 j03Var, byte b) {
        this.a = b;
        this.b = j03Var;
    }

    private final void a() {
        j03 j03Var = this.b;
        if (j03Var.i0.isEmpty() && !j03Var.h) {
            j03Var.A(0L, true);
            return;
        }
        synchronized (j03Var.c) {
            j03Var.b = false;
        }
    }

    private final void b() {
        j03 j03Var = this.b;
        synchronized (j03Var.c) {
            j03Var.b = false;
        }
        j03Var.getNotificationCenter().k(j38.N, new Object[0]);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        byte b = 0;
        switch (this.a) {
            case 0:
                j03 j03Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                TLRPC.User f = hwc.h(i2).f();
                                if (f != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == j03Var.currentAccount) {
                                            j03Var.a = account;
                                        }
                                    }
                                }
                                i2++;
                            } else {
                                try {
                                    accountManager.removeAccount(accountsByType[i], null, null);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (j03Var.getUserConfig().o()) {
                    synchronized (j03Var.c) {
                        if (!j03Var.b) {
                            j03Var.b = true;
                            Utilities.d.b(new oz2(j03Var, (byte) 5));
                        }
                    }
                    if (j03Var.a == null) {
                        try {
                            Account account2 = new Account("" + j03Var.getUserConfig().e(), "org.telegram.messenger");
                            j03Var.a = account2;
                            accountManager.addAccountExplicitly(account2, "", null);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                j03 j03Var2 = this.b;
                if (g41.a) {
                    tk4.b("force import contacts");
                }
                j03Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                j03 j03Var3 = this.b;
                if (j03Var3.e()) {
                    if (g41.a) {
                        tk4.b("detected contacts change");
                    }
                    j03Var3.F(j03.q(j03Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                j03 j03Var4 = this.b;
                j03Var4.s = false;
                j03Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                j03 j03Var5 = this.b;
                try {
                    if (j03.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new h03(j03Var5));
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                et7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new fs7(messagesStorage, z, b));
                return;
            default:
                j03 j03Var6 = this.b;
                j03Var6.n = true;
                j03Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
