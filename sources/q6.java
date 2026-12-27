// default package

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q6 implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.d;
                if (actionBarLayout.e == this) {
                    actionBarLayout.e = null;
                    ((e) this.c).onTransitionAnimationStart(true, false);
                    actionBarLayout.g0(true, true, this.b);
                    break;
                }
                break;
            case 1:
                xe2 xe2Var = (xe2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jh3 jh3Var = (jh3) obj;
                    xe2Var.S(jh3Var.a, jh3Var, this.b);
                }
                arrayList.clear();
                xe2Var.u.remove(arrayList);
                break;
            default:
                try {
                    ((by7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((by7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            by7 by7Var = (by7) this.d;
                            by7Var.c.E(new tx7(by7Var, inputStream, accept));
                        } catch (IOException e) {
                            by7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((by7) this.d).a.isClosed());
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public q6(by7 by7Var) {
        this.a = (byte) 2;
        this.d = by7Var;
        this.b = false;
    }
}
