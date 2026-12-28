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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class cu4 extends ls2 {
    public boolean P;
    public boolean Q;
    public final ae3 N = new ae3((Object) new bu4(this), (byte) 7);
    public final fa6 O = new fa6(this);
    public boolean R = true;

    public cu4() {
        final byte b = 1;
        ((aq) this.e.d).f("android:support:lifecycle", new ds2(this, b));
        final byte b2 = 0;
        o(new ov2(this) { // from class: au4
            public final /* synthetic */ cu4 b;

            {
                this.b = this;
            }

            @Override // ov2
            public final void accept(Object obj) {
                byte b3 = b2;
                cu4 cu4Var = this.b;
                switch (b3) {
                    case 0:
                        cu4Var.N.A();
                        break;
                    default:
                        cu4Var.N.A();
                        break;
                }
            }
        });
        this.I.add(new ov2(this) { // from class: au4
            public final /* synthetic */ cu4 b;

            {
                this.b = this;
            }

            @Override // ov2
            public final void accept(Object obj) {
                byte b3 = b;
                cu4 cu4Var = this.b;
                switch (b3) {
                    case 0:
                        cu4Var.N.A();
                        break;
                    default:
                        cu4Var.N.A();
                        break;
                }
            }
        });
        es2 es2Var = new es2(this, b);
        ny2 ny2Var = this.b;
        ny2Var.getClass();
        if (((ls2) ny2Var.c) != null) {
            es2Var.a();
        }
        ((CopyOnWriteArraySet) ny2Var.b).add(es2Var);
    }

    public static boolean u(bv4 bv4Var) {
        boolean z = false;
        for (zt4 zt4Var : bv4Var.c.s()) {
            if (zt4Var != null) {
                bu4 bu4Var = zt4Var.O;
                if ((bu4Var == null ? null : bu4Var.e) != null) {
                    z |= u(zt4Var.l());
                }
                if (zt4Var.h0.b.compareTo(u96.d) >= 0) {
                    fa6 fa6Var = zt4Var.h0;
                    fa6Var.d("setCurrentState");
                    fa6Var.f(u96.c);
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
            new jf4(this, f()).H(str3, printWriter);
        }
        ((bu4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ls2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.A();
        super.onActivityResult(i, i2, intent);
    }

    @Override // ls2, ks2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(t96.ON_CREATE);
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        du4 du4Var = (du4) ((bu4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return du4Var == null ? super.onCreateView(str, context, attributeSet) : du4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((bu4) this.N.b).d.l();
        this.O.e(t96.ON_DESTROY);
    }

    @Override // ls2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((bu4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((bu4) this.N.b).d.u(5);
        this.O.e(t96.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(t96.ON_RESUME);
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(7);
    }

    @Override // ls2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.A();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        ae3 ae3Var = this.N;
        ae3Var.A();
        super.onResume();
        this.Q = true;
        ((bu4) ae3Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        ae3 ae3Var = this.N;
        ae3Var.A();
        bu4 bu4Var = (bu4) ae3Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            cv4 cv4Var = bu4Var.d;
            cv4Var.H = false;
            cv4Var.I = false;
            cv4Var.O.g = false;
            cv4Var.u(4);
        }
        bu4Var.d.A(true);
        this.O.e(t96.ON_START);
        cv4 cv4Var2 = bu4Var.d;
        cv4Var2.H = false;
        cv4Var2.I = false;
        cv4Var2.O.g = false;
        cv4Var2.u(5);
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
        cv4 cv4Var = ((bu4) this.N.b).d;
        cv4Var.I = true;
        cv4Var.O.g = true;
        cv4Var.u(4);
        this.O.e(t96.ON_STOP);
    }

    public final cv4 s() {
        return ((bu4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        du4 du4Var = (du4) ((bu4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return du4Var == null ? super.onCreateView(view, str, context, attributeSet) : du4Var;
    }
}
