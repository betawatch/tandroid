// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a03 b;

    public /* synthetic */ fz2(a03 a03Var, byte b) {
        this.a = b;
        this.b = a03Var;
    }

    private final void a() {
        a03 a03Var = this.b;
        if (a03Var.i0.isEmpty() && !a03Var.h) {
            a03Var.A(0L, true);
            return;
        }
        synchronized (a03Var.c) {
            a03Var.b = false;
        }
    }

    private final void b() {
        a03 a03Var = this.b;
        synchronized (a03Var.c) {
            a03Var.b = false;
        }
        a03Var.getNotificationCenter().k(q28.N, new Object[0]);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        byte b = 0;
        switch (this.a) {
            case 0:
                a03 a03Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                TLRPC.User f = aee.h(i2).f();
                                if (f != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == a03Var.currentAccount) {
                                            a03Var.a = account;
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
                if (a03Var.getUserConfig().o()) {
                    synchronized (a03Var.c) {
                        if (!a03Var.b) {
                            a03Var.b = true;
                            Utilities.d.b(new fz2(a03Var, (byte) 5));
                        }
                    }
                    if (a03Var.a == null) {
                        try {
                            Account account2 = new Account("" + a03Var.getUserConfig().e(), "org.telegram.messenger");
                            a03Var.a = account2;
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
                a03 a03Var2 = this.b;
                if (z31.a) {
                    lk4.b("force import contacts");
                }
                a03Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                a03 a03Var3 = this.b;
                if (a03Var3.e()) {
                    if (z31.a) {
                        lk4.b("detected contacts change");
                    }
                    a03Var3.F(a03.q(a03Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                a03 a03Var4 = this.b;
                a03Var4.s = false;
                a03Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                a03 a03Var5 = this.b;
                try {
                    if (a03.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new yz2(a03Var5));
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
                ms7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new lr7(messagesStorage, z, b));
                return;
            default:
                a03 a03Var6 = this.b;
                a03Var6.n = true;
                a03Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
