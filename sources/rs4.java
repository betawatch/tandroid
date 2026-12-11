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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rs4 extends os2 {
    public boolean M;
    public boolean N;
    public final no6 K = new no6(new qs4(this));
    public final b96 L = new b96(this);
    public boolean O = true;

    public rs4() {
        final byte b = 1;
        ((np) this.e.d).f("android:support:lifecycle", new gs2(this, b));
        final byte b2 = 0;
        o(new tv2(this) { // from class: ps4
            public final /* synthetic */ rs4 b;

            {
                this.b = this;
            }

            @Override // tv2
            public final void accept(Object obj) {
                byte b3 = b2;
                rs4 rs4Var = this.b;
                switch (b3) {
                    case 0:
                        rs4Var.K.Q0();
                        break;
                    default:
                        rs4Var.K.Q0();
                        break;
                }
            }
        });
        this.F.add(new tv2(this) { // from class: ps4
            public final /* synthetic */ rs4 b;

            {
                this.b = this;
            }

            @Override // tv2
            public final void accept(Object obj) {
                byte b3 = b;
                rs4 rs4Var = this.b;
                switch (b3) {
                    case 0:
                        rs4Var.K.Q0();
                        break;
                    default:
                        rs4Var.K.Q0();
                        break;
                }
            }
        });
        hs2 hs2Var = new hs2(this, b);
        wy2 wy2Var = this.b;
        wy2Var.getClass();
        if (((os2) wy2Var.c) != null) {
            hs2Var.a();
        }
        ((CopyOnWriteArraySet) wy2Var.b).add(hs2Var);
    }

    public static boolean v(st4 st4Var) {
        boolean z = false;
        for (os4 os4Var : st4Var.c.D()) {
            if (os4Var != null) {
                qs4 qs4Var = os4Var.L;
                if ((qs4Var == null ? null : qs4Var.e) != null) {
                    z |= v(os4Var.l());
                }
                if (os4Var.e0.b.compareTo(q86.d) >= 0) {
                    b96 b96Var = os4Var.e0;
                    b96Var.d("setCurrentState");
                    b96Var.f(q86.c);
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
            new bq4(this, f()).f(str3, printWriter);
        }
        ((qs4) this.K.a).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // os2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.Q0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // os2, ns2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(p86.ON_CREATE);
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ss4 ss4Var = (ss4) ((qs4) this.K.a).d.f.onCreateView(null, str, context, attributeSet);
        return ss4Var == null ? super.onCreateView(str, context, attributeSet) : ss4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((qs4) this.K.a).d.l();
        this.L.e(p86.ON_DESTROY);
    }

    @Override // os2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((qs4) this.K.a).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((qs4) this.K.a).d.u(5);
        this.L.e(p86.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(p86.ON_RESUME);
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(7);
    }

    @Override // os2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.Q0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        no6 no6Var = this.K;
        no6Var.Q0();
        super.onResume();
        this.N = true;
        ((qs4) no6Var.a).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        no6 no6Var = this.K;
        no6Var.Q0();
        qs4 qs4Var = (qs4) no6Var.a;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            tt4 tt4Var = qs4Var.d;
            tt4Var.H = false;
            tt4Var.I = false;
            tt4Var.O.g = false;
            tt4Var.u(4);
        }
        qs4Var.d.A(true);
        this.L.e(p86.ON_START);
        tt4 tt4Var2 = qs4Var.d;
        tt4Var2.H = false;
        tt4Var2.I = false;
        tt4Var2.O.g = false;
        tt4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.Q0();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(s())) {
        }
        tt4 tt4Var = ((qs4) this.K.a).d;
        tt4Var.I = true;
        tt4Var.O.g = true;
        tt4Var.u(4);
        this.L.e(p86.ON_STOP);
    }

    public final tt4 s() {
        return ((qs4) this.K.a).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ss4 ss4Var = (ss4) ((qs4) this.K.a).d.f.onCreateView(view, str, context, attributeSet);
        return ss4Var == null ? super.onCreateView(view, str, context, attributeSet) : ss4Var;
    }
}
