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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hy4 extends iv2 {
    public boolean P;
    public boolean Q;
    public final ei3 N = new ei3(new gy4(this));
    public final pg6 O = new pg6(this);
    public boolean R = true;

    public hy4() {
        final byte b = 1;
        ((pq) this.e.d).f("android:support:lifecycle", new av2(this, b));
        final byte b2 = 0;
        o(new oy2(this) { // from class: fy4
            public final /* synthetic */ hy4 b;

            {
                this.b = this;
            }

            @Override // oy2
            public final void accept(Object obj) {
                byte b3 = b2;
                hy4 hy4Var = this.b;
                switch (b3) {
                    case 0:
                        hy4Var.N.L0();
                        break;
                    default:
                        hy4Var.N.L0();
                        break;
                }
            }
        });
        this.I.add(new oy2(this) { // from class: fy4
            public final /* synthetic */ hy4 b;

            {
                this.b = this;
            }

            @Override // oy2
            public final void accept(Object obj) {
                byte b3 = b;
                hy4 hy4Var = this.b;
                switch (b3) {
                    case 0:
                        hy4Var.N.L0();
                        break;
                    default:
                        hy4Var.N.L0();
                        break;
                }
            }
        });
        bv2 bv2Var = new bv2(this, b);
        q13 q13Var = this.b;
        q13Var.getClass();
        if (((iv2) q13Var.c) != null) {
            bv2Var.a();
        }
        ((CopyOnWriteArraySet) q13Var.b).add(bv2Var);
    }

    public static boolean u(hz4 hz4Var) {
        boolean z = false;
        for (ey4 ey4Var : hz4Var.c.A()) {
            if (ey4Var != null) {
                gy4 gy4Var = ey4Var.O;
                if ((gy4Var == null ? null : gy4Var.e) != null) {
                    z |= u(ey4Var.l());
                }
                if (ey4Var.h0.b.compareTo(eg6.d) >= 0) {
                    pg6 pg6Var = ey4Var.h0;
                    pg6Var.d("setCurrentState");
                    pg6Var.f(eg6.c);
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
            new ct4(this, f()).X(str3, printWriter);
        }
        ((gy4) this.N.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // iv2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.L0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // iv2, hv2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(dg6.ON_CREATE);
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        iy4 iy4Var = (iy4) ((gy4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        return iy4Var == null ? super.onCreateView(str, context, attributeSet) : iy4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((gy4) this.N.a).d.l();
        this.O.e(dg6.ON_DESTROY);
    }

    @Override // iv2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gy4) this.N.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((gy4) this.N.a).d.u(5);
        this.O.e(dg6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(dg6.ON_RESUME);
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(7);
    }

    @Override // iv2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.L0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ei3 ei3Var = this.N;
        ei3Var.L0();
        super.onResume();
        this.Q = true;
        ((gy4) ei3Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ei3 ei3Var = this.N;
        ei3Var.L0();
        gy4 gy4Var = (gy4) ei3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            iz4 iz4Var = gy4Var.d;
            iz4Var.H = false;
            iz4Var.I = false;
            iz4Var.O.g = false;
            iz4Var.u(4);
        }
        gy4Var.d.A(true);
        this.O.e(dg6.ON_START);
        iz4 iz4Var2 = gy4Var.d;
        iz4Var2.H = false;
        iz4Var2.I = false;
        iz4Var2.O.g = false;
        iz4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.L0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(s())) {
        }
        iz4 iz4Var = ((gy4) this.N.a).d;
        iz4Var.I = true;
        iz4Var.O.g = true;
        iz4Var.u(4);
        this.O.e(dg6.ON_STOP);
    }

    public final iz4 s() {
        return ((gy4) this.N.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        iy4 iy4Var = (iy4) ((gy4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return iy4Var == null ? super.onCreateView(view, str, context, attributeSet) : iy4Var;
    }
}
