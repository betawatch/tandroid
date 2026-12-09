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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ts4 extends ps2 {
    public boolean M;
    public boolean N;
    public final a55 K = new a55(new ss4(this), 29);
    public final d96 L = new d96(this);
    public boolean O = true;

    public ts4() {
        final byte b = 1;
        ((np) this.e.d).f("android:support:lifecycle", new hs2(this, b));
        final byte b2 = 0;
        o(new vv2(this) { // from class: rs4
            public final /* synthetic */ ts4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b3 = b2;
                ts4 ts4Var = this.b;
                switch (b3) {
                    case 0:
                        ts4Var.K.O0();
                        break;
                    default:
                        ts4Var.K.O0();
                        break;
                }
            }
        });
        this.F.add(new vv2(this) { // from class: rs4
            public final /* synthetic */ ts4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b3 = b;
                ts4 ts4Var = this.b;
                switch (b3) {
                    case 0:
                        ts4Var.K.O0();
                        break;
                    default:
                        ts4Var.K.O0();
                        break;
                }
            }
        });
        is2 is2Var = new is2(this, b);
        zy2 zy2Var = this.b;
        zy2Var.getClass();
        if (((ps2) zy2Var.c) != null) {
            is2Var.a();
        }
        ((CopyOnWriteArraySet) zy2Var.b).add(is2Var);
    }

    public static boolean v(ut4 ut4Var) {
        boolean z = false;
        for (qs4 qs4Var : ut4Var.c.D()) {
            if (qs4Var != null) {
                ss4 ss4Var = qs4Var.L;
                if ((ss4Var == null ? null : ss4Var.e) != null) {
                    z |= v(qs4Var.l());
                }
                if (qs4Var.e0.b.compareTo(s86.d) >= 0) {
                    d96 d96Var = qs4Var.e0;
                    d96Var.d("setCurrentState");
                    d96Var.f(s86.c);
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
            new dq4(this, f()).f(str3, printWriter);
        }
        ((ss4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ps2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.O0();
        super.onActivityResult(i, i2, intent);
    }

    @Override // ps2, os2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(r86.ON_CREATE);
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.H = false;
        vt4Var.I = false;
        vt4Var.O.g = false;
        vt4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        us4 us4Var = (us4) ((ss4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return us4Var == null ? super.onCreateView(str, context, attributeSet) : us4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ss4) this.K.b).d.l();
        this.L.e(r86.ON_DESTROY);
    }

    @Override // ps2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ss4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ss4) this.K.b).d.u(5);
        this.L.e(r86.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(r86.ON_RESUME);
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.H = false;
        vt4Var.I = false;
        vt4Var.O.g = false;
        vt4Var.u(7);
    }

    @Override // ps2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.O0();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        a55 a55Var = this.K;
        a55Var.O0();
        super.onResume();
        this.N = true;
        ((ss4) a55Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        a55 a55Var = this.K;
        a55Var.O0();
        ss4 ss4Var = (ss4) a55Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            vt4 vt4Var = ss4Var.d;
            vt4Var.H = false;
            vt4Var.I = false;
            vt4Var.O.g = false;
            vt4Var.u(4);
        }
        ss4Var.d.A(true);
        this.L.e(r86.ON_START);
        vt4 vt4Var2 = ss4Var.d;
        vt4Var2.H = false;
        vt4Var2.I = false;
        vt4Var2.O.g = false;
        vt4Var2.u(5);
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
        vt4 vt4Var = ((ss4) this.K.b).d;
        vt4Var.I = true;
        vt4Var.O.g = true;
        vt4Var.u(4);
        this.L.e(r86.ON_STOP);
    }

    public final vt4 t() {
        return ((ss4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        us4 us4Var = (us4) ((ss4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return us4Var == null ? super.onCreateView(view, str, context, attributeSet) : us4Var;
    }
}
