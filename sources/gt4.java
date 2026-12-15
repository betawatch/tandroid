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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gt4 extends at2 {
    public boolean M;
    public boolean N;
    public final v64 K = new v64(new ft4(this));
    public final z96 L = new z96(this);
    public boolean O = true;

    public gt4() {
        final byte b = 1;
        ((op) this.e.d).f("android:support:lifecycle", new ss2(this, b));
        final byte b2 = 0;
        o(new fw2(this) { // from class: et4
            public final /* synthetic */ gt4 b;

            {
                this.b = this;
            }

            @Override // fw2
            public final void accept(Object obj) {
                byte b3 = b2;
                gt4 gt4Var = this.b;
                switch (b3) {
                    case 0:
                        gt4Var.K.m0();
                        break;
                    default:
                        gt4Var.K.m0();
                        break;
                }
            }
        });
        this.F.add(new fw2(this) { // from class: et4
            public final /* synthetic */ gt4 b;

            {
                this.b = this;
            }

            @Override // fw2
            public final void accept(Object obj) {
                byte b3 = b;
                gt4 gt4Var = this.b;
                switch (b3) {
                    case 0:
                        gt4Var.K.m0();
                        break;
                    default:
                        gt4Var.K.m0();
                        break;
                }
            }
        });
        ts2 ts2Var = new ts2(this, b);
        jz2 jz2Var = this.b;
        jz2Var.getClass();
        if (((at2) jz2Var.c) != null) {
            ts2Var.a();
        }
        ((CopyOnWriteArraySet) jz2Var.b).add(ts2Var);
    }

    public static boolean u(hu4 hu4Var) {
        boolean z = false;
        for (dt4 dt4Var : hu4Var.c.D()) {
            if (dt4Var != null) {
                ft4 ft4Var = dt4Var.L;
                if ((ft4Var == null ? null : ft4Var.e) != null) {
                    z |= u(dt4Var.l());
                }
                if (dt4Var.e0.b.compareTo(o96.d) >= 0) {
                    z96 z96Var = dt4Var.e0;
                    z96Var.d("setCurrentState");
                    z96Var.f(o96.c);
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
            new qq4(this, f()).n(str3, printWriter);
        }
        ((ft4) this.K.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // at2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.m0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // at2, zs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(n96.ON_CREATE);
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ht4 ht4Var = (ht4) ((ft4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        return ht4Var == null ? super.onCreateView(str, context, attributeSet) : ht4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ft4) this.K.a).d.l();
        this.L.e(n96.ON_DESTROY);
    }

    @Override // at2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ft4) this.K.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ft4) this.K.a).d.u(5);
        this.L.e(n96.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(n96.ON_RESUME);
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.H = false;
        iu4Var.I = false;
        iu4Var.O.g = false;
        iu4Var.u(7);
    }

    @Override // at2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.m0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        v64 v64Var = this.K;
        v64Var.m0();
        super.onResume();
        this.N = true;
        ((ft4) v64Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        v64 v64Var = this.K;
        v64Var.m0();
        ft4 ft4Var = (ft4) v64Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            iu4 iu4Var = ft4Var.d;
            iu4Var.H = false;
            iu4Var.I = false;
            iu4Var.O.g = false;
            iu4Var.u(4);
        }
        ft4Var.d.A(true);
        this.L.e(n96.ON_START);
        iu4 iu4Var2 = ft4Var.d;
        iu4Var2.H = false;
        iu4Var2.I = false;
        iu4Var2.O.g = false;
        iu4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.m0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (u(t())) {
        }
        iu4 iu4Var = ((ft4) this.K.a).d;
        iu4Var.I = true;
        iu4Var.O.g = true;
        iu4Var.u(4);
        this.L.e(n96.ON_STOP);
    }

    public final iu4 t() {
        return ((ft4) this.K.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ht4 ht4Var = (ht4) ((ft4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return ht4Var == null ? super.onCreateView(view, str, context, attributeSet) : ht4Var;
    }
}
