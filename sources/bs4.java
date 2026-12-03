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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class bs4 extends fs2 {
    public boolean M;
    public boolean N;
    public final fj4 K = new fj4((Object) new as4(this), (byte) 2);
    public final g76 L = new g76(this);
    public boolean O = true;

    public bs4() {
        final byte b = 1;
        ((ap) this.e.d).f("android:support:lifecycle", new xr2(this, b));
        final byte b2 = 0;
        o(new lv2(this) { // from class: zr4
            public final /* synthetic */ bs4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b2;
                bs4 bs4Var = this.b;
                switch (b3) {
                    case 0:
                        bs4Var.K.P();
                        break;
                    default:
                        bs4Var.K.P();
                        break;
                }
            }
        });
        this.F.add(new lv2(this) { // from class: zr4
            public final /* synthetic */ bs4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b;
                bs4 bs4Var = this.b;
                switch (b3) {
                    case 0:
                        bs4Var.K.P();
                        break;
                    default:
                        bs4Var.K.P();
                        break;
                }
            }
        });
        yr2 yr2Var = new yr2(this, b);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((fs2) py2Var.c) != null) {
            yr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(yr2Var);
    }

    public static boolean v(bt4 bt4Var) {
        boolean z = false;
        for (yr4 yr4Var : bt4Var.c.r()) {
            if (yr4Var != null) {
                as4 as4Var = yr4Var.L;
                if ((as4Var == null ? null : as4Var.e) != null) {
                    z |= v(yr4Var.l());
                }
                if (yr4Var.e0.b.compareTo(v66.d) >= 0) {
                    g76 g76Var = yr4Var.e0;
                    g76Var.d("setCurrentState");
                    g76Var.f(v66.c);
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
            new dm4(this, f()).j(str3, printWriter);
        }
        ((as4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // fs2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override // fs2, es2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(u66.ON_CREATE);
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        cs4 cs4Var = (cs4) ((as4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return cs4Var == null ? super.onCreateView(str, context, attributeSet) : cs4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((as4) this.K.b).d.l();
        this.L.e(u66.ON_DESTROY);
    }

    @Override // fs2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((as4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((as4) this.K.b).d.u(5);
        this.L.e(u66.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(u66.ON_RESUME);
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(7);
    }

    @Override // fs2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        fj4 fj4Var = this.K;
        fj4Var.P();
        super.onResume();
        this.N = true;
        ((as4) fj4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        fj4 fj4Var = this.K;
        fj4Var.P();
        as4 as4Var = (as4) fj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ct4 ct4Var = as4Var.d;
            ct4Var.H = false;
            ct4Var.I = false;
            ct4Var.O.g = false;
            ct4Var.u(4);
        }
        as4Var.d.A(true);
        this.L.e(u66.ON_START);
        ct4 ct4Var2 = as4Var.d;
        ct4Var2.H = false;
        ct4Var2.I = false;
        ct4Var2.O.g = false;
        ct4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.P();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        ct4 ct4Var = ((as4) this.K.b).d;
        ct4Var.I = true;
        ct4Var.O.g = true;
        ct4Var.u(4);
        this.L.e(u66.ON_STOP);
    }

    public final ct4 u() {
        return ((as4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        cs4 cs4Var = (cs4) ((as4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return cs4Var == null ? super.onCreateView(view, str, context, attributeSet) : cs4Var;
    }
}
