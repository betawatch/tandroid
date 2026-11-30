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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class hq4 extends yq2 {
    public boolean M;
    public boolean N;
    public final e44 K = new e44(new gq4(this), 3);
    public final m46 L = new m46(this);
    public boolean O = true;

    public hq4() {
        final byte b = 1;
        ((oo) this.e.d).f("android:support:lifecycle", new qq2(this, b));
        final byte b2 = 0;
        o(new yt2(this) { // from class: fq4
            public final /* synthetic */ hq4 b;

            {
                this.b = this;
            }

            @Override // yt2
            public final void accept(Object obj) {
                byte b3 = b2;
                hq4 hq4Var = this.b;
                switch (b3) {
                    case 0:
                        hq4Var.K.M();
                        break;
                    default:
                        hq4Var.K.M();
                        break;
                }
            }
        });
        this.F.add(new yt2(this) { // from class: fq4
            public final /* synthetic */ hq4 b;

            {
                this.b = this;
            }

            @Override // yt2
            public final void accept(Object obj) {
                byte b3 = b;
                hq4 hq4Var = this.b;
                switch (b3) {
                    case 0:
                        hq4Var.K.M();
                        break;
                    default:
                        hq4Var.K.M();
                        break;
                }
            }
        });
        rq2 rq2Var = new rq2(this, b);
        bx2 bx2Var = this.b;
        bx2Var.getClass();
        if (((yq2) bx2Var.c) != null) {
            rq2Var.a();
        }
        ((CopyOnWriteArraySet) bx2Var.b).add(rq2Var);
    }

    public static boolean v(hr4 hr4Var) {
        boolean z = false;
        for (eq4 eq4Var : hr4Var.c.u()) {
            if (eq4Var != null) {
                gq4 gq4Var = eq4Var.L;
                if ((gq4Var == null ? null : gq4Var.e) != null) {
                    z |= v(eq4Var.l());
                }
                if (eq4Var.e0.b.compareTo(b46.d) >= 0) {
                    m46 m46Var = eq4Var.e0;
                    m46Var.d("setCurrentState");
                    m46Var.f(b46.c);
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
            new vn4(this, f()).w(str3, printWriter);
        }
        ((gq4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // yq2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.M();
        super.onActivityResult(i, i2, intent);
    }

    @Override // yq2, xq2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(a46.ON_CREATE);
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.H = false;
        ir4Var.I = false;
        ir4Var.O.g = false;
        ir4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        iq4 iq4Var = (iq4) ((gq4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return iq4Var == null ? super.onCreateView(str, context, attributeSet) : iq4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((gq4) this.K.b).d.l();
        this.L.e(a46.ON_DESTROY);
    }

    @Override // yq2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((gq4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((gq4) this.K.b).d.u(5);
        this.L.e(a46.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(a46.ON_RESUME);
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.H = false;
        ir4Var.I = false;
        ir4Var.O.g = false;
        ir4Var.u(7);
    }

    @Override // yq2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.M();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        e44 e44Var = this.K;
        e44Var.M();
        super.onResume();
        this.N = true;
        ((gq4) e44Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        e44 e44Var = this.K;
        e44Var.M();
        gq4 gq4Var = (gq4) e44Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            ir4 ir4Var = gq4Var.d;
            ir4Var.H = false;
            ir4Var.I = false;
            ir4Var.O.g = false;
            ir4Var.u(4);
        }
        gq4Var.d.A(true);
        this.L.e(a46.ON_START);
        ir4 ir4Var2 = gq4Var.d;
        ir4Var2.H = false;
        ir4Var2.I = false;
        ir4Var2.O.g = false;
        ir4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.M();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        ir4 ir4Var = ((gq4) this.K.b).d;
        ir4Var.I = true;
        ir4Var.O.g = true;
        ir4Var.u(4);
        this.L.e(a46.ON_STOP);
    }

    public final ir4 u() {
        return ((gq4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        iq4 iq4Var = (iq4) ((gq4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return iq4Var == null ? super.onCreateView(view, str, context, attributeSet) : iq4Var;
    }
}
