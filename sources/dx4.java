// default package

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class dx4 extends fu2 {
    public boolean P;
    public boolean Q;
    public final ah3 N = new ah3(new cx4(this));
    public final gf6 O = new gf6(this);
    public boolean R = true;

    public dx4() {
        final byte b = 1;
        ((pp) this.e.d).f("android:support:lifecycle", new xt2(this, b));
        final byte b2 = 0;
        o(new lx2(this) { // from class: bx4
            public final /* synthetic */ dx4 b;

            {
                this.b = this;
            }

            @Override // lx2
            public final void accept(Object obj) {
                byte b3 = b2;
                dx4 dx4Var = this.b;
                switch (b3) {
                    case 0:
                        dx4Var.N.F0();
                        break;
                    default:
                        dx4Var.N.F0();
                        break;
                }
            }
        });
        this.I.add(new lx2(this) { // from class: bx4
            public final /* synthetic */ dx4 b;

            {
                this.b = this;
            }

            @Override // lx2
            public final void accept(Object obj) {
                byte b3 = b;
                dx4 dx4Var = this.b;
                switch (b3) {
                    case 0:
                        dx4Var.N.F0();
                        break;
                    default:
                        dx4Var.N.F0();
                        break;
                }
            }
        });
        yt2 yt2Var = new yt2(this, b);
        o03 o03Var = this.b;
        o03Var.getClass();
        if (((fu2) o03Var.c) != null) {
            yt2Var.a();
        }
        ((CopyOnWriteArraySet) o03Var.b).add(yt2Var);
    }

    public static boolean u(dy4 dy4Var) {
        boolean z = false;
        for (ax4 ax4Var : dy4Var.c.A()) {
            if (ax4Var != null) {
                cx4 cx4Var = ax4Var.O;
                if ((cx4Var == null ? null : cx4Var.e) != null) {
                    z |= u(ax4Var.l());
                }
                if (ax4Var.h0.b.compareTo(ve6.d) >= 0) {
                    gf6 gf6Var = ax4Var.h0;
                    gf6Var.d("setCurrentState");
                    gf6Var.f(ve6.c);
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r0.equals("--list-dumpables") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r0.equals("--dump-dumpable") != false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.P);
        printWriter.print(" mResumed=");
        printWriter.print(this.Q);
        printWriter.print(" mStopped=");
        printWriter.print(this.R);
        if (getApplication() != null) {
            new lu4(this, f()).K(str3, printWriter);
        }
        ((cx4) this.N.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // fu2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.F0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // fu2, eu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(ue6.ON_CREATE);
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ex4 ex4Var = (ex4) ((cx4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        return ex4Var == null ? super.onCreateView(str, context, attributeSet) : ex4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((cx4) this.N.a).d.l();
        this.O.e(ue6.ON_DESTROY);
    }

    @Override // fu2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cx4) this.N.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((cx4) this.N.a).d.u(5);
        this.O.e(ue6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(ue6.ON_RESUME);
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(7);
    }

    @Override // fu2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.F0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ah3 ah3Var = this.N;
        ah3Var.F0();
        super.onResume();
        this.Q = true;
        ((cx4) ah3Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ah3 ah3Var = this.N;
        ah3Var.F0();
        cx4 cx4Var = (cx4) ah3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            ey4 ey4Var = cx4Var.d;
            ey4Var.H = false;
            ey4Var.I = false;
            ey4Var.O.g = false;
            ey4Var.u(4);
        }
        cx4Var.d.A(true);
        this.O.e(ue6.ON_START);
        ey4 ey4Var2 = cx4Var.d;
        ey4Var2.H = false;
        ey4Var2.I = false;
        ey4Var2.O.g = false;
        ey4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.F0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(s())) {
        }
        ey4 ey4Var = ((cx4) this.N.a).d;
        ey4Var.I = true;
        ey4Var.O.g = true;
        ey4Var.u(4);
        this.O.e(ue6.ON_STOP);
    }

    public final ey4 s() {
        return ((cx4) this.N.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ex4 ex4Var = (ex4) ((cx4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return ex4Var == null ? super.onCreateView(view, str, context, attributeSet) : ex4Var;
    }
}
