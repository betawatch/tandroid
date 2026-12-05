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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ls4 extends gs2 {
    public boolean M;
    public boolean N;
    public final qj4 K = new qj4((Object) new ks4(this), (byte) 2);
    public final r76 L = new r76(this);
    public boolean O = true;

    public ls4() {
        final byte b = 1;
        ((bp) this.e.d).f("android:support:lifecycle", new yr2(this, b));
        final byte b2 = 0;
        o(new lv2(this) { // from class: js4
            public final /* synthetic */ ls4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b2;
                ls4 ls4Var = this.b;
                switch (b3) {
                    case 0:
                        ls4Var.K.Q();
                        break;
                    default:
                        ls4Var.K.Q();
                        break;
                }
            }
        });
        this.F.add(new lv2(this) { // from class: js4
            public final /* synthetic */ ls4 b;

            {
                this.b = this;
            }

            @Override // lv2
            public final void accept(Object obj) {
                byte b3 = b;
                ls4 ls4Var = this.b;
                switch (b3) {
                    case 0:
                        ls4Var.K.Q();
                        break;
                    default:
                        ls4Var.K.Q();
                        break;
                }
            }
        });
        zr2 zr2Var = new zr2(this, b);
        py2 py2Var = this.b;
        py2Var.getClass();
        if (((gs2) py2Var.c) != null) {
            zr2Var.a();
        }
        ((CopyOnWriteArraySet) py2Var.b).add(zr2Var);
    }

    public static boolean v(lt4 lt4Var) {
        boolean z = false;
        for (is4 is4Var : lt4Var.c.u()) {
            if (is4Var != null) {
                ks4 ks4Var = is4Var.L;
                if ((ks4Var == null ? null : ks4Var.e) != null) {
                    z |= v(is4Var.l());
                }
                if (is4Var.e0.b.compareTo(g76.d) >= 0) {
                    r76 r76Var = is4Var.e0;
                    r76Var.d("setCurrentState");
                    r76Var.f(g76.c);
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
            new nm4(this, f()).j(str3, printWriter);
        }
        ((ks4) this.K.b).d.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // gs2, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.K.Q();
        super.onActivityResult(i, i2, intent);
    }

    @Override // gs2, fs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L.e(f76.ON_CREATE);
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.H = false;
        mt4Var.I = false;
        mt4Var.O.g = false;
        mt4Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        ms4 ms4Var = (ms4) ((ks4) this.K.b).d.f.onCreateView(null, str, context, attributeSet);
        return ms4Var == null ? super.onCreateView(str, context, attributeSet) : ms4Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((ks4) this.K.b).d.l();
        this.L.e(f76.ON_DESTROY);
    }

    @Override // gs2, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((ks4) this.K.b).d.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.N = false;
        ((ks4) this.K.b).d.u(5);
        this.L.e(f76.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.L.e(f76.ON_RESUME);
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.H = false;
        mt4Var.I = false;
        mt4Var.O.g = false;
        mt4Var.u(7);
    }

    @Override // gs2, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.K.Q();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        qj4 qj4Var = this.K;
        qj4Var.Q();
        super.onResume();
        this.N = true;
        ((ks4) qj4Var.b).d.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        qj4 qj4Var = this.K;
        qj4Var.Q();
        ks4 ks4Var = (ks4) qj4Var.b;
        super.onStart();
        this.O = false;
        if (!this.M) {
            this.M = true;
            mt4 mt4Var = ks4Var.d;
            mt4Var.H = false;
            mt4Var.I = false;
            mt4Var.O.g = false;
            mt4Var.u(4);
        }
        ks4Var.d.A(true);
        this.L.e(f76.ON_START);
        mt4 mt4Var2 = ks4Var.d;
        mt4Var2.H = false;
        mt4Var2.I = false;
        mt4Var2.O.g = false;
        mt4Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.K.Q();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = true;
        while (v(u())) {
        }
        mt4 mt4Var = ((ks4) this.K.b).d;
        mt4Var.I = true;
        mt4Var.O.g = true;
        mt4Var.u(4);
        this.L.e(f76.ON_STOP);
    }

    public final mt4 u() {
        return ((ks4) this.K.b).d;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ms4 ms4Var = (ms4) ((ks4) this.K.b).d.f.onCreateView(view, str, context, attributeSet);
        return ms4Var == null ? super.onCreateView(view, str, context, attributeSet) : ms4Var;
    }
}
