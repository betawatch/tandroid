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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ay4 extends zu2 {
    public boolean P;
    public boolean Q;
    public final yo4 N = new yo4((Object) new zx4(this), (byte) 2);
    public final fg6 O = new fg6(this);
    public boolean R = true;

    public ay4() {
        final byte b = 1;
        ((nq) this.e.d).f("android:support:lifecycle", new ru2(this, b));
        final byte b2 = 0;
        o(new fy2(this) { // from class: yx4
            public final /* synthetic */ ay4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b3 = b2;
                ay4 ay4Var = this.b;
                switch (b3) {
                    case 0:
                        ay4Var.N.K();
                        break;
                    default:
                        ay4Var.N.K();
                        break;
                }
            }
        });
        this.I.add(new fy2(this) { // from class: yx4
            public final /* synthetic */ ay4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b3 = b;
                ay4 ay4Var = this.b;
                switch (b3) {
                    case 0:
                        ay4Var.N.K();
                        break;
                    default:
                        ay4Var.N.K();
                        break;
                }
            }
        });
        su2 su2Var = new su2(this, b);
        h13 h13Var = this.b;
        h13Var.getClass();
        if (((zu2) h13Var.c) != null) {
            su2Var.a();
        }
        ((CopyOnWriteArraySet) h13Var.b).add(su2Var);
    }

    public static boolean u(az4 az4Var) {
        boolean z = false;
        for (xx4 xx4Var : az4Var.c.t()) {
            if (xx4Var != null) {
                zx4 zx4Var = xx4Var.O;
                if ((zx4Var == null ? null : zx4Var.e) != null) {
                    z |= u(xx4Var.l());
                }
                if (xx4Var.h0.b.compareTo(uf6.d) >= 0) {
                    fg6 fg6Var = xx4Var.h0;
                    fg6Var.d("setCurrentState");
                    fg6Var.f(uf6.c);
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
            new ts4(this, f()).R(str3, printWriter);
        }
        ((zx4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // zu2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.K();
        super.onActivityResult(i, i2, intent);
    }

    @Override // zu2, yu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(tf6.ON_CREATE);
        bz4 bz4Var = ((zx4) this.N.b).d;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        by4 by4Var = (by4) ((zx4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return by4Var == null ? super.onCreateView(str, context, attributeSet) : by4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((zx4) this.N.b).d.l();
        this.O.e(tf6.ON_DESTROY);
    }

    @Override // zu2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((zx4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((zx4) this.N.b).d.u(5);
        this.O.e(tf6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(tf6.ON_RESUME);
        bz4 bz4Var = ((zx4) this.N.b).d;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(7);
    }

    @Override // zu2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.K();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        yo4 yo4Var = this.N;
        yo4Var.K();
        super.onResume();
        this.Q = true;
        ((zx4) yo4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        yo4 yo4Var = this.N;
        yo4Var.K();
        zx4 zx4Var = (zx4) yo4Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            bz4 bz4Var = zx4Var.d;
            bz4Var.H = false;
            bz4Var.I = false;
            bz4Var.O.g = false;
            bz4Var.u(4);
        }
        zx4Var.d.A(true);
        this.O.e(tf6.ON_START);
        bz4 bz4Var2 = zx4Var.d;
        bz4Var2.H = false;
        bz4Var2.I = false;
        bz4Var2.O.g = false;
        bz4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.K();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(t())) {
        }
        bz4 bz4Var = ((zx4) this.N.b).d;
        bz4Var.I = true;
        bz4Var.O.g = true;
        bz4Var.u(4);
        this.O.e(tf6.ON_STOP);
    }

    public final bz4 t() {
        return ((zx4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        by4 by4Var = (by4) ((zx4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return by4Var == null ? super.onCreateView(view, str, context, attributeSet) : by4Var;
    }
}
