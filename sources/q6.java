// default package

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                    actionBarLayout.f0(true, true, this.b);
                    break;
                }
                break;
            case 1:
                bd2 bd2Var = (bd2) this.d;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pe3 pe3Var = (pe3) obj;
                    bd2Var.S(pe3Var.a, pe3Var, this.b);
                }
                arrayList.clear();
                bd2Var.u.remove(arrayList);
                break;
            default:
                try {
                    ((gs7) this.d).a.bind(new InetSocketAddress(61578));
                    this.b = true;
                    do {
                        try {
                            Socket accept = ((gs7) this.d).a.accept();
                            accept.setSoTimeout(5000);
                            InputStream inputStream = accept.getInputStream();
                            gs7 gs7Var = (gs7) this.d;
                            gs7Var.c.s(new yr7(gs7Var, inputStream, accept));
                        } catch (IOException e) {
                            gs7.d.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                        }
                    } while (!((gs7) this.d).a.isClosed());
                } catch (IOException e2) {
                    this.c = e2;
                    return;
                }
        }
    }

    public q6(gs7 gs7Var) {
        this.a = (byte) 2;
        this.d = gs7Var;
        this.b = false;
    }
}
