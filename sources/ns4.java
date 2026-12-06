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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ns4 extends ks2 {
    public boolean M;
    public boolean N;
    public final v35 K = new v35(new ms4(this), 29);
    public final w76 L = new w76(this);
    public boolean O = true;

    public ns4() {
        final byte b = 1;
        ((gp) this.e.d).f("android:support:lifecycle", new cs2(this, b));
        final byte b2 = 0;
        o(new pv2(this) { // from class: ls4
            public final /* synthetic */ ns4 b;

            {
                this.b = this;
            }

            @Override // pv2
            public final void accept(Object obj) {
                byte b3 = b2;
                ns4 ns4Var = this.b;
                switch (b3) {
                    case 0:
                        ns4Var.K.O0();
                        break;
                    default:
                        ns4Var.K.O0();
                        break;
                }
            }
        });
        this.F.add(new pv2(this) { // from class: ls4
            public final /* synthetic */ ns4 b;

            {
                this.b = this;
            }

            @Override // pv2
            public final void accept(Object obj) {
                byte b3 = b;
                ns4 ns4Var = this.b;
                switch (b3) {
                    case 0:
                        ns4Var.K.O0();
                        break;
                    default:
                        ns4Var.K.O0();
                        break;
                }
            }
        });
        ds2 ds2Var = new ds2(this, b);
        uy2 uy2Var = this.b;
        uy2Var.getClass();
        if (((ks2) uy2Var.c) != null) {
            ds2Var.a();
        }
        ((CopyOnWriteArraySet) uy2Var.b).add(ds2Var);
    }

    public static boolean v(pt4 pt4Var) {
        boolean z = false;
        for (ks4 ks4Var : pt4Var.c.t()) {
            if (ks4Var != null) {
                ms4 ms4Var = ks4Var.L;
                if ((ms4Var == null ? null : ms4Var.e) != null) {
                    z |= v(ks4Var.l());
                }
                if (ks4Var.e0.b.compareTo(l76.d) >= 0) {
                    w76 w76Var = ks4Var.e0;
                    w76Var.d("setCurrentState");
                    w76Var.f(l76.c);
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
            new xp4(this, f()).f(str3, printWriter);
        }
        ((ms4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ks2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.O0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // ks2, js2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(k76.ON_CREATE);
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        os4 os4Var = (os4) ((ms4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return os4Var == null ? super.onCreateView(str, context, attributeSet) : os4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ms4) this.K.b).d.l();
        this.L.e(k76.ON_DESTROY);
    }

    @Override // ks2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ms4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ms4) this.K.b).d.u(5);
        this.L.e(k76.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(k76.ON_RESUME);
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(7);
    }

    @Override // ks2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.O0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        v35 v35Var = this.K;
        v35Var.O0();
        super.onResume();
        this.N = true;
        ((ms4) v35Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        v35 v35Var = this.K;
        v35Var.O0();
        ms4 ms4Var = (ms4) v35Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            qt4 qt4Var = ms4Var.d;
            qt4Var.H = false;
            qt4Var.I = false;
            qt4Var.O.g = false;
            qt4Var.u(4);
        }
        ms4Var.d.A(true);
        this.L.e(k76.ON_START);
        qt4 qt4Var2 = ms4Var.d;
        qt4Var2.H = false;
        qt4Var2.I = false;
        qt4Var2.O.g = false;
        qt4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.O0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(t())) {
        }
        qt4 qt4Var = ((ms4) this.K.b).d;
        qt4Var.I = true;
        qt4Var.O.g = true;
        qt4Var.u(4);
        this.L.e(k76.ON_STOP);
    }

    public final qt4 t() {
        return ((ms4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        os4 os4Var = (os4) ((ms4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return os4Var == null ? super.onCreateView(view, str, context, attributeSet) : os4Var;
    }
}
