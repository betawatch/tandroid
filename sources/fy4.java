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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fy4 extends gv2 {
    public boolean P;
    public boolean Q;
    public final ci3 N = new ci3(new ey4(this));
    public final mg6 O = new mg6(this);
    public boolean R = true;

    public fy4() {
        final byte b = 1;
        ((pq) this.e.d).f("android:support:lifecycle", new yu2(this, b));
        final byte b2 = 0;
        o(new my2(this) { // from class: dy4
            public final /* synthetic */ fy4 b;

            {
                this.b = this;
            }

            @Override // my2
            public final void accept(Object obj) {
                byte b3 = b2;
                fy4 fy4Var = this.b;
                switch (b3) {
                    case 0:
                        fy4Var.N.L0();
                        break;
                    default:
                        fy4Var.N.L0();
                        break;
                }
            }
        });
        this.I.add(new my2(this) { // from class: dy4
            public final /* synthetic */ fy4 b;

            {
                this.b = this;
            }

            @Override // my2
            public final void accept(Object obj) {
                byte b3 = b;
                fy4 fy4Var = this.b;
                switch (b3) {
                    case 0:
                        fy4Var.N.L0();
                        break;
                    default:
                        fy4Var.N.L0();
                        break;
                }
            }
        });
        zu2 zu2Var = new zu2(this, b);
        o13 o13Var = this.b;
        o13Var.getClass();
        if (((gv2) o13Var.c) != null) {
            zu2Var.a();
        }
        ((CopyOnWriteArraySet) o13Var.b).add(zu2Var);
    }

    public static boolean u(fz4 fz4Var) {
        boolean z = false;
        for (cy4 cy4Var : fz4Var.c.A()) {
            if (cy4Var != null) {
                ey4 ey4Var = cy4Var.O;
                if ((ey4Var == null ? null : ey4Var.e) != null) {
                    z |= u(cy4Var.l());
                }
                if (cy4Var.h0.b.compareTo(bg6.d) >= 0) {
                    mg6 mg6Var = cy4Var.h0;
                    mg6Var.d("setCurrentState");
                    mg6Var.f(bg6.c);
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
            new at4(this, f()).X(str3, printWriter);
        }
        ((ey4) this.N.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // gv2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.L0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // gv2, fv2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(ag6.ON_CREATE);
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.H = false;
        gz4Var.I = false;
        gz4Var.O.g = false;
        gz4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        gy4 gy4Var = (gy4) ((ey4) this.N.a).d.f.onCreateView(null, str, context, attributeSet);
        return gy4Var == null ? super.onCreateView(str, context, attributeSet) : gy4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ey4) this.N.a).d.l();
        this.O.e(ag6.ON_DESTROY);
    }

    @Override // gv2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ey4) this.N.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((ey4) this.N.a).d.u(5);
        this.O.e(ag6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(ag6.ON_RESUME);
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.H = false;
        gz4Var.I = false;
        gz4Var.O.g = false;
        gz4Var.u(7);
    }

    @Override // gv2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.L0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ci3 ci3Var = this.N;
        ci3Var.L0();
        super.onResume();
        this.Q = true;
        ((ey4) ci3Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ci3 ci3Var = this.N;
        ci3Var.L0();
        ey4 ey4Var = (ey4) ci3Var.a;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            gz4 gz4Var = ey4Var.d;
            gz4Var.H = false;
            gz4Var.I = false;
            gz4Var.O.g = false;
            gz4Var.u(4);
        }
        ey4Var.d.A(true);
        this.O.e(ag6.ON_START);
        gz4 gz4Var2 = ey4Var.d;
        gz4Var2.H = false;
        gz4Var2.I = false;
        gz4Var2.O.g = false;
        gz4Var2.u(5);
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
        gz4 gz4Var = ((ey4) this.N.a).d;
        gz4Var.I = true;
        gz4Var.O.g = true;
        gz4Var.u(4);
        this.O.e(ag6.ON_STOP);
    }

    public final gz4 s() {
        return ((ey4) this.N.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        gy4 gy4Var = (gy4) ((ey4) this.N.a).d.f.onCreateView(view, str, context, attributeSet);
        return gy4Var == null ? super.onCreateView(view, str, context, attributeSet) : gy4Var;
    }
}
