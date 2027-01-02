// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class au2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu2 b;

    public /* synthetic */ au2(wu2 wu2Var, byte b) {
        this.a = b;
        this.b = wu2Var;
    }

    private final void a() {
        wu2 wu2Var = this.b;
        if (wu2Var.i0.isEmpty() && !wu2Var.h) {
            wu2Var.A(0L, true);
            return;
        }
        synchronized (wu2Var.c) {
            wu2Var.b = false;
        }
    }

    private final void b() {
        wu2 wu2Var = this.b;
        synchronized (wu2Var.c) {
            wu2Var.b = false;
        }
        wu2Var.getNotificationCenter().k(jq7.N, new Object[0]);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        byte b = 0;
        switch (this.a) {
            case 0:
                wu2 wu2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                w8d f = yhf.h(i2).f();
                                if (f != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == wu2Var.currentAccount) {
                                            wu2Var.a = account;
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
                if (wu2Var.getUserConfig().o()) {
                    synchronized (wu2Var.c) {
                        if (!wu2Var.b) {
                            wu2Var.b = true;
                            Utilities.d.b(new au2(wu2Var, (byte) 5));
                        }
                    }
                    if (wu2Var.a == null) {
                        try {
                            Account account2 = new Account("" + wu2Var.getUserConfig().e(), "org.telegram.messenger");
                            wu2Var.a = account2;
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
                wu2 wu2Var2 = this.b;
                if (i21.a) {
                    xc4.b("force import contacts");
                }
                wu2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                wu2 wu2Var3 = this.b;
                if (wu2Var3.e()) {
                    if (i21.a) {
                        xc4.b("detected contacts change");
                    }
                    wu2Var3.F(wu2.q(wu2Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                wu2 wu2Var4 = this.b;
                wu2Var4.s = false;
                wu2Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                wu2 wu2Var5 = this.b;
                try {
                    if (wu2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new uu2(wu2Var5));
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
                hg7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new hf7(messagesStorage, z, b));
                return;
            default:
                wu2 wu2Var6 = this.b;
                wu2Var6.n = true;
                wu2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
