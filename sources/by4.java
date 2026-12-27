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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class by4 extends av2 {
    public boolean P;
    public boolean Q;
    public final zo4 N = new zo4((Object) new ay4(this), (byte) 2);
    public final hg6 O = new hg6(this);
    public boolean R = true;

    public by4() {
        final byte b = 1;
        ((nq) this.e.d).f("android:support:lifecycle", new su2(this, b));
        final byte b2 = 0;
        o(new gy2(this) { // from class: zx4
            public final /* synthetic */ by4 b;

            {
                this.b = this;
            }

            @Override // gy2
            public final void accept(Object obj) {
                byte b3 = b2;
                by4 by4Var = this.b;
                switch (b3) {
                    case 0:
                        by4Var.N.K();
                        break;
                    default:
                        by4Var.N.K();
                        break;
                }
            }
        });
        this.I.add(new gy2(this) { // from class: zx4
            public final /* synthetic */ by4 b;

            {
                this.b = this;
            }

            @Override // gy2
            public final void accept(Object obj) {
                byte b3 = b;
                by4 by4Var = this.b;
                switch (b3) {
                    case 0:
                        by4Var.N.K();
                        break;
                    default:
                        by4Var.N.K();
                        break;
                }
            }
        });
        tu2 tu2Var = new tu2(this, b);
        i13 i13Var = this.b;
        i13Var.getClass();
        if (((av2) i13Var.c) != null) {
            tu2Var.a();
        }
        ((CopyOnWriteArraySet) i13Var.b).add(tu2Var);
    }

    public static boolean u(bz4 bz4Var) {
        boolean z = false;
        for (yx4 yx4Var : bz4Var.c.t()) {
            if (yx4Var != null) {
                ay4 ay4Var = yx4Var.O;
                if ((ay4Var == null ? null : ay4Var.e) != null) {
                    z |= u(yx4Var.l());
                }
                if (yx4Var.h0.b.compareTo(wf6.d) >= 0) {
                    hg6 hg6Var = yx4Var.h0;
                    hg6Var.d("setCurrentState");
                    hg6Var.f(wf6.c);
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
            new us4(this, f()).R(str3, printWriter);
        }
        ((ay4) this.N.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // av2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.N.K();
        super.onActivityResult(i, i2, intent);
    }

    @Override // av2, zu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.O.e(vf6.ON_CREATE);
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        cy4 cy4Var = (cy4) ((ay4) this.N.b).d.f.onCreateView(null, str, context, attributeSet);
        return cy4Var == null ? super.onCreateView(str, context, attributeSet) : cy4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ay4) this.N.b).d.l();
        this.O.e(vf6.ON_DESTROY);
    }

    @Override // av2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ay4) this.N.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.Q = false;
        ((ay4) this.N.b).d.u(5);
        this.O.e(vf6.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.O.e(vf6.ON_RESUME);
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(7);
    }

    @Override // av2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.N.K();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        zo4 zo4Var = this.N;
        zo4Var.K();
        super.onResume();
        this.Q = true;
        ((ay4) zo4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        zo4 zo4Var = this.N;
        zo4Var.K();
        ay4 ay4Var = (ay4) zo4Var.b;
        super.onStart();
        this.R = false;
        if (!this.P) {
            this.P = true;
            cz4 cz4Var = ay4Var.d;
            cz4Var.H = false;
            cz4Var.I = false;
            cz4Var.O.g = false;
            cz4Var.u(4);
        }
        ay4Var.d.A(true);
        this.O.e(vf6.ON_START);
        cz4 cz4Var2 = ay4Var.d;
        cz4Var2.H = false;
        cz4Var2.I = false;
        cz4Var2.O.g = false;
        cz4Var2.u(5);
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
        cz4 cz4Var = ((ay4) this.N.b).d;
        cz4Var.I = true;
        cz4Var.O.g = true;
        cz4Var.u(4);
        this.O.e(vf6.ON_STOP);
    }

    public final cz4 t() {
        return ((ay4) this.N.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        cy4 cy4Var = (cy4) ((ay4) this.N.b).d.f.onCreateView(view, str, context, attributeSet);
        return cy4Var == null ? super.onCreateView(view, str, context, attributeSet) : cy4Var;
    }
}
