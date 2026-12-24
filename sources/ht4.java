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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ht4 extends ys2 {
    public boolean M;
    public boolean N;
    public final zd3 K = new zd3(new gt4(this));
    public final oa6 L = new oa6(this);
    public boolean O = true;

    public ht4() {
        final byte b = 1;
        ((op) this.e.d).f("android:support:lifecycle", new qs2(this, b));
        final byte b2 = 0;
        o(new dw2(this) { // from class: ft4
            public final /* synthetic */ ht4 b;

            {
                this.b = this;
            }

            @Override // dw2
            public final void accept(Object obj) {
                byte b3 = b2;
                ht4 ht4Var = this.b;
                switch (b3) {
                    case 0:
                        ht4Var.K.C0();
                        break;
                    default:
                        ht4Var.K.C0();
                        break;
                }
            }
        });
        this.F.add(new dw2(this) { // from class: ft4
            public final /* synthetic */ ht4 b;

            {
                this.b = this;
            }

            @Override // dw2
            public final void accept(Object obj) {
                byte b3 = b;
                ht4 ht4Var = this.b;
                switch (b3) {
                    case 0:
                        ht4Var.K.C0();
                        break;
                    default:
                        ht4Var.K.C0();
                        break;
                }
            }
        });
        rs2 rs2Var = new rs2(this, b);
        gz2 gz2Var = this.b;
        gz2Var.getClass();
        if (((ys2) gz2Var.c) != null) {
            rs2Var.a();
        }
        ((CopyOnWriteArraySet) gz2Var.b).add(rs2Var);
    }

    public static boolean v(hu4 hu4Var) {
        boolean z = false;
        for (et4 et4Var : hu4Var.c.D()) {
            if (et4Var != null) {
                gt4 gt4Var = et4Var.L;
                if ((gt4Var == null ? null : gt4Var.e) != null) {
                    z |= v(et4Var.l());
                }
                if (et4Var.e0.b.compareTo(da6.d) >= 0) {
                    oa6 oa6Var = et4Var.e0;
                    oa6Var.d("setCurrentState");
                    oa6Var.f(da6.c);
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
        printWriter.print(this.M);
        printWriter.print(" mResumed=");
        printWriter.print(this.N);
        printWriter.print(" mStopped=");
        printWriter.print(this.O);
        if (getApplication() != null) {
            new fn4(this, f()).m(str3, printWriter);
        }
        ((gt4) this.K.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ys2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.C0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // ys2, xs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(ca6.ON_CREATE);
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        it4 it4Var = (it4) ((gt4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        return it4Var == null ? super.onCreateView(str, context, attributeSet) : it4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((gt4) this.K.a).d.l();
        this.L.e(ca6.ON_DESTROY);
    }

    @Override // ys2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gt4) this.K.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((gt4) this.K.a).d.u(5);
        this.L.e(ca6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(ca6.ON_RESUME);
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(7);
    }

    @Override // ys2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.C0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        zd3 zd3Var = this.K;
        zd3Var.C0();
        super.onResume();
        this.N = true;
        ((gt4) zd3Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        zd3 zd3Var = this.K;
        zd3Var.C0();
        gt4 gt4Var = (gt4) zd3Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            iu4 iu4Var = gt4Var.d;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
        }
        gt4Var.d.A(true);
        this.L.e(ca6.ON_START);
        iu4 iu4Var2 = gt4Var.d;
        iu4Var2.H = false;
        iu4Var2.I = false;
        iu4Var2.O.g = false;
        iu4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.C0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        iu4 iu4Var = ((gt4) this.K.a).d;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        this.L.e(ca6.ON_STOP);
    }

    public final iu4 u() {
        return ((gt4) this.K.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        it4 it4Var = (it4) ((gt4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return it4Var == null ? super.onCreateView(view, str, context, attributeSet) : it4Var;
    }
}
