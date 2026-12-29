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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class du4 extends ms2 {
    public boolean P;
    public boolean Q;
    public final be3 N = new be3((Object) new cu4(this), (byte) 7);
    public final ja6 O = new ja6(this);
    public boolean R = true;

    public du4() {
        final byte b = 1;
        ((aq) this.e.d).f("android:support:lifecycle", new es2(this, b));
        final byte b2 = 0;
        o(new pv2(this) { // from class: bu4
            public final /* synthetic */ du4 b;

            {
                this.b = this;
            }

            @Override // pv2
            public final void accept(Object obj) {
                byte b3 = b2;
                du4 du4Var = this.b;
                switch (b3) {
                    case 0:
                        du4Var.N.A();
                        break;
                    default:
                        du4Var.N.A();
                        break;
                }
            }
        });
        this.I.add(new pv2(this) { // from class: bu4
            public final /* synthetic */ du4 b;

            {
                this.b = this;
            }

            @Override // pv2
            public final void accept(Object obj) {
                byte b3 = b;
                du4 du4Var = this.b;
                switch (b3) {
                    case 0:
                        du4Var.N.A();
                        break;
                    default:
                        du4Var.N.A();
                        break;
                }
            }
        });
        fs2 fs2Var = new fs2(this, b);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((ms2) py2Var.c) != null) {
            fs2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(fs2Var);
    }

    public static boolean u(cv4 cv4Var) {
        boolean z = false;
        for (au4 au4Var : cv4Var.c.s()) {
            if (au4Var != null) {
                cu4 cu4Var = au4Var.O;
                if ((cu4Var == null ? null : cu4Var.e) != null) {
                    z |= u(au4Var.l());
                }
                if (au4Var.h0.b.compareTo(y96.d) >= 0) {
                    ja6 ja6Var = au4Var.h0;
                    ja6Var.d("setCurrentState");
                    ja6Var.f(y96.c);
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
            new kf4(this, f()).H(str3, printWriter);
        }
        ((cu4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ms2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.A();
        super.onActivityResult(i, i2, intent);
    }

    @Override // ms2, ls2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(x96.ON_CREATE);
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        eu4 eu4Var = (eu4) ((cu4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return eu4Var == null ? super.onCreateView(str, context, attributeSet) : eu4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((cu4) this.N.b).d.l();
        this.O.e(x96.ON_DESTROY);
    }

    @Override // ms2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cu4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((cu4) this.N.b).d.u(5);
        this.O.e(x96.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(x96.ON_RESUME);
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(7);
    }

    @Override // ms2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.A();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        be3 be3Var = this.N;
        be3Var.A();
        super.onResume();
        this.Q = true;
        ((cu4) be3Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        be3 be3Var = this.N;
        be3Var.A();
        cu4 cu4Var = (cu4) be3Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            dv4 dv4Var = cu4Var.d;
            dv4Var.H = false;
            dv4Var.I = false;
            dv4Var.O.g = false;
            dv4Var.u(4);
        }
        cu4Var.d.A(true);
        this.O.e(x96.ON_START);
        dv4 dv4Var2 = cu4Var.d;
        dv4Var2.H = false;
        dv4Var2.I = false;
        dv4Var2.O.g = false;
        dv4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.A();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(s())) {
        }
        dv4 dv4Var = ((cu4) this.N.b).d;
        dv4Var.I = true;
        dv4Var.O.g = true;
        dv4Var.u(4);
        this.O.e(x96.ON_STOP);
    }

    public final dv4 s() {
        return ((cu4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        eu4 eu4Var = (eu4) ((cu4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return eu4Var == null ? super.onCreateView(view, str, context, attributeSet) : eu4Var;
    }
}
