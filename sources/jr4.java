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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class jr4 extends sr2 {
    public boolean M;
    public boolean N;
    public final mi4 K = new mi4((Object) new ir4(this), (byte) 2);
    public final n66 L = new n66(this);
    public boolean O = true;

    public jr4() {
        final byte b = 1;
        ((no) this.e.d).f("android:support:lifecycle", new kr2(this, b));
        final byte b2 = 0;
        o(new su2(this) { // from class: hr4
            public final /* synthetic */ jr4 b;

            {
                this.b = this;
            }

            @Override // su2
            public final void accept(Object obj) {
                byte b3 = b2;
                jr4 jr4Var = this.b;
                switch (b3) {
                    case 0:
                        jr4Var.K.I();
                        break;
                    default:
                        jr4Var.K.I();
                        break;
                }
            }
        });
        this.F.add(new su2(this) { // from class: hr4
            public final /* synthetic */ jr4 b;

            {
                this.b = this;
            }

            @Override // su2
            public final void accept(Object obj) {
                byte b3 = b;
                jr4 jr4Var = this.b;
                switch (b3) {
                    case 0:
                        jr4Var.K.I();
                        break;
                    default:
                        jr4Var.K.I();
                        break;
                }
            }
        });
        lr2 lr2Var = new lr2(this, b);
        wx2 wx2Var = this.b;
        wx2Var.getClass();
        if (((sr2) wx2Var.c) != null) {
            lr2Var.a();
        }
        ((CopyOnWriteArraySet) wx2Var.b).add(lr2Var);
    }

    public static boolean v(js4 js4Var) {
        boolean z = false;
        for (gr4 gr4Var : js4Var.c.r()) {
            if (gr4Var != null) {
                ir4 ir4Var = gr4Var.L;
                if ((ir4Var == null ? null : ir4Var.e) != null) {
                    z |= v(gr4Var.l());
                }
                if (gr4Var.e0.b.compareTo(c66.d) >= 0) {
                    n66 n66Var = gr4Var.e0;
                    n66Var.d("setCurrentState");
                    n66Var.f(c66.c);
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
            new jl4(this, f()).h(str3, printWriter);
        }
        ((ir4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // sr2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.I();
        super.onActivityResult(i, i2, intent);
    }

    @Override // sr2, rr2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(b66.ON_CREATE);
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        kr4 kr4Var = (kr4) ((ir4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return kr4Var == null ? super.onCreateView(str, context, attributeSet) : kr4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ir4) this.K.b).d.l();
        this.L.e(b66.ON_DESTROY);
    }

    @Override // sr2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ir4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ir4) this.K.b).d.u(5);
        this.L.e(b66.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(b66.ON_RESUME);
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(7);
    }

    @Override // sr2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.I();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        mi4 mi4Var = this.K;
        mi4Var.I();
        super.onResume();
        this.N = true;
        ((ir4) mi4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        mi4 mi4Var = this.K;
        mi4Var.I();
        ir4 ir4Var = (ir4) mi4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ks4 ks4Var = ir4Var.d;
            ks4Var.H = false;
            ks4Var.I = false;
            ks4Var.O.g = false;
            ks4Var.u(4);
        }
        ir4Var.d.A(true);
        this.L.e(b66.ON_START);
        ks4 ks4Var2 = ir4Var.d;
        ks4Var2.H = false;
        ks4Var2.I = false;
        ks4Var2.O.g = false;
        ks4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.I();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        ks4 ks4Var = ((ir4) this.K.b).d;
        ks4Var.I = true;
        ks4Var.O.g = true;
        ks4Var.u(4);
        this.L.e(b66.ON_STOP);
    }

    public final ks4 u() {
        return ((ir4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        kr4 kr4Var = (kr4) ((ir4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return kr4Var == null ? super.onCreateView(view, str, context, attributeSet) : kr4Var;
    }
}
