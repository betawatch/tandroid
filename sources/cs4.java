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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class cs4 extends fs2 {
    public boolean M;
    public boolean N;
    public final gj4 K = new gj4((Object) new bs4(this), (byte) 2);
    public final h76 L = new h76(this);
    public boolean O = true;

    public cs4() {
        final byte b = 1;
        ((ap) this.e.d).f("android:support:lifecycle", new xr2(this, b));
        final byte b2 = 0;
        o(new lv2(this) { // from class: as4
            public final /* synthetic */ cs4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b2;
                cs4 cs4Var = this.b;
                switch (b3) {
                    case 0:
                        cs4Var.K.P();
                        break;
                    default:
                        cs4Var.K.P();
                        break;
                }
            }
        });
        this.F.add(new lv2(this) { // from class: as4
            public final /* synthetic */ cs4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b;
                cs4 cs4Var = this.b;
                switch (b3) {
                    case 0:
                        cs4Var.K.P();
                        break;
                    default:
                        cs4Var.K.P();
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

    public static boolean v(ct4 ct4Var) {
        boolean z = false;
        for (zr4 zr4Var : ct4Var.c.r()) {
            if (zr4Var != null) {
                bs4 bs4Var = zr4Var.L;
                if ((bs4Var == null ? null : bs4Var.e) != null) {
                    z |= v(zr4Var.l());
                }
                if (zr4Var.e0.b.compareTo(w66.d) >= 0) {
                    h76 h76Var = zr4Var.e0;
                    h76Var.d("setCurrentState");
                    h76Var.f(w66.c);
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
            new em4(this, f()).j(str3, printWriter);
        }
        ((bs4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // fs2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override // fs2, es2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(v66.ON_CREATE);
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ds4 ds4Var = (ds4) ((bs4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return ds4Var == null ? super.onCreateView(str, context, attributeSet) : ds4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((bs4) this.K.b).d.l();
        this.L.e(v66.ON_DESTROY);
    }

    @Override // fs2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((bs4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((bs4) this.K.b).d.u(5);
        this.L.e(v66.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(v66.ON_RESUME);
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(7);
    }

    @Override // fs2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.P();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        super.onResume();
        this.N = true;
        ((bs4) gj4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        bs4 bs4Var = (bs4) gj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            dt4 dt4Var = bs4Var.d;
            dt4Var.H = false;
            dt4Var.I = false;
            dt4Var.O.g = false;
            dt4Var.u(4);
        }
        bs4Var.d.A(true);
        this.L.e(v66.ON_START);
        dt4 dt4Var2 = bs4Var.d;
        dt4Var2.H = false;
        dt4Var2.I = false;
        dt4Var2.O.g = false;
        dt4Var2.u(5);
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
        dt4 dt4Var = ((bs4) this.K.b).d;
        dt4Var.I = true;
        dt4Var.O.g = true;
        dt4Var.u(4);
        this.L.e(v66.ON_STOP);
    }

    public final dt4 u() {
        return ((bs4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ds4 ds4Var = (ds4) ((bs4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return ds4Var == null ? super.onCreateView(view, str, context, attributeSet) : ds4Var;
    }
}
