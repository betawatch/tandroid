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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pr4 extends wq2 {
    public boolean P;
    public boolean Q;
    public final ej4 N = new ej4(new or4(this), 2);
    public final y66 O = new y66(this);
    public boolean R = true;

    public pr4() {
        final byte b = 1;
        ((cq) this.e.d).f("android:support:lifecycle", new oq2(this, b));
        final byte b2 = 0;
        o(new au2(this) { // from class: nr4
            public final /* synthetic */ pr4 b;

            {
                this.b = this;
            }

            @Override // au2
            public final void accept(Object obj) {
                byte b3 = b2;
                pr4 pr4Var = this.b;
                switch (b3) {
                    case 0:
                        pr4Var.N.V1();
                        break;
                    default:
                        pr4Var.N.V1();
                        break;
                }
            }
        });
        this.I.add(new au2(this) { // from class: nr4
            public final /* synthetic */ pr4 b;

            {
                this.b = this;
            }

            @Override // au2
            public final void accept(Object obj) {
                byte b3 = b;
                pr4 pr4Var = this.b;
                switch (b3) {
                    case 0:
                        pr4Var.N.V1();
                        break;
                    default:
                        pr4Var.N.V1();
                        break;
                }
            }
        });
        pq2 pq2Var = new pq2(this, b);
        ax2 ax2Var = this.b;
        ax2Var.getClass();
        if (((wq2) ax2Var.c) != null) {
            pq2Var.a();
        }
        ((CopyOnWriteArraySet) ax2Var.b).add(pq2Var);
    }

    public static boolean u(os4 os4Var) {
        boolean z = false;
        for (mr4 mr4Var : os4Var.c.y()) {
            if (mr4Var != null) {
                or4 or4Var = mr4Var.O;
                if ((or4Var == null ? null : or4Var.e) != null) {
                    z |= u(mr4Var.l());
                }
                if (mr4Var.h0.b.compareTo(n66.d) >= 0) {
                    y66 y66Var = mr4Var.h0;
                    y66Var.d("setCurrentState");
                    y66Var.f(n66.c);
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
            new nw3(this, f()).K(str3, printWriter);
        }
        ((or4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // wq2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.V1();
        super.onActivityResult(i, i2, intent);
    }

    @Override // wq2, vq2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(m66.ON_CREATE);
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        qr4 qr4Var = (qr4) ((or4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return qr4Var == null ? super.onCreateView(str, context, attributeSet) : qr4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((or4) this.N.b).d.l();
        this.O.e(m66.ON_DESTROY);
    }

    @Override // wq2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((or4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((or4) this.N.b).d.u(5);
        this.O.e(m66.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(m66.ON_RESUME);
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(7);
    }

    @Override // wq2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.V1();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ej4 ej4Var = this.N;
        ej4Var.V1();
        super.onResume();
        this.Q = true;
        ((or4) ej4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ej4 ej4Var = this.N;
        ej4Var.V1();
        or4 or4Var = (or4) ej4Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            ps4 ps4Var = or4Var.d;
            ps4Var.H = false;
            ps4Var.I = false;
            ps4Var.O.g = false;
            ps4Var.u(4);
        }
        or4Var.d.A(true);
        this.O.e(m66.ON_START);
        ps4 ps4Var2 = or4Var.d;
        ps4Var2.H = false;
        ps4Var2.I = false;
        ps4Var2.O.g = false;
        ps4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.N.V1();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.R = true;
        while (u(s())) {
        }
        ps4 ps4Var = ((or4) this.N.b).d;
        ps4Var.I = true;
        ps4Var.O.g = true;
        ps4Var.u(4);
        this.O.e(m66.ON_STOP);
    }

    public final ps4 s() {
        return ((or4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        qr4 qr4Var = (qr4) ((or4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return qr4Var == null ? super.onCreateView(view, str, context, attributeSet) : qr4Var;
    }
}
