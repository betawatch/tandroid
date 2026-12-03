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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ds4 extends gs2 {
    public boolean M;
    public boolean N;
    public final gj4 K = new gj4((Object) new cs4(this), (byte) 2);
    public final i76 L = new i76(this);
    public boolean O = true;

    public ds4() {
        final byte b = 1;
        ((bp) this.e.d).f("android:support:lifecycle", new yr2(this, b));
        final byte b2 = 0;
        o(new mv2(this) { // from class: bs4
            public final /* synthetic */ ds4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b3 = b2;
                ds4 ds4Var = this.b;
                switch (b3) {
                    case 0:
                        ds4Var.K.P();
                        break;
                    default:
                        ds4Var.K.P();
                        break;
                }
            }
        });
        this.F.add(new mv2(this) { // from class: bs4
            public final /* synthetic */ ds4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b3 = b;
                ds4 ds4Var = this.b;
                switch (b3) {
                    case 0:
                        ds4Var.K.P();
                        break;
                    default:
                        ds4Var.K.P();
                        break;
                }
            }
        });
        zr2 zr2Var = new zr2(this, b);
        qy2 qy2Var = this.b;
        qy2Var.getClass();
        if (((gs2) qy2Var.c) != null) {
            zr2Var.a();
        }
        ((CopyOnWriteArraySet) qy2Var.b).add(zr2Var);
    }

    public static boolean v(dt4 dt4Var) {
        boolean z = false;
        for (as4 as4Var : dt4Var.c.r()) {
            if (as4Var != null) {
                cs4 cs4Var = as4Var.L;
                if ((cs4Var == null ? null : cs4Var.e) != null) {
                    z |= v(as4Var.l());
                }
                if (as4Var.e0.b.compareTo(x66.d) >= 0) {
                    i76 i76Var = as4Var.e0;
                    i76Var.d("setCurrentState");
                    i76Var.f(x66.c);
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
        ((cs4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // gs2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.P();
        super.onActivityResult(i, i2, intent);
    }

    @Override // gs2, fs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(w66.ON_CREATE);
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        es4 es4Var = (es4) ((cs4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return es4Var == null ? super.onCreateView(str, context, attributeSet) : es4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((cs4) this.K.b).d.l();
        this.L.e(w66.ON_DESTROY);
    }

    @Override // gs2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((cs4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((cs4) this.K.b).d.u(5);
        this.L.e(w66.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(w66.ON_RESUME);
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(7);
    }

    @Override // gs2, android.app.Activity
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
        ((cs4) gj4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        gj4 gj4Var = this.K;
        gj4Var.P();
        cs4 cs4Var = (cs4) gj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            et4 et4Var = cs4Var.d;
            et4Var.H = false;
            et4Var.I = false;
            et4Var.O.g = false;
            et4Var.u(4);
        }
        cs4Var.d.A(true);
        this.L.e(w66.ON_START);
        et4 et4Var2 = cs4Var.d;
        et4Var2.H = false;
        et4Var2.I = false;
        et4Var2.O.g = false;
        et4Var2.u(5);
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
        et4 et4Var = ((cs4) this.K.b).d;
        et4Var.I = true;
        et4Var.O.g = true;
        et4Var.u(4);
        this.L.e(w66.ON_STOP);
    }

    public final et4 u() {
        return ((cs4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        es4 es4Var = (es4) ((cs4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return es4Var == null ? super.onCreateView(view, str, context, attributeSet) : es4Var;
    }
}
